package com.mathsolvenow.libbase.callback.databind;

import androidx.databinding.ObservableField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StringObservableField.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/libbase/callback/databind/StringObservableField;", "Landroidx/databinding/ObservableField;", "", "value", "<init>", "(Ljava/lang/String;)V", "get", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StringObservableField extends ObservableField<String> {
    /* JADX WARN: Illegal instructions before constructor call */
    public StringObservableField() {
        String str = null;
        this(str, 1, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringObservableField(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "value");
    }

    @NotNull
    public String get() {
        Object obj = super.get();
        Intrinsics.checkNotNull(obj);
        return (String) obj;
    }

    public /* synthetic */ StringObservableField(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }
}
