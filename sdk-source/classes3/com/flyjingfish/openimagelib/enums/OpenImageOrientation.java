package com.flyjingfish.openimagelib.enums;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public enum OpenImageOrientation {
    HORIZONTAL(0),
    VERTICAL(1);

    final int orientation;

    OpenImageOrientation(int i) {
        this.orientation = i;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public static OpenImageOrientation getOrientation(int i) {
        if (i == 1) {
            return VERTICAL;
        }
        if (i == 0) {
            return HORIZONTAL;
        }
        return null;
    }
}
