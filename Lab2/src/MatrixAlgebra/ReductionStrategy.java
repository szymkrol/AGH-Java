package MatrixAlgebra;

abstract class ReductionStrategy {
    protected abstract void rowReductionOperation(ReductionResult result, int pivotNumber, double pivotValue, int col);

    public ReductionResult reduce(Matrix m) {
        ReductionResult result = new ReductionResult(new Matrix(m));
        int pivotNumber = 0, col = 0;

        while (pivotNumber < m.rows && col < m.cols) {
            int maxPivotRow = result.matrix.getMaxPivotRow(col, pivotNumber, result.permutation);

            double pivot = result.matrix.get(result.permutation[maxPivotRow], col);
            if (Matrix.isDoubleNearZero(pivot)) {
                col++;
                continue;
            }

            if (maxPivotRow != pivotNumber) {
                int tmp = result.permutation[pivotNumber];
                result.permutation[pivotNumber] = result.permutation[maxPivotRow];
                result.permutation[maxPivotRow] = tmp;
                result.rowSwapsCount++;
            }

            rowReductionOperation(result, pivotNumber, pivot, col);
            pivotNumber++;
            col++;
        }

        return result;
    }
}
