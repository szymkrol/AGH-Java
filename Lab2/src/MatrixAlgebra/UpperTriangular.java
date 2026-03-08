package MatrixAlgebra;

public class UpperTriangular extends ReductionStrategy {
    @Override
    protected void rowReductionOperation(ReductionResult result, int pivotNumber, double pivotValue, int col) {
        for (int row = pivotNumber + 1; row < result.matrix.rows; row++) {
            double mulBy = -result.matrix.get(result.permutation[row], col) / pivotValue;
            result.matrix.addRow(result.permutation[pivotNumber], result.permutation[row], mulBy, col);
        }
    }
}
