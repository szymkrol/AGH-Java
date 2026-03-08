package MatrixAlgebra;

import static org.junit.Assert.*;

public class MatrixTest {

    @org.junit.Test
    public void matrixConstructFromDimensions() {
        Matrix m = new Matrix(1, 1);
        m.get(0, 0);
        assertEquals(0, m.get(0, 0), 1e-8);
        assertThrows(RuntimeException.class, () -> new Matrix(0, 0));
        assertThrows(RuntimeException.class, () -> new Matrix(1, 0));
        assertThrows(RuntimeException.class, () -> new Matrix(0, 1));
        assertThrows(RuntimeException.class, () -> new Matrix(-32, 0));
        m = new Matrix(4, 5);
        assertArrayEquals(new int[]{4, 5}, m.shape());
    }

    @org.junit.Test
    public void matrixConstructFromArray() {
        double[][] arr = new double[][]{{1, 2}, {2, 3}, {1, 2}};
        Matrix m = new Matrix(arr);
        assertEquals(1.0, m.get(0, 0), 1e-8);
        assertEquals(2.0, m.get(2, 1), 1e-8);
        arr = new double[][]{{1, 2}, {2}, {1, 2}};
        m = new Matrix(arr);
        assertEquals(0.0, m.get(1, 1), 1e-8);

    }

    @org.junit.Test
    public void matrixConstructFromMatrix() {
        for (int n = 1; n < 20; n++) {
            for (int k = 1; k < 20; k++) {
                Matrix m1 = Matrix.random(n, k);
                Matrix m2 = new Matrix(m1);
                assertEquals(m1.frobenius(), m2.frobenius(), 1e-8);
            }
        }
    }

    @org.junit.Test
    public void isDoubleNearZero() {
        assertTrue(Matrix.isDoubleNearZero(0.0));
        assertTrue(Matrix.isDoubleNearZero(-0.0));
        assertTrue(Matrix.isDoubleNearZero(0.0 + 1e-10));
        assertTrue(Matrix.isDoubleNearZero(0.0 - 1e-10));
    }

    @org.junit.Test
    public void random() {
        assertThrows(RuntimeException.class, () -> Matrix.random(0, 0));
        assertThrows(RuntimeException.class, () -> Matrix.random(1, 0));
        assertThrows(RuntimeException.class, () -> Matrix.random(0, 1));
        assertThrows(RuntimeException.class, () -> Matrix.random(-32, 0));
        for (int n = 1; n < 20; n++) {
            for (int k = 1; k < 20; k++) {
                Matrix m = Matrix.random(n, k);
                assertEquals(m.shape()[0], n);
                assertEquals(m.shape()[1], k);
                assertFalse(Matrix.isDoubleNearZero(m.frobenius()));
            }
        }
    }

    @org.junit.Test
    public void eye() {
        assertThrows(RuntimeException.class, () -> Matrix.eye(0));
        for (int n = 1; n < 100; n++) {
            Matrix m = Matrix.eye(n);
            assertTrue(Matrix.isDoubleNearZero(m.frobenius() - Math.sqrt(n)));
        }

        for (int n = 1; n < 100; n++) {
            Matrix m = Matrix.eye(n);
            assertTrue(Matrix.isDoubleNearZero(m.frobenius() - Math.sqrt(n)));

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (i == j) {
                        assertEquals(1.0, m.get(i, j), 1e-9);
                    } else {
                        assertEquals(0.0, m.get(i, j), 1e-9);
                    }
                }
            }
        }
    }

    @org.junit.Test
    public void asArray() {
        for (int i = 1; i < 100; i++) {
            Matrix m = Matrix.random(i, i);
            double[][] arr = m.asArray();
            for (int r = 0; r < i; r++) {
                for (int c = 0; c < i; c++) {
                    assertEquals(m.get(r, c), arr[r][c], 1e-8);
                }
            }
        }
        Matrix m = new Matrix(2, 2);
        m.set(0, 0, 1);
        m.set(0, 1, 2);
        m.set(1, 0, 3);
        m.set(1, 1, 4);
        double[][] arr = m.asArray();
        assertEquals(1, arr[0][0], 1e-8);
        assertEquals(2, arr[0][1], 1e-8);
        assertEquals(3, arr[1][0], 1e-8);
        assertEquals(4, arr[1][1], 1e-8);
    }

    @org.junit.Test
    public void get() {

        for (int i = 1; i < 100; i++) {
            Matrix m = Matrix.eye(i);
            for (int r = 0; r < i; r++) {
                for (int c = 0; c < i; c++) {
                    if (r == c) {
                        assertEquals(1.0, m.get(r, c), 1e-8);
                    } else {
                        assertEquals(0.0, m.get(r, c), 1e-8);
                    }
                }
            }
        }
        Matrix m = new Matrix(2, 2);
        m.set(0, 0, 1);
        m.set(0, 1, 2);
        m.set(1, 0, 3);
        m.set(1, 1, 4);
        assertEquals(1, m.get(0, 0), 1e-8);
        assertEquals(2, m.get(0, 1), 1e-8);
        assertEquals(3, m.get(1, 0), 1e-8);
        assertEquals(4, m.get(1, 1), 1e-8);
        double[][] arr = new double[][]{{1}};
        m = new Matrix(arr);
        Matrix finalM = m;
        assertThrows(RuntimeException.class, () -> finalM.get(1, 1));
        assertThrows(RuntimeException.class, () -> finalM.get(0, 1));
        assertThrows(RuntimeException.class, () -> finalM.get(1, 0));
        assertThrows(RuntimeException.class, () -> finalM.get(0, -1));

    }

    @org.junit.Test
    public void set() {
        Matrix w = new Matrix(5, 5);
        assertThrows(RuntimeException.class, () -> w.set(-1, 0, -1));
        assertThrows(RuntimeException.class, () -> w.set(6, 0, -1));
        assertThrows(RuntimeException.class, () -> w.set(0, 5, -1));
        assertThrows(RuntimeException.class, () -> w.set(5, 5, -1));
        for (int n = 1; n < 20; n++) {
            for (int k = 1; k < 20; k++) {
                Matrix m = Matrix.random(n, k);
                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < k; c++) {
                        m.set(r, c, 0.0);
                    }
                }
                assertTrue(Matrix.isDoubleNearZero(m.frobenius()));
                m = Matrix.random(n, k);
                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < k; c++) {
                        if (r == c) {
                            m.set(r, c, 1.0);
                        } else {
                            m.set(r, c, 0.0);
                        }
                    }
                }
                assertTrue(Matrix.isDoubleNearZero(m.frobenius() - Math.sqrt(Math.min(n, k))));
            }
        }
    }

    @org.junit.Test
    public void testToString() {
        for (int n = 1; n < 20; n++) {
            for (int k = 1; k < 20; k++) {
                Matrix m = Matrix.random(n, k);
                String s = m.toString();
                s = s.replaceAll("(\\[|\\]|\\s)+", "");
                String[] t = s.split(",");
                assertEquals(n * k, t.length);
                for (int ni = 0; ni < n; ni++) {
                    for (int ki = 0; ki < k; ki++) {
                        assertEquals(Double.parseDouble(t[ni * k + ki]), m.get(ni, ki), 1e-8);
                    }
                }
                s = m.toString();
                int countComma = 0, countOpen = 0, countClose = 0;
                for (char c : s.toCharArray()) {
                    if (c == ',') {
                        countComma++;
                    } else if (c == '[') {
                        countOpen++;
                    } else if (c == ']') {
                        countClose++;
                    }
                }
                assertEquals((n - 1) + n * (k - 1), countComma);
                assertEquals(n + 1, countOpen);
                assertEquals(n + 1, countClose);
            }
        }
    }

    @org.junit.Test
    public void reshape() {
        for (int n = 1; n < 20; n++) {
            for (int k = 1; k < 20; k++) {
                Matrix m = Matrix.random(n, k);
                double f = m.frobenius();
                m.reshape(k, n);
                assertEquals(m.shape()[0], k);
                assertEquals(m.shape()[1], n);
                assertEquals(f, m.frobenius(), 1e-8);
                m.get(k - 1, n - 1);
            }
        }

        for (int n = 1; n < 20; n++) {
            for (int k = 1; k < 20; k++) {
                Matrix m = new Matrix(n, k);
                for (int ni = 1; ni < 20; ni++) {
                    for (int ki = 0; ki < 20; ki++) {
                        if (ki * ni != k * n) {
                            int finalNi = ni;
                            int finalKi = ki;
                            assertThrows(RuntimeException.class, () -> m.reshape(finalNi, finalKi));
                        }
                    }
                }
            }
        }

        double[][] arr = new double[][]{{1, 2}, {2, 3}, {1, 2}};
        Matrix m = new Matrix(arr);
        m.reshape(1, 6);
        assertThrows(RuntimeException.class, () -> m.get(1, 1));
    }

    @org.junit.Test
    public void shape() {
        Matrix m = new Matrix(2, 3);
        assertEquals(2, m.shape()[0]);
        assertEquals(3, m.shape()[1]);
        for (int i = 1; i < 20; i++) {
            m = new Matrix(i, 30 - i);
            assertEquals(i, m.shape()[0]);
            assertEquals(30 - i, m.shape()[1]);
        }

    }

    @org.junit.Test
    public void add() {
        double[][] arr1 = new double[][]{{1, 2}, {3, 4}};
        double[][] arr2 = new double[][]{{5, 6}, {0, 0}};
        Matrix m1 = new Matrix(arr1);
        Matrix m2 = new Matrix(arr2);
        Matrix m3 = m1.add(m2);
        assertEquals(m3.frobenius(), Math.sqrt(125), 1e-8);
        for (int i = 1; i < 20; i++) {
            Matrix m = Matrix.eye(i);
            m = m.add(m);
            assertEquals(2 * Math.sqrt(i), m.frobenius(), 1e-8);
        }
        for (int i = 1; i < 20; i++) {
            m1 = Matrix.random(i, i);
            m2 = Matrix.random(2 * i, i);
            Matrix _ = Matrix.random(i, 2 * i);
            Matrix _ = m1.add(m2);
            Matrix _ = m1.add(m2);
        }
        for (int i = 3; i < 20; i++) {
            m1 = Matrix.random(i, i);
            m2 = Matrix.random(i + 1, i);
            Matrix finalM = m1;
            Matrix finalM1 = m2;
            assertThrows(RuntimeException.class, () -> finalM.add(finalM1));
        }
    }

    @org.junit.Test
    public void sub() {
        Matrix m1 = Matrix.eye(5);
        Matrix m = m1.sub(m1);
        assertEquals(0.0, m.frobenius(), 1e-8);

        for (int i = 1; i < 20; i++) {
            m = Matrix.eye(i);
            m = m.sub(m);
            assertEquals(0.0, m.frobenius(), 1e-8);
        }
        for (int i = 1; i < 20; i++) {
            m1 = Matrix.random(i, i);
            Matrix m2 = Matrix.random(2 * i, i);
            Matrix _ = Matrix.random(i, 2 * i);
            Matrix _ = m1.sub(m2);
            Matrix _ = m1.sub(m2);
        }
        for (int i = 3; i < 20; i++) {
            m1 = Matrix.random(i, i);
            Matrix m2 = Matrix.random(i + 1, i);
            Matrix finalM = m1;
            assertThrows(RuntimeException.class, () -> finalM.sub(m2));
        }
    }

    @org.junit.Test
    public void mul() {
        for (int i = 1; i < 20; i++) {
            Matrix m = Matrix.eye(i);
            m = m.mul(m);
            assertEquals(Math.sqrt(i), m.frobenius(), 1e-8);
        }

        for (int i = 1; i < 20; i++) {
            Matrix m = Matrix.eye(i);
            m = m.mul(m);
            assertEquals(Math.sqrt(i), m.frobenius(), 1e-8);
        }
        for (int i = 1; i < 20; i++) {
            Matrix m1 = Matrix.random(i, i);
            Matrix m2 = Matrix.random(2 * i, i);
            Matrix _ = Matrix.random(i, 2 * i);
            Matrix _ = m1.mul(m2);
            Matrix _ = m1.sub(m2);
        }

        for (int i = 1; i < 20; i++) {
            Matrix m1 = Matrix.random(i, 30 - i);
            Matrix m2 = m1.mul(-1);
            Matrix m3 = m1.add(m2);
            assertEquals(0.0, m3.frobenius(), 1e-8);
        }

        for (int i = 3; i < 20; i++) {
            Matrix m1 = Matrix.random(i, i);
            Matrix m2 = Matrix.random(i + 1, i);
            assertThrows(RuntimeException.class, () -> m1.mul(m2));
        }

        for (int i = 2; i < 10; i++) {
            Matrix m1 = Matrix.random(i, 2 * i);
            Matrix m2 = Matrix.random(3 * i, 2 * i);
            Matrix result = m1.mul(m2);
            int[] size = new int[]{3 * i, 2 * i};
            assertArrayEquals(size, result.shape());
        }
    }

    @org.junit.Test
    public void div() {
        for (int i = 2; i < 20; i++) {
            Matrix m = Matrix.eye(i);
            assertThrows(RuntimeException.class, () -> m.div(m));
        }

        for (int i = 1; i < 20; i++) {
            Matrix m = Matrix.random(i, i);
            Matrix result = m.div(m);
            assertEquals(i, result.frobenius(), 1e-8);
        }

    }

    @org.junit.Test
    public void eq() {
        for (int i = 1; i < 200; i++) {
            Matrix m = Matrix.random(i, i);
            assertTrue(m.eq(m));
        }

        for (int i = 1; i < 200; i++) {
            Matrix m = Matrix.random(200 - i, i);
            assertTrue(m.eq(m));
        }

        for (int i = 1; i < 200; i++) {
            Matrix m = Matrix.random(200 - i, i);
            Matrix k = Matrix.random(200 - i, i);
            assertTrue(!m.eq(k) || k.eq(m));
        }

        for (int i = 1; i < 200; i++) {
            Matrix m = Matrix.eye(i);
            assertTrue(m.eq(m));
        }

        for (int i = 1; i < 200; i++) {
            Matrix m = Matrix.eye(i);
            Matrix k = Matrix.eye(201 - i);
            assertFalse(m.eq(k));
            assertFalse(m.eq(k));
        }
    }

    @org.junit.Test
    public void testAdd() {
        for (int i = 1; i < 20; i++) {
            Matrix m = new Matrix(i, i);
            m = m.add(1);
            assertEquals(i, m.frobenius(), 1e-8);
            m = m.add(0.0);
            assertEquals(i, m.frobenius(), 1e-8);
            m = m.add(-1.0);
            assertEquals(0, m.frobenius(), 1e-8);
        }
    }

    @org.junit.Test
    public void testSub() {
        for (int i = 1; i < 20; i++) {
            Matrix m = new Matrix(i, i);
            m = m.sub(1);
            assertEquals(i, m.frobenius(), 1e-8);
            m = m.sub(0.0);
            assertEquals(i, m.frobenius(), 1e-8);
            m = m.sub(-1.0);
            assertEquals(0, m.frobenius(), 1e-8);
        }
    }

    @org.junit.Test
    public void testMul() {
        for (int i = 1; i < 20; i++) {
            Matrix m = new Matrix(i, i);
            m = m.mul(1);
            assertEquals(0, m.frobenius(), 1e-8);
            m = Matrix.random(i, i).mul(0.0);
            assertEquals(0, m.frobenius(), 1e-8);
        }
    }

    @org.junit.Test
    public void testDiv() {
        for (int i = 1; i < 20; i++) {
            Matrix m = Matrix.eye(i);
            m = m.mul(6);
            m = m.div(3);
            assertEquals(2 * Math.sqrt(i), m.frobenius(), 1e-8);
            Matrix finalM = m;
            assertThrows(RuntimeException.class, () -> finalM.div(0));
        }
    }

    @org.junit.Test
    public void dot() {
        for (int i = 1; i < 200; i++) {
            Matrix id = Matrix.eye(i);
            Matrix result = id.dot(id);
            assertTrue(Matrix.isDoubleNearZero(result.frobenius() - Math.sqrt(i)));
            assertTrue(result.eq(id));
        }

        for (int i = 1; i < 30; i++) {
            Matrix a = Matrix.random(i, i);
            Matrix b = Matrix.random(i, i);
            assertTrue("There is no equality of determinants of: " + a.dot(b).toString() + a + b, Matrix.isDoubleNearZero(a.determinant() * b.determinant() - a.dot(b).determinant()));
        }

        Matrix m = Matrix.random(5, 10);
        Matrix k = Matrix.random(5, 10);
        assertThrows(RuntimeException.class, () -> m.dot(k));
    }

    @org.junit.Test
    public void frobenius() {
        double[][] d = new double[][]{{1, 2}, {2, 3}, {1, 4}};
        Matrix m = new Matrix(d);
        assertEquals(m.frobenius(), Math.sqrt(35), 1e-8);
    }

    @org.junit.Test
    public void determinant() {
        for (int i = 1; i < 200; i++) {
            Matrix m = Matrix.eye(i);
            assertEquals(1, m.determinant(), 0.0);
        }
        Matrix m = Matrix.random(5, 7);
        assertThrows(RuntimeException.class, m::determinant);
    }

    @org.junit.Test
    public void inv() {
        for (int i = 1; i < 100; i++) {
            Matrix m = Matrix.random(i, i);
            if (!Matrix.isDoubleNearZero(m.determinant())) {
                assertTrue("Matrix: " + m + " inverse:" + m.inv().toString(), Matrix.isDoubleNearZero(Math.sqrt(i) - (m.inv().dot(m).frobenius())));
            }
        }
        Matrix m = Matrix.random(5, 4);
        assertThrows(RuntimeException.class, m::inv);
        Matrix k = new Matrix(5, 5);
        assertThrows(RuntimeException.class, k::inv);
    }

    @org.junit.Test
    public void solve() {
        for (int i = 1; i < 30; i++) {
            Matrix A = Matrix.eye(i);
            Matrix b = Matrix.random(i, 1);
            Matrix x = Matrix.solve(A, b);
            assertTrue(x.eq(b));
        }

        for (int i = 1; i < 30; i++) {
            Matrix A = Matrix.random(i, i);
            Matrix b = Matrix.random(i, 1);
            Matrix x = Matrix.solve(A, b);
            assertTrue(b.eq(A.dot(x)));
        }

        for (int i = 10; i < 30; i++) {
            Matrix A = Matrix.random(i, i);
            Matrix b = Matrix.random(i - 3, 1);
            assertThrows(RuntimeException.class, () -> Matrix.solve(A, b));
        }

        Matrix m = new Matrix(5, 5);
        Matrix x = Matrix.random(5, 1);
        assertThrows(RuntimeException.class, () -> Matrix.solve(m, x));
    }
}