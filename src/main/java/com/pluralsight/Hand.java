package com.pluralsight;

import java.util.ArrayList;

public class Hand {

    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(Card card){
        cards.add(card);
    }

    public int getValue(){

        int total = 0;

        for(Card card : cards){
            total += card.getPoints();
        }

        return total;
    }

    public void displayHand(){

        for(Card card : cards){
            System.out.println(card);
        }

        System.out.println("Total = " + getValue());
    }
}