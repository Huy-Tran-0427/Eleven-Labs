import java.util.ArrayList;
import java.util.List;

/**
 * The Board class represents a board in a solitaire card game.
 */
public abstract class Board
{
    /**
     * The cards on this board.
     */
    private Card[] cards;

    /**
     * The deck of cards being used.
     */
    private Deck deck;

    /**
     * Creates a new Board.
     *
     * @param size the number of cards on the board
     * @param ranks the ranks of the cards in the deck
     * @param suits the suits of the cards in the deck
     * @param pointValues the values of the cards in the deck
     */
    public Board(int size, String[] ranks, String[] suits, int[] pointValues)
    {
        cards = new Card[size];
        deck = new Deck(ranks, suits, pointValues);
        dealMyCards();
    }

    /**
     * Starts a new game by shuffling the deck and
     * dealing new cards to this board.
     */
    public void newGame()
    {
        deck.shuffle();
        dealMyCards();
    }

    /**
     * Accesses the size of the board.
     *
     * @return the size of the board
     */
    public int size()
    {
        return cards.length;
    }

    /**
     * Determines if the board is empty.
     *
     * @return true if there are no non-null cards on the board
     */
    public boolean isEmpty()
    {
        for (int k = 0; k < cards.length; k++)
        {
            if (cards[k] != null)
            {
                return false;
            }
        }
        return true;
    }

    /**
     * Deals cards to fill in any null (empty) slots on the board.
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
     * @return the number of undealt cards left in the deck
     */
    public int deckSize()
    {
        return deck.size();
    }

    /**
     * Accesses a card on the board.
     *
     * @param k the index of the card requested
     * @return the card at index k on the board
     */
    public Card cardAt(int k)
    {
        return cards[k];
    }

    /**
     * Replaces the selected cards by removing them and dealing new cards.
     *
     * @param selectedCards the list of indices of the selected cards
     */
    public void replaceSelectedCards(List<Integer> selectedCards)
    {
        for (int k = 0; k < selectedCards.size(); k++)
        {
            int index = selectedCards.get(k);
            cards[index] = deck.deal();
        }
    }

    /**
     * Creates and returns a list of the valid indices for cards
     * that are currently on the board.
     *
     * @return a list of indices for the non-null cards on the board
     */
    public List<Integer> cardIndexes()
    {
        List<Integer> cIndexes = new ArrayList<Integer>();

        for (int k = 0; k < cards.length; k++)
        {
            if (cards[k] != null)
            {
                cIndexes.add(k);
            }
        }

        return cIndexes;
    }

    /**
     * Determines whether the selected cards form a valid group for removal.
     *
     * @param selectedCards the list of indices of the selected cards
     * @return true if the selected cards form a valid group; false otherwise
     */
    public abstract boolean isLegal(List<Integer> selectedCards);

    /**
     * Determines whether there is another legal play possible.
     *
     * @return true if another legal play is possible; false otherwise
     */
    public abstract boolean anotherPlayIsPossible();
}

