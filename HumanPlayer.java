package SystemDesign.TicTacToeGame;

public class HumanPlayer implements Player{

    private Symbol playerSymbol;
    private String playerName;
    private String playerType;

    public HumanPlayer(String playerName, Symbol playerSymbol, String playerType){
        this.playerName = playerName;
        this.playerSymbol = playerSymbol;
        this.playerType = playerType;
    }

    public Symbol getPlayerSymbol(){
        return this.playerSymbol;
    }
    

    @Override
    public void makeMove(MoveStrategy strategy) {
        throw new UnsupportedOperationException("Unimplemented method 'makeMove'");
    }
    
}
