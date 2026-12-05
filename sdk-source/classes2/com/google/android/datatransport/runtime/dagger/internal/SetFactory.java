package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SetFactory<T> implements Factory<Set<T>> {
    public static final Factory<Set<Object>> c = InstanceFactory.create(Collections.emptySet());
    public final List<Provider<T>> a;
    public final List<Provider<Collection<T>>> b;

    public static final class Builder<T> {
        public final List<Provider<T>> a;
        public final List<Provider<Collection<T>>> b;

        public Builder<T> addCollectionProvider(Provider<? extends Collection<? extends T>> provider) {
            this.b.add(provider);
            return this;
        }

        public Builder<T> addProvider(Provider<? extends T> provider) {
            this.a.add(provider);
            return this;
        }

        public SetFactory<T> build() {
            return new SetFactory<>(this.a, this.b);
        }

        public Builder(int i2, int i3) {
            this.a = DaggerCollections.presizedList(i2);
            this.b = DaggerCollections.presizedList(i3);
        }
    }

    public static <T> Builder<T> builder(int i2, int i3) {
        return new Builder<>(i2, i3);
    }

    public static <T> Factory<Set<T>> empty() {
        return (Factory<Set<T>>) c;
    }

    public SetFactory(List<Provider<T>> list, List<Provider<Collection<T>>> list2) {
        this.a = list;
        this.b = list2;
    }

    public Set<T> get() {
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(this.b.size());
        int size2 = this.b.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Collection collection = (Collection) this.b.get(i2).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetB = DaggerCollections.b(size);
        int size3 = this.a.size();
        for (int i3 = 0; i3 < size3; i3++) {
            hashSetB.add(Preconditions.checkNotNull(this.a.get(i3).get()));
        }
        int size4 = arrayList.size();
        for (int i4 = 0; i4 < size4; i4++) {
            Iterator it = ((Collection) arrayList.get(i4)).iterator();
            while (it.hasNext()) {
                hashSetB.add(Preconditions.checkNotNull(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetB);
    }
}
