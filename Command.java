/**
 * This class is part of the "Wyrmageddon" application. 
 * "Wyrmageddon" is a very simple, text based adventure game.  
 *
 * This class holds information about a command that was issued by the user.
 * A command currently consists of two strings: a command word and a second
 * word (for example, if the command was "take map", then the two strings
 * obviously are "take" and "map").
 * 
 * The way this is used is: Commands are already checked for being valid
 * command words. If the user entered an invalid command (a word that is not
 * known) then the command word is <null>.
 *
 * If the command had only one word, then the second word is <null>.
 
 */

public class Command {
    private String commandWord;
    private String secondWord;
    private String thirdWord; // added to support commands like 'give trader item'

    /**
     * create a command object. first, second, and third words must be supplied, but
     * any of them can be null depending on the command.
     * @param firstWord the first word of the command. null if the command
     *                  was not recognised.
     * @param secondWord the second word of the command.
     * @param thirdWord the third word of the command, used for commands like 'give'.
     */
    public Command(String firstWord, String secondWord, String thirdWord) {
        commandWord = firstWord;
        this.secondWord = secondWord;
        this.thirdWord = thirdWord; // store the third word
    }

    /**
     * return the command word (the first word) of this command. if the
     * command was not understood, the result is null.
     * @return the command word.
     */
    public String getCommandWord() {
        return commandWord;
    }

    /**
     * @return the second word of this command. returns null if there was no
     * second word.
     */
    public String getSecondWord() {
        return secondWord;
    }

    /**
     * @return the third word of this command. returns null if there was no
     * third word.
     */
    public String getThirdWord() {
        return thirdWord; // added to access the third word
    }

    /**
     * @return true if this command was not understood.
     */
    public boolean isUnknown() {
        return (commandWord == null);
    }

    /**
     * @return true if the command has a second word.
     */
    public boolean hasSecondWord() {
        return (secondWord != null);
    }

    /**
     * @return true if the command has a third word.
     */
    public boolean hasThirdWord() {
        return (thirdWord != null); // check if the third word exists
    }
}


