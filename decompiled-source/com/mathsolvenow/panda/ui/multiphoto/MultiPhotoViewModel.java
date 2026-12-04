package com.mathsolvenow.panda.ui.multiphoto;

import android.util.Base64;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.MoreAITypeKt;
import com.mathsolvenow.panda.data.model.bean.OcrErrorCode;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3;
import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
import com.mathsolvenow.panda.ui.detail.v9.SolveV9RequestBean;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MultiPhotoViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 `2\u00020\u0001:\u0002`aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0014¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b&\u0010\bJ3\u0010+\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010)\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u000b¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u000b¢\u0006\u0004\b1\u00100J\u0017\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000202¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00062\u0006\u00103\u001a\u000202¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0006¢\u0006\u0004\b9\u0010\u0003J\u001f\u0010;\u001a\u00020\u00062\u0006\u00103\u001a\u0002022\b\u0010:\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0006¢\u0006\u0004\b=\u0010\u0003J\r\u0010>\u001a\u00020\u0006¢\u0006\u0004\b>\u0010\u0003R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u0002040?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010C\u001a\u0002022\u0006\u0010B\u001a\u0002028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR$\u0010G\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bG\u0010.R$\u0010)\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010H\u001a\u0004\bI\u0010.R(\u0010*\u001a\u0004\u0018\u00010\u00142\b\u0010B\u001a\u0004\u0018\u00010\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010J\u001a\u0004\b*\u0010KR$\u0010L\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010H\u001a\u0004\bL\u0010.R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001b0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001b0T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u0002040\n8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0013\u0010]\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\\\u0010\u001fR\u0013\u0010_\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b^\u0010\u001f¨\u0006b"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrSolveBaseViewModel;", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "event", "", "o", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;)V", CampaignEx.JSON_KEY_AD_R, "", "", "filePaths", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "file", "uploadUrl", "contentType", "md5Hex", "", "s", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "(Ljava/lang/String;)Ljava/lang/String;", RewardPlus.NAME, "n", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "m", "(Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;)V", "getPrimaryImagePath", "()Ljava/lang/String;", "questionText", "suggestions", "emitFuzzyEditorEvent", "(Ljava/lang/String;Ljava/util/List;)V", "emitSupplementSheetEvent", "emitOcrFailEvent", "onSolveEventFromBase", "originalPath", "firstCropPath", "fromScan", "isMultipleMode", "initArgs", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "canAddMore", "()Z", "addPhoto", "(Ljava/lang/String;)V", "addPhotoAndEdit", "", "index", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "deletePhoto", "(I)Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "selectPhoto", "(I)V", "exitEditMode", "croppedPath", "updateCroppedPath", "(ILjava/lang/String;)V", "handleClose", "startSolve", "", "_photoList", "Ljava/util/List;", "value", "selectedIndex", "I", "getSelectedIndex", "()I", "isEditMode", "Z", "getFromScan", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isSolving", "Ljava/lang/String;", "", "ocrRequestStartTime", "J", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_uiEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "uiEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "getPhotoList", "()Ljava/util/List;", "photoList", "getActiveQuestionId", "activeQuestionId", "getActiveAnswerId", "activeAnswerId", "Companion", "UiEvent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPhotoViewModel.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,682:1\n1563#2:683\n1634#2,3:684\n*S KotlinDebug\n*F\n+ 1 MultiPhotoViewModel.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel\n*L\n301#1:683\n301#1:684,3\n*E\n"})
public final class MultiPhotoViewModel extends OcrSolveBaseViewModel {
    public static final int MAX_PHOTOS = 5;

    @NotNull
    private final MutableSharedFlow<UiEvent> _uiEvent;

    @Nullable
    private String firstCropPath;
    private boolean fromScan;
    private boolean isEditMode;

    @Nullable
    private Boolean isMultipleMode;
    private volatile boolean isSolving;
    private long ocrRequestStartTime;

    @NotNull
    private final SharedFlow<UiEvent> uiEvent;

    @NotNull
    private final List<MultiPhotoItem> _photoList = new ArrayList();
    private int selectedIndex = -1;

    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "", "<init>", "()V", "RefreshThumbnails", "EnterEditMode", "ExitEditMode", "NavigateToDetail", "SolveFailed", "ShowExitDialog", "FinishCanceled", "PhotoLimitReached", "ShowOcrFailDialog", "ShowNetworkErrorDialog", "ShowOcrFuzzyEditor", "ShowOcrSupplementSheet", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$EnterEditMode;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ExitEditMode;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$FinishCanceled;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$NavigateToDetail;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$PhotoLimitReached;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$RefreshThumbnails;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowExitDialog;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowNetworkErrorDialog;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowOcrFailDialog;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowOcrFuzzyEditor;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowOcrSupplementSheet;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$SolveFailed;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class UiEvent {

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$EnterEditMode;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "", "index", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "item", "<init>", "(ILcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;)V", "component1", "()I", "component2", "()Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "copy", "(ILcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;)Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$EnterEditMode;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "getItem", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class EnterEditMode extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int index;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final MultiPhotoItem item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EnterEditMode(int i, @NotNull MultiPhotoItem multiPhotoItem) {
                super(null);
                Intrinsics.checkNotNullParameter(multiPhotoItem, "item");
                this.index = i;
                this.item = multiPhotoItem;
            }

            public static /* synthetic */ EnterEditMode copy$default(EnterEditMode enterEditMode, int i, MultiPhotoItem multiPhotoItem, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = enterEditMode.index;
                }
                if ((i2 & 2) != 0) {
                    multiPhotoItem = enterEditMode.item;
                }
                return enterEditMode.copy(i, multiPhotoItem);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getIndex() {
                return this.index;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MultiPhotoItem getItem() {
                return this.item;
            }

            @NotNull
            public final EnterEditMode copy(int index, @NotNull MultiPhotoItem item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return new EnterEditMode(index, item);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof EnterEditMode)) {
                    return false;
                }
                EnterEditMode enterEditMode = (EnterEditMode) other;
                return this.index == enterEditMode.index && Intrinsics.areEqual(this.item, enterEditMode.item);
            }

            public final int getIndex() {
                return this.index;
            }

            @NotNull
            public final MultiPhotoItem getItem() {
                return this.item;
            }

            public int hashCode() {
                return (Integer.hashCode(this.index) * 31) + this.item.hashCode();
            }

            @NotNull
            public String toString() {
                return "EnterEditMode(index=" + this.index + ", item=" + this.item + ")";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ExitEditMode;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ExitEditMode extends UiEvent {

            @NotNull
            public static final ExitEditMode INSTANCE = new ExitEditMode();

            public ExitEditMode() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ExitEditMode);
            }

            public int hashCode() {
                return 2065229319;
            }

            @NotNull
            public String toString() {
                return "ExitEditMode";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$FinishCanceled;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class FinishCanceled extends UiEvent {

            @NotNull
            public static final FinishCanceled INSTANCE = new FinishCanceled();

            public FinishCanceled() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof FinishCanceled);
            }

            public int hashCode() {
                return -692788408;
            }

            @NotNull
            public String toString() {
                return "FinishCanceled";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JD\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\b\u0010\u0012¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$NavigateToDetail;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "cropPath", "", "fromScan", "isMultipleMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$NavigateToDetail;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getQuestionId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAnswerId", "c", "getCropPath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "getFromScan", "e", "Ljava/lang/Boolean;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NavigateToDetail extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String questionId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String answerId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String cropPath;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final boolean fromScan;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @Nullable
            public final Boolean isMultipleMode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToDetail(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @Nullable Boolean bool) {
                super(null);
                Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(str2, "answerId");
                Intrinsics.checkNotNullParameter(str3, "cropPath");
                this.questionId = str;
                this.answerId = str2;
                this.cropPath = str3;
                this.fromScan = z;
                this.isMultipleMode = bool;
            }

            public static /* synthetic */ NavigateToDetail copy$default(NavigateToDetail navigateToDetail, String str, String str2, String str3, boolean z, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = navigateToDetail.questionId;
                }
                if ((i & 2) != 0) {
                    str2 = navigateToDetail.answerId;
                }
                String str4 = str2;
                if ((i & 4) != 0) {
                    str3 = navigateToDetail.cropPath;
                }
                String str5 = str3;
                if ((i & 8) != 0) {
                    z = navigateToDetail.fromScan;
                }
                boolean z2 = z;
                if ((i & 16) != 0) {
                    bool = navigateToDetail.isMultipleMode;
                }
                return navigateToDetail.copy(str, str4, str5, z2, bool);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getQuestionId() {
                return this.questionId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAnswerId() {
                return this.answerId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCropPath() {
                return this.cropPath;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getFromScan() {
                return this.fromScan;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Boolean getIsMultipleMode() {
                return this.isMultipleMode;
            }

            @NotNull
            public final NavigateToDetail copy(@NotNull String questionId, @NotNull String answerId, @NotNull String cropPath, boolean fromScan, @Nullable Boolean isMultipleMode) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(answerId, "answerId");
                Intrinsics.checkNotNullParameter(cropPath, "cropPath");
                return new NavigateToDetail(questionId, answerId, cropPath, fromScan, isMultipleMode);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToDetail)) {
                    return false;
                }
                NavigateToDetail navigateToDetail = (NavigateToDetail) other;
                return Intrinsics.areEqual(this.questionId, navigateToDetail.questionId) && Intrinsics.areEqual(this.answerId, navigateToDetail.answerId) && Intrinsics.areEqual(this.cropPath, navigateToDetail.cropPath) && this.fromScan == navigateToDetail.fromScan && Intrinsics.areEqual(this.isMultipleMode, navigateToDetail.isMultipleMode);
            }

            @NotNull
            public final String getAnswerId() {
                return this.answerId;
            }

            @NotNull
            public final String getCropPath() {
                return this.cropPath;
            }

            public final boolean getFromScan() {
                return this.fromScan;
            }

            @NotNull
            public final String getQuestionId() {
                return this.questionId;
            }

            public int hashCode() {
                int iHashCode = ((((((this.questionId.hashCode() * 31) + this.answerId.hashCode()) * 31) + this.cropPath.hashCode()) * 31) + Boolean.hashCode(this.fromScan)) * 31;
                Boolean bool = this.isMultipleMode;
                return iHashCode + (bool == null ? 0 : bool.hashCode());
            }

            @Nullable
            public final Boolean isMultipleMode() {
                return this.isMultipleMode;
            }

            @NotNull
            public String toString() {
                return "NavigateToDetail(questionId=" + this.questionId + ", answerId=" + this.answerId + ", cropPath=" + this.cropPath + ", fromScan=" + this.fromScan + ", isMultipleMode=" + this.isMultipleMode + ")";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$PhotoLimitReached;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PhotoLimitReached extends UiEvent {

            @NotNull
            public static final PhotoLimitReached INSTANCE = new PhotoLimitReached();

            public PhotoLimitReached() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof PhotoLimitReached);
            }

            public int hashCode() {
                return -86458899;
            }

            @NotNull
            public String toString() {
                return "PhotoLimitReached";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$RefreshThumbnails;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "", "scrollToEnd", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$RefreshThumbnails;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getScrollToEnd", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class RefreshThumbnails extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean scrollToEnd;

            public RefreshThumbnails() {
                this(false, 1, null);
            }

            public static /* synthetic */ RefreshThumbnails copy$default(RefreshThumbnails refreshThumbnails, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = refreshThumbnails.scrollToEnd;
                }
                return refreshThumbnails.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getScrollToEnd() {
                return this.scrollToEnd;
            }

            @NotNull
            public final RefreshThumbnails copy(boolean scrollToEnd) {
                return new RefreshThumbnails(scrollToEnd);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RefreshThumbnails) && this.scrollToEnd == ((RefreshThumbnails) other).scrollToEnd;
            }

            public final boolean getScrollToEnd() {
                return this.scrollToEnd;
            }

            public int hashCode() {
                return Boolean.hashCode(this.scrollToEnd);
            }

            @NotNull
            public String toString() {
                return "RefreshThumbnails(scrollToEnd=" + this.scrollToEnd + ")";
            }

            public RefreshThumbnails(boolean z) {
                super(null);
                this.scrollToEnd = z;
            }

            public /* synthetic */ RefreshThumbnails(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? false : z);
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowExitDialog;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowExitDialog extends UiEvent {

            @NotNull
            public static final ShowExitDialog INSTANCE = new ShowExitDialog();

            public ShowExitDialog() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ShowExitDialog);
            }

            public int hashCode() {
                return -51944481;
            }

            @NotNull
            public String toString() {
                return "ShowExitDialog";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowNetworkErrorDialog;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowNetworkErrorDialog extends UiEvent {

            @NotNull
            public static final ShowNetworkErrorDialog INSTANCE = new ShowNetworkErrorDialog();

            public ShowNetworkErrorDialog() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ShowNetworkErrorDialog);
            }

            public int hashCode() {
                return -1346928325;
            }

            @NotNull
            public String toString() {
                return "ShowNetworkErrorDialog";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowOcrFailDialog;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowOcrFailDialog extends UiEvent {

            @NotNull
            public static final ShowOcrFailDialog INSTANCE = new ShowOcrFailDialog();

            public ShowOcrFailDialog() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ShowOcrFailDialog);
            }

            public int hashCode() {
                return -2037357749;
            }

            @NotNull
            public String toString() {
                return "ShowOcrFailDialog";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowOcrFuzzyEditor;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "", "questionText", "", "suggestions", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowOcrFuzzyEditor;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getQuestionText", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getSuggestions", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowOcrFuzzyEditor extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String questionText;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<String> suggestions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowOcrFuzzyEditor(@Nullable String str, @NotNull List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "suggestions");
                this.questionText = str;
                this.suggestions = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ShowOcrFuzzyEditor copy$default(ShowOcrFuzzyEditor showOcrFuzzyEditor, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = showOcrFuzzyEditor.questionText;
                }
                if ((i & 2) != 0) {
                    list = showOcrFuzzyEditor.suggestions;
                }
                return showOcrFuzzyEditor.copy(str, list);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getQuestionText() {
                return this.questionText;
            }

            @NotNull
            public final List<String> component2() {
                return this.suggestions;
            }

            @NotNull
            public final ShowOcrFuzzyEditor copy(@Nullable String questionText, @NotNull List<String> suggestions) {
                Intrinsics.checkNotNullParameter(suggestions, "suggestions");
                return new ShowOcrFuzzyEditor(questionText, suggestions);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowOcrFuzzyEditor)) {
                    return false;
                }
                ShowOcrFuzzyEditor showOcrFuzzyEditor = (ShowOcrFuzzyEditor) other;
                return Intrinsics.areEqual(this.questionText, showOcrFuzzyEditor.questionText) && Intrinsics.areEqual(this.suggestions, showOcrFuzzyEditor.suggestions);
            }

            @Nullable
            public final String getQuestionText() {
                return this.questionText;
            }

            @NotNull
            public final List<String> getSuggestions() {
                return this.suggestions;
            }

            public int hashCode() {
                String str = this.questionText;
                return ((str == null ? 0 : str.hashCode()) * 31) + this.suggestions.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowOcrFuzzyEditor(questionText=" + this.questionText + ", suggestions=" + this.suggestions + ")";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$ShowOcrSupplementSheet;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowOcrSupplementSheet extends UiEvent {

            @NotNull
            public static final ShowOcrSupplementSheet INSTANCE = new ShowOcrSupplementSheet();

            public ShowOcrSupplementSheet() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ShowOcrSupplementSheet);
            }

            public int hashCode() {
                return -776785407;
            }

            @NotNull
            public String toString() {
                return "ShowOcrSupplementSheet";
            }
        }

        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$SolveFailed;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SolveFailed extends UiEvent {

            @NotNull
            public static final SolveFailed INSTANCE = new SolveFailed();

            public SolveFailed() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof SolveFailed);
            }

            public int hashCode() {
                return -1327493664;
            }

            @NotNull
            public String toString() {
                return "SolveFailed";
            }
        }

        public /* synthetic */ UiEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public UiEvent() {
        }
    }

    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OcrErrorCode.values().length];
            try {
                iArr[OcrErrorCode.FUZZY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OcrErrorCode.INCOMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$addPhotoAndEdit$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$addPhotoAndEdit$1", f = "MultiPhotoViewModel.kt", i = {}, l = {204, 205}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $newIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$newIndex = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiPhotoViewModel.this.new AnonymousClass1(this.$newIndex, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow mutableSharedFlow = MultiPhotoViewModel.this._uiEvent;
            UiEvent.RefreshThumbnails refreshThumbnails = new UiEvent.RefreshThumbnails(false, i2, null);
            this.label = 1;
            if (mutableSharedFlow.emit(refreshThumbnails, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            MutableSharedFlow mutableSharedFlow2 = MultiPhotoViewModel.this._uiEvent;
            UiEvent.EnterEditMode enterEditMode = new UiEvent.EnterEditMode(this.$newIndex, (MultiPhotoItem) MultiPhotoViewModel.this._photoList.get(this.$newIndex));
            this.label = 2;
            if (mutableSharedFlow2.emit(enterEditMode, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$deletePhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$deletePhoto$1", f = "MultiPhotoViewModel.kt", i = {}, l = {232, 233}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $newIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$newIndex = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiPhotoViewModel.this.new AnonymousClass1(this.$newIndex, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow mutableSharedFlow = MultiPhotoViewModel.this._uiEvent;
            UiEvent.RefreshThumbnails refreshThumbnails = new UiEvent.RefreshThumbnails(false, i2, null);
            this.label = 1;
            if (mutableSharedFlow.emit(refreshThumbnails, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            MutableSharedFlow mutableSharedFlow2 = MultiPhotoViewModel.this._uiEvent;
            UiEvent.EnterEditMode enterEditMode = new UiEvent.EnterEditMode(this.$newIndex, (MultiPhotoItem) MultiPhotoViewModel.this._photoList.get(this.$newIndex));
            this.label = 2;
            if (mutableSharedFlow2.emit(enterEditMode, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$emitFuzzyEditorEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$emitFuzzyEditorEvent$1", f = "MultiPhotoViewModel.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $questionText;
        final /* synthetic */ List<String> $suggestions;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionText = str;
            this.$suggestions = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiPhotoViewModel.this.new AnonymousClass1(this.$questionText, this.$suggestions, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = MultiPhotoViewModel.this._uiEvent;
                UiEvent.ShowOcrFuzzyEditor showOcrFuzzyEditor = new UiEvent.ShowOcrFuzzyEditor(this.$questionText, this.$suggestions);
                this.label = 1;
                if (mutableSharedFlow.emit(showOcrFuzzyEditor, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$emitOcrFailEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$emitOcrFailEvent$1", f = "MultiPhotoViewModel.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiPhotoViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = MultiPhotoViewModel.this._uiEvent;
                UiEvent.ShowOcrFailDialog showOcrFailDialog = UiEvent.ShowOcrFailDialog.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(showOcrFailDialog, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$emitSupplementSheetEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$emitSupplementSheetEvent$1", f = "MultiPhotoViewModel.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiPhotoViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = MultiPhotoViewModel.this._uiEvent;
                UiEvent.ShowOcrSupplementSheet showOcrSupplementSheet = UiEvent.ShowOcrSupplementSheet.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(showOcrSupplementSheet, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1", f = "MultiPhotoViewModel.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, l = {309, 340, 365, 368, 373, 376, 381, 403}, m = "invokeSuspend", n = {"solveViewModel", "solveViewModel", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "renderProtocol", "timestamp", "solveViewModel", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "curAnswerAIType", "solveViewModel", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "curAnswerAIType", "solveViewModel", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "curAnswerAIType", "cdnUrls", "urlsJson", "solveViewModel", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "curAnswerAIType", "cdnUrls"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $allPaths;
        final /* synthetic */ List<String> $extraPaths;
        final /* synthetic */ String $firstCropPath;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1$1", f = "MultiPhotoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AppResolveDetailViewModelV3 $solveViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00541(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, Continuation<? super C00541> continuation) {
                super(2, continuation);
                this.$solveViewModel = appResolveDetailViewModelV3;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00541(this.$solveViewModel, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$solveViewModel.cleanup();
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1$3", f = "MultiPhotoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nMultiPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPhotoViewModel.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$startSolve$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,682:1\n1#2:683\n*E\n"})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $answerId;
            final /* synthetic */ List<String> $cdnUrls;
            final /* synthetic */ String $curAnswerAIType;
            final /* synthetic */ String $firstCropPath;
            final /* synthetic */ String $questionId;
            final /* synthetic */ AppResolveDetailViewModelV3 $solveViewModel;
            int label;
            final /* synthetic */ MultiPhotoViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(MultiPhotoViewModel multiPhotoViewModel, String str, String str2, String str3, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str4, List<String> list, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = multiPhotoViewModel;
                this.$questionId = str;
                this.$answerId = str2;
                this.$curAnswerAIType = str3;
                this.$solveViewModel = appResolveDetailViewModelV3;
                this.$firstCropPath = str4;
                this.$cdnUrls = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$questionId, this.$answerId, this.$curAnswerAIType, this.$solveViewModel, this.$firstCropPath, this.$cdnUrls, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SolveV9RequestBean solveV9RequestBeanBuildRequestBean = this.this$0.buildRequestBean(this.$questionId, this.$answerId, this.$curAnswerAIType);
                List<String> list = this.$cdnUrls;
                if (!list.isEmpty()) {
                    solveV9RequestBeanBuildRequestBean.setMultiPictureKey(list);
                }
                this.$solveViewModel.setFromScan(this.this$0.getFromScan());
                Boolean isMultipleMode = this.this$0.getIsMultipleMode();
                if (isMultipleMode != null) {
                    this.$solveViewModel.setIsMultipleMode(isMultipleMode.booleanValue());
                }
                this.this$0.ocrRequestStartTime = System.currentTimeMillis();
                this.$solveViewModel.streamSolveV9Data(this.$firstCropPath, null, solveV9RequestBeanBuildRequestBean);
                this.this$0.startObserveSolveEventsBase(this.$solveViewModel, this.$answerId);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$startSolve$1$4", f = "MultiPhotoViewModel.kt", i = {}, l = {404}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MultiPhotoViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(MultiPhotoViewModel multiPhotoViewModel, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = multiPhotoViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow mutableSharedFlow = this.this$0._uiEvent;
                    UiEvent.SolveFailed solveFailed = UiEvent.SolveFailed.INSTANCE;
                    this.label = 1;
                    if (mutableSharedFlow.emit(solveFailed, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, List<String> list2, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$extraPaths = list;
            this.$allPaths = list2;
            this.$firstCropPath = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiPhotoViewModel.this.new AnonymousClass1(this.$extraPaths, this.$allPaths, this.$firstCropPath, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0125 A[Catch: all -> 0x001a, Exception -> 0x0022, TryCatch #1 {Exception -> 0x0022, blocks: (B:10:0x001d, B:15:0x0039, B:75:0x02dd, B:18:0x0056, B:65:0x029b, B:67:0x029f, B:21:0x0072, B:57:0x0266, B:59:0x026d, B:61:0x0276, B:24:0x0089, B:52:0x0246, B:54:0x0250, B:58:0x0269, B:27:0x00a0, B:44:0x01c4, B:46:0x01cc, B:48:0x01f0, B:47:0x01ea, B:30:0x00b1, B:36:0x00d3, B:38:0x0125, B:41:0x0131, B:33:0x00b9), top: B:86:0x000a, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x012e  */
        /* JADX WARN: Code duplicated, block: B:43:0x01c3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x01cc A[Catch: all -> 0x001a, Exception -> 0x0022, TryCatch #1 {Exception -> 0x0022, blocks: (B:10:0x001d, B:15:0x0039, B:75:0x02dd, B:18:0x0056, B:65:0x029b, B:67:0x029f, B:21:0x0072, B:57:0x0266, B:59:0x026d, B:61:0x0276, B:24:0x0089, B:52:0x0246, B:54:0x0250, B:58:0x0269, B:27:0x00a0, B:44:0x01c4, B:46:0x01cc, B:48:0x01f0, B:47:0x01ea, B:30:0x00b1, B:36:0x00d3, B:38:0x0125, B:41:0x0131, B:33:0x00b9), top: B:86:0x000a, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x01ea A[Catch: all -> 0x001a, Exception -> 0x0022, TryCatch #1 {Exception -> 0x0022, blocks: (B:10:0x001d, B:15:0x0039, B:75:0x02dd, B:18:0x0056, B:65:0x029b, B:67:0x029f, B:21:0x0072, B:57:0x0266, B:59:0x026d, B:61:0x0276, B:24:0x0089, B:52:0x0246, B:54:0x0250, B:58:0x0269, B:27:0x00a0, B:44:0x01c4, B:46:0x01cc, B:48:0x01f0, B:47:0x01ea, B:30:0x00b1, B:36:0x00d3, B:38:0x0125, B:41:0x0131, B:33:0x00b9), top: B:86:0x000a, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0242 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x0243  */
        /* JADX WARN: Code duplicated, block: B:54:0x0250 A[Catch: all -> 0x001a, Exception -> 0x0022, TryCatch #1 {Exception -> 0x0022, blocks: (B:10:0x001d, B:15:0x0039, B:75:0x02dd, B:18:0x0056, B:65:0x029b, B:67:0x029f, B:21:0x0072, B:57:0x0266, B:59:0x026d, B:61:0x0276, B:24:0x0089, B:52:0x0246, B:54:0x0250, B:58:0x0269, B:27:0x00a0, B:44:0x01c4, B:46:0x01cc, B:48:0x01f0, B:47:0x01ea, B:30:0x00b1, B:36:0x00d3, B:38:0x0125, B:41:0x0131, B:33:0x00b9), top: B:86:0x000a, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0265 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x0269 A[Catch: all -> 0x001a, Exception -> 0x0022, TryCatch #1 {Exception -> 0x0022, blocks: (B:10:0x001d, B:15:0x0039, B:75:0x02dd, B:18:0x0056, B:65:0x029b, B:67:0x029f, B:21:0x0072, B:57:0x0266, B:59:0x026d, B:61:0x0276, B:24:0x0089, B:52:0x0246, B:54:0x0250, B:58:0x0269, B:27:0x00a0, B:44:0x01c4, B:46:0x01cc, B:48:0x01f0, B:47:0x01ea, B:30:0x00b1, B:36:0x00d3, B:38:0x0125, B:41:0x0131, B:33:0x00b9), top: B:86:0x000a, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0276 A[Catch: all -> 0x001a, Exception -> 0x0022, TryCatch #1 {Exception -> 0x0022, blocks: (B:10:0x001d, B:15:0x0039, B:75:0x02dd, B:18:0x0056, B:65:0x029b, B:67:0x029f, B:21:0x0072, B:57:0x0266, B:59:0x026d, B:61:0x0276, B:24:0x0089, B:52:0x0246, B:54:0x0250, B:58:0x0269, B:27:0x00a0, B:44:0x01c4, B:46:0x01cc, B:48:0x01f0, B:47:0x01ea, B:30:0x00b1, B:36:0x00d3, B:38:0x0125, B:41:0x0131, B:33:0x00b9), top: B:86:0x000a, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0295 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:64:0x0296  */
        /* JADX WARN: Code duplicated, block: B:67:0x029f A[Catch: all -> 0x001a, Exception -> 0x0022, TryCatch #1 {Exception -> 0x0022, blocks: (B:10:0x001d, B:15:0x0039, B:75:0x02dd, B:18:0x0056, B:65:0x029b, B:67:0x029f, B:21:0x0072, B:57:0x0266, B:59:0x026d, B:61:0x0276, B:24:0x0089, B:52:0x0246, B:54:0x0250, B:58:0x0269, B:27:0x00a0, B:44:0x01c4, B:46:0x01cc, B:48:0x01f0, B:47:0x01ea, B:30:0x00b1, B:36:0x00d3, B:38:0x0125, B:41:0x0131, B:33:0x00b9), top: B:86:0x000a, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x02cb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:70:0x02cc  */
        /* JADX WARN: Code duplicated, block: B:73:0x02d4  */
        /* JADX WARN: Code duplicated, block: B:74:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:77:0x0305 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            AppResolveDetailViewModelV3 solveVMV3;
            AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
            String strGenerateQuestionId;
            long jCurrentTimeMillis;
            String str;
            String json;
            String strRenderProtocolForNewSolve;
            SolvedProblem solvedProblem;
            SolveyRepository solvedProblemRepository;
            String str2;
            AppResolveDetailViewModelV3 appResolveDetailViewModelV4;
            String str3;
            String value;
            AnswerAttemptEntity answerAttemptEntity;
            AnswerAttemptDao answerAttemptDao;
            AppResolveDetailViewModelV3 appResolveDetailViewModelV5;
            String str4;
            String str5;
            List listEmptyList;
            Object objQ;
            String str6;
            List list;
            String str7;
            String str8;
            AppResolveDetailViewModelV3 appResolveDetailViewModelV6;
            String json2;
            Object byQuestionId;
            AppResolveDetailViewModelV3 appResolveDetailViewModelV7;
            String str9;
            String str10;
            String str11;
            String str12;
            SolvedProblem solvedProblem2;
            SolveyRepository solvedProblemRepository2;
            List list2;
            MainCoroutineDispatcher main;
            AnonymousClass3 anonymousClass3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            solveVMV3 = App.INSTANCE.getSolveVMV3();
                            MainCoroutineDispatcher main2 = Dispatchers.getMain();
                            C00541 c00541 = new C00541(solveVMV3, null);
                            this.L$0 = solveVMV3;
                            this.label = 1;
                            if (BuildersKt.withContext(main2, c00541, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            appResolveDetailViewModelV3 = solveVMV3;
                            strGenerateQuestionId = AppResolveDetailViewModelV3.INSTANCE.generateQuestionId();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str = strGenerateQuestionId + "#" + jCurrentTimeMillis;
                            MultiPhotoViewModel.this.setCurrentQuestionId(strGenerateQuestionId);
                            MultiPhotoViewModel.this.setCurrentAnswerId(str);
                            MultiPhotoViewModel.this.setCurrentQuestionText(null);
                            FirebaseLogger.INSTANCE.logEvent("Question_RequestOCR", MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, strGenerateQuestionId), TuplesKt.to("answerId", str)}));
                            if (this.$extraPaths.isEmpty()) {
                                json = "";
                            } else {
                                json = GsonUtils.toJson(this.$extraPaths);
                            }
                            String str13 = json;
                            strRenderProtocolForNewSolve = SolveAIModelConfig.INSTANCE.renderProtocolForNewSolve();
                            MultiPhotoViewModel.this.setCurrentRenderProtocol(strRenderProtocolForNewSolve);
                            solvedProblem = new SolvedProblem(strGenerateQuestionId, null, this.$firstCropPath, Boxing.boxLong(jCurrentTimeMillis), null, null, null, null, Boxing.boxInt(-1), Boxing.boxBoolean(true), null, null, null, Boxing.boxBoolean(true), null, null, null, null, null, null, null, null, "v9", null, null, null, null, str13, Boxing.boxInt(this.$allPaths.size()), strRenderProtocolForNewSolve, null, null, null, null, null, -943727374, 7, null);
                            solvedProblemRepository = MultiPhotoViewModel.this.getSolvedProblemRepository();
                            this.L$0 = appResolveDetailViewModelV3;
                            this.L$1 = strGenerateQuestionId;
                            this.L$2 = str;
                            this.L$3 = strRenderProtocolForNewSolve;
                            this.J$0 = jCurrentTimeMillis;
                            this.label = 2;
                            if (solvedProblemRepository.save(solvedProblem, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            long j = jCurrentTimeMillis;
                            str2 = str;
                            appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
                            str3 = strGenerateQuestionId;
                            if (CacheUtil.INSTANCE.isPlusUser()) {
                                SolveAIModelConfig solveAIModelConfig = SolveAIModelConfig.INSTANCE;
                                value = solveAIModelConfig.normalizeRememberedModel(Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue()), solveAIModelConfig.shouldEnableMultiModelForRenderProtocol(strRenderProtocolForNewSolve));
                            } else {
                                value = MoreAIType.Solvely.getValue();
                            }
                            answerAttemptEntity = new AnswerAttemptEntity(0L, str3, str2, null, 0, 1, 0, null, "", null, null, null, null, null, value, j, j, null, 1, 0, null, null, false, null, null, null, 66207369, null);
                            answerAttemptDao = MultiPhotoViewModel.this.getAnswerAttemptDao();
                            this.L$0 = appResolveDetailViewModelV4;
                            this.L$1 = str3;
                            this.L$2 = str2;
                            this.L$3 = value;
                            this.label = 3;
                            if (answerAttemptDao.insertAttempt(answerAttemptEntity, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            appResolveDetailViewModelV5 = appResolveDetailViewModelV4;
                            str4 = str2;
                            str5 = str3;
                            if (this.$extraPaths.isEmpty()) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                MultiPhotoViewModel multiPhotoViewModel = MultiPhotoViewModel.this;
                                List<String> list3 = this.$extraPaths;
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.label = 4;
                                objQ = multiPhotoViewModel.q(list3, this);
                                if (objQ == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                listEmptyList = (List) objQ;
                            }
                            if (listEmptyList.isEmpty()) {
                                str6 = value;
                                list = listEmptyList;
                                str7 = str4;
                                str8 = str5;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV5;
                            } else {
                                json2 = GsonUtils.toJson(listEmptyList);
                                SolveyRepository solvedProblemRepository3 = MultiPhotoViewModel.this.getSolvedProblemRepository();
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.L$4 = listEmptyList;
                                this.L$5 = json2;
                                this.label = 5;
                                byQuestionId = solvedProblemRepository3.getByQuestionId(str5, this);
                                if (byQuestionId == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                appResolveDetailViewModelV7 = appResolveDetailViewModelV5;
                                str9 = str5;
                                str10 = str4;
                                str11 = value;
                                str12 = json2;
                                solvedProblem2 = (SolvedProblem) byQuestionId;
                                if (solvedProblem2 != null) {
                                    List<String> list4 = this.$allPaths;
                                    MultiPhotoViewModel multiPhotoViewModel2 = MultiPhotoViewModel.this;
                                    solvedProblem2.setMultiPhotoImageUrls(str12);
                                    solvedProblem2.setMultiPhotoCount(Boxing.boxInt(list4.size()));
                                    solvedProblemRepository2 = multiPhotoViewModel2.getSolvedProblemRepository();
                                    this.L$0 = appResolveDetailViewModelV7;
                                    this.L$1 = str9;
                                    this.L$2 = str10;
                                    this.L$3 = str11;
                                    this.L$4 = listEmptyList;
                                    this.L$5 = null;
                                    this.label = 6;
                                    if (solvedProblemRepository2.save(solvedProblem2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list2 = listEmptyList;
                                    list = list2;
                                } else {
                                    list = listEmptyList;
                                }
                                str6 = str11;
                                str7 = str10;
                                str8 = str9;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV7;
                            }
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(MultiPhotoViewModel.this, str8, str7, str6, appResolveDetailViewModelV6, this.$firstCropPath, list, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 1:
                            solveVMV3 = (AppResolveDetailViewModelV3) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            appResolveDetailViewModelV3 = solveVMV3;
                            strGenerateQuestionId = AppResolveDetailViewModelV3.INSTANCE.generateQuestionId();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str = strGenerateQuestionId + "#" + jCurrentTimeMillis;
                            MultiPhotoViewModel.this.setCurrentQuestionId(strGenerateQuestionId);
                            MultiPhotoViewModel.this.setCurrentAnswerId(str);
                            MultiPhotoViewModel.this.setCurrentQuestionText(null);
                            FirebaseLogger.INSTANCE.logEvent("Question_RequestOCR", MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, strGenerateQuestionId), TuplesKt.to("answerId", str)}));
                            if (this.$extraPaths.isEmpty()) {
                                json = GsonUtils.toJson(this.$extraPaths);
                            } else {
                                json = "";
                            }
                            String str14 = json;
                            strRenderProtocolForNewSolve = SolveAIModelConfig.INSTANCE.renderProtocolForNewSolve();
                            MultiPhotoViewModel.this.setCurrentRenderProtocol(strRenderProtocolForNewSolve);
                            solvedProblem = new SolvedProblem(strGenerateQuestionId, null, this.$firstCropPath, Boxing.boxLong(jCurrentTimeMillis), null, null, null, null, Boxing.boxInt(-1), Boxing.boxBoolean(true), null, null, null, Boxing.boxBoolean(true), null, null, null, null, null, null, null, null, "v9", null, null, null, null, str14, Boxing.boxInt(this.$allPaths.size()), strRenderProtocolForNewSolve, null, null, null, null, null, -943727374, 7, null);
                            solvedProblemRepository = MultiPhotoViewModel.this.getSolvedProblemRepository();
                            this.L$0 = appResolveDetailViewModelV3;
                            this.L$1 = strGenerateQuestionId;
                            this.L$2 = str;
                            this.L$3 = strRenderProtocolForNewSolve;
                            this.J$0 = jCurrentTimeMillis;
                            this.label = 2;
                            if (solvedProblemRepository.save(solvedProblem, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            long j2 = jCurrentTimeMillis;
                            str2 = str;
                            appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
                            str3 = strGenerateQuestionId;
                            if (CacheUtil.INSTANCE.isPlusUser()) {
                                SolveAIModelConfig solveAIModelConfig2 = SolveAIModelConfig.INSTANCE;
                                value = solveAIModelConfig2.normalizeRememberedModel(Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue()), solveAIModelConfig2.shouldEnableMultiModelForRenderProtocol(strRenderProtocolForNewSolve));
                            } else {
                                value = MoreAIType.Solvely.getValue();
                            }
                            answerAttemptEntity = new AnswerAttemptEntity(0L, str3, str2, null, 0, 1, 0, null, "", null, null, null, null, null, value, j2, j2, null, 1, 0, null, null, false, null, null, null, 66207369, null);
                            answerAttemptDao = MultiPhotoViewModel.this.getAnswerAttemptDao();
                            this.L$0 = appResolveDetailViewModelV4;
                            this.L$1 = str3;
                            this.L$2 = str2;
                            this.L$3 = value;
                            this.label = 3;
                            if (answerAttemptDao.insertAttempt(answerAttemptEntity, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            appResolveDetailViewModelV5 = appResolveDetailViewModelV4;
                            str4 = str2;
                            str5 = str3;
                            if (this.$extraPaths.isEmpty()) {
                                MultiPhotoViewModel multiPhotoViewModel3 = MultiPhotoViewModel.this;
                                List<String> list5 = this.$extraPaths;
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.label = 4;
                                objQ = multiPhotoViewModel3.q(list5, this);
                                if (objQ == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                listEmptyList = (List) objQ;
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (listEmptyList.isEmpty()) {
                                json2 = GsonUtils.toJson(listEmptyList);
                                SolveyRepository solvedProblemRepository4 = MultiPhotoViewModel.this.getSolvedProblemRepository();
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.L$4 = listEmptyList;
                                this.L$5 = json2;
                                this.label = 5;
                                byQuestionId = solvedProblemRepository4.getByQuestionId(str5, this);
                                if (byQuestionId == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                appResolveDetailViewModelV7 = appResolveDetailViewModelV5;
                                str9 = str5;
                                str10 = str4;
                                str11 = value;
                                str12 = json2;
                                solvedProblem2 = (SolvedProblem) byQuestionId;
                                if (solvedProblem2 != null) {
                                    List<String> list6 = this.$allPaths;
                                    MultiPhotoViewModel multiPhotoViewModel4 = MultiPhotoViewModel.this;
                                    solvedProblem2.setMultiPhotoImageUrls(str12);
                                    solvedProblem2.setMultiPhotoCount(Boxing.boxInt(list6.size()));
                                    solvedProblemRepository2 = multiPhotoViewModel4.getSolvedProblemRepository();
                                    this.L$0 = appResolveDetailViewModelV7;
                                    this.L$1 = str9;
                                    this.L$2 = str10;
                                    this.L$3 = str11;
                                    this.L$4 = listEmptyList;
                                    this.L$5 = null;
                                    this.label = 6;
                                    if (solvedProblemRepository2.save(solvedProblem2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list2 = listEmptyList;
                                    list = list2;
                                } else {
                                    list = listEmptyList;
                                }
                                str6 = str11;
                                str7 = str10;
                                str8 = str9;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV7;
                            } else {
                                str6 = value;
                                list = listEmptyList;
                                str7 = str4;
                                str8 = str5;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV5;
                            }
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(MultiPhotoViewModel.this, str8, str7, str6, appResolveDetailViewModelV6, this.$firstCropPath, list, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 2:
                            jCurrentTimeMillis = this.J$0;
                            strRenderProtocolForNewSolve = (String) this.L$3;
                            str = (String) this.L$2;
                            strGenerateQuestionId = (String) this.L$1;
                            appResolveDetailViewModelV3 = (AppResolveDetailViewModelV3) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            long j3 = jCurrentTimeMillis;
                            str2 = str;
                            appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
                            str3 = strGenerateQuestionId;
                            if (CacheUtil.INSTANCE.isPlusUser()) {
                                SolveAIModelConfig solveAIModelConfig3 = SolveAIModelConfig.INSTANCE;
                                value = solveAIModelConfig3.normalizeRememberedModel(Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue()), solveAIModelConfig3.shouldEnableMultiModelForRenderProtocol(strRenderProtocolForNewSolve));
                            } else {
                                value = MoreAIType.Solvely.getValue();
                            }
                            answerAttemptEntity = new AnswerAttemptEntity(0L, str3, str2, null, 0, 1, 0, null, "", null, null, null, null, null, value, j3, j3, null, 1, 0, null, null, false, null, null, null, 66207369, null);
                            answerAttemptDao = MultiPhotoViewModel.this.getAnswerAttemptDao();
                            this.L$0 = appResolveDetailViewModelV4;
                            this.L$1 = str3;
                            this.L$2 = str2;
                            this.L$3 = value;
                            this.label = 3;
                            if (answerAttemptDao.insertAttempt(answerAttemptEntity, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            appResolveDetailViewModelV5 = appResolveDetailViewModelV4;
                            str4 = str2;
                            str5 = str3;
                            if (this.$extraPaths.isEmpty()) {
                                MultiPhotoViewModel multiPhotoViewModel5 = MultiPhotoViewModel.this;
                                List<String> list7 = this.$extraPaths;
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.label = 4;
                                objQ = multiPhotoViewModel5.q(list7, this);
                                if (objQ == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                listEmptyList = (List) objQ;
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (listEmptyList.isEmpty()) {
                                json2 = GsonUtils.toJson(listEmptyList);
                                SolveyRepository solvedProblemRepository5 = MultiPhotoViewModel.this.getSolvedProblemRepository();
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.L$4 = listEmptyList;
                                this.L$5 = json2;
                                this.label = 5;
                                byQuestionId = solvedProblemRepository5.getByQuestionId(str5, this);
                                if (byQuestionId == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                appResolveDetailViewModelV7 = appResolveDetailViewModelV5;
                                str9 = str5;
                                str10 = str4;
                                str11 = value;
                                str12 = json2;
                                solvedProblem2 = (SolvedProblem) byQuestionId;
                                if (solvedProblem2 != null) {
                                    List<String> list8 = this.$allPaths;
                                    MultiPhotoViewModel multiPhotoViewModel6 = MultiPhotoViewModel.this;
                                    solvedProblem2.setMultiPhotoImageUrls(str12);
                                    solvedProblem2.setMultiPhotoCount(Boxing.boxInt(list8.size()));
                                    solvedProblemRepository2 = multiPhotoViewModel6.getSolvedProblemRepository();
                                    this.L$0 = appResolveDetailViewModelV7;
                                    this.L$1 = str9;
                                    this.L$2 = str10;
                                    this.L$3 = str11;
                                    this.L$4 = listEmptyList;
                                    this.L$5 = null;
                                    this.label = 6;
                                    if (solvedProblemRepository2.save(solvedProblem2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list2 = listEmptyList;
                                    list = list2;
                                } else {
                                    list = listEmptyList;
                                }
                                str6 = str11;
                                str7 = str10;
                                str8 = str9;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV7;
                            } else {
                                str6 = value;
                                list = listEmptyList;
                                str7 = str4;
                                str8 = str5;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV5;
                            }
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(MultiPhotoViewModel.this, str8, str7, str6, appResolveDetailViewModelV6, this.$firstCropPath, list, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 3:
                            value = (String) this.L$3;
                            str4 = (String) this.L$2;
                            str5 = (String) this.L$1;
                            appResolveDetailViewModelV5 = (AppResolveDetailViewModelV3) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            if (this.$extraPaths.isEmpty()) {
                                MultiPhotoViewModel multiPhotoViewModel7 = MultiPhotoViewModel.this;
                                List<String> list9 = this.$extraPaths;
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.label = 4;
                                objQ = multiPhotoViewModel7.q(list9, this);
                                if (objQ == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                listEmptyList = (List) objQ;
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (listEmptyList.isEmpty()) {
                                json2 = GsonUtils.toJson(listEmptyList);
                                SolveyRepository solvedProblemRepository6 = MultiPhotoViewModel.this.getSolvedProblemRepository();
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.L$4 = listEmptyList;
                                this.L$5 = json2;
                                this.label = 5;
                                byQuestionId = solvedProblemRepository6.getByQuestionId(str5, this);
                                if (byQuestionId == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                appResolveDetailViewModelV7 = appResolveDetailViewModelV5;
                                str9 = str5;
                                str10 = str4;
                                str11 = value;
                                str12 = json2;
                                solvedProblem2 = (SolvedProblem) byQuestionId;
                                if (solvedProblem2 != null) {
                                    List<String> list10 = this.$allPaths;
                                    MultiPhotoViewModel multiPhotoViewModel8 = MultiPhotoViewModel.this;
                                    solvedProblem2.setMultiPhotoImageUrls(str12);
                                    solvedProblem2.setMultiPhotoCount(Boxing.boxInt(list10.size()));
                                    solvedProblemRepository2 = multiPhotoViewModel8.getSolvedProblemRepository();
                                    this.L$0 = appResolveDetailViewModelV7;
                                    this.L$1 = str9;
                                    this.L$2 = str10;
                                    this.L$3 = str11;
                                    this.L$4 = listEmptyList;
                                    this.L$5 = null;
                                    this.label = 6;
                                    if (solvedProblemRepository2.save(solvedProblem2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list2 = listEmptyList;
                                    list = list2;
                                } else {
                                    list = listEmptyList;
                                }
                                str6 = str11;
                                str7 = str10;
                                str8 = str9;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV7;
                            } else {
                                str6 = value;
                                list = listEmptyList;
                                str7 = str4;
                                str8 = str5;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV5;
                            }
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(MultiPhotoViewModel.this, str8, str7, str6, appResolveDetailViewModelV6, this.$firstCropPath, list, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 4:
                            value = (String) this.L$3;
                            str4 = (String) this.L$2;
                            str5 = (String) this.L$1;
                            appResolveDetailViewModelV5 = (AppResolveDetailViewModelV3) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            objQ = obj;
                            listEmptyList = (List) objQ;
                            if (listEmptyList.isEmpty()) {
                                json2 = GsonUtils.toJson(listEmptyList);
                                SolveyRepository solvedProblemRepository7 = MultiPhotoViewModel.this.getSolvedProblemRepository();
                                this.L$0 = appResolveDetailViewModelV5;
                                this.L$1 = str5;
                                this.L$2 = str4;
                                this.L$3 = value;
                                this.L$4 = listEmptyList;
                                this.L$5 = json2;
                                this.label = 5;
                                byQuestionId = solvedProblemRepository7.getByQuestionId(str5, this);
                                if (byQuestionId == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                appResolveDetailViewModelV7 = appResolveDetailViewModelV5;
                                str9 = str5;
                                str10 = str4;
                                str11 = value;
                                str12 = json2;
                                solvedProblem2 = (SolvedProblem) byQuestionId;
                                if (solvedProblem2 != null) {
                                    List<String> list11 = this.$allPaths;
                                    MultiPhotoViewModel multiPhotoViewModel9 = MultiPhotoViewModel.this;
                                    solvedProblem2.setMultiPhotoImageUrls(str12);
                                    solvedProblem2.setMultiPhotoCount(Boxing.boxInt(list11.size()));
                                    solvedProblemRepository2 = multiPhotoViewModel9.getSolvedProblemRepository();
                                    this.L$0 = appResolveDetailViewModelV7;
                                    this.L$1 = str9;
                                    this.L$2 = str10;
                                    this.L$3 = str11;
                                    this.L$4 = listEmptyList;
                                    this.L$5 = null;
                                    this.label = 6;
                                    if (solvedProblemRepository2.save(solvedProblem2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list2 = listEmptyList;
                                    list = list2;
                                } else {
                                    list = listEmptyList;
                                }
                                str6 = str11;
                                str7 = str10;
                                str8 = str9;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV7;
                            } else {
                                str6 = value;
                                list = listEmptyList;
                                str7 = str4;
                                str8 = str5;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV5;
                            }
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(MultiPhotoViewModel.this, str8, str7, str6, appResolveDetailViewModelV6, this.$firstCropPath, list, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 5:
                            str12 = (String) this.L$5;
                            List list12 = (List) this.L$4;
                            String str15 = (String) this.L$3;
                            String str16 = (String) this.L$2;
                            String str17 = (String) this.L$1;
                            AppResolveDetailViewModelV3 appResolveDetailViewModelV8 = (AppResolveDetailViewModelV3) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            byQuestionId = obj;
                            listEmptyList = list12;
                            str11 = str15;
                            str10 = str16;
                            str9 = str17;
                            appResolveDetailViewModelV7 = appResolveDetailViewModelV8;
                            solvedProblem2 = (SolvedProblem) byQuestionId;
                            if (solvedProblem2 != null) {
                                List<String> list13 = this.$allPaths;
                                MultiPhotoViewModel multiPhotoViewModel10 = MultiPhotoViewModel.this;
                                solvedProblem2.setMultiPhotoImageUrls(str12);
                                solvedProblem2.setMultiPhotoCount(Boxing.boxInt(list13.size()));
                                solvedProblemRepository2 = multiPhotoViewModel10.getSolvedProblemRepository();
                                this.L$0 = appResolveDetailViewModelV7;
                                this.L$1 = str9;
                                this.L$2 = str10;
                                this.L$3 = str11;
                                this.L$4 = listEmptyList;
                                this.L$5 = null;
                                this.label = 6;
                                if (solvedProblemRepository2.save(solvedProblem2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list2 = listEmptyList;
                                list = list2;
                            } else {
                                list = listEmptyList;
                            }
                            str6 = str11;
                            str7 = str10;
                            str8 = str9;
                            appResolveDetailViewModelV6 = appResolveDetailViewModelV7;
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(MultiPhotoViewModel.this, str8, str7, str6, appResolveDetailViewModelV6, this.$firstCropPath, list, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 6:
                            list2 = (List) this.L$4;
                            str11 = (String) this.L$3;
                            str10 = (String) this.L$2;
                            str9 = (String) this.L$1;
                            appResolveDetailViewModelV7 = (AppResolveDetailViewModelV3) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            list = list2;
                            str6 = str11;
                            str7 = str10;
                            str8 = str9;
                            appResolveDetailViewModelV6 = appResolveDetailViewModelV7;
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(MultiPhotoViewModel.this, str8, str7, str6, appResolveDetailViewModelV6, this.$firstCropPath, list, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 7:
                            ResultKt.throwOnFailure(obj);
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        case 8:
                            ResultKt.throwOnFailure(obj);
                            MultiPhotoViewModel.this.isSolving = false;
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e) {
                    LogUtils.INSTANCE.debugInfo("MultiPhotoViewModel", "解题失败: " + e.getMessage());
                    MultiPhotoViewModel.this.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(true));
                    MainCoroutineDispatcher main3 = Dispatchers.getMain();
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(MultiPhotoViewModel.this, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.label = 8;
                    if (BuildersKt.withContext(main3, anonymousClass4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Throwable th) {
                MultiPhotoViewModel.this.isSolving = false;
                throw th;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MultiPhotoViewModel() {
        MutableSharedFlow<UiEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this._uiEvent = mutableSharedFlowMutableSharedFlow$default;
        this.uiEvent = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public final void addPhoto(@NotNull String originalPath) {
        Intrinsics.checkNotNullParameter(originalPath, "originalPath");
        if (!canAddMore()) {
            m(UiEvent.PhotoLimitReached.INSTANCE);
        } else {
            this._photoList.add(new MultiPhotoItem(null, originalPath, null, false, 13, null));
            m(new UiEvent.RefreshThumbnails(true));
        }
    }

    public final void addPhotoAndEdit(@NotNull String originalPath) {
        Intrinsics.checkNotNullParameter(originalPath, "originalPath");
        if (!canAddMore()) {
            m(UiEvent.PhotoLimitReached.INSTANCE);
            return;
        }
        this._photoList.add(new MultiPhotoItem(null, originalPath, null, false, 13, null));
        int size = this._photoList.size() - 1;
        this.isEditMode = true;
        this.selectedIndex = size;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(size, null), 3, (Object) null);
    }

    public final boolean canAddMore() {
        return getPhotoList().size() < 5;
    }

    @Nullable
    public final MultiPhotoItem deletePhoto(int index) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (index < 0 || index >= this._photoList.size() || this._photoList.get(index).isFirstPhoto()) {
            return null;
        }
        MultiPhotoItem multiPhotoItemRemove = this._photoList.remove(index);
        int i = 1;
        if (this.isEditMode) {
            if (index >= this._photoList.size()) {
                index = !this._photoList.isEmpty() ? this._photoList.size() - 1 : -1;
            }
            if (index >= 0) {
                this.selectedIndex = index;
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(index, null), 3, (Object) null);
            } else {
                exitEditMode();
            }
        } else {
            m(new UiEvent.RefreshThumbnails(false, i, defaultConstructorMarker));
        }
        return multiPhotoItemRemove;
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void emitFuzzyEditorEvent(@Nullable String questionText, @NotNull List<String> suggestions) {
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(questionText, suggestions, null), 3, (Object) null);
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void emitOcrFailEvent() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void emitSupplementSheetEvent() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void exitEditMode() {
        this.isEditMode = false;
        this.selectedIndex = -1;
        m(UiEvent.ExitEditMode.INSTANCE);
    }

    @Nullable
    public final String getActiveAnswerId() {
        return getCurrentAnswerId();
    }

    @Nullable
    public final String getActiveQuestionId() {
        return getCurrentQuestionId();
    }

    public final boolean getFromScan() {
        return this.fromScan;
    }

    @NotNull
    public final List<MultiPhotoItem> getPhotoList() {
        return this._photoList;
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryImagePath, reason: from getter */
    public String getFirstCropPath() {
        return this.firstCropPath;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    @NotNull
    public final SharedFlow<UiEvent> getUiEvent() {
        return this.uiEvent;
    }

    public final void handleClose() {
        if (getPhotoList().size() <= 1) {
            m(UiEvent.FinishCanceled.INSTANCE);
        } else {
            m(UiEvent.ShowExitDialog.INSTANCE);
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Close, MapsKt.mapOf(TuplesKt.to("photoCount", Integer.valueOf(getPhotoList().size()))));
    }

    public final void initArgs(@Nullable String originalPath, @Nullable String firstCropPath, boolean fromScan, @Nullable Boolean isMultipleMode) {
        if (this._photoList.isEmpty() && originalPath != null) {
            this.fromScan = fromScan;
            this.isMultipleMode = isMultipleMode;
            this._photoList.add(new MultiPhotoItem(null, originalPath, firstCropPath == null ? originalPath : firstCropPath, true, 1, null));
            m(new UiEvent.RefreshThumbnails(false, 1, null));
        }
    }

    /* JADX INFO: renamed from: isEditMode, reason: from getter */
    public final boolean getIsEditMode() {
        return this.isEditMode;
    }

    @Nullable
    /* JADX INFO: renamed from: isMultipleMode, reason: from getter */
    public final Boolean getIsMultipleMode() {
        return this.isMultipleMode;
    }

    /* JADX INFO: renamed from: isSolving, reason: from getter */
    public final boolean getIsSolving() {
        return this.isSolving;
    }

    public final void m(UiEvent event) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new MultiPhotoViewModel$emitEvent$1(this, event, null), 3, (Object) null);
    }

    public final String n(String name) {
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.endsWith$default(lowerCase, ".webp", false, 2, (Object) null)) {
            return "image/webp";
        }
        if (StringsKt.endsWith$default(lowerCase, ".png", false, 2, (Object) null)) {
            return "image/png";
        }
        return (StringsKt.endsWith$default(lowerCase, ".jpg", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".jpeg", false, 2, (Object) null)) ? "image/jpeg" : "application/octet-stream";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void o(SolveDetailV9Event event) throws NoWhenBranchMatchedException {
        String currentAnswerId;
        String str;
        String currentQuestionId = getCurrentQuestionId();
        if (currentQuestionId == null || (currentAnswerId = getCurrentAnswerId()) == null || (str = this.firstCropPath) == null) {
            return;
        }
        if (event instanceof SolveDetailV9Event.InitEvent) {
            r();
            return;
        }
        if (event instanceof SolveDetailV9Event.OcrEvent) {
            setCurrentQuestionText(((SolveDetailV9Event.OcrEvent) event).getQuestionText());
            if (this.ocrRequestStartTime > 0) {
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_recognition_time, MapsKt.mapOf(new Pair[]{TuplesKt.to("use_time", Long.valueOf(System.currentTimeMillis() - this.ocrRequestStartTime)), TuplesKt.to("isMultiPic", Boolean.TRUE)}));
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_recognition_success);
            Job solveEventJob = getSolveEventJob();
            if (solveEventJob != null) {
                Job.DefaultImpls.cancel$default(solveEventJob, (CancellationException) null, 1, (Object) null);
            }
            setSolveEventJob(null);
            getLoadingChange().getDismissDialog().postValue(Boolean.TRUE);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new MultiPhotoViewModel$handleSolveEvent$1(this, currentQuestionId, currentAnswerId, str, null), 3, (Object) null);
            return;
        }
        if (event instanceof SolveDetailV9Event.ErrorEvent) {
            Job solveEventJob2 = getSolveEventJob();
            if (solveEventJob2 != null) {
                Job.DefaultImpls.cancel$default(solveEventJob2, (CancellationException) null, 1, (Object) null);
            }
            setSolveEventJob(null);
            this.isSolving = false;
            SolveDetailV9Event.ErrorEvent errorEvent = (SolveDetailV9Event.ErrorEvent) event;
            boolean z = errorEvent.getErrorType() == SolveDetailV9Event.ErrorEvent.ErrorType.SERVER_ERROR;
            SolveDetailV9Event.ErrorEvent.ErrorType errorType = errorEvent.getErrorType();
            String contentSection = errorEvent.getContentSection();
            if (contentSection == null) {
                contentSection = String.valueOf(errorEvent.getStatusCode());
            }
            handleOcrFail(errorType, contentSection);
            reportSolveFail(errorEvent.getErrorType(), currentQuestionId, currentAnswerId);
            deleteCurrentOcrData(currentQuestionId, currentAnswerId);
            if (z && shouldHandleFineGrainedOcrError()) {
                OcrErrorCode ocrErrorCodeFromCode = OcrErrorCode.INSTANCE.fromCode(errorEvent.getOcrErrorCode());
                int i = ocrErrorCodeFromCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ocrErrorCodeFromCode.ordinal()];
                if (i != -1) {
                    if (i != 1 && i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    handleFineGrainedOcrError(errorEvent.getOcrErrorCode());
                    return;
                }
            }
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new MultiPhotoViewModel$handleSolveEvent$2(z, this, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void onSolveEventFromBase(@NotNull SolveDetailV9Event event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        o(event);
    }

    public final String p(String md5Hex) {
        String lowerCase = StringsKt.trim(md5Hex).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        byte[] bArr = new byte[lowerCase.length() / 2];
        int i = 0;
        while (i < lowerCase.length()) {
            int i2 = i / 2;
            int i3 = i + 2;
            String strSubstring = lowerCase.substring(i, i3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i2] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            i = i3;
        }
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final Object q(List<String> list, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MultiPhotoViewModel$uploadExtraPhotos$2(list, this, null), continuation);
    }

    public final void r() {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent("Photograph_Upload_Submit");
        if (this.fromScan) {
            firebaseLogger.logEvent(FirebaseEvent.Photograph_TakePhoto_sublit);
        } else {
            firebaseLogger.logEvent(FirebaseEvent.Photograph_Upload_Submit_new);
        }
    }

    public final Object s(File file, String str, String str2, String str3, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MultiPhotoViewModel$uploadOnePresigned$2(file, this, str3, str2, str, null), continuation);
    }

    public final void selectPhoto(int index) {
        if (index < 0 || index >= getPhotoList().size()) {
            return;
        }
        this.isEditMode = true;
        this.selectedIndex = index;
        m(new UiEvent.EnterEditMode(index, getPhotoList().get(index)));
    }

    public final void startSolve() {
        if (this.isSolving) {
            return;
        }
        this.isSolving = true;
        getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.analyzing));
        List<MultiPhotoItem> photoList = getPhotoList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(photoList, 10));
        Iterator<T> it = photoList.iterator();
        while (it.hasNext()) {
            arrayList.add(((MultiPhotoItem) it.next()).getDisplayPath());
        }
        String str = (String) arrayList.get(0);
        this.firstCropPath = str;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(arrayList.size() > 1 ? arrayList.subList(1, arrayList.size()) : CollectionsKt.emptyList(), arrayList, str, null), 2, (Object) null);
    }

    public final void updateCroppedPath(int index, @Nullable String croppedPath) {
        if (index < 0 || index >= this._photoList.size()) {
            return;
        }
        List<MultiPhotoItem> list = this._photoList;
        list.set(index, MultiPhotoItem.copy$default(list.get(index), null, null, croppedPath, false, 11, null));
        m(new UiEvent.RefreshThumbnails(false, 1, null));
    }
}
