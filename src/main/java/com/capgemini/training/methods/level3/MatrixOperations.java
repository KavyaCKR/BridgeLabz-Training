package com.capgemini.training.methods.level3;

class MatrixOperations {
    public static double[][] createMatrix(int rows, int columns) {
        double[][] matrix = new double[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 9) + 1;
            }
        }

        return matrix;
    }

    public static double[][] add(double[][] a, double[][] b) {
        int rows = a.length;
        int columns = a[0].length;
        double[][] result = new double[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }

    public static double[][] subtract(double[][] a, double[][] b) {
        int rows = a.length;
        int columns = a[0].length;
        double[][] result = new double[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }

        return result;
    }

    public static double[][] multiply(double[][] a, double[][] b) {
        double[][] result = new double[a.length][b[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    public static double[][] transpose(double[][] matrix) {
        double[][] result = new double[matrix[0].length][matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }

    public static double determinant(double[][] m) {
        if (m.length == 2) {
            return m[0][0] * m[1][1] - m[0][1] * m[1][0];
        }

        if (m.length == 3) {
            return m[0][0] * (m[1][1] * m[2][2]
                    - m[1][2] * m[2][1])
                    - m[0][1] * (m[1][0] * m[2][2]
                    - m[1][2] * m[2][0])
                    + m[0][2] * (m[1][0] * m[2][1]
                    - m[1][1] * m[2][0]);
        }

        return 0;
    }

    public static double[][] inverse(double[][] m) {
        int n = m.length;
        double det = determinant(m);

        if (Math.abs(det) < 0.000001) {
            return null;
        }

        double[][] result = new double[n][n];

        if (n == 2) {
            result[0][0] = m[1][1] / det;
            result[0][1] = -m[0][1] / det;
            result[1][0] = -m[1][0] / det;
            result[1][1] = m[0][0] / det;
        } else if (n == 3) {
            result[0][0] = (m[1][1] * m[2][2] - m[1][2] * m[2][1]) / det;
            result[0][1] = (m[0][2] * m[2][1] - m[0][1] * m[2][2]) / det;
            result[0][2] = (m[0][1] * m[1][2] - m[0][2] * m[1][1]) / det;

            result[1][0] = (m[1][2] * m[2][0] - m[1][0] * m[2][2]) / det;
            result[1][1] = (m[0][0] * m[2][2] - m[0][2] * m[2][0]) / det;
            result[1][2] = (m[0][2] * m[1][0] - m[0][0] * m[1][2]) / det;

            result[2][0] = (m[1][0] * m[2][1] - m[1][1] * m[2][0]) / det;
            result[2][1] = (m[0][1] * m[2][0] - m[0][0] * m[2][1]) / det;
            result[2][2] = (m[0][0] * m[1][1] - m[0][1] * m[1][0]) / det;
        }

        return result;
    }

    public static void display(double[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%8.2f", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int size = 3;

        double[][] a = createMatrix(size, size);
        double[][] b = createMatrix(size, size);

        System.out.println("Matrix A:");
        display(a);

        System.out.println("Matrix B:");
        display(b);

        System.out.println("Addition:");
        display(add(a, b));

        System.out.println("Subtraction:");
        display(subtract(a, b));

        System.out.println("Multiplication:");
        display(multiply(a, b));

        System.out.println("Transpose of A:");
        display(transpose(a));

        System.out.println("Determinant of A: " + determinant(a));

        double[][] inverseA = inverse(a);

        if (inverseA == null) {
            System.out.println("Inverse does not exist");
        } else {
            System.out.println("Inverse of A:");
            display(inverseA);
        }
    }
}

