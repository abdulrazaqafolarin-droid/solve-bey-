package com.mathsolvenow.panda.ui.dialog;

import android.content.DialogInterface;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.github.boybeak.skbglobal.KeyboardObserver;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.databinding.DialogReAnswerBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerBottomSheetDialog;
import com.mathsolvenow.panda.ui.view.FlexTagData;
import com.mathsolvenow.panda.ui.view.TextFlexboxLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ReAnswerBottomSheetDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 {2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001{B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J%\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020 0\u001f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\"J'\u0010$\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00172\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010'J!\u0010,\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0014¢\u0006\u0004\b.\u0010/J!\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001b\u0010U\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010O\u001a\u0004\bT\u0010QR\u0016\u0010W\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010>R\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010a\u001a\u0012\u0012\u0004\u0012\u00020]0\\j\b\u0012\u0004\u0012\u00020]`^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010>R\u0016\u0010e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010>R\u0016\u0010g\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010>R\u0016\u0010i\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010>R\u0016\u0010k\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010>R\u0016\u0010m\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010>R\u001b\u0010q\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010O\u001a\u0004\bo\u0010pR\u001b\u0010t\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010O\u001a\u0004\bs\u0010pR\"\u0010y\u001a\u0010\u0012\f\u0012\n w*\u0004\u0018\u00010v0v0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010xR\"\u0010z\u001a\u0010\u0012\f\u0012\n w*\u0004\u0018\u00010v0v0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010x¨\u0006|"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerBottomSheetDialog;", "Lcom/mathsolvenow/panda/ui/dialog/BaseDialogFragment;", "Lcom/mathsolvenow/panda/databinding/DialogReAnswerBinding;", "Lcom/github/boybeak/skbglobal/KeyboardObserver$Callback;", "<init>", "()V", "", "K", "D", "", "imeHeight", "", "isShowIme", "P", "(IZ)V", "Lcom/mathsolvenow/panda/ui/view/TextFlexboxLayout;", "tfl", "L", "(Lcom/mathsolvenow/panda/ui/view/TextFlexboxLayout;)V", "J", "T", "F", "A", "", "", "selected", MimeTypes.BASE_TYPE_TEXT, "z", "(Ljava/util/List;Ljava/lang/String;)Z", "selectedTags", "inputText", "", "", "x", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;", "Lcom/mathsolvenow/panda/ui/view/FlexTagData;", "N", "X", "t", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "initializeViewBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogReAnswerBinding;", "isFullScreen", "()Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "height", "onKeyboardHeightChanged", "(I)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "maxImage", "Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "c", "Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "onSubmitListener", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "onShowListener", "e", "onDismissListener", "Lcom/github/boybeak/skbglobal/KeyboardObserver;", "f", "Lcom/github/boybeak/skbglobal/KeyboardObserver;", "keyObserver", "g", "Lkotlin/Lazy;", "w", "()Ljava/lang/String;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "h", "u", "answerId", "i", "submitType", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerImageAdapter;", "j", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerImageAdapter;", "imageAdapter", "Ljava/util/ArrayList;", "Landroid/net/Uri;", "Lkotlin/collections/ArrayList;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/ArrayList;", "imageUris", "l", "aSelSolid", "m", "aTxtSel", "n", "tvSubmitSelColor", "o", "initLayoutRootH", TtmlNode.TAG_P, "initSheetRootH", CampaignEx.JSON_KEY_AD_Q, "initReasonsH", CampaignEx.JSON_KEY_AD_R, "y", "()I", "topSafeMarginPx", "s", "v", "minReasonsH", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "kotlin.jvm.PlatformType", "Landroidx/activity/result/ActivityResultLauncher;", "pickMultipleImagesLauncher", "pickSingleImageLauncher", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReAnswerBottomSheetDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReAnswerBottomSheetDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ReAnswerBottomSheetDialog\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,555:1\n470#2:556\n470#2:557\n470#2:558\n256#3,2:559\n256#3,2:581\n256#3,2:583\n256#3,2:585\n256#3,2:587\n256#3,2:589\n256#3,2:598\n256#3,2:600\n256#3,2:602\n256#3,2:604\n256#3,2:606\n256#3,2:608\n277#3,2:610\n1#4:561\n65#5,16:562\n93#5,3:578\n1563#6:591\n1634#6,3:592\n774#6:595\n865#6,2:596\n1563#6:612\n1634#6,3:613\n774#6:616\n865#6,2:617\n1563#6:619\n1634#6,3:620\n*S KotlinDebug\n*F\n+ 1 ReAnswerBottomSheetDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ReAnswerBottomSheetDialog\n*L\n67#1:556\n68#1:557\n69#1:558\n98#1:559,2\n307#1:581,2\n312#1:583,2\n317#1:585,2\n318#1:587,2\n319#1:589,2\n399#1:598,2\n408#1:600,2\n409#1:602,2\n410#1:604,2\n419#1:606,2\n423#1:608,2\n427#1:610,2\n243#1:562,16\n243#1:578,3\n388#1:591\n388#1:592,3\n391#1:595\n391#1:596,2\n325#1:612\n325#1:613,3\n327#1:616\n327#1:617,2\n356#1:619\n356#1:620,3\n*E\n"})
public final class ReAnswerBottomSheetDialog extends BaseDialogFragment<DialogReAnswerBinding> implements KeyboardObserver.Callback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public SubmitListener onSubmitListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onShowListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismissListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public KeyboardObserver keyObserver;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int submitType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ReAnswerImageAdapter imageAdapter;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> pickMultipleImagesLauncher;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> pickSingleImageLauncher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int maxImage = 4;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy questionId = LazyKt.lazy(new Function0() { // from class: g1.b0
        public final Object invoke() {
            return ReAnswerBottomSheetDialog.W(this.a);
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy answerId = LazyKt.lazy(new Function0() { // from class: g1.c0
        public final Object invoke() {
            return ReAnswerBottomSheetDialog.s(this.a);
        }
    });

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<Uri> imageUris = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int aSelSolid = Color.parseColor("#0078FF");

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int aTxtSel = Color.parseColor("#ffffff");

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int tvSubmitSelColor = Color.parseColor("#007aff");

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int initLayoutRootH = -1;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int initSheetRootH = -1;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int initReasonsH = -1;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy topSafeMarginPx = LazyKt.lazy(new Function0() { // from class: g1.d0
        public final Object invoke() {
            return Integer.valueOf(ReAnswerBottomSheetDialog.Y());
        }
    });

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy minReasonsH = LazyKt.lazy(new Function0() { // from class: g1.e0
        public final Object invoke() {
            return Integer.valueOf(ReAnswerBottomSheetDialog.O());
        }
    });

    /* JADX INFO: compiled from: ReAnswerBottomSheetDialog.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerBottomSheetDialog$Companion;", "", "<init>", "()V", "ARG_QID", "", "ARG_ANSWER_ID", "ARG_SUBMIT_TYPE", "show", "", "host", "Landroidx/fragment/app/FragmentActivity;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "submitType", "", "onSubmitListener", "Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "onShowListener", "Lkotlin/Function0;", "onDismiss", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentActivity host, @NotNull String questionId, @NotNull String answerId, int submitType, @Nullable SubmitListener onSubmitListener, @Nullable Function0<Unit> onShowListener, @Nullable Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            ReAnswerBottomSheetDialog reAnswerBottomSheetDialog = new ReAnswerBottomSheetDialog();
            reAnswerBottomSheetDialog.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("arg_qid", questionId), TuplesKt.to("arg_answer_id", answerId), TuplesKt.to("arg_submit_type", Integer.valueOf(submitType))}));
            reAnswerBottomSheetDialog.onShowListener = onShowListener;
            reAnswerBottomSheetDialog.onDismissListener = onDismiss;
            reAnswerBottomSheetDialog.onSubmitListener = onSubmitListener;
            reAnswerBottomSheetDialog.show(host.getSupportFragmentManager(), "ReAnswerDialog");
        }

        public Companion() {
        }
    }

    public ReAnswerBottomSheetDialog() {
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.PickMultipleVisualMedia(0, 1, (DefaultConstructorMarker) null), new ActivityResultCallback() { // from class: g1.f0
            public final void onActivityResult(Object obj) {
                ReAnswerBottomSheetDialog.U(this.a, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.pickMultipleImagesLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: g1.g0
            public final void onActivityResult(Object obj) {
                ReAnswerBottomSheetDialog.V(this.a, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.pickSingleImageLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    public static final Unit B(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, View view) {
        String string;
        Intrinsics.checkNotNullParameter(view, "it");
        List<TextView> selectedTags = ((DialogReAnswerBinding) reAnswerBottomSheetDialog.getBinding()).viewReasons.getSelectedTags();
        List<String> arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(selectedTags, 10));
        Iterator<T> it = selectedTags.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextView) it.next()).getText().toString());
        }
        Editable text = ((DialogReAnswerBinding) reAnswerBottomSheetDialog.getBinding()).etInput.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        List<FlexTagData> selectedTagDataList = ((DialogReAnswerBinding) reAnswerBottomSheetDialog.getBinding()).viewReasons.getSelectedTagDataList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : selectedTagDataList) {
            FlexTagData flexTagData = (FlexTagData) obj;
            if (flexTagData != null ? Intrinsics.areEqual(flexTagData.isReAnswer(), Boolean.TRUE) : false) {
                arrayList2.add(obj);
            }
        }
        if (!reAnswerBottomSheetDialog.z(arrayList, string2)) {
            return Unit.INSTANCE;
        }
        int i = reAnswerBottomSheetDialog.submitType;
        if (i == 0) {
            SubmitListener submitListener = reAnswerBottomSheetDialog.onSubmitListener;
            if (submitListener != null) {
                submitListener.onReAnswer(reAnswerBottomSheetDialog.w(), arrayList, string2, reAnswerBottomSheetDialog.imageUris);
            }
        } else if (i != 1) {
            SubmitListener submitListener2 = reAnswerBottomSheetDialog.onSubmitListener;
            if (submitListener2 != null) {
                submitListener2.onSubmitOnly(reAnswerBottomSheetDialog.w(), arrayList, string2, reAnswerBottomSheetDialog.imageUris);
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Feedback_Submit_Only, reAnswerBottomSheetDialog.x(arrayList, string2));
        } else if (reAnswerBottomSheetDialog.N(arrayList2, string2)) {
            SubmitListener submitListener3 = reAnswerBottomSheetDialog.onSubmitListener;
            if (submitListener3 != null) {
                submitListener3.onSubmitAndReAnswer(reAnswerBottomSheetDialog.w(), arrayList, string2, reAnswerBottomSheetDialog.imageUris);
            }
        } else {
            SubmitListener submitListener4 = reAnswerBottomSheetDialog.onSubmitListener;
            if (submitListener4 != null) {
                submitListener4.onSubmitOnly(reAnswerBottomSheetDialog.w(), arrayList, string2, reAnswerBottomSheetDialog.imageUris);
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Feedback_Submit_Only, reAnswerBottomSheetDialog.x(arrayList, string2));
        }
        reAnswerBottomSheetDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final Unit C(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, View view) {
        String string;
        Intrinsics.checkNotNullParameter(view, "it");
        List<TextView> selectedTags = reAnswerBottomSheetDialog.getBinding().viewReasons.getSelectedTags();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedTags, 10));
        Iterator<T> it = selectedTags.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextView) it.next()).getText().toString());
        }
        Editable text = reAnswerBottomSheetDialog.getBinding().etInput.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        if (!reAnswerBottomSheetDialog.z(arrayList, string2)) {
            return Unit.INSTANCE;
        }
        SubmitListener submitListener = reAnswerBottomSheetDialog.onSubmitListener;
        if (submitListener != null) {
            submitListener.onSubmitOnly(reAnswerBottomSheetDialog.w(), arrayList, string2, reAnswerBottomSheetDialog.imageUris);
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Feedback_Submit_Only, reAnswerBottomSheetDialog.x(arrayList, string2));
        reAnswerBottomSheetDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final void E(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, View view) {
        reAnswerBottomSheetDialog.dismissAllowingStateLoss();
    }

    public static final Unit G(final ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (ActivityResultContracts.PickVisualMedia.Companion.isPhotoPickerAvailable(KtxKt.getAppContext())) {
            reAnswerBottomSheetDialog.T();
        } else {
            ToastUtils.showShort(StringUtils.getString(R.string.toast_select_pic_not_picker), new Object[0]);
            reAnswerBottomSheetDialog.getBinding().ivAddImg.postDelayed(new Runnable() { // from class: g1.z
                @Override // java.lang.Runnable
                public final void run() {
                    ReAnswerBottomSheetDialog.H(this.a);
                }
            }, 500L);
        }
        return Unit.INSTANCE;
    }

    public static final void H(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog) {
        if (reAnswerBottomSheetDialog.getActivity() == null || !reAnswerBottomSheetDialog.isAdded()) {
            return;
        }
        reAnswerBottomSheetDialog.T();
    }

    public static final Unit I(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        reAnswerBottomSheetDialog.imageUris.remove(uri);
        ReAnswerImageAdapter reAnswerImageAdapter = reAnswerBottomSheetDialog.imageAdapter;
        if (reAnswerImageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageAdapter");
            reAnswerImageAdapter = null;
        }
        reAnswerImageAdapter.submit(reAnswerBottomSheetDialog.imageUris);
        reAnswerBottomSheetDialog.X();
        reAnswerBottomSheetDialog.K();
        return Unit.INSTANCE;
    }

    public static final Unit M(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, FlexTagData flexTagData) {
        Intrinsics.checkNotNullParameter(flexTagData, "it");
        reAnswerBottomSheetDialog.X();
        return Unit.INSTANCE;
    }

    public static final int O() {
        return NumberExtKt.getDp(70);
    }

    public static final void Q(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog) {
        reAnswerBottomSheetDialog.getBinding().layoutReasons.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    public static final void R(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog) {
        if (reAnswerBottomSheetDialog.getActivity() == null || !reAnswerBottomSheetDialog.isAdded()) {
            return;
        }
        reAnswerBottomSheetDialog.initLayoutRootH = reAnswerBottomSheetDialog.getBinding().layoutRoot.getHeight();
        reAnswerBottomSheetDialog.initSheetRootH = reAnswerBottomSheetDialog.getBinding().sheetRoot.getHeight();
        reAnswerBottomSheetDialog.initReasonsH = reAnswerBottomSheetDialog.getBinding().layoutReasons.getHeight();
    }

    public static final Unit S(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        reAnswerBottomSheetDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final void U(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, List list) {
        Intrinsics.checkNotNullParameter(list, "uris");
        if (list.isEmpty()) {
            return;
        }
        int size = reAnswerBottomSheetDialog.maxImage - reAnswerBottomSheetDialog.imageUris.size();
        if (size < 0) {
            size = 0;
        }
        reAnswerBottomSheetDialog.imageUris.addAll(CollectionsKt.take(list, size));
        ReAnswerImageAdapter reAnswerImageAdapter = reAnswerBottomSheetDialog.imageAdapter;
        if (reAnswerImageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageAdapter");
            reAnswerImageAdapter = null;
        }
        reAnswerImageAdapter.submit(reAnswerBottomSheetDialog.imageUris);
        reAnswerBottomSheetDialog.X();
        reAnswerBottomSheetDialog.K();
    }

    public static final void V(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog, Uri uri) {
        if (uri != null) {
            reAnswerBottomSheetDialog.imageUris.add(uri);
            ReAnswerImageAdapter reAnswerImageAdapter = reAnswerBottomSheetDialog.imageAdapter;
            if (reAnswerImageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageAdapter");
                reAnswerImageAdapter = null;
            }
            reAnswerImageAdapter.submit(reAnswerBottomSheetDialog.imageUris);
            reAnswerBottomSheetDialog.X();
            reAnswerBottomSheetDialog.K();
        }
    }

    public static final String W(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog) {
        String string = reAnswerBottomSheetDialog.requireArguments().getString("arg_qid");
        return string == null ? "" : string;
    }

    public static final int Y() {
        return NumberExtKt.getDp(24);
    }

    public static final String s(ReAnswerBottomSheetDialog reAnswerBottomSheetDialog) {
        String string = reAnswerBottomSheetDialog.requireArguments().getString("arg_answer_id");
        return string == null ? "" : string;
    }

    private final String u() {
        return (String) this.answerId.getValue();
    }

    private final String w() {
        return (String) this.questionId.getValue();
    }

    public final void A() {
        int i = this.submitType;
        if (i == 0) {
            AppCompatTextView appCompatTextView = getBinding().tvSubmit;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvSubmit");
            appCompatTextView.setVisibility(8);
            getString(R.string.re_answer_button);
        } else if (i != 1) {
            AppCompatTextView appCompatTextView2 = getBinding().tvSubmit;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "tvSubmit");
            appCompatTextView2.setVisibility(8);
            AppCompatImageView appCompatImageView = getBinding().ivAddImg;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivAddImg");
            appCompatImageView.setVisibility(8);
            RecyclerView recyclerView = getBinding().rvImages;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "rvImages");
            recyclerView.setVisibility(8);
            getString(R.string.submit);
        } else {
            AppCompatTextView appCompatTextView3 = getBinding().tvSubmit;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "tvSubmit");
            appCompatTextView3.setVisibility(0);
            getString(R.string.submit_and_re_answer);
        }
        ShapeTextView shapeTextView = getBinding().btnPrimary;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnPrimary");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: g1.h0
            public final Object invoke(Object obj) {
                return ReAnswerBottomSheetDialog.B(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatTextView appCompatTextView4 = getBinding().tvSubmit;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView4, "tvSubmit");
        ViewExtKt.clickNoRepeat$default(appCompatTextView4, 0L, new Function1() { // from class: g1.i0
            public final Object invoke(Object obj) {
                return ReAnswerBottomSheetDialog.C(this.a, (View) obj);
            }
        }, 1, null);
    }

    public final void D() {
        getBinding().btnClose.setOnClickListener(new View.OnClickListener() { // from class: g1.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReAnswerBottomSheetDialog.E(this.a, view);
            }
        });
    }

    public final void F() {
        AppCompatImageView appCompatImageView = getBinding().ivAddImg;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivAddImg");
        ViewExtKt.clickNoRepeat(appCompatImageView, 1000L, new Function1() { // from class: g1.w
            public final Object invoke(Object obj) {
                return ReAnswerBottomSheetDialog.G(this.a, (View) obj);
            }
        });
        this.imageAdapter = new ReAnswerImageAdapter(new Function1() { // from class: g1.x
            public final Object invoke(Object obj) {
                return ReAnswerBottomSheetDialog.I(this.a, (Uri) obj);
            }
        });
        RecyclerView recyclerView = getBinding().rvImages;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        ReAnswerImageAdapter reAnswerImageAdapter = this.imageAdapter;
        if (reAnswerImageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageAdapter");
            reAnswerImageAdapter = null;
        }
        recyclerView.setAdapter(reAnswerImageAdapter);
    }

    public final void J() {
        AppCompatEditText appCompatEditText = getBinding().etInput;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "etInput");
        appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.dialog.ReAnswerBottomSheetDialog$initInput$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
                this.a.X();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }
        });
    }

    public final void K() {
        AppCompatImageView appCompatImageView = getBinding().ivAddImg;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivAddImg");
        appCompatImageView.setVisibility(this.imageUris.size() != this.maxImage ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(TextFlexboxLayout tfl) {
        String string = tfl.getContext().getString(R.string.wrong_answer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Boolean bool = Boolean.TRUE;
        FlexTagData flexTagData = new FlexTagData(string, bool);
        String string2 = tfl.getContext().getString(R.string.incomplete_answer);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        FlexTagData flexTagData2 = new FlexTagData(string2, bool);
        String string3 = tfl.getContext().getString(R.string.poor_formatting);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        FlexTagData flexTagData3 = new FlexTagData(string3, bool);
        String string4 = tfl.getContext().getString(R.string.too_complex);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        FlexTagData flexTagData4 = new FlexTagData(string4, bool);
        String string5 = tfl.getContext().getString(R.string.lacks_detail);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        FlexTagData flexTagData5 = new FlexTagData(string5, bool);
        String string6 = tfl.getContext().getString(R.string.too_much_detail);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        FlexTagData flexTagData6 = new FlexTagData(string6, bool);
        String string7 = tfl.getContext().getString(R.string.missing_graph);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        List listMutableListOf = CollectionsKt.mutableListOf(new FlexTagData[]{flexTagData, flexTagData2, flexTagData3, flexTagData4, flexTagData5, flexTagData6, new FlexTagData(string7, bool)});
        int i = this.submitType;
        if (i != 0) {
            if (i != 1) {
                String string8 = tfl.getContext().getString(R.string.slow);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                Boolean bool2 = Boolean.FALSE;
                listMutableListOf.add(new FlexTagData(string8, bool2));
                String string9 = tfl.getContext().getString(R.string.too_many_ads);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                listMutableListOf.add(new FlexTagData(string9, bool2));
            } else {
                String string10 = tfl.getContext().getString(R.string.slow);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                Boolean bool3 = Boolean.FALSE;
                listMutableListOf.add(new FlexTagData(string10, bool3));
                String string11 = tfl.getContext().getString(R.string.too_many_ads);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                listMutableListOf.add(new FlexTagData(string11, bool3));
            }
        }
        tfl.setTags(listMutableListOf);
        tfl.setOnTagChangeListener(new Function1() { // from class: g1.v
            public final Object invoke(Object obj) {
                return ReAnswerBottomSheetDialog.M(this.a, (FlexTagData) obj);
            }
        });
    }

    public final boolean N(List<FlexTagData> selected, String text) {
        return (selected.isEmpty() && StringsKt.isBlank(text) && this.imageUris.isEmpty()) ? false : true;
    }

    public final void P(int imeHeight, boolean isShowIme) {
        int iY;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                if (!isShowIme) {
                    ViewGroup.LayoutParams layoutParams = getBinding().layoutReasons.getLayoutParams();
                    layoutParams.height = this.initReasonsH;
                    getBinding().layoutReasons.setLayoutParams(layoutParams);
                    return;
                }
                int i = this.initLayoutRootH;
                if (i > 0 && (iY = this.initSheetRootH + y() + imeHeight) > i) {
                    int i2 = iY - i;
                    Integer numValueOf = Integer.valueOf(getBinding().layoutReasons.getHeight());
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    int iCoerceAtLeast = RangesKt.coerceAtLeast((numValueOf != null ? numValueOf.intValue() : this.initReasonsH) - i2, v());
                    ViewGroup.LayoutParams layoutParams2 = getBinding().layoutReasons.getLayoutParams();
                    if (layoutParams2.height != iCoerceAtLeast) {
                        layoutParams2.height = iCoerceAtLeast;
                        getBinding().layoutReasons.setLayoutParams(layoutParams2);
                    }
                    getBinding().layoutReasons.setVerticalScrollBarEnabled(true);
                    getBinding().layoutReasons.post(new Runnable() { // from class: g1.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            ReAnswerBottomSheetDialog.Q(this.a);
                        }
                    });
                }
            }
        }
    }

    public final void T() {
        int size = this.maxImage - this.imageUris.size();
        if (size <= 0) {
            ToastUtils.showShort(StringUtils.getString(R.string.toast_max_4_pic), new Object[0]);
            return;
        }
        try {
            if (size > 1) {
                this.pickMultipleImagesLauncher.launch(new PickVisualMediaRequest.Builder().setMaxItems(size).setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).build());
            } else {
                this.pickSingleImageLauncher.launch(new PickVisualMediaRequest.Builder().build());
            }
            AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("跳转选择图片");
        } catch (Exception unused) {
            ToastUtils.showShort(R.string.try_again);
        }
    }

    public final void X() {
        String string;
        List<TextView> selectedTags = ((DialogReAnswerBinding) getBinding()).viewReasons.getSelectedTags();
        List<String> arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(selectedTags, 10));
        Iterator<T> it = selectedTags.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextView) it.next()).getText().toString());
        }
        Editable text = ((DialogReAnswerBinding) getBinding()).etInput.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        boolean z = z(arrayList, string2);
        List<FlexTagData> selectedTagDataList = ((DialogReAnswerBinding) getBinding()).viewReasons.getSelectedTagDataList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = selectedTagDataList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            FlexTagData flexTagData = (FlexTagData) next;
            if (flexTagData != null ? Intrinsics.areEqual(flexTagData.isReAnswer(), Boolean.TRUE) : false) {
                arrayList2.add(next);
            }
        }
        boolean zN = N(arrayList2, string2);
        t(z);
        int i = this.submitType;
        if (i == 0) {
            AppCompatTextView appCompatTextView = ((DialogReAnswerBinding) getBinding()).tvSubmit;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvSubmit");
            appCompatTextView.setVisibility(8);
            ((DialogReAnswerBinding) getBinding()).btnPrimary.setText(getString(R.string.re_answer_button));
            return;
        }
        if (i != 1) {
            AppCompatTextView appCompatTextView2 = ((DialogReAnswerBinding) getBinding()).tvSubmit;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "tvSubmit");
            appCompatTextView2.setVisibility(8);
            RecyclerView recyclerView = ((DialogReAnswerBinding) getBinding()).rvImages;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "rvImages");
            recyclerView.setVisibility(8);
            AppCompatImageView appCompatImageView = ((DialogReAnswerBinding) getBinding()).ivAddImg;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivAddImg");
            appCompatImageView.setVisibility(8);
            ((DialogReAnswerBinding) getBinding()).btnPrimary.setText(getString(R.string.submit));
            return;
        }
        if (!z) {
            AppCompatTextView appCompatTextView3 = ((DialogReAnswerBinding) getBinding()).tvSubmit;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "tvSubmit");
            appCompatTextView3.setVisibility(0);
            ((DialogReAnswerBinding) getBinding()).btnPrimary.setText(getString(R.string.submit_and_re_answer));
            return;
        }
        if (zN) {
            AppCompatTextView appCompatTextView4 = ((DialogReAnswerBinding) getBinding()).tvSubmit;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView4, "tvSubmit");
            appCompatTextView4.setVisibility(0);
            ((DialogReAnswerBinding) getBinding()).btnPrimary.setText(getString(R.string.submit_and_re_answer));
            return;
        }
        AppCompatTextView appCompatTextView5 = ((DialogReAnswerBinding) getBinding()).tvSubmit;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView5, "tvSubmit");
        appCompatTextView5.setVisibility(4);
        ((DialogReAnswerBinding) getBinding()).btnPrimary.setText(getString(R.string.submit));
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    public boolean isFullScreen() {
        return true;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            KeyboardObserver keyboardObserver = this.keyObserver;
            if (keyboardObserver != null) {
                keyboardObserver.unwatch();
            }
            KeyboardObserver keyboardObserver2 = this.keyObserver;
            if (keyboardObserver2 != null) {
                keyboardObserver2.removeCallback(this);
            }
            this.keyObserver = null;
            super.onDismiss(dialog);
            Function0<Unit> function0 = this.onDismissListener;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onKeyboardHeightChanged(int height) {
        LogUtils.INSTANCE.debugInfo("监听软键盘显示，高度更改：" + height);
        if (height == 0) {
            P(0, false);
        } else {
            P(height, true);
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        getBinding().layoutRoot.post(new Runnable() { // from class: g1.t
            @Override // java.lang.Runnable
            public final void run() {
                ReAnswerBottomSheetDialog.R(this.a);
            }
        });
        this.submitType = 2;
        D();
        TextFlexboxLayout textFlexboxLayout = getBinding().viewReasons;
        Intrinsics.checkNotNullExpressionValue(textFlexboxLayout, "viewReasons");
        L(textFlexboxLayout);
        J();
        F();
        A();
        X();
        FrameLayout frameLayout = getBinding().layoutRoot;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "layoutRoot");
        ViewExtKt.clickNoRepeat$default(frameLayout, 0L, new Function1() { // from class: g1.a0
            public final Object invoke(Object obj) {
                return ReAnswerBottomSheetDialog.S(this.a, (View) obj);
            }
        }, 1, null);
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        KeyboardObserver keyboardObserverCreate = KeyboardObserver.Companion.create(activity, false);
        this.keyObserver = keyboardObserverCreate;
        if (keyboardObserverCreate != null) {
            KeyboardObserver.watch$default(keyboardObserverCreate, false, 1, (Object) null);
        }
        KeyboardObserver keyboardObserver = this.keyObserver;
        if (keyboardObserver != null) {
            keyboardObserver.addCallback(this);
        }
    }

    public final void t(boolean selected) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int color = ContextCompat.getColor(activity, 2131099822);
            int color2 = ContextCompat.getColor(activity, 2131099730);
            getBinding().btnPrimary.setEnabled(selected);
            getBinding().tvSubmit.setEnabled(selected);
            if (selected) {
                color2 = this.aSelSolid;
            }
            int i = selected ? this.aTxtSel : color;
            if (selected) {
                color = this.tvSubmitSelColor;
            }
            getBinding().btnPrimary.getShapeDrawableBuilder().setSolidColor(color2);
            getBinding().btnPrimary.getShapeDrawableBuilder().intoBackground();
            getBinding().btnPrimary.setTextColor(i);
            getBinding().tvSubmit.setTextColor(color);
        }
    }

    public final int v() {
        return ((Number) this.minReasonsH.getValue()).intValue();
    }

    public final Map<String, Object> x(List<String> selectedTags, String inputText) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, w()), TuplesKt.to("answerId", u()), TuplesKt.to("selectedTags", CollectionsKt.joinToString$default(selectedTags, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("Description", inputText), TuplesKt.to("picCount", Integer.valueOf(this.imageUris.size()))});
    }

    public final int y() {
        return ((Number) this.topSafeMarginPx.getValue()).intValue();
    }

    public final boolean z(List<String> selected, String text) {
        return (selected.isEmpty() && StringsKt.isBlank(text) && this.imageUris.isEmpty()) ? false : true;
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    @NotNull
    public DialogReAnswerBinding initializeViewBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogReAnswerBinding dialogReAnswerBindingInflate = DialogReAnswerBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogReAnswerBindingInflate, "inflate(...)");
        return dialogReAnswerBindingInflate;
    }
}
