/**********************************************************
 * Defines the search space for the Knight's Tour Puzzle
 * 
 * Given a NxN chessboard, and a starting square,
 *   find a sequence of knight moves that will reach every square
 * 
 * This contains methods for implementing the search space
 * -- initialState() -> s
 * -- isSolution(s) -> boolean
 * -- getValidMoves(s) -> { Square }
 * -- applyMove(s, square) 
 * -- undoMove(s, square)
 **********************************************************/
import java.util.ArrayList;

public class KTStateSpace {
    private final int N;

    // Defines the search space of the given size N
    public KTStateSpace(int N) {
        this.N = N;
    }

    // Returns the initial state (knight in top-left corner)
    public KTState initialState() {

    }

    // Returns true if all squares were visited
    public boolean isSolution(KTState state) {

    }

    // Returns a list of valid knight moves in the given square
    public Iterable<Square> getValidMoves(KTState state) {

    }

    // Moves the knight to the given square 
    public void applyMove(KTState state, Square move) {

    }

    // Undoes the most recent knight move 
    public void undoMove(KTState state, Square move) {

    }
}
