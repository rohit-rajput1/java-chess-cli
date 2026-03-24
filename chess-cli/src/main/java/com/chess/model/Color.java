package com.chess.model;

/*
An enum is a fixed set of named constants.
Here:
We will use it for piece color - it can only be WHITE or BLACK.
Much safer than using a String like "white" (typos would cause bugs).
*/

public enum Color {
    WHITE,
    BLACK;

    // Handy helper - returns the opposite color.
    // We'll use this constantly when switching turns.
    public Color opposite(){
        // this refers to the current object (current enum value).
        return this == WHITE ? BLACK : WHITE; // condition ? value_if_true : value_if_false;
        // If current color = WHITE, then this == WHITE -> True.
        // If current color = BLACK, then this == WHITE -> False.

        /*
        if (this == WHITE) {
            return BLACK;
        } else {
        return WHITE;
        }
        */
    }
}

/*
What's an enum?
- Think of it as a special class that has exactly the values you list. `Color.WHITE` and `Color.BLACK` are the only two possible values — Java enforces this at compile time.
*/