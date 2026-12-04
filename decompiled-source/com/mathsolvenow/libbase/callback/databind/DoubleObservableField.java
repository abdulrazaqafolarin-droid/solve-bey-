package com.mathsolvenow.libbase.callback.databind;

import androidx.databinding.ObservableField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DoubleObservableField.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/libbase/callback/databind/DoubleObservableField;", "Landroidx/databinding/ObservableField;", "", "value", "<init>", "(D)V", "get", "()Ljava/lang/Double;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubleObservableField extends ObservableField<Double> {
    public DoubleObservableField() {
        this(0.0d, 1, null);
    }

    public DoubleObservableField(double d) {
        super(Double.valueOf(d));
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Double m2get() {
        Object obj = super.get();
        Intrinsics.checkNotNull(obj);
        return (Double) obj;
    }

    public /* synthetic */ DoubleObservableField(double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d);
    }
}
