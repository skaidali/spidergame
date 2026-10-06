package com.s7infa3.spider.model;

public class Player {
    private final String name;
    private final PlayerColor color;
    private final Piece[] pieces;

    public Player(String name, PlayerColor color) {
        this.name = name;
        this.color = color;
        this.pieces = new Piece[3];
        
        for (int i = 0; i < 3; i++) {
            this.pieces[i] = new Piece(this);
        }
    }

    public String getName() {
        return name;
    }

    public PlayerColor getColor() {
        return color;
    }

    public Piece[] getPieces() {
        return pieces;
    }
}