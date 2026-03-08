package MatrixAlgebra;

import java.util.Arrays;
import java.util.Random;
import java.util.function.BiFunction;

public class Matrix {
    private final double[] data;
    int rows;
    int cols;

    public Matrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new RuntimeException("Wrong Matrix size");
        }
        this.rows = rows;
        this.cols = cols;
        data = new double[rows * cols];
    }

    public Matrix(double[][] d) {
        this.rows = d.length;
        int cols = 0;
        for (double[] row : d) {
            cols = Math.max(cols, row.length);
        }
        this.cols = cols;
        data = new double[this.rows * this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols && j < d[i].length; j++) {
                data[i * this.cols + j] = d[i][j];
            }
        }
    }

    public Matrix(Matrix m) {
        rows = m.rows;
        cols = m.cols;
        data = Arrays.copyOf(m.data, rows * cols);
    }

    static boolean isDoubleNearZero(double d) {
        return Math.abs(d) < 1e-8;
    }

    protected static Compatibility isCompatible(Matrix m1, Matrix m2) {
        if (m1.rows >= m2.rows && m1.cols >= m2.cols) {
            if (m1.rows % m2.rows == 0 && m1.cols % m2.cols == 0) {
                return Compatibility.LEFT;
            }
        }
        if (m1.rows <= m2.rows && m1.cols <= m2.cols) {
            if (m2.rows % m1.rows == 0 && m2.cols % m1.cols == 0) {
                return Compatibility.RIGHT;
            }
        }
        return Compatibility.NONE;
    }

    public static Matrix random(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new RuntimeException("Wrong Matrix size");
        }
        Matrix m = new Matrix(rows, cols);
        Random r = new Random();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m.set(i, j, r.nextDouble());
            }
        }
        return m;
    }

    public static Matrix eye(int n) {
        if (n <= 0) {
            throw new RuntimeException("Wrong Matrix size");
        }
        Matrix m = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            m.set(i, i, 1.0);
        }
        return m;
    }

    public double[][] asArray() {
        double[][] result = new double[this.rows][this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result[i][j] = this.get(i, j);
            }
        }
        return result;
    }

    public double get(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            throw new RuntimeException("Matrix index out of range");
        }
        return this.data[r * this.cols + c];
    }

    public void set(int r, int c, double value) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            throw new RuntimeException("Matrix index out of range");
        }
        this.data[r * this.cols + c] = value;
    }

    public String toString() {
        StringBuilder buf = new StringBuilder();
        buf.append("[");
        for (int i = 0; i < rows; i++) {
            buf.append("[");
            for (int j = 0; j < cols; j++) {
                buf.append(get(i, j));
                if (j != cols - 1) {
                    buf.append(", ");
                } else {
                    buf.append("]");
                }
            }
            if (i != rows - 1) {
                buf.append(", ");
            } else {
                buf.append("]");
            }
        }
        return buf.toString();
    }

    void reshape(int newRows, int newCols) {
        if (rows * cols != newRows * newCols) {
            throw new RuntimeException(String.format("%d x %d matrix can't be reshaped to %d x %d", rows, cols, newRows, newCols));
        }
        rows = newRows;
        cols = newCols;
    }

    public int[] shape() {
        return new int[]{rows, cols};
    }

    public Matrix elementwiseOperation(Matrix m, BiFunction<Double, Double, Double> op, BiFunction<Double, Double, Boolean> condition) {
        int resultRows, resultCols;
        switch (isCompatible(this, m)) {
            case Compatibility.LEFT:
                resultRows = rows;
                resultCols = cols;
                break;
            case Compatibility.RIGHT:
                resultRows = m.rows;
                resultCols = m.cols;
                break;
            default:
                throw new RuntimeException(String.format("%d x %d matrix can't be added to %d x %d", rows, cols, m.rows, m.cols));
        }

        Matrix result = new Matrix(resultRows, resultCols);
        for (int i = 0; i < resultRows; i++) {
            for (int j = 0; j < resultCols; j++) {
                double a = get(i % rows, j % cols);
                double b = m.get(i % m.rows, j % m.cols);
                if (condition.apply(a, b)) {
                    result.set(i, j, op.apply(a, b));
                } else {
                    throw new RuntimeException("Given operation cannot be performed on this matrices");
                }
            }
        }
        return result;
    }

    public Matrix elementwiseOperation(double x, BiFunction<Double, Double, Double> op, BiFunction<Double, Double, Boolean> condition) {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows * cols; i++) {
            if (condition.apply(data[i], x)) {
                result.data[i] = op.apply(data[i], x);
            } else {
                throw new RuntimeException("Given operation cannot be performed on this matrix");
            }
        }
        return result;
    }

    public Matrix add(Matrix m) {
        return elementwiseOperation(m, (Double a, Double b) -> a + b, (Double _, Double _) -> true);
    }

    public Matrix sub(Matrix m) {
        return elementwiseOperation(m, (Double a, Double b) -> a - b, (Double _, Double _) -> true);
    }

    public Matrix mul(Matrix m) {
        return elementwiseOperation(m, (Double a, Double b) -> a * b, (Double _, Double _) -> true);
    }

    public Matrix div(Matrix m) {
        return elementwiseOperation(m, (Double a, Double b) -> a / b, (Double _, Double b) -> !isDoubleNearZero(b));
    }

    public boolean eq(Matrix m) {
        if (rows != m.rows || cols != m.cols) {
            return false;
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!isDoubleNearZero(this.get(i, j) - m.get(i, j))) {
                    return false;
                }
            }
        }
        return true;
    }

    public Matrix add(double w) {
        return elementwiseOperation(w, (Double a, Double b) -> a + b, (Double _, Double _) -> true);
    }

    public Matrix sub(double w) {
        return elementwiseOperation(w, (Double a, Double b) -> a - b, (Double _, Double _) -> true);
    }

    public Matrix mul(double w) {
        return elementwiseOperation(w, (Double a, Double b) -> a * b, (Double _, Double _) -> true);
    }

    public Matrix div(double w) {
        return elementwiseOperation(w, (Double a, Double b) -> a / b, (Double _, Double b) -> !isDoubleNearZero(b));
    }

    public Matrix dot(Matrix m) {
        if (cols != m.rows) {
            throw new RuntimeException(String.format("%d x %d matrix can't be dot multiplied by %d x %d", rows, cols, m.rows, m.cols));
        }
        Matrix result = new Matrix(rows, m.cols);
        double partialResult;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < m.cols; j++) {
                partialResult = 0;
                for (int k = 0; k < m.rows; k++) {
                    partialResult += get(i, k) * m.get(k, j);
                }
                result.set(i, j, partialResult);
            }
        }
        return result;
    }

    public double frobenius() {
        double result = 0;
        for (double element : data) {
            result += element * element;
        }
        return Math.sqrt(result);
    }

    void addRow(int sourceRow, int destRow, double coefficient, int firstCol) {
        for (int i = firstCol; i < cols; i++) {
            double currentValue = this.get(destRow, i);
            double change = this.get(sourceRow, i) * coefficient;
            this.set(destRow, i, currentValue + change);
        }
    }

    protected int getMaxPivotRow(int col, int startRow, int[] rowPermutation) {
        double maxPivotAbs = Math.abs(this.get(rowPermutation[startRow], col));
        int maxPivotRow = startRow;

        for (int row = startRow; row < rows; row++) {
            if (Math.abs(this.get(rowPermutation[row], col)) > maxPivotAbs) {
                maxPivotAbs = Math.abs(this.get(rowPermutation[row], col));
                maxPivotRow = row;
            }
        }
        return maxPivotRow;
    }

    public double determinant() {
        if (rows != cols) {
            throw new RuntimeException("Only square matrices have a defined discriminant");
        }

        ReductionResult result = upperTriangularWithPermutation();
        Matrix m = result.matrix;
        int[] perm = result.permutation;

        double det = 1;
        for (int i = 0; i < rows; i++) {
            det *= m.get(perm[i], i);
        }
        int parity = (result.rowSwapsCount % 2 == 0) ? 1 : -1;
        return det * parity;
    }

    protected ReductionResult upperTriangularWithPermutation() {
        UpperTriangular reductor = new UpperTriangular();
        return reductor.reduce(this);
    }

    public ReductionResult reducedRowEchelonForm() {
        ReducedRowEchelon reductor = new ReducedRowEchelon();
        return reductor.reduce(this);
    }

    public Matrix applyRowPermutation(int[] permutation) {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.set(i, j, this.get(permutation[i], j));
            }
        }
        return result;
    }

    public Matrix augmentRight(Matrix m) {
        if (rows != m.rows) {
            throw new RuntimeException("Matrices of different row amounts cannot be augmented");
        }

        Matrix result = new Matrix(rows, cols + m.cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.set(i, j, this.get(i, j));
            }
            for (int j = 0; j < m.cols; j++) {
                result.set(i, j + cols, m.get(i, j));
            }
        }

        return result;
    }

    public Matrix columnsSlice(int firstCol, int pastLastCol) {
        Matrix result = new Matrix(rows, pastLastCol - firstCol);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < pastLastCol - firstCol; col++) {
                result.set(row, col, this.get(row, col + firstCol));
            }
        }
        return result;
    }

    public Matrix inv() {
        if (rows != cols) {
            throw new RuntimeException("Only square matrices are invertible");
        }
        Matrix id = Matrix.eye(rows);
        Matrix m = this.augmentRight(id);

        ReductionResult solution = m.reducedRowEchelonForm();
        Matrix result = solution.matrix;
        result = result.applyRowPermutation(solution.permutation);

        Matrix left = result.columnsSlice(0, cols);
        if (!left.eq(id)) {
            throw new RuntimeException("Matrix " + this + " is singular");
        }

        return result.columnsSlice(cols, 2 * cols);
    }

    public static Matrix solve(Matrix A, Matrix b) {
        if (A.rows != b.rows) {
            throw new RuntimeException("Coefficient matrix doesn't have the same number of rows as b");
        }
        Matrix id = Matrix.eye(A.rows);
        Matrix m = A.augmentRight(b);

        ReductionResult solution = m.reducedRowEchelonForm();
        Matrix result = solution.matrix;
        result = result.applyRowPermutation(solution.permutation);

        Matrix left = result.columnsSlice(0, A.cols);
        if (!left.eq(id)) {
            throw new RuntimeException("No unique solution exists.");
        }
        return result.columnsSlice(A.cols, A.cols + 1);
    }

    protected enum Compatibility {
        LEFT,
        RIGHT,
        NONE
    }
}
