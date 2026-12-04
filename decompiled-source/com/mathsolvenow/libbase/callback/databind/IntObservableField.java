package com.mathsolvenow.libbase.callback.databind;

import androidx.databinding.ObservableField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IntObservableField.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/libbase/callback/databind/IntObservableField;", "Landroidx/databinding/ObservableField;", "", "value", "<init>", "(I)V", "get", "()Ljava/lang/Integer;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntObservableField extends ObservableField<Integer> {
    public IntObservableField() {
        this(0, 1, null);
    }

    public IntObservableField(int i) {
        super(Integer.valueOf(i));
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m4get() {
        Object obj = super.get();
        Intrinsics.checkNotNull(obj);
        return (Integer) obj;
    }

    public /* synthetic */ IntObservableField(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
