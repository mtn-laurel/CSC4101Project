public class Token {
    
    final TokenType type; // type of token
    final String lexeme; // text from source code
    final int line; // line number where token appears
    
    public Token(TokenType type, String lexeme, int line) {
        this.type = type;
        this.lexeme = lexeme;
        this.line = line;
    }

    // constructors 
    public TokenType getType() {
        return type;
    }

    public String getLexeme() {
        return lexeme;
    }

    public int getLine() {
        return line;
    }
    

    // for debugging
    @Override

    public String toString() {
        return type + " " + lexeme + " (line " + line + ")";
    }
    
}