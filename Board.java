package SystemDesign.TicTacToeGame;

import java.util.Arrays;
/**
 * This is a board
 */
public class Board {
    private int rows, columns;
    private Symbol [][] board;

    public Board(int rows, int columns){
        if(rows < 0 || columns < 0)
            throw new NegativeArraySizeException();
        this.rows = rows;
        this.columns = columns;
        this.board = new Symbol[rows][columns];
        // added by master branch

        // added by feature3 branch
        Arrays.fill(board, Symbol.EMPTY);
    }

    /**
     * Docs for isValidMove Method
     */
    public boolean isValidMove(int[] move){
        return board[move[0]][move[1]].equals(Symbol.EMPTY) ? true : false;
    }

    public void placeSymbol(int[] move, Symbol playerSymbol) {
        if(!isValidMove(move))
            throw new GameException("Invalid move, Already occupied");
        
        this.board[move[0]][move[1]] = playerSymbol;
        notifyPlayers();
    }
}
