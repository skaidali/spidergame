package com.s7infa3.spider.controller;

import com.s7infa3.spider.model.*;
import com.s7infa3.spider.view.GamePanel;

import javax.swing.*;
import java.awt.*;

public class SpiderGame {
    private final JFrame frame;
    private final JLabel statusLabel;
    private GamePanel panel;

    private Board board;
    private Player[] players;
    private int currentPlayerIndex;

    private boolean isMovementPhase;
    private int placedPiecesCount;

    private Cell selectedCell;

    public SpiderGame() {
        initGameData();

        frame = new JFrame("Spider Game — S7 Inf A3");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Label d'état au nord
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(statusLabel, BorderLayout.NORTH);

        // Vue au centre
        panel = new GamePanel(this, board);
        frame.add(panel, BorderLayout.CENTER);

        updateStatusLabel();

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SpiderGame::new);
    }
    
}
