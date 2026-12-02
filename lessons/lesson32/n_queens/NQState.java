import java.util.Arrays;

public class NQState {

    public int row;
    public int[] queens;

    public NQState(int N) {
        row = 0;
        queens = new int[N];
        Arrays.fill(queens, -1);
    }

    public NQState(int[] queens, int row) {
        this.queens = queens;
        this.row = row;
    }

    @Override
    public NQState clone() {
        return new NQState(queens.clone(), row);
    }

    @Override
    public String toString() {
        return Arrays.toString(queens) + ": " + row;
    }
}
