package com.pluralsight;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Player 1 Name: ");
        String player1Name = scanner.nextLine();

        System.out.print("Enter Player 2 Name: ");
        String player2Name = scanner.nextLine();

        Player player1 = new Player(player1Name);
        Player player2 = new Player(player2Name);

        Deck deck = new Deck();
        deck.shuffle();

        player1.getHand().addCard(deck.deal());
        player1.getHand().addCard(deck.deal());

        player2.getHand().addCard(deck.deal());
        player2.getHand().addCard(deck.deal());

        System.out.println();
        System.out.println(player1.getName() + "'s Hand");
        player1.getHand().displayHand();

        System.out.println();

        System.out.println(player2.getName() + "'s Hand");
        player2.getHand().displayHand();

        int score1 = player1.getHand().getValue();
        int score2 = player2.getHand().getValue();

        System.out.println();

        if ((score1 <= 21 && score1 > score2) || score2 > 21) {
            System.out.println(player1.getName() + " Wins!");
        }
        else if ((score2 <= 21 && score2 > score1) || score1 > 21) {
            System.out.println(player2.getName() + " Wins!");
        }
        else {
            System.out.println("Tie Game!");
        }
    }
}