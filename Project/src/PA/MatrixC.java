package PA;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * The {@code MatrixC} class represents a matrix of costs and implements a Singleton pattern.
 * It provides methods to calculate the cost based on specified rows and columns,
 * and to determine the minimum cost across columns.
 * 
 * <p>Methods:</p>
 * <ul>
 *     <li>{@link #calculateCost(int, ArrayList)}: returns the sum of the values of the matrix in the specified row and columns</li>
 *     <li>{@link #tMin()}: returns the sum of the minimum values of each column of the matrix</li>
 * </ul>
 * 
 * <p>Attributes:</p>
 * <ul>
 *     <li>{@code matrix}: the matrix of costs</li>
 *     <li>{@code rows}: the number of rows of the matrix</li>
 *     <li>{@code columns}: the number of columns of the matrix</li>
 * </ul>
 */
public class MatrixC implements Cost {

    /** The singleton instance of MatrixC */
    private static MatrixC matrixC;
    
    /** The matrix of costs */
    private int[][] matrix;
    
    /** The number of rows in the matrix */
    private int rows;
    
    /** The number of columns in the matrix */
    private int columns;
    
    /** The sum of the minimum values of each column */
    private double t_min;

    /**
     * Private constructor to initialize the matrix with random values.
     *
     * @param rows the number of rows in the matrix
     * @param columns the number of columns in the matrix
     */
    private MatrixC(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        matrix = new int[rows][columns];
        initializeMatrixRandom();
        tMin();
    }

    /**
     * Private constructor to initialize the matrix from a file.
     *
     * @param file the file containing the matrix data
     */
    private MatrixC(String file) {
        initializeMatrixFile(file);
        tMin();
    }

    /**
     * Returns the singleton instance of MatrixC.
     *
     * @return the singleton instance
     */
    public static MatrixC getInstance() {
        return matrixC;
    }

    /**
     * Returns the singleton instance of MatrixC, initializing it with the specified dimensions if not already created.
     *
     * @param rows the number of rows in the matrix
     * @param columns the number of columns in the matrix
     * @return the singleton instance
     */
    public static MatrixC getInstance(int rows, int columns) {
        if (matrixC == null) {
            matrixC = new MatrixC(rows, columns);
        }
        return matrixC;
    }

    /**
     * Returns the singleton instance of MatrixC, initializing it from the specified file if not already created.
     *
     * @param filename the file containing the matrix data
     * @return the singleton instance
     */
    public static MatrixC getInstance(String filename) {
        if (matrixC == null) {
            matrixC = new MatrixC(filename);
        }
        return matrixC;
    }

    /**
     * Calculates the sum of the minimum values of each column of the matrix.
     * The result is stored in the {@code t_min} attribute.
     */
    public void tMin() {
        int min_local;
        for (int j = 0; j < columns; j++) {
            min_local = matrix[0][j];
            for (int i = 0; i < rows; i++) {
                if (matrix[i][j] < min_local) {
                    min_local = matrix[i][j];
                }
            }
            this.t_min += min_local;
        }
        this.t_min = this.t_min / rows;
    }

    /**
     * Calculates the cost based on the specified row and columns.
     *
     * @param row the row to calculate the cost for
     * @param columns the list of columns to include in the cost calculation
     * @return the sum of the values of the matrix in the specified row and columns
     */
    public int calculateCost(int row, ArrayList<Integer> columns) {
        int cost = 0;
        for (int j = 0; j < columns.size(); j++) {
            cost += matrix[row][columns.get(j)];
        }
        return cost;
    }

    /**
     * Initializes the matrix with random values.
     */
    public void initializeMatrixRandom() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 9 + 1);
            }
        }
    }

    /**
     * Initializes the matrix from the specified file.
     *
     * @param filename the file containing the matrix data
     */
    public void initializeMatrixFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine();

            if (line == null) {
                throw new IOException("File is empty or only contains header line");
            }

            String[] dims = line.trim().split("\\s+");
            this.rows = Integer.parseInt(dims[0]);
            this.columns = Integer.parseInt(dims[1]);

            matrix = new int[rows][columns];

            for (int i = 0; i < rows; i++) {
                line = br.readLine();
                if (line == null) {
                    throw new IOException("File does not contain enough data");
                }
                String[] values = line.trim().split("\\s+");
                if (values.length != columns) {
                    throw new IOException("Inconsistent number of columns in the matrix");
                }
                for (int j = 0; j < columns; j++) {
                    matrix[i][j] = Integer.parseInt(values[j]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Returns the sum of the minimum values of each column.
     *
     * @return the sum of the minimum values of each column
     */
    public double getT_min() {
        return t_min;
    }

    /**
     * Sets the number of rows in the matrix.
     *
     * @param rows the number of rows
     */
    public void setRows(int rows) {
        this.rows = rows;
    }

    /**
     * Sets the number of columns in the matrix.
     *
     * @param columns the number of columns
     */
    public void setColumns(int columns) {
        this.columns = columns;
    }

    /**
     * Prints the matrix to the console for debugging purposes (not being used in the final version).
     */
    public void printMatrix() {
        System.out.print("   ");
        for (int j = 0; j < columns; j++) {
            System.out.print(j + " ");
        }
        System.out.println("");
        System.out.print("   ");
        for (int j = 0; j < columns; j++) {
            System.out.print("- ");
        }
        System.out.println("");
        for (int i = 0; i < rows; i++) {
            System.out.print(i + "| "); 
            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println("");
        }
    }

    /**
     * Returns the matrix of costs.
     *
     * @return the matrix of costs
     */
    public int[][] getMatrix() {
        return matrix;
    }
}
