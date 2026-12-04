package com.mathsolvenow.panda.ui.ocr.v9;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.mathsolvenow.panda.databinding.DialogOcrEditBinding;
import com.mathsolvenow.panda.databinding.ItemOcrSuggestionBinding;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrFuzzyEditorDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\n\u0018\u0000 02\u00020\u0001:\u000201B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R0\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010'\u001a\u0004\u0018\u00010\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R!\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "dismiss", "Lkotlin/Function1;", "", "a", "Lkotlin/jvm/functions/Function1;", "getOnSolveClick", "()Lkotlin/jvm/functions/Function1;", "setOnSolveClick", "(Lkotlin/jvm/functions/Function1;)V", "onSolveClick", "Lcom/mathsolvenow/panda/databinding/DialogOcrEditBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/databinding/DialogOcrEditBinding;", "_binding", "c", "Lkotlin/Lazy;", "h", "()Ljava/lang/String;", "initialText", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "()Ljava/util/List;", "suggestions", "g", "()Lcom/mathsolvenow/panda/databinding/DialogOcrEditBinding;", "binding", "Companion", "SuggestionAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrFuzzyEditorDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrFuzzyEditorDialog.kt\ncom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,134:1\n28#2:135\n*S KotlinDebug\n*F\n+ 1 OcrFuzzyEditorDialog.kt\ncom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog\n*L\n48#1:135\n*E\n"})
public final class OcrFuzzyEditorDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Function1<? super String, Unit> onSolveClick;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public DialogOcrEditBinding _binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy initialText = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.y
        public final Object invoke() {
            return OcrFuzzyEditorDialog.j(this.a);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy suggestions = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.z
        public final Object invoke() {
            return OcrFuzzyEditorDialog.n(this.a);
        }
    });

    /* JADX INFO: compiled from: OcrFuzzyEditorDialog.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog$Companion;", "", "<init>", "()V", "ARG_QUESTION_TEXT", "", "ARG_SUGGESTIONS", "newInstance", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog;", "questionText", "suggestions", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OcrFuzzyEditorDialog newInstance(@Nullable String questionText, @NotNull List<String> suggestions) {
            Intrinsics.checkNotNullParameter(suggestions, "suggestions");
            OcrFuzzyEditorDialog ocrFuzzyEditorDialog = new OcrFuzzyEditorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("questionText", questionText);
            bundle.putStringArrayList("suggestions", new ArrayList<>(suggestions));
            ocrFuzzyEditorDialog.setArguments(bundle);
            return ocrFuzzyEditorDialog;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: OcrFuzzyEditorDialog.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001bB)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00072\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog$SuggestionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog$SuggestionAdapter$VH;", "", "", "items", "Lkotlin/Function1;", "", "onClick", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "c", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog$SuggestionAdapter$VH;", "holder", "position", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog$SuggestionAdapter$VH;I)V", "getItemCount", "()I", "i", "Ljava/util/List;", "j", "Lkotlin/jvm/functions/Function1;", "VH", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SuggestionAdapter extends RecyclerView.Adapter<VH> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<String> items;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Function1<String, Unit> onClick;

        /* JADX INFO: compiled from: OcrFuzzyEditorDialog.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog$SuggestionAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemOcrSuggestionBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/ui/ocr/v9/OcrFuzzyEditorDialog$SuggestionAdapter;Lcom/mathsolvenow/panda/databinding/ItemOcrSuggestionBinding;)V", "", MimeTypes.BASE_TYPE_TEXT, "", "bind", "(Ljava/lang/String;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemOcrSuggestionBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public final class VH extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final ItemOcrSuggestionBinding binding;
            public final /* synthetic */ SuggestionAdapter d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VH(@NotNull SuggestionAdapter suggestionAdapter, ItemOcrSuggestionBinding itemOcrSuggestionBinding) {
                super(itemOcrSuggestionBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemOcrSuggestionBinding, "binding");
                this.d = suggestionAdapter;
                this.binding = itemOcrSuggestionBinding;
            }

            public static final void b(SuggestionAdapter suggestionAdapter, String str, View view) {
                suggestionAdapter.onClick.invoke(str);
            }

            public final void bind(@NotNull final String text) {
                Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
                this.binding.tvSuggestion.setText(text);
                ShapeRelativeLayout root = this.binding.getRoot();
                final SuggestionAdapter suggestionAdapter = this.d;
                root.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ocr.v9.d0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        OcrFuzzyEditorDialog.SuggestionAdapter.VH.b(suggestionAdapter, text, view);
                    }
                });
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SuggestionAdapter(@NotNull List<String> list, @NotNull Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(function1, "onClick");
            this.items = list;
            this.onClick = function1;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull VH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.items.get(position));
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public VH onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ItemOcrSuggestionBinding itemOcrSuggestionBindingInflate = ItemOcrSuggestionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemOcrSuggestionBindingInflate, "inflate(...)");
            return new VH(this, itemOcrSuggestionBindingInflate);
        }

        public int getItemCount() {
            return this.items.size();
        }
    }

    public static final String j(OcrFuzzyEditorDialog ocrFuzzyEditorDialog) {
        Bundle arguments = ocrFuzzyEditorDialog.getArguments();
        if (arguments != null) {
            return arguments.getString("questionText");
        }
        return null;
    }

    public static final void k(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
        }
    }

    public static final Unit l(OcrFuzzyEditorDialog ocrFuzzyEditorDialog, String str) {
        Intrinsics.checkNotNullParameter(str, "selected");
        ocrFuzzyEditorDialog.g().etQuestion.setText(str);
        ocrFuzzyEditorDialog.g().etQuestion.setSelection(str.length());
        return Unit.INSTANCE;
    }

    public static final void m(OcrFuzzyEditorDialog ocrFuzzyEditorDialog, View view) {
        String string;
        String string2;
        Editable text = ocrFuzzyEditorDialog.g().etQuestion.getText();
        if (text == null || (string2 = text.toString()) == null || (string = StringsKt.trim(string2).toString()) == null) {
            string = "";
        }
        if (string.length() > 0) {
            Function1<? super String, Unit> function1 = ocrFuzzyEditorDialog.onSolveClick;
            if (function1 != null) {
                function1.invoke(string);
            }
            ocrFuzzyEditorDialog.dismissAllowingStateLoss();
        }
    }

    public static final List n(OcrFuzzyEditorDialog ocrFuzzyEditorDialog) {
        ArrayList<String> stringArrayList;
        Bundle arguments = ocrFuzzyEditorDialog.getArguments();
        return (arguments == null || (stringArrayList = arguments.getStringArrayList("suggestions")) == null) ? CollectionsKt.emptyList() : stringArrayList;
    }

    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public final DialogOcrEditBinding g() {
        DialogOcrEditBinding dialogOcrEditBinding = this._binding;
        Intrinsics.checkNotNull(dialogOcrEditBinding);
        return dialogOcrEditBinding;
    }

    @Nullable
    public final Function1<String, Unit> getOnSolveClick() {
        return this.onSolveClick;
    }

    public final String h() {
        return (String) this.initialText.getValue();
    }

    public final List<String> i() {
        return (List) this.suggestions.getValue();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.ocr.v9.c0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                OcrFuzzyEditorDialog.k(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogOcrEditBinding.inflate(inflater, container, false);
        ShapeLinearLayout root = g().getRoot();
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
        g().etQuestion.setText(h());
        AppCompatEditText appCompatEditText = g().etQuestion;
        Editable text = g().etQuestion.getText();
        appCompatEditText.setSelection(text != null ? text.length() : 0);
        if (i().isEmpty()) {
            g().layoutFuzzy.setVisibility(8);
        } else {
            g().layoutFuzzy.setVisibility(0);
            g().rvSuggestions.setLayoutManager(new LinearLayoutManager(getContext()));
            g().rvSuggestions.setAdapter(new SuggestionAdapter(i(), new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.a0
                public final Object invoke(Object obj) {
                    return OcrFuzzyEditorDialog.l(this.a, (String) obj);
                }
            }));
        }
        g().btnNext.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ocr.v9.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OcrFuzzyEditorDialog.m(this.a, view2);
            }
        });
    }

    public final void setOnSolveClick(@Nullable Function1<? super String, Unit> function1) {
        this.onSolveClick = function1;
    }
}
