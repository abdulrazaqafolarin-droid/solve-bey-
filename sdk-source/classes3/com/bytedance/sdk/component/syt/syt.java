package com.bytedance.sdk.component.syt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class syt implements Comparable<syt>, Runnable {
    private int kq;
    private String oq;

    public syt(String str, int i) {
        this.kq = 0;
        this.kq = i == 0 ? 5 : i;
        this.oq = str;
    }

    public String getName() {
        return this.oq;
    }

    public int getPriority() {
        return this.kq;
    }

    public void setPriority(int i) {
        this.kq = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(syt sytVar) {
        if (getPriority() < sytVar.getPriority()) {
            return 1;
        }
        return getPriority() >= sytVar.getPriority() ? -1 : 0;
    }

    public syt(String str) {
        this.kq = 5;
        this.oq = str;
    }
}
