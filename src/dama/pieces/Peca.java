package dama.pieces;

import boardgame.Board;
import dama.DamaPiece;
import dama.Color;

public class Peca extends DamaPiece {
    public Peca(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString(){
        return "P";
    }
}
