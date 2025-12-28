import java.util.Scanner;

/**
  * This class is part of the "Wyrmageddon" application. 
 * "Wyrmageddon" is a very simple, text based adventure game.  
 *
 * This parser reads user input and tries to interpret it as an "Adventure"
 * command. Every time it is called it reads a line from the terminal and
 * tries to interpret the line as a two word command. It returns the command
 * as an object of class Command.
 *
 * The parser has a set of known command words. It checks user input against
 * the known commands, and if the input is not one of the known commands, it
 * returns a command object that is marked as an unknown command.
 */

public class Parser {
    private CommandWords commands;  // holds all valid command words
    private Scanner reader;         // source of command input

    /**
     * create a parser to read from the terminal window.
     */
    public Parser() {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * @return the next command from the user.
     */
    public Command getCommand() {
        String inputLine;   // will hold the full input line
        String word1 = null; // first word of the command
        String word2 = null; // second word of the command
        String word3 = null; // third word of the command (used for give command)

        System.out.print("> ");     // print prompt for the user

        inputLine = reader.nextLine(); // get input from the user

        // find up to three words in the input line
        Scanner tokenizer = new Scanner(inputLine);
        if (tokenizer.hasNext()) {
            word1 = tokenizer.next();      // get the first word
            if (tokenizer.hasNext()) {
                word2 = tokenizer.next();  // get the second word
                if (tokenizer.hasNext()) {
                    word3 = tokenizer.next();  // get the third word
                    // any additional input is ignored
                }
            }
        }

        // now check whether the first word is a valid command
        if (commands.isCommand(word1)) {
            return new Command(word1, word2, word3); // create a command with all three parts
        } else {
            return new Command(null, word2, word3); // create a "null" command for unknown input
        }
    }

    /**
     * print out a list of valid command words.
     */
    public void showCommands() {
        commands.showAll(); // show all available commands to the player
    }
}

