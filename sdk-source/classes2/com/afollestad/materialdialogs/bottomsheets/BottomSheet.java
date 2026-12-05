package com.afollestad.materialdialogs.bottomsheets;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.afollestad.materialdialogs.DialogBehavior;
import com.afollestad.materialdialogs.LayoutMode;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayoutKt;
import com.afollestad.materialdialogs.internal.list.DialogRecyclerView;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.afollestad.materialdialogs.internal.main.DialogScrollView;
import com.afollestad.materialdialogs.internal.message.DialogContentLayout;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BottomSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 V2\u00020\u0001:\u0001VB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010%J1\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020#2\b\u0010)\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b*\u0010+J'\u0010/\u001a\u00020\n2\u0006\u0010(\u001a\u00020#2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0015H\u0016¢\u0006\u0004\b4\u00105R*\u0010<\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u0001068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010AR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010DR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR+\u0010M\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020\u000f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\u0012R\"\u0010Q\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010N\u001a\u0004\bO\u0010K\"\u0004\bP\u0010\u0012R+\u0010S\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010I\u001a\u0004\b=\u0010K\"\u0004\bF\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lcom/afollestad/materialdialogs/bottomsheets/BottomSheet;", "Lcom/afollestad/materialdialogs/DialogBehavior;", "Lcom/afollestad/materialdialogs/LayoutMode;", "layoutMode", "<init>", "(Lcom/afollestad/materialdialogs/LayoutMode;)V", "Landroid/view/Window;", "dialogWindow", "Landroid/app/Activity;", "creatingActivity", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/Window;Landroid/app/Activity;)V", "f", "()V", "", "currentHeight", "d", "(I)V", "g", "c", "", "isDark", "getThemeRes", "(Z)I", "Landroid/content/Context;", "creatingContext", "Landroid/view/LayoutInflater;", "layoutInflater", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "Landroid/view/ViewGroup;", "createView", "(Landroid/content/Context;Landroid/view/Window;Landroid/view/LayoutInflater;Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/view/ViewGroup;", "root", "Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "getDialogLayout", "(Landroid/view/ViewGroup;)Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "context", "window", "view", "maxWidth", "setWindowConstraints", "(Landroid/content/Context;Landroid/view/Window;Lcom/afollestad/materialdialogs/internal/main/DialogLayout;Ljava/lang/Integer;)V", TtmlNode.ATTR_TTS_COLOR, "", "cornerRadius", "setBackgroundColor", "(Lcom/afollestad/materialdialogs/internal/main/DialogLayout;IF)V", "onPreShow", "(Lcom/afollestad/materialdialogs/MaterialDialog;)V", "onPostShow", "onDismiss", "()Z", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getBottomSheetBehavior$bottomsheets", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setBottomSheetBehavior$bottomsheets", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "bottomSheetBehavior", "b", "Landroid/view/ViewGroup;", "bottomSheetView", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "rootView", "Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;", "Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;", "buttonsLayout", "e", "Lcom/afollestad/materialdialogs/MaterialDialog;", "<set-?>", "Lkotlin/properties/ReadWriteProperty;", "getDefaultPeekHeight$bottomsheets", "()I", "setDefaultPeekHeight$bottomsheets", "defaultPeekHeight", "I", "getMaxPeekHeight$bottomsheets", "setMaxPeekHeight$bottomsheets", "maxPeekHeight", CmcdData.Factory.STREAMING_FORMAT_HLS, "actualPeekHeight", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "Lcom/afollestad/materialdialogs/LayoutMode;", "Companion", "bottomsheets"}, k = 1, mv = {1, 4, 0})
public final class BottomSheet implements DialogBehavior {
    public static final long LAYOUT_PEEK_CHANGE_DURATION_MS = 250;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public BottomSheetBehavior<ViewGroup> bottomSheetBehavior;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ViewGroup bottomSheetView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CoordinatorLayout rootView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DialogActionButtonLayout buttonsLayout;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MaterialDialog dialog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty defaultPeekHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int maxPeekHeight;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final ReadWriteProperty actualPeekHeight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final LayoutMode layoutMode;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f448j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BottomSheet.class), "defaultPeekHeight", "getDefaultPeekHeight$bottomsheets()I")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BottomSheet.class), "actualPeekHeight", "getActualPeekHeight()I"))};

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.bottomsheets.BottomSheet$onPreShow$2, reason: invalid class name */
    /* JADX INFO: compiled from: BottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/ViewGroup;", "", "c", "(Landroid/view/ViewGroup;)V"}, k = 3, mv = {1, 4, 0})
    public static final class AnonymousClass2 extends Lambda implements Function1<ViewGroup, Unit> {
        public AnonymousClass2() {
            super(1);
        }

        public final void c(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkParameterIsNotNull(viewGroup, "$receiver");
            BottomSheetBehavior<ViewGroup> bottomSheetBehavior$bottomsheets = BottomSheet.this.getBottomSheetBehavior$bottomsheets();
            if (bottomSheetBehavior$bottomsheets != null) {
                bottomSheetBehavior$bottomsheets.setPeekHeight(0);
                bottomSheetBehavior$bottomsheets.setState(4);
                UtilKt.animatePeekHeight(bottomSheetBehavior$bottomsheets, BottomSheet.access$getBottomSheetView$p(BottomSheet.this), 0, BottomSheet.this.b(), 250L, new Function0<Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$onPreShow$2$$special$$inlined$apply$lambda$1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m163invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m163invoke() {
                        BottomSheet bottomSheet = BottomSheet.this;
                        bottomSheet.d(bottomSheet.b());
                    }
                });
            }
            BottomSheet.this.g();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            c((ViewGroup) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomSheet() {
        LayoutMode layoutMode = null;
        this(layoutMode, 1, layoutMode);
    }

    public static final /* synthetic */ ViewGroup access$getBottomSheetView$p(BottomSheet bottomSheet) {
        ViewGroup viewGroup = bottomSheet.bottomSheetView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
        }
        return viewGroup;
    }

    public static final /* synthetic */ DialogActionButtonLayout access$getButtonsLayout$p(BottomSheet bottomSheet) {
        DialogActionButtonLayout dialogActionButtonLayout = bottomSheet.buttonsLayout;
        if (dialogActionButtonLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
        }
        return dialogActionButtonLayout;
    }

    public final void a(Window dialogWindow, Activity creatingActivity) {
        Window window = creatingActivity.getWindow();
        if (window == null) {
            Intrinsics.throwNpe();
        }
        dialogWindow.setNavigationBarColor(window.getNavigationBarColor());
    }

    public final int b() {
        return ((Number) this.actualPeekHeight.getValue(this, f448j[1])).intValue();
    }

    public final void c() {
        DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
        if (dialogActionButtonLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
        }
        if (DialogActionButtonLayoutKt.shouldBeVisible(dialogActionButtonLayout)) {
            DialogActionButtonLayout dialogActionButtonLayout2 = this.buttonsLayout;
            if (dialogActionButtonLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
            }
            final Animator animatorAnimateValues$default = UtilKt.animateValues$default(0, dialogActionButtonLayout2.getMeasuredHeight(), 250L, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$hideButtons$animator$1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i2) {
                    BottomSheet.access$getButtonsLayout$p(this.this$0).setTranslationY(i2);
                }
            }, null, 16, null);
            DialogActionButtonLayout dialogActionButtonLayout3 = this.buttonsLayout;
            if (dialogActionButtonLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
            }
            UtilKt.onDetach(dialogActionButtonLayout3, new Function1<DialogActionButtonLayout, Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$hideButtons$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(@NotNull DialogActionButtonLayout dialogActionButtonLayout4) {
                    Intrinsics.checkParameterIsNotNull(dialogActionButtonLayout4, "$receiver");
                    animatorAnimateValues$default.cancel();
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((DialogActionButtonLayout) obj);
                    return Unit.INSTANCE;
                }
            });
            animatorAnimateValues$default.start();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // com.afollestad.materialdialogs.DialogBehavior
    @SuppressLint({"InflateParams"})
    @NotNull
    public ViewGroup createView(@NotNull Context creatingContext, @NotNull Window dialogWindow, @NotNull LayoutInflater layoutInflater, @NotNull MaterialDialog dialog) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(creatingContext, "creatingContext");
        Intrinsics.checkParameterIsNotNull(dialogWindow, "dialogWindow");
        Intrinsics.checkParameterIsNotNull(layoutInflater, "layoutInflater");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        CoordinatorLayout coordinatorLayoutInflate = layoutInflater.inflate(R.layout.md_dialog_base_bottomsheet, (ViewGroup) null, false);
        if (coordinatorLayoutInflate == null) {
            throw new TypeCastException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
        }
        CoordinatorLayout coordinatorLayout = coordinatorLayoutInflate;
        this.rootView = coordinatorLayout;
        this.dialog = dialog;
        View viewFindViewById = coordinatorLayout.findViewById(R.id.md_root_bottom_sheet);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "rootView.findViewById(R.id.md_root_bottom_sheet)");
        this.bottomSheetView = (ViewGroup) viewFindViewById;
        CoordinatorLayout coordinatorLayout2 = this.rootView;
        if (coordinatorLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        View viewFindViewById2 = coordinatorLayout2.findViewById(R.id.md_button_layout);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "rootView.findViewById(R.id.md_button_layout)");
        this.buttonsLayout = (DialogActionButtonLayout) viewFindViewById2;
        MDUtil mDUtil = MDUtil.INSTANCE;
        WindowManager windowManager = dialogWindow.getWindowManager();
        Intrinsics.checkExpressionValueIsNotNull(windowManager, "dialogWindow.windowManager");
        int iIntValue = ((Number) mDUtil.getWidthAndHeight(windowManager).component2()).intValue();
        setDefaultPeekHeight$bottomsheets((int) (iIntValue * 0.6f));
        e(getDefaultPeekHeight$bottomsheets());
        this.maxPeekHeight = iIntValue;
        f();
        if (creatingContext instanceof Activity) {
            a(dialogWindow, (Activity) creatingContext);
        }
        CoordinatorLayout coordinatorLayout3 = this.rootView;
        if (coordinatorLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        return coordinatorLayout3;
    }

    public final void d(int currentHeight) {
        DialogLayout view;
        DialogContentLayout contentLayout;
        MaterialDialog materialDialog;
        DialogLayout view2;
        MaterialDialog materialDialog2 = this.dialog;
        if (materialDialog2 == null || (view = materialDialog2.getView()) == null || (contentLayout = view.getContentLayout()) == null || (materialDialog = this.dialog) == null || (view2 = materialDialog.getView()) == null) {
            return;
        }
        int measuredHeight = view2.getMeasuredHeight();
        DialogScrollView scrollView = contentLayout.getScrollView();
        DialogRecyclerView recyclerView = contentLayout.getRecyclerView();
        if (currentHeight < measuredHeight) {
            DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
            if (dialogActionButtonLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
            }
            dialogActionButtonLayout.setDrawDivider(true);
            return;
        }
        if (scrollView != null) {
            scrollView.invalidateDividers();
            return;
        }
        if (recyclerView != null) {
            recyclerView.invalidateDividers();
            return;
        }
        DialogActionButtonLayout dialogActionButtonLayout2 = this.buttonsLayout;
        if (dialogActionButtonLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
        }
        dialogActionButtonLayout2.setDrawDivider(false);
    }

    public final void e(int i2) {
        this.actualPeekHeight.setValue(this, f448j[1], Integer.valueOf(i2));
    }

    public final void f() {
        ViewGroup viewGroup = this.bottomSheetView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
        }
        BottomSheetBehavior<ViewGroup> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewGroup);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setPeekHeight(0);
        UtilKt.setCallbacks(bottomSheetBehaviorFrom, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$setupBottomSheetBehavior$$inlined$apply$lambda$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i2) {
                int measuredHeight = BottomSheet.access$getButtonsLayout$p(this.this$0).getMeasuredHeight();
                if (1 <= i2 && measuredHeight >= i2) {
                    BottomSheet.access$getButtonsLayout$p(this.this$0).setTranslationY(measuredHeight - i2);
                } else if (i2 > 0) {
                    BottomSheet.access$getButtonsLayout$p(this.this$0).setTranslationY(0.0f);
                }
                this.this$0.d(i2);
            }
        }, new Function0<Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$setupBottomSheetBehavior$$inlined$apply$lambda$2
            {
                super(0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public /* bridge */ /* synthetic */ Object invoke() throws TypeCastException {
                m164invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m164invoke() throws TypeCastException {
                BottomSheet.access$getButtonsLayout$p(this.this$0).setVisibility(8);
                MaterialDialog materialDialog = this.this$0.dialog;
                if (materialDialog != null) {
                    materialDialog.dismiss();
                }
            }
        });
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        MDUtil mDUtil = MDUtil.INSTANCE;
        ViewGroup viewGroup2 = this.bottomSheetView;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
        }
        mDUtil.waitForHeight(viewGroup2, new Function1<ViewGroup, Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$setupBottomSheetBehavior$2
            {
                super(1);
            }

            public final void c(@NotNull ViewGroup viewGroup3) {
                Intrinsics.checkParameterIsNotNull(viewGroup3, "$receiver");
                BottomSheet bottomSheet = this.this$0;
                bottomSheet.e(Math.min(bottomSheet.getDefaultPeekHeight$bottomsheets(), Math.min(viewGroup3.getMeasuredHeight(), this.this$0.getDefaultPeekHeight$bottomsheets())));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                c((ViewGroup) obj);
                return Unit.INSTANCE;
            }
        });
    }

    public final void g() {
        DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
        if (dialogActionButtonLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
        }
        if (DialogActionButtonLayoutKt.shouldBeVisible(dialogActionButtonLayout)) {
            DialogActionButtonLayout dialogActionButtonLayout2 = this.buttonsLayout;
            if (dialogActionButtonLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
            }
            int measuredHeight = dialogActionButtonLayout2.getMeasuredHeight();
            DialogActionButtonLayout dialogActionButtonLayout3 = this.buttonsLayout;
            if (dialogActionButtonLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
            }
            dialogActionButtonLayout3.setTranslationY(measuredHeight);
            dialogActionButtonLayout3.setVisibility(0);
            final Animator animatorAnimateValues$default = UtilKt.animateValues$default(measuredHeight, 0, 180L, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$showButtons$animator$1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i2) {
                    BottomSheet.access$getButtonsLayout$p(this.this$0).setTranslationY(i2);
                }
            }, null, 16, null);
            DialogActionButtonLayout dialogActionButtonLayout4 = this.buttonsLayout;
            if (dialogActionButtonLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
            }
            UtilKt.onDetach(dialogActionButtonLayout4, new Function1<DialogActionButtonLayout, Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet$showButtons$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(@NotNull DialogActionButtonLayout dialogActionButtonLayout5) {
                    Intrinsics.checkParameterIsNotNull(dialogActionButtonLayout5, "$receiver");
                    animatorAnimateValues$default.cancel();
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((DialogActionButtonLayout) obj);
                    return Unit.INSTANCE;
                }
            });
            animatorAnimateValues$default.setStartDelay(100L);
            animatorAnimateValues$default.start();
        }
    }

    @Nullable
    public final BottomSheetBehavior<ViewGroup> getBottomSheetBehavior$bottomsheets() {
        return this.bottomSheetBehavior;
    }

    public final int getDefaultPeekHeight$bottomsheets() {
        return ((Number) this.defaultPeekHeight.getValue(this, f448j[0])).intValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // com.afollestad.materialdialogs.DialogBehavior
    @NotNull
    public DialogLayout getDialogLayout(@NotNull ViewGroup root) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(root, "root");
        View viewFindViewById = root.findViewById(R.id.md_root);
        if (viewFindViewById == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.afollestad.materialdialogs.internal.main.DialogLayout");
        }
        DialogLayout dialogLayout = (DialogLayout) viewFindViewById;
        dialogLayout.setLayoutMode(this.layoutMode);
        DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
        if (dialogActionButtonLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
        }
        dialogLayout.attachButtonsLayout(dialogActionButtonLayout);
        return dialogLayout;
    }

    /* JADX INFO: renamed from: getMaxPeekHeight$bottomsheets, reason: from getter */
    public final int getMaxPeekHeight() {
        return this.maxPeekHeight;
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    public int getThemeRes(boolean isDark) {
        return isDark ? R.style.MD_Dark_BottomSheet : R.style.MD_Light_BottomSheet;
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    public boolean onDismiss() {
        BottomSheetBehavior<ViewGroup> bottomSheetBehavior = this.bottomSheetBehavior;
        if (this.dialog == null || bottomSheetBehavior == null || bottomSheetBehavior.getState() == 5) {
            return false;
        }
        bottomSheetBehavior.setHideable(true);
        bottomSheetBehavior.setState(5);
        c();
        return true;
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    public void onPostShow(@NotNull MaterialDialog dialog) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    public void onPreShow(@NotNull MaterialDialog dialog) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        if (dialog.getCancelOnTouchOutside() && dialog.getCancelable()) {
            CoordinatorLayout coordinatorLayout = this.rootView;
            if (coordinatorLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            }
            coordinatorLayout.setOnClickListener(new View.OnClickListener() { // from class: com.afollestad.materialdialogs.bottomsheets.BottomSheet.onPreShow.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws TypeCastException {
                    MaterialDialog materialDialog = BottomSheet.this.dialog;
                    if (materialDialog != null) {
                        materialDialog.dismiss();
                    }
                }
            });
            BottomSheetBehavior<ViewGroup> bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                Intrinsics.throwNpe();
            }
            bottomSheetBehavior.setHideable(true);
        } else {
            CoordinatorLayout coordinatorLayout2 = this.rootView;
            if (coordinatorLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            }
            coordinatorLayout2.setOnClickListener(null);
            BottomSheetBehavior<ViewGroup> bottomSheetBehavior2 = this.bottomSheetBehavior;
            if (bottomSheetBehavior2 == null) {
                Intrinsics.throwNpe();
            }
            bottomSheetBehavior2.setHideable(false);
        }
        MDUtil mDUtil = MDUtil.INSTANCE;
        ViewGroup viewGroup = this.bottomSheetView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
        }
        mDUtil.waitForHeight(viewGroup, new AnonymousClass2());
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    public void setBackgroundColor(@NotNull DialogLayout view, int color, float cornerRadius) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        ViewGroup viewGroup = this.bottomSheetView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{cornerRadius, cornerRadius, cornerRadius, cornerRadius, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(color);
        viewGroup.setBackground(gradientDrawable);
        DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
        if (dialogActionButtonLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonsLayout");
        }
        dialogActionButtonLayout.setBackgroundColor(color);
    }

    public final void setBottomSheetBehavior$bottomsheets(@Nullable BottomSheetBehavior<ViewGroup> bottomSheetBehavior) {
        this.bottomSheetBehavior = bottomSheetBehavior;
    }

    public final void setDefaultPeekHeight$bottomsheets(int i2) {
        this.defaultPeekHeight.setValue(this, f448j[0], Integer.valueOf(i2));
    }

    public final void setMaxPeekHeight$bottomsheets(int i2) {
        this.maxPeekHeight = i2;
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    public void setWindowConstraints(@NotNull Context context, @NotNull Window window, @NotNull DialogLayout view, @Nullable Integer maxWidth) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(window, "window");
        Intrinsics.checkParameterIsNotNull(view, "view");
        if (maxWidth != null && maxWidth.intValue() == 0) {
            return;
        }
        window.setSoftInputMode(16);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.width = -1;
        layoutParams.height = -1;
        window.setAttributes(layoutParams);
    }

    public BottomSheet(@NotNull LayoutMode layoutMode) {
        Intrinsics.checkParameterIsNotNull(layoutMode, "layoutMode");
        this.layoutMode = layoutMode;
        Delegates delegates = Delegates.INSTANCE;
        this.defaultPeekHeight = delegates.notNull();
        this.maxPeekHeight = -1;
        this.actualPeekHeight = delegates.notNull();
    }

    public /* synthetic */ BottomSheet(LayoutMode layoutMode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? LayoutMode.MATCH_PARENT : layoutMode);
    }
}
