package com.mathsolvenow.libbase.ext.lifecycle;

import android.app.Activity;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: KtxActivityManger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u0012\u0010\u000f\u001a\u00020\u000b2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0011J\u0006\u0010\u0012\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/libbase/ext/lifecycle/KtxActivityManger;", "", "<init>", "()V", "mActivityList", "Ljava/util/LinkedList;", "Landroid/app/Activity;", "currentActivity", "getCurrentActivity", "()Landroid/app/Activity;", "pushActivity", "", "activity", "popActivity", "finishCurrentActivity", "finishActivity", "clazz", "Ljava/lang/Class;", "finishAllActivity", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KtxActivityManger {

    @NotNull
    public static final KtxActivityManger INSTANCE = new KtxActivityManger();

    @NotNull
    private static final LinkedList<Activity> mActivityList = new LinkedList<>();

    private KtxActivityManger() {
    }

    public final void finishActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        mActivityList.remove(activity);
        activity.finish();
    }

    public final void finishAllActivity() {
        Iterator<Activity> it = mActivityList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Activity next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.finish();
        }
        mActivityList.clear();
    }

    public final void finishCurrentActivity() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.finish();
        }
    }

    @Nullable
    public final Activity getCurrentActivity() {
        LinkedList<Activity> linkedList = mActivityList;
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList.getLast();
    }

    public final void popActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        mActivityList.remove(activity);
    }

    public final void pushActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedList<Activity> linkedList = mActivityList;
        if (!linkedList.contains(activity)) {
            linkedList.add(activity);
        } else {
            if (Intrinsics.areEqual(linkedList.getLast(), activity)) {
                return;
            }
            linkedList.remove(activity);
            linkedList.add(activity);
        }
    }

    public final void finishActivity(@NotNull Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<Activity> it = mActivityList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Activity next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Activity activity = next;
            if (Intrinsics.areEqual(activity.getClass(), clazz)) {
                mActivityList.remove(activity);
                activity.finish();
                return;
            }
        }
    }
}
