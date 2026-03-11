import java.util.Arrays;

/**
 * This class provides shuffling methods for arrays of integers.
 */
public class Shuffler
{
    private static final int VALUE_COUNT = 8;

    /**
     * Performs a perfect shuffle.
     *
     * @param values the array to shuffle
     */
    @SuppressWarnings("ManualArrayToCollectionCopy")
    public static void perfectShuffle(int[] values)
    {
        int[] shuffled = new int[values.length];
        int k = 0;

        for (int j = 0; j < (values.length + 1) / 2; j++)
        {
            shuffled[k] = values[j];
            k += 2;
        }

        k = 1;

        for (int j = (values.length + 1) / 2; j < values.length; j++)
        {
            shuffled[k] = values[j];
            k += 2;
        }

        for (int j = 0; j < values.length; j++)
        {
            values[j] = shuffled[j];
        }
    }

    /**
     * Performs an efficient selection shuffle.
     *
     * @param values the array to shuffle
     */
    public static void selectionShuffle(int[] values)
    {
        for (int k = values.length - 1; k > 0; k--)
        {
            int r = (int)(Math.random() * (k + 1));

            int temp = values[k];
            values[k] = values[r];
            values[r] = temp;
        }
    }

    public static void main(String[] args)
    {
        int[] values = new int[VALUE_COUNT];

        for (int i = 0; i < values.length; i++)
        {
            values[i] = i;
        }

        System.out.println("Original: " + Arrays.toString(values));

        perfectShuffle(values);
        System.out.println("Perfect shuffle: " + Arrays.toString(values));

        selectionShuffle(values);
        System.out.println("Selection shuffle: " + Arrays.toString(values));
    }

    public static int getVALUE_COUNT() {
        return VALUE_COUNT;
    }
}

