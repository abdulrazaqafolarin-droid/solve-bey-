package com.mathsolvenow.panda.ui.vip;

import androidx.appcompat.app.AppCompatActivity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.UpgradePopupDialog;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UpgradePopupManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J]\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/UpgradePopupManager;", "", "<init>", "()V", "", "shouldShowUpgradePopup", "()Z", "", "recordPopupShown", "Landroidx/appcompat/app/AppCompatActivity;", "context", "Lkotlin/Function0;", "onUnlockClick", "onWatchAdClick", "onDismissListener", "onShowListener", "showUpgradePopup", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "resetPopupData", "", "f", "()I", "count", "h", "(I)V", "", "e", "()J", "time", "g", "(J)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpgradePopupManager {

    @NotNull
    public static final UpgradePopupManager INSTANCE = new UpgradePopupManager();

    public static final Unit i(Function0 function0) {
        LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "用户点击解锁");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit j(Function0 function0) {
        LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "用户点击观看广告");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit k(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "弹窗关闭");
        return Unit.INSTANCE;
    }

    public static final Unit l(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "弹窗展示");
        return Unit.INSTANCE;
    }

    public final long e() {
        return Preferences.INSTANCE.getGlobal().getLong("upgrade_popup_last_time", 0L);
    }

    public final int f() {
        return Preferences.INSTANCE.getGlobal().getInt("upgrade_popup_count", 0);
    }

    public final void g(long time) {
        Preferences.INSTANCE.getGlobal().putLong("upgrade_popup_last_time", time);
    }

    public final void h(int count) {
        Preferences.INSTANCE.getGlobal().putInt("upgrade_popup_count", count);
    }

    public final void recordPopupShown() {
        int iF = f() + 1;
        h(iF);
        g(System.currentTimeMillis());
        LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "记录弹窗显示，当前次数: " + iF);
    }

    public final void resetPopupData() {
        h(0);
        g(0L);
        LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "重置弹窗数据");
    }

    public final boolean shouldShowUpgradePopup() {
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        if (cacheUtil.isPlusUser()) {
            return false;
        }
        int globalUniqueQuestionCount = cacheUtil.getGlobalUniqueQuestionCount();
        if (globalUniqueQuestionCount < 1) {
            LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "题目数量不足，不显示弹窗: " + globalUniqueQuestionCount);
            return false;
        }
        int iF = f();
        if (iF >= 3) {
            LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "弹窗次数已达上限: " + iF);
            return false;
        }
        long jE = e();
        long days = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - jE);
        if (jE <= 0 || days >= 7) {
            LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "满足弹窗条件，可以显示弹窗");
            return true;
        }
        LogUtils.INSTANCE.debugInfo("UpgradePopupManager", "距离上次弹窗时间不足7天: " + days + " 天");
        return false;
    }

    public final void showUpgradePopup(@NotNull AppCompatActivity context, @Nullable final Function0<Unit> onUnlockClick, @Nullable final Function0<Unit> onWatchAdClick, @Nullable final Function0<Unit> onDismissListener, @Nullable final Function0<Unit> onShowListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        UpgradePopupDialog.INSTANCE.newInstance(new Function0() { // from class: com.mathsolvenow.panda.ui.vip.a
            public final Object invoke() {
                return UpgradePopupManager.i(onUnlockClick);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.vip.b
            public final Object invoke() {
                return UpgradePopupManager.j(onWatchAdClick);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.vip.c
            public final Object invoke() {
                return UpgradePopupManager.k(onDismissListener);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.vip.d
            public final Object invoke() {
                return UpgradePopupManager.l(onShowListener);
            }
        }).show(context.getSupportFragmentManager(), "upgrade_popup_dialog");
        recordPopupShown();
    }
}
