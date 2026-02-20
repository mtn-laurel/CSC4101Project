import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private String input;
    private int position;
    private char currentChar = 0;
    private int line = 1;

    public Lexer(String input) {
        this.input = input; 
        this.position = 0; // start from beginning
        this.currentChar = input.charAt(position); // hold current position
    }

    ////// HELPER METHODS

    // ERROR
    // throw error if input is invalid
    private void error() {
        throw new RuntimeException("Invalid character: " + currentChar);
    }

    // NEXT
    // move to next position over
    private void nextChar() {
        position++; 
        if (position >= input.length()) {
            currentChar = '\0'; // end of input 
        }
        else {
            currentChar = input.charAt(position);
        }
    }

    // WHITE SPACE
    // skip white space in input
    private void whiteSpace() {
        while (Character.isWhitespace(currentChar)) {
            if (currentChar == '\n') {
                line++; 
            }
            nextChar();
        }
    }



    // IDENTIFIER
    // builds the word / variable
    private Token variable() {

        if (!Character.isLetter(currentChar)) {
            throw new RuntimeException
            ("Variables names must begin with a letter. (line " + line + ").");
        }

        StringBuilder result = new StringBuilder();
        while (currentChar != '\0' && (Character.isLetterOrDigit(currentChar) || currentChar == '_')) {
            result.append(currentChar);
            nextChar();
        }

        String word = result.toString();

        switch (word) {
            case "program": return new Token(TokenType.PROGRAM, word, line);
            case "end_program": return new Token(TokenType.END_PROGRAM, word, line);
            case "if": return new Token(TokenType.IF, word, line);
            case "end_if": return new Token(TokenType.END_IF, word, line);
            case "loop": return new Token(TokenType.LOOP, word, line);
            case "end_loop": return new Token(TokenType.END_LOOP, word, line);
            default: return new Token(TokenType.VAR, word, line);
        }
    }

    // NUMBERS
    // Handle numbers
    private String number() {
        StringBuilder result = new StringBuilder();

        while (currentChar != '\0' && Character.isDigit(currentChar)) {
            result.append(currentChar);
            nextChar();
        }
        return result.toString();
    }
    
    // OPERATORS
    // Handle operators 
    private Token operators() {
        StringBuilder result = new StringBuilder();

        result.append(currentChar);
        nextChar();

        // check for multi-character operators
        if (currentChar == '=' || currentChar == '!' || currentChar == '>' || currentChar == '<') {
            result.append(currentChar);
            nextChar();
        }
        
        String operators = result.toString();
        switch (operators) {
            case "=": return new Token(TokenType.ASSIGN, operators, line);
            case "-": return new Token(TokenType.MINUS, operators, line);
            case "+": return new Token(TokenType.PLUS, operators, line);
            case "*": return new Token(TokenType.MULTIPLY, operators, line);
            case "/": return new Token(TokenType.DIVIDE, operators, line);
            case "%": return new Token(TokenType.MODULUS, operators, line);
            case "==": return new Token(TokenType.EQUAL, operators, line);
            case "!=": return new Token(TokenType.NOT_EQ, operators, line);
            case ">=": return new Token(TokenType.GTR_EQ, operators, line);
            case "<=": return new Token(TokenType.LESS_EQ, operators, line);
            case ">": return new Token(TokenType.GREATER, operators, line);
            case "<": return new Token(TokenType.LESS, operators, line);
            case ":": return new Token(TokenType.COLON, operators, line);
            default: return new Token(TokenType.INVALID, operators, line);
        }
    }

    // PUNCTUATION
    private Token punctuation() {
        StringBuilder result = new StringBuilder();

        result.append(currentChar);
        nextChar();

        String punctuation = result.toString();

        switch (punctuation) {
            case "(": return new Token(TokenType.LEFT_PAREN, punctuation, line);
            case ")": return new Token(TokenType.RIGHT_PAREN, punctuation, line);
            case ";": return new Token(TokenType.SEMICOLON, punctuation, line);
            default: return new Token(TokenType.INVALID, punctuation, line);
        }
    }

    // TOKENS
    public List<Token> tokenize() {

        List<Token> tokens = new ArrayList<>();

        while (currentChar != '\0') {
            // white space
            if (Character.isWhitespace(currentChar)) {
                whiteSpace();
                continue;
            }
            // letters
            else if (Character.isLetter(currentChar)) {
                tokens.add(variable());
            }
            // numbers 
            else if (Character.isDigit(currentChar)) {
                StringBuilder checkToken = new StringBuilder();
                int checkPos = position;
                // check if it is a valid number or if it is followed by letters/symbols
                while (checkPos < input.length() && (Character.isLetterOrDigit(input.charAt(checkPos)) || input.charAt(checkPos) == '_')) {
                    checkToken.append(input.charAt(checkPos));
                    checkPos++;                    
                }
                String tokenString = checkToken.toString();

                if (tokenString.matches("\\d+[a-zA-Z_]+" )) {
                    throw new RuntimeException("Invalid variable name at line " + line + ": " + tokenString + ". Must start with letter.");
                }

                // otherwise it is a valid number
                String num = number();
                tokens.add(new Token(TokenType.NUMBER, num, line));
                continue;
            }
            // operators
            else if ("=+-*/%<>:!".indexOf(currentChar) >= 0)  {
                tokens.add(operators());
                continue;
            }
            // punctuation
            else if ("();".indexOf(currentChar) >= 0) {
                tokens.add(punctuation());
                continue;
            }
            else {
                error(); 
            }
        
        }
        tokens.add(new Token(TokenType.EOF,null, line));
        return tokens;
    }
}


