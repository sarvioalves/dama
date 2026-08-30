package application;

import dama.DamaMatch;

public class Program {
    public static void main(String[] args) {

        DamaMatch chessMatch = new DamaMatch();
         UI.printBoard(chessMatch.getPieces());
    }
}