package com.s7infa3.spider.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GridPanel extends JPanel {

    protected static final int CELL = 120;
    protected static final int N    = 3;

    protected int selectedRow = -1;
    protected int selectedCol = -1;

    // 0 = empty, 1 = player 1 (blue), 2 = player 2 (red)
    protected int[][] board = new int[N][N];

    public GridPanel() {
        setPreferredSize(new Dimension(CELL * N, CELL * N));
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int col = e.getX() / CELL;
                int row = e.getY() / CELL;
                boolean left = e.getButton() == MouseEvent.BUTTON1;
                if (left && row >= 0 && col >= 0 && row < N && col < N)
                    onCellClicked(row, col, true);
                else
                    onCellClicked(-1, -1, false);   // right-click or outside the grid
            }
        });
    }

    // Overridable click hook — BE1's GamePanel overrides this to route the click to SpiderGame.
    // Default (TD5): left-click selects the cell and cycles its piece; anything else deselects.
    protected void onCellClicked(int row, int col, boolean left) {
        if (left) {
            selectedRow = row;
            selectedCol = col;
            board[row][col] = (board[row][col] + 1) % 3;   // Part 3: cycle 0 -> 1 -> 2 -> 0
        } else {
            selectedRow = -1;
            selectedCol = -1;
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Highlight selected cell (under everything)
        if (selectedRow >= 0) {
            g2.setColor(new Color(200, 220, 255));
            g2.fillRect(selectedCol*CELL, selectedRow*CELL, CELL, CELL);
        }

        // 2. Grid lines
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2f));
        for (int i = 0; i <= N; i++) {
            g2.drawLine(i*CELL, 0, i*CELL, CELL*N);
            g2.drawLine(0, i*CELL, CELL*N, i*CELL);
        }

        // 3. Pieces on top of the grid (Part 3)
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (board[r][c] == 1)
                    g2.setColor(new Color(63, 81, 181));
                else if (board[r][c] == 2)
                    g2.setColor(new Color(229, 57, 53));
                else
                    continue;
                int m = 12;
                g2.fillOval(c*CELL+m, r*CELL+m, CELL-2*m, CELL-2*m);
            }
        }

        // 4. Cell coordinate labels
        /*g2.setColor(Color.LIGHT_GRAY);
        g2.setFont(new Font("Monospaced", Font.PLAIN, 11));
        FontMetrics fm = g2.getFontMetrics();
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                String label = "(" + r + "," + c + ")";
                int tw = fm.stringWidth(label);
                int cx = c*CELL + CELL/2 - tw/2;
                int cy = r*CELL + CELL/2 + (fm.getAscent() - fm.getDescent())/2;
                g2.drawString(label, cx, cy);
            }
        }*/
    }

    public int getSelectedRow() { return selectedRow; }
    public int getSelectedCol() { return selectedCol; }
    public int[][] getBoard()   { return board; }
}
