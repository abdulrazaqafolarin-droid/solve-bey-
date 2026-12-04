package com.mathsolvenow.libbase.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActivityMessenger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\u001a+\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\u0006\u001a+\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\b\u001a;\u0010\t\u001a\u00020\u0002*\u00020\u00022*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000e\u001a\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00110\u0010\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u00020\u0004\u001a'\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0011¢\u0006\u0002\u0010\u0013\u001a\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00110\u0015\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u00020\u0004\u001a'\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0015\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0011¢\u0006\u0002\u0010\u0016\u001aJ\u0010\u0017\u001a\u00020\u0018\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u001a*\u00020\u001b2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fH\u0086\b¢\u0006\u0002\u0010\u001c\u001aL\u0010\u0017\u001a\u0004\u0018\u00010\u0018\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u001a*\u00020\u001d2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fH\u0086\b¢\u0006\u0002\u0010\u001e\u001aK\u0010\u0017\u001a\u00020\u0018*\u00020\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0 2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010!\u001aM\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u001d2\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0 2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\"\u001at\u0010#\u001a\u00020\u0018\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u001a*\u00020\u001b2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f2%\b\u0004\u0010$\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180%H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010)\u001av\u0010#\u001a\u0004\u0018\u00010\u0018\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u001a*\u00020\u001d2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f2%\b\u0004\u0010$\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180%H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010*\u001ax\u0010#\u001a\u00020\u0018*\u00020\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0 2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f2%\b\u0004\u0010$\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180%H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010+\u001az\u0010#\u001a\u0004\u0018\u00010\u0018*\u00020\u001d2\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0 2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f2%\b\u0004\u0010$\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180%H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010,\u001a;\u0010-\u001a\u00020\u0018*\u00020\u001a2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f0\u000b\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010.\u001a\u0012\u0010-\u001a\u00020\u0018*\u00020\u001a2\u0006\u0010/\u001a\u00020\u0002\u001a\u0014\u00100\u001a\u00020\u0002*\u00020\u00042\b\b\u0002\u00101\u001a\u000202\u001aH\u0010#\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u001b2\u0006\u0010/\u001a\u00020\u00022%\b\u0004\u0010$\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180%H\u0086\bø\u0001\u0000¢\u0006\u0002\u00103\u001aF\u0010#\u001a\u0004\u0018\u00010\u0018*\u00020\u001d2\u0006\u0010/\u001a\u00020\u00022%\b\u0004\u0010$\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180%H\u0086\bø\u0001\u0000¢\u0006\u0002\u00104\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00065"}, d2 = {"get", "O", "Landroid/content/Intent;", "key", "", "defaultValue", "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Landroid/os/Bundle;", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "putExtras", "params", "", "Lkotlin/Pair;", "", "(Landroid/content/Intent;[Lkotlin/Pair;)Landroid/content/Intent;", "extraFrag", "Lcom/mathsolvenow/libbase/util/FragmentExtras;", "T", "extraName", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mathsolvenow/libbase/util/FragmentExtras;", "extraAct", "Lcom/mathsolvenow/libbase/util/ActivityExtras;", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mathsolvenow/libbase/util/ActivityExtras;", "startActivity", "", "TARGET", "Landroid/app/Activity;", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;[Lkotlin/Pair;)V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;[Lkotlin/Pair;)Lkotlin/Unit;", "target", "Lkotlin/reflect/KClass;", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/reflect/KClass;[Lkotlin/Pair;)V", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;[Lkotlin/Pair;)Lkotlin/Unit;", "startActivityForResult", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", RewardPlus.NAME, "result", "(Landroidx/fragment/app/FragmentActivity;[Lkotlin/Pair;Lkotlin/jvm/functions/Function1;)V", "(Landroidx/fragment/app/Fragment;[Lkotlin/Pair;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/reflect/KClass;[Lkotlin/Pair;Lkotlin/jvm/functions/Function1;)V", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;[Lkotlin/Pair;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "finish", "(Landroid/app/Activity;[Lkotlin/Pair;)V", "intent", "toIntent", "flags", "", "(Landroidx/fragment/app/FragmentActivity;Landroid/content/Intent;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "(Landroidx/fragment/app/Fragment;Landroid/content/Intent;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "libbase_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityMessenger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityMessenger.kt\ncom/mathsolvenow/libbase/util/ActivityMessengerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ActivityMessenger.kt\ncom/mathsolvenow/libbase/util/ActivityMessenger\n*L\n1#1,591:1\n560#1:594\n560#1:613\n13402#2,2:592\n250#3,18:595\n250#3,18:614\n250#3,18:632\n250#3,18:650\n258#3,10:668\n258#3,10:678\n*S KotlinDebug\n*F\n+ 1 ActivityMessenger.kt\ncom/mathsolvenow/libbase/util/ActivityMessengerKt\n*L\n551#1:594\n555#1:613\n353#1:592,2\n551#1:595,18\n555#1:614,18\n560#1:632,18\n566#1:650,18\n584#1:668,10\n590#1:678,10\n*E\n"})
public final class ActivityMessengerKt {
    @NotNull
    public static final <T> ActivityExtras<T> extraAct(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "extraName");
        return new ActivityExtras<>(str, null);
    }

    @NotNull
    public static final <T> FragmentExtras<T> extraFrag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "extraName");
        return new FragmentExtras<>(str, null);
    }

    public static final void finish(@NotNull Activity activity, @NotNull Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        activity.setResult(-1, putExtras(new Intent(), (Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        activity.finish();
    }

    @Nullable
    public static final <O> O get(@NotNull Intent intent, @NotNull String str, @Nullable O o) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            IntentFieldMethod intentFieldMethod = IntentFieldMethod.INSTANCE;
            Object obj = intentFieldMethod.getMExtras().get(intent);
            O o2 = null;
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle == null) {
                return o;
            }
            intentFieldMethod.getUnparcel().invoke(bundle, null);
            Object obj2 = intentFieldMethod.getMMap().get(bundle);
            Map map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map == null) {
                return o;
            }
            Object obj3 = map.get(str);
            if (obj3 != null) {
                o2 = (O) obj3;
            }
            return o2 == null ? o : o2;
        } catch (Exception unused) {
            return o;
        }
    }

    public static /* synthetic */ Object get$default(Intent intent, String str, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return get(intent, str, obj);
    }

    @NotNull
    public static final Intent putExtras(@NotNull Intent intent, @NotNull Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        if (pairArr.length == 0) {
            return intent;
        }
        for (Pair<String, ? extends Object> pair : pairArr) {
            String str = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 instanceof Integer) {
                intent.putExtra(str, ((Number) objComponent2).intValue());
            } else if (objComponent2 instanceof Byte) {
                intent.putExtra(str, ((Number) objComponent2).byteValue());
            } else if (objComponent2 instanceof Character) {
                intent.putExtra(str, ((Character) objComponent2).charValue());
            } else if (objComponent2 instanceof Long) {
                intent.putExtra(str, ((Number) objComponent2).longValue());
            } else if (objComponent2 instanceof Float) {
                intent.putExtra(str, ((Number) objComponent2).floatValue());
            } else if (objComponent2 instanceof Short) {
                intent.putExtra(str, ((Number) objComponent2).shortValue());
            } else if (objComponent2 instanceof Double) {
                intent.putExtra(str, ((Number) objComponent2).doubleValue());
            } else if (objComponent2 instanceof Boolean) {
                intent.putExtra(str, ((Boolean) objComponent2).booleanValue());
            } else if (objComponent2 instanceof Bundle) {
                intent.putExtra(str, (Bundle) objComponent2);
            } else if (objComponent2 instanceof String) {
                intent.putExtra(str, (String) objComponent2);
            } else if (objComponent2 instanceof int[]) {
                intent.putExtra(str, (int[]) objComponent2);
            } else if (objComponent2 instanceof byte[]) {
                intent.putExtra(str, (byte[]) objComponent2);
            } else if (objComponent2 instanceof char[]) {
                intent.putExtra(str, (char[]) objComponent2);
            } else if (objComponent2 instanceof long[]) {
                intent.putExtra(str, (long[]) objComponent2);
            } else if (objComponent2 instanceof float[]) {
                intent.putExtra(str, (float[]) objComponent2);
            } else if (objComponent2 instanceof Parcelable) {
                intent.putExtra(str, (Parcelable) objComponent2);
            } else if (objComponent2 instanceof short[]) {
                intent.putExtra(str, (short[]) objComponent2);
            } else if (objComponent2 instanceof double[]) {
                intent.putExtra(str, (double[]) objComponent2);
            } else if (objComponent2 instanceof boolean[]) {
                intent.putExtra(str, (boolean[]) objComponent2);
            } else if (objComponent2 instanceof CharSequence) {
                intent.putExtra(str, (CharSequence) objComponent2);
            } else if (objComponent2 instanceof Object[]) {
                Object[] objArr = (Object[]) objComponent2;
                if (objArr instanceof String[]) {
                    Intrinsics.checkNotNull(objComponent2, "null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
                    intent.putExtra(str, (String[]) objComponent2);
                } else if (objArr instanceof Parcelable[]) {
                    Intrinsics.checkNotNull(objComponent2, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable?>");
                    intent.putExtra(str, (Parcelable[]) objComponent2);
                } else if (objArr instanceof CharSequence[]) {
                    Intrinsics.checkNotNull(objComponent2, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence?>");
                    intent.putExtra(str, (CharSequence[]) objComponent2);
                } else {
                    intent.putExtra(str, (Serializable) objComponent2);
                }
            } else if (objComponent2 instanceof Serializable) {
                intent.putExtra(str, (Serializable) objComponent2);
            }
        }
        return intent;
    }

    public static final /* synthetic */ <TARGET extends Activity> void startActivity(FragmentActivity fragmentActivity, Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        Intrinsics.reifiedOperationMarker(4, "TARGET");
        fragmentActivity.startActivity(putExtras(new Intent((Context) fragmentActivity, (Class<?>) Activity.class), (Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
    }

    public static final /* synthetic */ <TARGET extends Activity> void startActivityForResult(FragmentActivity fragmentActivity, Pair<String, ? extends Object>[] pairArr, Function1<? super Intent, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        Intrinsics.checkNotNullParameter(function1, "callback");
        Intrinsics.reifiedOperationMarker(4, "TARGET");
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        ActivityMessenger activityMessenger = ActivityMessenger.INSTANCE;
        Pair[] pairArr3 = (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length);
        Intent intentPutExtras = putExtras(new Intent((Context) fragmentActivity, (Class<?>) Activity.class), (Pair[]) Arrays.copyOf(pairArr3, pairArr3.length));
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        GhostFragment ghostFragment = new GhostFragment();
        activityMessenger.setSRequestCode(ActivityMessenger.sRequestCode + 1);
        ghostFragment.init(ActivityMessenger.sRequestCode, intentPutExtras, new ActivityMessenger.AnonymousClass1(function1, supportFragmentManager, ghostFragment));
        supportFragmentManager.beginTransaction().add(ghostFragment, GhostFragment.class.getSimpleName()).commitAllowingStateLoss();
    }

    @NotNull
    public static final Intent toIntent(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intent flags = new Intent(str).setFlags(i);
        Intrinsics.checkNotNullExpressionValue(flags, "setFlags(...)");
        return flags;
    }

    public static /* synthetic */ Intent toIntent$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return toIntent(str, i);
    }

    @NotNull
    public static final <T> ActivityExtras<T> extraAct(@NotNull String str, T t) {
        Intrinsics.checkNotNullParameter(str, "extraName");
        return new ActivityExtras<>(str, t);
    }

    @NotNull
    public static final <T> FragmentExtras<T> extraFrag(@NotNull String str, T t) {
        Intrinsics.checkNotNullParameter(str, "extraName");
        return new FragmentExtras<>(str, t);
    }

    public static /* synthetic */ Object get$default(Bundle bundle, String str, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return get(bundle, str, obj);
    }

    public static final /* synthetic */ <TARGET extends Activity> Unit startActivity(Fragment fragment, Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(4, "TARGET");
        activity.startActivity(putExtras(new Intent((Context) activity, (Class<?>) Activity.class), (Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return Unit.INSTANCE;
    }

    public static final void finish(@NotNull Activity activity, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        activity.setResult(-1, intent);
        activity.finish();
    }

    @Nullable
    public static final <O> O get(@NotNull Bundle bundle, @NotNull String str, @Nullable O o) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            IntentFieldMethod intentFieldMethod = IntentFieldMethod.INSTANCE;
            O o2 = null;
            intentFieldMethod.getUnparcel().invoke(bundle, null);
            Object obj = intentFieldMethod.getMMap().get(bundle);
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                return o;
            }
            Object obj2 = map.get(str);
            if (obj2 != null) {
                o2 = (O) obj2;
            }
            return o2 == null ? o : o2;
        } catch (Exception unused) {
            return o;
        }
    }

    public static final void startActivity(@NotNull FragmentActivity fragmentActivity, @NotNull KClass<? extends Activity> kClass, @NotNull Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(kClass, "target");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        fragmentActivity.startActivity(putExtras(new Intent((Context) fragmentActivity, (Class<?>) JvmClassMappingKt.getJavaClass(kClass)), (Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
    }

    @Nullable
    public static final Unit startActivity(@NotNull Fragment fragment, @NotNull KClass<? extends Activity> kClass, @NotNull Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(kClass, "target");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return null;
        }
        activity.startActivity(putExtras(new Intent((Context) activity, (Class<?>) JvmClassMappingKt.getJavaClass(kClass)), (Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ <TARGET extends Activity> Unit startActivityForResult(Fragment fragment, Pair<String, ? extends Object>[] pairArr, Function1<? super Intent, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        Intrinsics.checkNotNullParameter(function1, "callback");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(4, "TARGET");
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        ActivityMessenger activityMessenger = ActivityMessenger.INSTANCE;
        Pair[] pairArr3 = (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length);
        Intent intentPutExtras = putExtras(new Intent((Context) activity, (Class<?>) Activity.class), (Pair[]) Arrays.copyOf(pairArr3, pairArr3.length));
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        GhostFragment ghostFragment = new GhostFragment();
        activityMessenger.setSRequestCode(ActivityMessenger.sRequestCode + 1);
        ghostFragment.init(ActivityMessenger.sRequestCode, intentPutExtras, new ActivityMessenger.AnonymousClass1(function1, supportFragmentManager, ghostFragment));
        supportFragmentManager.beginTransaction().add(ghostFragment, GhostFragment.class.getSimpleName()).commitAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final void startActivityForResult(@NotNull FragmentActivity fragmentActivity, @NotNull KClass<? extends Activity> kClass, @NotNull Pair<String, ? extends Object>[] pairArr, @NotNull Function1<? super Intent, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(kClass, "target");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        Intrinsics.checkNotNullParameter(function1, "callback");
        ActivityMessenger activityMessenger = ActivityMessenger.INSTANCE;
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        Intent intentPutExtras = putExtras(new Intent((Context) fragmentActivity, (Class<?>) JvmClassMappingKt.getJavaClass(kClass)), (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        GhostFragment ghostFragment = new GhostFragment();
        activityMessenger.setSRequestCode(ActivityMessenger.sRequestCode + 1);
        ghostFragment.init(ActivityMessenger.sRequestCode, intentPutExtras, new ActivityMessenger.AnonymousClass1(function1, supportFragmentManager, ghostFragment));
        supportFragmentManager.beginTransaction().add(ghostFragment, GhostFragment.class.getSimpleName()).commitAllowingStateLoss();
    }

    @Nullable
    public static final Unit startActivityForResult(@NotNull Fragment fragment, @NotNull KClass<? extends Activity> kClass, @NotNull Pair<String, ? extends Object>[] pairArr, @NotNull Function1<? super Intent, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(kClass, "target");
        Intrinsics.checkNotNullParameter(pairArr, "params");
        Intrinsics.checkNotNullParameter(function1, "callback");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return null;
        }
        ActivityMessenger activityMessenger = ActivityMessenger.INSTANCE;
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        Intent intentPutExtras = putExtras(new Intent((Context) activity, (Class<?>) JvmClassMappingKt.getJavaClass(kClass)), (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        GhostFragment ghostFragment = new GhostFragment();
        activityMessenger.setSRequestCode(ActivityMessenger.sRequestCode + 1);
        ghostFragment.init(ActivityMessenger.sRequestCode, intentPutExtras, new ActivityMessenger.AnonymousClass1(function1, supportFragmentManager, ghostFragment));
        supportFragmentManager.beginTransaction().add(ghostFragment, GhostFragment.class.getSimpleName()).commitAllowingStateLoss();
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Unit startActivityForResult(@Nullable FragmentActivity fragmentActivity, @NotNull Intent intent, @NotNull Function1<? super Intent, Unit> function1) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(function1, "callback");
        if (fragmentActivity == null) {
            return null;
        }
        ActivityMessenger activityMessenger = ActivityMessenger.INSTANCE;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        GhostFragment ghostFragment = new GhostFragment();
        activityMessenger.setSRequestCode(ActivityMessenger.sRequestCode + 1);
        ghostFragment.init(ActivityMessenger.sRequestCode, intent, new ActivityMessenger.AnonymousClass1(function1, supportFragmentManager, ghostFragment));
        supportFragmentManager.beginTransaction().add(ghostFragment, GhostFragment.class.getSimpleName()).commitAllowingStateLoss();
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Unit startActivityForResult(@NotNull Fragment fragment, @NotNull Intent intent, @NotNull Function1<? super Intent, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(function1, "callback");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return null;
        }
        ActivityMessenger activityMessenger = ActivityMessenger.INSTANCE;
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        GhostFragment ghostFragment = new GhostFragment();
        activityMessenger.setSRequestCode(ActivityMessenger.sRequestCode + 1);
        ghostFragment.init(ActivityMessenger.sRequestCode, intent, new ActivityMessenger.AnonymousClass1(function1, supportFragmentManager, ghostFragment));
        supportFragmentManager.beginTransaction().add(ghostFragment, GhostFragment.class.getSimpleName()).commitAllowingStateLoss();
        return Unit.INSTANCE;
    }
}
