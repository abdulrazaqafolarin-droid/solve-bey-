package com.google.zxing.oned.rss.expanded;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class ExpandedRow {
    public final List<ExpandedPair> a;
    public final int b;

    public ExpandedRow(List<ExpandedPair> list, int i) {
        this.a = new ArrayList(list);
        this.b = i;
    }

    public List<ExpandedPair> a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public boolean c(List<ExpandedPair> list) {
        return this.a.equals(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ExpandedRow) {
            return this.a.equals(((ExpandedRow) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "{ " + this.a + " }";
    }
}
