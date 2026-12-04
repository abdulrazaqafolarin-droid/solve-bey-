package com.mathsolvenow.panda.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.databinding.DialogSolveReanswerBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.dialog.ReAnswerModelItem;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ReAnswerDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 U2\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#R\u001b\u0010\u001f\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010*\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010.R0\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "initData", "t", CampaignEx.JSON_KEY_AD_R, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "dismiss", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "v", CampaignEx.JSON_KEY_AD_Q, "", ReAnswerDialog.ARGUMENT_CURRENT_MODEL_ID, "", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelItem;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/util/List;", "a", "Lkotlin/Lazy;", "m", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getQuestionId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "c", "n", "()Z", "enableMultiModel", "Lkotlin/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "getOnModelSelectClick", "()Lkotlin/jvm/functions/Function1;", "setOnModelSelectClick", "(Lkotlin/jvm/functions/Function1;)V", "onModelSelectClick", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function0;)V", "onDismissListener", "Lcom/mathsolvenow/panda/databinding/DialogSolveReanswerBinding;", "f", "Lcom/mathsolvenow/panda/databinding/DialogSolveReanswerBinding;", "_binding", "g", "Z", "isUserVip", "h", "Ljava/lang/String;", "selectedModelId", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter;", "i", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter;", "reAnswerAdapter", "Landroidx/lifecycle/Observer;", "j", "Landroidx/lifecycle/Observer;", "vipBuyStatusObserver", "l", "()Lcom/mathsolvenow/panda/databinding/DialogSolveReanswerBinding;", "binding", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReAnswerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReAnswerDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ReAnswerDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,368:1\n774#2:369\n865#2,2:370\n1563#2:372\n1634#2,3:373\n28#3:376\n*S KotlinDebug\n*F\n+ 1 ReAnswerDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ReAnswerDialog\n*L\n179#1:369\n179#1:370,2\n180#1:372\n180#1:373,3\n70#1:376\n*E\n"})
public final class ReAnswerDialog extends BottomSheetDialogFragment {

    @NotNull
    public static final String ARGUMENT_CURRENT_MODEL_ID = "currentModelId";

    @NotNull
    public static final String ARGUMENT_CURRENT_QUESTION_ID = "questionId";

    @NotNull
    public static final String ARGUMENT_ENABLE_MULTI_MODEL = "enableMultiModel";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function1<? super String, Unit> onModelSelectClick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismissListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public DialogSolveReanswerBinding _binding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public String selectedModelId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public ReAnswerModelAdapter reAnswerAdapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Observer<Boolean> vipBuyStatusObserver;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy currentModelId = LazyKt.lazy(new Function0() { // from class: g1.k0
        public final Object invoke() {
            return ReAnswerDialog.i(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy questionId = LazyKt.lazy(new Function0() { // from class: g1.l0
        public final Object invoke() {
            return ReAnswerDialog.p(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy enableMultiModel = LazyKt.lazy(new Function0() { // from class: g1.m0
        public final Object invoke() {
            return Boolean.valueOf(ReAnswerDialog.j(this.a));
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isUserVip = CacheUtil.INSTANCE.isPlusUser();

    /* JADX INFO: compiled from: ReAnswerDialog.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerDialog$Companion;", "", "<init>", "()V", "ARGUMENT_CURRENT_MODEL_ID", "", "ARGUMENT_CURRENT_QUESTION_ID", "ARGUMENT_ENABLE_MULTI_MODEL", "newInstance", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerDialog;", ReAnswerDialog.ARGUMENT_CURRENT_MODEL_ID, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "enableMultiModel", "", "onModelSelectClick", "Lkotlin/Function1;", "", "onDismiss", "Lkotlin/Function0;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReAnswerDialog newInstance$default(Companion companion, String str, String str2, boolean z, Function1 function1, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.newInstance(str, str2, z, (i & 8) != 0 ? null : function1, (i & 16) != 0 ? null : function0);
        }

        @NotNull
        public final ReAnswerDialog newInstance(@NotNull String currentModelId, @NotNull String questionId, boolean enableMultiModel, @Nullable Function1<? super String, Unit> onModelSelectClick, @Nullable Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(currentModelId, ReAnswerDialog.ARGUMENT_CURRENT_MODEL_ID);
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            ReAnswerDialog reAnswerDialog = new ReAnswerDialog();
            Bundle bundle = new Bundle();
            bundle.putString(ReAnswerDialog.ARGUMENT_CURRENT_MODEL_ID, currentModelId);
            bundle.putString(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            bundle.putBoolean("enableMultiModel", enableMultiModel);
            reAnswerDialog.setArguments(bundle);
            reAnswerDialog.setOnModelSelectClick(onModelSelectClick);
            reAnswerDialog.setOnDismissListener(onDismiss);
            return reAnswerDialog;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ReAnswerDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MoreAIType.values().length];
            try {
                iArr[MoreAIType.Solvely.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MoreAIType.MultiModel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MoreAIType.GPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MoreAIType.Google.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MoreAIType.Claude.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String i(ReAnswerDialog reAnswerDialog) {
        return reAnswerDialog.requireArguments().getString(ARGUMENT_CURRENT_MODEL_ID, MoreAIType.Solvely.getValue());
    }

    private final void initData() {
        this.isUserVip = CacheUtil.INSTANCE.isPlusUser();
    }

    public static final boolean j(ReAnswerDialog reAnswerDialog) {
        return reAnswerDialog.requireArguments().getBoolean("enableMultiModel", false);
    }

    private final boolean n() {
        return ((Boolean) this.enableMultiModel.getValue()).booleanValue();
    }

    public static final void o(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
        }
    }

    public static final String p(ReAnswerDialog reAnswerDialog) {
        return reAnswerDialog.requireArguments().getString(ARGUMENT_CURRENT_QUESTION_ID, "");
    }

    private final void r() {
        l().ivClose.setOnClickListener(new View.OnClickListener() { // from class: g1.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReAnswerDialog.s(this.a, view);
            }
        });
    }

    public static final void s(ReAnswerDialog reAnswerDialog, View view) {
        reAnswerDialog.dismiss();
    }

    private final void t() {
        this.reAnswerAdapter = new ReAnswerModelAdapter(k(m()), this.isUserVip, new Function1() { // from class: g1.n0
            public final Object invoke(Object obj) {
                return ReAnswerDialog.u(this.a, (ReAnswerModelItem) obj);
            }
        });
        ShapeRecyclerView shapeRecyclerView = l().rvModels;
        shapeRecyclerView.setAdapter(this.reAnswerAdapter);
        shapeRecyclerView.setLayoutManager(new LinearLayoutManager(shapeRecyclerView.getContext()));
        final int i = (int) (8 * shapeRecyclerView.getResources().getDisplayMetrics().density);
        shapeRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.mathsolvenow.panda.ui.dialog.ReAnswerDialog$setupRecyclerView$2$1
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) > 0) {
                    outRect.top = i;
                }
            }
        });
    }

    public static final Unit u(ReAnswerDialog reAnswerDialog, ReAnswerModelItem reAnswerModelItem) {
        Intrinsics.checkNotNullParameter(reAnswerModelItem, "model");
        reAnswerDialog.selectedModelId = reAnswerModelItem.getId();
        Function1<? super String, Unit> function1 = reAnswerDialog.onModelSelectClick;
        if (function1 != null) {
            function1.invoke(reAnswerModelItem.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void w(ReAnswerDialog reAnswerDialog, boolean z) throws NoWhenBranchMatchedException {
        boolean zIsPlusUser;
        if (!z || (zIsPlusUser = CacheUtil.INSTANCE.isPlusUser()) == reAnswerDialog.isUserVip) {
            return;
        }
        reAnswerDialog.isUserVip = zIsPlusUser;
        reAnswerDialog.q();
    }

    public void dismiss() {
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public final Function0<Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    @Nullable
    public final Function1<String, Unit> getOnModelSelectClick() {
        return this.onModelSelectClick;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<ReAnswerModelItem> k(String currentModelId) throws NoWhenBranchMatchedException {
        String string;
        String string2;
        int i;
        List<MoreAIType> listAvailableModelTypes = SolveAIModelConfig.INSTANCE.availableModelTypes(n());
        ArrayList<MoreAIType> arrayList = new ArrayList();
        for (Object obj : listAvailableModelTypes) {
            MoreAIType moreAIType = (MoreAIType) obj;
            if (!Intrinsics.areEqual(moreAIType.getValue(), currentModelId) && moreAIType != MoreAIType.Solvely) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (MoreAIType moreAIType2 : arrayList) {
            String value = moreAIType2.getValue();
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            int i2 = iArr[moreAIType2.ordinal()];
            if (i2 == 1) {
                Context context = getContext();
                if (context == null) {
                    context = App.INSTANCE.getInstance();
                }
                string = context.getString(R.string.fast_answer);
            } else if (i2 == 2) {
                Context context2 = getContext();
                if (context2 == null) {
                    context2 = App.INSTANCE.getInstance();
                }
                string = context2.getString(R.string.mode_name_2);
            } else if (i2 == 3) {
                Context context3 = getContext();
                if (context3 == null) {
                    context3 = App.INSTANCE.getInstance();
                }
                string = context3.getString(R.string.gpt_5_pro);
            } else if (i2 == 4) {
                Context context4 = getContext();
                if (context4 == null) {
                    context4 = App.INSTANCE.getInstance();
                }
                string = context4.getString(R.string.gemini_pro);
            } else {
                if (i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                Context context5 = getContext();
                if (context5 == null) {
                    context5 = App.INSTANCE.getInstance();
                }
                string = context5.getString(R.string.claude_max);
            }
            Intrinsics.checkNotNull(string);
            int i3 = iArr[moreAIType2.ordinal()];
            if (i3 == 1) {
                Context context6 = getContext();
                if (context6 == null) {
                    context6 = App.INSTANCE.getInstance();
                }
                string2 = context6.getString(R.string.fast_accurate_visual_master);
            } else if (i3 == 2) {
                Context context7 = getContext();
                if (context7 == null) {
                    context7 = App.INSTANCE.getInstance();
                }
                string2 = context7.getString(R.string.mode_desc_2);
            } else if (i3 == 3) {
                Context context8 = getContext();
                if (context8 == null) {
                    context8 = App.INSTANCE.getInstance();
                }
                string2 = context8.getString(R.string.strong_in_math_and_logic);
            } else if (i3 == 4) {
                Context context9 = getContext();
                if (context9 == null) {
                    context9 = App.INSTANCE.getInstance();
                }
                string2 = context9.getString(R.string.deep_insightful_cross_domain);
            } else {
                if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                Context context10 = getContext();
                if (context10 == null) {
                    context10 = App.INSTANCE.getInstance();
                }
                string2 = context10.getString(R.string.eloquent_thoughtful_linguist);
            }
            Intrinsics.checkNotNull(string2);
            int i4 = iArr[moreAIType2.ordinal()];
            if (i4 == 1) {
                i = R.mipmap.ic_more_ai_solve_get;
            } else if (i4 == 2) {
                i = R.mipmap.ic_solve_model_multi_model;
            } else if (i4 == 3) {
                i = R.mipmap.ic_gpt;
            } else if (i4 == 4) {
                i = R.mipmap.ic_google;
            } else {
                if (i4 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.mipmap.ic_claude;
            }
            arrayList2.add(new ReAnswerModelItem(value, string, string2, i, !this.isUserVip && SolveAIModelConfig.INSTANCE.isProModel(moreAIType2.getValue())));
        }
        return arrayList2;
    }

    public final DialogSolveReanswerBinding l() {
        DialogSolveReanswerBinding dialogSolveReanswerBinding = this._binding;
        Intrinsics.checkNotNull(dialogSolveReanswerBinding);
        return dialogSolveReanswerBinding;
    }

    public final String m() {
        Object value = this.currentModelId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: g1.p0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ReAnswerDialog.o(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogSolveReanswerBinding.inflate(inflater, container, false);
        FrameLayout root = l().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            Observer<Boolean> observer = this.vipBuyStatusObserver;
            if (observer != null) {
                LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).removeObserver(observer);
            }
            this.vipBuyStatusObserver = null;
            super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
            Function0<Unit> function0 = this.onDismissListener;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        initData();
        t();
        r();
        v();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void q() throws NoWhenBranchMatchedException {
        List<ReAnswerModelItem> listK = k(m());
        ReAnswerModelAdapter reAnswerModelAdapter = this.reAnswerAdapter;
        if (reAnswerModelAdapter != null) {
            reAnswerModelAdapter.updateModelList(listK, this.isUserVip);
        }
    }

    public final void setOnDismissListener(@Nullable Function0<Unit> function0) {
        this.onDismissListener = function0;
    }

    public final void setOnModelSelectClick(@Nullable Function1<? super String, Unit> function1) {
        this.onModelSelectClick = function1;
    }

    public final void v() {
        Observer<Boolean> observer = new Observer() { // from class: g1.o0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                ReAnswerDialog.w(this.a, ((Boolean) obj).booleanValue());
            }
        };
        this.vipBuyStatusObserver = observer;
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(this, observer);
    }
}
