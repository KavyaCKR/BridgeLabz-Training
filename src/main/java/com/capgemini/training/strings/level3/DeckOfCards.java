package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class DeckOfCards {
    static String[] initializeDeck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {
                "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack", "Queen", "King", "Ace"
        };

        String[] deck = new String[suits.length * ranks.length];
        int k = 0;

        for (String suit : suits) {
            for (String rank : ranks)
                deck[k++] = rank + " of " + suit;
        }
        return deck;
    }

    static String[] shuffleDeck(String[] deck) {
        for (int i = 0; i < deck.length; i++) {
            int random = i + (int)(Math.random() * (deck.length - i));

            String temp = deck[i];
            deck[i] = deck[random];
            deck[random] = temp;
        }
        return deck;
    }

    static String[][] distributeCards(String[] deck, int players, int cards) {
        if (players <= 0 || cards <= 0 ||
                players * cards > deck.length)
            return null;

        String[][] result = new String[players][cards];
        int k = 0;

        for (int i = 0; i < players; i++) {
            for (int j = 0; j < cards; j++)
                result[i][j] = deck[k++];
        }
        return result;
    }

    static void displayPlayers(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + ":");

            for (String card : players[i])
                System.out.println(card);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] deck = initializeDeck();
        shuffleDeck(deck);

        System.out.print("Enter number of players: ");
        int players = sc.nextInt();

        System.out.print("Enter cards per player: ");
        int cards = sc.nextInt();

        String[][] result = distributeCards(deck, players, cards);

        if (result == null) {
            System.out.println("Cards cannot be distributed");
            return;
        }

        displayPlayers(result);
    }
}
