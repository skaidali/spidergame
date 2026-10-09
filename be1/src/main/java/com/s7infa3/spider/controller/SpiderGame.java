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

    private boolean MovementPhase;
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

    private void initGameData() {
        board = new Board();
        players = new Player[] {
            new Player("Joueur 1 (Bleu)", PlayerColor.BLUE),
            new Player("Joueur 2 (Rouge)", PlayerColor.RED)
        };
        currentPlayerIndex = 0;
        MovementPhase = false;
        placedPiecesCount = 0;
        selectedCell = null;
    }

    public Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    private void updateStatusLabel() {
        String phaseText;
        if (MovementPhase) {
            phaseText = "Phase de Déplacement";
        } else {
            phaseText = "Phase de Placement";
        }
        statusLabel.setText(getCurrentPlayer().getName() + " — " + phaseText);
    }

    private void switchTurn() {
        currentPlayerIndex = 1 - currentPlayerIndex;
        updateStatusLabel();
    }

    public void handleClick(int row, int col) {
        Cell clickedCell = board.getCell(row, col);
        if (clickedCell == null) return;

        if (!MovementPhase) {
            handlePlacement(clickedCell);
        } else {
            handleMovement(clickedCell);
        }
    }

    public void handlePlacement(Cell clickedCell) {
        if (!clickedCell.isEmpty()) {
            return; // La cellule est déjà occupée
        }

        Player current = getCurrentPlayer();
        int pieceIdx = placedPiecesCount / 2; // 0, 1 ou 2 pour chaque joueur
        Piece pieceToPlace = current.getPieces()[pieceIdx];

        clickedCell.place(pieceToPlace);
        placedPiecesCount++;

        // Vérification d'une victoire immédiate dès la phase de placement
        if (board.checkWin(current)) {
            panel.repaint();
            handleWin(current);
            return;
        }

        // Bascule vers la Phase 2 après 6 poses
        if (placedPiecesCount == 6) {
            MovementPhase = true;
        }

        switchTurn();
    }

    public void handleMovement(Cell clickedCell) {
    // Premier clic: aucune pièce sélectionnée

    if (selectedCell == null) {
        if (!clickedCell.isEmpty()
                && clickedCell.getPiece().getOwner() == getCurrentPlayer()) {

            selectedCell = clickedCell;
            panel.setSelectedCell(clickedCell.getRow(), clickedCell.getCol());
        }
        return;
    }

    // Une pièce est déjà sélectionnée :
    
    if (!clickedCell.isEmpty()
            && clickedCell.getPiece().getOwner() == getCurrentPlayer()) {

        selectedCell = clickedCell;
        panel.setSelectedCell(clickedCell.getRow(), clickedCell.getCol());
        return;
    }

    // Déplacement vers une case vide et adjacente
    if (clickedCell.isEmpty() && isAdjacent(selectedCell, clickedCell)) {

        Piece piece = selectedCell.getPiece();

        // Retirer la pièce de l'ancienne case
        selectedCell.remove();

        // Placer la pièce sur la nouvelle case
        clickedCell.place(piece);

        selectedCell = null;
        panel.clearSelection();

        // Vérifier si le joueur vient de gagner
        if (board.checkWin(getCurrentPlayer())) {
            panel.repaint();
            handleWin(getCurrentPlayer());
            return;
        }

        // Passer au joueur suivant
        switchTurn();
    }
}


    private boolean isAdjacent(Cell from, Cell to) {
        return (from.getRow() == to.getRow() && Math.abs(from.getCol() - to.getCol()) == 1) || (from.getCol() == to.getCol() && Math.abs(from.getRow() - to.getRow()) == 1); }

    public void cancelSelection() {
        selectedCell = null;
        panel.repaint();
    }

    private void handleWin(Player winner) {
        
    int choice = JOptionPane.showConfirmDialog(
            frame,
            winner.getName() + " a gagné ! Voulez-vous rejouer ?",
            "Victoire",
            JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        resetGame();
    } else {
        System.exit(0);
    }
}

    public void resetGame() {
        board = new Board();
        currentPlayerIndex = 0;
        MovementPhase = false;
        placedPiecesCount = 0;
        selectedCell = null;

        panel = new GamePanel(this, board);

        frame.getContentPane().removeAll();

        frame.add(statusLabel, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        updateStatusLabel();

        frame.pack();
        frame.revalidate();
        frame.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SpiderGame::new);
    }
    
}
