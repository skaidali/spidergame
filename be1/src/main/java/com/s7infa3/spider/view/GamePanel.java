package com.s7infa3.spider.view;

import com.s7infa3.spider.view.GridPanel;
import com.s7infa3.spider.controller.SpiderGame;
import com.s7infa3.spider.model.Board;
import com.s7infa3.spider.model.Cell;
import com.s7infa3.spider.model.Piece;
import com.s7infa3.spider.model.PlayerColor;

import java.awt.*;

public class GamePanel extends GridPanel {
    private final SpiderGame game;
    private final Board boardModel;

    private static final Color RED_COLOR = new Color(229, 57, 53);
    private static final Color BLUE_COLOR = new Color(63, 81, 181);
    private static final Color COLOR_HIGHLIGHT = new Color(200, 220, 255);

    public GamePanel(SpiderGame game, Board boardModel) {
        super();
        this.game = game;
        this.boardModel = boardModel;
    }

    @Override
    protected void onCellClicked(int row, int col, boolean left){
        if (!left || row < 0 || col < 0) {
            clearSelection();
            if (game != null) {
                game.cancelSelection();
            }
        } else {
            if (game != null) {
                game.handleClick(row, col);
            }
        }
        repaint();
    }

    public void setSelectedCell(int row, int col) {
        this.selectedRow = row;
        this.selectedCol = col;
        repaint();
    }

    public void clearSelection() {
        this.selectedRow = -1;
        this.selectedCol = -1;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Surbrillance cases sélectionnées
        if (selectedRow >= 0 && selectedCol >= 0) {
            g2.setColor(COLOR_HIGHLIGHT);
            g2.fillRect(selectedCol * CELL, selectedRow * CELL, CELL, CELL);
        }
        
        // Lignes
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2f));
        for (int i = 0; i <= N; i++) {
            g2.drawLine(i * CELL, 0, i * CELL, CELL * N);
            g2.drawLine(0, i * CELL, CELL * N, i * CELL);
        }

        // Dessin des pièces réelles issues du Board
        if (boardModel != null) {
            int margin = 14;
            for (int r = 0; r < N; r++) {
                for (int c = 0; c < N; c++) {
                    Cell cell = boardModel.getCell(r, c);
                    if (cell != null && !cell.isEmpty()) {
                        Piece piece = cell.getPiece();
                        if (piece.getOwner().getColor() == PlayerColor.BLUE) {
                            g2.setColor(BLUE_COLOR);
                        } else {
                            g2.setColor(RED_COLOR);
                        }
                        g2.fillOval(c * CELL + margin, r * CELL + margin, CELL - 2 * margin, CELL - 2 * margin);
                    }
                }
            }
        }
    }
}
