package SystemDesign.TicTacToeGame;

import java.util.Scanner;

public class HumanPlayerMoveStrategy implements MoveStrategy{

    private Player player;

    public int[] getUserInput(){
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int [] move = new int[]{row, col};
        sc.close();
        return move;
    }


    @Override
    public void makeMove(Board board) {
        int[] move = null;
        do{
            move = getUserInput();
        } while(!board.isValidMove(move));
        
        board.placeSymbol(move, this.player.getPlayerSymbol());
    }
    
}
