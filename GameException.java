package SystemDesign.TicTacToeGame;

public class GameException extends RuntimeException {
    public GameException(String message) {
        super("Game Exception " + message);
    }
}
