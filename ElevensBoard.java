
import java.util.List;

/**
 * This is a class that models the board in the Elevens game.
 */
public class ElevensBoard extends Board
{
    /**
     * The size of the board.
     */
    private static final int BOARD_SIZE = 9;

    /**
     * The ranks of the cards for this game.
     */
    private static final String[] RANKS =
        {"ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "jack", "queen", "king"};

    /**
     * The suits of the cards for this game.
     */
    private static final String[] SUITS =
        {"spades", "hearts", "diamonds", "clubs"};

    /**
     * The values of the cards for this game.
     */
    private static final int[] POINT_VALUES =
        {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 0, 0, 0};

    /**
     * Creates a new Elevens board.
     */
    public ElevensBoard()
    {
        super(BOARD_SIZE, RANKS, SUITS, POINT_VALUES);
    }

    /**
     * Determines if the selected cards form a valid group for removal.
     * In Elevens, the legal groups are:
     * (1) a pair of non-face cards whose values add to 11, or
     * (2) a group of three cards consisting of a jack, a queen,
     *     and a king in some order.
     *
     * @param selectedCards the list of the indexes of the selected cards.
     * @return true if the selected cards form a valid group for removal;
     *         false otherwise.
     */
    @Override
    public boolean isLegal(List<Integer> selectedCards)
    {
        if (selectedCards.size() == 2)
        {
            return containsPairSum11(selectedCards);
        }
        else if (selectedCards.size() == 3)
        {
            return containsJQK(selectedCards);
        }
        else
        {
            return false;
        }
    }

    /**
     * Determines if there are any legal plays left on the board.
     * In Elevens, there is a legal play if the board contains
     * (1) a pair of non-face cards whose values add to 11, or
     * (2) a group of three cards consisting of a jack, a queen,
     *     and a king in some order.
     *
     * @return true if there is a legal play left on the board;
     *         false otherwise.
     */
    @Override
    public boolean anotherPlayIsPossible()
    {
        List<Integer> cIndexes = cardIndexes();
        return containsPairSum11(cIndexes) || containsJQK(cIndexes);
    }

    /**
     * Check for an 11-pair in the selected cards.
     *
     * @param selectedCards selects a subset of this board. It is this list
     *        of indexes into this board that are searched to find an 11-pair.
     * @return true if the board entries indexed in selectedCards
     *         contain an 11-pair; false otherwise.
     */
    private boolean containsPairSum11(List<Integer> selectedCards)
    {
        for (int i = 0; i < selectedCards.size(); i++)
        {
            for (int j = i + 1; j < selectedCards.size(); j++)
            {
                Card card1 = cardAt(selectedCards.get(i));
                Card card2 = cardAt(selectedCards.get(j));

                if (card1.pointValue() + card2.pointValue() == 11)
                {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Check for a JQK in the selected cards.
     *
     * @param selectedCards selects a subset of this board. It is this list
     *        of indexes into this board that are searched to find a JQK.
     * @return true if the board entries indexed in selectedCards
     *         include a jack, a queen, and a king; false otherwise.
     */
    private boolean containsJQK(List<Integer> selectedCards)
    {
        boolean foundJack = false;
        boolean foundQueen = false;
        boolean foundKing = false;

        for (int k = 0; k < selectedCards.size(); k++)
        {
            Card c = cardAt(selectedCards.get(k));
            String rank = c.rank();

            if (rank.equals("jack"))
            {
                foundJack = true;
            }
            else if (rank.equals("queen"))
            {
                foundQueen = true;
            }
            else if (rank.equals("king"))
            {
                foundKing = true;
            }
        }

        return foundJack && foundQueen && foundKing;
    }
}


