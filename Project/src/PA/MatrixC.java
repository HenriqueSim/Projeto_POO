package PA;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/*********************************************
 *  MatrixC.java
 * 
 * This class represents a matrix of costs that implements a Singleton pattern
 * 
 * Methods:
 * - getCost: returns the sum of the values of the matrix in the line and columns specified
 * - tMin: returns the sum of the minimum values of each collumn of the matrix
 * 
 * Attributes:
 * - matrix: the matrix of costs
 * - rows: the number of rows of the matrix
 * - columns: the number of columns of the matrix
 **********************************************/

public class MatrixC implements Cost{

    private static MatrixC matrixC;

    private int[][] matrix;
    private int rows;
    private int columns;
    private int t_min;

    private MatrixC(int rows,int columns) {
        this.rows = rows;
        this.columns = columns;
        matrix = new int[rows][columns];
        //initialize the matrix with random values
        initializeMatrixRandom();
        tMin();
    }

    private MatrixC(String file) {
        initializeMatrixFile(file);
        tMin();
    }


    public static MatrixC getInstance() {
        return matrixC;
    }

    public static MatrixC getInstance(int rows, int columns) {
        if (matrixC == null) {
            matrixC = new MatrixC(rows, columns);
        }
        return matrixC;
    }

    public static MatrixC getInstance(String filename) {
        if (matrixC == null) {
            matrixC = new MatrixC(filename);
        }
        return matrixC;
    }

    /*******Implementation of the tMin method from the Cost interface********\
    / Arguments: none
    / Return: the sum of the minimum values of each collumn of the matrix
    / Side effects: none
    / Complexity: O(n*m) where n is the number of rows and m is the number of columns
    /************************************************************************/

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
        this.t_min = this.t_min/rows;
    }

    /*******Implementation of the getCost method from the Cost interface********\
    / Arguments: a line and an array of columnspassed as parameters
    / Return: the sum of the values of the matrix in the line and columns specified
    / Side effects: none
    / Complexity: O(m) where m is the number of columns
    /***************************************************************************/
    public int calculateCost(int line, ArrayList<Integer> columns) {
        int cost = 0;
        for (int j = 0; j < columns.size(); j++) {
            cost += matrix[line][columns.get(j)];
        }
        return cost;
    }

    /*******Implementation of the initializeMatrixRandom method********\
     * Arguments: none
     * Return: none
     * Side effects: initializes the matrix with random values
     * *****************************************************************/

    public void initializeMatrixRandom() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 9 + 1);
            }
        }
    }

    /*******Implementation of the initializeMatrixFile method********\
     * 
     * 
     * 
     * 
     * *****************************************************************/

     public void initializeMatrixFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            // Skip the first line
            br.readLine();

            // Read the matrix data
            ArrayList<int[]> tempMatrix = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.trim().split("\\s+");
                System.out.println(values);
                int[] row = new int[values.length];
                for (int i = 0; i < values.length; i++) {
                    row[i] = Integer.parseInt(values[i]);
                }
                tempMatrix.add(row);
            }

            rows = tempMatrix.size();
            columns = tempMatrix.get(0).length;
            matrix = new int[rows][columns];
            for (int i = 0; i < rows; i++) {
                matrix[i] = tempMatrix.get(i);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getT_min() {
        return t_min;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public void setColumns(int columns) {
        this.columns = columns;
    }

    public void printMatrix(){
        System.out.print("   ");
        for (int j=0; j< columns; j++){
            System.out.print(j + " ");
        }
        System.out.println("");
        System.out.print("   ");
        for (int j=0; j< columns; j++){
            System.out.print("- ");
        }
        System.out.println("");
        for (int i=0; i < rows; i++){
            System.out.print(i + "| "); 
            for (int j=0; j < columns; j++){

                System.out.print(matrix[i][j]);
                System.out.print(" ");
            }
            System.out.println("");
        }
    }

    /*******Implementation of the getMatrix method from the Cost interface********\
     *  Arguments: none
     *  Return: the matrix of costs
     *  Side effects: none
     *****************************************************************************/

    public int[][] getMatrix() {
        return matrix;
    }

    
}
