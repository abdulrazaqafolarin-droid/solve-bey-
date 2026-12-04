package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TypeWriterLayout.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\"\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/TypewriterTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", MimeTypes.BASE_TYPE_TEXT, "", "animateText", "(Ljava/lang/String;)V", "a", "()V", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isCursorBlinking", "()Z", "setCursorBlinking", "(Z)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypewriterTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isCursorBlinking;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TypewriterTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        this.isCursorBlinking = true;
        this.handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.TypewriterTextView$blinkCursor$cursorRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (booleanRef.element) {
                    AppCompatTextView appCompatTextView = this;
                    appCompatTextView.setText(((Object) appCompatTextView.getText()) + "|");
                } else {
                    AppCompatTextView appCompatTextView2 = this;
                    CharSequence text = appCompatTextView2.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    appCompatTextView2.setText(StringsKt.removeSuffix(text, "|"));
                }
                Ref.BooleanRef booleanRef2 = booleanRef;
                booleanRef2.element = !booleanRef2.element;
                this.handler.postDelayed(this, 500L);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void animateText(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        if (text.length() == 0) {
            return;
        }
        setText("");
        this.isCursorBlinking = false;
        this.handler.removeCallbacksAndMessages(null);
        final Ref.IntRef intRef = new Ref.IntRef();
        this.handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.TypewriterTextView$animateText$runnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (intRef.element >= text.length()) {
                    this.a();
                    return;
                }
                AppCompatTextView appCompatTextView = this;
                CharSequence text2 = appCompatTextView.getText();
                char cCharAt = text.charAt(intRef.element);
                StringBuilder sb = new StringBuilder();
                sb.append((Object) text2);
                sb.append(cCharAt);
                appCompatTextView.setText(sb.toString());
                intRef.element++;
                this.handler.postDelayed(this, 100L);
            }
        });
    }

    /* JADX INFO: renamed from: isCursorBlinking, reason: from getter */
    public final boolean getIsCursorBlinking() {
        return this.isCursorBlinking;
    }

    public final void setCursorBlinking(boolean z) {
        this.isCursorBlinking = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TypewriterTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TypewriterTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TypewriterTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.handler = new Handler();
    }
}
