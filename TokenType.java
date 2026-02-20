enum TokenType {
    // Keywords
    PROGRAM, 
    END_PROGRAM, 
    IF, 
    END_IF, 
    LOOP, 
    END_LOOP,

    // Literals
    VAR,
    NUMBER,

    // Operators
    ASSIGN, 
    PLUS,
    MINUS,
    MULTIPLY,
    DIVIDE,
    MODULUS,
    EQUAL,
    NOT_EQ,
    GTR_EQ,
    LESS_EQ,
    GREATER,
    LESS,
    COLON,

    // Punctuation
    SEMICOLON,
    LEFT_PAREN, 
    RIGHT_PAREN,

    // Invalid input
    INVALID,
    
    // End of file
    EOF,
}
