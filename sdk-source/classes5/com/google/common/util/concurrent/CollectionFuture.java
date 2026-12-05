package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {

    @CheckForNull
    public List<Present<V>> p;

    public static final class ListFuture<V> extends CollectionFuture<V, List<V>> {
        public ListFuture(ImmutableCollection<? extends ListenableFuture<? extends V>> immutableCollection, boolean z) {
            super(immutableCollection, z);
            M();
        }

        @Override // com.google.common.util.concurrent.CollectionFuture
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public List<V> S(List<Present<V>> list) {
            ArrayList arrayListNewArrayListWithCapacity = Lists.newArrayListWithCapacity(list.size());
            Iterator<Present<V>> it = list.iterator();
            while (it.hasNext()) {
                Present<V> next = it.next();
                arrayListNewArrayListWithCapacity.add(next != null ? next.a : null);
            }
            return Collections.unmodifiableList(arrayListNewArrayListWithCapacity);
        }
    }

    public static final class Present<V> {

        @ParametricNullness
        public final V a;

        public Present(@ParametricNullness V v) {
            this.a = v;
        }
    }

    public CollectionFuture(ImmutableCollection<? extends ListenableFuture<? extends V>> immutableCollection, boolean z) {
        super(immutableCollection, z, true);
        List<Present<V>> listEmptyList = immutableCollection.isEmpty() ? Collections.emptyList() : Lists.newArrayListWithCapacity(immutableCollection.size());
        for (int i = 0; i < immutableCollection.size(); i++) {
            listEmptyList.add(null);
        }
        this.p = listEmptyList;
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public final void H(int i, @ParametricNullness V v) {
        List<Present<V>> list = this.p;
        if (list != null) {
            list.set(i, new Present<>(v));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public final void K() {
        List<Present<V>> list = this.p;
        if (list != null) {
            set(S(list));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public void R(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.R(releaseResourcesReason);
        this.p = null;
    }

    public abstract C S(List<Present<V>> list);
}
