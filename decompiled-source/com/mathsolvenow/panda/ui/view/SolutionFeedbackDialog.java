package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolutionFeedbackDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u000f\u001a\u00020\r2@\b\u0002\u0010\u000e\u001a:\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0019\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/SolutionFeedbackDialog;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", RewardPlus.NAME, "feedback", "", "selectedTags", "", "onSubmitClickListener", "show", "(Lkotlin/jvm/functions/Function2;)V", "dismiss", "()V", "Lcom/mathsolvenow/panda/ui/view/TextFlexboxLayout;", "textFlexboxLayout", "Landroid/widget/EditText;", "editText", "Lcom/mathsolvenow/panda/ui/view/SubmitButton;", "submitButton", "g", "(Lcom/mathsolvenow/panda/ui/view/TextFlexboxLayout;Landroid/widget/EditText;Lcom/mathsolvenow/panda/ui/view/SubmitButton;)V", "a", "Landroid/content/Context;", "", "Lcom/mathsolvenow/panda/ui/view/FlexTagData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "tags", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "c", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "dialog", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolutionFeedbackDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionFeedbackDialog.kt\ncom/mathsolvenow/panda/ui/view/SolutionFeedbackDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1563#2:95\n1634#2,3:96\n*S KotlinDebug\n*F\n+ 1 SolutionFeedbackDialog.kt\ncom/mathsolvenow/panda/ui/view/SolutionFeedbackDialog\n*L\n68#1:95\n68#1:96,3\n*E\n"})
public final class SolutionFeedbackDialog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<FlexTagData> tags;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final BottomSheetDialog dialog;

    public SolutionFeedbackDialog(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        String string = context.getString(R.string.wrong_answer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FlexTagData flexTagData = new FlexTagData(string, null, 2, null);
        String string2 = context.getString(R.string.incomplete_answer);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        FlexTagData flexTagData2 = new FlexTagData(string2, null, 2, null);
        String string3 = context.getString(R.string.not_enough_steps);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        FlexTagData flexTagData3 = new FlexTagData(string3, null, 2, null);
        String string4 = context.getString(R.string.too_slow);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        FlexTagData flexTagData4 = new FlexTagData(string4, null, 2, null);
        String string5 = context.getString(R.string.no_graph);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        FlexTagData flexTagData5 = new FlexTagData(string5, null, 2, null);
        String string6 = context.getString(R.string.too_many_ads);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.tags = CollectionsKt.mutableListOf(new FlexTagData[]{flexTagData, flexTagData2, flexTagData3, flexTagData4, flexTagData5, new FlexTagData(string6, null, 2, null)});
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.CustomBottomSheetDialogTheme);
        bottomSheetDialog.setContentView(LayoutInflater.from(bottomSheetDialog.getContext()).inflate(R.layout.dialog_solution_no_feedback, (ViewGroup) null));
        this.dialog = bottomSheetDialog;
    }

    public static final Unit d(SolutionFeedbackDialog solutionFeedbackDialog, TextFlexboxLayout textFlexboxLayout, NoConflictEditText noConflictEditText, SubmitButton submitButton, FlexTagData flexTagData) {
        Intrinsics.checkNotNullParameter(flexTagData, "it");
        solutionFeedbackDialog.g(textFlexboxLayout, noConflictEditText, submitButton);
        return Unit.INSTANCE;
    }

    public static final void e(NoConflictEditText noConflictEditText, TextFlexboxLayout textFlexboxLayout, Function2 function2, SolutionFeedbackDialog solutionFeedbackDialog, View view) {
        Collection collectionEmptyList;
        List<TextView> selectedTags;
        String strValueOf = String.valueOf(noConflictEditText != null ? noConflictEditText.getText() : null);
        if (textFlexboxLayout == null || (selectedTags = textFlexboxLayout.getSelectedTags()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            List<TextView> list = selectedTags;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                collectionEmptyList.add(((TextView) it.next()).getText().toString());
            }
        }
        if (function2 != null) {
            function2.invoke(strValueOf, collectionEmptyList);
        }
        solutionFeedbackDialog.dialog.dismiss();
    }

    public static final void f(SolutionFeedbackDialog solutionFeedbackDialog, View view) {
        solutionFeedbackDialog.dialog.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void show$default(SolutionFeedbackDialog solutionFeedbackDialog, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = null;
        }
        solutionFeedbackDialog.show(function2);
    }

    public final void dismiss() {
        this.dialog.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(TextFlexboxLayout textFlexboxLayout, EditText editText, SubmitButton submitButton) {
        Editable text = editText != null ? editText.getText() : null;
        boolean z = true;
        boolean z2 = text == null || StringsKt.isBlank(text);
        List<TextView> selectedTags = textFlexboxLayout != null ? textFlexboxLayout.getSelectedTags() : null;
        boolean z3 = selectedTags == null || selectedTags.isEmpty();
        if (submitButton != 0) {
            if (z2 && z3) {
                z = false;
            }
            submitButton.setEnabled(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View, com.mathsolvenow.panda.ui.view.SubmitButton] */
    public final void show(@Nullable final Function2<? super String, ? super List<String>, Unit> onSubmitClickListener) {
        final TextFlexboxLayout textFlexboxLayout = (TextFlexboxLayout) this.dialog.findViewById(R.id.tfl_feedback);
        final NoConflictEditText noConflictEditText = (NoConflictEditText) this.dialog.findViewById(R.id.et_feedback);
        final ?? r2 = (SubmitButton) this.dialog.findViewById(R.id.btn_submit);
        TextView textView = (TextView) this.dialog.findViewById(R.id.ic_close);
        if (noConflictEditText != null) {
            BottomSheetDialog bottomSheetDialog = this.dialog;
            Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatDialog");
            noConflictEditText.setParentScrollView(bottomSheetDialog);
        }
        if (textFlexboxLayout != null) {
            textFlexboxLayout.setTags(this.tags);
        }
        if (textFlexboxLayout != null) {
            textFlexboxLayout.setOnTagChangeListener(new Function1() { // from class: com.mathsolvenow.panda.ui.view.s1
                public final Object invoke(Object obj) {
                    return SolutionFeedbackDialog.d(this.a, textFlexboxLayout, noConflictEditText, r2, (FlexTagData) obj);
                }
            });
        }
        if (noConflictEditText != null) {
            noConflictEditText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.view.SolutionFeedbackDialog.show.2
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    SolutionFeedbackDialog.this.g(textFlexboxLayout, noConflictEditText, r2);
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }
            });
        }
        g(textFlexboxLayout, noConflictEditText, r2);
        if (r2 != 0) {
            r2.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.t1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SolutionFeedbackDialog.e(noConflictEditText, textFlexboxLayout, onSubmitClickListener, this, view);
                }
            });
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.u1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SolutionFeedbackDialog.f(this.a, view);
                }
            });
        }
        this.dialog.show();
    }
}
