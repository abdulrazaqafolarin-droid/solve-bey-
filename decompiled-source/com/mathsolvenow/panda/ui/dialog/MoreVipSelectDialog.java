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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.databinding.DialogMoreAiSelectBinding;
import com.mathsolvenow.panda.ui.dialog.AIModeItem;
import com.mathsolvenow.panda.ui.dialog.MoreVipSelectDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MoreVipSelectDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 L2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b\"\u0010#R\u001b\u0010\u0017\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010+\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010*R*\u00103\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R6\u0010;\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010.\u001a\u0004\b=\u00100\"\u0004\b>\u00102R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010GR\u0014\u0010K\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "isVip", "", MoreVipSelectDialog.ARGUMENT_SELECT_TYPE, "updateUserVipStatus", "(ZLjava/lang/String;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", TtmlNode.TAG_P, "n", "", "Lcom/mathsolvenow/panda/ui/dialog/AIModeItem;", "h", "()Ljava/util/List;", "a", "Lkotlin/Lazy;", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "j", "()Z", "enableMultiModel", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "getOnShowListener", "()Lkotlin/jvm/functions/Function0;", "setOnShowListener", "(Lkotlin/jvm/functions/Function0;)V", "OnShowListener", "Lkotlin/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function2;", "getOnSelectClick", "()Lkotlin/jvm/functions/Function2;", "setOnSelectClick", "(Lkotlin/jvm/functions/Function2;)V", "onSelectClick", "e", "getOnDismissListener", "setOnDismissListener", "onDismissListener", "Lcom/mathsolvenow/panda/databinding/DialogMoreAiSelectBinding;", "f", "Lcom/mathsolvenow/panda/databinding/DialogMoreAiSelectBinding;", "_binding", "g", "Z", "isUserVip", "Ljava/lang/String;", "selectedModeId", "i", "()Lcom/mathsolvenow/panda/databinding/DialogMoreAiSelectBinding;", "binding", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreVipSelectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreVipSelectDialog.kt\ncom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,358:1\n1563#2:359\n1634#2,3:360\n28#3:363\n*S KotlinDebug\n*F\n+ 1 MoreVipSelectDialog.kt\ncom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog\n*L\n122#1:359\n122#1:360,3\n62#1:363\n*E\n"})
public final class MoreVipSelectDialog extends BottomSheetDialogFragment {

    @NotNull
    public static final String ARGUMENT_ENABLE_MULTI_MODEL = "enableMultiModel";

    @NotNull
    public static final String ARGUMENT_SELECT_TYPE = "selectType";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> OnShowListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onSelectClick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismissListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public DialogMoreAiSelectBinding _binding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public String selectedModeId;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy selectType = LazyKt.lazy(new Function0() { // from class: g1.p
        public final Object invoke() {
            return MoreVipSelectDialog.m(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy enableMultiModel = LazyKt.lazy(new Function0() { // from class: g1.q
        public final Object invoke() {
            return Boolean.valueOf(MoreVipSelectDialog.g(this.a));
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isUserVip = CacheUtil.INSTANCE.isPlusUser();

    /* JADX INFO: compiled from: MoreVipSelectDialog.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog$Companion;", "", "<init>", "()V", "ARGUMENT_SELECT_TYPE", "", "ARGUMENT_ENABLE_MULTI_MODEL", "newInstance", "Lcom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog;", MoreVipSelectDialog.ARGUMENT_SELECT_TYPE, "enableMultiModel", "", "onSelectClick", "Lkotlin/Function2;", "", "onDismiss", "Lkotlin/Function0;", "onShowListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MoreVipSelectDialog newInstance$default(Companion companion, String str, boolean z, Function2 function2, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.newInstance(str, z, (i & 4) != 0 ? null : function2, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function1);
        }

        @NotNull
        public final MoreVipSelectDialog newInstance(@NotNull String selectType, boolean enableMultiModel, @Nullable Function2<? super Boolean, ? super String, Unit> onSelectClick, @Nullable Function0<Unit> onDismiss, @Nullable Function0<Unit> onShowListener) {
            Intrinsics.checkNotNullParameter(selectType, MoreVipSelectDialog.ARGUMENT_SELECT_TYPE);
            MoreVipSelectDialog moreVipSelectDialog = new MoreVipSelectDialog();
            Bundle bundle = new Bundle();
            bundle.putString(MoreVipSelectDialog.ARGUMENT_SELECT_TYPE, selectType);
            bundle.putBoolean("enableMultiModel", enableMultiModel);
            moreVipSelectDialog.setArguments(bundle);
            moreVipSelectDialog.setOnSelectClick(onSelectClick);
            moreVipSelectDialog.setOnShowListener(onShowListener);
            moreVipSelectDialog.setOnDismissListener(onDismiss);
            return moreVipSelectDialog;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: MoreVipSelectDialog.kt */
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

    public static final boolean g(MoreVipSelectDialog moreVipSelectDialog) {
        return moreVipSelectDialog.requireArguments().getBoolean("enableMultiModel", false);
    }

    public static final void l(MoreVipSelectDialog moreVipSelectDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
        }
        Function0<Unit> function0 = moreVipSelectDialog.OnShowListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final String m(MoreVipSelectDialog moreVipSelectDialog) {
        return moreVipSelectDialog.requireArguments().getString(ARGUMENT_SELECT_TYPE, MoreAIType.Solvely.getValue());
    }

    public static final void o(MoreVipSelectDialog moreVipSelectDialog, View view) {
        moreVipSelectDialog.dismiss();
    }

    public static final Unit q(MoreVipSelectDialog moreVipSelectDialog, AIModeItem aIModeItem) {
        Intrinsics.checkNotNullParameter(aIModeItem, "mode");
        moreVipSelectDialog.selectedModeId = aIModeItem.getId();
        Function2<? super Boolean, ? super String, Unit> function2 = moreVipSelectDialog.onSelectClick;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(moreVipSelectDialog.isUserVip), aIModeItem.getId());
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Function0<Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    @Nullable
    public final Function2<Boolean, String, Unit> getOnSelectClick() {
        return this.onSelectClick;
    }

    @Nullable
    public final Function0<Unit> getOnShowListener() {
        return this.OnShowListener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<AIModeItem> h() throws NoWhenBranchMatchedException {
        String string;
        String string2;
        int i;
        Context context = getContext();
        if (context == null) {
            context = App.INSTANCE.getInstance();
        }
        List<MoreAIType> listAvailableModelTypes = SolveAIModelConfig.INSTANCE.availableModelTypes(j());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAvailableModelTypes, 10));
        for (MoreAIType moreAIType : listAvailableModelTypes) {
            String value = moreAIType.getValue();
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            int i2 = iArr[moreAIType.ordinal()];
            if (i2 == 1) {
                string = context.getString(R.string.fast_answer);
            } else if (i2 == 2) {
                string = context.getString(R.string.mode_name_2);
            } else if (i2 == 3) {
                string = context.getString(R.string.gpt_5_pro);
            } else if (i2 == 4) {
                string = context.getString(R.string.gemini_pro);
            } else {
                if (i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                string = context.getString(R.string.claude_max);
            }
            Intrinsics.checkNotNull(string);
            int i3 = iArr[moreAIType.ordinal()];
            if (i3 == 1) {
                string2 = context.getString(R.string.fast_accurate_visual_master);
            } else if (i3 == 2) {
                string2 = context.getString(R.string.mode_desc_2);
            } else if (i3 == 3) {
                string2 = context.getString(R.string.strong_in_math_and_logic);
            } else if (i3 == 4) {
                string2 = context.getString(R.string.deep_insightful_cross_domain);
            } else {
                if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                string2 = context.getString(R.string.eloquent_thoughtful_linguist);
            }
            Intrinsics.checkNotNull(string2);
            int i4 = iArr[moreAIType.ordinal()];
            if (i4 == 1) {
                i = R.mipmap.ic_more_ai_solve_get;
            } else if (i4 == 2) {
                i = R.mipmap.ic_solve_model_multi_model;
            } else if (i4 == 3) {
                i = R.mipmap.ic_gpt_white;
            } else if (i4 == 4) {
                i = R.mipmap.ic_google;
            } else {
                if (i4 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.mipmap.ic_claude;
            }
            arrayList.add(new AIModeItem(value, string, string2, i, !this.isUserVip && SolveAIModelConfig.INSTANCE.isProModel(moreAIType.getValue()), Intrinsics.areEqual(k(), moreAIType.getValue())));
        }
        return arrayList;
    }

    public final DialogMoreAiSelectBinding i() {
        DialogMoreAiSelectBinding dialogMoreAiSelectBinding = this._binding;
        Intrinsics.checkNotNull(dialogMoreAiSelectBinding);
        return dialogMoreAiSelectBinding;
    }

    public final boolean j() {
        return ((Boolean) this.enableMultiModel.getValue()).booleanValue();
    }

    public final String k() {
        Object value = this.selectType.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final void n() {
        i().btnClose.setOnClickListener(new View.OnClickListener() { // from class: g1.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreVipSelectDialog.o(this.a, view);
            }
        });
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: g1.s
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                MoreVipSelectDialog.l(this.a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogMoreAiSelectBinding.inflate(inflater, container, false);
        FrameLayout root = i().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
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
        p();
        n();
    }

    public final void p() {
        AIModeAdapter aIModeAdapter = new AIModeAdapter(h(), this.isUserVip, new Function1() { // from class: g1.o
            public final Object invoke(Object obj) {
                return MoreVipSelectDialog.q(this.a, (AIModeItem) obj);
            }
        });
        ShapeRecyclerView shapeRecyclerView = i().rvAiModes;
        shapeRecyclerView.setAdapter(aIModeAdapter);
        shapeRecyclerView.setLayoutManager(new LinearLayoutManager(shapeRecyclerView.getContext()));
        final int i = (int) (12 * shapeRecyclerView.getResources().getDisplayMetrics().density);
        shapeRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.mathsolvenow.panda.ui.dialog.MoreVipSelectDialog$setupRecyclerView$1$1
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
        updateUserVipStatus(this.isUserVip, k());
    }

    public final void setOnDismissListener(@Nullable Function0<Unit> function0) {
        this.onDismissListener = function0;
    }

    public final void setOnSelectClick(@Nullable Function2<? super Boolean, ? super String, Unit> function2) {
        this.onSelectClick = function2;
    }

    public final void setOnShowListener(@Nullable Function0<Unit> function0) {
        this.OnShowListener = function0;
    }

    public final void updateUserVipStatus(boolean isVip, @NotNull String selectType) {
        Intrinsics.checkNotNullParameter(selectType, ARGUMENT_SELECT_TYPE);
        this.isUserVip = isVip;
        RecyclerView.Adapter adapter = i().rvAiModes.getAdapter();
        AIModeAdapter aIModeAdapter = adapter instanceof AIModeAdapter ? (AIModeAdapter) adapter : null;
        if (aIModeAdapter != null) {
            if (!isVip) {
                selectType = MoreAIType.Solvely.getValue();
            }
            aIModeAdapter.updateUserVipStatus(isVip, selectType);
        }
    }
}
