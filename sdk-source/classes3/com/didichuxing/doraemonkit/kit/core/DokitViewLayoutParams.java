package com.didichuxing.doraemonkit.kit.core;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DokitViewLayoutParams {
    public static int FLAG_LAYOUT_NO_LIMITS = 512;
    public static int FLAG_NOT_FOCUSABLE = 8;
    public static int FLAG_NOT_FOCUSABLE_AND_NOT_TOUCHABLE = 24;
    public static int FLAG_NOT_TOUCHABLE = 16;
    public static int MATCH_PARENT = -1;
    public static int WRAP_CONTENT = -2;
    public int flags;
    public int gravity;
    public int height;
    public int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f250y;

    public String toString() {
        return "DokitViewLayoutParams{flags=" + this.flags + ", gravity=" + this.gravity + ", x=" + this.f249x + ", y=" + this.f250y + ", width=" + this.width + ", height=" + this.height + '}';
    }
}
