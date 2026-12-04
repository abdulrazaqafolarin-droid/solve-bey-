package com.mathsolvenow.panda.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.StringUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.DialogSubscriptionResultBinding;
import com.mathsolvenow.panda.ui.dialog.SubscriptionResultDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SubscriptionResultDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog;", "Lcom/mathsolvenow/panda/ui/dialog/StatelessDialogFragment;", "<init>", "()V", "", "j", "g", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/mathsolvenow/panda/databinding/DialogSubscriptionResultBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/databinding/DialogSubscriptionResultBinding;", "_binding", "e", "()Lcom/mathsolvenow/panda/databinding/DialogSubscriptionResultBinding;", "binding", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscriptionResultDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionResultDialog.kt\ncom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,115:1\n28#2:116\n*S KotlinDebug\n*F\n+ 1 SubscriptionResultDialog.kt\ncom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog\n*L\n33#1:116\n*E\n"})
public final class SubscriptionResultDialog extends StatelessDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public DialogSubscriptionResultBinding _binding;

    /* JADX INFO: compiled from: SubscriptionResultDialog.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog$Companion;", "", "<init>", "()V", "", "expiresTimestamp", "Lcom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog;", "newCancelInstance", "(J)Lcom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog;", "newReactivateInstance", "()Lcom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog;", "", CampaignEx.JSON_KEY_TITLE, "description", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/dialog/SubscriptionResultDialog;", "timestamp", "a", "(J)Ljava/lang/String;", "ARG_TITLE", "Ljava/lang/String;", "ARG_DESCRIPTION", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(long timestamp) {
            if (timestamp <= 0) {
                return "";
            }
            try {
                String str = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH).format(new Date(timestamp));
                Intrinsics.checkNotNull(str);
                return str;
            } catch (Exception unused) {
                return "";
            }
        }

        public final SubscriptionResultDialog b(String title, String description) {
            SubscriptionResultDialog subscriptionResultDialog = new SubscriptionResultDialog();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_description", description);
            subscriptionResultDialog.setArguments(bundle);
            return subscriptionResultDialog;
        }

        @NotNull
        public final SubscriptionResultDialog newCancelInstance(long expiresTimestamp) {
            String strA = a(expiresTimestamp);
            String string = strA.length() == 0 ? StringUtils.getString(R.string.sp_cancel_result_desc_no_date) : StringUtils.getString(R.string.sp_cancel_result_desc, new Object[]{strA});
            String string2 = StringUtils.getString(R.string.sp_cancel_result_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Intrinsics.checkNotNull(string);
            return b(string2, string);
        }

        @NotNull
        public final SubscriptionResultDialog newReactivateInstance() {
            String string = StringUtils.getString(R.string.sp_reactivate_result_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = StringUtils.getString(R.string.sp_reactivate_result_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return b(string, string2);
        }

        public Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
        }
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    private final void g() {
        e().ivClose.setOnClickListener(new View.OnClickListener() { // from class: g1.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscriptionResultDialog.h(this.a, view);
            }
        });
        e().btnOk.setOnClickListener(new View.OnClickListener() { // from class: g1.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscriptionResultDialog.i(this.a, view);
            }
        });
    }

    public static final void h(SubscriptionResultDialog subscriptionResultDialog, View view) {
        subscriptionResultDialog.dismiss();
    }

    public static final void i(SubscriptionResultDialog subscriptionResultDialog, View view) {
        subscriptionResultDialog.dismiss();
    }

    private final void j() {
        AppCompatTextView appCompatTextView = e().tvTitle;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("arg_title") : null;
        if (string == null) {
            string = "";
        }
        appCompatTextView.setText(string);
        AppCompatTextView appCompatTextView2 = e().tvDescription;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("arg_description") : null;
        appCompatTextView2.setText(string2 != null ? string2 : "");
    }

    public final DialogSubscriptionResultBinding e() {
        DialogSubscriptionResultBinding dialogSubscriptionResultBinding = this._binding;
        Intrinsics.checkNotNull(dialogSubscriptionResultBinding);
        return dialogSubscriptionResultBinding;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: g1.w0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                SubscriptionResultDialog.f(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogSubscriptionResultBinding.inflate(inflater, container, false);
        ShapeConstraintLayout root = e().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        j();
        g();
    }
}
