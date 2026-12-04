package com.mathsolvenow.panda.ui.studyset;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0004\u0095\u0001\u0096\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J+\u0010\u0011\u001a\u00020\b2\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J3\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010!\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001f\u0010 J1\u0010*\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&H\u0000¢\u0006\u0004\b(\u0010)J\u000f\u0010,\u001a\u00020\bH\u0000¢\u0006\u0004\b+\u0010\u0003J\u0017\u00101\u001a\u00020&2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b/\u00100J\u0017\u00105\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0016H\u0000¢\u0006\u0004\b3\u00104J+\u0010:\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u00106\u001a\u00020&2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b8\u00109J\u000f\u0010<\u001a\u00020\bH\u0000¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010>\u001a\u00020\bH\u0000¢\u0006\u0004\b=\u0010\u0003J\u0017\u0010C\u001a\u00020\b2\u0006\u0010@\u001a\u00020?H\u0000¢\u0006\u0004\bA\u0010BJ\u000f\u0010E\u001a\u00020\bH\u0000¢\u0006\u0004\bD\u0010\u0003J\u000f\u0010G\u001a\u00020\bH\u0000¢\u0006\u0004\bF\u0010\u0003J\u0017\u0010J\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u0016H\u0000¢\u0006\u0004\bI\u00104J\u0017\u0010L\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u0016H\u0000¢\u0006\u0004\bK\u00104J#\u0010P\u001a\u00020\b2\b\b\u0002\u0010M\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006H\u0000¢\u0006\u0004\bN\u0010OJ\u000f\u0010R\u001a\u00020\bH\u0000¢\u0006\u0004\bQ\u0010\u0003J\u000f\u0010T\u001a\u00020\bH\u0000¢\u0006\u0004\bS\u0010\u0003J\u000f\u0010V\u001a\u00020\bH\u0000¢\u0006\u0004\bU\u0010\u0003J\u000f\u0010X\u001a\u00020\bH\u0000¢\u0006\u0004\bW\u0010\u0003J\u000f\u0010[\u001a\u00020\u0006H\u0000¢\u0006\u0004\bY\u0010ZJ\u000f\u0010]\u001a\u00020\bH\u0000¢\u0006\u0004\b\\\u0010\u0003J\u000f\u0010_\u001a\u00020\bH\u0000¢\u0006\u0004\b^\u0010\u0003J\u000f\u0010`\u001a\u00020\bH\u0014¢\u0006\u0004\b`\u0010\u0003R(\u0010d\u001a\u0010\u0012\f\u0012\n c*\u0004\u0018\u00010b0b0a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010i\u001a\u00020h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR$\u0010m\u001a\u00020\u00162\u0006\u0010H\u001a\u00020\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR$\u0010q\u001a\u00020\u00162\u0006\u0010H\u001a\u00020\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bq\u0010n\u001a\u0004\br\u0010pR\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010sR$\u0010\u001a\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001a\u0010s\u001a\u0004\bt\u0010ZR\"\u0010v\u001a\u00020u8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R)\u0010}\u001a\u0004\u0018\u00010|2\b\u0010H\u001a\u0004\u0018\u00010|8\u0000@BX\u0080\u000e¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0081\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010sR\u0018\u0010\u0082\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010sR\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0085\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u008f\u0001\u001a\u00020b8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0091\u0001\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010ZR\u0017\u0010\u0094\u0001\u001a\u00020?8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0097\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "input", "", "unknown", "", "h", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;Z)V", "f", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "resumedAfterPurchase", "rememberedHere", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Exception;ZZ)V", "e", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "i", "", "selectedEntrance", "selectedSource", "collectPhotosOnly", "tutorPhoto", "initialize$Solvely_v3_0_6_11_27_00_41_release", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "initialize", "restoreDraft", "restoreCreation$Solvely_v3_0_6_11_27_00_41_release", "(Z)V", "restoreCreation", "", "Landroid/net/Uri;", "uris", "images", "Ljava/io/File;", "capturedFile", "accept$Solvely_v3_0_6_11_27_00_41_release", "(Ljava/util/List;ZLjava/io/File;)V", "accept", "upload$Solvely_v3_0_6_11_27_00_41_release", "upload", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "material", "file$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;)Ljava/io/File;", "file", "handle", "beginPhotoEditing$Solvely_v3_0_6_11_27_00_41_release", "(Ljava/lang/String;)V", "beginPhotoEditing", "edited", "nextHandle", "savePhotoEdit$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;Ljava/io/File;Ljava/lang/String;)V", "savePhotoEdit", "removeEditingPhoto$Solvely_v3_0_6_11_27_00_41_release", "removeEditingPhoto", "cancelPhotoEditing$Solvely_v3_0_6_11_27_00_41_release", "cancelPhotoEditing", "", "index", "selectPage$Solvely_v3_0_6_11_27_00_41_release", "(I)V", "selectPage", "toggleAllPages$Solvely_v3_0_6_11_27_00_41_release", "toggleAllPages", "continuePdf$Solvely_v3_0_6_11_27_00_41_release", "continuePdf", "value", "updateName$Solvely_v3_0_6_11_27_00_41_release", "updateName", "togglePurpose$Solvely_v3_0_6_11_27_00_41_release", "togglePurpose", "allowConsent", "create$Solvely_v3_0_6_11_27_00_41_release", "(ZZ)V", "create", "paywallOpened$Solvely_v3_0_6_11_27_00_41_release", "paywallOpened", "purchaseReturned$Solvely_v3_0_6_11_27_00_41_release", "purchaseReturned", "reconcile$Solvely_v3_0_6_11_27_00_41_release", "reconcile", "cancelOperation$Solvely_v3_0_6_11_27_00_41_release", "cancelOperation", "chooseAnother$Solvely_v3_0_6_11_27_00_41_release", "()Z", "chooseAnother", "backToMaterial$Solvely_v3_0_6_11_27_00_41_release", "backToMaterial", "declineConsent$Solvely_v3_0_6_11_27_00_41_release", "declineConsent", "onCleared", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;", "kotlin.jvm.PlatformType", "state", "Landroidx/lifecycle/MutableLiveData;", "getState$Solvely_v3_0_6_11_27_00_41_release", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "identity", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "getIdentity$Solvely_v3_0_6_11_27_00_41_release", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "entrance", "Ljava/lang/String;", "getEntrance$Solvely_v3_0_6_11_27_00_41_release", "()Ljava/lang/String;", "source", "getSource$Solvely_v3_0_6_11_27_00_41_release", "Z", "getTutorPhoto$Solvely_v3_0_6_11_27_00_41_release", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAnalytics;", "analytics", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAnalytics;", "getAnalytics$Solvely_v3_0_6_11_27_00_41_release", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAnalytics;", "setAnalytics$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAnalytics;)V", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;", "pdf", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;", "getPdf$Solvely_v3_0_6_11_27_00_41_release", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;", "initialized", "storageReady", "Lkotlinx/coroutines/Job;", "storageJob", "Lkotlinx/coroutines/Job;", "operation", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationStore;", "store", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationStore;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository;", "repository", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository;", "c", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;", "current", "getCollectsPhotosOnly$Solvely_v3_0_6_11_27_00_41_release", "collectsPhotosOnly", "getMaxPhotos$Solvely_v3_0_6_11_27_00_41_release", "()I", "maxPhotos", "Stage", "State", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetCreationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1#2:366\n295#3,2:367\n2746#3,3:369\n1761#3,3:372\n360#3,7:375\n785#3:382\n796#3:383\n1878#3,2:384\n797#3,2:386\n1880#3:388\n799#3:389\n1740#3,3:390\n1563#3:393\n1634#3,3:394\n*S KotlinDebug\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel\n*L\n96#1:367,2\n173#1:369,3\n179#1:372,3\n201#1:375,7\n203#1:382\n203#1:383\n203#1:384,2\n203#1:386,2\n203#1:388\n203#1:389\n265#1:390,3\n355#1:393\n355#1:394,3\n*E\n"})
public final class StudySetCreationViewModel extends BaseViewModel {

    @NotNull
    private StudySetCreationAnalytics analytics;
    private boolean collectPhotosOnly;

    @NotNull
    private String entrance;

    @NotNull
    private final StudySetViewModel identity;
    private boolean initialized;

    @Nullable
    private Job operation;

    @Nullable
    private StudySetPdfDocument pdf;

    @NotNull
    private final StudySetCreationRepository repository;

    @NotNull
    private String source;

    @NotNull
    private final MutableLiveData<State> state = new MutableLiveData<>(new State(null, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 131071, null));

    @Nullable
    private Job storageJob;
    private boolean storageReady;
    private StudySetCreationStore store;
    private boolean tutorPhoto;

    /* JADX INFO: compiled from: StudySetCreationViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$Stage;", "", "<init>", "(Ljava/lang/String;I)V", "PICKING", "CAMERA", "UPLOAD", "PDF", "EDIT", "UNKNOWN", "DONE", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Stage {
        PICKING,
        CAMERA,
        UPLOAD,
        PDF,
        EDIT,
        UNKNOWN,
        DONE;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<Stage> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: StudySetCreationViewModel.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bL\b\u0080\b\u0018\u00002\u00020\u0001BÝ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\bHÆ\u0003¢\u0006\u0004\b*\u0010&J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003¢\u0006\u0004\b+\u0010&J\u0010\u0010,\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b.\u0010\"J\u0012\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b/\u0010)J\u0010\u00100\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b0\u0010\"J\u0010\u00101\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b1\u0010\"J\u0012\u00102\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b4\u0010&J\u0012\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b5\u0010)J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\bHÆ\u0003¢\u0006\u0004\b6\u0010&Jæ\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\bHÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b9\u0010)J\u0010\u0010:\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b:\u0010-J\u001a\u0010<\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010$R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010&R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\bJ\u0010H\u001a\u0004\bK\u0010&R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010)R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bP\u0010&R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b8\u0006¢\u0006\f\n\u0004\bQ\u0010H\u001a\u0004\bR\u0010&R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010-R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bV\u0010B\u001a\u0004\bW\u0010\"R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bX\u0010M\u001a\u0004\bY\u0010)R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bZ\u0010B\u001a\u0004\b[\u0010\"R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\\\u0010B\u001a\u0004\b]\u0010\"R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u00103R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\ba\u0010H\u001a\u0004\bb\u0010&R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bc\u0010M\u001a\u0004\bd\u0010)R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\b8\u0006¢\u0006\f\n\u0004\be\u0010H\u001a\u0004\bf\u0010&¨\u0006g"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;", "", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$Stage;", "stage", "", "busy", "", "progress", "", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "materials", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationResource;", "resources", "", RewardPlus.NAME, "purposes", "", "pages", "pageCount", "ready", "error", "consent", "paywall", "", "deckId", "photoEdits", "editHandle", "Landroid/net/Uri;", "selectedPhotos", "<init>", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$Stage;ZFLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IZLjava/lang/String;ZZLjava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$Stage;", "component2", "()Z", "component3", "()F", "component4", "()Ljava/util/List;", "component5", "component6", "()Ljava/lang/String;", "component7", "component8", "component9", "()I", "component10", "component11", "component12", "component13", "component14", "()Ljava/lang/Long;", "component15", "component16", "component17", "copy", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$Stage;ZFLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IZLjava/lang/String;ZZLjava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$State;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$Stage;", "getStage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getBusy", "c", "F", "getProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "getMaterials", "e", "getResources", "f", "Ljava/lang/String;", "getName", "g", "getPurposes", "h", "getPages", "i", "I", "getPageCount", "j", "getReady", CampaignEx.JSON_KEY_AD_K, "getError", "l", "getConsent", "m", "getPaywall", "n", "Ljava/lang/Long;", "getDeckId", "o", "getPhotoEdits", TtmlNode.TAG_P, "getEditHandle", CampaignEx.JSON_KEY_AD_Q, "getSelectedPhotos", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Stage stage;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean busy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final float progress;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<StudySetCreationMaterial> materials;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<StudySetCreationResource> resources;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> purposes;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> pages;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final int pageCount;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final boolean ready;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final String error;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean consent;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean paywall;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long deckId;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        @Nullable
        public final List<StudySetCreationMaterial> photoEdits;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        @Nullable
        public final String editHandle;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Uri> selectedPhotos;

        public State() {
            this(null, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 131071, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, Stage stage, boolean z, float f, List list, List list2, String str, List list3, List list4, int i, boolean z2, String str2, boolean z3, boolean z4, Long l, List list5, String str3, List list6, int i2, Object obj) {
            return state.copy((i2 & 1) != 0 ? state.stage : stage, (i2 & 2) != 0 ? state.busy : z, (i2 & 4) != 0 ? state.progress : f, (i2 & 8) != 0 ? state.materials : list, (i2 & 16) != 0 ? state.resources : list2, (i2 & 32) != 0 ? state.name : str, (i2 & 64) != 0 ? state.purposes : list3, (i2 & 128) != 0 ? state.pages : list4, (i2 & 256) != 0 ? state.pageCount : i, (i2 & 512) != 0 ? state.ready : z2, (i2 & 1024) != 0 ? state.error : str2, (i2 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? state.consent : z3, (i2 & 4096) != 0 ? state.paywall : z4, (i2 & 8192) != 0 ? state.deckId : l, (i2 & 16384) != 0 ? state.photoEdits : list5, (i2 & 32768) != 0 ? state.editHandle : str3, (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? state.selectedPhotos : list6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Stage getStage() {
            return this.stage;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getReady() {
            return this.ready;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getConsent() {
            return this.consent;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getPaywall() {
            return this.paywall;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Long getDeckId() {
            return this.deckId;
        }

        @Nullable
        public final List<StudySetCreationMaterial> component15() {
            return this.photoEdits;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getEditHandle() {
            return this.editHandle;
        }

        @NotNull
        public final List<Uri> component17() {
            return this.selectedPhotos;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getBusy() {
            return this.busy;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getProgress() {
            return this.progress;
        }

        @NotNull
        public final List<StudySetCreationMaterial> component4() {
            return this.materials;
        }

        @NotNull
        public final List<StudySetCreationResource> component5() {
            return this.resources;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final List<String> component7() {
            return this.purposes;
        }

        @NotNull
        public final List<Integer> component8() {
            return this.pages;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getPageCount() {
            return this.pageCount;
        }

        @NotNull
        public final State copy(@NotNull Stage stage, boolean busy, float progress, @NotNull List<StudySetCreationMaterial> materials, @NotNull List<StudySetCreationResource> resources, @NotNull String name, @NotNull List<String> purposes, @NotNull List<Integer> pages, int pageCount, boolean ready, @Nullable String error, boolean consent, boolean paywall, @Nullable Long deckId, @Nullable List<StudySetCreationMaterial> photoEdits, @Nullable String editHandle, @NotNull List<? extends Uri> selectedPhotos) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(materials, "materials");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
            Intrinsics.checkNotNullParameter(purposes, "purposes");
            Intrinsics.checkNotNullParameter(pages, "pages");
            Intrinsics.checkNotNullParameter(selectedPhotos, "selectedPhotos");
            return new State(stage, busy, progress, materials, resources, name, purposes, pages, pageCount, ready, error, consent, paywall, deckId, photoEdits, editHandle, selectedPhotos);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.stage == state.stage && this.busy == state.busy && Float.compare(this.progress, state.progress) == 0 && Intrinsics.areEqual(this.materials, state.materials) && Intrinsics.areEqual(this.resources, state.resources) && Intrinsics.areEqual(this.name, state.name) && Intrinsics.areEqual(this.purposes, state.purposes) && Intrinsics.areEqual(this.pages, state.pages) && this.pageCount == state.pageCount && this.ready == state.ready && Intrinsics.areEqual(this.error, state.error) && this.consent == state.consent && this.paywall == state.paywall && Intrinsics.areEqual(this.deckId, state.deckId) && Intrinsics.areEqual(this.photoEdits, state.photoEdits) && Intrinsics.areEqual(this.editHandle, state.editHandle) && Intrinsics.areEqual(this.selectedPhotos, state.selectedPhotos);
        }

        public final boolean getBusy() {
            return this.busy;
        }

        public final boolean getConsent() {
            return this.consent;
        }

        @Nullable
        public final Long getDeckId() {
            return this.deckId;
        }

        @Nullable
        public final String getEditHandle() {
            return this.editHandle;
        }

        @Nullable
        public final String getError() {
            return this.error;
        }

        @NotNull
        public final List<StudySetCreationMaterial> getMaterials() {
            return this.materials;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getPageCount() {
            return this.pageCount;
        }

        @NotNull
        public final List<Integer> getPages() {
            return this.pages;
        }

        public final boolean getPaywall() {
            return this.paywall;
        }

        @Nullable
        public final List<StudySetCreationMaterial> getPhotoEdits() {
            return this.photoEdits;
        }

        public final float getProgress() {
            return this.progress;
        }

        @NotNull
        public final List<String> getPurposes() {
            return this.purposes;
        }

        public final boolean getReady() {
            return this.ready;
        }

        @NotNull
        public final List<StudySetCreationResource> getResources() {
            return this.resources;
        }

        @NotNull
        public final List<Uri> getSelectedPhotos() {
            return this.selectedPhotos;
        }

        @NotNull
        public final Stage getStage() {
            return this.stage;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((this.stage.hashCode() * 31) + Boolean.hashCode(this.busy)) * 31) + Float.hashCode(this.progress)) * 31) + this.materials.hashCode()) * 31) + this.resources.hashCode()) * 31) + this.name.hashCode()) * 31) + this.purposes.hashCode()) * 31) + this.pages.hashCode()) * 31) + Integer.hashCode(this.pageCount)) * 31) + Boolean.hashCode(this.ready)) * 31;
            String str = this.error;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.consent)) * 31) + Boolean.hashCode(this.paywall)) * 31;
            Long l = this.deckId;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            List<StudySetCreationMaterial> list = this.photoEdits;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.editHandle;
            return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.selectedPhotos.hashCode();
        }

        @NotNull
        public String toString() {
            return "State(stage=" + this.stage + ", busy=" + this.busy + ", progress=" + this.progress + ", materials=" + this.materials + ", resources=" + this.resources + ", name=" + this.name + ", purposes=" + this.purposes + ", pages=" + this.pages + ", pageCount=" + this.pageCount + ", ready=" + this.ready + ", error=" + this.error + ", consent=" + this.consent + ", paywall=" + this.paywall + ", deckId=" + this.deckId + ", photoEdits=" + this.photoEdits + ", editHandle=" + this.editHandle + ", selectedPhotos=" + this.selectedPhotos + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public State(@NotNull Stage stage, boolean z, float f, @NotNull List<StudySetCreationMaterial> list, @NotNull List<StudySetCreationResource> list2, @NotNull String str, @NotNull List<String> list3, @NotNull List<Integer> list4, int i, boolean z2, @Nullable String str2, boolean z3, boolean z4, @Nullable Long l, @Nullable List<StudySetCreationMaterial> list5, @Nullable String str3, @NotNull List<? extends Uri> list6) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(list, "materials");
            Intrinsics.checkNotNullParameter(list2, "resources");
            Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
            Intrinsics.checkNotNullParameter(list3, "purposes");
            Intrinsics.checkNotNullParameter(list4, "pages");
            Intrinsics.checkNotNullParameter(list6, "selectedPhotos");
            this.stage = stage;
            this.busy = z;
            this.progress = f;
            this.materials = list;
            this.resources = list2;
            this.name = str;
            this.purposes = list3;
            this.pages = list4;
            this.pageCount = i;
            this.ready = z2;
            this.error = str2;
            this.consent = z3;
            this.paywall = z4;
            this.deckId = l;
            this.photoEdits = list5;
            this.editHandle = str3;
            this.selectedPhotos = list6;
        }

        public /* synthetic */ State(Stage stage, boolean z, float f, List list, List list2, String str, List list3, List list4, int i, boolean z2, String str2, boolean z3, boolean z4, Long l, List list5, String str3, List list6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Stage.PICKING : stage, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 32) != 0 ? "" : str, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 256) != 0 ? 0 : i, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? null : str2, (i2 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? false : z3, (i2 & 4096) == 0 ? z4 : false, (i2 & 8192) != 0 ? null : l, (i2 & 16384) != 0 ? null : list5, (i2 & 32768) != 0 ? null : str3, (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? CollectionsKt.emptyList() : list6);
        }
    }

    public StudySetCreationViewModel() {
        StudySetViewModel studySetViewModel = new StudySetViewModel();
        this.identity = studySetViewModel;
        this.entrance = "guide";
        this.source = "files";
        this.analytics = new StudySetCreationAnalytics(null, 1, null);
        this.repository = new StudySetCreationRepository(KtxKt.getAppContext(), studySetViewModel, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.l1
            public final Object invoke(Object obj) {
                return StudySetCreationViewModel.g(this.a, ((Float) obj).floatValue());
            }
        });
    }

    public static /* synthetic */ void accept$Solvely_v3_0_6_11_27_00_41_release$default(StudySetCreationViewModel studySetCreationViewModel, List list, boolean z, File file, int i, Object obj) {
        if ((i & 4) != 0) {
            file = null;
        }
        studySetCreationViewModel.accept$Solvely_v3_0_6_11_27_00_41_release(list, z, file);
    }

    public static /* synthetic */ void create$Solvely_v3_0_6_11_27_00_41_release$default(StudySetCreationViewModel studySetCreationViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        studySetCreationViewModel.create$Solvely_v3_0_6_11_27_00_41_release(z, z2);
    }

    public static final Unit g(StudySetCreationViewModel studySetCreationViewModel, float f) {
        if (studySetCreationViewModel.c().getStage() == Stage.UPLOAD && studySetCreationViewModel.c().getBusy()) {
            studySetCreationViewModel.state.setValue(State.copy$default(studySetCreationViewModel.c(), null, false, RangesKt.coerceIn(f, 0.0f, 1.0f), null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 131067, null));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void initialize$Solvely_v3_0_6_11_27_00_41_release$default(StudySetCreationViewModel studySetCreationViewModel, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        studySetCreationViewModel.initialize$Solvely_v3_0_6_11_27_00_41_release(str, str2, z, z2);
    }

    public static /* synthetic */ void restoreCreation$Solvely_v3_0_6_11_27_00_41_release$default(StudySetCreationViewModel studySetCreationViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        studySetCreationViewModel.restoreCreation$Solvely_v3_0_6_11_27_00_41_release(z);
    }

    public static /* synthetic */ void savePhotoEdit$Solvely_v3_0_6_11_27_00_41_release$default(StudySetCreationViewModel studySetCreationViewModel, StudySetCreationMaterial studySetCreationMaterial, File file, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        studySetCreationViewModel.savePhotoEdit$Solvely_v3_0_6_11_27_00_41_release(studySetCreationMaterial, file, str);
    }

    public final void accept$Solvely_v3_0_6_11_27_00_41_release(@NotNull List<? extends Uri> uris, boolean images, @Nullable File capturedFile) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!c().getBusy() && this.storageReady && !uris.isEmpty() && this.identity.validSession()) {
            this.operation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$accept$1(this, images, uris, capturedFile, null), 3, (Object) null);
        } else if (capturedFile != null) {
            capturedFile.delete();
        }
    }

    public final void backToMaterial$Solvely_v3_0_6_11_27_00_41_release() {
        Stage stage;
        MutableLiveData<State> mutableLiveData = this.state;
        State stateC = c();
        if (this.pdf != null) {
            stage = Stage.PDF;
        } else {
            stage = Intrinsics.areEqual(this.source, "photos") ? Stage.CAMERA : Stage.EDIT;
        }
        mutableLiveData.setValue(State.copy$default(stateC, stage, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 129022, null));
    }

    public final void beginPhotoEditing$Solvely_v3_0_6_11_27_00_41_release(@NotNull String handle) {
        String str = handle;
        Intrinsics.checkNotNullParameter(str, "handle");
        if (c().getBusy()) {
            return;
        }
        List<StudySetCreationMaterial> materials = c().getMaterials();
        if ((materials instanceof Collection) && materials.isEmpty()) {
            return;
        }
        Iterator<T> it = materials.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((StudySetCreationMaterial) it.next()).getHandle(), str)) {
                this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, c().getMaterials(), handle, null, 81919, null));
                return;
            }
            str = handle;
        }
    }

    public final State c() {
        Object value = this.state.getValue();
        if (value != null) {
            return (State) value;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    public final void cancelOperation$Solvely_v3_0_6_11_27_00_41_release() {
        Object obj;
        boolean z;
        Stage stage;
        this.repository.cancel();
        Job job = this.operation;
        StudySetCreationStore studySetCreationStore = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.operation = null;
        if (!this.collectPhotosOnly) {
            try {
                Result.Companion companion = Result.Companion;
                StudySetCreationStore studySetCreationStore2 = this.store;
                if (studySetCreationStore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                } else {
                    studySetCreationStore = studySetCreationStore2;
                }
                obj = Result.constructor-impl(Boolean.valueOf(studySetCreationStore.attempt() != null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            z = ((Boolean) obj).booleanValue();
        }
        MutableLiveData<State> mutableLiveData = this.state;
        State stateC = c();
        if (z) {
            stage = Stage.UNKNOWN;
        } else {
            stage = Intrinsics.areEqual(this.source, "photos") ? Stage.CAMERA : Stage.PICKING;
        }
        mutableLiveData.setValue(State.copy$default(stateC, stage, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 127992, null));
    }

    public final void cancelPhotoEditing$Solvely_v3_0_6_11_27_00_41_release() {
        if (c().getBusy()) {
            return;
        }
        this.state.setValue(State.copy$default(c(), null, false, 0.0f, this.tutorPhoto ? CollectionsKt.emptyList() : c().getMaterials(), null, null, null, null, 0, false, null, false, false, null, null, null, null, 80887, null));
    }

    public final boolean chooseAnother$Solvely_v3_0_6_11_27_00_41_release() {
        if (c().getBusy() || !this.storageReady) {
            return false;
        }
        StudySetCreationStore studySetCreationStore = this.store;
        if (studySetCreationStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            studySetCreationStore = null;
        }
        if (studySetCreationStore.attempt() != null) {
            return false;
        }
        StudySetCreationStore studySetCreationStore2 = this.store;
        if (studySetCreationStore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            studySetCreationStore2 = null;
        }
        studySetCreationStore2.clearDraft();
        StudySetPdfDocument studySetPdfDocument = this.pdf;
        if (studySetPdfDocument != null) {
            studySetPdfDocument.close();
        }
        this.pdf = null;
        this.state.setValue(new State(Intrinsics.areEqual(this.source, "photos") ? Stage.CAMERA : Stage.PICKING, false, 0.0f, null, null, null, null, null, 0, true, null, false, false, null, null, null, null, 130558, null));
        return true;
    }

    public final void continuePdf$Solvely_v3_0_6_11_27_00_41_release() {
        if (c().getPages().isEmpty()) {
            return;
        }
        this.state.setValue(State.copy$default(c(), Stage.EDIT, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 130046, null));
        i();
    }

    public final void create$Solvely_v3_0_6_11_27_00_41_release(boolean allowConsent, boolean resumedAfterPurchase) {
        Object obj;
        if (this.collectPhotosOnly || c().getBusy() || !this.storageReady || !this.identity.validSession()) {
            return;
        }
        StudySetCreationStore studySetCreationStore = this.store;
        if (studySetCreationStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            studySetCreationStore = null;
        }
        if (studySetCreationStore.attempt() != null) {
            this.state.setValue(State.copy$default(c(), Stage.UNKNOWN, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 131070, null));
            return;
        }
        IPreferences global = Preferences.INSTANCE.getGlobal();
        boolean z = true;
        if (allowConsent) {
            global.putBoolean("solvely.ai.providerConsent.v1", true);
        }
        if (!global.getBoolean("solvely.ai.providerConsent.v1", false)) {
            this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, null, null, 0, false, null, true, false, null, null, null, null, 129023, null));
            return;
        }
        StudySetCreationInput studySetCreationInputE = e();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(StudySetCreationPolicy.INSTANCE.body(studySetCreationInputE));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            return;
        }
        StudySetCreationAnalytics studySetCreationAnalytics = this.analytics;
        List<StudySetCreationResource> resources = studySetCreationInputE.getResources();
        if (!(resources instanceof Collection) || !resources.isEmpty()) {
            Iterator<T> it = resources.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(((StudySetCreationResource) it.next()).getType(), "IMAGE")) {
                    z = false;
                    break;
                }
            }
        }
        studySetCreationAnalytics.generationStarted(z);
        this.operation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$create$3(this, studySetCreationInputE, resumedAfterPurchase, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    public final void d(Exception error, boolean resumedAfterPurchase, boolean rememberedHere) {
        String str;
        String str2;
        boolean z;
        StudySetCreationStore studySetCreationStore = null;
        StudySetCreationError studySetCreationError = error instanceof StudySetCreationError ? (StudySetCreationError) error : null;
        String reason = studySetCreationError != null ? studySetCreationError.getReason() : null;
        if (rememberedHere && (Intrinsics.areEqual(reason, "EXCEED_LIMIT") || Intrinsics.areEqual(reason, "UNAUTHORIZED") || (studySetCreationError != null && studySetCreationError.getNotSent()))) {
            StudySetCreationStore studySetCreationStore2 = this.store;
            if (studySetCreationStore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("store");
                studySetCreationStore2 = null;
            }
            studySetCreationStore2.forgetAttempt();
        }
        this.analytics.creationFailed(reason);
        StudySetCreationStore studySetCreationStore3 = this.store;
        if (studySetCreationStore3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
        } else {
            studySetCreationStore = studySetCreationStore3;
        }
        boolean z2 = studySetCreationStore.attempt() != null;
        MutableLiveData<State> mutableLiveData = this.state;
        State stateC = c();
        Stage stage = z2 ? Stage.UNKNOWN : Stage.EDIT;
        if (!z2) {
            if (reason == null) {
                str2 = "REQUEST_FAILED";
            } else {
                str = reason;
            }
            if (Intrinsics.areEqual(reason, "EXCEED_LIMIT") || resumedAfterPurchase) {
                z = false;
            } else {
                z = true;
            }
            mutableLiveData.setValue(State.copy$default(stateC, stage, false, 0.0f, null, null, null, null, null, 0, false, str, false, z, null, null, null, null, 125948, null));
        }
        str2 = "CREATION_UNKNOWN";
        str = str2;
        if (Intrinsics.areEqual(reason, "EXCEED_LIMIT")) {
            z = false;
        } else {
            z = false;
        }
        mutableLiveData.setValue(State.copy$default(stateC, stage, false, 0.0f, null, null, null, null, null, 0, false, str, false, z, null, null, null, null, 125948, null));
    }

    public final void declineConsent$Solvely_v3_0_6_11_27_00_41_release() {
        this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 129023, null));
    }

    public final StudySetCreationInput e() {
        String name = c().getName();
        List<String> purposes = c().getPurposes();
        String str = this.entrance;
        List<StudySetCreationResource> resources = c().getResources();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(resources, 10));
        for (StudySetCreationResource studySetCreationResourceCopy$default : resources) {
            if (Intrinsics.areEqual(studySetCreationResourceCopy$default.getType(), "PDF")) {
                studySetCreationResourceCopy$default = StudySetCreationResource.copy$default(studySetCreationResourceCopy$default, null, null, null, c().getPages(), Integer.valueOf(c().getPageCount()), 7, null);
            }
            arrayList.add(studySetCreationResourceCopy$default);
        }
        return new StudySetCreationInput(name, purposes, str, arrayList);
    }

    public final void f() {
        this.operation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$preparePhotoSelection$1(this, null), 3, (Object) null);
    }

    @NotNull
    public final File file$Solvely_v3_0_6_11_27_00_41_release(@NotNull StudySetCreationMaterial material) {
        Intrinsics.checkNotNullParameter(material, "material");
        return this.repository.file(material);
    }

    @NotNull
    /* JADX INFO: renamed from: getAnalytics$Solvely_v3_0_6_11_27_00_41_release, reason: from getter */
    public final StudySetCreationAnalytics getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: getCollectsPhotosOnly$Solvely_v3_0_6_11_27_00_41_release, reason: from getter */
    public final boolean getCollectPhotosOnly() {
        return this.collectPhotosOnly;
    }

    @NotNull
    /* JADX INFO: renamed from: getEntrance$Solvely_v3_0_6_11_27_00_41_release, reason: from getter */
    public final String getEntrance() {
        return this.entrance;
    }

    @NotNull
    /* JADX INFO: renamed from: getIdentity$Solvely_v3_0_6_11_27_00_41_release, reason: from getter */
    public final StudySetViewModel getIdentity() {
        return this.identity;
    }

    public final int getMaxPhotos$Solvely_v3_0_6_11_27_00_41_release() {
        return this.tutorPhoto ? 1 : 30;
    }

    @Nullable
    /* JADX INFO: renamed from: getPdf$Solvely_v3_0_6_11_27_00_41_release, reason: from getter */
    public final StudySetPdfDocument getPdf() {
        return this.pdf;
    }

    @NotNull
    /* JADX INFO: renamed from: getSource$Solvely_v3_0_6_11_27_00_41_release, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final MutableLiveData<State> getState$Solvely_v3_0_6_11_27_00_41_release() {
        return this.state;
    }

    /* JADX INFO: renamed from: getTutorPhoto$Solvely_v3_0_6_11_27_00_41_release, reason: from getter */
    public final boolean getTutorPhoto() {
        return this.tutorPhoto;
    }

    public final void h(StudySetCreationInput input, boolean unknown) {
        Object next;
        Integer pageCount;
        this.entrance = input.getEntrance();
        Iterator<T> it = input.getResources().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((StudySetCreationResource) next).getType(), "PDF"));
        StudySetCreationResource studySetCreationResource = (StudySetCreationResource) next;
        MutableLiveData<State> mutableLiveData = this.state;
        State stateC = c();
        Stage stage = unknown ? Stage.UNKNOWN : Stage.EDIT;
        String name = input.getName();
        List<String> purposes = input.getPurposes();
        List<StudySetCreationResource> resources = input.getResources();
        List<Integer> pages = studySetCreationResource != null ? studySetCreationResource.getPages() : null;
        if (pages == null) {
            pages = CollectionsKt.emptyList();
        }
        mutableLiveData.setValue(State.copy$default(stateC, stage, false, 0.0f, null, resources, name, purposes, pages, (studySetCreationResource == null || (pageCount = studySetCreationResource.getPageCount()) == null) ? 0 : pageCount.intValue(), false, null, false, false, null, null, null, null, 129548, null));
    }

    public final void i() {
        if (!this.storageReady || this.collectPhotosOnly) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            StudySetCreationStore studySetCreationStore = this.store;
            if (studySetCreationStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("store");
                studySetCreationStore = null;
            }
            studySetCreationStore.saveDraft(e());
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void initialize$Solvely_v3_0_6_11_27_00_41_release(@NotNull String selectedEntrance, @NotNull String selectedSource, boolean collectPhotosOnly, boolean tutorPhoto) {
        String str = selectedEntrance;
        Intrinsics.checkNotNullParameter(str, "selectedEntrance");
        String str2 = selectedSource;
        Intrinsics.checkNotNullParameter(str2, "selectedSource");
        if (this.initialized) {
            return;
        }
        boolean z = true;
        this.initialized = true;
        if (!StudySetCreationPolicy.INSTANCE.getEntrances().contains(str)) {
            str = null;
        }
        if (str == null) {
            str = "guide";
        }
        this.entrance = str;
        this.tutorPhoto = tutorPhoto;
        if (!collectPhotosOnly && !tutorPhoto) {
            z = false;
        }
        this.collectPhotosOnly = z;
        if (z) {
            str2 = "photos";
        }
        this.source = str2;
        this.store = new StudySetCreationStore(KtxKt.getAppContext(), this.identity.getEnv(), this.identity.getUid(), this.entrance);
        this.state.setValue(State.copy$default(c(), Intrinsics.areEqual(this.source, "photos") ? Stage.CAMERA : Stage.PICKING, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 131070, null));
    }

    public void onCleared() {
        this.repository.close();
        StudySetPdfDocument studySetPdfDocument = this.pdf;
        if (studySetPdfDocument != null) {
            studySetPdfDocument.close();
        }
        super.onCleared();
    }

    public final void paywallOpened$Solvely_v3_0_6_11_27_00_41_release() {
        this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 126975, null));
    }

    public final void purchaseReturned$Solvely_v3_0_6_11_27_00_41_release() {
        this.operation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$purchaseReturned$1(this, null), 3, (Object) null);
    }

    public final void reconcile$Solvely_v3_0_6_11_27_00_41_release() {
        if (c().getBusy()) {
            return;
        }
        this.operation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$reconcile$1(this, null), 3, (Object) null);
    }

    public final void removeEditingPhoto$Solvely_v3_0_6_11_27_00_41_release() {
        List<StudySetCreationMaterial> photoEdits;
        State stateCopy$default;
        if (c().getBusy() || (photoEdits = c().getPhotoEdits()) == null) {
            return;
        }
        Iterator<StudySetCreationMaterial> it = photoEdits.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getHandle(), c().getEditHandle())) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : photoEdits) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i2 != i) {
                arrayList.add(obj);
            }
            i2 = i3;
        }
        MutableLiveData<State> mutableLiveData = this.state;
        if (arrayList.isEmpty()) {
            State stateC = c();
            List listEmptyList = CollectionsKt.emptyList();
            List listEmptyList2 = CollectionsKt.emptyList();
            String string = KtxKt.getAppContext().getString(R.string.ss_create_photo_set, 0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            stateCopy$default = State.copy$default(stateC, null, false, 0.0f, listEmptyList, listEmptyList2, string, null, null, 0, false, null, false, false, null, null, null, null, 81863, null);
        } else {
            stateCopy$default = State.copy$default(c(), null, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, arrayList, ((StudySetCreationMaterial) arrayList.get(Math.min(i, CollectionsKt.getLastIndex(arrayList)))).getHandle(), null, 81919, null);
        }
        mutableLiveData.setValue(stateCopy$default);
    }

    public final void restoreCreation$Solvely_v3_0_6_11_27_00_41_release(boolean restoreDraft) {
        if (this.storageReady) {
            return;
        }
        Job job = this.storageJob;
        if (job == null || !job.isActive()) {
            if (!this.collectPhotosOnly) {
                this.storageJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$restoreCreation$1(this, restoreDraft, null), 3, (Object) null);
            } else {
                this.storageReady = true;
                this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, null, null, 0, true, null, false, false, null, null, null, null, 130559, null));
            }
        }
    }

    public final void savePhotoEdit$Solvely_v3_0_6_11_27_00_41_release(@NotNull StudySetCreationMaterial material, @NotNull File edited, @Nullable String nextHandle) {
        List<StudySetCreationMaterial> photoEdits;
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(edited, "edited");
        if (!c().getBusy() && (photoEdits = c().getPhotoEdits()) != null) {
            List<StudySetCreationMaterial> list = photoEdits;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((StudySetCreationMaterial) it.next()).getHandle(), material.getHandle())) {
                        this.operation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$savePhotoEdit$2(this, material, edited, nextHandle, null), 3, (Object) null);
                        return;
                    }
                }
            }
        }
        edited.delete();
    }

    public final void selectPage$Solvely_v3_0_6_11_27_00_41_release(int index) {
        List listPlus;
        if (index < 0 || index >= c().getPageCount()) {
            return;
        }
        if (c().getPages().contains(Integer.valueOf(index))) {
            listPlus = CollectionsKt.minus(c().getPages(), Integer.valueOf(index));
        } else if (c().getPages().size() >= 50) {
            return;
        } else {
            listPlus = CollectionsKt.plus(c().getPages(), Integer.valueOf(index));
        }
        this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, null, CollectionsKt.sorted(listPlus), 0, false, null, false, false, null, null, null, null, 130943, null));
    }

    public final void setAnalytics$Solvely_v3_0_6_11_27_00_41_release(@NotNull StudySetCreationAnalytics studySetCreationAnalytics) {
        Intrinsics.checkNotNullParameter(studySetCreationAnalytics, "<set-?>");
        this.analytics = studySetCreationAnalytics;
    }

    public final void toggleAllPages$Solvely_v3_0_6_11_27_00_41_release() {
        int iMin = Math.min(c().getPageCount(), 50);
        this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, null, c().getPages().size() == iMin ? CollectionsKt.emptyList() : CollectionsKt.toList(RangesKt.until(0, iMin)), 0, false, null, false, false, null, null, null, null, 130943, null));
    }

    public final void togglePurpose$Solvely_v3_0_6_11_27_00_41_release(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!StudySetCreationPolicy.INSTANCE.getPurposes().contains(value) || c().getBusy()) {
            return;
        }
        this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, null, c().getPurposes().contains(value) ? CollectionsKt.minus(c().getPurposes(), value) : CollectionsKt.plus(c().getPurposes(), value), null, 0, false, null, false, false, null, null, null, null, 131007, null));
        i();
    }

    public final void updateName$Solvely_v3_0_6_11_27_00_41_release(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, c().getName())) {
            return;
        }
        this.state.setValue(State.copy$default(c(), null, false, 0.0f, null, null, StudySetCreationPolicy.INSTANCE.limitedName(value), null, null, 0, false, null, false, false, null, null, null, null, 131039, null));
        i();
    }

    public final void upload$Solvely_v3_0_6_11_27_00_41_release() {
        if (c().getBusy() || c().getMaterials().isEmpty()) {
            return;
        }
        if (this.collectPhotosOnly) {
            f();
        } else {
            this.operation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationViewModel$upload$1(this, null), 3, (Object) null);
        }
    }
}
