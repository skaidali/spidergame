package com.s7infa3.spider.model;

public class Board {
    private final Cell[][] cells;

    public Board() {
        this.cells = new Cell[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                this.cells[r][c] = new Cell(r, c);
            }
        }
    }

    public Cell getCell(int row, int col) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return null;
        }
        return cells[row][col];
    }

    private boolean checkLine(Player p, Cell c1, Cell c2, Cell c3) {
        for (Cell c : new Cell[]{c1, c2, c3}) {
            if (c.isEmpty() || c.getPiece().getOwner() != p) {
                return false;
            }
        }
        return true;
    }

    public boolean checkWin(Player p) {
        // Vérfication alignement ligne
        for (int r = 0; r < 3; r++) {
            if (checkLine(p, cells[r][0], cells[r][1], cells[r][2])) {
                return true;
            }
        }

        // Vérification alignement colonne
        for (int c = 0; c < 3; c++) {
            if (checkLine(p, cells[0][c], cells[1][c], cells[2][c])) {
                return true;
            }
        }

        // Vérification alignement diagonale
        if (checkLine(p, cells[0][0], cells[1][1], cells[2][2])) {
            return true;
        }

        // Vérification alignement diagonale inversée
        if (checkLine(p, cells[0][2], cells[1][1], cells[2][0])) {
            return true;
        }

        return false;
    }
}
