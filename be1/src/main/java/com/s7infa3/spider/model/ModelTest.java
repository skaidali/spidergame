package com.s7infa3.spider.model;

public class ModelTest {
    public static void main(String[] args) {
        Player p1 = new Player("Alice", PlayerColor.BLUE);
        Player p2 = new Player("Bob", PlayerColor.RED);
        Board board = new Board();

        Piece piece1 = p1.getPieces()[0];
        board.getCell(0, 0).place(piece1);
        System.out.println("Case (0,0) vide ? (doit être false) " + board.getCell(0, 0).isEmpty());
        System.out.println("Case (0,1) vide ? (doit être true) " + board.getCell(0, 1).isEmpty());

        board.getCell(1, 1).place(p1.getPieces()[1]);
        board.getCell(2, 2).place(p1.getPieces()[2]);
    }
}