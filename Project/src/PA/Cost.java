package PA;

import java.util.ArrayList;

/**
 * The Cost interface provides a method to calculate the cost based on
 * a row and a list of column values.
 */
public interface Cost {

    /**
     * Calculates the cost based on the provided row and columns.
     *
     * @param row the row number used in the cost calculation
     * @param columns the list of integer values representing columns used in the cost calculation
     * @return the calculated cost as an integer
     */
    public int calculateCost(int row, ArrayList<Integer> columns);
}
