package com.chess.model.pieces;

import com.chess.model.Color;
import com.chess.model.Position;
import java.util.List;

/*
 * ABSTRACT CLASS: Piece
 *
 * This is the base class (blueprint) for all chess pieces.
 *
 * You cannot create an object of this class directly:
 *     new Piece(...) → not allowed
 *
 * Instead, you create subclasses:
 *     King, Rook, Bishop, Pawn, etc.
 *
 * Reason:
 * Every piece has different movement logic, but they share
 * some common properties and behaviors.
 */
public abstract class Piece {

    // ----------------------------------------
    // COMMON PROPERTIES (shared by all pieces)
    // ----------------------------------------

    protected Color color;      // WHITE or BLACK
    protected boolean hasMoved; // Used for special rules (castling, pawn first move)

    // ----------------------------------------
    // CONSTRUCTOR
    // ----------------------------------------

    public Piece(Color color) {
        this.color = color;       // Assign the piece color
        this.hasMoved = false;    // Initially, no piece has moved
    }

    // ----------------------------------------
    // GETTERS / SETTERS
    // ----------------------------------------

    // Returns the color of the piece
    public Color getColor() {
        return color;
    }

    // Returns whether the piece has moved before
    public boolean hasMoved() {
        return hasMoved;
    }

    // Updates the moved status
    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }

    // ----------------------------------------
    // ABSTRACT METHODS (must be implemented)
    // ----------------------------------------

    /*
     * Each subclass must define its own symbol.
     * Example:
     * King → "♔"
     * Rook → "♖"
     */
    public abstract String getSymbol();

    /*
     * Returns all possible moves from a given position.
     *
     * Parameters:
     * - from  → current position of the piece
     * - board → 2D array representing the chess board
     *
     * Note:
     * This does not check for "check" conditions.
     * That logic will be added later.
     */
    public abstract List<Position> getPossibleMoves(Position from, Piece[][] board);

    // ----------------------------------------
    // HELPER METHODS (used by subclasses)
    // ----------------------------------------

    /*
     * FUNCTION: canMoveTo
     *
     * Purpose:
     * Checks whether a move to a target position is valid.
     *
     * Parameter:
     * - to → destination position (where the piece wants to go)
     *
     * Rules:
     * - If the square is empty → allowed
     * - If the square has an enemy piece → allowed (capture)
     * - If the square has a friendly piece → not allowed
     */
    protected boolean canMoveTo(Position to, Piece[][] board) {

        // Step 1: Check if position is inside board limits (0 to 7)
        if (!to.isValid()) return false;

        // Step 2: Get the piece at the target position
        Piece target = board[to.row][to.col];

        // Step 3: Validate move
        // Allowed if empty OR enemy piece
        return target == null || target.getColor() != this.color;
    }

    /*
     * FUNCTION: addSlidingMoves
     *
     * Purpose:
     * Used for pieces that move continuously in a direction:
     * - Rook (horizontal and vertical)
     * - Bishop (diagonal)
     * - Queen (both)
     *
     * It keeps moving step-by-step in a direction until:
     * - it reaches the edge of the board
     * - it encounters another piece
     *
     * Parameters:
     * - from   → starting position
     * - rowDir → row direction (-1, 0, +1)
     * - colDir → column direction (-1, 0, +1)
     * - board  → chess board
     * - moves  → list where valid moves are stored
     *
     * Direction examples:
     * Right  → (0, +1)
     * Left   → (0, -1)
     * Up     → (-1, 0)
     * Down   → (+1, 0)
     * Diagonal → (+1, +1), (-1, -1), etc.
     */
    protected void addSlidingMoves(
            Position from,
            int rowDir,
            int colDir,
            Piece[][] board,
            List<Position> moves) {

        // Start from the next position in the given direction
        int r = from.row + rowDir;
        int c = from.col + colDir;

        // Continue while inside the board
        while (r >= 0 && r < 8 && c >= 0 && c < 8) {

            Position pos = new Position(r, c);

            // Case 1: Empty square → add move and continue
            if (board[r][c] == null) {
                moves.add(pos);
            }

            // Case 2: Enemy piece → add move (capture) and stop
            else if (board[r][c].getColor() != this.color) {
                moves.add(pos);
                break;
            }

            // Case 3: Friendly piece → stop immediately
            else {
                break;
            }

            // Move further in the same direction
            r += rowDir;
            c += colDir;
        }
    }
}