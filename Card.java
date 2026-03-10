/**
 * Card.java
 *
 * A Card object represents a playing card.
 */
public class    Card
{
    /**
     * String value that holds the suit of the card.
     */
    private String suit;

    /**
     * String value that holds the rank of the card.
     */
    private String rank;

    /**
     * int value that holds the point value.
     */
    private int pointValue;

    /**
     * Creates a new Card with the given rank, suit, and point value.
     *
     * @param cardRank a String value containing the rank of the card
     * @param cardSuit a String value containing the suit of the card
     * @param cardPointValue an int value containing the point value of the card
     */
    public Card(String cardRank, String cardSuit, int cardPointValue)
    {
        rank = cardRank;
        suit = cardSuit;
        pointValue = cardPointValue;
    }

    /**
     * Accesses this card's suit.
     *
     * @return this card's suit.
     */
    public String suit()
    {
        return suit;
    }

    /**
     * Accesses this card's rank.
     *
     * @return this card's rank.
     */
    public String rank()
    {
        return rank;
    }

    /**
     * Accesses this card's point value.
     *
     * @return this card's point value.
     */
    public int pointValue()
    {
        return pointValue;
    }

    /**
     * Compares this card with the argument.
     *
     * @param otherCard the card to compare to this
     * @return true if the rank, suit, and point value match; false otherwise
     */
    public boolean matches(Card otherCard)
    {
        return rank.equals(otherCard.rank())
                && suit.equals(otherCard.suit())
                && pointValue == otherCard.pointValue();
    }

    /**
     * Converts the rank, suit, and point value into a string.
     *
     * @return a String containing the rank, suit, and point value of the card
     */
    @Override
    public String toString()
    {
        return rank + " of " + suit + " (point value = " + pointValue + ")";
    }
}


