package com.s7infa3.spider.model;

public class Cell {
    private final int row;
    private final int col;
    private Piece piece;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.piece = null;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Piece getPiece() {
        return piece;
    }

    public boolean isEmpty() {
        return this.piece == null;
    }

    public void place(Piece piece) {
        this.piece = piece;
        if (piece != null) {
            piece.setCell(this);
        }
    }

    public void remove() {
        if (this.piece != null) {
            this.piece.setCell(null);
            this.piece = null;
        }
    }
}
