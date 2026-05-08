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

            System.out.println(card.getValue() + " of " + card.getSuit());
        }

        System.out.println("Hand value: " + getValue());
    }
}