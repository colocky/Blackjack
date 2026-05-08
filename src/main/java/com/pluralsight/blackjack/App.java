package com.pluralsight.blackjack;

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Deck deck = new Deck();
        deck.shuffle();

        ArrayList<Player> players = new ArrayList<>();

        System.out.print("How many players are playing? ");
        int numberOfPlayers = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= numberOfPlayers; i++) {
            System.out.print("Enter name for player " + i + ": ");
            String name = scanner.nextLine();

            Player player = new Player(name);
            players.add(player);
        }

        // Deal 2 cards to each player
        for (Player player : players) {
            for (int i = 0; i < 2; i++) {
                Card card = deck.deal();

                if (card != null) {
                    card.flip();
                    player.getHand().deal(card);
                }
            }
        }

        // Player turns
        for (Player player : players) {
            while (!player.isStaying() && !player.isBust()) {
                player.showHand();

                System.out.print(player.getName() + ", do you want to Hit or Stay? ");
                String choice = scanner.nextLine().trim().toLowerCase();

                if (choice.equals("hit") || choice.equals("h")) {
                    Card card = deck.deal();

                    if (card != null) {
                        card.flip();
                        player.getHand().deal(card);
                        System.out.println(player.getName() + " hits.");
                    } else {
                        System.out.println("The deck is empty.");
                        player.stay();
                    }

                    if (player.isBust()) {
                        player.showHand();
                        System.out.println(player.getName() + " busted!");
                    }

                } else if (choice.equals("stay") || choice.equals("s")) {
                    player.stay();
                    System.out.println(player.getName() + " stays.");

                } else {
                    System.out.println("Invalid choice. Please type Hit or Stay.");
                }
            }
        }

        // Determine winner
        Player winner = null;
        int bestScore = 0;
        boolean tie = false;

        for (Player player : players) {
            int score = player.getHand().getValue();

            System.out.println();
            player.showHand();

            if (score <= 21) {
                if (score > bestScore) {
                    bestScore = score;
                    winner = player;
                    tie = false;
                } else if (score == bestScore) {
                    tie = true;
                }
            }
        }

        System.out.println();

        if (winner == null) {
            System.out.println("Everyone busted. No winner.");
        } else if (tie) {
            System.out.println("There is a tie at " + bestScore + " points!");
        } else {
            System.out.println("The winner is " + winner.getName() + " with " + bestScore + " points!");
        }
    }
}