package com.s7infa3.spider.model;

public class Piece {
    private final Player owner;
    private Cell cell;

    public Piece(Player owner) {
        this.owner = owner;
        this.cell = null;
    }

    public Player getOwner() {
        return owner;
    }

    public Cell getCell() {
        return cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }
}