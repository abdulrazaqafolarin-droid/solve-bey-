package com.mathsolvenow.libbaseimpl.ext;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.afollestad.materialdialogs.DialogBehavior;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.lifecycle.LifecycleExtKt;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbaseimpl.util.SettingUtil;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u001aP\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\b\u001aP\u0010\u0000\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\b\u001a\u0010\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\u000f\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004\u001a\u0010\u0010\u0012\u001a\u00020\u0010*\b\u0012\u0002\b\u0003\u0018\u00010\u0013\u001a\u0010\u0010\u0014\u001a\u00020\u0010*\b\u0012\u0002\b\u0003\u0018\u00010\u0013\u001a,\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0006\b\u0000\u0010\u0016\u0018\u0001*\n\u0012\u0004\u0012\u0002H\u0016\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u000eH\u0086\b¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"showMessage", "", "Landroidx/appcompat/app/AppCompatActivity;", "message", "", CampaignEx.JSON_KEY_TITLE, "positiveButtonText", "positiveAction", "Lkotlin/Function0;", "negativeButtonText", "negativeAction", "Landroidx/fragment/app/Fragment;", "getProcessName", "pid", "", "joinQQGroup", "", "key", "isNull", "", "isNotNull", "getChild", "T", "position", "(Ljava/util/List;I)Ljava/lang/Object;", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppExt.kt\ncom/mathsolvenow/libbaseimpl/ext/AppExtKt\n+ 2 MaterialDialog.kt\ncom/afollestad/materialdialogs/MaterialDialog\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,167:1\n362#2,4:168\n362#2,4:172\n108#3:176\n80#3,22:177\n*S KotlinDebug\n*F\n+ 1 AppExt.kt\ncom/mathsolvenow/libbaseimpl/ext/AppExtKt\n*L\n38#1:168,4\n74#1:172,4\n103#1:176\n103#1:177,22\n*E\n"})
public final class AppExtKt {
    public static final /* synthetic */ <T> T getChild(List<? extends T> list, int i) {
        if (list != null && i + 1 <= list.size()) {
            return list.get(i);
        }
        return null;
    }

    @Nullable
    public static final String getProcessName(int i) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i + "/cmdline"));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    Intrinsics.checkNotNull(line);
                    int length = line.length() - 1;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 <= length) {
                        boolean z2 = Intrinsics.compare(line.charAt(!z ? i2 : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i2++;
                        } else {
                            z = true;
                        }
                    }
                    line = line.subSequence(i2, length + 1).toString();
                }
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return line;
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static final boolean isNotNull(@Nullable List<?> list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    public static final boolean isNull(@Nullable List<?> list) {
        if (list != null) {
            return list.isEmpty();
        }
        return true;
    }

    public static final boolean joinQQGroup(@NotNull Fragment fragment, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intent intent = new Intent();
        intent.setData(Uri.parse("mqqopensdkapi://bizAgent/qm/qr?url=http%3A%2F%2Fqm.qq.com%2Fcgi-bin%2Fqm%2Fqr%3Ffrom%3Dapp%26p%3Dandroid%26k%3D" + str));
        try {
            fragment.startActivity(intent);
            return true;
        } catch (Exception unused) {
            ToastUtils.showShort("未安装手机QQ或安装的版本不支持", new Object[0]);
            return false;
        }
    }

    public static final void showMessage(@NotNull AppCompatActivity appCompatActivity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull final Function0<Unit> function0, @NotNull String str4, @NotNull final Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "positiveButtonText");
        Intrinsics.checkNotNullParameter(function0, "positiveAction");
        Intrinsics.checkNotNullParameter(str4, "negativeButtonText");
        Intrinsics.checkNotNullParameter(function1, "negativeAction");
        MaterialDialog materialDialogLifecycleOwner = LifecycleExtKt.lifecycleOwner(new MaterialDialog(appCompatActivity, (DialogBehavior) null, 2, (DefaultConstructorMarker) null).cancelable(true), appCompatActivity);
        MaterialDialog.title$default(materialDialogLifecycleOwner, (Integer) null, str2, 1, (Object) null);
        MaterialDialog.message$default(materialDialogLifecycleOwner, (Integer) null, str, (Function1) null, 5, (Object) null);
        MaterialDialog.positiveButton$default(materialDialogLifecycleOwner, (Integer) null, str3, new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.a
            public final Object invoke(Object obj) {
                return AppExtKt.showMessage$lambda$4$lambda$2(function0, (MaterialDialog) obj);
            }
        }, 1, (Object) null);
        if (str4.length() > 0) {
            MaterialDialog.negativeButton$default(materialDialogLifecycleOwner, (Integer) null, str4, new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.b
                public final Object invoke(Object obj) {
                    return AppExtKt.showMessage$lambda$4$lambda$3(function1, (MaterialDialog) obj);
                }
            }, 1, (Object) null);
        }
        DialogActionButton actionButton = DialogActionExtKt.getActionButton(materialDialogLifecycleOwner, WhichButton.POSITIVE);
        SettingUtil settingUtil = SettingUtil.INSTANCE;
        actionButton.updateTextColor(settingUtil.getColor(appCompatActivity));
        DialogActionExtKt.getActionButton(materialDialogLifecycleOwner, WhichButton.NEGATIVE).updateTextColor(settingUtil.getColor(appCompatActivity));
        materialDialogLifecycleOwner.show();
    }

    public static /* synthetic */ void showMessage$default(AppCompatActivity appCompatActivity, String str, String str2, String str3, Function0 function0, String str4, Function0 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "温馨提示";
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = "确定";
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.libbaseimpl.ext.e
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function2 = function0;
        if ((i & 16) != 0) {
            str4 = "";
        }
        String str7 = str4;
        if ((i & 32) != 0) {
            function1 = new Function0() { // from class: com.mathsolvenow.libbaseimpl.ext.f
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        showMessage(appCompatActivity, str, str5, str6, (Function0<Unit>) function2, str7, (Function0<Unit>) function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMessage$lambda$10$lambda$9$lambda$7(Function0 function0, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMessage$lambda$10$lambda$9$lambda$8(Function0 function0, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMessage$lambda$4$lambda$2(Function0 function0, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMessage$lambda$4$lambda$3(Function0 function0, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showMessage$default(Fragment fragment, String str, String str2, String str3, Function0 function0, String str4, Function0 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "温馨提示";
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = "确定";
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.libbaseimpl.ext.c
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function2 = function0;
        if ((i & 16) != 0) {
            str4 = "";
        }
        String str7 = str4;
        if ((i & 32) != 0) {
            function1 = new Function0() { // from class: com.mathsolvenow.libbaseimpl.ext.d
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        showMessage(fragment, str, str5, str6, (Function0<Unit>) function2, str7, (Function0<Unit>) function1);
    }

    public static final void showMessage(@NotNull Fragment fragment, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull final Function0<Unit> function0, @NotNull String str4, @NotNull final Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "positiveButtonText");
        Intrinsics.checkNotNullParameter(function0, "positiveAction");
        Intrinsics.checkNotNullParameter(str4, "negativeButtonText");
        Intrinsics.checkNotNullParameter(function1, "negativeAction");
        Context activity = fragment.getActivity();
        if (activity != null) {
            MaterialDialog materialDialogLifecycleOwner = LifecycleExtKt.lifecycleOwner(new MaterialDialog(activity, (DialogBehavior) null, 2, (DefaultConstructorMarker) null).cancelable(true), fragment.getViewLifecycleOwner());
            MaterialDialog.title$default(materialDialogLifecycleOwner, (Integer) null, str2, 1, (Object) null);
            MaterialDialog.message$default(materialDialogLifecycleOwner, (Integer) null, str, (Function1) null, 5, (Object) null);
            MaterialDialog.positiveButton$default(materialDialogLifecycleOwner, (Integer) null, str3, new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.g
                public final Object invoke(Object obj) {
                    return AppExtKt.showMessage$lambda$10$lambda$9$lambda$7(function0, (MaterialDialog) obj);
                }
            }, 1, (Object) null);
            if (str4.length() > 0) {
                MaterialDialog.negativeButton$default(materialDialogLifecycleOwner, (Integer) null, str4, new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.h
                    public final Object invoke(Object obj) {
                        return AppExtKt.showMessage$lambda$10$lambda$9$lambda$8(function1, (MaterialDialog) obj);
                    }
                }, 1, (Object) null);
            }
            DialogActionButton actionButton = DialogActionExtKt.getActionButton(materialDialogLifecycleOwner, WhichButton.POSITIVE);
            SettingUtil settingUtil = SettingUtil.INSTANCE;
            actionButton.updateTextColor(settingUtil.getColor(activity));
            DialogActionExtKt.getActionButton(materialDialogLifecycleOwner, WhichButton.NEGATIVE).updateTextColor(settingUtil.getColor(activity));
            materialDialogLifecycleOwner.show();
        }
    }
}
