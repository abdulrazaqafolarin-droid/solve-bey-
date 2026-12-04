package com.mathsolvenow.libbase.ext.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: EditTextViewExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0002\u001a\n\u0010\n\u001a\u00020\t*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u000b\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u000b\u001a\n\u0010\b\u001a\u00020\t*\u00020\u000b\u001a\n\u0010\n\u001a\u00020\t*\u00020\u000b¨\u0006\f"}, d2 = {"afterTextChange", "", "Landroid/widget/EditText;", "afterTextChanged", "Lkotlin/Function1;", "", "textString", "textStringTrim", "isEmpty", "", "isTrimEmpty", "Landroid/widget/TextView;", "libbase_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EditTextViewExtKt {
    public static final void afterTextChange(@NotNull EditText editText, @NotNull final Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        Intrinsics.checkNotNullParameter(function1, "afterTextChanged");
        editText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.libbase.ext.view.EditTextViewExtKt.afterTextChange.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                function1.invoke(String.valueOf(s));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
    }

    public static final boolean isEmpty(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        return textString(editText).length() == 0;
    }

    public static final boolean isTrimEmpty(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        return textStringTrim(editText).length() == 0;
    }

    @NotNull
    public static final String textString(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        return editText.getText().toString();
    }

    @NotNull
    public static final String textStringTrim(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        return StringsKt.trim(textString(editText)).toString();
    }

    public static final boolean isEmpty(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        return textString(textView).length() == 0;
    }

    public static final boolean isTrimEmpty(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        return textStringTrim(textView).length() == 0;
    }

    @NotNull
    public static final String textString(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        return textView.getText().toString();
    }

    @NotNull
    public static final String textStringTrim(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        return StringsKt.trim(textString(textView)).toString();
    }
}
