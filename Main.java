import java.util.List;

public class Main {
    public static void main(String[] args) {
        String inputCode = """
            program
            value = 32;
            mod1 = 45;
            !x = 4;

            z = mod1 / value * (value % 7) + mod1;

            loop (i = 0 : value)
            z = z + mod1;
            end_loop

            if (z >= 50)
            newValue = 50 / mod1;
            x = mod1;
            end_if

            end_program
            """;

        Lexer lexer = new Lexer(inputCode); // create Lexer object name lexer that holds the incoming code
        List<Token> tokens = lexer.tokenize(); // create Token list called tokens that sends input code to the scanTokens() function

         for (Token token : tokens) { // outputs tokens that match a token from nextToken function
            System.out.println(token);
        } 

        /**Parser parser = new Parser(tokens);

        try {
            parser.parseProgram();
            System.out.println("Parsing completed successfully.");
        } catch (RuntimeException e) {
            System.out.println("Parsing error: " + e.getMessage());
        }**/

    }
}