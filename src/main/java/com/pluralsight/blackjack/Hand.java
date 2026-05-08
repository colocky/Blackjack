package com.pluralsight.blackjack;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void deal(Card card) {
        if (card != null) {
            cards.add(card);
        }
    }

    public int getSize() {
        return cards.size();
    }

    public int getValue() {
        int value = 0;
        int aceCount = 0;

        for (Card card : cards) {
            boolean wasFaceDown = !card.isFaceUp();

            if (wasFaceDown) {
                card.flip();
            }

            value += card.getPointValue();

            if (card.getValue().equals("A")) {
                aceCount++;
            }

            if (wasFaceDown) {
                card.flip();
            }
        }

        // Convert Aces from 11 to 1 if needed
        while (value > 21 && aceCount > 0) {
            value -= 10;
            aceCount--;
        }

        return value;
    }

    public boolean isBust() {
        return getValue() > 21;
    }

    public void showHand() {
        for (Card card : cards) {
            if (!card.isFaceUp()) {
                card.flip();
            }

            String value = card.getValue();
            String suit = card.getSuit();

            String suitSymbol;

            switch (suit) {
                case "Hearts":
                    suitSymbol = "♥";
                    break;
                case "Diamonds":
                    suitSymbol = "♦";
                    break;
                case "Spades":
                    suitSymbol = "♠";
                    break;
                case "Clubs":
                    suitSymbol = "♣";
                    break;
                default:
                    suitSymbol = "?";
                    break;
            }

            String leftValue;
            String rightValue;

            if (value.length() == 1) {
                leftValue = value + " ";
                rightValue = " " + value;
            } else {
                leftValue = value;
                rightValue = value;
            }

            System.out.println("┌─────────┐");
            System.out.println("│" + leftValue + "       │");
            System.out.println("│         │");
            System.out.println("│    " + suitSymbol + "    │");
            System.out.println("│       " + rightValue + "│");
            System.out.println("└─────────┘");
        }

        System.out.println("Hand value: " + getValue());
    }
}