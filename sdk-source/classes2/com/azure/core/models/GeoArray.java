package com.azure.core.models;

import com.azure.core.util.logging.ClientLogger;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class GeoArray<T> extends AbstractList<T> {
    public static final ClientLogger b = new ClientLogger((Class<?>) GeoArray.class);
    public final Object a;

    public GeoArray(Object obj) {
        this.a = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoArray)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Objects.equals(this.a, ((GeoArray) obj).a);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i2) {
        Object obj = this.a;
        if (obj instanceof List) {
            return (T) ((List) obj).get(i2);
        }
        if (obj instanceof GeoPointCollection) {
            return (T) ((GeoPointCollection) obj).getPoints().get(i2).getCoordinates();
        }
        if (obj instanceof GeoLineStringCollection) {
            return (T) ((GeoLineStringCollection) obj).getLines().get(i2).getCoordinates();
        }
        if (obj instanceof GeoPolygon) {
            return (T) ((GeoPolygon) obj).getRings().get(i2).getCoordinates();
        }
        if (obj instanceof GeoPolygonCollection) {
            return (T) ((GeoPolygonCollection) obj).getPolygons().get(i2).e();
        }
        throw b.logExceptionAsError(new IllegalStateException());
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return Objects.hashCode(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        throw b.logExceptionAsError(new UnsupportedOperationException("GeoArray cannot be mutated."));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        throw b.logExceptionAsError(new UnsupportedOperationException("GeoArray cannot be mutated."));
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super T> predicate) {
        throw b.logExceptionAsError(new UnsupportedOperationException("GeoArray cannot be mutated."));
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<T> unaryOperator) {
        throw b.logExceptionAsError(new UnsupportedOperationException("GeoArray cannot be mutated."));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        throw b.logExceptionAsError(new UnsupportedOperationException("GeoArray cannot be mutated."));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        Object obj = this.a;
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        if (obj instanceof GeoPointCollection) {
            return ((GeoPointCollection) obj).getPoints().size();
        }
        if (obj instanceof GeoLineStringCollection) {
            return ((GeoLineStringCollection) obj).getLines().size();
        }
        if (obj instanceof GeoPolygon) {
            return ((GeoPolygon) obj).getRings().size();
        }
        if (obj instanceof GeoPolygonCollection) {
            return ((GeoPolygonCollection) obj).getPolygons().size();
        }
        throw b.logExceptionAsError(new IllegalStateException());
    }

    @Override // java.util.List
    public void sort(Comparator<? super T> comparator) {
        throw b.logExceptionAsError(new UnsupportedOperationException("GeoArray cannot be mutated."));
    }

    @Override // java.util.AbstractList, java.util.List
    public List<T> subList(int i2, int i3) {
        throw b.logExceptionAsError(new UnsupportedOperationException("GeoArray does not support sub lists."));
    }
}
