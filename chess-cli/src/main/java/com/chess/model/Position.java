package com.chess.model;

/*
 * CLASS: Position
 *
 * Represents a single square on the chess board.
 *
 * Board mapping (array perspective):
 * - row: 0 to 7  → 0 = top, 7 = bottom
 * - col: 0 to 7  → 0 = 'a', 7 = 'h'
 *
 * Example:
 * (row=6, col=4) → "e2"
 */
public class Position {

    /*
     * 'final' means the value cannot be changed after initialization.
     * Once a Position is created, its row and col are immutable.
     *
     * This is good design because:
     * - Position should not change after creation
     * - Prevents bugs in movement logic
     */
    public final int row;
    public final int col;

    /*
     * CONSTRUCTOR
     *
     * 'this' refers to the current object being created.
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /*
     * METHOD: isValid
     *
     * Checks whether this position is inside the 8x8 board.
     *
     * This prevents ArrayIndexOutOfBoundsException when accessing board[row][col].
     */
    public boolean isValid() {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    /*
     * @Override
     *
     * Indicates that this method overrides a method from Object class.
     *
     * equals() is used to compare CONTENT of objects (not memory reference).
     */
    @Override
    public boolean equals(Object obj) {

        // Step 1: Same memory reference → definitely equal
        if (this == obj) return true;

        // Step 2: Check type
        // If obj is null OR not a Position → not equal
        if (!(obj instanceof Position)) return false;

        // Step 3: Cast to Position
        Position other = (Position) obj;

        // Step 4: Compare actual data
        return this.row == other.row && this.col == other.col;
    }

    /*
     * METHOD: hashCode
     *
     * Used in HashMap, HashSet, etc.
     *
     * RULE:
     * If two objects are equal (equals returns true),
     * they MUST have the same hashCode.
     *
     * Since board has 64 squares:
     * This creates a unique number from 0 to 63.
     */
    @Override
    public int hashCode() {
        return 8 * row + col;
        /* 
        | row | col | formula | result | 
        | --- | --- | ------- | ------ | 
        | 0   | 0   | 8*0 + 0 | 0      | 
        | 0   | 1   | 8*0 + 1 | 1      | 
        | 1   | 0   | 8*1 + 0 | 8      | 
        | 7   | 7   | 8*7 + 7 | 63     | 
        */
    }

    /*
     * METHOD: toString
     *
     * Converts Position into chess notation (for display/debugging).
     *
     * Mapping:
     * col: 0 → 'a', 1 → 'b', ..., 7 → 'h'
     * row: 7 → rank 1, ..., 0 → rank 8
     *
     * Example:
     * (row=6, col=4) → "e2"
     */
    @Override
    public String toString() {

        // Convert column to file (a-h)
        char file = (char) ('a' + col);

        /*
         * Examples:
         * col=0 → 'a'
         * col=1 → 'b'
         * col=7 → 'h'
         */

        // Convert row to rank (1-8)
        int rank = 8 - row;

        /*
         * Examples:
         * row=7 → 1
         * row=6 → 2
         * row=0 → 8
         */

        return "" + file + rank;
    }
}