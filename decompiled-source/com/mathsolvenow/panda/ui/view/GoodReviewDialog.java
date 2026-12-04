package com.mathsolvenow.panda.ui.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GoodReviewDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u000fJ)\u0010\u0018\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u000fJ\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/GoodReviewDialog;", "Landroid/app/Dialog;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function0;", "", "onDismiss", "setOnDismissListener", "(Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/ui/view/GoodReviewDialog;", "", CampaignEx.JSON_KEY_TITLE, "onClick", "setTitle", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/ui/view/GoodReviewDialog;", "content", "setContent", "", "imageResId", "setImage", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/ui/view/GoodReviewDialog;", MimeTypes.BASE_TYPE_TEXT, "setActionButton", "setBottomText", "Landroid/content/DialogInterface$OnShowListener;", "listener", "setOnShowListener", "(Landroid/content/DialogInterface$OnShowListener;)V", "dismiss", "()V", "Landroid/view/View;", "a", "Landroid/view/View;", "closeButton", "Landroid/widget/TextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/TextView;", "titleView", "c", "contentView", "Landroid/widget/ImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/ImageView;", "imageView", "Landroidx/appcompat/widget/AppCompatTextView;", "e", "Landroidx/appcompat/widget/AppCompatTextView;", "actionButton", "f", "bottomTextView", "", "g", "Z", "isActionButtonClick", "h", "Lkotlin/jvm/functions/Function0;", "onDismissListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoodReviewDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View closeButton;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextView titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TextView contentView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ImageView imageView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AppCompatTextView actionButton;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AppCompatTextView bottomTextView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isActionButtonClick;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismissListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodReviewDialog(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(R.layout.dialog_custom);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        View viewFindViewById = findViewById(R.id.closeButton);
        this.closeButton = viewFindViewById;
        this.titleView = (TextView) findViewById(R.id.dialogTitle);
        this.contentView = (TextView) findViewById(R.id.dialogContent);
        this.imageView = (ImageView) findViewById(R.id.introImage);
        this.actionButton = findViewById(R.id.actionButton);
        this.bottomTextView = findViewById(R.id.bottomText);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoodReviewDialog.g(this.a, view);
            }
        });
    }

    public static final void g(GoodReviewDialog goodReviewDialog, View view) {
        Function0<Unit> function0 = goodReviewDialog.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        goodReviewDialog.dismiss();
    }

    public static final void h(GoodReviewDialog goodReviewDialog, Function0 function0, View view) {
        goodReviewDialog.isActionButtonClick = true;
        if (function0 != null) {
            function0.invoke();
        }
        FirebaseLogger.INSTANCE.logEvent("Rate_Popup_Yes");
        goodReviewDialog.dismiss();
    }

    public static final void i(GoodReviewDialog goodReviewDialog, Function0 function0, View view) {
        goodReviewDialog.isActionButtonClick = true;
        if (function0 != null) {
            function0.invoke();
        }
        FirebaseLogger.INSTANCE.logEvent("Rate_Popup_No");
        goodReviewDialog.dismiss();
    }

    public static final void j(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void k(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void l(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoodReviewDialog setActionButton$default(GoodReviewDialog goodReviewDialog, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return goodReviewDialog.setActionButton(str, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoodReviewDialog setBottomText$default(GoodReviewDialog goodReviewDialog, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return goodReviewDialog.setBottomText(str, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoodReviewDialog setContent$default(GoodReviewDialog goodReviewDialog, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return goodReviewDialog.setContent(str, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoodReviewDialog setImage$default(GoodReviewDialog goodReviewDialog, Integer num, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return goodReviewDialog.setImage(num, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoodReviewDialog setTitle$default(GoodReviewDialog goodReviewDialog, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return goodReviewDialog.setTitle(str, function0);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!this.isActionButtonClick) {
            FirebaseLogger.INSTANCE.logEvent("Rate_Popup_back");
            this.isActionButtonClick = false;
        }
        super.dismiss();
    }

    @NotNull
    public final GoodReviewDialog setActionButton(@Nullable String text, @Nullable final Function0<Unit> onClick) {
        if (text != null) {
            this.actionButton.setText(text);
            this.actionButton.setVisibility(0);
            this.actionButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GoodReviewDialog.h(this.a, onClick, view);
                }
            });
        } else {
            this.actionButton.setVisibility(8);
        }
        return this;
    }

    @NotNull
    public final GoodReviewDialog setBottomText(@Nullable String text, @Nullable final Function0<Unit> onClick) {
        if (text != null) {
            this.bottomTextView.setText(text);
            this.bottomTextView.setVisibility(0);
            this.bottomTextView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GoodReviewDialog.i(this.a, onClick, view);
                }
            });
        } else {
            this.bottomTextView.setVisibility(8);
        }
        return this;
    }

    @NotNull
    public final GoodReviewDialog setContent(@Nullable String content, @Nullable final Function0<Unit> onClick) {
        if (content != null) {
            this.contentView.setText(content);
            this.contentView.setVisibility(0);
            this.contentView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GoodReviewDialog.j(onClick, view);
                }
            });
        } else {
            this.contentView.setVisibility(8);
        }
        return this;
    }

    @NotNull
    public final GoodReviewDialog setImage(@Nullable Integer imageResId, @Nullable final Function0<Unit> onClick) {
        if (imageResId != null) {
            this.imageView.setImageResource(imageResId.intValue());
            this.imageView.setVisibility(0);
            this.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GoodReviewDialog.k(onClick, view);
                }
            });
        } else {
            this.imageView.setVisibility(8);
        }
        return this;
    }

    @NotNull
    public final GoodReviewDialog setOnDismissListener(@Nullable Function0<Unit> onDismiss) {
        this.onDismissListener = onDismiss;
        return this;
    }

    @Override // android.app.Dialog
    public void setOnShowListener(@Nullable DialogInterface.OnShowListener listener) {
        super.setOnShowListener(listener);
        FirebaseLogger.INSTANCE.logEvent("Rate_Popup_Viewed");
        CacheUtil.INSTANCE.setLastShowGoodeReviewTime(System.currentTimeMillis());
    }

    @NotNull
    public final GoodReviewDialog setTitle(@Nullable String title, @Nullable final Function0<Unit> onClick) {
        if (title != null) {
            this.titleView.setText(title);
            this.titleView.setVisibility(0);
            this.titleView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GoodReviewDialog.l(onClick, view);
                }
            });
        } else {
            this.titleView.setVisibility(8);
        }
        return this;
    }
}
