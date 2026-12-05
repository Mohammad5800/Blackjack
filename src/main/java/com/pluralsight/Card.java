package com.pluralsight;

public class Card {

    private String suit ;
    private String value ;

    public Card(String suit, String value) {
        this.suit = suit;
        this.value = value;
    }

    public int getPoints() {

        if (value.equals("J") ||
                value.equals("Q") ||
                value.equals("K")) {
            return 10;
        }

        if (value.equals("A")) {
            return 11;
        }

        return Integer.parseInt(value);
    }

    @Override
    public String toString() {
        return value + " of " + suit;
    }
}