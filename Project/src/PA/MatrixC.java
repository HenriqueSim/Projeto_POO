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
    private String file; 

    private MatrixC(int rows,int columns) {
        this.rows = rows;
        this.columns = columns;
        matrix = new int[rows][columns];
        //initialize the matrix with random values
        if (file == null) {
            initializeMatrixRandom();
        }
        else {
            initializeMatrixFile();
        }
        //printMatrix();
        tMin();
    }

    public static MatrixC getInstance() {
        return matrixC;
    }

    public static MatrixC getInstance(int rows, int columns) {
        if (matrixC == null) {
            System.out.println("Creating matrix for the first time");
            matrixC = new MatrixC(rows, columns);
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

    public void initializeMatrixFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            // Skip the first line
            String line = br.readLine();

            if (line == null) {
                throw new IOException("File is empty or only contains header line");
            }

            // Read the second line to determine the number of columns
            line = br.readLine();
            if (line == null) {
                throw new IOException("File does not contain data");
            }

            // Split the first data line to determine the number of columns
            String[] firstDataLine = line.trim().split("\\s+");
            columns = firstDataLine.length;

            // Create a temporary list to hold matrix rows
            java.util.List<int[]> tempMatrix = new java.util.ArrayList<>();

            // Process the first data line
            int[] firstRow = new int[columns];
            for (int i = 0; i < columns; i++) {
                firstRow[i] = Integer.parseInt(firstDataLine[i]);
            }
            tempMatrix.add(firstRow);

            // Process remaining lines
            while ((line = br.readLine()) != null) {
                String[] data = line.trim().split("\\s+");
                if (data.length != columns) {
                    throw new IOException("Inconsistent number of columns in the matrix");
                }
                int[] row = new int[columns];
                for (int i = 0; i < columns; i++) {
                    row[i] = Integer.parseInt(data[i]);
                }
                tempMatrix.add(row);
            }

            // Set the rows count
            rows = tempMatrix.size();

            // Convert temporary list to 2D array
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

    public void setFile(String file) {
        this.file = file;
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
