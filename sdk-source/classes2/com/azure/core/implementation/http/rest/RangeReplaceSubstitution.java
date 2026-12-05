package com.azure.core.implementation.http.rest;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class RangeReplaceSubstitution extends Substitution implements Comparable<RangeReplaceSubstitution> {
    public final int d;
    public final int e;

    public RangeReplaceSubstitution(String str, int i2, boolean z, int i3, int i4) {
        super(str, i2, z);
        this.d = i3;
        this.e = i4;
    }

    public static List<RangeReplaceSubstitution> getRangeReplaceSubstitutions(String str, int i2, boolean z, String str2) {
        ArrayList arrayList = new ArrayList();
        String str3 = "{" + str + "}";
        int length = 0;
        while (true) {
            int iIndexOf = str2.indexOf(str3, length);
            if (iIndexOf == -1) {
                return arrayList;
            }
            arrayList.add(new RangeReplaceSubstitution(str, i2, z, iIndexOf, iIndexOf + str3.length()));
            length = iIndexOf + str3.length();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RangeReplaceSubstitution)) {
            return false;
        }
        RangeReplaceSubstitution rangeReplaceSubstitution = (RangeReplaceSubstitution) obj;
        return this.d == rangeReplaceSubstitution.d && this.e == rangeReplaceSubstitution.e;
    }

    public int getEnd() {
        return this.e;
    }

    public int getSize() {
        return this.e - this.d;
    }

    public int getStart() {
        return this.d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.d), Integer.valueOf(this.e));
    }

    @Override // java.lang.Comparable
    public int compareTo(RangeReplaceSubstitution rangeReplaceSubstitution) {
        int i2 = this.d;
        int i3 = rangeReplaceSubstitution.d;
        if (i2 < i3) {
            return -1;
        }
        if (i2 > i3) {
            return 1;
        }
        return Integer.compare(this.e, rangeReplaceSubstitution.e);
    }
}
