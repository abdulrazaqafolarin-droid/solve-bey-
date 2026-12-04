package com.mathsolvenow.panda.ui.main.history;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.auth.FirebaseAuth;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseVbActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ActivityHistorySelectionBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistorySelectionActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbActivity;", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityHistorySelectionBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "onDestroy", "E", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$State;", "state", "D", "(Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$State;)V", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionAdapter;", "a", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionAdapter;", "historyAdapter", "Lcom/google/firebase/auth/FirebaseAuth$AuthStateListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/firebase/auth/FirebaseAuth$AuthStateListener;", "authListener", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistorySelectionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistorySelectionActivity.kt\ncom/mathsolvenow/panda/ui/main/history/HistorySelectionActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,135:1\n256#2,2:136\n256#2,2:138\n256#2,2:140\n256#2,2:142\n*S KotlinDebug\n*F\n+ 1 HistorySelectionActivity.kt\ncom/mathsolvenow/panda/ui/main/history/HistorySelectionActivity\n*L\n63#1:136,2\n64#1:138,2\n65#1:140,2\n67#1:142,2\n*E\n"})
public final class HistorySelectionActivity extends BaseVbActivity<HistorySelectionViewModel, ActivityHistorySelectionBinding> {

    @NotNull
    public static final String EXTRA_QUESTION_IDS = "questionIds";

    @NotNull
    public static final String EXTRA_UID = "historyUid";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HistorySelectionAdapter historyAdapter = new HistorySelectionAdapter(new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.j
        public final Object invoke(Object obj) {
            return HistorySelectionActivity.x(this.a, (String) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FirebaseAuth.AuthStateListener authListener = new FirebaseAuth.AuthStateListener() { // from class: com.mathsolvenow.panda.ui.main.history.k
        public final void onAuthStateChanged(FirebaseAuth firebaseAuth) {
            HistorySelectionActivity.w(this.a, firebaseAuth);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A(HistorySelectionActivity historySelectionActivity, View view) {
        if (((HistorySelectionViewModel) historySelectionActivity.getMViewModel()).toggleAll()) {
            historySelectionActivity.E();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(HistorySelectionActivity historySelectionActivity, View view) {
        List<String> listConfirm = ((HistorySelectionViewModel) historySelectionActivity.getMViewModel()).confirm();
        if (listConfirm.isEmpty()) {
            return;
        }
        historySelectionActivity.setResult(-1, new Intent().putStringArrayListExtra(EXTRA_QUESTION_IDS, new ArrayList<>(listConfirm)).putExtra(EXTRA_UID, ((HistorySelectionViewModel) historySelectionActivity.getMViewModel()).getUid()));
        historySelectionActivity.finish();
    }

    public static final Unit C(HistorySelectionActivity historySelectionActivity, HistorySelectionViewModel.State state) {
        Intrinsics.checkNotNull(state);
        historySelectionActivity.D(state);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void w(HistorySelectionActivity historySelectionActivity, FirebaseAuth firebaseAuth) {
        Intrinsics.checkNotNullParameter(firebaseAuth, "it");
        if (((HistorySelectionViewModel) historySelectionActivity.getMViewModel()).validSession()) {
            return;
        }
        historySelectionActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit x(HistorySelectionActivity historySelectionActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        if (((HistorySelectionViewModel) historySelectionActivity.getMViewModel()).toggle(str)) {
            historySelectionActivity.E();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y(HistorySelectionActivity historySelectionActivity, View view) {
        historySelectionActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z(HistorySelectionActivity historySelectionActivity, View view) {
        ((HistorySelectionViewModel) historySelectionActivity.getMViewModel()).load();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D(HistorySelectionViewModel.State state) {
        int i;
        this.historyAdapter.submitList(state.getRows());
        LinearLayout linearLayout = ((ActivityHistorySelectionBinding) getMViewBind()).statusContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "statusContainer");
        linearLayout.setVisibility(state.getLoading() || state.getFailed() || state.getRows().isEmpty() ? 0 : 8);
        ProgressBar progressBar = ((ActivityHistorySelectionBinding) getMViewBind()).loading;
        Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
        progressBar.setVisibility(state.getLoading() ? 0 : 8);
        AppCompatButton appCompatButton = ((ActivityHistorySelectionBinding) getMViewBind()).btnRetry;
        Intrinsics.checkNotNullExpressionValue(appCompatButton, "btnRetry");
        appCompatButton.setVisibility(state.getFailed() ? 0 : 8);
        AppCompatImageView appCompatImageView = ((ActivityHistorySelectionBinding) getMViewBind()).emptyIcon;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "emptyIcon");
        appCompatImageView.setVisibility(!state.getLoading() && !state.getFailed() && state.getRows().isEmpty() ? 0 : 8);
        AppCompatTextView appCompatTextView = ((ActivityHistorySelectionBinding) getMViewBind()).statusText;
        if (state.getLoading()) {
            i = R.string.new_home_loading;
        } else {
            i = state.getFailed() ? R.string.something_went_wrong : R.string.ep_history_empty;
        }
        appCompatTextView.setText(i);
        ((ActivityHistorySelectionBinding) getMViewBind()).selectAll.setEnabled((state.getRows().isEmpty() || state.getLoading() || state.getFailed()) ? false : true);
        ((ActivityHistorySelectionBinding) getMViewBind()).selectAll.setChecked(state.getAllSelected());
        String string = getString((state.getAllSelected() || state.getCount() == 0) ? R.string.ep_history_select_all : R.string.ep_history_select);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppCompatCheckBox appCompatCheckBox = ((ActivityHistorySelectionBinding) getMViewBind()).selectAll;
        if (state.getCount() != 0) {
            string = getString(R.string.new_home_filter_count, string, Integer.valueOf(state.getCount()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        appCompatCheckBox.setText(string);
        ((ActivityHistorySelectionBinding) getMViewBind()).btnConfirm.setEnabled((state.getCount() <= 0 || state.getFailed() || state.getLoading()) ? false : true);
        ((ActivityHistorySelectionBinding) getMViewBind()).btnConfirm.setAlpha(((ActivityHistorySelectionBinding) getMViewBind()).btnConfirm.isEnabled() ? 1.0f : 0.5f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E() {
        ToastUtils.showShort(getString(R.string.ep_history_limit, 20), new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        if (!((HistorySelectionViewModel) getMViewModel()).validSession()) {
            finish();
            return;
        }
        LinearLayout linearLayout = ((ActivityHistorySelectionBinding) getMViewBind()).layoutRoot;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutRoot");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(linearLayout, false, false, false, false, false, false, false, 127, null);
        ((ActivityHistorySelectionBinding) getMViewBind()).btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistorySelectionActivity.y(this.a, view);
            }
        });
        ((ActivityHistorySelectionBinding) getMViewBind()).historyList.setLayoutManager(new LinearLayoutManager(this));
        ((ActivityHistorySelectionBinding) getMViewBind()).historyList.setAdapter(this.historyAdapter);
        ((ActivityHistorySelectionBinding) getMViewBind()).btnRetry.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistorySelectionActivity.z(this.a, view);
            }
        });
        ((ActivityHistorySelectionBinding) getMViewBind()).selectAll.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistorySelectionActivity.A(this.a, view);
            }
        });
        ((ActivityHistorySelectionBinding) getMViewBind()).btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistorySelectionActivity.B(this.a, view);
            }
        });
        ((HistorySelectionViewModel) getMViewModel()).getState().observe(this, new HistorySelectionActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.p
            public final Object invoke(Object obj) {
                return HistorySelectionActivity.C(this.a, (HistorySelectionViewModel.State) obj);
            }
        }));
        FirebaseAuth.getInstance().addAuthStateListener(this.authListener);
        ((HistorySelectionViewModel) getMViewModel()).load();
    }

    public void onDestroy() {
        FirebaseAuth.getInstance().removeAuthStateListener(this.authListener);
        super.onDestroy();
    }
}
