import java.util.List;

public class Parser {
    
    private List<Token> tokens;
    private int currentPosition = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // HELPER METHODS //

    // check
    private void check() {
        if (currentPosition >= tokens.size()) {
            throw new RuntimeException("No more tokens to parse.");
        }
    }

    // Semicolon
    private void semiColon() {
        expect(TokenType.SEMICOLON);
    }

    // Look ahead
    private Token peek() {
        return tokens.get(currentPosition);
    }

    // Consume and increment token
    private Token consume() {
        check(); // make sure there are more tokens
        return tokens.get(currentPosition++);
    }

    // Consume if matched to type
    private boolean match(TokenType type) {
        check();
        if (peek().getType() == type) {
            consume();
            return true;
        }
        return false;
    }

    // Must match expected token type and consume or prints error
    private void expect(TokenType type) {
        check();
        if (peek().getType() == type) {
            consume();        
        }
        else {
            throw new RuntimeException("Expected " + type + " but found " 
            + peek().getType() + " at position " + currentPosition);
        }
    }


    // TERMINAL METHODS
    // program, stmt_list, stmt, assignment, 
    // if_stmt, loop_stmt, logic_expr, logic_op, 
    // expr, term, factor, var, number, letter, digit

    public void parseProgram() {
        if (match(TokenType.PROGRAM)) {
            parseStmtList();
            if (!match(TokenType.END_PROGRAM)) {
                throw new RuntimeException("Must end with 'end_program.'");
            }
        }
        else {
            throw new RuntimeException("Must start with 'program'.");
        }
    }

    // parse statment list and check for correct tokens before parsing statment
    // <stmt_list> → { <stmt> ; } 
    public void parseStmtList() {
        check();

        while (peek().getType() == TokenType.VAR
            || peek().getType() == TokenType.IF
            || peek().getType() == TokenType.LOOP)
        {
            if (peek().getType() == TokenType.VAR) {
                parseStmt();
                semiColon();
            } else if (peek().getType() == TokenType.IF 
                || peek().getType() == TokenType.LOOP) 
            {
                parseStmt();
            }
        }
    }

    // parse statement and check it contains either token type
    // variable, if, or loop
    // if none are found - throws error
    public void parseStmt() {
        check();
        Token token = peek();
        TokenType type = token.getType();

        if (type == TokenType.VAR) {
            parseAssignment(); // handle variable assignment
        }
    
        else if (type == TokenType.IF) {
            parseIfStmt(); // handle if-statement
        }

        else if (type == TokenType.LOOP) {
            parseLoopStmt(); // handle loop statement
        }

        else {
            throw new RuntimeException("Syntax error at " + currentPosition + ".");
        }
    }

    // parse assignment grammar
    // <assignment> → <var> = <expr> 
    public void parseAssignment() {
        check();
        expect(TokenType.VAR);
        expect(TokenType.ASSIGN);
        parseExpr();
    }

    // <if_stmt> → if ( <logic_expr> ) <stmt_list> end_if 
    public void parseIfStmt() {
        check();
        expect(TokenType.IF);
        expect(TokenType.LEFT_PAREN); 
        parseLogicExpr(); //condition
        expect(TokenType.RIGHT_PAREN);
        parseStmtList();
        expect(TokenType.END_IF);
    }

    public void parseLoopStmt() {
        check();
        expect(TokenType.LOOP);
        expect(TokenType.LEFT_PAREN);
        parseAssignment(); //initialization
        expect(TokenType.COLON);
        expect(TokenType.VAR);
        expect(TokenType.RIGHT_PAREN);
        parseStmtList();
        expect(TokenType.END_LOOP);
    }

    public void parseLogicExpr() {
        check();
        expect(TokenType.VAR);
        parseLogicOp();
        
        if (peek().getType() == TokenType.VAR 
            || peek().getType() == TokenType.NUMBER) 
        {
            consume();
        }
        else {
            throw new RuntimeException("Expected VAR or NUMBER in logic expression at position " + currentPosition + ".");
        }
    }

    public Token parseLogicOp() {
        check();
        Token token = peek();
        TokenType type = token.getType();

        if (type == TokenType.EQUAL 
            || type == TokenType.NOT_EQ 
            || type == TokenType.GREATER 
            || type == TokenType.LESS 
            || type == TokenType.GTR_EQ 
            || type == TokenType.LESS_EQ) 
        {
            return consume();
        }
        else {
            throw new RuntimeException("Expected a logic operator at line " + currentPosition + ".");
        }
    }

    // <expr> → <term> { (+ | -) <term> } 
    public void parseExpr() {
        check();
        parseTerm();
        
        while (peek().getType() == TokenType.PLUS 
            || peek().getType() == TokenType.MINUS) 
        {
            consume();
            parseTerm();
        }
    }

    // <term> → <factor> { (  *  |  /  |  %  ) <factor> } 
    public void parseTerm() {
        check();

        parseFactor();

        while (peek().getType() == TokenType.MULTIPLY 
            || peek().getType() == TokenType.DIVIDE
            || peek().getType() == TokenType.MODULUS) 
        {
            consume();
            parseFactor();
        }
    }

     // <factor> → ( <expr> )  | <var>  | <number> 
    public void parseFactor() {
        check();

        if (peek().getType() == TokenType.VAR 
            || peek().getType() == TokenType.NUMBER) 
        {
            consume();
        }
        else if (peek().getType() == TokenType.LEFT_PAREN)
        {
            consume();
            parseExpr();
            expect(TokenType.RIGHT_PAREN);
        }
        else {
            throw new RuntimeException("Expected an expression, variable, or number at line " + currentPosition + ".");
        }
    }
}