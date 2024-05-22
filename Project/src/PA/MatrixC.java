package PA;

/*********************************************
 *  MatrixC.java
 * 
 * This class represents a matrix of costs that implements a Singleton pattern
 * Methods:
 * 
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

    private MatrixC(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        matrix = new int[rows][columns];
        //initialize the matrix with random values
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 100);
            }
        }
    }


    public static MatrixC getInstance(int rows, int columns) {
        if (matrixC == null) {
            matrixC = new MatrixC(rows, columns);
        }
        return matrixC;
    }   

    /*******Implementation of the getMatrix method from the Cost interface********\
     *  Arguments: none
     *  Return: the matrix of costs
     *  Side effects: none
     * 
     * 
     *****************************************************************************/

    public int[][] getMatrix() {
        return matrix;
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
            min_local = this.matrix[0][j];
            for (int i = 0; i < rows; i++) {
                if (matrix[i][j] < min_local) {
                    min_local = matrix[i][j];
                }
            }
            this.t_min += min_local;
        }
        this.t_min = this.t_min/this.rows;
    }

    public int getT_min() {
        return t_min;
    }


    /*******Implementation of the getCost method from the Cost interface********\
    / Arguments: a line and an array of columnspassed as parameters
    / Return: the sum of the values of the matrix in the line and columns specified
    / Side effects: none
    / Complexity: O(m) where m is the number of columns
    /***************************************************************************/
    public int getCost(int line, int[] columns) {
        int cost = 0;
        for (int j = 0; j < columns.length; j++) {
            cost += matrix[line][columns[j]];
        }
        return cost;
    }

    
}
