package com.company.core.strings;

@SuppressWarnings("StringConcatenationInLoop")
public class StringHelpers {

    /**
     *      Shortens a string to a specified length. The second argument being the specified length.
     *
     * @param source The given string
     * @param maxLength The length of the new string
     * @return A string that represents the string being abbreviated
     *
     * @author Alexander Tsvetanov
     */
    public static String abbreviate(String source, int maxLength) {
        String result = "";
        char[] sourceAsCharArray = source.toCharArray();
        for (int i = 0; i <maxLength ; i++) {
            result+=sourceAsCharArray[i];
        }
        return result+"...";
    }

    /**
     * Capitalizes a string changing the first character to title case. No other characters are changed. If source is empty returns empty string.
     *
     * @param source String - The string to modify
     * @return String - The capitalized string or empty string if source is empty
     *
     * @author Telma Ivanova
     */
    public static String capitalize(String source) {
        char[] word = source.toCharArray();
        if (word.length == 0) {
            return source;
        }

        word[0] -= 32;
        return new String(word);
    }

    public static String concat(String string1, String string2) {
        return null;
    }
    /**
     * Concatenates <code>string1</code> to the end of <code>string2</code>.
     *
     * @param string1 The left part of the new string
     * @param string2 The right part of the new string
     * @return A string that represents the concatenation of string1 followed by string2's characters.
     *
     * @author Alexander Tsvetanov
     */
    public static String concat(String string1, String string2) {

        return string1+string2;
    }
    /**
     * Checks for matches with a given needle.
     *
     * @param source The given string wherein the checks happen.
     * @param symbol The symbol which will be searched in the param source.
     * @return a boolean which represents a boolean state: weather a mach has been found in the source.
     *
     * @author Alexander Tsvetanov
     */
    public static boolean contains(String source, char symbol) {
        char[] sourceAsCharArray = source.toCharArray();
        for (int i = 0; i < source.length(); i++) {
            if (sourceAsCharArray[i]==symbol){
                return true;
            }
        }
        return false;
    }
    /**
     * Checks for a specified char at the edn of a string.
     *
     * @param source The given string wherein the checks happen.
     * @param target The symbol which will be searched in the param source.
     * @return a boolean which represents a boolean state: weather a mach has been found in the source.
     *
     * @author Alexander Tsvetanov
     */
    public static boolean endsWith(String source, char target) {

        char[] sourceAsCharArray = source.toCharArray();
        if (sourceAsCharArray[sourceAsCharArray.length-1]==target){
            return true;
        }
        return false; 
    }

    /**
     * Finds the first index of <code>target</code> in <code>source</code>.
     *
     * @param source The string to search in
     * @param target The character to search for
     * @return The index of the first occurrence of target, or -1 if it is not found.
     *
     * @author Edzhe Kartal
     */
    public static int firstIndexOf(String source, char target) {
        char[] chars = source.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == target) {
                return i;
            }
        }
        return -1;
        return 0;
    }

    public static int lastIndexOf(String source, char symbol) {
        return 0;
    }

    public static String pad(String source, int length, char paddingSymbol) {
        return null;

    }

    public static String padEnd(String source, int length, char paddingSymbol) {
        return null;
    }

    public static String padStart(String source, int length, char paddingSymbol) {
        return null;

    }

    public static String repeat(String source, int times) {
        return null;
    }

    /**
     * Reverses <code>source</code>.
     *
     * @param source The string to reverse
     * @return A new string with the characters of source in reverse order.
     *
     * @author Edzhe Kartal
     */
    public static String reverse(String source) {
        char[] chars = source.toCharArray();
        String result = "";
        for (int i = chars.length - 1; i >= 0; i--) {
            result += chars[i];
        }
        return result;
    }

    public static String section(String source, int start, int end) {
        return null;
    }

    public static boolean startsWith(String source, char target) {
        return false;
    }

}
