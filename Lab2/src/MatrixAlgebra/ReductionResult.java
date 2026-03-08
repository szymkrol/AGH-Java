package MatrixAlgebra;

public class ReductionResult {
    public Matrix matrix;
    public int[] permutation;
    public int rowSwapsCount;

    public ReductionResult(Matrix matrix) {
        this.matrix = matrix;
        this.permutation = new int[matrix.rows];
        for (int i = 0; i < matrix.rows; i++) {
            permutation[i] = i;
        }
        this.rowSwapsCount = 0;
    }
}
