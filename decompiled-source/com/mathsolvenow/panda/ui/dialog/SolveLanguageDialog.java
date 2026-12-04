package com.mathsolvenow.panda.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.SolveLanguageConfig;
import com.mathsolvenow.panda.app.util.SolveLanguageItem;
import com.mathsolvenow.panda.ui.dialog.SolveLanguageDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveLanguageDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u0002@?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00109R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010=¨\u0006A"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "", "g", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "dismiss", "i", "(Landroid/view/View;)V", "", "Lcom/mathsolvenow/panda/app/util/SolveLanguageItem;", "languages", "m", "(Ljava/util/List;)V", "n", "h", "", MBridgeConstans.DYNAMIC_VIEW_WX_QUERY, "e", "(Ljava/lang/String;)V", "languageItem", "f", "(Lcom/mathsolvenow/panda/app/util/SolveLanguageItem;)V", "Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog$OnLanguageSelectedListener;", "a", "Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog$OnLanguageSelectedListener;", "getOnLanguageSelectedListener", "()Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog$OnLanguageSelectedListener;", "setOnLanguageSelectedListener", "(Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog$OnLanguageSelectedListener;)V", "onLanguageSelectedListener", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "currentLanguageCode", "Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageAdapter;", "c", "Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageAdapter;", "otherLanguagesAdapter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "allLanguages", "filteredLanguages", "", "Z", "isSearching", "Companion", "OnLanguageSelectedListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveLanguageDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveLanguageDialog.kt\ncom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n1869#2:325\n1761#2,3:326\n1870#2:329\n1056#2:330\n774#2:331\n865#2,2:332\n774#2:334\n865#2,2:335\n774#2:337\n865#2,2:338\n*S KotlinDebug\n*F\n+ 1 SolveLanguageDialog.kt\ncom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog\n*L\n162#1:325\n164#1:326,3\n162#1:329\n177#1:330\n208#1:331\n208#1:332,2\n234#1:334\n234#1:335,2\n267#1:337\n267#1:338,2\n*E\n"})
public final class SolveLanguageDialog extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public OnLanguageSelectedListener onLanguageSelectedListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String currentLanguageCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public SolveLanguageAdapter otherLanguagesAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<SolveLanguageItem> allLanguages = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<SolveLanguageItem> filteredLanguages = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isSearching;

    /* JADX INFO: compiled from: SolveLanguageDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog$Companion;", "", "<init>", "()V", "ARG_CURRENT_LANGUAGE", "", "newInstance", "Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog;", "currentLanguageCode", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SolveLanguageDialog newInstance(@Nullable String currentLanguageCode) {
            SolveLanguageDialog solveLanguageDialog = new SolveLanguageDialog();
            Bundle bundle = new Bundle();
            bundle.putString("current_language", currentLanguageCode);
            solveLanguageDialog.setArguments(bundle);
            return solveLanguageDialog;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: SolveLanguageDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageDialog$OnLanguageSelectedListener;", "", "onLanguageSelected", "", "languageCode", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnLanguageSelectedListener {
        void onLanguageSelected(@NotNull String languageCode);
    }

    private final void g() {
        this.allLanguages.clear();
        this.allLanguages.addAll(SolveLanguageConfig.INSTANCE.getAllLanguages());
        m(this.allLanguages);
        this.filteredLanguages.addAll(this.allLanguages);
        n();
    }

    public static final Unit j(SolveLanguageDialog solveLanguageDialog, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        solveLanguageDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final Unit l(SolveLanguageDialog solveLanguageDialog, SolveLanguageItem solveLanguageItem) {
        Intrinsics.checkNotNullParameter(solveLanguageItem, "languageItem");
        solveLanguageDialog.f(solveLanguageItem);
        return Unit.INSTANCE;
    }

    public void dismiss() {
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void e(String query) {
        Collection<? extends SolveLanguageItem> mutableList;
        this.isSearching = query.length() > 0;
        if (query.length() == 0) {
            mutableList = new ArrayList<>(this.allLanguages);
        } else {
            String lowerCase = query.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<SolveLanguageItem> list = this.allLanguages;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                SolveLanguageItem solveLanguageItem = (SolveLanguageItem) obj;
                String englishName = solveLanguageItem.getEnglishName();
                Locale locale = Locale.ROOT;
                String lowerCase2 = englishName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!StringsKt.contains$default(lowerCase2, lowerCase, false, 2, (Object) null)) {
                    String lowerCase3 = solveLanguageItem.getNativeName().toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (!StringsKt.contains$default(lowerCase3, lowerCase, false, 2, (Object) null)) {
                        String lowerCase4 = solveLanguageItem.getIso6391().toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        if (!StringsKt.contains$default(lowerCase4, lowerCase, false, 2, (Object) null)) {
                            String lowerCase5 = solveLanguageItem.getAppLocaleAbbr().toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                            if (StringsKt.contains$default(lowerCase5, lowerCase, false, 2, (Object) null)) {
                            }
                        }
                    }
                }
                arrayList.add(obj);
            }
            mutableList = CollectionsKt.toMutableList(arrayList);
        }
        this.filteredLanguages.clear();
        this.filteredLanguages.addAll(mutableList);
        n();
    }

    public final void f(SolveLanguageItem languageItem) {
        OnLanguageSelectedListener onLanguageSelectedListener = this.onLanguageSelectedListener;
        if (onLanguageSelectedListener != null) {
            onLanguageSelectedListener.onLanguageSelected(languageItem.getIso6391());
        }
        dismissAllowingStateLoss();
    }

    @Nullable
    public final OnLanguageSelectedListener getOnLanguageSelectedListener() {
        return this.onLanguageSelectedListener;
    }

    public final void h(View view) {
        ((EditText) view.findViewById(R.id.etSearch)).addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.dialog.SolveLanguageDialog$setupSearch$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String string;
                String string2;
                if (s == null || (string2 = s.toString()) == null || (string = StringsKt.trim(string2).toString()) == null) {
                    string = "";
                }
                this.a.e(string);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
    }

    public final void i(View view) {
        View viewFindViewById = view.findViewById(R.id.btnClose);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewExtKt.clickNoRepeat$default(viewFindViewById, 0L, new Function1() { // from class: g1.t0
            public final Object invoke(Object obj) {
                return SolveLanguageDialog.j(this.a, (View) obj);
            }
        }, 1, null);
        view.findViewById(R.id.layoutCurrentLanguage).setOnClickListener(new View.OnClickListener() { // from class: g1.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SolveLanguageDialog.k(view2);
            }
        });
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rvOtherLanguages);
        this.otherLanguagesAdapter = new SolveLanguageAdapter(new Function1() { // from class: g1.v0
            public final Object invoke(Object obj) {
                return SolveLanguageDialog.l(this.a, (SolveLanguageItem) obj);
            }
        });
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView.Adapter adapter = this.otherLanguagesAdapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otherLanguagesAdapter");
            adapter = null;
        }
        recyclerViewFindViewById.setAdapter(adapter);
    }

    public final void m(List<SolveLanguageItem> languages) {
        final List listListOf = CollectionsKt.listOf(new String[]{"en", "es", "es-ES", "es-LA", "pt", "hi", "id", "fr", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "ja", "ko", "ar", "ru"});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SolveLanguageItem solveLanguageItem : languages) {
            String iso6391 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(solveLanguageItem.getIso6391(), new String[]{"-"}, false, 0, 6, (Object) null));
            if (iso6391 == null) {
                iso6391 = solveLanguageItem.getIso6391();
            }
            List list = listListOf;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        if (StringsKt.equals(solveLanguageItem.getIso6391(), str, true) || StringsKt.equals(iso6391, str, true)) {
                            arrayList.add(solveLanguageItem);
                        }
                    }
                }
            }
            arrayList2.add(solveLanguageItem);
        }
        Collection<? extends SolveLanguageItem> collectionSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.mathsolvenow.panda.ui.dialog.SolveLanguageDialog$sortLanguagesByPriority$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int i;
                SolveLanguageItem solveLanguageItem2 = (SolveLanguageItem) t;
                String iso6392 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(solveLanguageItem2.getIso6391(), new String[]{"-"}, false, 0, 6, (Object) null));
                if (iso6392 == null) {
                    iso6392 = solveLanguageItem2.getIso6391();
                }
                Iterator it2 = listListOf.iterator();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = -1;
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    String str2 = (String) it2.next();
                    if (StringsKt.equals(solveLanguageItem2.getIso6391(), str2, true) || StringsKt.equals(iso6392, str2, true)) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    i3 = Integer.MAX_VALUE;
                }
                Integer numValueOf = Integer.valueOf(i3);
                SolveLanguageItem solveLanguageItem3 = (SolveLanguageItem) t2;
                String iso6393 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(solveLanguageItem3.getIso6391(), new String[]{"-"}, false, 0, 6, (Object) null));
                if (iso6393 == null) {
                    iso6393 = solveLanguageItem3.getIso6391();
                }
                for (String str3 : listListOf) {
                    if (StringsKt.equals(solveLanguageItem3.getIso6391(), str3, true) || StringsKt.equals(iso6393, str3, true)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i >= 0 ? i : Integer.MAX_VALUE));
            }
        });
        languages.clear();
        languages.addAll(collectionSortedWith);
        languages.addAll(arrayList2);
    }

    public final void n() {
        SolveLanguageAdapter solveLanguageAdapter;
        Object next;
        View viewFindViewById;
        Collection arrayList;
        View viewFindViewById2;
        View viewFindViewById3;
        Collection arrayList2;
        View viewFindViewById4;
        View viewFindViewById5;
        View viewFindViewById6;
        Iterator<T> it = this.allLanguages.iterator();
        do {
            solveLanguageAdapter = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals(((SolveLanguageItem) next).getIso6391(), this.currentLanguageCode, true));
        SolveLanguageItem solveLanguageItem = (SolveLanguageItem) next;
        if (this.isSearching) {
            View view = getView();
            if (view != null && (viewFindViewById6 = view.findViewById(R.id.layoutCurrentLanguage)) != null) {
                viewFindViewById6.setVisibility(8);
            }
            View view2 = getView();
            if (view2 != null && (viewFindViewById5 = view2.findViewById(R.id.tvCurrentLanguageTitle)) != null) {
                viewFindViewById5.setVisibility(8);
            }
            View view3 = getView();
            if (view3 != null && (viewFindViewById4 = view3.findViewById(R.id.tvOtherLanguagesTitle)) != null) {
                viewFindViewById4.setVisibility(8);
            }
            if (solveLanguageItem != null) {
                List<SolveLanguageItem> list = this.filteredLanguages;
                arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!StringsKt.equals(((SolveLanguageItem) obj).getIso6391(), solveLanguageItem.getIso6391(), true)) {
                        arrayList2.add(obj);
                    }
                }
            } else {
                arrayList2 = this.filteredLanguages;
            }
            SolveLanguageAdapter solveLanguageAdapter2 = this.otherLanguagesAdapter;
            if (solveLanguageAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otherLanguagesAdapter");
            } else {
                solveLanguageAdapter = solveLanguageAdapter2;
            }
            solveLanguageAdapter.submitList(new ArrayList(arrayList2));
            return;
        }
        View view4 = getView();
        View viewFindViewById7 = view4 != null ? view4.findViewById(R.id.layoutCurrentLanguage) : null;
        if (solveLanguageItem == null || viewFindViewById7 == null) {
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(8);
            }
            View view5 = getView();
            if (view5 != null && (viewFindViewById = view5.findViewById(R.id.tvCurrentLanguageTitle)) != null) {
                viewFindViewById.setVisibility(8);
            }
        } else {
            viewFindViewById7.setVisibility(0);
            View view6 = getView();
            if (view6 != null && (viewFindViewById3 = view6.findViewById(R.id.tvCurrentLanguageTitle)) != null) {
                viewFindViewById3.setVisibility(0);
            }
            AppCompatTextView appCompatTextViewFindViewById = viewFindViewById7.findViewById(R.id.tvLanguageName);
            if (appCompatTextViewFindViewById != null) {
                appCompatTextViewFindViewById.setText(solveLanguageItem.getNativeName() + " - " + solveLanguageItem.getEnglishName());
            }
        }
        View view7 = getView();
        if (view7 != null && (viewFindViewById2 = view7.findViewById(R.id.tvOtherLanguagesTitle)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (solveLanguageItem != null) {
            List<SolveLanguageItem> list2 = this.filteredLanguages;
            arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!StringsKt.equals(((SolveLanguageItem) obj2).getIso6391(), solveLanguageItem.getIso6391(), true)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = this.filteredLanguages;
        }
        SolveLanguageAdapter solveLanguageAdapter3 = this.otherLanguagesAdapter;
        if (solveLanguageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otherLanguagesAdapter");
        } else {
            solveLanguageAdapter = solveLanguageAdapter3;
        }
        solveLanguageAdapter.submitList(new ArrayList(arrayList));
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.TransparentDialog);
        Bundle arguments = getArguments();
        this.currentLanguageCode = arguments != null ? arguments.getString("current_language") : null;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.dialog_solve_language, container, false);
    }

    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        window.getDecorView().setPadding(0, ConvertUtils.dp2px(40.0f), 0, 0);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        i(view);
        g();
        h(view);
    }

    public final void setOnLanguageSelectedListener(@Nullable OnLanguageSelectedListener onLanguageSelectedListener) {
        this.onLanguageSelectedListener = onLanguageSelectedListener;
    }

    public static final void k(View view) {
    }
}
