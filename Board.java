import java.util.ArrayList;
import java.util.List;

/**
 * The Board class represents the playing surface of a
 * card game. This is a test
 */
public abstract class Board
{
    /**
     * The deck of cards being used.
     */
    private Deck deck;

    /**
     * The cards currently on the board.
     */
    private Card[] cards;

    /**
     * Creates a new Board.
     *
     * @param size the number of cards on the board
     * @param ranks the ranks of the cards
     * @param suits the suits of the cards
     * @param pointValues the values of the cards
     */
    public Board(int size, String[] ranks, String[] suits, int[] pointValues)
    {
        cards = new Card[size];
        deck = new Deck(ranks, suits, pointValues);

        dealMyCards();
    }

    /**
     * Deals cards to the board to fill empty positions.
     */
    private void dealMyCards()
    {
        for (int k = 0; k < cards.length; k++)
        {
            cards[k] = deck.deal();
        }
    }

    /**
     * Accesses the deck's size.
     *
     * @return the number of undealt cards
     */
    public int deckSize()
    {
        return deck.size();
    }

    /**
     * Accesses a card on the board.
     *
     * @param k the index of the card
     * @return the card at index k
     */
    public Card cardAt(int k)
    {
        return cards[k];
    }

    /**
     * Replaces the selected cards with new ones from the deck.
     *
     * @param selectedCards the list of selected cards
     */
    public void replaceSelectedCards(List<Integer> selectedCards)
    {
        for (int k : selectedCards)
        {
            cards[k] = deck.deal();
        }
    }

    /**
     * Returns the indexes of the non-null cards on the board.
     *
     * @return list of indexes of cards on the board
     */
    public List<Integer> cardIndexes()
    {
        List<Integer> list = new ArrayList<Integer>();

        for (int k = 0; k < cards.length; k++)
        {
            if (cards[k] != null)
            {
                list.add(k);
            }
        }

        return list;
    }

    /**
     * Determines whether the selected cards form a valid set.
     *
     * @param selectedCards the list of selected card indexes
     * @return true if the cards form a valid group
     */
    public abstract boolean isLegal(List<Integer> selectedCards);

    /**
     * Determines if another move is possible.
     *
     * @return true if another play is possible
     */
    public abstract boolean anotherPlayIsPossible();
}

