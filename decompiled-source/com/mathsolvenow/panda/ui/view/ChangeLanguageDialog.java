package com.mathsolvenow.panda.ui.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LanguageUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.LanguageItem;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChangeLanguageDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/ui/view/ChangeLanguageDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "o", "(Landroid/view/View;)V", "l", "j", "", "languageCode", "i", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/ui/view/ChangeLanguageDialog$OnLanguageChangeListener;", "a", "Lcom/mathsolvenow/panda/ui/view/ChangeLanguageDialog$OnLanguageChangeListener;", "getOnLanguageChangeListener", "()Lcom/mathsolvenow/panda/ui/view/ChangeLanguageDialog$OnLanguageChangeListener;", "setOnLanguageChangeListener", "(Lcom/mathsolvenow/panda/ui/view/ChangeLanguageDialog$OnLanguageChangeListener;)V", "onLanguageChangeListener", "Lcom/mathsolvenow/panda/ui/view/LanguageAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/view/LanguageAdapter;", "adapter", "c", "Lkotlin/Lazy;", "h", "()Ljava/lang/String;", "currentLanguage", "OnLanguageChangeListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangeLanguageDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeLanguageDialog.kt\ncom/mathsolvenow/panda/ui/view/ChangeLanguageDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,157:1\n28#2:158\n*S KotlinDebug\n*F\n+ 1 ChangeLanguageDialog.kt\ncom/mathsolvenow/panda/ui/view/ChangeLanguageDialog\n*L\n57#1:158\n*E\n"})
public final class ChangeLanguageDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public OnLanguageChangeListener onLanguageChangeListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public LanguageAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy currentLanguage = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.view.o
        public final Object invoke() {
            return ChangeLanguageDialog.g();
        }
    });

    /* JADX INFO: compiled from: ChangeLanguageDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/ChangeLanguageDialog$OnLanguageChangeListener;", "", "onLanguageChanged", "", "languageCode", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnLanguageChangeListener {
        void onLanguageChanged(@NotNull String languageCode);
    }

    public static final String g() {
        return LanguageUtil.INSTANCE.getLanguage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -1;
            }
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    public static final Unit m(ChangeLanguageDialog changeLanguageDialog, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        changeLanguageDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final void n(ChangeLanguageDialog changeLanguageDialog, View view) {
        changeLanguageDialog.dismissAllowingStateLoss();
    }

    public static final void p(LanguageAdapter languageAdapter, ChangeLanguageDialog changeLanguageDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        LanguageItem languageItem = (LanguageItem) languageAdapter.getItem(i);
        if (languageItem != null) {
            changeLanguageDialog.i(languageItem.getCode());
        }
    }

    @Nullable
    public final OnLanguageChangeListener getOnLanguageChangeListener() {
        return this.onLanguageChangeListener;
    }

    public final String h() {
        return (String) this.currentLanguage.getValue();
    }

    public final void i(String languageCode) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Language_Setting_Change, MapsKt.mapOf(new Pair[]{TuplesKt.to("oldLanguage", h()), TuplesKt.to("newLanguage", languageCode)}));
        if (!Intrinsics.areEqual(h(), languageCode)) {
            LanguageUtil.INSTANCE.clearPreferredSolveLanguage();
        }
        if (StringsKt.contains$default(languageCode, "-", false, 2, (Object) null)) {
            List listSplit$default = StringsKt.split$default(languageCode, new String[]{"-"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                LanguageUtils.applyLanguage(new Locale((String) listSplit$default.get(0), (String) listSplit$default.get(1)));
            }
        } else {
            LanguageUtils.applyLanguage(new Locale(languageCode));
        }
        OnLanguageChangeListener onLanguageChangeListener = this.onLanguageChangeListener;
        if (onLanguageChangeListener != null) {
            onLanguageChangeListener.onLanguageChanged(languageCode);
        }
        dismissAllowingStateLoss();
    }

    public final void j() {
        List<LanguageItem> supportedLanguages = LanguageUtil.INSTANCE.getSupportedLanguages(h());
        LanguageAdapter languageAdapter = this.adapter;
        if (languageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            languageAdapter = null;
        }
        languageAdapter.submitList(supportedLanguages);
    }

    public final void l(View view) {
        View viewFindViewById = view.findViewById(R.id.layoutChangeLanguage);
        Intrinsics.checkNotNull(viewFindViewById);
        ViewExtKt.clickNoRepeat$default(viewFindViewById, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.l
            public final Object invoke(Object obj) {
                return ChangeLanguageDialog.m(this.a, (View) obj);
            }
        }, 1, null);
        View viewFindViewById2 = view.findViewById(R.id.txt_cancel);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChangeLanguageDialog.n(this.a, view2);
                }
            });
        }
    }

    public final void o(View view) {
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_languages);
        final LanguageAdapter languageAdapter = new LanguageAdapter();
        languageAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.mathsolvenow.panda.ui.view.k
            public final void onClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                ChangeLanguageDialog.p(languageAdapter, this, baseQuickAdapter, view2, i);
            }
        });
        this.adapter = languageAdapter;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(recyclerViewFindViewById.getContext()));
        RecyclerView.Adapter adapter = this.adapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            adapter = null;
        }
        recyclerViewFindViewById.setAdapter(adapter);
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.getBehavior().setState(3);
        bottomSheetDialog.getBehavior().setFitToContents(false);
        bottomSheetDialog.getBehavior().setSkipCollapsed(true);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.view.n
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ChangeLanguageDialog.k(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.dialog_change_language, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        o(view);
        l(view);
        j();
    }

    public final void setOnLanguageChangeListener(@Nullable OnLanguageChangeListener onLanguageChangeListener) {
        this.onLanguageChangeListener = onLanguageChangeListener;
    }
}
