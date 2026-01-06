import java.util.Arrays;

public class Matrix {
    private final int rows;
    private final int cols;
    private final float[][] data;

    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new float[rows][cols];
    }

    public Matrix(float[][] data) {
        this.rows = data.length;
        this.cols = data[0].length;
        this.data = new float[rows][cols];
        for (int i = 0; i < rows; i++) {
            this.data[i] = Arrays.copyOf(data[i], cols);
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public float get(int row, int col) {
        return data[row][col];
    }

    public void set(int row, int col, float value) {
        data[row][col] = value;
    }

    public Matrix add(Matrix other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Matrices must have the same dimensions for addition");
        }

        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.set(i, j, this.get(i, j) + other.get(i, j));
            }
        }
        return result;
    }

    public Matrix multiply(Matrix other) {
        if (this.cols != other.rows) {
            throw new IllegalArgumentException("Number of columns in the first matrix must be equal to the number of rows in the second matrix for multiplication");
        }

        Matrix result = new Matrix(this.rows, other.cols);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                float sum = 0;
                for (int k = 0; k < this.cols; k++) {
                    sum += this.get(i, k) * other.get(k, j);
                }
                result.set(i, j, sum);
            }
        }
        return result;
    }

    public Matrix multiply(float scalar) {
        Matrix result = new Matrix(this.rows, this.cols);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result.set(i, j, this.get(i, j) * scalar);
            }
        }
        return result;
    }


    //calculates the dot product
    public float dotProduct(Matrix other) {
        if (this.cols != other.rows) {
            throw new IllegalArgumentException("Number of columns in the first matrix must be equal to the number of rows in the second matrix.");
        }

        float result = 0;
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result += this.data[i][j] * other.data[j][i];
            }
        }

        return result;
    }

    public static Matrix normalize(Matrix matrix) {
        float[][] normalizedData = new float[matrix.data.length][matrix.data[0].length];
        for (int col = 0; col < matrix.data[0].length; col++) {
            // Calculate the length of the column vector
            float length = 0;
            for (int row = 0; row < matrix.data.length; row++) {
                length += matrix.data[row][col] * matrix.data[row][col];
            }
            length = (float) Math.sqrt(length);

            // Normalize the column vector
            for (int row = 0; row < matrix.data.length; row++) {
                normalizedData[row][col] = matrix.data[row][col] / length;
            }
        }
        return new Matrix(normalizedData);
    }




    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (float[] row : data) {
            sb.append(Arrays.toString(row)).append("\n");
        }
        return sb.toString();
    }
}