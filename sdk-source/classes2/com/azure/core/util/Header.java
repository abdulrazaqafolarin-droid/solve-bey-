package com.azure.core.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Header {
    public static final String[] e = new String[0];
    public static final AtomicReferenceFieldUpdater<Header, String> f = AtomicReferenceFieldUpdater.newUpdater(Header.class, String.class, "d");
    public final String a;
    public String b;
    public List<String> c;
    public volatile String d;

    public Header(String str, String str2) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        this.a = str;
        this.b = str2;
    }

    public final void a() {
        androidx.concurrent.futures.a.a(f, this, (Object) null, CoreUtils.stringJoin(",", this.c));
    }

    public void addValue(String str) {
        if (this.b == null && this.c == null) {
            this.b = str;
            return;
        }
        if (this.c == null) {
            ArrayList arrayList = new ArrayList(4);
            this.c = arrayList;
            arrayList.add(this.b);
            this.b = null;
        }
        this.c.add(str);
        f.set(this, null);
    }

    public String getName() {
        return this.a;
    }

    public String getValue() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        if (CoreUtils.isNullOrEmpty(this.c)) {
            return "";
        }
        a();
        return f.get(this);
    }

    public String[] getValues() {
        String str = this.b;
        if (str != null) {
            return new String[]{str};
        }
        return !CoreUtils.isNullOrEmpty(this.c) ? (String[]) this.c.toArray(new String[0]) : e;
    }

    public List<String> getValuesList() {
        String str = this.b;
        if (str != null) {
            return Collections.singletonList(str);
        }
        return !CoreUtils.isNullOrEmpty(this.c) ? Collections.unmodifiableList(this.c) : Collections.emptyList();
    }

    public String toString() {
        if (this.b != null) {
            return this.a + ":" + this.b;
        }
        if (CoreUtils.isNullOrEmpty(this.c)) {
            return "";
        }
        a();
        return this.a + ":" + f.get(this);
    }

    public Header(String str, String... strArr) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        this.a = str;
        int length = strArr.length;
        if (length == 1) {
            this.b = strArr[0];
        } else if (length != 0) {
            ArrayList arrayList = new ArrayList(Math.max(length + 2, 4));
            this.c = arrayList;
            Collections.addAll(arrayList, strArr);
        }
    }

    public Header(String str, List<String> list) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        this.a = str;
        int size = list.size();
        if (size == 1) {
            this.b = list.get(0);
        } else if (size != 0) {
            ArrayList arrayList = new ArrayList(Math.max(size + 2, 4));
            this.c = arrayList;
            arrayList.addAll(list);
        }
    }
}
