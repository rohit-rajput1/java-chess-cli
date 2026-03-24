package com.chess.model;

// Represent a single square on the board.
// row: 0-7 (0=top, 7=bottom from array perspective)
// col: 0-7 (0=leftmost column 'a',7=rightmost column 'h')

public class Position {
    // In Java, final is a keyword used to restrict modifications (this cannot be changed further).
    public final int row;
    public final int col;

    public Position (int row, int col){
        /*
        `this` is a reference to the current object: It points to the object whose method/constructor is currently running
        */
        this.row = row;
        this.col = col;
    }

    // Check whether this position is within the 8x8 board.
    // We'll call this constantly to avoid ArrayIndexOutBoundsException.
    public boolean isValid(){
        return row >=0 && row <8 && col >=0 && col < 8;
    }

    /*
    What is @Override?
    - @Override is an annotation as it tells the compiler that this method is meant to override a method from the parent class.
    */

    // Two positions are equal if they point to the same square.
    // Java requires overriding  equals() to compare object contents, not just memory addresses (Which is what  == does by default)
    @Override
    public boolean equals(Object obj){
        
        // Step 1: Check if both are the exact same object (same memory)
        // Like: "Are these literally the same thing?"
        if (this == obj) return true;

        // Step 2: Check if the other object is even a Position
        // Like: "Is the other thing even the same type as me?"
        if(!(obj instanceof Position)) return false;

        // Step 3: Convert (cast) the object to Position
        // So we can access row and col
        Position other = (Position) obj;

        // Step 4: Compare the actual data
        // Like: "Do we have same row AND same column?"
        return this.row == other.row && this.col == other.col;
    }

    // What is hashCode()?
    // It returns a number (int) representing the object using in HashMap, HashSet etc.
    // Since on the board we have 64 squares so count become (0-63)
    @Override
    public int hashCode(){
        return 8*row+col; // unique number 0-63 for each square.
        /*
        | row | col | formula | result |
        | --- | --- | ------- | ------ |
        | 0   | 0   | 8*0 + 0 | 0      |
        | 0   | 1   | 8*0 + 1 | 1      |
        | 1   | 0   | 8*1 + 0 | 8      |
        | 7   | 7   | 8*7 + 7 | 63     |
        */        
    } 

    // Convert to chess notation like "e2" for display/debugging.
    // col 0='a', col 1='b', ... col 7='h'
    // row 7=rank 1, row 6=rank 2, ... row 0 = rank 8
    // toString() Convert Object -> readable string
    @Override
    public String toString(){
        char file = (char) ('a'+col); // Mapping
        /*
        | col | result |
        | --- | ------ |
        | 0   | 'a'    |
        | 1   | 'b'    |
        | 2   | 'c'    |
        | 7   | 'h'    |
        */
       int rank = 8 - row; // because chess board is reversed
       /*
        | row | rank |
        | --- | ---- |
        | 7   | 1    |
        | 6   | 2    |
        | 0   | 8    |
       */
        return "" + file +rank;
        // row =6 and col=4 , -> "e2".
    }
}
