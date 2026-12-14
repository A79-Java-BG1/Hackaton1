package com.company.core.strings;

@SuppressWarnings("StringConcatenationInLoop")
public class StringHelpers {

    public static String abbreviate(String source, int maxLength) {
        return null;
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

    public static boolean contains(String source, char symbol) {
        return false;
    }

    public static boolean endsWith(String source, char target) {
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
