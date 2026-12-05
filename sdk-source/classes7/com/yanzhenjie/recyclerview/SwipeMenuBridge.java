package com.yanzhenjie.recyclerview;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SwipeMenuBridge {
    public final Controller a;
    public final int b;
    public final int c;

    public SwipeMenuBridge(Controller controller, int i, int i2) {
        this.a = controller;
        this.b = i;
        this.c = i2;
    }

    public void closeMenu() {
        this.a.smoothCloseMenu();
    }

    public int getDirection() {
        return this.b;
    }

    public int getPosition() {
        return this.c;
    }
}
