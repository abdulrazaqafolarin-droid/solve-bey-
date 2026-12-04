package com.mathsolvenow.panda.ui.calculator.backend;

import com.mathsolvenow.panda.ui.calculator.backend.Matrix;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MatrixParser.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001d¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/Matrix;", "", "", "", DataSchemeDataSource.SCHEME_DATA, "<init>", "(Ljava/util/List;)V", "", "row", "get", "(I)Ljava/util/List;", "other", "plus", "(Lcom/mathsolvenow/panda/ui/calculator/backend/Matrix;)Lcom/mathsolvenow/panda/ui/calculator/backend/Matrix;", "minus", "times", "transpose", "()Lcom/mathsolvenow/panda/ui/calculator/backend/Matrix;", "inverse", "det", "()D", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getRows", "()I", "rows", "c", "getCols", "cols", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Matrix {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<List<Double>> data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int rows;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int cols;

    /* JADX WARN: Multi-variable type inference failed */
    public Matrix(@NotNull List<? extends List<Double>> list) {
        Intrinsics.checkNotNullParameter(list, DataSchemeDataSource.SCHEME_DATA);
        this.data = list;
        this.rows = list.size();
        this.cols = list.isEmpty() ? 0 : ((List) list.get(0)).size();
    }

    public static final CharSequence b(List list) {
        Intrinsics.checkNotNullParameter(list, "row");
        return CollectionsKt.joinToString$default(list, "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final double det() {
        int i = this.rows;
        if (i != this.cols) {
            throw new IllegalArgumentException("Matrix must be square for determinant");
        }
        if (i == 2) {
            return (this.data.get(0).get(0).doubleValue() * this.data.get(1).get(1).doubleValue()) - (this.data.get(0).get(1).doubleValue() * this.data.get(1).get(0).doubleValue());
        }
        throw new UnsupportedOperationException("Determinant not implemented for matrices larger than 2x2");
    }

    @NotNull
    public final List<Double> get(int row) {
        return this.data.get(row);
    }

    public final int getCols() {
        return this.cols;
    }

    public final int getRows() {
        return this.rows;
    }

    @NotNull
    public final Matrix inverse() {
        int i = this.rows;
        if (i != this.cols) {
            throw new IllegalArgumentException("Matrix must be square for inverse");
        }
        if (i != 2) {
            throw new UnsupportedOperationException("Inverse not implemented for matrices larger than 2x2");
        }
        double dDoubleValue = (this.data.get(0).get(0).doubleValue() * this.data.get(1).get(1).doubleValue()) - (this.data.get(0).get(1).doubleValue() * this.data.get(1).get(0).doubleValue());
        if (Math.abs(dDoubleValue) < 1.0E-10d) {
            throw new IllegalArgumentException("Matrix is not invertible");
        }
        double d = 1.0d / dDoubleValue;
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt.mutableListOf(new Double[]{Double.valueOf(this.data.get(1).get(1).doubleValue() * d), Double.valueOf((-this.data.get(0).get(1).doubleValue()) * d)}));
        arrayList.add(CollectionsKt.mutableListOf(new Double[]{Double.valueOf((-this.data.get(1).get(0).doubleValue()) * d), Double.valueOf(this.data.get(0).get(0).doubleValue() * d)}));
        return new Matrix(arrayList);
    }

    @NotNull
    public final Matrix minus(@NotNull Matrix other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Matrix dimensions must match");
        }
        ArrayList arrayList = new ArrayList();
        int i = this.rows;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = new ArrayList();
            int i3 = this.cols;
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList2.add(Double.valueOf(this.data.get(i2).get(i4).doubleValue() - other.data.get(i2).get(i4).doubleValue()));
            }
            arrayList.add(arrayList2);
        }
        return new Matrix(arrayList);
    }

    @NotNull
    public final Matrix plus(@NotNull Matrix other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Matrix dimensions must match");
        }
        ArrayList arrayList = new ArrayList();
        int i = this.rows;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = new ArrayList();
            int i3 = this.cols;
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList2.add(Double.valueOf(this.data.get(i2).get(i4).doubleValue() + other.data.get(i2).get(i4).doubleValue()));
            }
            arrayList.add(arrayList2);
        }
        return new Matrix(arrayList);
    }

    @NotNull
    public final Matrix times(@NotNull Matrix other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.cols != other.rows) {
            throw new IllegalArgumentException("Matrix dimensions must match for multiplication");
        }
        ArrayList arrayList = new ArrayList();
        int i = this.rows;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = new ArrayList();
            int i3 = other.cols;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = this.cols;
                double dDoubleValue = 0.0d;
                for (int i6 = 0; i6 < i5; i6++) {
                    dDoubleValue += this.data.get(i2).get(i6).doubleValue() * other.data.get(i6).get(i4).doubleValue();
                }
                arrayList2.add(Double.valueOf(dDoubleValue));
            }
            arrayList.add(arrayList2);
        }
        return new Matrix(arrayList);
    }

    @NotNull
    public String toString() {
        return CollectionsKt.joinToString$default(this.data, "\\\\", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: d1.a
            public final Object invoke(Object obj) {
                return Matrix.b((List) obj);
            }
        }, 30, (Object) null);
    }

    @NotNull
    public final Matrix transpose() {
        ArrayList arrayList = new ArrayList();
        int i = this.cols;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = new ArrayList();
            int i3 = this.rows;
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList2.add(this.data.get(i4).get(i2));
            }
            arrayList.add(arrayList2);
        }
        return new Matrix(arrayList);
    }
}
