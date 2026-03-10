import java.util.ArrayList;

/**
 * The Deck class represents a shuffled deck of cards.
 */
public class Deck
{
    /**
     * cards contains all the cards in the deck.
     */
    private ArrayList<Card> cards;

    /**
     * size is the number of not-yet-dealt cards.
     */
    private int size;

    /**
     * Creates a new Deck containing the cards specified by the given
     * ranks, suits, and values.
     *
     * @param ranks is an array containing all of the card ranks.
     * @param suits is an array containing all of the card suits.
     * @param values is an array containing all of the card point values.
     */
    public Deck(String[] ranks, String[] suits, int[] values)
    {
        cards = new ArrayList<Card>();

        for (int i = 0; i < suits.length; i++)
        {
            for (int j = 0; j < ranks.length; j++)
            {
                cards.add(new Card(ranks[j], suits[i], values[j]));
            }
        }

        size = cards.size();
        shuffle();
    }

    /**
     * Determines if this deck is empty.
     *
     * @return true if this deck is empty; false otherwise.
     */
    public boolean isEmpty()
    {
        return size == 0;
    }

    /**
     * Accesses the number of undealt cards in this deck.
     *
     * @return the number of undealt cards in this deck.
     */
    public int size()
    {
        return size;
    }

    /**
     * Deals a card from this deck.
     *
     * @return the card just dealt, or null if all the cards have been
     *         previously dealt.
     */
    public Card deal()
    {
        if (isEmpty())
        {
            return null;
        }

        size--;
        return cards.get(size);
    }

    /**
     * Generates and returns a string representation of this deck.
     *
     * @return a string representation of this deck.
     */
    @Override
    public String toString()
    {
        String rtn = "size = " + size + "\nundealt cards:\n";

        for (int k = size - 1; k >= 0; k--)
        {
            rtn += cards.get(k);
            if (k != 0)
            {
                rtn += ", ";
            }
            if ((size - k) % 2 == 0)
            {
                rtn += "\n";
            }
        }

        rtn += "\ndealt cards:\n";
        for (int k = cards.size() - 1; k >= size; k--)
        {
            rtn += cards.get(k);
            if (k != size)
            {
                rtn += ", ";
            }
            if ((k - cards.size()) % 2 == 0)
            {
                rtn += "\n";
            }
        }

        rtn += "\n";
        return rtn;
    }

    /**
     * Shuffles the deck using the efficient selection shuffle.
     */
    public void shuffle()
    {
        for (int k = cards.size() - 1; k > 0; k--)
        {
            int r = (int)(Math.random() * (k + 1));

            Card temp = cards.get(k);
            cards.set(k, cards.get(r));
            cards.set(r, temp);
        }

        size = cards.size();
    }
}


