package com.pluralsight.blackjack;

public class Player {
    private String name;
    private Hand hand;
    private boolean staying;

    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
        this.staying = false;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public boolean isStaying() {
        return staying;
    }

    public void stay() {
        staying = true;
    }

    public boolean isBust() {
        return hand.isBust();
    }

    public void showHand() {
        System.out.println();
        System.out.println(name + "'s hand:");
        hand.showHand();
    }
}