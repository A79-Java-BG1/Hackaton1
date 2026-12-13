package com.company.core.arrays;

@SuppressWarnings({"ManualArrayCopy", "ExplicitArrayFilling"})
public class ArrayHelpers {

    /**
     * Adds <code>element</code> to the end of <code>source</code>.
     *
     * @param source The array to add to
     * @param element The element to add
     * @return A new array, the copy of source with element at the end.
     *
     * @author Edzhe Kartal
     */
    public static int[] add(int[] source, int element) {
        int[] result = new int[source.length + 1];

        for (int i = 0; i < source.length; i++) {
            result[i] = source[i];
        }

        result[result.length - 1] = element;
        return result;
    }

    public static int[] addFirst(int[] source, int element) {
        return new int[1];
    }

    public static int[] addAll(int[] source, int... elements) {
        return new int[1];
    }

    /**
     * Checks if <code>source</code> contains <code>element</code>.
     *
     * @param source The array to search in
     * @param element The element to search for
     * @return true if the array contains the element, otherwise false.
     *
     * @author Edzhe Kartal
     */
    public static boolean contains(int[] source, int element) {
        for (int i = 0; i < source.length; i++) {
            if (source[i] == element) {
                return true;
            }
        }
        return false;
    }

    public static void copy(int[] sourceArray, int[] destinationArray, int count) {

    }

    /**
    * Copies elements from sourceArray, starting from sourceStartIndex into destinationArray,
    * starting from destStartIndex, taking count elements.
    *
    * @param sourceArray int[] - The array to copy from
    * @param sourceStartIndex int[] - The starting index in sourceArray
    * @param destinationArray int[] - The array to copy to
    * @param destStartIndex int[] - The starting index in destinationArray
    * @param count int - The number of elements to copy
    * @return void
    *
    * @author Telma Ivanova
    */
    public static void copyFrom(int[] sourceArray, int sourceStartIndex,
                                int[] destinationArray, int destStartIndex, int count) {
        for (int i = sourceStartIndex; i < count; i++) {
            destinationArray[destStartIndex] = sourceArray[i];
            destStartIndex++;
        }
    }

    public static void fill(int[] source, int element) {

    }

    public static int firstIndexOf(int[] source, int target) {
        return 0;
    }

    public static int[] insert(int[] source, int index, int element) {
        return new int[1];
    }

    /**
     * Checks if <code>index</code> is a valid index in <code>source</code>.
     *
     * @param source The array to check against
     * @param index The index to check
     * @return true if index is between 0 and source.length - 1, otherwise false.
     *
     * @author Edzhe Kartal
     */
    public static boolean isValidIndex(int[] source, int index) {
        return index >= 0 && index < source.length;
    }

    public static int lastIndexOf(int[] source, int target) {
        return 0;
    }

    /**
     * Removes all occurrences of element within source
     *
     * @param source int[] - The array to remove from
     * @param element int - The element to check for
     * @return int[] - A new array with all occurrences of element removed
     *
     * @author Telma Ivanova
     */
    public static int[] removeAllOccurrences(int[] source, int element) {
        //count the occurrences of the element
        int occurences = 0;
        for (int i = 0; i < source.length; i++) {
            if (source[i] == element) {
                occurences++;
            }
        }

        //creates new array with length that is the length of the source array minus the occurences
        int[] arrayWithNoOccurrences = new int[source.length - occurences];

        //keeps the index for the new array in case an occurrence is met
        int index = 0;
        for (int i = 0; i < source.length; i++) {
            if (source[i] != element) { //fills in the new array only with an elements that are different from the element in the parameters
                arrayWithNoOccurrences[index] = source[i];
                index++;
            }
        }

        return arrayWithNoOccurrences;
    }

    public static void reverse(int[] arrayToReverse) {
    }

    public static int[] section(int[] source, int startIndex, int endIndex) {
        return new int[1];
    }

}
