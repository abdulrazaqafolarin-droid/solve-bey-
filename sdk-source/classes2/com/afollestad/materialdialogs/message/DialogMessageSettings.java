package com.afollestad.materialdialogs.message;

import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.internal.message.LinkTransformationMethod;
import com.afollestad.materialdialogs.utils.MDUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DialogMessageSettings.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\u0013\u001a\u00020\u00002%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u001b\u001a\u00020\u00112\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0016\u0010\"\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/afollestad/materialdialogs/message/DialogMessageSettings;", "", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "Landroid/widget/TextView;", "messageTextView", "<init>", "(Lcom/afollestad/materialdialogs/MaterialDialog;Landroid/widget/TextView;)V", "", "multiplier", "lineSpacing", "(F)Lcom/afollestad/materialdialogs/message/DialogMessageSettings;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "link", "", "onLinkClick", "html", "(Lkotlin/jvm/functions/Function1;)Lcom/afollestad/materialdialogs/message/DialogMessageSettings;", "", "res", "", TtmlNode.RUBY_TEXT, "setText$core", "(Ljava/lang/Integer;Ljava/lang/CharSequence;)V", "setText", "", "isHtml", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/CharSequence;Z)Ljava/lang/CharSequence;", "Z", "b", "didSetLineSpacing", "c", "Lcom/afollestad/materialdialogs/MaterialDialog;", "d", "Landroid/widget/TextView;", "getMessageTextView", "()Landroid/widget/TextView;", "core"}, k = 1, mv = {1, 4, 0})
public final class DialogMessageSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isHtml;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean didSetLineSpacing;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MaterialDialog dialog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TextView messageTextView;

    public DialogMessageSettings(@NotNull MaterialDialog materialDialog, @NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "dialog");
        Intrinsics.checkParameterIsNotNull(textView, "messageTextView");
        this.dialog = materialDialog;
        this.messageTextView = textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DialogMessageSettings html$default(DialogMessageSettings dialogMessageSettings, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function1 = null;
        }
        return dialogMessageSettings.html(function1);
    }

    public final CharSequence a(@Nullable CharSequence charSequence, boolean z) {
        if (charSequence == null) {
            return null;
        }
        return z ? Html.fromHtml(charSequence.toString()) : charSequence;
    }

    @NotNull
    public final TextView getMessageTextView() {
        return this.messageTextView;
    }

    @NotNull
    public final DialogMessageSettings html(@Nullable Function1<? super String, Unit> onLinkClick) {
        this.isHtml = true;
        if (onLinkClick != null) {
            this.messageTextView.setTransformationMethod(new LinkTransformationMethod(onLinkClick));
        }
        this.messageTextView.setMovementMethod(LinkMovementMethod.getInstance());
        return this;
    }

    @NotNull
    public final DialogMessageSettings lineSpacing(float multiplier) {
        this.didSetLineSpacing = true;
        this.messageTextView.setLineSpacing(0.0f, multiplier);
        return this;
    }

    public final void setText$core(@StringRes @Nullable Integer res, @Nullable CharSequence text) {
        if (!this.didSetLineSpacing) {
            lineSpacing(MDUtil.INSTANCE.resolveFloat(this.dialog.getWindowContext(), R.attr.md_line_spacing_body, 1.1f));
        }
        TextView textView = this.messageTextView;
        CharSequence charSequenceA = a(text, this.isHtml);
        if (charSequenceA == null) {
            charSequenceA = MDUtil.resolveString$default(MDUtil.INSTANCE, this.dialog, res, (Integer) null, this.isHtml, 4, (Object) null);
        }
        textView.setText(charSequenceA);
    }
}
