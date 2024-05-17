package PA;

public class MatrixC {

    private int[][] matrix;
    private int rows;
    private int columns;

    public MatrixC(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        matrix = new int[rows][columns];
    }

    public MatrixC(int[][] matrix) {
        this.matrix = matrix;
        this.rows = matrix.length;
        this.columns = matrix[0].length;
    }
    
}
