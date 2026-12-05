package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class LinkedNode<T> {
    public final T a;
    public LinkedNode<T> b;

    public LinkedNode(T t2, LinkedNode<T> linkedNode) {
        this.a = t2;
        this.b = linkedNode;
    }

    public static <ST> boolean contains(LinkedNode<ST> linkedNode, ST st) {
        while (linkedNode != null) {
            if (linkedNode.value() == st) {
                return true;
            }
            linkedNode = linkedNode.next();
        }
        return false;
    }

    public void linkNext(LinkedNode<T> linkedNode) {
        if (this.b != null) {
            throw new IllegalStateException();
        }
        this.b = linkedNode;
    }

    public LinkedNode<T> next() {
        return this.b;
    }

    public T value() {
        return this.a;
    }
}
