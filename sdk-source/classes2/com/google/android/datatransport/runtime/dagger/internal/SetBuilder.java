package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SetBuilder<T> {
    public final List<T> a;

    public SetBuilder(int i2) {
        this.a = new ArrayList(i2);
    }

    public static <T> SetBuilder<T> newSetBuilder(int i2) {
        return new SetBuilder<>(i2);
    }

    public SetBuilder<T> add(T t) {
        this.a.add((T) Preconditions.checkNotNull(t, "Set contributions cannot be null"));
        return this;
    }

    public SetBuilder<T> addAll(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            Preconditions.checkNotNull(it.next(), "Set contributions cannot be null");
        }
        this.a.addAll(collection);
        return this;
    }

    public Set<T> build() {
        int size = this.a.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableSet(new HashSet(this.a)) : Collections.singleton(this.a.get(0));
        }
        return Collections.emptySet();
    }
}
