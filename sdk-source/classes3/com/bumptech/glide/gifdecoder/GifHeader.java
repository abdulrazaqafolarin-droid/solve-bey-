package com.bumptech.glide.gifdecoder;

import androidx.annotation.ColorInt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GifHeader {
    public static final int NETSCAPE_LOOP_COUNT_DOES_NOT_EXIST = -1;
    public static final int NETSCAPE_LOOP_COUNT_FOREVER = 0;
    public GifFrame d;
    public int f;
    public int g;
    public boolean h;
    public int i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @ColorInt
    public int f67l;

    @ColorInt
    public int[] a = null;
    public int b = 0;
    public int c = 0;
    public final List<GifFrame> e = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f68m = -1;

    public int getHeight() {
        return this.g;
    }

    public int getNumFrames() {
        return this.c;
    }

    public int getStatus() {
        return this.b;
    }

    public int getWidth() {
        return this.f;
    }
}
