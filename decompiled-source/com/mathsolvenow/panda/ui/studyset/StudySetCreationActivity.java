package com.mathsolvenow.panda.ui.studyset;

import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.signature.ObjectKey;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeImageView;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.shape.view.ShapeView;
import com.makeramen.roundedimageview.RoundedDrawable;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseVbActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.databinding.ActivityStudySetCreationBinding;
import com.mathsolvenow.panda.databinding.ItemStudySetPhotoBinding;
import com.mathsolvenow.panda.databinding.ItemStudySetPurposeBinding;
import com.mathsolvenow.panda.ui.dialog.ActionConfirmationSheet;
import com.mathsolvenow.panda.ui.main.scan.CameraManager;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \u0083\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0006\u0083\u0001\u0084\u0001\u0085\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u001b\u0010 \u001a\u00020\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u001d\u00101\u001a\u00020\u00062\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\u0005J\u0017\u00106\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0014¢\u0006\u0004\b<\u0010\u0005J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u000208H\u0014¢\u0006\u0004\b>\u0010;J\u000f\u0010?\u001a\u00020\u0006H\u0014¢\u0006\u0004\b?\u0010\u0005R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u00060LR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010[\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010VR\u0018\u0010^\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010VR\u0018\u0010k\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010VR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020o0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020s0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010qR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020s0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010qR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020o0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010qR\u0014\u0010|\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010\u007f\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0017\u0010\u0082\u0001\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbActivity;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityStudySetCreationBinding;", "<init>", "()V", "", "m1", "J0", "q1", "o1", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;", "value", "x0", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;)V", "E0", "B0", "", "images", "s0", "(Z)V", "F0", "t1", "v1", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "material", "k0", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;)V", "l1", "C0", "", "nextHandle", "H0", "(Ljava/lang/String;)V", "i0", "D0", "", "index", "w0", "(I)V", "h0", "r1", "", "id", "r0", "(J)V", "", "Landroid/net/Uri;", "uris", "G0", "(Ljava/util/List;)V", "g0", "j0", "error", "l0", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onResume", "outState", "onSaveInstanceState", "onDestroy", "Lcom/bumptech/glide/RequestManager;", "a", "Lcom/bumptech/glide/RequestManager;", "imageRequests", "Lcom/mathsolvenow/panda/ui/main/scan/CameraManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/main/scan/CameraManager;", "camera", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter;", "c", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter;", "pdfAdapter", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoAdapter;", "photoAdapter", "", "Lcom/mathsolvenow/panda/databinding/ItemStudySetPurposeBinding;", "e", "Ljava/util/List;", "purposeViews", "f", "Z", "capturing", "g", "savingPhoto", "h", "cropReady", "i", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "editing", "Ljava/io/File;", "j", "Ljava/io/File;", "editedFile", "Lkotlinx/coroutines/Job;", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/coroutines/Job;", "largeJob", "l", "delivered", "m", "Ljava/lang/String;", "lastError", "n", "launchedPicker", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "o", "Landroidx/activity/result/ActivityResultLauncher;", "picker", "Landroidx/activity/result/PickVisualMediaRequest;", TtmlNode.TAG_P, "photoPicker", CampaignEx.JSON_KEY_AD_Q, "singlePhotoPicker", CampaignEx.JSON_KEY_AD_R, "paywall", "m0", "()Lcom/mathsolvenow/panda/databinding/ActivityStudySetCreationBinding;", "binding", "n0", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel;", "model", "o0", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;", "state", "Companion", "PhotoAdapter", "PhotoHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetCreationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationActivity.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,654:1\n58#2,23:655\n93#2,3:678\n256#3,2:681\n256#3,2:683\n256#3,2:685\n256#3,2:687\n256#3,2:689\n310#3:691\n326#3,4:692\n311#3:696\n310#3:697\n326#3,4:698\n311#3:702\n326#3,4:703\n256#3,2:712\n256#3,2:714\n256#3,2:716\n256#3,2:718\n256#3,2:720\n254#3,4:722\n256#3,2:726\n256#3,2:728\n256#3,2:730\n254#3:732\n254#3:733\n256#3,2:735\n65#3,2:737\n310#3:739\n326#3,4:740\n311#3:744\n68#3:745\n37#3:746\n53#3:747\n72#3:748\n256#3,2:749\n256#3,2:751\n256#3,2:753\n256#3,2:755\n256#3,2:760\n256#3,2:762\n256#3,2:764\n256#3,2:766\n256#3,2:768\n256#3,2:770\n256#3,2:772\n65#3,2:776\n157#3,8:778\n68#3:786\n37#3:787\n53#3:788\n72#3:789\n256#3,2:790\n256#3,2:792\n256#3,2:794\n254#3:798\n254#3:799\n163#3,2:804\n310#3:806\n326#3,4:807\n311#3:811\n1321#4,2:707\n1878#5,3:709\n1878#5,3:757\n295#5,2:774\n1869#5,2:796\n1563#5:800\n1634#5,3:801\n1#6:734\n*S KotlinDebug\n*F\n+ 1 StudySetCreationActivity.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity\n*L\n178#1:655,23\n178#1:678,3\n195#1:681,2\n197#1:683,2\n198#1:685,2\n206#1:687,2\n207#1:689,2\n210#1:691\n210#1:692,4\n210#1:696\n212#1:697\n212#1:698,4\n212#1:702\n213#1:703,4\n241#1:712,2\n242#1:714,2\n243#1:716,2\n244#1:718,2\n245#1:720,2\n246#1:722,4\n247#1:726,2\n250#1:728,2\n265#1:730,2\n273#1:732\n274#1:733\n306#1:735,2\n308#1:737,2\n309#1:739\n309#1:740,4\n309#1:744\n308#1:745\n308#1:746\n308#1:747\n308#1:748\n312#1:749,2\n314#1:751,2\n315#1:753,2\n324#1:755,2\n380#1:760,2\n429#1:762,2\n435#1:764,2\n436#1:766,2\n437#1:768,2\n438#1:770,2\n439#1:772,2\n449#1:776,2\n452#1:778,8\n449#1:786\n449#1:787\n449#1:788\n449#1:789\n464#1:790,2\n531#1:792,2\n543#1:794,2\n574#1:798\n575#1:799\n153#1:804,2\n154#1:806\n154#1:807,4\n154#1:811\n220#1:707,2\n228#1:709,3\n326#1:757,3\n447#1:774,2\n564#1:796,2\n96#1:800\n96#1:801,3\n*E\n"})
public final class StudySetCreationActivity extends BaseVbActivity<StudySetCreationViewModel, ActivityStudySetCreationBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public RequestManager imageRequests;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public CameraManager camera;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public StudySetPdfAdapter pdfAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean capturing;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean savingPhoto;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean cropReady;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public StudySetCreationMaterial editing;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public File editedFile;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Job largeJob;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean delivered;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String lastError;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean launchedPicker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final PhotoAdapter photoAdapter = new PhotoAdapter();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<ItemStudySetPurposeBinding> purposeViews = new ArrayList();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> picker = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.studyset.q
        public final void onActivityResult(Object obj) {
            StudySetCreationActivity.v0(this.a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> photoPicker = registerForActivityResult(new ActivityResultContracts.PickMultipleVisualMedia(30), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.studyset.b0
        public final void onActivityResult(Object obj) {
            StudySetCreationActivity.u0(this.a, (List) obj);
        }
    });

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> singlePhotoPicker = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.studyset.m0
        public final void onActivityResult(Object obj) {
            StudySetCreationActivity.s1(this.a, (Uri) obj);
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> paywall = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.studyset.x0
        public final void onActivityResult(Object obj) {
            StudySetCreationActivity.t0(this.a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: compiled from: StudySetCreationActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$Companion;", "", "<init>", "()V", "EXTRA_PHOTO_SELECTION", "", "EXTRA_TUTOR_PHOTO", "photoSelectionIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "tutorPhotoIntent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent photoSelectionIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentPutExtra = new Intent(context, (Class<?>) StudySetCreationActivity.class).putExtra("source", "photos").putExtra("photoSelectionOnly", true);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        @NotNull
        public final Intent tutorPhotoIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentPutExtra = photoSelectionIntent(context).putExtra("tutorPhoto", true);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: StudySetCreationActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoHolder;", "<init>", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity;)V", "", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "value", "", "selected", "", "f", "(Ljava/util/List;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoHolder;", "getItemCount", "()I", "holder", "position", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoHolder;I)V", "e", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoHolder;)V", "i", "Ljava/util/List;", "items", "j", "Ljava/lang/String;", "selectedHandle", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class PhotoAdapter extends RecyclerView.Adapter<PhotoHolder> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public List<StudySetCreationMaterial> items = CollectionsKt.emptyList();

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        public String selectedHandle;

        public PhotoAdapter() {
        }

        public static final void c(StudySetCreationActivity studySetCreationActivity, StudySetCreationMaterial studySetCreationMaterial, View view) {
            StudySetCreationMaterial studySetCreationMaterial2 = studySetCreationActivity.editing;
            if (Intrinsics.areEqual(studySetCreationMaterial2 != null ? studySetCreationMaterial2.getHandle() : null, studySetCreationMaterial.getHandle())) {
                return;
            }
            studySetCreationActivity.H0(studySetCreationMaterial.getHandle());
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull PhotoHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            final StudySetCreationMaterial studySetCreationMaterial = this.items.get(position);
            Glide.with(holder.getUi().image).load(StudySetCreationActivity.this.n0().file$Solvely_v3_0_6_11_27_00_41_release(studySetCreationMaterial)).signature(new ObjectKey(Integer.valueOf(studySetCreationMaterial.getVersion()))).into(holder.getUi().image);
            holder.getUi().getRoot().setSelected(Intrinsics.areEqual(studySetCreationMaterial.getHandle(), StudySetCreationActivity.this.o0().getEditHandle()));
            holder.getUi().frame.getShapeDrawableBuilder().setStrokeColor(Intrinsics.areEqual(studySetCreationMaterial.getHandle(), StudySetCreationActivity.this.o0().getEditHandle()) ? StudySetCreationActivity.this.getColor(R.color.blue_primary) : 0).intoBackground();
            holder.getUi().getRoot().setContentDescription(StudySetCreationActivity.this.getString(R.string.ss_create_edit_photo) + " " + (position + 1));
            FrameLayout root = holder.getUi().getRoot();
            final StudySetCreationActivity studySetCreationActivity = StudySetCreationActivity.this;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.h1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudySetCreationActivity.PhotoAdapter.c(studySetCreationActivity, studySetCreationMaterial, view);
                }
            });
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public PhotoHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ItemStudySetPhotoBinding itemStudySetPhotoBindingInflate = ItemStudySetPhotoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemStudySetPhotoBindingInflate, "inflate(...)");
            return new PhotoHolder(itemStudySetPhotoBindingInflate);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(@NotNull PhotoHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            RequestManager requestManager = StudySetCreationActivity.this.imageRequests;
            if (requestManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageRequests");
                requestManager = null;
            }
            requestManager.clear(holder.getUi().image);
        }

        public final void f(@NotNull List<StudySetCreationMaterial> value, @Nullable String selected) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.areEqual(this.items, value) && Intrinsics.areEqual(this.selectedHandle, selected)) {
                return;
            }
            this.items = value;
            this.selectedHandle = selected;
            notifyDataSetChanged();
        }

        public int getItemCount() {
            return this.items.size();
        }
    }

    /* JADX INFO: compiled from: StudySetCreationActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationActivity$PhotoHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemStudySetPhotoBinding;", "ui", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemStudySetPhotoBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemStudySetPhotoBinding;", "a", "()Lcom/mathsolvenow/panda/databinding/ItemStudySetPhotoBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PhotoHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemStudySetPhotoBinding ui;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoHolder(@NotNull ItemStudySetPhotoBinding itemStudySetPhotoBinding) {
            super(itemStudySetPhotoBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemStudySetPhotoBinding, "ui");
            this.ui = itemStudySetPhotoBinding;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ItemStudySetPhotoBinding getUi() {
            return this.ui;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$initView$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, StudySetCreationViewModel.class, "selectPage", "selectPage$Solvely_v3_0_6_11_27_00_41_release(I)V", 0);
        }

        public final void a(int i) {
            ((StudySetCreationViewModel) ((CallableReference) this).receiver).selectPage$Solvely_v3_0_6_11_27_00_41_release(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$initView$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, StudySetCreationActivity.class, "previewPdf", "previewPdf(I)V", 0);
        }

        public final void a(int i) {
            ((StudySetCreationActivity) ((CallableReference) this).receiver).w0(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$initView$3, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<StudySetCreationViewModel.State, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, StudySetCreationActivity.class, "render", "render(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;)V", 0);
        }

        public final void a(StudySetCreationViewModel.State state) {
            Intrinsics.checkNotNullParameter(state, "p0");
            ((StudySetCreationActivity) ((CallableReference) this).receiver).x0(state);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((StudySetCreationViewModel.State) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A0(StudySetCreationActivity studySetCreationActivity, DialogInterface dialogInterface, int i) {
        studySetCreationActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void F0() {
        XXPermissions.with(this).permission(new String[]{"android.permission.CAMERA"}).request(new OnPermissionCallback() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$requestCamera$1
            public void onDenied(List<String> permissions, boolean doNotAskAgain) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                LinearLayout linearLayout = this.a.m0().cameraPermission;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "cameraPermission");
                linearLayout.setVisibility(0);
            }

            public void onGranted(List<String> permissions, boolean allGranted) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (allGranted) {
                    this.a.t1();
                }
            }
        });
    }

    public static /* synthetic */ void I0(StudySetCreationActivity studySetCreationActivity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        studySetCreationActivity.H0(str);
    }

    public static final void K0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.j0();
    }

    public static final void L0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.j0();
    }

    public static final void M0(StudySetCreationActivity studySetCreationActivity, View view) {
        if (studySetCreationActivity.o0().getBusy()) {
            return;
        }
        studySetCreationActivity.s0(true);
    }

    public static final void N0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.v1();
    }

    public static final void O0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.v1();
    }

    public static final void P0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.n0().upload$Solvely_v3_0_6_11_27_00_41_release();
    }

    public static final void Q0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.F0();
    }

    public static final void R0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.n0().toggleAllPages$Solvely_v3_0_6_11_27_00_41_release();
    }

    public static final void S0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.n0().continuePdf$Solvely_v3_0_6_11_27_00_41_release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void T0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.n0().cancelOperation$Solvely_v3_0_6_11_27_00_41_release();
        if (Intrinsics.areEqual(studySetCreationActivity.n0().getSource(), "photos")) {
            return;
        }
        studySetCreationActivity.finish();
    }

    public static final void U0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.n0().upload$Solvely_v3_0_6_11_27_00_41_release();
    }

    public static final void V0(StudySetCreationActivity studySetCreationActivity, View view) {
        if (studySetCreationActivity.n0().chooseAnother$Solvely_v3_0_6_11_27_00_41_release()) {
            studySetCreationActivity.s0(false);
        }
    }

    public static final void W0(StudySetCreationActivity studySetCreationActivity, View view) {
        StudySetCreationMaterial studySetCreationMaterial = (StudySetCreationMaterial) CollectionsKt.firstOrNull(studySetCreationActivity.o0().getMaterials());
        if (studySetCreationMaterial != null) {
            studySetCreationActivity.k0(studySetCreationMaterial);
        }
    }

    public static final void X0(StudySetCreationActivity studySetCreationActivity, View view) {
        StudySetCreationViewModel.create$Solvely_v3_0_6_11_27_00_41_release$default(studySetCreationActivity.n0(), false, false, 3, null);
    }

    public static final void Y0(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.n0().reconcile$Solvely_v3_0_6_11_27_00_41_release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Z0(StudySetCreationActivity studySetCreationActivity, View view) {
        StudySetActivity.Companion.start$default(StudySetActivity.INSTANCE, studySetCreationActivity, null, 2, null);
        studySetCreationActivity.finish();
    }

    public static final void a1(StudySetCreationActivity studySetCreationActivity, View view) {
        if (studySetCreationActivity.o0().getBusy()) {
            return;
        }
        studySetCreationActivity.g0();
    }

    public static final void b1(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.i0();
    }

    public static final void c1(StudySetCreationActivity studySetCreationActivity, View view) {
        I0(studySetCreationActivity, null, 1, null);
    }

    public static final void d1(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.i0();
    }

    public static final void e1(StudySetCreationActivity studySetCreationActivity, View view) {
        I0(studySetCreationActivity, null, 1, null);
    }

    public static final void f1(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.j0();
    }

    public static final void g1(StudySetCreationActivity studySetCreationActivity, View view) {
        if (!studySetCreationActivity.cropReady || studySetCreationActivity.savingPhoto || studySetCreationActivity.o0().getBusy()) {
            return;
        }
        GestureCropImageView cropImageView = studySetCreationActivity.m0().cropView.getCropImageView();
        cropImageView.postRotate(90.0f);
        cropImageView.setImageToWrapCropBounds();
    }

    public static final void h1(StudySetCreationActivity studySetCreationActivity, View view) {
        CameraManager cameraManager = studySetCreationActivity.camera;
        if (cameraManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
            cameraManager = null;
        }
        view.setSelected(cameraManager.toggleFlashlight());
    }

    public static final void i1(StudySetCreationActivity studySetCreationActivity, View view) {
        if (studySetCreationActivity.o0().getBusy() || studySetCreationActivity.capturing) {
            return;
        }
        studySetCreationActivity.s0(true);
    }

    public static final void j1(StudySetCreationActivity studySetCreationActivity, View view) {
        if (studySetCreationActivity.savingPhoto) {
            return;
        }
        studySetCreationActivity.n0().removeEditingPhoto$Solvely_v3_0_6_11_27_00_41_release();
    }

    public static final void k1(StudySetCreationActivity studySetCreationActivity, View view) {
        studySetCreationActivity.h0();
    }

    public static final WindowInsetsCompat n1(StudySetCreationActivity studySetCreationActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        FrameLayout frameLayout = studySetCreationActivity.m0().contentRoot;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "contentRoot");
        frameLayout.setPadding(insets.left, insets.top, insets.right, Math.max(insets.bottom, insets2.bottom));
        View view2 = studySetCreationActivity.m0().bottomSystemBar;
        Intrinsics.checkNotNullExpressionValue(view2, "bottomSystemBar");
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = insets.bottom;
        view2.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p0(StudySetCreationActivity studySetCreationActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (bundle.getBoolean("confirmed")) {
            studySetCreationActivity.n0().cancelOperation$Solvely_v3_0_6_11_27_00_41_release();
            studySetCreationActivity.finish();
        }
    }

    public static final void p1(StudySetCreationActivity studySetCreationActivity, String str, View view) {
        studySetCreationActivity.n0().togglePurpose$Solvely_v3_0_6_11_27_00_41_release(str);
    }

    public static final void q0(StudySetCreationActivity studySetCreationActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "result");
        boolean z = bundle.getBoolean("allowed");
        studySetCreationActivity.n0().getAnalytics().consentDecided(z);
        StudySetCreationViewModel studySetCreationViewModelN0 = studySetCreationActivity.n0();
        if (z) {
            StudySetCreationViewModel.create$Solvely_v3_0_6_11_27_00_41_release$default(studySetCreationViewModelN0, true, false, 2, null);
        } else {
            studySetCreationViewModelN0.declineConsent$Solvely_v3_0_6_11_27_00_41_release();
        }
    }

    public static final void s1(StudySetCreationActivity studySetCreationActivity, Uri uri) {
        if (uri != null) {
            StudySetCreationViewModel.accept$Solvely_v3_0_6_11_27_00_41_release$default(studySetCreationActivity.n0(), CollectionsKt.listOf(uri), true, null, 4, null);
        }
    }

    public static final void t0(StudySetCreationActivity studySetCreationActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        studySetCreationActivity.n0().purchaseReturned$Solvely_v3_0_6_11_27_00_41_release();
    }

    public static final void u0(StudySetCreationActivity studySetCreationActivity, List list) {
        Intrinsics.checkNotNullParameter(list, "uris");
        if (list.isEmpty()) {
            return;
        }
        StudySetCreationViewModel.accept$Solvely_v3_0_6_11_27_00_41_release$default(studySetCreationActivity.n0(), list, true, null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u1(StudySetCreationActivity studySetCreationActivity) {
        if (studySetCreationActivity.isFinishing() || studySetCreationActivity.isDestroyed()) {
            return;
        }
        CameraManager cameraManager = studySetCreationActivity.camera;
        if (cameraManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
            cameraManager = null;
        }
        cameraManager.startCamera();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v0(StudySetCreationActivity studySetCreationActivity, ActivityResult activityResult) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(activityResult, "result");
        studySetCreationActivity.launchedPicker = false;
        Intent data = activityResult.getData();
        if (activityResult.getResultCode() != -1 || data == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ClipData clipData = data.getClipData();
            if (clipData != null) {
                IntRange intRangeUntil = RangesKt.until(0, clipData.getItemCount());
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                IntIterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(clipData.getItemAt(it.nextInt()).getUri());
                }
            } else {
                listEmptyList = CollectionsKt.listOfNotNull(data.getData());
            }
        }
        List list = listEmptyList;
        if (!list.isEmpty()) {
            StudySetCreationViewModel.accept$Solvely_v3_0_6_11_27_00_41_release$default(studySetCreationActivity.n0(), list, false, null, 4, null);
        } else if (!Intrinsics.areEqual(studySetCreationActivity.n0().getSource(), "photos") && studySetCreationActivity.o0().getMaterials().isEmpty() && studySetCreationActivity.o0().getResources().isEmpty()) {
            studySetCreationActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void v1() {
        if (!o0().getReady() || this.capturing || o0().getBusy() || o0().getMaterials().size() >= n0().getMaxPhotos$Solvely_v3_0_6_11_27_00_41_release()) {
            return;
        }
        if (!XXPermissions.isGranted(this, new String[]{"android.permission.CAMERA"})) {
            F0();
            return;
        }
        this.capturing = true;
        File file = new File(getCacheDir(), "ep_camera");
        file.mkdirs();
        final File file2 = new File(file, "study-" + UUID.randomUUID() + ".jpg");
        CameraManager cameraManager = this.camera;
        if (cameraManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
            cameraManager = null;
        }
        cameraManager.takePhoto(file2, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.z0
            public final Object invoke(Object obj) {
                return StudySetCreationActivity.w1(this.a, file2, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.a1
            public final Object invoke(Object obj) {
                return StudySetCreationActivity.x1(this.a, file2, (Exception) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w1(StudySetCreationActivity studySetCreationActivity, File file, String str) {
        Intrinsics.checkNotNullParameter(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        studySetCreationActivity.capturing = false;
        if (!studySetCreationActivity.isFinishing() && !studySetCreationActivity.isDestroyed() && !studySetCreationActivity.n0().getCollectPhotosOnly()) {
            studySetCreationActivity.n0().getAnalytics().photoTaken();
        }
        if (studySetCreationActivity.isFinishing() || studySetCreationActivity.isDestroyed()) {
            file.delete();
        } else {
            studySetCreationActivity.n0().accept$Solvely_v3_0_6_11_27_00_41_release(CollectionsKt.listOf(FileProvider.getUriForFile(studySetCreationActivity, studySetCreationActivity.getPackageName() + ".epfiles", new File(str))), true, file);
        }
        return Unit.INSTANCE;
    }

    public static final Unit x1(StudySetCreationActivity studySetCreationActivity, File file, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "it");
        studySetCreationActivity.capturing = false;
        file.delete();
        ToastUtils.showShort(R.string.ss_create_error);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y0(StudySetCreationActivity studySetCreationActivity) {
        if (!studySetCreationActivity.launchedPicker && !studySetCreationActivity.isFinishing() && studySetCreationActivity.o0().getStage() == StudySetCreationViewModel.Stage.PICKING && studySetCreationActivity.o0().getResources().isEmpty() && studySetCreationActivity.o0().getMaterials().isEmpty()) {
            studySetCreationActivity.s0(false);
        }
    }

    public static final void z0(StudySetCreationActivity studySetCreationActivity, DialogInterface dialogInterface, int i) {
        StudySetCreationViewModel.restoreCreation$Solvely_v3_0_6_11_27_00_41_release$default(studySetCreationActivity.n0(), false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(StudySetCreationViewModel.State value) {
        Editable text = m0().name.getText();
        if (!Intrinsics.areEqual(text != null ? text.toString() : null, value.getName())) {
            m0().name.setText(value.getName());
        }
        m0().name.setEnabled(!value.getBusy());
        int i = 0;
        m0().startGenerating.setEnabled((!value.getReady() || value.getBusy() || StringsKt.isBlank(value.getName())) ? false : true);
        m0().startGenerating.setAlpha(m0().startGenerating.isEnabled() ? 1.0f : 0.5f);
        AppCompatTextView appCompatTextView = m0().createError;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "createError");
        appCompatTextView.setVisibility(value.getError() != null ? 0 : 8);
        AppCompatTextView appCompatTextView2 = m0().createError;
        String error = value.getError();
        appCompatTextView2.setText(error != null ? l0(error) : null);
        for (Object obj : this.purposeViews) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ItemStudySetPurposeBinding itemStudySetPurposeBinding = (ItemStudySetPurposeBinding) obj;
            boolean zContains = value.getPurposes().contains(StudySetCreationPolicy.INSTANCE.getPurposes().get(i));
            itemStudySetPurposeBinding.getRoot().getShapeDrawableBuilder().setSolidColor(getColor(zContains ? 2131099820 : 2131099816)).intoBackground();
            itemStudySetPurposeBinding.title.setTextColor(getColor(zContains ? R.color.blue_primary : 2131099844));
            itemStudySetPurposeBinding.getRoot().setSelected(zContains);
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0(StudySetCreationViewModel.State value) {
        final List<StudySetCreationMaterial> photoEdits = value.getPhotoEdits();
        LinearLayout linearLayout = m0().photoEditor;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "photoEditor");
        linearLayout.setVisibility(photoEdits != null ? 0 : 8);
        this.photoAdapter.f(photoEdits == null ? CollectionsKt.emptyList() : photoEdits, value.getEditHandle());
        m0().editDone.setEnabled((!this.cropReady || this.savingPhoto || value.getBusy()) ? false : true);
        m0().editCancel.setEnabled((this.savingPhoto || value.getBusy()) ? false : true);
        m0().deletePhoto.setEnabled((this.savingPhoto || value.getBusy()) ? false : true);
        m0().editDone.setAlpha(m0().editDone.isEnabled() ? 1.0f : 0.5f);
        LinearLayout linearLayout2 = m0().tutorCropHeader;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "tutorCropHeader");
        linearLayout2.setVisibility(n0().getTutorPhoto() ? 0 : 8);
        LinearLayout linearLayout3 = m0().tutorCropActions;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "tutorCropActions");
        linearLayout3.setVisibility(n0().getTutorPhoto() ? 0 : 8);
        FrameLayout frameLayout = m0().editInfo;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "editInfo");
        frameLayout.setVisibility(!n0().getTutorPhoto() ? 0 : 8);
        LinearLayout linearLayout4 = m0().editActions;
        Intrinsics.checkNotNullExpressionValue(linearLayout4, "editActions");
        linearLayout4.setVisibility(!n0().getTutorPhoto() ? 0 : 8);
        RecyclerView recyclerView = m0().photos;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "photos");
        recyclerView.setVisibility(n0().getTutorPhoto() ? 8 : 0);
        m0().tutorConfirm.setEnabled(m0().editDone.isEnabled());
        m0().tutorConfirm.setAlpha(m0().editDone.getAlpha());
        Object obj = null;
        if (n0().getTutorPhoto() && photoEdits != null) {
            CameraManager cameraManager = this.camera;
            if (cameraManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camera");
                cameraManager = null;
            }
            if (cameraManager.getFlashlight()) {
                CameraManager cameraManager2 = this.camera;
                if (cameraManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("camera");
                    cameraManager2 = null;
                }
                cameraManager2.toggleFlashlight();
                m0().tutorFlash.setSelected(false);
            }
        }
        if (photoEdits == null) {
            this.cropReady = false;
            this.editing = null;
            File file = this.editedFile;
            if (file != null) {
                file.delete();
            }
            this.editedFile = null;
            return;
        }
        for (Object obj2 : photoEdits) {
            if (Intrinsics.areEqual(((StudySetCreationMaterial) obj2).getHandle(), value.getEditHandle())) {
                obj = obj2;
                break;
            }
        }
        StudySetCreationMaterial studySetCreationMaterial = (StudySetCreationMaterial) obj;
        if (studySetCreationMaterial == null) {
            return;
        }
        m0().editPosition.setText((photoEdits.indexOf(studySetCreationMaterial) + 1) + "/" + photoEdits.size());
        RecyclerView recyclerView2 = m0().photos;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "photos");
        if (!recyclerView2.isLaidOut() || recyclerView2.isLayoutRequested()) {
            recyclerView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$renderPhotoEditor$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(@NotNull View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    int iMax = Math.max((int) (24 * this.a.getResources().getDisplayMetrics().density), (view.getWidth() - (photoEdits.size() * ((int) (56 * this.a.getResources().getDisplayMetrics().density)))) / 2);
                    view.setPadding(iMax, view.getPaddingTop(), iMax, view.getPaddingBottom());
                }
            });
        } else {
            int iMax = Math.max((int) (24 * getResources().getDisplayMetrics().density), (recyclerView2.getWidth() - (photoEdits.size() * ((int) (56 * getResources().getDisplayMetrics().density)))) / 2);
            recyclerView2.setPadding(iMax, recyclerView2.getPaddingTop(), iMax, recyclerView2.getPaddingBottom());
        }
        if (Intrinsics.areEqual(this.editing, studySetCreationMaterial)) {
            return;
        }
        this.cropReady = false;
        m0().editDone.setEnabled(false);
        m0().editDone.setAlpha(0.5f);
        m0().tutorConfirm.setEnabled(false);
        m0().tutorConfirm.setAlpha(0.5f);
        File file2 = this.editedFile;
        if (file2 != null) {
            file2.delete();
        }
        this.editing = studySetCreationMaterial;
        File file3 = new File(getCacheDir(), "ep_camera");
        file3.mkdirs();
        File file4 = new File(file3, "study-edit-" + UUID.randomUUID() + ".jpg");
        this.editedFile = file4;
        LinearLayout linearLayout5 = m0().photoEditor;
        Intrinsics.checkNotNullExpressionValue(linearLayout5, "photoEditor");
        linearLayout5.setVisibility(0);
        GestureCropImageView cropImageView = m0().cropView.getCropImageView();
        cropImageView.resetTargetAspectRatio();
        cropImageView.setScaleEnabled(true);
        cropImageView.setRotateEnabled(true);
        cropImageView.setImageUri(Uri.fromFile(n0().file$Solvely_v3_0_6_11_27_00_41_release(studySetCreationMaterial)), Uri.fromFile(file4));
        OverlayView overlayView = m0().cropView.getOverlayView();
        overlayView.setFreestyleCropMode(1);
        overlayView.setShowCropGrid(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D0(StudySetCreationViewModel.State value) {
        int color;
        boolean zIsDarkMode = AppearanceManager.INSTANCE.isDarkMode(this);
        boolean z = Intrinsics.areEqual(n0().getSource(), "photos") && n0().getPdf() == null;
        int color2 = RoundedDrawable.DEFAULT_BORDER_COLOR;
        if (z) {
            color = -16777216;
        } else {
            color = n0().getPdf() != null ? getColor(2131099817) : 0;
        }
        StudySetCreationViewModel.Stage stage = StudySetCreationViewModel.Stage.UPLOAD;
        boolean zContains = SetsKt.setOf(new StudySetCreationViewModel.Stage[]{stage, StudySetCreationViewModel.Stage.EDIT, StudySetCreationViewModel.Stage.UNKNOWN}).contains(value.getStage());
        m0().getRoot().setBackgroundColor(color);
        View view = m0().bottomSystemBar;
        if (value.getPhotoEdits() == null && (!z || zContains)) {
            if (value.getStage() == stage) {
                color2 = getColor(2131099818);
            } else {
                color2 = (zContains || n0().getPdf() != null) ? getColor(2131099817) : 0;
            }
        }
        view.setBackgroundColor(color2);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            androidx.activity.o.a(getWindow(), false);
            androidx.activity.p.a(getWindow(), false);
        }
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars((z || zIsDarkMode) ? false : true);
        insetsController.setAppearanceLightNavigationBars(value.getPhotoEdits() == null && (!z || zContains) && !zIsDarkMode);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void E0(final StudySetCreationViewModel.State value) {
        String str;
        String name;
        Object obj;
        Pair pair;
        String name2;
        if (Intrinsics.areEqual(n0().getSource(), "photos")) {
            str = "IMAGE";
        } else {
            StudySetCreationMaterial studySetCreationMaterial = (StudySetCreationMaterial) CollectionsKt.firstOrNull(value.getMaterials());
            if (studySetCreationMaterial == null || (name = studySetCreationMaterial.getName()) == null) {
                str = null;
            } else {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl((String) StudySetCreationPolicy.INSTANCE.fileType(name).getFirst());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                str = (String) obj;
            }
        }
        if (str != null) {
            switch (str) {
                case "PDF":
                    pair = TuplesKt.to(Integer.valueOf(R.string.ss_create_pdf_import), Integer.valueOf(R.drawable.ss_create_pdf));
                    break;
                case "PPT":
                    pair = TuplesKt.to(Integer.valueOf(R.string.ss_create_ppt_import), Integer.valueOf(R.drawable.ss_create_ppt));
                    break;
                case "WORD":
                    pair = TuplesKt.to(Integer.valueOf(R.string.ss_create_word_import), Integer.valueOf(R.drawable.ss_create_word));
                    break;
                case "IMAGE":
                    pair = TuplesKt.to(Integer.valueOf(R.string.ss_create_photo_import), Integer.valueOf(R.drawable.ss_create_images));
                    break;
                default:
                    pair = TuplesKt.to(Integer.valueOf(R.string.ss_create_file_import), Integer.valueOf(R.drawable.ss_create_file));
                    break;
            }
        } else {
            pair = TuplesKt.to(Integer.valueOf(R.string.ss_create_file_import), Integer.valueOf(R.drawable.ss_create_file));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        m0().importTitle.setText(iIntValue);
        m0().importIcon.setImageResource(iIntValue2);
        AppCompatTextView appCompatTextView = m0().importName;
        if (Intrinsics.areEqual(str, "IMAGE")) {
            name2 = getString(R.string.ss_create_photo_count, Integer.valueOf(value.getMaterials().size()));
        } else {
            StudySetCreationMaterial studySetCreationMaterial2 = (StudySetCreationMaterial) CollectionsKt.firstOrNull(value.getMaterials());
            name2 = studySetCreationMaterial2 != null ? studySetCreationMaterial2.getName() : null;
        }
        appCompatTextView.setText(name2);
        AppCompatTextView appCompatTextView2 = m0().uploadHint;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "uploadHint");
        appCompatTextView2.setVisibility(!Intrinsics.areEqual(str, "IMAGE") ? 0 : 8);
        ShapeFrameLayout shapeFrameLayout = m0().uploadTrack;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "uploadTrack");
        if (!shapeFrameLayout.isLaidOut() || shapeFrameLayout.isLayoutRequested()) {
            shapeFrameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$renderUpload$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(@NotNull View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    ShapeView shapeView = this.a.m0().uploadProgress;
                    Intrinsics.checkNotNullExpressionValue(shapeView, "uploadProgress");
                    ViewGroup.LayoutParams layoutParams = shapeView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.width = (int) (view.getWidth() * value.getProgress());
                    shapeView.setLayoutParams(layoutParams);
                }
            });
        } else {
            ShapeView shapeView = m0().uploadProgress;
            Intrinsics.checkNotNullExpressionValue(shapeView, "uploadProgress");
            ViewGroup.LayoutParams layoutParams = shapeView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = (int) (shapeFrameLayout.getWidth() * value.getProgress());
            shapeView.setLayoutParams(layoutParams);
        }
        m0().progressText.setText(((int) (value.getProgress() * 100)) + "%");
        AppCompatTextView appCompatTextView3 = m0().uploadError;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "uploadError");
        appCompatTextView3.setVisibility(value.getError() != null ? 0 : 8);
        AppCompatTextView appCompatTextView4 = m0().uploadError;
        String error = value.getError();
        appCompatTextView4.setText(error != null ? l0(error) : null);
        ShapeTextView shapeTextView = m0().uploadRetry;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "uploadRetry");
        shapeTextView.setVisibility(!value.getBusy() && value.getError() != null ? 0 : 8);
        AppCompatTextView appCompatTextView5 = m0().anotherFile;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView5, "anotherFile");
        appCompatTextView5.setVisibility((value.getBusy() || Intrinsics.areEqual(n0().getSource(), "photos")) ? false : true ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(List<? extends Uri> uris) {
        this.delivered = true;
        ClipData clipDataNewRawUri = ClipData.newRawUri("Photos", (Uri) CollectionsKt.first(uris));
        Iterator it = CollectionsKt.drop(uris, 1).iterator();
        while (it.hasNext()) {
            clipDataNewRawUri.addItem(new ClipData.Item((Uri) it.next()));
        }
        Intent intent = new Intent();
        intent.setData((Uri) CollectionsKt.first(uris));
        intent.setClipData(clipDataNewRawUri);
        intent.addFlags(1);
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
        finish();
    }

    public final void H0(final String nextHandle) {
        final StudySetCreationMaterial studySetCreationMaterial;
        if (this.savingPhoto || o0().getBusy() || !this.cropReady || (studySetCreationMaterial = this.editing) == null) {
            return;
        }
        this.savingPhoto = true;
        m0().editDone.setAlpha(0.5f);
        m0().tutorConfirm.setAlpha(0.5f);
        m0().cropView.getCropImageView().cropAndSaveImage(Bitmap.CompressFormat.JPEG, 90, new BitmapCropCallback() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$savePhotoEditor$1
            public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
                Intrinsics.checkNotNullParameter(resultUri, "resultUri");
                String path = resultUri.getPath();
                File file = path != null ? new File(path) : null;
                this.a.savingPhoto = false;
                if (file == null || this.a.isFinishing() || this.a.isDestroyed()) {
                    if (file != null) {
                        file.delete();
                    }
                } else {
                    this.a.m0().editDone.setAlpha(1.0f);
                    this.a.m0().tutorConfirm.setAlpha(1.0f);
                    this.a.editedFile = null;
                    this.a.n0().savePhotoEdit$Solvely_v3_0_6_11_27_00_41_release(studySetCreationMaterial, file, nextHandle);
                }
            }

            public void onCropFailure(Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
                this.a.savingPhoto = false;
                if (this.a.isFinishing() || this.a.isDestroyed()) {
                    return;
                }
                this.a.m0().editDone.setAlpha(1.0f);
                this.a.m0().tutorConfirm.setAlpha(1.0f);
                ToastUtils.showShort(R.string.ss_create_error);
            }
        });
    }

    public final void J0() {
        m0().cameraClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.K0(this.a, view);
            }
        });
        m0().pdfClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.L0(this.a, view);
            }
        });
        m0().addPhotos.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.M0(this.a, view);
            }
        });
        m0().shutter.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.N0(this.a, view);
            }
        });
        m0().tutorShutter.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.O0(this.a, view);
            }
        });
        m0().photoNext.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.P0(this.a, view);
            }
        });
        m0().allowCamera.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.Q0(this.a, view);
            }
        });
        m0().selectAll.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.R0(this.a, view);
            }
        });
        m0().pdfContinue.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.S0(this.a, view);
            }
        });
        m0().uploadCancel.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.T0(this.a, view);
            }
        });
        m0().uploadRetry.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.U0(this.a, view);
            }
        });
        m0().anotherFile.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.V0(this.a, view);
            }
        });
        m0().photoStack.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.W0(this.a, view);
            }
        });
        AppCompatEditText appCompatEditText = m0().name;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, RewardPlus.NAME);
        appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$setupActions$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                StudySetCreationViewModel studySetCreationViewModelN0 = this.a.n0();
                String string = s != null ? s.toString() : null;
                if (string == null) {
                    string = "";
                }
                studySetCreationViewModelN0.updateName$Solvely_v3_0_6_11_27_00_41_release(string);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        m0().startGenerating.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.X0(this.a, view);
            }
        });
        m0().checkAgain.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.Y0(this.a, view);
            }
        });
        m0().viewSets.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.Z0(this.a, view);
            }
        });
        m0().dim.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.a1(this.a, view);
            }
        });
        m0().editCancel.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.b1(this.a, view);
            }
        });
        m0().editDone.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.c1(this.a, view);
            }
        });
        m0().tutorRetake.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.d1(this.a, view);
            }
        });
        m0().tutorConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.e1(this.a, view);
            }
        });
        m0().tutorCropClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.f1(this.a, view);
            }
        });
        m0().tutorRotate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.g1(this.a, view);
            }
        });
        m0().tutorFlash.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.h1(this.a, view);
            }
        });
        ShapeImageView shapeImageView = m0().tutorFlash;
        Intrinsics.checkNotNullExpressionValue(shapeImageView, "tutorFlash");
        shapeImageView.setVisibility(n0().getTutorPhoto() ? 0 : 8);
        m0().tutorAlbum.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.i1(this.a, view);
            }
        });
        ShapeImageView shapeImageView2 = m0().tutorAlbum;
        Intrinsics.checkNotNullExpressionValue(shapeImageView2, "tutorAlbum");
        shapeImageView2.setVisibility(n0().getTutorPhoto() ? 0 : 8);
        AppCompatImageView appCompatImageView = m0().addPhotos;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "addPhotos");
        appCompatImageView.setVisibility(n0().getTutorPhoto() ? 8 : 0);
        q1();
        m0().deletePhoto.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.j1(this.a, view);
            }
        });
        m0().pdfPreviewClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetCreationActivity.k1(this.a, view);
            }
        });
    }

    public final void g0() {
        FrameLayout frameLayout = m0().pdfPreview;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "pdfPreview");
        if (frameLayout.getVisibility() == 0) {
            h0();
            return;
        }
        LinearLayout linearLayout = m0().photoEditor;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "photoEditor");
        if (linearLayout.getVisibility() == 0) {
            i0();
            return;
        }
        if (o0().getBusy()) {
            j0();
        } else if (o0().getStage() != StudySetCreationViewModel.Stage.EDIT || (n0().getPdf() == null && !Intrinsics.areEqual(n0().getSource(), "photos"))) {
            j0();
        } else {
            n0().backToMaterial$Solvely_v3_0_6_11_27_00_41_release();
        }
    }

    public final void h0() {
        Job job = this.largeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        FrameLayout frameLayout = m0().pdfPreview;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "pdfPreview");
        frameLayout.setVisibility(8);
        m0().pdfLargeImage.setImageDrawable((Drawable) null);
    }

    public final void i0() {
        if (this.savingPhoto) {
            return;
        }
        n0().cancelPhotoEditing$Solvely_v3_0_6_11_27_00_41_release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        if (!n0().getIdentity().validSession()) {
            finish();
            return;
        }
        StudySetCreationViewModel studySetCreationViewModelN0 = n0();
        String stringExtra = getIntent().getStringExtra("createEntrance");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("source");
        if (stringExtra2 == null) {
            stringExtra2 = "files";
        }
        boolean z = false;
        studySetCreationViewModelN0.initialize$Solvely_v3_0_6_11_27_00_41_release(stringExtra, stringExtra2, getIntent().getBooleanExtra("photoSelectionOnly", false), getIntent().getBooleanExtra("tutorPhoto", false));
        this.launchedPicker = savedInstanceState != null ? savedInstanceState.getBoolean("pickerLaunched") : false;
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, !AppearanceManager.INSTANCE.isDarkMode(this));
        this.imageRequests = Glide.with(this);
        PreviewView previewView = m0().previewView;
        Intrinsics.checkNotNullExpressionValue(previewView, "previewView");
        this.camera = new CameraManager(this, this, previewView);
        this.pdfAdapter = new StudySetPdfAdapter(LifecycleOwnerKt.getLifecycleScope(this), new AnonymousClass1(n0()), new AnonymousClass2(this));
        m0().pages.setLayoutManager(new GridLayoutManager(this, Math.max(2, (int) ((getResources().getDisplayMetrics().widthPixels / getResources().getDisplayMetrics().density) / 120))));
        RecyclerView recyclerView = m0().pages;
        StudySetPdfAdapter studySetPdfAdapter = this.pdfAdapter;
        if (studySetPdfAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pdfAdapter");
            studySetPdfAdapter = null;
        }
        recyclerView.setAdapter(studySetPdfAdapter);
        m0().photos.setLayoutManager(new LinearLayoutManager(this, 0, false));
        m0().photos.setAdapter(this.photoAdapter);
        l1();
        m1();
        J0();
        o1();
        n0().getState$Solvely_v3_0_6_11_27_00_41_release().observe(this, new StudySetCreationActivity$sam$androidx_lifecycle_Observer$0(new AnonymousClass3(this)));
        StudySetCreationViewModel studySetCreationViewModelN1 = n0();
        if (savedInstanceState != null && savedInstanceState.getBoolean("restoreCreationDraft")) {
            z = true;
        }
        studySetCreationViewModelN1.restoreCreation$Solvely_v3_0_6_11_27_00_41_release(z);
        getSupportFragmentManager().setFragmentResultListener("studySetLeave", this, new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.studyset.f1
            public final void onFragmentResult(String str, Bundle bundle) {
                StudySetCreationActivity.p0(this.a, str, bundle);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(StudySetAIConsentDialog.RESULT, this, new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.studyset.g1
            public final void onFragmentResult(String str, Bundle bundle) {
                StudySetCreationActivity.q0(this.a, str, bundle);
            }
        });
        if (savedInstanceState == null) {
            if (Intrinsics.areEqual(n0().getSource(), "photos")) {
                m0().previewView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.studyset.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.F0();
                    }
                });
            }
        } else if (Intrinsics.areEqual(n0().getSource(), "photos")) {
            m0().previewView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.studyset.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.t1();
                }
            });
        }
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity.initView.8
            {
                super(true);
            }

            public void handleOnBackPressed() {
                StudySetCreationActivity.this.g0();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        if (this.savingPhoto) {
            return;
        }
        if (o0().getPhotoEdits() == null || !o0().getBusy()) {
            if (n0().getTutorPhoto()) {
                finish();
                return;
            }
            boolean z = !o0().getMaterials().isEmpty() && Intrinsics.areEqual(n0().getSource(), "photos");
            if (!z && !o0().getBusy()) {
                finish();
                return;
            }
            ActionConfirmationSheet.Companion companion = ActionConfirmationSheet.INSTANCE;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            companion.show(supportFragmentManager, "studySetLeave", R.string.ss_create_leave_title, z ? R.string.ss_create_leave_photos : R.string.ss_create_leave_message, R.string.ss_create_continue, R.string.ss_create_leave, Intrinsics.areEqual(n0().getSource(), "photos"));
        }
    }

    public final void k0(StudySetCreationMaterial material) {
        if (o0().getBusy() || this.capturing || this.savingPhoto) {
            return;
        }
        n0().beginPhotoEditing$Solvely_v3_0_6_11_27_00_41_release(material.getHandle());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String l0(String error) {
        int i;
        switch (error) {
            case "FILE_TOO_LARGE":
                i = R.string.ss_create_file_limits;
                break;
            case "PDF_PASSWORD_REQUIRED":
                i = R.string.ss_create_pdf_password;
                break;
            case "UPLOAD_OR_PREVIEW_FAILED":
                i = R.string.ss_create_pdf_error;
                break;
            case "EXCEED_LIMIT":
                i = R.string.ss_create_limit;
                break;
            case "CREATION_STORAGE_UNAVAILABLE":
                i = R.string.ss_create_storage_error;
                break;
            case "UNSUPPORTED_TYPE":
                i = R.string.ss_create_unsupported;
                break;
            case "CREATION_UNKNOWN":
                i = R.string.ss_create_unknown;
                break;
            default:
                i = R.string.ss_create_error;
                break;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void l1() {
        m0().cropView.getCropImageView().setTransformImageListener(new TransformImageView.TransformImageListener() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$setupCropLoading$1
            public void onLoadComplete() {
                if (this.a.isFinishing() || this.a.isDestroyed()) {
                    return;
                }
                this.a.cropReady = true;
                this.a.m0().editDone.setEnabled(!this.a.o0().getBusy());
                this.a.m0().editDone.setAlpha(this.a.m0().editDone.isEnabled() ? 1.0f : 0.5f);
                this.a.m0().tutorConfirm.setEnabled((this.a.o0().getBusy() || this.a.savingPhoto) ? false : true);
                this.a.m0().tutorConfirm.setAlpha(this.a.m0().tutorConfirm.isEnabled() ? 1.0f : 0.5f);
            }

            public void onLoadFailure(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.cropReady = false;
                ToastUtils.showShort(R.string.ss_create_error);
            }

            public void onRotate(float currentAngle) {
            }

            public void onScale(float currentScale) {
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ActivityStudySetCreationBinding m0() {
        return (ActivityStudySetCreationBinding) getMViewBind();
    }

    public final void m1() {
        ViewCompat.setOnApplyWindowInsetsListener(m0().getRoot(), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.studyset.y0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return StudySetCreationActivity.n1(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(m0().getRoot());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final StudySetCreationViewModel n0() {
        return (StudySetCreationViewModel) getMViewModel();
    }

    public final StudySetCreationViewModel.State o0() {
        Object value = n0().getState$Solvely_v3_0_6_11_27_00_41_release().getValue();
        if (value != null) {
            return (StudySetCreationViewModel.State) value;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1() {
        String[] stringArray = getResources().getStringArray(R.array.ss_create_purposes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.drawable.ss_create_purpose_1), Integer.valueOf(R.drawable.ss_create_purpose_2), Integer.valueOf(R.drawable.ss_create_purpose_3), Integer.valueOf(R.drawable.ss_create_purpose_4), Integer.valueOf(R.drawable.ss_create_purpose_5), Integer.valueOf(R.drawable.ss_create_purpose_6)});
        int i = 0;
        for (Object obj : StudySetCreationPolicy.INSTANCE.getPurposes()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final String str = (String) obj;
            ItemStudySetPurposeBinding itemStudySetPurposeBindingInflate = ItemStudySetPurposeBinding.inflate(getLayoutInflater(), m0().purposes, false);
            Intrinsics.checkNotNullExpressionValue(itemStudySetPurposeBindingInflate, "inflate(...)");
            itemStudySetPurposeBindingInflate.title.setText(stringArray[i]);
            itemStudySetPurposeBindingInflate.icon.setImageResource(((Number) listListOf.get(i)).intValue());
            itemStudySetPurposeBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudySetCreationActivity.p1(this.a, str, view);
                }
            });
            m0().purposes.addView(itemStudySetPurposeBindingInflate.getRoot());
            this.purposeViews.add(itemStudySetPurposeBindingInflate);
            i = i2;
        }
    }

    public void onDestroy() {
        File file;
        Job job = this.largeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        StudySetPdfAdapter studySetPdfAdapter = this.pdfAdapter;
        if (studySetPdfAdapter != null) {
            if (studySetPdfAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pdfAdapter");
                studySetPdfAdapter = null;
            }
            studySetPdfAdapter.clear();
        }
        m0().pages.setAdapter((RecyclerView.Adapter) null);
        m0().photos.setAdapter((RecyclerView.Adapter) null);
        if (!this.savingPhoto && (file = this.editedFile) != null) {
            file.delete();
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (n0().getIdentity().validSession()) {
            return;
        }
        finish();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("pickerLaunched", this.launchedPicker);
        outState.putBoolean("restoreCreationDraft", !o0().getResources().isEmpty());
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
    }

    public final void q1() {
        AppCompatImageView appCompatImageView = m0().shutter;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "shutter");
        appCompatImageView.setVisibility(!n0().getTutorPhoto() ? 0 : 8);
        FrameLayout frameLayout = m0().tutorShutter;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "tutorShutter");
        frameLayout.setVisibility(n0().getTutorPhoto() ? 0 : 8);
        if (n0().getTutorPhoto()) {
            float f = getResources().getDisplayMetrics().density;
            FrameLayout frameLayout2 = m0().cameraHeader;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "cameraHeader");
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = (int) (48 * f);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout frameLayout3 = m0().cameraActions;
            Intrinsics.checkNotNullExpressionValue(frameLayout3, "cameraActions");
            ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.height = (int) (143 * f);
            frameLayout3.setLayoutParams(layoutParams2);
            AppCompatImageView appCompatImageView2 = m0().cameraClose;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "cameraClose");
            ViewGroup.LayoutParams layoutParams3 = appCompatImageView2.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            int i = (int) (32 * f);
            layoutParams4.width = i;
            layoutParams4.height = i;
            layoutParams4.setMarginStart((int) (20 * f));
            layoutParams4.topMargin = (int) (12 * f);
            appCompatImageView2.setLayoutParams(layoutParams4);
            int i2 = (int) (4 * f);
            m0().cameraClose.setPadding(i2, i2, i2, i2);
            ConstraintLayout constraintLayout = m0().cameraGrid;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "cameraGrid");
            Iterator it = ViewGroupKt.getChildren(constraintLayout).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setAlpha(0.72f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(long id) {
        this.delivered = true;
        startActivity(new Intent((Context) this, (Class<?>) StudySetActivity.class).putExtra("deckId", String.valueOf(id)).putExtra("createdEntrance", n0().getEntrance()));
        setResult(-1);
        finish();
    }

    public final void r1() {
        if (getSupportFragmentManager().isStateSaved()) {
            return;
        }
        new StudySetAIConsentDialog().showNow(getSupportFragmentManager(), StudySetAIConsentDialog.TAG);
        n0().getAnalytics().consentShown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(boolean images) {
        Object obj;
        if (o0().getBusy()) {
            return;
        }
        int maxPhotos$Solvely_v3_0_6_11_27_00_41_release = n0().getMaxPhotos$Solvely_v3_0_6_11_27_00_41_release() - o0().getMaterials().size();
        if (images && maxPhotos$Solvely_v3_0_6_11_27_00_41_release <= 0) {
            ToastUtils.showShort(R.string.ss_create_photo_limit);
            return;
        }
        if (images) {
            try {
                PickVisualMediaRequest.Builder mediaType = new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE);
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("StudySet 图库返回");
                if (maxPhotos$Solvely_v3_0_6_11_27_00_41_release == 1) {
                    this.singlePhotoPicker.launch(mediaType.build());
                } else {
                    this.photoPicker.launch(mediaType.setMaxItems(maxPhotos$Solvely_v3_0_6_11_27_00_41_release).build());
                }
                return;
            } catch (Exception unused) {
                AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                ToastUtils.showShort(R.string.ss_create_error);
                return;
            }
        }
        if (Intrinsics.areEqual(n0().getSource(), "drive")) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(getPackageManager().getPackageInfo("com.google.android.apps.docs", 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                ToastUtils.showShort(R.string.ss_create_drive_unavailable);
                finish();
                return;
            }
        }
        this.launchedPicker = true;
        AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("StudySet 选择返回");
        try {
            ActivityResultLauncher<Intent> activityResultLauncher = this.picker;
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            intent.addFlags(1);
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/octet-stream", "application/zip"});
            activityResultLauncher.launch(intent);
        } catch (Exception unused2) {
            this.launchedPicker = false;
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
            ToastUtils.showShort(R.string.ss_create_error);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        boolean zIsGranted = XXPermissions.isGranted(this, new String[]{"android.permission.CAMERA"});
        LinearLayout linearLayout = m0().cameraPermission;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "cameraPermission");
        linearLayout.setVisibility(!zIsGranted ? 0 : 8);
        if (zIsGranted) {
            m0().previewView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.studyset.b1
                @Override // java.lang.Runnable
                public final void run() {
                    StudySetCreationActivity.u1(this.a);
                }
            });
        }
    }

    public final void w0(int index) {
        StudySetPdfDocument pdf = n0().getPdf();
        if (pdf == null) {
            return;
        }
        FrameLayout frameLayout = m0().pdfPreview;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "pdfPreview");
        frameLayout.setVisibility(0);
        Job job = this.largeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.largeJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationActivity$previewPdf$1(pdf, index, this, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x0(StudySetCreationViewModel.State value) {
        boolean z;
        if (!n0().getIdentity().validSession()) {
            finish();
            return;
        }
        if (!value.getSelectedPhotos().isEmpty() && !this.delivered) {
            G0(value.getSelectedPhotos());
            return;
        }
        StudySetCreationViewModel.Stage stage = value.getStage();
        LinearLayout linearLayout = m0().cameraLayer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "cameraLayer");
        linearLayout.setVisibility(Intrinsics.areEqual(n0().getSource(), "photos") ? 0 : 8);
        LinearLayout linearLayout2 = m0().pdfLayer;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "pdfLayer");
        linearLayout2.setVisibility(n0().getPdf() != null ? 0 : 8);
        ShapeLinearLayout shapeLinearLayout = m0().uploadSheet;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "uploadSheet");
        shapeLinearLayout.setVisibility(stage == StudySetCreationViewModel.Stage.UPLOAD ? 0 : 8);
        ShapeLinearLayout shapeLinearLayout2 = m0().editSheet;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "editSheet");
        shapeLinearLayout2.setVisibility(stage == StudySetCreationViewModel.Stage.EDIT ? 0 : 8);
        ShapeLinearLayout shapeLinearLayout3 = m0().unknownSheet;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout3, "unknownSheet");
        shapeLinearLayout3.setVisibility(stage == StudySetCreationViewModel.Stage.UNKNOWN ? 0 : 8);
        View view = m0().dim;
        Intrinsics.checkNotNullExpressionValue(view, "dim");
        ShapeLinearLayout shapeLinearLayout4 = m0().uploadSheet;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout4, "uploadSheet");
        if (shapeLinearLayout4.getVisibility() == 0) {
            z = true;
        } else {
            ShapeLinearLayout shapeLinearLayout5 = m0().editSheet;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout5, "editSheet");
            if (shapeLinearLayout5.getVisibility() == 0) {
                z = true;
            } else {
                ShapeLinearLayout shapeLinearLayout6 = m0().unknownSheet;
                Intrinsics.checkNotNullExpressionValue(shapeLinearLayout6, "unknownSheet");
                if (shapeLinearLayout6.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        view.setVisibility(z ? 0 : 8);
        ShapeTextView shapeTextView = m0().photoNext;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "photoNext");
        shapeTextView.setVisibility(!n0().getTutorPhoto() && !value.getMaterials().isEmpty() ? 0 : 8);
        m0().photoNext.setEnabled((!value.getReady() || value.getMaterials().isEmpty() || value.getBusy() || this.capturing) ? false : true);
        m0().addPhotos.setEnabled(value.getReady() && !value.getBusy());
        LinearLayout linearLayout3 = m0().photoStack;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "photoStack");
        linearLayout3.setVisibility(!n0().getTutorPhoto() && !value.getMaterials().isEmpty() ? 0 : 8);
        m0().photoCount.setText(String.valueOf(value.getMaterials().size()));
        StudySetCreationMaterial studySetCreationMaterial = (StudySetCreationMaterial) CollectionsKt.firstOrNull(value.getMaterials());
        if (studySetCreationMaterial != null) {
            Glide.with(this).load(n0().file$Solvely_v3_0_6_11_27_00_41_release(studySetCreationMaterial)).signature(new ObjectKey(Integer.valueOf(studySetCreationMaterial.getVersion()))).into(m0().stackImage);
        }
        m0().photoNext.setAlpha(m0().photoNext.isEnabled() ? 1.0f : 0.5f);
        m0().shutter.setAlpha((value.getMaterials().size() >= n0().getMaxPhotos$Solvely_v3_0_6_11_27_00_41_release() || value.getBusy() || this.capturing) ? 0.4f : 1.0f);
        m0().tutorShutter.setAlpha(m0().shutter.getAlpha());
        C0(value);
        D0(value);
        StudySetPdfAdapter studySetPdfAdapter = this.pdfAdapter;
        if (studySetPdfAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pdfAdapter");
            studySetPdfAdapter = null;
        }
        studySetPdfAdapter.submit(n0().getPdf(), value.getPages());
        m0().selectedCount.setText(getString(R.string.ss_create_selected, Integer.valueOf(value.getPages().size())));
        m0().selectAll.setText(value.getPages().size() == Math.min(value.getPageCount(), 50) ? R.string.ss_create_deselect_all : R.string.ss_create_select_all);
        m0().pdfContinue.setEnabled(!value.getPages().isEmpty());
        m0().pdfContinue.setAlpha(value.getPages().isEmpty() ? 0.5f : 1.0f);
        AppCompatTextView appCompatTextView = m0().pdfLimit;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "pdfLimit");
        appCompatTextView.setVisibility(value.getPageCount() > 50 ? 0 : 8);
        E0(value);
        B0(value);
        if (value.getPaywall()) {
            n0().paywallOpened$Solvely_v3_0_6_11_27_00_41_release();
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (ActivityResultLauncher) this.paywall, (Context) this, "study_set_create", false, 8, (Object) null);
        }
        if (value.getConsent() && getSupportFragmentManager().findFragmentByTag(StudySetAIConsentDialog.TAG) == null) {
            r1();
        }
        if (value.getError() != null && !Intrinsics.areEqual(value.getError(), this.lastError)) {
            ShapeLinearLayout shapeLinearLayout7 = m0().uploadSheet;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout7, "uploadSheet");
            if (shapeLinearLayout7.getVisibility() != 0) {
                ShapeLinearLayout shapeLinearLayout8 = m0().editSheet;
                Intrinsics.checkNotNullExpressionValue(shapeLinearLayout8, "editSheet");
                if (shapeLinearLayout8.getVisibility() != 0) {
                    ShapeLinearLayout shapeLinearLayout9 = m0().unknownSheet;
                    Intrinsics.checkNotNullExpressionValue(shapeLinearLayout9, "unknownSheet");
                    if (shapeLinearLayout9.getVisibility() != 0) {
                        ToastUtils.showShort(l0(value.getError()), new Object[0]);
                    }
                }
            }
        }
        if (value.getReady() && stage == StudySetCreationViewModel.Stage.PICKING && value.getMaterials().isEmpty() && value.getResources().isEmpty() && !this.launchedPicker && !value.getBusy()) {
            m0().getRoot().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.studyset.c1
                @Override // java.lang.Runnable
                public final void run() {
                    StudySetCreationActivity.y0(this.a);
                }
            });
        }
        if (Intrinsics.areEqual(value.getError(), "CREATION_STORAGE_UNAVAILABLE") && !Intrinsics.areEqual(this.lastError, value.getError())) {
            new AlertDialog.Builder(this).setMessage(R.string.ss_create_storage_error).setPositiveButton(R.string.try_again, new DialogInterface.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.d1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    StudySetCreationActivity.z0(this.a, dialogInterface, i);
                }
            }).setNegativeButton(R.string.ss_create_cancel, new DialogInterface.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.e1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    StudySetCreationActivity.A0(this.a, dialogInterface, i);
                }
            }).show();
        }
        this.lastError = value.getError();
        if (value.getDeckId() == null || this.delivered) {
            return;
        }
        r0(value.getDeckId().longValue());
    }
}
