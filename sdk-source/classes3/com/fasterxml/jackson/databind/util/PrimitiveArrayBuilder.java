package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class PrimitiveArrayBuilder<T> {
    protected Node<T> _bufferHead;
    protected Node<T> _bufferTail;
    protected int _bufferedEntryCount;
    protected T _freeBuffer;

    public static final class Node<T> {
        public final T a;
        public final int b;
        public Node<T> c;

        public Node(T t2, int i) {
            this.a = t2;
            this.b = i;
        }

        public int a(T t2, int i) {
            System.arraycopy(this.a, 0, t2, i, this.b);
            return i + this.b;
        }

        public T b() {
            return this.a;
        }

        public void c(Node<T> node) {
            if (this.c != null) {
                throw new IllegalStateException();
            }
            this.c = node;
        }

        public Node<T> d() {
            return this.c;
        }
    }

    public abstract T _constructArray(int i);

    public void _reset() {
        Node<T> node = this._bufferTail;
        if (node != null) {
            this._freeBuffer = node.b();
        }
        this._bufferTail = null;
        this._bufferHead = null;
        this._bufferedEntryCount = 0;
    }

    public final T appendCompletedChunk(T t2, int i) {
        Node<T> node = new Node<>(t2, i);
        if (this._bufferHead == null) {
            this._bufferTail = node;
            this._bufferHead = node;
        } else {
            this._bufferTail.c(node);
            this._bufferTail = node;
        }
        this._bufferedEntryCount += i;
        return _constructArray(i < 16384 ? i + i : i + (i >> 2));
    }

    public int bufferedSize() {
        return this._bufferedEntryCount;
    }

    public T completeAndClearBuffer(T t2, int i) {
        int i2 = this._bufferedEntryCount + i;
        T t_constructArray = _constructArray(i2);
        int iA = 0;
        for (Node<T> nodeD = this._bufferHead; nodeD != null; nodeD = nodeD.d()) {
            iA = nodeD.a(t_constructArray, iA);
        }
        System.arraycopy(t2, 0, t_constructArray, iA, i);
        int i3 = iA + i;
        if (i3 == i2) {
            return t_constructArray;
        }
        throw new IllegalStateException("Should have gotten " + i2 + " entries, got " + i3);
    }

    public T resetAndStart() {
        _reset();
        T t2 = this._freeBuffer;
        return t2 == null ? _constructArray(12) : t2;
    }
}
