package com.mathsolvenow.libbase.util;

import android.content.Intent;
import android.os.BaseBundle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ActivityMessenger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/libbase/util/IntentFieldMethod;", "", "<init>", "()V", "mExtras", "Ljava/lang/reflect/Field;", "getMExtras", "()Ljava/lang/reflect/Field;", "setMExtras", "(Ljava/lang/reflect/Field;)V", "mMap", "getMMap", "setMMap", "unparcel", "Ljava/lang/reflect/Method;", "getUnparcel", "()Ljava/lang/reflect/Method;", "setUnparcel", "(Ljava/lang/reflect/Method;)V", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntentFieldMethod {

    @NotNull
    public static final IntentFieldMethod INSTANCE;
    public static Field mExtras;
    public static Field mMap;
    public static Method unparcel;

    static {
        IntentFieldMethod intentFieldMethod = new IntentFieldMethod();
        INSTANCE = intentFieldMethod;
        try {
            intentFieldMethod.setMExtras(Intent.class.getDeclaredField("mExtras"));
            intentFieldMethod.setMMap(BaseBundle.class.getDeclaredField("mMap"));
            intentFieldMethod.setUnparcel(BaseBundle.class.getDeclaredMethod("unparcel", null));
            intentFieldMethod.getMExtras().setAccessible(true);
            intentFieldMethod.getMMap().setAccessible(true);
            intentFieldMethod.getUnparcel().setAccessible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private IntentFieldMethod() {
    }

    @NotNull
    public final Field getMExtras() {
        Field field = mExtras;
        if (field != null) {
            return field;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mExtras");
        return null;
    }

    @NotNull
    public final Field getMMap() {
        Field field = mMap;
        if (field != null) {
            return field;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mMap");
        return null;
    }

    @NotNull
    public final Method getUnparcel() {
        Method method = unparcel;
        if (method != null) {
            return method;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unparcel");
        return null;
    }

    public final void setMExtras(@NotNull Field field) {
        Intrinsics.checkNotNullParameter(field, "<set-?>");
        mExtras = field;
    }

    public final void setMMap(@NotNull Field field) {
        Intrinsics.checkNotNullParameter(field, "<set-?>");
        mMap = field;
    }

    public final void setUnparcel(@NotNull Method method) {
        Intrinsics.checkNotNullParameter(method, "<set-?>");
        unparcel = method;
    }
}
