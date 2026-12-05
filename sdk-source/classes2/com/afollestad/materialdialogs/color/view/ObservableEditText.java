package com.afollestad.materialdialogs.color.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ObservableEditText.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u000b*\u0001\u001f\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0010\u001a\u00020\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\fj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\b2\b\b\u0001\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018R(\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\fj\u0002`\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010%\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010(\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/afollestad/materialdialogs/color/view/ObservableEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lkotlin/Function1;", "", "Lcom/afollestad/materialdialogs/color/view/TextListener;", "listener", "observe", "(Lkotlin/jvm/functions/Function1;)V", "", TtmlNode.RUBY_TEXT, "updateText", "(Ljava/lang/CharSequence;)V", "", "res", "(I)V", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function1;", "", "b", "Z", "paused", "com/afollestad/materialdialogs/color/view/ObservableEditText$watcher$1", "c", "Lcom/afollestad/materialdialogs/color/view/ObservableEditText$watcher$1;", "watcher", "getTextOrEmpty", "()Ljava/lang/String;", "textOrEmpty", "getTextLength", "()I", "textLength", TtmlNode.ATTR_TTS_COLOR}, k = 1, mv = {1, 4, 0})
public final class ObservableEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1<? super String, Unit> listener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean paused;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ObservableEditText$watcher$1 watcher;

    public /* synthetic */ ObservableEditText(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public final int getTextLength() {
        return getTextOrEmpty().length();
    }

    @NotNull
    public final String getTextOrEmpty() {
        String string;
        String string2;
        Editable text = getText();
        return (text == null || (string = text.toString()) == null || (string2 = StringsKt.trim(string).toString()) == null) ? "" : string2;
    }

    public final void observe(@Nullable Function1<? super String, Unit> listener) {
        this.listener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        addTextChangedListener(this.watcher);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        removeTextChangedListener(this.watcher);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateText(@NotNull CharSequence text) {
        Intrinsics.checkParameterIsNotNull(text, TtmlNode.RUBY_TEXT);
        this.paused = true;
        setText(text);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.afollestad.materialdialogs.color.view.ObservableEditText$watcher$1] */
    public ObservableEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.watcher = new TextWatcher() { // from class: com.afollestad.materialdialogs.color.view.ObservableEditText$watcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                this.a.paused = false;
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
                Function1 function1;
                Intrinsics.checkParameterIsNotNull(s, CmcdData.Factory.STREAMING_FORMAT_SS);
                if (this.a.paused || (function1 = this.a.listener) == null) {
                    return;
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateText(@StringRes int res) {
        this.paused = true;
        setText(res);
    }
}
