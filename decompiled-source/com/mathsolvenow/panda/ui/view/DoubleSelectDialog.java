package com.mathsolvenow.panda.ui.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.mathsolvenow.panda.databinding.DialogDoubleSelectBinding;
import com.mathsolvenow.panda.ui.dialog.BaseDialogFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DoubleSelectDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010 ¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/DoubleSelectDialog;", "Lcom/mathsolvenow/panda/ui/dialog/BaseDialogFragment;", "Lcom/mathsolvenow/panda/databinding/DialogDoubleSelectBinding;", "<init>", "()V", "", "e", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "initializeViewBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogDoubleSelectBinding;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getDialogMargin", "()F", "dismiss", "h", "Lcom/mathsolvenow/panda/ui/view/DoubleSelectConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/view/DoubleSelectConfig;", "config", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "onLeftClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "onRightClick", "onDismiss", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubleSelectDialog extends BaseDialogFragment<DialogDoubleSelectBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public DoubleSelectConfig config;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onLeftClick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onRightClick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismiss;

    /* JADX INFO: compiled from: DoubleSelectDialog.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/DoubleSelectDialog$Companion;", "", "<init>", "()V", "ARG_CONFIG", "", "newInstance", "Lcom/mathsolvenow/panda/ui/view/DoubleSelectDialog;", "config", "Lcom/mathsolvenow/panda/ui/view/DoubleSelectConfig;", "onLeftClick", "Lkotlin/Function0;", "", "onRightClick", "onDismiss", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DoubleSelectDialog newInstance$default(Companion companion, DoubleSelectConfig doubleSelectConfig, Function0 function0, Function0 function1, Function0 function2, int i, Object obj) {
            if ((i & 2) != 0) {
                function0 = null;
            }
            if ((i & 4) != 0) {
                function1 = null;
            }
            if ((i & 8) != 0) {
                function2 = null;
            }
            return companion.newInstance(doubleSelectConfig, function0, function1, function2);
        }

        @NotNull
        public final DoubleSelectDialog newInstance(@NotNull DoubleSelectConfig config, @Nullable Function0<Unit> onLeftClick, @Nullable Function0<Unit> onRightClick, @Nullable Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(config, "config");
            DoubleSelectDialog doubleSelectDialog = new DoubleSelectDialog();
            Bundle bundle = new Bundle();
            bundle.putBundle("config", config.toBundle());
            doubleSelectDialog.setArguments(bundle);
            doubleSelectDialog.onLeftClick = onLeftClick;
            doubleSelectDialog.onRightClick = onRightClick;
            doubleSelectDialog.onDismiss = onDismiss;
            return doubleSelectDialog;
        }

        public Companion() {
        }
    }

    private final void e() {
        getBinding().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoubleSelectDialog.f(this.a, view);
            }
        });
        getBinding().btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoubleSelectDialog.g(this.a, view);
            }
        });
    }

    public static final void f(DoubleSelectDialog doubleSelectDialog, View view) {
        Function0<Unit> function0 = doubleSelectDialog.onLeftClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void g(DoubleSelectDialog doubleSelectDialog, View view) {
        Function0<Unit> function0 = doubleSelectDialog.onRightClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void dismiss() {
        super.dismiss();
        Function0<Unit> function0 = this.onDismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    public float getDialogMargin() {
        DoubleSelectConfig doubleSelectConfig = this.config;
        if (doubleSelectConfig == null || !doubleSelectConfig.getUseAlertMetrics()) {
            return ConvertUtils.dp2px(50.0f);
        }
        return (ScreenUtils.getScreenWidth() - Math.min(ConvertUtils.dp2px(270.0f), ScreenUtils.getScreenWidth() - ConvertUtils.dp2px(40.0f))) / 2.0f;
    }

    public final void h() {
        DoubleSelectConfig doubleSelectConfig = this.config;
        if (doubleSelectConfig != null) {
            if (doubleSelectConfig.getUseAlertMetrics()) {
                getBinding().tvTitle.setTextSize(17.0f);
                getBinding().tvContent.setTextSize(13.0f);
                getBinding().btnCancel.setTextSize(17.0f);
                getBinding().btnConfirm.setTextSize(17.0f);
            }
            String title = doubleSelectConfig.getTitle();
            if (title == null || title.length() == 0) {
                getBinding().tvTitle.setVisibility(8);
            } else {
                getBinding().tvTitle.setText(doubleSelectConfig.getTitle());
                getBinding().tvTitle.setVisibility(0);
            }
            getBinding().tvContent.setText(doubleSelectConfig.getContent());
            getBinding().btnCancel.setText(doubleSelectConfig.getLeftButtonText());
            getBinding().btnConfirm.setText(doubleSelectConfig.getRightButtonText());
            Integer leftButtonColor = doubleSelectConfig.getLeftButtonColor();
            if (leftButtonColor != null) {
                getBinding().btnCancel.setTextColor(ColorUtils.getColor(leftButtonColor.intValue()));
            }
            Integer rightButtonColor = doubleSelectConfig.getRightButtonColor();
            if (rightButtonColor != null) {
                getBinding().btnConfirm.setTextColor(ColorUtils.getColor(rightButtonColor.intValue()));
            }
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Bundle bundle;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (bundle = arguments.getBundle("config")) == null) {
            return;
        }
        this.config = DoubleSelectConfig.INSTANCE.fromBundle(bundle);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        h();
        e();
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    @NotNull
    public DialogDoubleSelectBinding initializeViewBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogDoubleSelectBinding dialogDoubleSelectBindingInflate = DialogDoubleSelectBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogDoubleSelectBindingInflate, "inflate(...)");
        return dialogDoubleSelectBindingInflate;
    }
}
