package com.afollestad.materialdialogs.datetime.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeChangeListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u000b*\u0001\u0016\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001BB\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012%\b\u0002\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR3\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/afollestad/materialdialogs/datetime/internal/TimeChangeListener;", "", "T", "Landroid/content/Context;", "context", "argument", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "arg", "", "onChange", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "dispose", "()V", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "I", "lastHour", "b", "lastMinute", "com/afollestad/materialdialogs/datetime/internal/TimeChangeListener$receiver$1", "c", "Lcom/afollestad/materialdialogs/datetime/internal/TimeChangeListener$receiver$1;", "receiver", "d", "Landroid/content/Context;", "e", "Ljava/lang/Object;", "f", "Lkotlin/jvm/functions/Function1;", "datetime"}, k = 1, mv = {1, 4, 0})
public final class TimeChangeListener<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int lastHour;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int lastMinute;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final TimeChangeListener$receiver$1 receiver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final T argument;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function1<? super T, Unit> onChange;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.BroadcastReceiver, com.afollestad.materialdialogs.datetime.internal.TimeChangeListener$receiver$1] */
    public TimeChangeListener(@Nullable Context context, @Nullable T t, @Nullable Function1<? super T, Unit> function1) {
        this.context = context;
        this.argument = t;
        this.onChange = function1;
        this.lastHour = -1;
        this.lastMinute = -1;
        ?? r2 = new BroadcastReceiver() { // from class: com.afollestad.materialdialogs.datetime.internal.TimeChangeListener$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(11);
                int i3 = calendar.get(12);
                if (this.a.argument != null) {
                    if (this.a.lastHour == i2 && this.a.lastMinute == i3) {
                        return;
                    }
                    Function1 function2 = this.a.onChange;
                    if (function2 != null) {
                    }
                    this.a.lastHour = i2;
                    this.a.lastMinute = i3;
                }
            }
        };
        this.receiver = r2;
        if (this.context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (t == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (this.onChange == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        Context context2 = this.context;
        if (context2 == 0) {
            Intrinsics.throwNpe();
        }
        context2.registerReceiver(r2, intentFilter);
    }

    public final void dispose() {
        Context context = this.context;
        if (context != null) {
            context.unregisterReceiver(this.receiver);
        }
        this.context = null;
        this.onChange = null;
    }

    public /* synthetic */ TimeChangeListener(Context context, Object obj, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, (i2 & 4) != 0 ? null : function1);
    }
}
