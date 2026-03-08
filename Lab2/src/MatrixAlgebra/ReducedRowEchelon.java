package MatrixAlgebra;

public class ReducedRowEchelon extends ReductionStrategy {
    @Override
    protected void rowReductionOperation(ReductionResult result, int pivotNumber, double pivotValue, int col) {
        for (int row = 0; row < result.matrix.rows; row++) {
            if (row == pivotNumber) {
                for (int j = col; j < result.matrix.cols; j++) {
                    result.matrix.set(result.permutation[row], j, result.matrix.get(result.permutation[row], j) / pivotValue);
                }
                continue;
            }
            if (row > pivotNumber) {
                double mulBy = -result.matrix.get(result.permutation[row], col);
                result.matrix.addRow(result.permutation[pivotNumber], result.permutation[row], mulBy, col);
            }
            if (row < pivotNumber) {
                double mulBy = -result.matrix.get(result.permutation[row], col) / pivotValue;
                result.matrix.addRow(result.permutation[pivotNumber], result.permutation[row], mulBy, col);

            }
        }
    }
}
