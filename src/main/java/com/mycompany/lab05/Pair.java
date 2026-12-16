package com.mycompany.lab05;

/** Второй элемент совместим с первым, поэтому их можно сравнить. */
public class Pair<A extends Comparable<A>, B extends A> {
    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() { return first; }
    public B getSecond() { return second; }

    public A min() {
        return first.compareTo(second) <= 0 ? first : second;
    }

    public A max() {
        return first.compareTo(second) >= 0 ? first : second;
    }
}
