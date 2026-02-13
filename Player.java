package SystemDesign.TicTacToeGame;

public interface Player {
    public Symbol getPlayerSymbol();
    void makeMove(MoveStrategy strategy);    
}
