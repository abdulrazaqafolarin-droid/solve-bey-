package com.mathsolvenow.panda.ui.detail.v9;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseFragment;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.analytics.VisualAnnotationAnalytics;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.service.JPushReceiverKt;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.service.VisualAnnotationAutoTriggerTracker;
import com.mathsolvenow.panda.app.util.AppReviewManager;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.DevicePerformanceDetector;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.NestedScrollWebView;
import com.mathsolvenow.panda.app.util.TeXViewPreloader;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.ArtMisExplanations;
import com.mathsolvenow.panda.data.model.bean.ArtMoreExplanations;
import com.mathsolvenow.panda.data.model.bean.ArtMoreOptions;
import com.mathsolvenow.panda.data.model.bean.ArtMoreSelectAnswerInfo;
import com.mathsolvenow.panda.data.model.bean.ArtMoreSelectQuestions;
import com.mathsolvenow.panda.data.model.bean.ArtSingleOptions;
import com.mathsolvenow.panda.data.model.bean.ArtSingleSelectAnswerInfo;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderV9Binding;
import com.mathsolvenow.panda.ui.detail.GraphActivity;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import com.mathsolvenow.panda.ui.detail.SolveDetailHelper;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryItem;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity;
import com.mathsolvenow.panda.ui.detail.v9.render.adapter.CompatSolvingEventRenderAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.adapter.HistoryPayloadRenderAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.adapter.LegacySolvingEventRenderAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.adapter.SolvingEventRenderAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.adapter.StreamingSolvingRenderAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapterV4;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMedia;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMeta;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatSolveContentMapper;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.LegacyGraphContentExtractor;
import com.mathsolvenow.panda.ui.detail.v9.render.route.CompatRenderRouteConfig;
import com.mathsolvenow.panda.ui.detail.v9.render.route.HighlightAnnotationRouteConfig;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.detail.v9.render.strategy.HistoryRenderHost;
import com.mathsolvenow.panda.ui.detail.v9.render.strategy.RenderStrategy;
import com.mathsolvenow.panda.ui.detail.v9.render.strategy.RenderStrategyFactory;
import com.mathsolvenow.panda.ui.dialog.ReAnswerBottomSheetDialog;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.dialog.SubmitListener;
import com.mathsolvenow.panda.ui.view.GoodReviewDialogV2;
import com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import me.grantland.widget.AutofitTextView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000À\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ×\u00022\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0006×\u0002Ø\u0002Ù\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0006J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0006J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J3\u0010%\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010!\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u0006J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u000b2\u0006\u0010-\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000b2\u0006\u0010-\u001a\u000200H\u0002¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0004\b4\u0010\u0006J\u0017\u00106\u001a\u00020\u000b2\u0006\u0010-\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u000b2\u0006\u0010-\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000bH\u0002¢\u0006\u0004\b;\u0010\u0006J\u0017\u0010>\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u000bH\u0002¢\u0006\u0004\b@\u0010\u0006J\u0017\u0010A\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010\u001bJ\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bB\u0010\u001bJ\u0019\u0010E\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010I\u001a\u00020\u000b2\b\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bI\u0010JJ\u0013\u0010L\u001a\u00020K*\u00020CH\u0002¢\u0006\u0004\bL\u0010MJ\u0013\u0010O\u001a\u00020N*\u00020GH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020WH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020QH\u0002¢\u0006\u0004\bZ\u0010SJ\u0017\u0010\\\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020[H\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u000bH\u0002¢\u0006\u0004\b^\u0010\u0006J\u0017\u0010`\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020_H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020_H\u0002¢\u0006\u0004\bb\u0010aJ\u000f\u0010c\u001a\u00020\u000bH\u0002¢\u0006\u0004\bc\u0010\u0006J\u000f\u0010d\u001a\u00020\u000bH\u0002¢\u0006\u0004\bd\u0010\u0006J=\u0010h\u001a\u0004\u0018\u00010<2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010f\u001a\u00020e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010g\u001a\u00020'2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u000bH\u0002¢\u0006\u0004\bj\u0010\u0006J\u000f\u0010k\u001a\u00020\u000bH\u0002¢\u0006\u0004\bk\u0010\u0006J\u0017\u0010m\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010o\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020lH\u0002¢\u0006\u0004\bo\u0010nJ\u0017\u0010p\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020lH\u0002¢\u0006\u0004\bp\u0010nJ\u000f\u0010q\u001a\u00020\u000bH\u0002¢\u0006\u0004\bq\u0010\u0006J\u000f\u0010r\u001a\u00020\u000bH\u0002¢\u0006\u0004\br\u0010\u0006J\u000f\u0010s\u001a\u00020\u000bH\u0002¢\u0006\u0004\bs\u0010\u0006J+\u0010x\u001a\u00020\u000b2\u0006\u0010t\u001a\u00020\u00122\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020v0uH\u0002¢\u0006\u0004\bx\u0010yJ5\u0010{\u001a\u00020\u000b2\u0006\u0010t\u001a\u00020\u00122\b\u0010z\u001a\u0004\u0018\u00010\u00122\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020v0uH\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\u0012H\u0002¢\u0006\u0004\b~\u0010\u0015J\u000f\u0010\u007f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u007f\u0010\u0006J%\u0010\u0081\u0001\u001a\u00020\u000b2\u0007\u0010\u0080\u0001\u001a\u00020e2\b\u0010t\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\u000b2\u0007\u0010\u0083\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0015J\u001e\u0010\u0086\u0001\u001a\u00020\u000b2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0005\b\u0086\u0001\u0010\u0015J\u001c\u0010\u0087\u0001\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001c\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008c\u0001\u001a\u00020\u00122\b\u0010\u0083\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u008e\u0001\u0010\u0006J\u001f\u0010\u0090\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020v0\u008f\u0001H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0011\u0010\u0092\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u0006J\u0011\u0010\u0093\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0093\u0001\u0010\u0006J\u0011\u0010\u0094\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0094\u0001\u0010\u0006J\u0012\u0010\u0095\u0001\u001a\u00020$H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0097\u0001\u0010\u0006J\u0011\u0010\u0098\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0098\u0001\u0010\u0006J\u0011\u0010\u0099\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u0006J\u0011\u0010\u009a\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0006Jd\u0010¥\u0001\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u009c\u0001\u001a\u00030\u009b\u00012\b\u0010\u009d\u0001\u001a\u00030\u009b\u00012\b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\n\b\u0002\u0010 \u0001\u001a\u00030\u009e\u00012\n\b\u0002\u0010¢\u0001\u001a\u00030¡\u00012\u0012\b\u0002\u0010¤\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010£\u0001H\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0011\u0010§\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b§\u0001\u0010\u0006J\u0011\u0010¨\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b¨\u0001\u0010\u0006J\u0011\u0010©\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b©\u0001\u0010\u0006J<\u0010¯\u0001\u001a\u00020\u000b2\u000e\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120ª\u00012\u0007\u0010¬\u0001\u001a\u00020\u00122\u000f\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010ª\u0001H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J<\u0010±\u0001\u001a\u00020\u000b2\u000e\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120ª\u00012\u0007\u0010¬\u0001\u001a\u00020\u00122\u000f\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010ª\u0001H\u0002¢\u0006\u0006\b±\u0001\u0010°\u0001J+\u0010²\u0001\u001a\u00020\u000b2\u0007\u0010¬\u0001\u001a\u00020\u00122\u000e\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120ª\u0001H\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001c\u0010¶\u0001\u001a\u00020\u000b2\b\u0010µ\u0001\u001a\u00030´\u0001H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0011\u0010¸\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b¸\u0001\u0010\u0006J5\u0010º\u0001\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020C2\u0006\u0010!\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0007\u0010¹\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J5\u0010¼\u0001\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020G2\u0006\u0010!\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0007\u0010¹\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b¾\u0001\u0010\u0006J\u0011\u0010¿\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b¿\u0001\u0010\u0006J\u0011\u0010À\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\bÀ\u0001\u0010\u0006J\u001d\u0010Â\u0001\u001a\u00030Á\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J$\u0010Ä\u0001\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0012\u0010Æ\u0001\u001a\u00020$H\u0002¢\u0006\u0006\bÆ\u0001\u0010\u0096\u0001J\u001c\u0010Ç\u0001\u001a\u00020$2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J)\u0010É\u0001\u001a\u0004\u0018\u00010\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001c\u0010Ë\u0001\u001a\u00020$2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0006\bË\u0001\u0010È\u0001J*\u0010Î\u0001\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u000e\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120Ì\u0001H\u0002¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J#\u0010Ò\u0001\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010ª\u00012\u0007\u0010Ð\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J#\u0010Ô\u0001\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0005\bÔ\u0001\u0010 J\u0011\u0010Õ\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\bÕ\u0001\u0010\u0006J6\u0010Ö\u0001\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010g\u001a\u00020'2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u001b\u0010Ù\u0001\u001a\u00030Ø\u00012\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u001d\u0010Ü\u0001\u001a\u0004\u0018\u00010<2\u0007\u0010Û\u0001\u001a\u00020<H\u0002¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\u001c\u0010Þ\u0001\u001a\u00020'2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0011\u0010à\u0001\u001a\u00020'H\u0002¢\u0006\u0005\bà\u0001\u0010)R \u0010å\u0001\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R \u0010è\u0001\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bæ\u0001\u0010â\u0001\u001a\u0006\bç\u0001\u0010ä\u0001R \u0010ì\u0001\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bé\u0001\u0010â\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R \u0010ï\u0001\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bí\u0001\u0010â\u0001\u001a\u0006\bî\u0001\u0010\u0096\u0001R \u0010ò\u0001\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bð\u0001\u0010â\u0001\u001a\u0006\bñ\u0001\u0010ä\u0001R\u0017\u0010õ\u0001\u001a\u00020\u00128\u0002X\u0082D¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u0019\u0010ü\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0019\u0010þ\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010û\u0001R\u0019\u0010\u0080\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010û\u0001R\u0019\u0010\u0082\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010û\u0001R\u0019\u0010\u0084\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010û\u0001R\u0019\u0010\u0086\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010û\u0001R\u0019\u0010\u0088\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010û\u0001R)\u0010\u008e\u0002\u001a\u0014\u0012\u000f\u0012\r \u008b\u0002*\u0005\u0018\u00010\u008a\u00020\u008a\u00020\u0089\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0019\u0010\u0090\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010û\u0001R\u0019\u0010\u0092\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010û\u0001R#\u0010\u0097\u0002\u001a\f\u0012\u0005\u0012\u00030\u0094\u0002\u0018\u00010\u0093\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R\u001b\u0010\u009a\u0002\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0019\u0010\u009c\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010ô\u0001R\u001b\u0010\u009f\u0002\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001b\u0010¡\u0002\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010ô\u0001R\u0018\u0010¥\u0002\u001a\u00030¢\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R\u001c\u0010©\u0002\u001a\u0005\u0018\u00010¦\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R!\u0010®\u0002\u001a\u00030ª\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0002\u0010â\u0001\u001a\u0006\b¬\u0002\u0010\u00ad\u0002R!\u0010±\u0002\u001a\u00030ª\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0002\u0010â\u0001\u001a\u0006\b°\u0002\u0010\u00ad\u0002R!\u0010¶\u0002\u001a\u00030²\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0002\u0010â\u0001\u001a\u0006\b´\u0002\u0010µ\u0002R!\u0010»\u0002\u001a\u00030·\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0002\u0010â\u0001\u001a\u0006\b¹\u0002\u0010º\u0002R!\u0010À\u0002\u001a\u00030¼\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0002\u0010â\u0001\u001a\u0006\b¾\u0002\u0010¿\u0002R!\u0010Å\u0002\u001a\u00030Á\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0002\u0010â\u0001\u001a\u0006\bÃ\u0002\u0010Ä\u0002R\u0019\u0010Ç\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010û\u0001R#\u0010Ì\u0002\u001a\f\u0018\u00010È\u0002j\u0005\u0018\u0001`É\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010Ë\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010Í\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010Ï\u0002R#\u0010Ò\u0002\u001a\f\u0018\u00010È\u0002j\u0005\u0018\u0001`É\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010Ë\u0002R\u001a\u0010Ö\u0002\u001a\u0005\u0018\u00010Ó\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÔ\u0002\u0010Õ\u0002¨\u0006Ú\u0002"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9;", "Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptV9ViewModel;", "Lcom/mathsolvenow/panda/databinding/LayoutAnswerAttemptPlaceholderV9Binding;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "(Landroid/os/Bundle;)V", "onResume", "reportCurrentRenderStateForMonitoring", "", "msg", "toAskForMsg", "(Ljava/lang/String;)V", "syncAnnotationEntry", "ensureWebViewVisible", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "solvingData", "renderLegacyStemSolvingResult", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;)V", "streamContent", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "renderLegacyHistoryMarkdownOrGraphQuestion", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)V", "feedbackState", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "media", "", "renderCompatHistoryMarkdownOrGraphQuestion", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Z", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "getCompatRenderMeta", "()Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "onDestroyView", "G2", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "event", "a1", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$QuestionTypeEvent;", "U0", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$QuestionTypeEvent;)V", "W0", "o2", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ThinkingEvent;", "Z0", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ThinkingEvent;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "Y0", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;)V", "x1", "Lorg/json/JSONObject;", "payload", "X1", "(Lorg/json/JSONObject;)V", "m1", "V1", "W1", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "questionSingle", "J1", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "questionMultiple", "H1", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;)V", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "Y2", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;)Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "X2", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;)Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingGraphEvent;", "N1", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingGraphEvent;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionSingleEvent;", "U1", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionSingleEvent;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionMultipleEvent;", "T1", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionMultipleEvent;)V", "O1", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingChartStepsEvent;", "L1", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingChartStepsEvent;)V", "s1", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingMarkdownEvent;", "R1", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingMarkdownEvent;)V", "S1", "R0", "M1", "", V9EventType.ContentSection.QUESTION_TYPE, "meta", "p0", "(Ljava/lang/String;ILcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "a3", "r0", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent;", "S0", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent;)V", "Q0", "X0", "e2", "g2", "b2", "url", "", "", "reportParams", "H2", "(Ljava/lang/String;Ljava/util/Map;)V", "reason", "t1", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "cardStatus", "b1", "A1", "index", "T0", "(ILjava/lang/String;)V", "status", "N0", "initialAnnotationId", "B1", "Z1", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)Ljava/lang/String;", "Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState;", "w1", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState;", "i0", "(Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState;)Ljava/lang/String;", "Y1", "", "I0", "()Ljava/util/Map;", "n1", "l1", "Z2", "r1", "()Z", "P2", "s0", "I2", "d1", "", "from", "to", "", "duration", "startDelay", "Landroid/animation/TimeInterpolator;", "interpolator", "Lkotlin/Function0;", "onEnd", "x0", "(Landroid/view/View;FFJJLandroid/animation/TimeInterpolator;Lkotlin/jvm/functions/Function0;)V", "s2", "p2", "l2", "", "selectedTags", "userInput", "Landroid/net/Uri;", "imageUris", "E1", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "F1", "b3", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "attempt", "P1", "(Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;)V", "t0", "displayModulesJson", "K1", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;)V", "I1", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;)V", "U2", "y1", "c2", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/RenderStrategy;", "q0", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/RenderStrategy;", "m0", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "i2", "j2", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)Z", "o0", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "k2", "", "displayModules", "u1", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/util/Collection;)V", "htmlImagesJson", "Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryItem;", "D1", "(Ljava/lang/String;)Ljava/util/List;", "Q1", "v0", "n0", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadDecision;", "a2", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadDecision;", "rawObject", "w0", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "C0", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "E0", "a", "Lkotlin/Lazy;", "H0", "()Ljava/lang/String;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "A0", "answerId", "c", "B0", "()I", "attemptNo", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "p1", "isLast", "e", "z0", "answerDisplayModel", "f", "Ljava/lang/String;", "TAG", "Lkotlinx/coroutines/Job;", "g", "Lkotlinx/coroutines/Job;", "eventStreamJob", "h", "Z", "isInitialized", "i", "isQuestionVideoCoverPrefetching", "j", "hasLoggedVisualsSectionExpose", CampaignEx.JSON_KEY_AD_K, "hasLoggedAnnotationNotSupportedHidden", "l", "hasLoggedAnnotationEntryExpose", "m", "hasLoggedMultiModelSuccess", "n", "hasLoggedGraphView", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "o", "Landroidx/activity/result/ActivityResultLauncher;", "visualAnnotationLauncher", TtmlNode.TAG_P, "compatShowFollowUpHistory", CampaignEx.JSON_KEY_AD_Q, "isHelpfulSolutionViewExposed", "Landroidx/lifecycle/Observer;", "Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;", CampaignEx.JSON_KEY_AD_R, "Landroidx/lifecycle/Observer;", "pushObserver", "s", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "lastCompatSolvingData", "t", "currentQuestionRenderProtocol", "u", "Ljava/lang/Boolean;", "latestCompatHasThinking", "v", "latestCompatSolveLanguage", "Landroid/os/Handler;", "w", "Landroid/os/Handler;", "mAnimationHandler", "Lcom/mathsolvenow/panda/app/util/TeXViewV4;", "x", "Lcom/mathsolvenow/panda/app/util/TeXViewV4;", "texViewV4", "Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;", "y", "M0", "()Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;", "texBridgeAdapter", "z", "G0", "monitoringTexBridgeAdapter", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper;", "A", "D0", "()Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper;", "compatSolveContentMapper", "Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/StreamingSolvingRenderAdapter;", "B", "L0", "()Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/StreamingSolvingRenderAdapter;", "streamingSolvingRenderAdapter", "Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderAdapter;", "C", "K0", "()Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderAdapter;", "solvingEventRenderAdapter", "Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/HistoryPayloadRenderAdapter;", "D", "F0", "()Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/HistoryPayloadRenderAdapter;", "historyPayloadRenderAdapter", "E", "hasShownBreathingLight", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "F", "Ljava/lang/StringBuilder;", "graphMarkdownContentBuilder", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "G", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "latestGraphDataForCompatStream", "H", "markdownContentBuilder", "Lcom/mathsolvenow/panda/ui/detail/SolveDetailHelper;", "J0", "()Lcom/mathsolvenow/panda/ui/detail/SolveDetailHelper;", "solveHelper", "Companion", "HistoryCompatPayloadRoute", "HistoryCompatPayloadDecision", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3507:1\n1761#2,3:3508\n1563#2:3511\n1634#2,3:3512\n1563#2:3515\n1634#2,3:3516\n1563#2:3519\n1634#2,2:3520\n1563#2:3522\n1634#2,3:3523\n1636#2:3526\n1563#2:3527\n1634#2,2:3528\n1563#2:3530\n1634#2,3:3531\n774#2:3534\n865#2,2:3535\n1563#2:3537\n1634#2,3:3538\n1636#2:3541\n1563#2:3542\n1634#2,3:3543\n1617#2,9:3547\n1869#2:3556\n1870#2:3558\n1626#2:3559\n1869#2,2:3560\n1869#2,2:3562\n1#3:3546\n1#3:3557\n*S KotlinDebug\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9\n*L\n1308#1:3508,3\n1412#1:3511\n1412#1:3512,3\n1419#1:3515\n1419#1:3516,3\n1434#1:3519\n1434#1:3520,2\n1438#1:3522\n1438#1:3523,3\n1434#1:3526\n1449#1:3527\n1449#1:3528,2\n1451#1:3530\n1451#1:3531,3\n1457#1:3534\n1457#1:3535,2\n1457#1:3537\n1457#1:3538,3\n1449#1:3541\n1474#1:3542\n1474#1:3543,3\n1620#1:3547,9\n1620#1:3556\n1620#1:3558\n1620#1:3559\n3055#1:3560,2\n3433#1:3562,2\n1620#1:3557\n*E\n"})
public final class AnswerAttemptFragmentV9 extends BaseFragment<AnswerAttemptV9ViewModel, LayoutAnswerAttemptPlaceholderV9Binding> implements HistoryRenderHost {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy compatSolveContentMapper;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy streamingSolvingRenderAdapter;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy solvingEventRenderAdapter;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy historyPayloadRenderAdapter;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public boolean hasShownBreathingLight;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    public StringBuilder graphMarkdownContentBuilder;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @Nullable
    public RawGraphData latestGraphDataForCompatStream;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @Nullable
    public StringBuilder markdownContentBuilder;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy questionId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.z0
        public final Object invoke() {
            return AnswerAttemptFragmentV9.G1(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy answerId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.c1
        public final Object invoke() {
            return AnswerAttemptFragmentV9.k0(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy attemptNo = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.d1
        public final Object invoke() {
            return Integer.valueOf(AnswerAttemptFragmentV9.l0(this.a));
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy isLast = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.e
        public final Object invoke() {
            return Boolean.valueOf(AnswerAttemptFragmentV9.q1(this.a));
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy answerDisplayModel = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.f
        public final Object invoke() {
            return AnswerAttemptFragmentV9.j0(this.a);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String TAG = SolveyStreamDetailActivityV9.V9_TAG;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Job eventStreamJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isInitialized;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isQuestionVideoCoverPrefetching;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean hasLoggedVisualsSectionExpose;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean hasLoggedAnnotationNotSupportedHidden;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean hasLoggedAnnotationEntryExpose;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean hasLoggedMultiModelSuccess;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean hasLoggedGraphView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> visualAnnotationLauncher;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean compatShowFollowUpHistory;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean isHelpfulSolutionViewExposed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Observer<JPushMessageBean> pushObserver;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public V9SolvingData lastCompatSolvingData;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String currentQuestionRenderProtocol;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Boolean latestCompatHasThinking;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public String latestCompatSolveLanguage;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Handler mAnimationHandler;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TeXViewV4 texViewV4;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy texBridgeAdapter;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy monitoringTexBridgeAdapter;

    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$Companion;", "", "<init>", "()V", "ARG_QID", "", "ARG_ANSWER_ID", "ARG_ANSWER_DISPLAY_MODEL", "ARG_ATTEMPT", "ARG_IS_LAST", "newInstance", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "answerDisplayModel", "attemptNo", "", "isLastPage", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AnswerAttemptFragmentV9 newInstance(@NotNull String questionId, @NotNull String answerId, @NotNull String answerDisplayModel, int attemptNo, boolean isLastPage) {
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            Intrinsics.checkNotNullParameter(answerDisplayModel, "answerDisplayModel");
            AnswerAttemptFragmentV9 answerAttemptFragmentV9 = new AnswerAttemptFragmentV9();
            Bundle bundle = new Bundle();
            bundle.putString("arg_qid", questionId);
            bundle.putString("arg_answer_id", answerId);
            bundle.putString("arg_answer_display_model", answerDisplayModel);
            bundle.putInt("arg_attempt", attemptNo);
            bundle.putBoolean("arg_is_last", isLastPage);
            answerAttemptFragmentV9.setArguments(bundle);
            return answerAttemptFragmentV9;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadRoute;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum HistoryCompatPayloadRoute {
        CHART_COMPONENT,
        MARKDOWN_OR_GRAPH;

        public static final /* synthetic */ EnumEntries d = EnumEntriesKt.enumEntries(d());
    }

    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SolveDetailV9Event.ErrorEvent.ErrorType.values().length];
            try {
                iArr[SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SolveDetailV9Event.ErrorEvent.ErrorType.SERVER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CommonGenerationState.values().length];
            try {
                iArr2[CommonGenerationState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CommonGenerationState.GENERATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CommonGenerationState.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CommonGenerationState.NOT_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CommonGenerationState.NOT_SUPPORTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initView$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initView$2", f = "AnswerAttemptFragmentV9.kt", i = {1}, l = {377, 411}, m = "invokeSuspend", n = {"attempt"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$initView$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3507:1\n1#2:3508\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initView$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initView$2$2", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {411}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ AnswerAttemptFragmentV9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00372(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super C00372> continuation) {
                super(2, continuation);
                this.this$0 = answerAttemptFragmentV9;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00372(this.this$0, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
                    String strH0 = this.this$0.H0();
                    String strA0 = this.this$0.A0();
                    this.label = 1;
                    obj = answerAttemptV9ViewModel.hasAskHistory(strH0, strA0, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptFragmentV9.this.new AnonymousClass2(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:58:0x0148  */
        /* JADX WARN: Code duplicated, block: B:60:0x014b  */
        /* JADX WARN: Code duplicated, block: B:62:0x0152  */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            String solveLanguage;
            AnswerAttemptFragmentV9 answerAttemptFragmentV9;
            AnswerAttemptEntity answerAttemptEntity;
            AnswerAttemptFragmentV9 answerAttemptFragmentV10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean zBooleanValue = false;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!AnswerAttemptFragmentV9.this.isActive()) {
                    return Unit.INSTANCE;
                }
                AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
                String strA0 = AnswerAttemptFragmentV9.this.A0();
                this.label = 1;
                obj = answerAttemptDao.getByAnswerId(strA0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    answerAttemptFragmentV10 = (AnswerAttemptFragmentV9) this.L$2;
                    answerAttemptFragmentV9 = (AnswerAttemptFragmentV9) this.L$1;
                    answerAttemptEntity = (AnswerAttemptEntity) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    } catch (Exception unused) {
                        answerAttemptFragmentV10 = answerAttemptFragmentV9;
                    }
                    answerAttemptFragmentV10.compatShowFollowUpHistory = zBooleanValue;
                    if (!AnswerAttemptFragmentV9.this.isActive()) {
                        return Unit.INSTANCE;
                    }
                    AnswerAttemptFragmentV9.this.I2();
                    if (answerAttemptEntity != null) {
                        AnswerAttemptFragmentV9.this.P1(answerAttemptEntity);
                    }
                    ((LayoutAnswerAttemptPlaceholderV9Binding) AnswerAttemptFragmentV9.this.getMDatabind()).animationLayout.setVisibility(8);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            AnswerAttemptEntity answerAttemptEntity2 = (AnswerAttemptEntity) obj;
            AnswerAttemptFragmentV9 answerAttemptFragmentV11 = AnswerAttemptFragmentV9.this;
            if (answerAttemptEntity2 == null || (solveLanguage = answerAttemptEntity2.getSolveLanguage()) == null || solveLanguage.length() <= 0) {
                solveLanguage = null;
            }
            answerAttemptFragmentV11.latestCompatSolveLanguage = solveLanguage;
            boolean z = answerAttemptEntity2 == null || !SetsKt.setOf(Boxing.boxInt(SolvedProblemStatus.SUCCESS.getValue())).contains(Boxing.boxInt(answerAttemptEntity2.getStatus()));
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(AnswerAttemptFragmentV9.this.TAG, "initView: attempt=" + (answerAttemptEntity2 != null) + ", status=" + (answerAttemptEntity2 != null ? Boxing.boxInt(answerAttemptEntity2.getStatus()) : null) + ", needStream=" + z);
            AnswerAttemptFragmentV9.this.e2();
            AnswerAttemptFragmentV9.this.syncAnnotationEntry();
            ((LayoutAnswerAttemptPlaceholderV9Binding) AnswerAttemptFragmentV9.this.getMDatabind()).animationLayout.setVisibility(0);
            if (!z) {
                answerAttemptFragmentV9 = AnswerAttemptFragmentV9.this;
                try {
                    CoroutineDispatcher io = Dispatchers.getIO();
                    C00372 c00372 = new C00372(AnswerAttemptFragmentV9.this, null);
                    this.L$0 = answerAttemptEntity2;
                    this.L$1 = answerAttemptFragmentV9;
                    this.L$2 = answerAttemptFragmentV9;
                    this.label = 2;
                    Object objWithContext = BuildersKt.withContext(io, c00372, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    answerAttemptFragmentV10 = answerAttemptFragmentV9;
                    answerAttemptEntity = answerAttemptEntity2;
                    obj = objWithContext;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    answerAttemptFragmentV10.compatShowFollowUpHistory = zBooleanValue;
                    if (!AnswerAttemptFragmentV9.this.isActive()) {
                        return Unit.INSTANCE;
                    }
                    AnswerAttemptFragmentV9.this.I2();
                    if (answerAttemptEntity != null) {
                        AnswerAttemptFragmentV9.this.P1(answerAttemptEntity);
                    }
                    ((LayoutAnswerAttemptPlaceholderV9Binding) AnswerAttemptFragmentV9.this.getMDatabind()).animationLayout.setVisibility(8);
                } catch (Exception unused2) {
                    answerAttemptEntity = answerAttemptEntity2;
                    answerAttemptFragmentV10 = answerAttemptFragmentV9;
                }
            } else if (AnswerAttemptFragmentV9.this.p1()) {
                AnswerAttemptFragmentV9.this.I2();
                AnswerAttemptFragmentV9.this.G2();
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Start_Solve_Model, AnswerAttemptFragmentV9.this.I0());
            } else {
                AnswerAttemptFragmentV9.this.I2();
                logUtils.debugInfo(AnswerAttemptFragmentV9.this.TAG, "非最后一页但需要流式，等待数据");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$onResume$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$onResume$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {454, 459}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$onResume$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$onResume$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AnswerAttemptFragmentV9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00381(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super C00381> continuation) {
                super(2, continuation);
                this.this$0 = answerAttemptFragmentV9;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00381(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.G2();
                LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "onResume: Fragment在流式状态，确保事件流监听已启动: answerId=" + this.this$0.A0() + ", isLast=" + this.this$0.p1());
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptFragmentV9.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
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
            if (!AnswerAttemptFragmentV9.this.isActive()) {
                return Unit.INSTANCE;
            }
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            String strA0 = AnswerAttemptFragmentV9.this.A0();
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(strA0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity == null || !SetsKt.setOf(Boxing.boxInt(SolvedProblemStatus.SUCCESS.getValue())).contains(Boxing.boxInt(answerAttemptEntity.getStatus()))) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00381 c00381 = new C00381(AnswerAttemptFragmentV9.this, null);
                this.label = 2;
                if (BuildersKt.withContext(main, c00381, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$syncAnnotationEntry$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$syncAnnotationEntry$1", f = "AnswerAttemptFragmentV9.kt", i = {1}, l = {2197, 2198, 2211}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$syncAnnotationEntry$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$syncAnnotationEntry$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$syncAnnotationEntry$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3507:1\n1#2:3508\n*E\n"})
        public static final class C00411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AnswerAttemptEntity $attempt;
            final /* synthetic */ String $dbStatus;
            final /* synthetic */ boolean $shouldShow;
            final /* synthetic */ String $status;
            int label;
            final /* synthetic */ AnswerAttemptFragmentV9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00411(AnswerAttemptFragmentV9 answerAttemptFragmentV9, boolean z, AnswerAttemptEntity answerAttemptEntity, String str, String str2, Continuation<? super C00411> continuation) {
                super(2, continuation);
                this.this$0 = answerAttemptFragmentV9;
                this.$shouldShow = z;
                this.$attempt = answerAttemptEntity;
                this.$status = str;
                this.$dbStatus = str2;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final Unit c(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str) throws NoWhenBranchMatchedException {
                answerAttemptFragmentV9.N0(str);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00411(this.this$0, this.$shouldShow, this.$attempt, this.$status, this.$dbStatus, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.isActive()) {
                    return Unit.INSTANCE;
                }
                SolveyStreamDetailActivityV9 activity = this.this$0.getActivity();
                SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
                if (!this.$shouldShow || this.$attempt == null) {
                    if (solveyStreamDetailActivityV9 != null) {
                        solveyStreamDetailActivityV9.hideAnnotationEntry(this.this$0.A0());
                    }
                    AnswerAttemptEntity answerAttemptEntity = this.$attempt;
                    if (answerAttemptEntity != null && answerAttemptEntity.getHasHighlightAnnotation() && CommonGenerationState.INSTANCE.fromRaw(this.$dbStatus) == CommonGenerationState.NOT_SUPPORTED && !this.this$0.hasLoggedAnnotationNotSupportedHidden) {
                        this.this$0.hasLoggedAnnotationNotSupportedHidden = true;
                        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                        Map<String, ? extends Object> mapI0 = this.this$0.I0();
                        mapI0.put("annotation_status", this.$dbStatus);
                        Unit unit = Unit.INSTANCE;
                        firebaseLogger.logEvent(FirebaseEvent.annotation_notSupported_hidden, mapI0);
                    }
                } else {
                    if (solveyStreamDetailActivityV9 != null) {
                        String strA0 = this.this$0.A0();
                        String str = this.$status;
                        final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
                        solveyStreamDetailActivityV9.updateAnnotationEntry(strA0, str, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.k1
                            public final Object invoke(Object obj2) {
                                return AnswerAttemptFragmentV9.AnonymousClass1.C00411.c(answerAttemptFragmentV9, (String) obj2);
                            }
                        });
                    }
                    if (!this.this$0.hasLoggedAnnotationEntryExpose) {
                        this.this$0.hasLoggedAnnotationEntryExpose = true;
                        VisualAnnotationAnalytics visualAnnotationAnalytics = VisualAnnotationAnalytics.INSTANCE;
                        String strH0 = this.this$0.H0();
                        String strA1 = this.this$0.A0();
                        AnswerAttemptFragmentV9 answerAttemptFragmentV10 = this.this$0;
                        visualAnnotationAnalytics.logEntryExpose(strH0, strA1, answerAttemptFragmentV10.i0(answerAttemptFragmentV10.w1(this.$status)), this.this$0.I0());
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptFragmentV9.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:43:0x00be  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e4 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            SolvedProblem solvedProblem;
            AnswerAttemptEntity answerAttemptEntity;
            boolean z;
            String visualAnnotationsStatus;
            MainCoroutineDispatcher main;
            C00411 c00411;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    solvedProblem = (SolvedProblem) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    answerAttemptEntity = (AnswerAttemptEntity) obj;
                    String strZ1 = AnswerAttemptFragmentV9.this.Z1(solvedProblem);
                    if (solvedProblem == null && answerAttemptEntity != null && HighlightAnnotationRouteConfig.INSTANCE.shouldEnable(solvedProblem.getQuestionRenderProtocol()) && answerAttemptEntity.getStatus() == SolvedProblemStatus.SUCCESS.getValue() && answerAttemptEntity.getHasHighlightAnnotation()) {
                        Integer multiPhotoCount = solvedProblem.getMultiPhotoCount();
                        z = ((multiPhotoCount != null ? multiPhotoCount.intValue() : 1) > 1 || StringsKt.isBlank(strZ1) || CommonGenerationState.INSTANCE.fromRaw(answerAttemptEntity.getVisualAnnotationsStatus()) == CommonGenerationState.NOT_SUPPORTED) ? false : true;
                    }
                    boolean z2 = z;
                    if (answerAttemptEntity != null) {
                        visualAnnotationsStatus = answerAttemptEntity.getVisualAnnotationsStatus();
                    } else {
                        visualAnnotationsStatus = null;
                    }
                    if (visualAnnotationsStatus == null) {
                        visualAnnotationsStatus = "";
                    }
                    String str = visualAnnotationsStatus;
                    String strResolveDisplayStatus = VisualAnnotationAutoTriggerTracker.INSTANCE.resolveDisplayStatus(AnswerAttemptFragmentV9.this.A0(), str);
                    main = Dispatchers.getMain();
                    c00411 = new C00411(AnswerAttemptFragmentV9.this, z2, answerAttemptEntity, strResolveDisplayStatus, str, null);
                    this.L$0 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(main, c00411, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) AnswerAttemptFragmentV9.this.getMViewModel();
            String strH0 = AnswerAttemptFragmentV9.this.H0();
            this.label = 1;
            obj = answerAttemptV9ViewModel.getProblem(strH0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem = (SolvedProblem) obj;
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            String strA0 = AnswerAttemptFragmentV9.this.A0();
            this.L$0 = solvedProblem;
            this.label = 2;
            obj = answerAttemptDao.getByAnswerId(strA0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            answerAttemptEntity = (AnswerAttemptEntity) obj;
            String strZ2 = AnswerAttemptFragmentV9.this.Z1(solvedProblem);
            if (solvedProblem == null) {
            }
            boolean z3 = z;
            if (answerAttemptEntity != null) {
                visualAnnotationsStatus = answerAttemptEntity.getVisualAnnotationsStatus();
            } else {
                visualAnnotationsStatus = null;
            }
            if (visualAnnotationsStatus == null) {
                visualAnnotationsStatus = "";
            }
            String str2 = visualAnnotationsStatus;
            String strResolveDisplayStatus2 = VisualAnnotationAutoTriggerTracker.INSTANCE.resolveDisplayStatus(AnswerAttemptFragmentV9.this.A0(), str2);
            main = Dispatchers.getMain();
            c00411 = new C00411(AnswerAttemptFragmentV9.this, z3, answerAttemptEntity, strResolveDisplayStatus2, str2, null);
            this.L$0 = null;
            this.label = 3;
            if (BuildersKt.withContext(main, c00411, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AnswerAttemptFragmentV9() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.detail.v9.g
            public final void onActivityResult(Object obj) {
                AnswerAttemptFragmentV9.c3(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.visualAnnotationLauncher = activityResultLauncherRegisterForActivityResult;
        this.currentQuestionRenderProtocol = RenderProtocol.LEGACY_V4;
        this.mAnimationHandler = new Handler(Looper.getMainLooper());
        this.texBridgeAdapter = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.h
            public final Object invoke() {
                return AnswerAttemptFragmentV9.V2(this.a);
            }
        });
        this.monitoringTexBridgeAdapter = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.i
            public final Object invoke() {
                return AnswerAttemptFragmentV9.v1(this.a);
            }
        });
        this.compatSolveContentMapper = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.j
            public final Object invoke() {
                return AnswerAttemptFragmentV9.u0();
            }
        });
        this.streamingSolvingRenderAdapter = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.k
            public final Object invoke() {
                return AnswerAttemptFragmentV9.Q2(this.a);
            }
        });
        this.solvingEventRenderAdapter = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.a1
            public final Object invoke() {
                return AnswerAttemptFragmentV9.v2(this.a);
            }
        });
        this.historyPayloadRenderAdapter = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.b1
            public final Object invoke() {
                return AnswerAttemptFragmentV9.e1(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String A0() {
        Object value = this.answerId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public static final Unit A2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent solvingQuestionSingleEvent) {
        Intrinsics.checkNotNullParameter(solvingQuestionSingleEvent, "event");
        answerAttemptFragmentV9.U1(solvingQuestionSingleEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B0() {
        return ((Number) this.attemptNo.getValue()).intValue();
    }

    public static final Unit B2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent solvingQuestionMultipleEvent) {
        Intrinsics.checkNotNullParameter(solvingQuestionMultipleEvent, "event");
        answerAttemptFragmentV9.T1(solvingQuestionMultipleEvent);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void C1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        answerAttemptFragmentV9.B1(str);
    }

    public static final Unit C2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent solvingMarkdownEvent) {
        Intrinsics.checkNotNullParameter(solvingMarkdownEvent, "event");
        answerAttemptFragmentV9.S1(solvingMarkdownEvent);
        return Unit.INSTANCE;
    }

    public static final Unit D2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingGraphEvent solvingGraphEvent) {
        Intrinsics.checkNotNullParameter(solvingGraphEvent, "event");
        answerAttemptFragmentV9.O1(solvingGraphEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E1(List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
        SolveDetailHelper solveDetailHelperJ0 = J0();
        if (solveDetailHelperJ0 != null) {
            solveDetailHelperJ0.performReAnswer(B0(), A0(), selectedTags, userInput, imageUris, false);
        }
    }

    public static final Unit E2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent solvingChartStepsEvent) {
        Intrinsics.checkNotNullParameter(solvingChartStepsEvent, "event");
        answerAttemptFragmentV9.L1(solvingChartStepsEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F1(List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
        b3(userInput, selectedTags);
        SolveDetailHelper solveDetailHelperJ0 = J0();
        if (solveDetailHelperJ0 != null) {
            solveDetailHelperJ0.performReAnswer(B0(), A0(), selectedTags, userInput, imageUris, true);
        }
    }

    public static final boolean F2(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return answerAttemptFragmentV9.i2();
    }

    public static final String G1(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return answerAttemptFragmentV9.requireArguments().getString("arg_qid", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String H0() {
        Object value = this.questionId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> I0() {
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, H0()), TuplesKt.to("answerPosition", Integer.valueOf(B0())), TuplesKt.to("answerId", A0())});
        Boolean isMultipleMode = App.INSTANCE.getSolveVMV3().getIsMultipleMode();
        if (isMultipleMode != null) {
            mapMutableMapOf.put(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
        }
        return mapMutableMapOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void I2() {
        if (isActive() && ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.getVisibility() == 0) {
            if (r1()) {
                d1();
                return;
            }
            final AutofitTextView autofitTextView = ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).tvSolveAnimation;
            Intrinsics.checkNotNullExpressionValue(autofitTextView, "tvSolveAnimation");
            this.mAnimationHandler.removeCallbacksAndMessages(null);
            autofitTextView.setVisibility(0);
            autofitTextView.setText(R.string.analyzing_question_concepts);
            autofitTextView.setAlpha(1.0f);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.l
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragmentV9.J2(this.a, autofitTextView);
                }
            }, 1330L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.m
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragmentV9.K2(autofitTextView, this);
                }
            }, 1670L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.n
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragmentV9.L2(this.a, autofitTextView);
                }
            }, 3800L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.p
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragmentV9.M2(autofitTextView, this);
                }
            }, 4130L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.q
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragmentV9.N2(this.a, autofitTextView);
                }
            }, 6630L);
        }
    }

    private final SolveDetailHelper J0() {
        SolveDetailHelper activity = getActivity();
        if (activity instanceof SolveDetailHelper) {
            return activity;
        }
        return null;
    }

    public static final void J2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, AutofitTextView autofitTextView) {
        y0(answerAttemptFragmentV9, autofitTextView, 1.0f, 0.0f, 340L, 0L, null, null, 112, null);
    }

    public static final void K2(AutofitTextView autofitTextView, AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        autofitTextView.setText(R.string.understanding_your_question);
        y0(answerAttemptFragmentV9, autofitTextView, 0.0f, 1.0f, 340L, 0L, null, null, 112, null);
    }

    public static final void L2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, AutofitTextView autofitTextView) {
        y0(answerAttemptFragmentV9, autofitTextView, 1.0f, 0.0f, 330L, 0L, null, null, 112, null);
    }

    public static final void M2(AutofitTextView autofitTextView, AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        autofitTextView.setText(R.string.finding_the_best_explanations_for_you);
        y0(answerAttemptFragmentV9, autofitTextView, 0.0f, 1.0f, 340L, 0L, null, null, 112, null);
    }

    public static final void N2(final AnswerAttemptFragmentV9 answerAttemptFragmentV9, AutofitTextView autofitTextView) {
        y0(answerAttemptFragmentV9, autofitTextView, 1.0f, 0.0f, 370L, 0L, null, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.t0
            public final Object invoke() {
                return AnswerAttemptFragmentV9.O2(this.a);
            }
        }, 48, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit O0(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "clickedStatus");
        answerAttemptFragmentV9.N0(str);
        return Unit.INSTANCE;
    }

    public static final Unit O2(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        answerAttemptFragmentV9.I2();
        return Unit.INSTANCE;
    }

    public static final Unit P0(AnswerAttemptFragmentV9 answerAttemptFragmentV9, boolean z) {
        if (!answerAttemptFragmentV9.isActive()) {
            return Unit.INSTANCE;
        }
        answerAttemptFragmentV9.syncAnnotationEntry();
        return Unit.INSTANCE;
    }

    public static final StreamingSolvingRenderAdapter Q2(final AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return new StreamingSolvingRenderAdapter(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.u0
            public final Object invoke() {
                return Boolean.valueOf(AnswerAttemptFragmentV9.R2(this.a));
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.w0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.S2(this.a, (V9SolvingData) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.x0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.T2(this.a, (V9SolvingData) obj);
            }
        });
    }

    public static final boolean R2(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return answerAttemptFragmentV9.i2();
    }

    public static final Unit S2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9SolvingData v9SolvingData) {
        Intrinsics.checkNotNullParameter(v9SolvingData, DataSchemeDataSource.SCHEME_DATA);
        answerAttemptFragmentV9.W1(v9SolvingData);
        return Unit.INSTANCE;
    }

    public static final Unit T2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9SolvingData v9SolvingData) {
        Intrinsics.checkNotNullParameter(v9SolvingData, DataSchemeDataSource.SCHEME_DATA);
        answerAttemptFragmentV9.V1(v9SolvingData);
        return Unit.INSTANCE;
    }

    public static final void V0(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.QuestionTypeEvent questionTypeEvent) throws JSONException {
        if (answerAttemptFragmentV9.isActive()) {
            answerAttemptFragmentV9.W0(questionTypeEvent);
        }
    }

    public static final TexBridgeAdapterV4 V2(final AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return new TexBridgeAdapterV4(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.b0
            public final Object invoke() {
                return AnswerAttemptFragmentV9.W2(this.a);
            }
        });
    }

    public static final TeXViewV4 W2(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return answerAttemptFragmentV9.texViewV4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b3(String userInput, List<String> selectedTags) {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragmentV9$uploadUserFeedBack$1(this, selectedTags, userInput, null), 3, (Object) null);
    }

    public static final Unit c1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, boolean z) {
        if (!answerAttemptFragmentV9.isActive()) {
            return Unit.INSTANCE;
        }
        if (z) {
            ToastUtils.showShort(R.string.video_card_4);
            answerAttemptFragmentV9.Y1();
        } else {
            ToastUtils.showShort(StringUtils.getString(R.string.solvely_fail), new Object[0]);
        }
        return Unit.INSTANCE;
    }

    public static final void c3(AnswerAttemptFragmentV9 answerAttemptFragmentV9, ActivityResult activityResult) {
        TeXViewV4 teXViewV4;
        Intrinsics.checkNotNullParameter(activityResult, "result");
        Intent data = activityResult.getData();
        String stringExtra = data != null ? data.getStringExtra(VisualAnnotationFullscreenActivity.RESULT_SELECTED_ANNOTATION_ID) : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (StringsKt.isBlank(stringExtra) || (teXViewV4 = answerAttemptFragmentV9.texViewV4) == null) {
            return;
        }
        teXViewV4.selectAnnotation(stringExtra, false);
    }

    public static final void d2(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        if (answerAttemptFragmentV9.isActive()) {
            LifecycleOwner viewLifecycleOwner = answerAttemptFragmentV9.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1(answerAttemptFragmentV9, null), 2, (Object) null);
        }
    }

    public static final HistoryPayloadRenderAdapter e1(final AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return new HistoryPayloadRenderAdapter(new AnswerAttemptFragmentV9$historyPayloadRenderAdapter$2$1(answerAttemptFragmentV9, null), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.n0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AnswerAttemptFragmentV9.f1(this.a, (SolvedProblem) obj));
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.o0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.g1(this.a, (V9QuestionSingleData) obj);
            }
        }, new Function4() { // from class: com.mathsolvenow.panda.ui.detail.v9.p0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return AnswerAttemptFragmentV9.h1(this.a, (V9QuestionSingleData) obj, (String) obj2, (SolvedProblem) obj3, (String) obj4);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.q0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.i1(this.a, (V9QuestionMultipleData) obj);
            }
        }, new Function4() { // from class: com.mathsolvenow.panda.ui.detail.v9.r0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return AnswerAttemptFragmentV9.j1(this.a, (V9QuestionMultipleData) obj, (String) obj2, (SolvedProblem) obj3, (String) obj4);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.detail.v9.s0
            public final Object invoke(Object obj, Object obj2) {
                return AnswerAttemptFragmentV9.k1(this.a, (HistoryAttemptPayload) obj, (SolvedProblem) obj2);
            }
        });
    }

    public static final boolean f1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolvedProblem solvedProblem) {
        return answerAttemptFragmentV9.j2(solvedProblem);
    }

    public static final void f2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, JPushMessageBean jPushMessageBean) {
        Intrinsics.checkNotNullParameter(jPushMessageBean, "message");
        if (answerAttemptFragmentV9.isActive()) {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(answerAttemptFragmentV9.TAG, "收到推送事件，中断 flow 并从历史记录读取: questionId=" + jPushMessageBean.getExtras().getQuestionId() + ", answerId=" + jPushMessageBean.getExtras().getAnswerId());
            if (Intrinsics.areEqual(jPushMessageBean.getExtras().getQuestionId(), answerAttemptFragmentV9.H0())) {
                logUtils.debugInfo(answerAttemptFragmentV9.TAG, "收到推送事件，中断 flow 并从历史记录读取: questionId=" + jPushMessageBean.getExtras().getQuestionId() + ", answerId=" + jPushMessageBean.getExtras().getAnswerId());
                Job job = answerAttemptFragmentV9.eventStreamJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                answerAttemptFragmentV9.eventStreamJob = null;
                LifecycleOwner viewLifecycleOwner = answerAttemptFragmentV9.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$setupPushObserver$2$1(answerAttemptFragmentV9, null), 2, (Object) null);
            }
        }
    }

    public static final Unit g1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9QuestionSingleData v9QuestionSingleData) throws JSONException {
        Intrinsics.checkNotNullParameter(v9QuestionSingleData, DataSchemeDataSource.SCHEME_DATA);
        answerAttemptFragmentV9.J1(v9QuestionSingleData);
        return Unit.INSTANCE;
    }

    public static final Unit h1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9QuestionSingleData v9QuestionSingleData, String str, SolvedProblem solvedProblem, String str2) {
        Intrinsics.checkNotNullParameter(v9QuestionSingleData, DataSchemeDataSource.SCHEME_DATA);
        Intrinsics.checkNotNullParameter(str, "feedbackState");
        Intrinsics.checkNotNullParameter(str2, "displayModulesJson");
        answerAttemptFragmentV9.K1(v9QuestionSingleData, str, solvedProblem, str2);
        return Unit.INSTANCE;
    }

    public static final Unit h2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (!answerAttemptFragmentV9.isActive()) {
            return Unit.INSTANCE;
        }
        answerAttemptFragmentV9.b2();
        return Unit.INSTANCE;
    }

    public static final Unit i1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9QuestionMultipleData v9QuestionMultipleData) throws JSONException {
        Intrinsics.checkNotNullParameter(v9QuestionMultipleData, DataSchemeDataSource.SCHEME_DATA);
        answerAttemptFragmentV9.H1(v9QuestionMultipleData);
        return Unit.INSTANCE;
    }

    public static final String j0(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        Bundle bundleRequireArguments = answerAttemptFragmentV9.requireArguments();
        MoreAIType moreAIType = MoreAIType.Solvely;
        String string = bundleRequireArguments.getString("arg_answer_display_model", moreAIType.getValue());
        return string == null ? moreAIType.getValue() : string;
    }

    public static final Unit j1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9QuestionMultipleData v9QuestionMultipleData, String str, SolvedProblem solvedProblem, String str2) {
        Intrinsics.checkNotNullParameter(v9QuestionMultipleData, DataSchemeDataSource.SCHEME_DATA);
        Intrinsics.checkNotNullParameter(str, "feedbackState");
        Intrinsics.checkNotNullParameter(str2, "displayModulesJson");
        answerAttemptFragmentV9.I1(v9QuestionMultipleData, str, solvedProblem, str2);
        return Unit.INSTANCE;
    }

    public static final String k0(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return answerAttemptFragmentV9.requireArguments().getString("arg_answer_id", "");
    }

    public static final Unit k1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, HistoryAttemptPayload historyAttemptPayload, SolvedProblem solvedProblem) {
        Intrinsics.checkNotNullParameter(historyAttemptPayload, "payload");
        RenderStrategy renderStrategyQ0 = answerAttemptFragmentV9.q0(solvedProblem);
        if (historyAttemptPayload.getSolvingData() != null) {
            renderStrategyQ0.renderHistorySolvingData(answerAttemptFragmentV9.m0(historyAttemptPayload.getSolvingData(), solvedProblem), historyAttemptPayload.getFeedbackState(), answerAttemptFragmentV9.o0(solvedProblem, historyAttemptPayload.getDisplayModulesJson()), answerAttemptFragmentV9.C0(solvedProblem));
        } else {
            renderStrategyQ0.renderHistoryFallback(historyAttemptPayload.getStreamContent(), solvedProblem, historyAttemptPayload.getFeedbackState(), answerAttemptFragmentV9.o0(solvedProblem, historyAttemptPayload.getDisplayModulesJson()));
        }
        return Unit.INSTANCE;
    }

    public static final int l0(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return answerAttemptFragmentV9.requireArguments().getInt("arg_attempt", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l1() {
        Z2();
        if (r1()) {
            AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String str = appearanceManager.isDarkMode(contextRequireContext) ? "lottie/multi_model_verification_black.json" : "lottie/multi_model_verification_light.json";
            try {
                ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).solveAnimationView.setAnimation(str);
                ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).solveAnimationView.setRepeatCount(-1);
                ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).solveAnimationView.playAnimation();
                LogUtils.INSTANCE.debugInfo(this.TAG, "MultiModel 使用 iOS 专用 Lottie: " + str);
                return;
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "设置 MultiModel Lottie 失败，回退普通动画: " + e.getMessage());
            }
        }
        if (DevicePerformanceDetector.INSTANCE.isLowEndDevice()) {
            try {
                ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).solveAnimationView.setAnimation("lottie/ask_message_loading.json");
                ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).solveAnimationView.setRepeatCount(-1);
                LogUtils.INSTANCE.debugInfo(this.TAG, "低端设备，使用轻量级 Lottie");
            } catch (Exception e2) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "设置轻量级 Lottie 失败: " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l2() {
        if (isActive()) {
            SolveDetailHelper solveDetailHelperJ0 = J0();
            int i = (solveDetailHelperJ0 != null ? solveDetailHelperJ0.getAttemptCount() : 1) > 2 ? 2 : 1;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ReAnswerBottomSheetDialog.INSTANCE.show(activity, H0(), A0(), i, new SubmitListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$showFeedBackDialog$1$1
                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.E1(selectedTags, userInput, imageUris);
                    }

                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onSubmitAndReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.F1(selectedTags, userInput, imageUris);
                    }

                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onSubmitOnly(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.b3(userInput, selectedTags);
                    }
                }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.k0
                    public final Object invoke() {
                        return AnswerAttemptFragmentV9.m2();
                    }
                }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.v0
                    public final Object invoke() {
                        return AnswerAttemptFragmentV9.n2();
                    }
                });
            }
        }
    }

    public static final Unit m2() {
        return Unit.INSTANCE;
    }

    public static final Unit n2() {
        return Unit.INSTANCE;
    }

    public static final void o1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Boolean bool) throws JSONException {
        if (answerAttemptFragmentV9.isActive()) {
            boolean zIsPlusUser = CacheUtil.INSTANCE.isPlusUser();
            TeXViewV4 teXViewV4 = answerAttemptFragmentV9.texViewV4;
            if (teXViewV4 != null) {
                teXViewV4.createUpgradeVip(!zIsPlusUser);
            }
        }
    }

    private final void o2() throws JSONException {
        if (!isActive()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Fragment未准备好，无法显示呼吸灯");
            return;
        }
        if (!i2()) {
            TeXViewV4 teXViewV4 = this.texViewV4;
            if (teXViewV4 != null) {
                teXViewV4.showFinalAnswerBreathingLight();
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "显示 final answer 区域和呼吸灯（WebView）");
            return;
        }
        M0().ensureCompatPageLoaded();
        CompatRenderMeta compatRenderMetaE0 = E0();
        CompatRenderMeta compatRenderMetaCopy = compatRenderMetaE0.copy((130559 & 1) != 0 ? compatRenderMetaE0.darkMode : false, (130559 & 2) != 0 ? compatRenderMetaE0.language : null, (130559 & 4) != 0 ? compatRenderMetaE0.uiLanguage : null, (130559 & 8) != 0 ? compatRenderMetaE0.containerWidth : 0, (130559 & 16) != 0 ? compatRenderMetaE0.isStreamDone : false, (130559 & 32) != 0 ? compatRenderMetaE0.experimentTags : null, (130559 & 64) != 0 ? compatRenderMetaE0.isVisualAnnotation : false, (130559 & 128) != 0 ? compatRenderMetaE0.isMultiModel : false, (130559 & 256) != 0 ? compatRenderMetaE0.hasThinking : Boolean.TRUE, (130559 & 512) != 0 ? compatRenderMetaE0.feedbackState : null, (130559 & 1024) != 0 ? compatRenderMetaE0.showFollowUpHistory : false, (130559 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? compatRenderMetaE0.renderProtocol : null, (130559 & 4096) != 0 ? compatRenderMetaE0.legacyCompatMode : false, (130559 & 8192) != 0 ? compatRenderMetaE0.componentTabsInH5 : false, (130559 & 16384) != 0 ? compatRenderMetaE0.isAITutorV2EnterEnable : false, (130559 & 32768) != 0 ? compatRenderMetaE0.aitutorEntryDismissed : false, (130559 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? compatRenderMetaE0.showUpgradeVip : false);
        M0().renderCompatStreamSolveContent(D0().fromFinalAnswerPlaceholder(compatRenderMetaCopy));
        LogUtils.INSTANCE.debugInfo(this.TAG, "compat thinking 阶段发送 FinalAnswer 占位: answerId=" + A0() + ", isMultiModel=" + compatRenderMetaCopy.isMultiModel() + ", hasThinking=" + compatRenderMetaCopy.getHasThinking());
    }

    private final void p2() {
        if (getActivity() == null || !isActive()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Activity is finishing or destroyed, skip showing Google review dialog");
            return;
        }
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                AppReviewManager appReviewManager = new AppReviewManager(activity);
                LogUtils.INSTANCE.debugInfo(this.TAG, "appReviewManager onClick");
                appReviewManager.launchReviewFlow(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.x
                    public final Object invoke() {
                        return AnswerAttemptFragmentV9.q2(this.a);
                    }
                }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.y
                    public final Object invoke(Object obj) {
                        return AnswerAttemptFragmentV9.r2(this.a, (Exception) obj);
                    }
                });
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "显示谷歌评分失败: " + e.getMessage());
        }
    }

    public static final boolean q1(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return answerAttemptFragmentV9.requireArguments().getBoolean("arg_is_last", true);
    }

    public static final Unit q2(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "appReviewManager success");
        return Unit.INSTANCE;
    }

    public static final Unit r2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "Error launching review flow exception:" + exc);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0() {
        if (this.isHelpfulSolutionViewExposed || !App.INSTANCE.getSolveVMV3().getFromScan()) {
            return;
        }
        this.isHelpfulSolutionViewExposed = true;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragmentV9$checkHelpfulSolutionViewExposure$1(this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s2() {
        FragmentActivity activity;
        try {
            if (getActivity() == null || !isActive() || (activity = getActivity()) == null) {
                return;
            }
            GoodReviewDialogV2 goodReviewDialogV2 = new GoodReviewDialogV2(activity);
            GoodReviewDialogV2.setTitle$default(goodReviewDialogV2, getString(R.string.enjoy_solvely), null, 2, null).setActionButton(getString(R.string.submit), new Function3() { // from class: com.mathsolvenow.panda.ui.detail.v9.v
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AnswerAttemptFragmentV9.t2(this.a, (String) obj, (List) obj2, ((Integer) obj3).intValue());
                }
            });
            goodReviewDialogV2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.w
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    AnswerAttemptFragmentV9.u2(this.a, dialogInterface);
                }
            });
            goodReviewDialogV2.show();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "显示评价弹窗失败: " + e.getMessage());
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Map<String, ? extends Object> mapI0 = I0();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            mapI0.put("error", message);
            Unit unit = Unit.INSTANCE;
            firebaseLogger.logEvent("review_dialog_show_error", mapI0);
        }
    }

    public static final Unit t2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, List list, int i) {
        Intrinsics.checkNotNullParameter(str, "feedback");
        Intrinsics.checkNotNullParameter(list, "selectedTags");
        if (i == 5) {
            answerAttemptFragmentV9.p2();
        }
        if (str.length() > 0 || !list.isEmpty()) {
            LifecycleOwner viewLifecycleOwner = answerAttemptFragmentV9.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragmentV9$showReviewDialog$1$1$1(answerAttemptFragmentV9, list, str, i, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static final CompatSolveContentMapper u0() {
        return new CompatSolveContentMapper();
    }

    public static final void u2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, DialogInterface dialogInterface) {
        FirebaseLogger.INSTANCE.logEvent("Rate_Popup_Viewed", answerAttemptFragmentV9.I0());
        CacheUtil.INSTANCE.setLastShowGoodeReviewTime(System.currentTimeMillis());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$monitoringTexBridgeAdapter$2$1] */
    public static final AnswerAttemptFragmentV9$monitoringTexBridgeAdapter$2$1 v1(final AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return new TexBridgeAdapter() { // from class: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$monitoringTexBridgeAdapter$2$1
            @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
            public void ensureCompatPageLoaded() {
                this.a.M0().ensureCompatPageLoaded();
            }

            @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
            public void notifyStreamDone() {
                this.a.M0().notifyStreamDone();
            }

            @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
            public void renderCompatHistorySolveContent(JSONObject jSONObject, boolean z) {
                TexBridgeAdapter.DefaultImpls.renderCompatHistorySolveContent(this, jSONObject, z);
            }

            @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
            public void renderCompatStreamSolveContent(JSONObject jSONObject, boolean z) {
                TexBridgeAdapter.DefaultImpls.renderCompatStreamSolveContent(this, jSONObject, z);
            }

            @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
            public void renderCompatHistorySolveContent(JSONObject solveContent) {
                Intrinsics.checkNotNullParameter(solveContent, "solveContent");
                this.a.M0().renderCompatHistorySolveContent(solveContent, true);
            }

            @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
            public void renderCompatStreamSolveContent(JSONObject solveContent) {
                Intrinsics.checkNotNullParameter(solveContent, "solveContent");
                this.a.M0().renderCompatStreamSolveContent(solveContent, true);
            }
        };
    }

    public static final SolvingEventRenderAdapter v2(final AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        return new SolvingEventRenderAdapter(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.m0
            public final Object invoke() {
                return Boolean.valueOf(AnswerAttemptFragmentV9.F2(this.a));
            }
        }, new LegacySolvingEventRenderAdapter(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.c0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.w2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.d0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.x2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.e0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.y2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingGraphEvent) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.f0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.z2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent) obj);
            }
        }), new CompatSolvingEventRenderAdapter(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.g0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.A2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.h0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.B2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.i0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.C2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.j0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.D2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingGraphEvent) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.l0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.E2(this.a, (SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent) obj);
            }
        }));
    }

    public static final Unit w2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent solvingQuestionSingleEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(solvingQuestionSingleEvent, "event");
        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "收到SolvingQuestionSingleEvent（文科单题）");
        answerAttemptFragmentV9.J1(solvingQuestionSingleEvent.getQuestionSingle().getData());
        return Unit.INSTANCE;
    }

    private final void x0(View view, float from, float to, long duration, long startDelay, TimeInterpolator interpolator, final Function0<Unit> onEnd) {
        view.setAlpha(from);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, from, to);
        objectAnimatorOfFloat.setDuration(duration);
        objectAnimatorOfFloat.setStartDelay(startDelay);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        if (onEnd != null) {
            objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$fadeToAlpha$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onEnd.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
        }
        objectAnimatorOfFloat.start();
    }

    public static final Unit x2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent solvingQuestionMultipleEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(solvingQuestionMultipleEvent, "event");
        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "收到SolvingQuestionMultipleEvent（文科多题）");
        answerAttemptFragmentV9.H1(solvingQuestionMultipleEvent.getQuestionMultiple().getData());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y0(AnswerAttemptFragmentV9 answerAttemptFragmentV9, View view, float f, float f2, long j, long j2, TimeInterpolator timeInterpolator, Function0 function0, int i, Object obj) {
        answerAttemptFragmentV9.x0(view, f, f2, j, (i & 16) != 0 ? 0L : j2, (i & 32) != 0 ? new PathInterpolator(0.4f, 0.0f, 0.8f, 1.0f) : timeInterpolator, (i & 64) != 0 ? null : function0);
    }

    public static final Unit y2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingGraphEvent solvingGraphEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(solvingGraphEvent, "event");
        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "收到SolvingGraphEvent（旧版画图题）");
        answerAttemptFragmentV9.N1(solvingGraphEvent);
        return Unit.INSTANCE;
    }

    private final String z0() {
        return (String) this.answerDisplayModel.getValue();
    }

    public static final void z1(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        SolveDetailHelper solveDetailHelperJ0;
        if (answerAttemptFragmentV9.isActive() && (solveDetailHelperJ0 = answerAttemptFragmentV9.J0()) != null) {
            solveDetailHelperJ0.resetPagerHeightForFragment(answerAttemptFragmentV9.A0());
        }
    }

    public static final Unit z2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent solvingMarkdownEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(solvingMarkdownEvent, "event");
        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "收到SolvingMarkdownEvent（Others题型）");
        answerAttemptFragmentV9.R1(solvingMarkdownEvent);
        return Unit.INSTANCE;
    }

    public final void A1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$openHtmlVideoUrl$1(this, null), 2, (Object) null);
    }

    public final void B1(String initialAnnotationId) {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1(this, initialAnnotationId, null), 2, (Object) null);
    }

    public final CompatRenderMeta C0(SolvedProblem problem) {
        String questionRenderProtocol;
        String str = (problem == null || (questionRenderProtocol = problem.getQuestionRenderProtocol()) == null) ? this.currentQuestionRenderProtocol : questionRenderProtocol;
        CompatRenderMeta compatRenderMeta = getCompatRenderMeta();
        return compatRenderMeta.copy((130559 & 1) != 0 ? compatRenderMeta.darkMode : false, (130559 & 2) != 0 ? compatRenderMeta.language : null, (130559 & 4) != 0 ? compatRenderMeta.uiLanguage : null, (130559 & 8) != 0 ? compatRenderMeta.containerWidth : 0, (130559 & 16) != 0 ? compatRenderMeta.isStreamDone : false, (130559 & 32) != 0 ? compatRenderMeta.experimentTags : null, (130559 & 64) != 0 ? compatRenderMeta.isVisualAnnotation : false, (130559 & 128) != 0 ? compatRenderMeta.isMultiModel : false, (130559 & 256) != 0 ? compatRenderMeta.hasThinking : null, (130559 & 512) != 0 ? compatRenderMeta.feedbackState : null, (130559 & 1024) != 0 ? compatRenderMeta.showFollowUpHistory : false, (130559 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? compatRenderMeta.renderProtocol : str, (130559 & 4096) != 0 ? compatRenderMeta.legacyCompatMode : Intrinsics.areEqual(str, RenderProtocol.LEGACY_V4) && CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(str), (130559 & 8192) != 0 ? compatRenderMeta.componentTabsInH5 : false, (130559 & 16384) != 0 ? compatRenderMeta.isAITutorV2EnterEnable : false, (130559 & 32768) != 0 ? compatRenderMeta.aitutorEntryDismissed : false, (130559 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? compatRenderMeta.showUpgradeVip : false);
    }

    public final CompatSolveContentMapper D0() {
        return (CompatSolveContentMapper) this.compatSolveContentMapper.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public final List<ImageGalleryItem> D1(String htmlImagesJson) {
        Object objEmptyList;
        int i;
        String str = "optString(...)";
        if (StringsKt.isBlank(htmlImagesJson)) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            JSONArray jSONArray = new JSONArray(htmlImagesJson);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            int length = jSONArray.length();
            int i2 = 0;
            int i3 = 0;
            while (i3 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject == null) {
                    i = i3;
                } else {
                    String strOptString = jSONObjectOptJSONObject.optString("imageUrl");
                    if (strOptString.length() == 0) {
                        strOptString = jSONObjectOptJSONObject.optString("url");
                    }
                    Intrinsics.checkNotNull(strOptString);
                    if (StringsKt.isBlank(strOptString)) {
                        i = i3;
                    } else {
                        int iOptInt = jSONObjectOptJSONObject.optInt("imageWidth", jSONObjectOptJSONObject.optInt("width", i2));
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("imageHeight", jSONObjectOptJSONObject.optInt("height", i2));
                        String strOptString2 = jSONObjectOptJSONObject.optString("thumbnailUrl");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, str);
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("thumbnailWidth", i2);
                        int iOptInt4 = jSONObjectOptJSONObject.optInt("thumbnailHeight", i2);
                        String strOptString3 = jSONObjectOptJSONObject.optString("describe");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, str);
                        String strOptString4 = jSONObjectOptJSONObject.optString("source");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, str);
                        String strOptString5 = jSONObjectOptJSONObject.optString("domain");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, str);
                        String strOptString6 = jSONObjectOptJSONObject.optString("link");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, str);
                        i = i3;
                        listCreateListBuilder.add(new ImageGalleryItem(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, iOptInt4, strOptString3, strOptString4, strOptString5, strOptString6, jSONObjectOptJSONObject.optInt("feedback", -1), i));
                    }
                }
                i3 = i + 1;
                jSONArray = jSONArray;
                str = str;
                length = length;
                i2 = 0;
            }
            objEmptyList = Result.constructor-impl(CollectionsKt.build(listCreateListBuilder));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(objEmptyList);
        if (th2 != null) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "解析 htmlImages 失败: " + th2.getMessage());
            objEmptyList = CollectionsKt.emptyList();
        }
        return (List) objEmptyList;
    }

    public final CompatRenderMeta E0() {
        CompatRenderMeta compatRenderMeta = getCompatRenderMeta();
        return compatRenderMeta.copy((130559 & 1) != 0 ? compatRenderMeta.darkMode : false, (130559 & 2) != 0 ? compatRenderMeta.language : null, (130559 & 4) != 0 ? compatRenderMeta.uiLanguage : null, (130559 & 8) != 0 ? compatRenderMeta.containerWidth : 0, (130559 & 16) != 0 ? compatRenderMeta.isStreamDone : false, (130559 & 32) != 0 ? compatRenderMeta.experimentTags : null, (130559 & 64) != 0 ? compatRenderMeta.isVisualAnnotation : false, (130559 & 128) != 0 ? compatRenderMeta.isMultiModel : false, (130559 & 256) != 0 ? compatRenderMeta.hasThinking : this.latestCompatHasThinking, (130559 & 512) != 0 ? compatRenderMeta.feedbackState : null, (130559 & 1024) != 0 ? compatRenderMeta.showFollowUpHistory : false, (130559 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? compatRenderMeta.renderProtocol : null, (130559 & 4096) != 0 ? compatRenderMeta.legacyCompatMode : false, (130559 & 8192) != 0 ? compatRenderMeta.componentTabsInH5 : false, (130559 & 16384) != 0 ? compatRenderMeta.isAITutorV2EnterEnable : false, (130559 & 32768) != 0 ? compatRenderMeta.aitutorEntryDismissed : false, (130559 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? compatRenderMeta.showUpgradeVip : false);
    }

    public final HistoryPayloadRenderAdapter F0() {
        return (HistoryPayloadRenderAdapter) this.historyPayloadRenderAdapter.getValue();
    }

    public final TexBridgeAdapter G0() {
        return (TexBridgeAdapter) this.monitoringTexBridgeAdapter.getValue();
    }

    public final void G2() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$startEventStreaming$1(this, null), 2, (Object) null);
    }

    public final void H1(V9QuestionMultipleData questionMultiple) throws JSONException {
        ArtMoreSelectAnswerInfo artMoreSelectAnswerInfoX2;
        if (questionMultiple == null || (artMoreSelectAnswerInfoX2 = X2(questionMultiple)) == null) {
            return;
        }
        ensureWebViewVisible();
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("final_answer", StringUtils.getString(R.string.final_answer)), TuplesKt.to("answer", StringUtils.getString(R.string.answer)), TuplesKt.to("re_answer", StringUtils.getString(R.string.re_answer_button)), TuplesKt.to("explanation", StringUtils.getString(R.string.explanation)), TuplesKt.to("right_answer", StringUtils.getString(R.string.right_answer)), TuplesKt.to("wrong_answer", StringUtils.getString(R.string.wrong_answer)), TuplesKt.to("no_ads_and_higher_accuracy", StringUtils.getString(R.string.no_ads_and_higher_accuracy) + "?"), TuplesKt.to("upgrade", StringUtils.getString(R.string.upgrade)), TuplesKt.to("was_the_solution_helpful", StringUtils.getString(R.string.was_the_solution_helpful)), TuplesKt.to("yes", StringUtils.getString(R.string.yes)), TuplesKt.to("no", StringUtils.getString(R.string.no)), TuplesKt.to("thank_you_for_liking_solvely", StringUtils.getString(R.string.thank_you_for_liking_solvely)), TuplesKt.to("click_the_right_feedback", StringUtils.getString(R.string.click_the_right_feedback)), TuplesKt.to("feedback", StringUtils.getString(R.string.feedback)), TuplesKt.to("thanks_for_your_feedback", StringUtils.getString(R.string.thanks_for_your_feedback)), TuplesKt.to("view_followup_history", StringUtils.getString(R.string.view_followup_history))});
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.setI18nStrings(mapMapOf);
        }
        JSONObject jSONObject = new JSONObject(GsonUtils.toJson(artMoreSelectAnswerInfoX2));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "art_multiple_question");
        jSONObject2.put("payload", jSONObject);
        TeXViewV4 teXViewV5 = this.texViewV4;
        if (teXViewV5 != null) {
            teXViewV5.applyEvent(jSONObject2);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderArtMultipleQuestion] 已发送到Web渲染");
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
    }

    public final void H2(String url, Map<String, ? extends Object> reportParams) {
        Context applicationContext;
        FragmentActivity activity = getActivity();
        if (activity == null || (applicationContext = activity.getApplicationContext()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$startIllustrationDownload$1(applicationContext, url, this, reportParams, null), 2, (Object) null);
    }

    public final void I1(V9QuestionMultipleData questionMultiple, String feedbackState, SolvedProblem problem, String displayModulesJson) {
        ensureWebViewVisible();
        M0().ensureCompatPageLoaded();
        CompatSolveContentMapper compatSolveContentMapperD0 = D0();
        CompatRenderMeta compatRenderMetaC0 = C0(problem);
        G0().renderCompatHistorySolveContent(compatSolveContentMapperD0.fromQuestionMultipleData(questionMultiple, compatRenderMetaC0.copy((130559 & 1) != 0 ? compatRenderMetaC0.darkMode : false, (130559 & 2) != 0 ? compatRenderMetaC0.language : null, (130559 & 4) != 0 ? compatRenderMetaC0.uiLanguage : null, (130559 & 8) != 0 ? compatRenderMetaC0.containerWidth : 0, (130559 & 16) != 0 ? compatRenderMetaC0.isStreamDone : false, (130559 & 32) != 0 ? compatRenderMetaC0.experimentTags : null, (130559 & 64) != 0 ? compatRenderMetaC0.isVisualAnnotation : false, (130559 & 128) != 0 ? compatRenderMetaC0.isMultiModel : false, (130559 & 256) != 0 ? compatRenderMetaC0.hasThinking : null, (130559 & 512) != 0 ? compatRenderMetaC0.feedbackState : feedbackState, (130559 & 1024) != 0 ? compatRenderMetaC0.showFollowUpHistory : false, (130559 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? compatRenderMetaC0.renderProtocol : null, (130559 & 4096) != 0 ? compatRenderMetaC0.legacyCompatMode : false, (130559 & 8192) != 0 ? compatRenderMetaC0.componentTabsInH5 : false, (130559 & 16384) != 0 ? compatRenderMetaC0.isAITutorV2EnterEnable : false, (130559 & 32768) != 0 ? compatRenderMetaC0.aitutorEntryDismissed : false, (130559 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? compatRenderMetaC0.showUpgradeVip : false), o0(problem, displayModulesJson)));
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderArtMultipleQuestionCompatHistory] 已发送 compat question_multiple 历史数据");
    }

    public final void J1(V9QuestionSingleData questionSingle) throws JSONException {
        ArtSingleSelectAnswerInfo artSingleSelectAnswerInfoY2;
        if (questionSingle == null || (artSingleSelectAnswerInfoY2 = Y2(questionSingle)) == null) {
            return;
        }
        ensureWebViewVisible();
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("final_answer", StringUtils.getString(R.string.final_answer)), TuplesKt.to("answer", StringUtils.getString(R.string.answer)), TuplesKt.to("re_answer", StringUtils.getString(R.string.re_answer_button)), TuplesKt.to("explanation", StringUtils.getString(R.string.explanation)), TuplesKt.to("right_answer", StringUtils.getString(R.string.right_answer)), TuplesKt.to("wrong_answer", StringUtils.getString(R.string.wrong_answer)), TuplesKt.to("no_ads_and_higher_accuracy", StringUtils.getString(R.string.no_ads_and_higher_accuracy) + "?"), TuplesKt.to("upgrade", StringUtils.getString(R.string.upgrade)), TuplesKt.to("was_the_solution_helpful", StringUtils.getString(R.string.was_the_solution_helpful)), TuplesKt.to("yes", StringUtils.getString(R.string.yes)), TuplesKt.to("no", StringUtils.getString(R.string.no)), TuplesKt.to("thank_you_for_liking_solvely", StringUtils.getString(R.string.thank_you_for_liking_solvely)), TuplesKt.to("click_the_right_feedback", StringUtils.getString(R.string.click_the_right_feedback)), TuplesKt.to("feedback", StringUtils.getString(R.string.feedback)), TuplesKt.to("thanks_for_your_feedback", StringUtils.getString(R.string.thanks_for_your_feedback)), TuplesKt.to("view_followup_history", StringUtils.getString(R.string.view_followup_history))});
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.setI18nStrings(mapMapOf);
        }
        JSONObject jSONObject = new JSONObject(GsonUtils.toJson(artSingleSelectAnswerInfoY2));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "art_single_question");
        jSONObject2.put("payload", jSONObject);
        TeXViewV4 teXViewV5 = this.texViewV4;
        if (teXViewV5 != null) {
            teXViewV5.applyEvent(jSONObject2);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderArtSingleQuestion] 已发送到Web渲染");
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
    }

    public final SolvingEventRenderAdapter K0() {
        return (SolvingEventRenderAdapter) this.solvingEventRenderAdapter.getValue();
    }

    public final void K1(V9QuestionSingleData questionSingle, String feedbackState, SolvedProblem problem, String displayModulesJson) {
        ensureWebViewVisible();
        M0().ensureCompatPageLoaded();
        CompatSolveContentMapper compatSolveContentMapperD0 = D0();
        CompatRenderMeta compatRenderMetaC0 = C0(problem);
        G0().renderCompatHistorySolveContent(compatSolveContentMapperD0.fromQuestionSingleData(questionSingle, compatRenderMetaC0.copy((130559 & 1) != 0 ? compatRenderMetaC0.darkMode : false, (130559 & 2) != 0 ? compatRenderMetaC0.language : null, (130559 & 4) != 0 ? compatRenderMetaC0.uiLanguage : null, (130559 & 8) != 0 ? compatRenderMetaC0.containerWidth : 0, (130559 & 16) != 0 ? compatRenderMetaC0.isStreamDone : false, (130559 & 32) != 0 ? compatRenderMetaC0.experimentTags : null, (130559 & 64) != 0 ? compatRenderMetaC0.isVisualAnnotation : false, (130559 & 128) != 0 ? compatRenderMetaC0.isMultiModel : false, (130559 & 256) != 0 ? compatRenderMetaC0.hasThinking : null, (130559 & 512) != 0 ? compatRenderMetaC0.feedbackState : feedbackState, (130559 & 1024) != 0 ? compatRenderMetaC0.showFollowUpHistory : false, (130559 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? compatRenderMetaC0.renderProtocol : null, (130559 & 4096) != 0 ? compatRenderMetaC0.legacyCompatMode : false, (130559 & 8192) != 0 ? compatRenderMetaC0.componentTabsInH5 : false, (130559 & 16384) != 0 ? compatRenderMetaC0.isAITutorV2EnterEnable : false, (130559 & 32768) != 0 ? compatRenderMetaC0.aitutorEntryDismissed : false, (130559 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? compatRenderMetaC0.showUpgradeVip : false), o0(problem, displayModulesJson)));
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderArtSingleQuestionCompatHistory] 已发送 compat question_single 历史数据");
    }

    public final StreamingSolvingRenderAdapter L0() {
        return (StreamingSolvingRenderAdapter) this.streamingSolvingRenderAdapter.getValue();
    }

    public final void L1(SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent event) {
        JSONObject jSONObject;
        ensureWebViewVisible();
        M0().ensureCompatPageLoaded();
        try {
            JSONObject jSONObject2 = new JSONObject(event.getRawJson());
            List<String> chartComponentJsonKeys = CompatRenderWhitelist.INSTANCE.getChartComponentJsonKeys();
            ArrayList arrayList = new ArrayList();
            for (String str : chartComponentJsonKeys) {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(str);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = null;
                } else if (!jSONObjectOptJSONObject.has("componentType")) {
                    jSONObjectOptJSONObject.put("componentType", str);
                }
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(jSONObjectOptJSONObject);
                }
            }
            jSONObject = (JSONObject) CollectionsKt.firstOrNull(arrayList);
        } catch (Exception unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "⚠️ [renderChartStepsQuestionCompat] 未找到有效chart组件，跳过渲染");
            return;
        }
        G0().renderCompatStreamSolveContent(CompatSolveContentMapper.fromChartStepsComponent$default(D0(), jSONObject, E0(), null, 4, null));
        FragmentActivity activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? (SolveyStreamDetailActivityV9) activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        s1();
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderChartStepsQuestionCompat] 已发送 compat chart_steps 内容: answerId=" + A0() + ", jsonLength=" + event.getRawJson().length());
    }

    public final TexBridgeAdapter M0() {
        return (TexBridgeAdapter) this.texBridgeAdapter.getValue();
    }

    public final void M1() {
        V9SolvingData v9SolvingData = this.lastCompatSolvingData;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1(this, v9SolvingData, null), 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(String status) throws NoWhenBranchMatchedException {
        CommonGenerationState commonGenerationStateW1 = w1(status);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Map<String, ? extends Object> mapI0 = I0();
        mapI0.put("annotation_status", i0(commonGenerationStateW1));
        Unit unit = Unit.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.annotation_click, mapI0);
        int i = WhenMappings.$EnumSwitchMapping$1[commonGenerationStateW1.ordinal()];
        if (i == 1) {
            C1(this, null, 1, null);
            return;
        }
        if (i != 2) {
            if (i != 3 && i != 4) {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            if (commonGenerationStateW1 == CommonGenerationState.FAILED) {
                firebaseLogger.logEvent(FirebaseEvent.visual_annotation_retry, I0());
            }
            VisualAnnotationAutoTriggerTracker.INSTANCE.markWaiting(A0());
            FragmentActivity activity = getActivity();
            SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? (SolveyStreamDetailActivityV9) activity : null;
            if (solveyStreamDetailActivityV9 != null) {
                solveyStreamDetailActivityV9.updateAnnotationEntry(A0(), CommonGenerationState.GENERATING.getRawValue(), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.d
                    public final Object invoke(Object obj) {
                        return AnswerAttemptFragmentV9.O0(this.a, (String) obj);
                    }
                });
            }
            ((AnswerAttemptV9ViewModel) getMViewModel()).requestVisualAnnotationGeneration(H0(), A0(), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.o
                public final Object invoke(Object obj) {
                    return AnswerAttemptFragmentV9.P0(this.a, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public final void N1(SolveDetailV9Event.SolvingEvent.SolvingGraphEvent event) throws JSONException {
        String andBuildGraphData$default;
        ensureWebViewVisible();
        int dp = getResources().getDisplayMetrics().widthPixels - NumberExtKt.getDp(48);
        String language = LanguageUtil.INSTANCE.getLanguage();
        if (event.getGraphData() != null) {
            andBuildGraphData$default = AppResolveDetailViewModelV2.parseAndBuildGraphData$default(App.INSTANCE.getAppResolveDetailViewModelV2(), "<graph>" + GsonUtils.toJson(event.getGraphData()) + "</graph>", dp, dp, language, false, 16, null);
        } else {
            andBuildGraphData$default = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "graph_question");
        String markdownContent = event.getMarkdownContent();
        if (markdownContent == null) {
            markdownContent = "";
        }
        jSONObject.put("markdownContent", markdownContent);
        if (andBuildGraphData$default != null) {
            jSONObject.put(GraphActivity.GRAPH_DATA, new JSONObject(andBuildGraphData$default));
        }
        jSONObject.put("width", dp);
        jSONObject.put("height", dp);
        jSONObject.put("language", language);
        if (event.getGraphData() != null) {
            jSONObject.put("graphDataForFullScreen", "<graph>" + GsonUtils.toJson(event.getGraphData()) + "</graph>");
        }
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.applyEvent(jSONObject);
        }
        FragmentActivity activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? (SolveyStreamDetailActivityV9) activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderGraphQuestion] 已发送到Web渲染");
        s1();
    }

    public final void O1(SolveDetailV9Event.SolvingEvent.SolvingGraphEvent event) {
        String string;
        ensureWebViewVisible();
        M0().ensureCompatPageLoaded();
        if (this.graphMarkdownContentBuilder == null) {
            this.graphMarkdownContentBuilder = new StringBuilder();
        }
        StringBuilder sb = this.graphMarkdownContentBuilder;
        if (sb != null) {
            sb.append(event.getMarkdownContent());
        }
        StringBuilder sb2 = this.graphMarkdownContentBuilder;
        if (sb2 == null || (string = sb2.toString()) == null) {
            string = "";
        }
        RawGraphData graphData = event.getGraphData();
        if (graphData != null) {
            this.latestGraphDataForCompatStream = graphData;
        }
        RawGraphData graphData2 = event.getGraphData();
        if (graphData2 == null) {
            graphData2 = this.latestGraphDataForCompatStream;
        }
        G0().renderCompatStreamSolveContent(CompatSolveContentMapper.fromGraphContent$default(D0(), string, graphData2, E0(), null, 8, null));
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        s1();
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderGraphQuestionCompat] 已发送 compat graph 内容: answerId=" + A0() + ", contentLength=" + string.length());
    }

    public final void P1(AnswerAttemptEntity attempt) {
        if (!isActive()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "renderHistoryByQuestionType: Fragment 已销毁，跳过: answerId=" + A0());
            return;
        }
        String solveLanguage = attempt.getSolveLanguage();
        if (solveLanguage == null || solveLanguage.length() <= 0) {
            solveLanguage = null;
        }
        this.latestCompatSolveLanguage = solveLanguage;
        HistoryAttemptPayload historyAttemptPayloadAssemble = HistoryAttemptPayloadAssembler.INSTANCE.assemble(attempt);
        if (StringsKt.isBlank(historyAttemptPayloadAssemble.getStreamContent())) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "历史数据为空，跳过渲染: answerId=" + A0());
            return;
        }
        String thinking = historyAttemptPayloadAssemble.getThinking();
        if (thinking != null) {
            if (thinking.length() <= 0) {
                thinking = null;
            }
            if (thinking != null) {
                SolveyStreamDetailActivityV9 activity = getActivity();
                SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
                if (solveyStreamDetailActivityV9 != null) {
                    solveyStreamDetailActivityV9.updateThinkingContent(A0(), thinking);
                }
                LogUtils.INSTANCE.debugInfo(this.TAG, "显示历史Thinking内容: answerId=" + A0() + ", contentLength=" + thinking.length());
            }
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragmentV9$renderHistoryByQuestionType$4(this, historyAttemptPayloadAssemble, null), 3, (Object) null);
    }

    public final void P2() {
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.stopFinalAnswerBreathingLight();
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "停止呼吸灯动画（WebView）");
    }

    public final void Q0(SolveDetailV9Event.ErrorEvent event) {
        ToastUtils.showShort(StringUtils.getString(R.string.solvely_fail), new Object[0]);
        LogUtils.INSTANCE.debugInfo(this.TAG, "客户端错误，等待推送: answerId=" + A0());
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String message = event.getMessage();
        if (message == null && (message = event.getError().getMessage()) == null) {
            message = "unknown";
        }
        firebaseLogger.logEvent("solve_stream_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("error", message), TuplesKt.to("errorType", "client_error"), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, H0()), TuplesKt.to("answerPosition", Integer.valueOf(B0())), TuplesKt.to("answerId", A0())}));
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0285  */
    /* JADX WARN: Code duplicated, block: B:112:0x0288  */
    /* JADX WARN: Code duplicated, block: B:114:0x028b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0296  */
    /* JADX WARN: Code duplicated, block: B:118:0x0299  */
    /* JADX WARN: Code duplicated, block: B:120:0x029c  */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0224  */
    /* JADX WARN: Code duplicated, block: B:95:0x0227  */
    /* JADX WARN: Code duplicated, block: B:97:0x022b  */
    /* JADX WARN: Code duplicated, block: B:99:0x023e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Q1(String streamContent, SolvedProblem problem) throws JSONException {
        boolean z;
        String others;
        String str;
        String string;
        String value;
        Object obj;
        AnswerAttemptFragmentV9 answerAttemptFragmentV9;
        boolean z2;
        JSONObject jSONObject;
        TeXViewV4 teXViewV4;
        SolveyStreamDetailActivityV9 activity;
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9;
        SolveDetailHelper activity2;
        SolveDetailHelper solveDetailHelper;
        ensureWebViewVisible();
        String graphDesc = problem != null ? problem.getGraphDesc() : null;
        if (problem != null ? Intrinsics.areEqual(problem.isGraph(), Boolean.TRUE) : false) {
            try {
                V9SolvingData v9SolvingData = (V9SolvingData) GsonUtils.fromJson(streamContent, V9SolvingData.class);
                if (v9SolvingData.getFinalAnswer() == null && v9SolvingData.getQuestionsStepStyle() == null) {
                    z = false;
                } else {
                    try {
                        LogUtils.INSTANCE.debugInfo(this.TAG, "历史记录：检测到 JSON 格式（理科题结构），按理科题渲染");
                        Intrinsics.checkNotNull(v9SolvingData);
                        V1(v9SolvingData);
                        z = true;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        LogUtils.INSTANCE.debugInfo(this.TAG, "历史记录：理科题 JSON 解析失败，尝试其他格式: " + e.getMessage());
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
            }
        } else {
            z = false;
        }
        String str2 = "graphDataForFullScreen";
        String str3 = graphDesc;
        if (z) {
            if (!(str3 == null || str3.length() == 0)) {
                try {
                    RawGraphData rawGraphData = (RawGraphData) GsonUtils.fromJson(str3, RawGraphData.class);
                    int dp = getResources().getDisplayMetrics().widthPixels - NumberExtKt.getDp(48);
                    String language = LanguageUtil.INSTANCE.getLanguage();
                    try {
                        String andBuildGraphData$default = AppResolveDetailViewModelV2.parseAndBuildGraphData$default(App.INSTANCE.getAppResolveDetailViewModelV2(), "<graph>" + GsonUtils.toJson(rawGraphData) + "</graph>", dp, dp, language, false, 16, null);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", "graph_question");
                        jSONObject2.put("markdownContent", "");
                        if (andBuildGraphData$default != null) {
                            jSONObject2.put(GraphActivity.GRAPH_DATA, new JSONObject(andBuildGraphData$default));
                        }
                        jSONObject2.put("width", dp);
                        jSONObject2.put("height", dp);
                        jSONObject2.put("language", language);
                        jSONObject2.put("graphDataForFullScreen", "<graph>" + GsonUtils.toJson(rawGraphData) + "</graph>");
                        TeXViewV4 teXViewV5 = this.texViewV4;
                        if (teXViewV5 != null) {
                            teXViewV5.applyEvent(jSONObject2);
                        }
                        LogUtils.INSTANCE.debugInfo(this.TAG, "历史记录：渲染理科题 problem.graphDesc 中的 graph 数据");
                    } catch (Exception e3) {
                        e = e3;
                        LogUtils.INSTANCE.debugInfo(this.TAG, "解析历史 graph 数据失败: " + e.getMessage());
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
            ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
            SolveyStreamDetailActivityV9 activity3 = getActivity();
            SolveyStreamDetailActivityV9 solveyStreamDetailActivityV10 = activity3 instanceof SolveyStreamDetailActivityV9 ? activity3 : null;
            if (solveyStreamDetailActivityV10 != null) {
                solveyStreamDetailActivityV10.setPageShowFinalTime();
            }
            SolveDetailHelper activity4 = getActivity();
            SolveDetailHelper solveDetailHelper2 = activity4 instanceof SolveDetailHelper ? activity4 : null;
            if (solveDetailHelper2 != null) {
                solveDetailHelper2.showBottomAsk();
                return;
            }
            return;
        }
        try {
            V9OthersData v9OthersData = (V9OthersData) GsonUtils.fromJson(streamContent, V9OthersData.class);
            if ((v9OthersData != null ? v9OthersData.getOthers() : null) != null) {
                others = v9OthersData.getOthers();
                try {
                    str = others;
                    try {
                        LogUtils.INSTANCE.debugInfo(this.TAG, "历史记录：检测到 V9OthersData 格式，提取 others 字段");
                    } catch (Exception e5) {
                        e = e5;
                        others = str;
                        str = others;
                        LogUtils.INSTANCE.debugInfo(this.TAG, "历史记录：V9OthersData 解析失败，按纯 markdown 字符串处理: " + e.getMessage());
                    }
                } catch (Exception e6) {
                    e = e6;
                }
                string = str;
            } else {
                str2 = "graphDataForFullScreen";
                string = null;
            }
        } catch (Exception e7) {
            e = e7;
            others = null;
        }
        if (string == null) {
            string = streamContent;
        }
        Regex regex = new Regex("<graph>(.*?)</graph>");
        MatchResult matchResultFind$default = Regex.find$default(regex, string, 0, 2, (Object) null);
        if (matchResultFind$default != null) {
            MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
            value = matchGroup != null ? matchGroup.getValue() : null;
            string = StringsKt.trim(regex.replace(string, "")).toString();
        } else {
            value = null;
        }
        String str4 = value == null ? str3 : value;
        int dp2 = getResources().getDisplayMetrics().widthPixels - NumberExtKt.getDp(48);
        String language2 = LanguageUtil.INSTANCE.getLanguage();
        if (str4 == null || str4.length() == 0) {
            if (string.length() > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("type", "markdown_question");
                jSONObject3.put("content", string);
                TeXViewV4 teXViewV6 = this.texViewV4;
                if (teXViewV6 != null) {
                    teXViewV6.applyEvent(jSONObject3);
                }
                LogUtils.INSTANCE.debugInfo(this.TAG, "历史记录：渲染 Markdown 内容");
            }
        } else {
            try {
                RawGraphData rawGraphData2 = (RawGraphData) GsonUtils.fromJson(str4, RawGraphData.class);
                obj = "markdown_question";
                try {
                    String andBuildGraphData$default2 = AppResolveDetailViewModelV2.parseAndBuildGraphData$default(App.INSTANCE.getAppResolveDetailViewModelV2(), "<graph>" + GsonUtils.toJson(rawGraphData2) + "</graph>", dp2, dp2, language2, false, 16, null);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("type", "graph_question");
                    jSONObject4.put("markdownContent", string == null ? "" : string);
                    if (andBuildGraphData$default2 != null) {
                        jSONObject4.put(GraphActivity.GRAPH_DATA, new JSONObject(andBuildGraphData$default2));
                    }
                    jSONObject4.put("width", dp2);
                    jSONObject4.put("height", dp2);
                    jSONObject4.put("language", language2);
                    jSONObject4.put(str2, "<graph>" + GsonUtils.toJson(rawGraphData2) + "</graph>");
                    answerAttemptFragmentV9 = this;
                    try {
                        TeXViewV4 teXViewV7 = answerAttemptFragmentV9.texViewV4;
                        if (teXViewV7 != null) {
                            teXViewV7.applyEvent(jSONObject4);
                        }
                        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "历史记录：渲染画图题（从" + (value != null ? "markdown" : "problem.graphDesc") + "中提取）");
                    } catch (Exception e8) {
                        e = e8;
                        LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "解析历史 graph 数据失败: " + e.getMessage());
                        if (string.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            jSONObject = new JSONObject();
                            jSONObject.put("type", obj);
                            jSONObject.put("content", string);
                            teXViewV4 = answerAttemptFragmentV9.texViewV4;
                            if (teXViewV4 != null) {
                                teXViewV4.applyEvent(jSONObject);
                            }
                        }
                    }
                } catch (Exception e9) {
                    e = e9;
                    answerAttemptFragmentV9 = this;
                    LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "解析历史 graph 数据失败: " + e.getMessage());
                    if (string.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        jSONObject = new JSONObject();
                        jSONObject.put("type", obj);
                        jSONObject.put("content", string);
                        teXViewV4 = answerAttemptFragmentV9.texViewV4;
                        if (teXViewV4 != null) {
                            teXViewV4.applyEvent(jSONObject);
                        }
                    }
                    ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
                    activity = getActivity();
                    if (activity instanceof SolveyStreamDetailActivityV9) {
                        solveyStreamDetailActivityV9 = activity;
                    } else {
                        solveyStreamDetailActivityV9 = null;
                    }
                    if (solveyStreamDetailActivityV9 != null) {
                        solveyStreamDetailActivityV9.setPageShowFinalTime();
                    }
                    activity2 = getActivity();
                    if (activity2 instanceof SolveDetailHelper) {
                        solveDetailHelper = activity2;
                    } else {
                        solveDetailHelper = null;
                    }
                    if (solveDetailHelper != null) {
                        solveDetailHelper.showBottomAsk();
                    }
                }
            } catch (Exception e10) {
                e = e10;
                obj = "markdown_question";
            }
        }
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
        activity = getActivity();
        if (activity instanceof SolveyStreamDetailActivityV9) {
            solveyStreamDetailActivityV9 = activity;
        } else {
            solveyStreamDetailActivityV9 = null;
        }
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        activity2 = getActivity();
        if (activity2 instanceof SolveDetailHelper) {
            solveDetailHelper = activity2;
        } else {
            solveDetailHelper = null;
        }
        if (solveDetailHelper != null) {
            solveDetailHelper.showBottomAsk();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0() {
        LogUtils.INSTANCE.debugInfo(this.TAG, "解题完成: questionId=" + H0() + ", answerId=" + A0());
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
        a3();
        SolveDetailHelper activity = getActivity();
        SolveDetailHelper solveDetailHelper = activity instanceof SolveDetailHelper ? activity : null;
        if (solveDetailHelper != null) {
            solveDetailHelper.showBottomAsk();
        }
        LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.TRUE);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Solve_Success_Model, I0());
        if (r1() && !this.hasLoggedMultiModelSuccess) {
            this.hasLoggedMultiModelSuccess = true;
            firebaseLogger.logEvent(FirebaseEvent.multiModel, I0());
        }
        if (B0() > 0) {
            firebaseLogger.logEvent(FirebaseEvent.Reanswer_Solve_Success, I0());
        }
        if (i2()) {
            M1();
        }
        c2();
        syncAnnotationEntry();
    }

    public final void R1(SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent event) throws JSONException {
        String string;
        ensureWebViewVisible();
        if (this.markdownContentBuilder == null) {
            this.markdownContentBuilder = new StringBuilder();
        }
        StringBuilder sb = this.markdownContentBuilder;
        if (sb != null) {
            sb.append(event.getContent());
        }
        StringBuilder sb2 = this.markdownContentBuilder;
        if (sb2 == null || (string = sb2.toString()) == null) {
            string = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "markdown_question");
        jSONObject.put("content", string);
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.applyEvent(jSONObject);
        }
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderMarkdownQuestion] 已发送到Web渲染，内容长度=" + string.length());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void S0(SolveDetailV9Event.ErrorEvent event) throws NoWhenBranchMatchedException {
        LogUtils.INSTANCE.debugInfo(this.TAG, "解题失败: " + event.getMessage() + ", error: " + event.getError().getMessage() + ", errorType: " + event.getErrorType());
        if (B0() == 0) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getMain(), (CoroutineStart) null, new AnswerAttemptFragmentV9$handleErrorEvent$1(this, null), 2, (Object) null);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[event.getErrorType().ordinal()];
        if (i == 1) {
            Q0(event);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            X0(event);
        }
    }

    public final void S1(SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent event) {
        String string;
        ensureWebViewVisible();
        if (this.markdownContentBuilder == null) {
            this.markdownContentBuilder = new StringBuilder();
        }
        StringBuilder sb = this.markdownContentBuilder;
        if (sb != null) {
            sb.append(event.getContent());
        }
        StringBuilder sb2 = this.markdownContentBuilder;
        if (sb2 == null || (string = sb2.toString()) == null) {
            string = "";
        }
        M0().ensureCompatPageLoaded();
        G0().renderCompatStreamSolveContent(CompatSolveContentMapper.fromMarkdownContent$default(D0(), string, E0(), null, 4, null));
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderMarkdownQuestionCompat] 已发送 compat question_markdown，内容长度=" + string.length());
    }

    public final void T0(int index, String url) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Map<String, ? extends Object> mapI0 = I0();
        mapI0.put("imageIndex", Integer.valueOf(index));
        Unit unit = Unit.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.visuals_thumbnail_click, mapI0);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$handleImageGalleryClick$2(this, index, url, null), 2, (Object) null);
    }

    public final void T1(SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent event) {
        ensureWebViewVisible();
        M0().ensureCompatPageLoaded();
        G0().renderCompatStreamSolveContent(CompatSolveContentMapper.fromQuestionMultipleData$default(D0(), event.getQuestionMultiple().getData(), E0(), null, 4, null));
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderQuestionMultipleCompat] 已发送 compat question_multiple: answerId=" + A0());
    }

    public final void U0(final SolveDetailV9Event.QuestionTypeEvent event) throws JSONException {
        if (isActive()) {
            W0(event);
            return;
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "Fragment未准备好，延迟处理 QuestionTypeEvent");
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.a0
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    AnswerAttemptFragmentV9.V0(this.a, event);
                }
            });
        }
    }

    public final void U1(SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent event) {
        ensureWebViewVisible();
        M0().ensureCompatPageLoaded();
        G0().renderCompatStreamSolveContent(CompatSolveContentMapper.fromQuestionSingleData$default(D0(), event.getQuestionSingle().getData(), E0(), null, 4, null));
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderQuestionSingleCompat] 已发送 compat question_single: answerId=" + A0());
    }

    public final void U2() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$syncFeedbackState$1(this, null), 2, (Object) null);
    }

    public final void V1(V9SolvingData solvingData) {
        P2();
        this.hasShownBreathingLight = false;
        ensureWebViewVisible();
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("final_answer", StringUtils.getString(R.string.final_answer)), TuplesKt.to("answer", StringUtils.getString(R.string.answer)), TuplesKt.to("re_answer", StringUtils.getString(R.string.re_answer_button)), TuplesKt.to("no_ads_and_higher_accuracy", StringUtils.getString(R.string.no_ads_and_higher_accuracy) + "?"), TuplesKt.to("upgrade", StringUtils.getString(R.string.upgrade)), TuplesKt.to("was_the_solution_helpful", StringUtils.getString(R.string.was_the_solution_helpful)), TuplesKt.to("yes", StringUtils.getString(R.string.yes)), TuplesKt.to("no", StringUtils.getString(R.string.no)), TuplesKt.to("thank_you_for_liking_solvely", StringUtils.getString(R.string.thank_you_for_liking_solvely)), TuplesKt.to("click_the_right_feedback", StringUtils.getString(R.string.click_the_right_feedback)), TuplesKt.to("feedback", StringUtils.getString(R.string.feedback)), TuplesKt.to("thanks_for_your_feedback", StringUtils.getString(R.string.thanks_for_your_feedback)), TuplesKt.to("view_followup_history", StringUtils.getString(R.string.view_followup_history)), TuplesKt.to("graph_is_loading", StringUtils.getString(R.string.graph_is_loading)), TuplesKt.to("view_in_full_screen", StringUtils.getString(R.string.view_in_full_screen))});
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.setI18nStrings(mapMapOf);
        }
        TeXViewV4 teXViewV5 = this.texViewV4;
        if (teXViewV5 != null) {
            teXViewV5.renderV9SolvingData(solvingData);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "renderStemSolvingResult: 使用 TeXViewV4 渲染数据");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Activity, com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void W0(SolveDetailV9Event.QuestionTypeEvent event) throws JSONException {
        ?? r2;
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9;
        if (!isActive() || getView() == null) {
            return;
        }
        this.latestCompatHasThinking = Boolean.valueOf(event.getHasThinking());
        SolveyStreamDetailActivityV9 activity = getActivity();
        if (activity instanceof SolveyStreamDetailActivityV9) {
            solveyStreamDetailActivityV9 = activity;
        } else {
            r2 = 0;
        }
        if (r2 == 0 || r2.isFinishing() || r2.isDestroyed()) {
            r2 = solveyStreamDetailActivityV9;
            return;
        }
        r2.handleQuestionTypeEventInternal(A0());
        if (event.getHasThinking()) {
            r2.showThinkingView(A0());
            if (!this.hasShownBreathingLight) {
                r2 = solveyStreamDetailActivityV9;
                this.hasShownBreathingLight = true;
                ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
                v0();
                o2();
                LogUtils.INSTANCE.debugInfo(this.TAG, "处理 QuestionTypeEvent 事件: hasThinking=true, 显示 FinalAnswer loading, answerId=" + A0());
            }
        } else {
            r2 = solveyStreamDetailActivityV9;
            r2.hideThinkingView(A0());
            LogUtils.INSTANCE.debugInfo(this.TAG, "处理 QuestionTypeEvent 事件: hasThinking=false, answerId=" + A0());
        }
        r2 = solveyStreamDetailActivityV9;
        if (event.getLanguage() != null) {
            String solveLanguage = App.INSTANCE.getSolveVMV3().getSolveLanguage(event.getLanguage());
            this.latestCompatSolveLanguage = solveLanguage;
            r2.updateLanguageSwitchButtonWithLanguage(solveLanguage, A0());
            LogUtils.INSTANCE.debugInfo(this.TAG, "QuestionTypeEvent: 更新语言按钮, answerId=" + A0() + ", solveLanguage=" + solveLanguage);
        }
    }

    public final void W1(V9SolvingData solvingData) {
        this.lastCompatSolvingData = solvingData;
        P2();
        this.hasShownBreathingLight = false;
        ensureWebViewVisible();
        M0().ensureCompatPageLoaded();
        G0().renderCompatStreamSolveContent(CompatSolveContentMapper.fromSolvingData$default(D0(), solvingData, E0(), null, 4, null));
        LogUtils.INSTANCE.debugInfo(this.TAG, "renderStemSolvingResultCompatStreaming: 使用 compat updateTexView 渲染数据");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(SolveDetailV9Event.ErrorEvent event) {
        t0();
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).errorView.setVisibility(0);
        g2();
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.hideThinkingView(A0());
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "服务端错误时隐藏ThinkingView: answerId=" + A0());
        LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.TRUE);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String message = event.getMessage();
        if (message == null && (message = event.getError().getMessage()) == null) {
            message = "unknown";
        }
        firebaseLogger.logEvent("solve_stream_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("error", message), TuplesKt.to("error_type", "server_error"), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, H0()), TuplesKt.to("answerPosition", Integer.valueOf(B0())), TuplesKt.to("answerId", A0())}));
    }

    public final void X1(JSONObject payload) {
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.onCompatH5Analytics(A0(), payload);
        }
    }

    public final ArtMoreSelectAnswerInfo X2(V9QuestionMultipleData v9QuestionMultipleData) {
        ArrayList arrayList;
        List mutableList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List<V9MultipleQuestion> questions = v9QuestionMultipleData.getQuestions();
        ArrayList arrayList4 = null;
        if (questions != null) {
            List<V9MultipleQuestion> list = questions;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (V9MultipleQuestion v9MultipleQuestion : list) {
                String questionType = v9MultipleQuestion.getQuestionType();
                if (questionType == null) {
                    questionType = "";
                }
                String number = v9MultipleQuestion.getNumber();
                if (number == null) {
                    number = "";
                }
                List<V9Option> options = v9MultipleQuestion.getOptions();
                if (options != null) {
                    List<V9Option> list2 = options;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (V9Option v9Option : list2) {
                        arrayList3.add(new ArtMoreOptions(v9Option.getLabel(), v9Option.getText()));
                    }
                } else {
                    arrayList3 = null;
                }
                List<String> answer = v9MultipleQuestion.getAnswer();
                if (answer == null) {
                    answer = CollectionsKt.emptyList();
                }
                arrayList.add(new ArtMoreSelectQuestions(questionType, number, arrayList3, answer));
            }
        } else {
            arrayList = null;
        }
        List<V9Explanation> explanations = v9QuestionMultipleData.getExplanations();
        if (explanations != null) {
            List<V9Explanation> list3 = explanations;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (V9Explanation v9Explanation : list3) {
                List<V9MisExplanation> misexplanations = v9Explanation.getMisexplanations();
                if (misexplanations != null) {
                    List<V9MisExplanation> list4 = misexplanations;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    for (V9MisExplanation v9MisExplanation : list4) {
                        String number2 = v9MisExplanation.getNumber();
                        if (number2 == null) {
                            number2 = "";
                        }
                        List<String> answer2 = v9MisExplanation.getAnswer();
                        if (answer2 == null) {
                            answer2 = CollectionsKt.emptyList();
                        }
                        String misexplanation = v9MisExplanation.getMisexplanation();
                        if (misexplanation == null) {
                            misexplanation = "";
                        }
                        arrayList2.add(new ArtMisExplanations(number2, answer2, misexplanation));
                    }
                } else {
                    List<V9MisExplanation> misexplanations2 = v9QuestionMultipleData.getMisexplanations();
                    if (misexplanations2 != null) {
                        ArrayList<V9MisExplanation> arrayList6 = new ArrayList();
                        for (Object obj : misexplanations2) {
                            if (Intrinsics.areEqual(((V9MisExplanation) obj).getNumber(), v9Explanation.getNumber())) {
                                arrayList6.add(obj);
                            }
                        }
                        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                        for (V9MisExplanation v9MisExplanation2 : arrayList6) {
                            String number3 = v9MisExplanation2.getNumber();
                            if (number3 == null) {
                                number3 = "";
                            }
                            List<String> answer3 = v9MisExplanation2.getAnswer();
                            if (answer3 == null) {
                                answer3 = CollectionsKt.emptyList();
                            }
                            String misexplanation2 = v9MisExplanation2.getMisexplanation();
                            if (misexplanation2 == null) {
                                misexplanation2 = "";
                            }
                            arrayList7.add(new ArtMisExplanations(number3, answer3, misexplanation2));
                        }
                        arrayList2 = arrayList7;
                    } else {
                        arrayList2 = null;
                    }
                }
                String number4 = v9Explanation.getNumber();
                if (number4 == null) {
                    number4 = "";
                }
                List<String> answer4 = v9Explanation.getAnswer();
                if (answer4 == null) {
                    answer4 = CollectionsKt.emptyList();
                }
                String explanation = v9Explanation.getExplanation();
                if (explanation == null) {
                    explanation = "";
                }
                arrayList5.add(new ArtMoreExplanations(number4, answer4, explanation, arrayList2 != null ? CollectionsKt.toMutableList(arrayList2) : null));
            }
            mutableList = CollectionsKt.toMutableList(arrayList5);
        } else {
            mutableList = null;
        }
        List<V9MisExplanation> misexplanations3 = v9QuestionMultipleData.getMisexplanations();
        if (misexplanations3 != null) {
            List<V9MisExplanation> list5 = misexplanations3;
            arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            for (V9MisExplanation v9MisExplanation3 : list5) {
                String number5 = v9MisExplanation3.getNumber();
                if (number5 == null) {
                    number5 = "";
                }
                List<String> answer5 = v9MisExplanation3.getAnswer();
                if (answer5 == null) {
                    answer5 = CollectionsKt.emptyList();
                }
                String misexplanation3 = v9MisExplanation3.getMisexplanation();
                if (misexplanation3 == null) {
                    misexplanation3 = "";
                }
                arrayList4.add(new ArtMisExplanations(number5, answer5, misexplanation3));
            }
        }
        return new ArtMoreSelectAnswerInfo(arrayList, mutableList, arrayList4);
    }

    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Activity, com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9] */
    public final void Y0(SolveDetailV9Event.SolvingEvent event) {
        ?? r2;
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9;
        if (!(event instanceof SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent)) {
            K0().render(event);
            return;
        }
        if (!isActive() || getView() == null) {
            return;
        }
        SolveyStreamDetailActivityV9 activity = getActivity();
        if (activity instanceof SolveyStreamDetailActivityV9) {
            solveyStreamDetailActivityV9 = activity;
        } else {
            r2 = 0;
        }
        if (r2 != 0 && !r2.isFinishing() && !r2.isDestroyed()) {
            r2 = solveyStreamDetailActivityV9;
            r2.onSolvingCompleteEvent(A0());
        }
        r2 = solveyStreamDetailActivityV9;
        r2 = solveyStreamDetailActivityV9;
        r2 = solveyStreamDetailActivityV9;
        SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent solvingCompleteEvent = (SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent) event;
        if (solvingCompleteEvent.getSolvingData() == null) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "收到 SolvingCompleteEvent（思考阶段结束）");
        } else {
            LogUtils.INSTANCE.debugInfo(this.TAG, "收到 SolvingCompleteEvent（理科题最终结果，包含数据）");
            L0().render(solvingCompleteEvent.getSolvingData());
        }
    }

    public final void Y1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$rerenderCurrentAttemptFromDb$1(this, null), 2, (Object) null);
    }

    public final ArtSingleSelectAnswerInfo Y2(V9QuestionSingleData v9QuestionSingleData) {
        ArrayList arrayList;
        List<V9Option> options = v9QuestionSingleData.getOptions();
        ArrayList arrayList2 = null;
        if (options != null) {
            List<V9Option> list = options;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (V9Option v9Option : list) {
                arrayList.add(new ArtSingleOptions(v9Option.getLabel(), v9Option.isCorrect(), v9Option.getText()));
            }
        } else {
            arrayList = null;
        }
        List<V9MisExplanation> misexplanations = v9QuestionSingleData.getMisexplanations();
        if (misexplanations != null) {
            List<V9MisExplanation> list2 = misexplanations;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (V9MisExplanation v9MisExplanation : list2) {
                String number = v9MisExplanation.getNumber();
                if (number == null) {
                    number = "";
                }
                List<String> answer = v9MisExplanation.getAnswer();
                if (answer == null) {
                    answer = CollectionsKt.emptyList();
                }
                String misexplanation = v9MisExplanation.getMisexplanation();
                if (misexplanation == null) {
                    misexplanation = "";
                }
                arrayList2.add(new ArtMisExplanations(number, answer, misexplanation));
            }
        }
        String explanation = v9QuestionSingleData.getExplanation();
        return new ArtSingleSelectAnswerInfo(arrayList, explanation != null ? explanation : "", arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.app.Activity, com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void Z0(SolveDetailV9Event.ThinkingEvent event) throws JSONException {
        ?? r2;
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9;
        if (!isActive() || getView() == null) {
            return;
        }
        this.latestCompatHasThinking = Boolean.TRUE;
        SolveyStreamDetailActivityV9 activity = getActivity();
        if (activity instanceof SolveyStreamDetailActivityV9) {
            solveyStreamDetailActivityV9 = activity;
        } else {
            r2 = 0;
        }
        if (r2 == 0 || r2.isFinishing() || r2.isDestroyed()) {
            r2 = solveyStreamDetailActivityV9;
            return;
        }
        r2.showThinkingView(A0());
        if (!this.hasShownBreathingLight) {
            r2 = solveyStreamDetailActivityV9;
            this.hasShownBreathingLight = true;
            ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
            v0();
            o2();
            LogUtils.INSTANCE.debugInfo(this.TAG, "首次接收到Thinking事件，显示呼吸灯: answerId=" + A0());
        }
        r2 = solveyStreamDetailActivityV9;
        if (event.getContent().length() <= 0) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "处理Thinking事件: content为空, answerId=" + A0() + " (等待后续内容)");
            return;
        }
        r2.appendThinkingContent(A0(), event.getContent());
        LogUtils.INSTANCE.debugInfo(this.TAG, "处理Thinking事件: 追加内容, answerId=" + A0() + ", appendLength=" + event.getContent().length());
    }

    public final String Z1(SolvedProblem problem) {
        String pictureKey;
        String imagePath;
        String str = null;
        if (problem != null && (imagePath = problem.getImagePath()) != null) {
            if (StringsKt.isBlank(imagePath)) {
                imagePath = null;
            }
            if (imagePath != null) {
                return imagePath;
            }
        }
        if (problem != null && (pictureKey = problem.getPictureKey()) != null && !StringsKt.isBlank(pictureKey)) {
            str = pictureKey;
        }
        return str == null ? "" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z2() {
        int dp = NumberExtKt.getDp(r1() ? 320 : PsExtractor.VIDEO_STREAM_MASK);
        LottieAnimationView lottieAnimationView = ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).solveAnimationView;
        ViewGroup.LayoutParams layoutParams = ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).solveAnimationView.getLayoutParams();
        layoutParams.width = dp;
        layoutParams.height = dp;
        lottieAnimationView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a1(SolveDetailV9Event event) throws JSONException, NoWhenBranchMatchedException {
        if (event instanceof SolveDetailV9Event.InitEvent) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "收到Init事件: renderStyle=" + ((SolveDetailV9Event.InitEvent) event).getRenderStyle());
            return;
        }
        if (event instanceof SolveDetailV9Event.QuestionTypeEvent) {
            U0((SolveDetailV9Event.QuestionTypeEvent) event);
            return;
        }
        if (event instanceof SolveDetailV9Event.ThinkingEvent) {
            Z0((SolveDetailV9Event.ThinkingEvent) event);
            return;
        }
        if (event instanceof SolveDetailV9Event.SolvingEvent) {
            Y0((SolveDetailV9Event.SolvingEvent) event);
        } else if (event instanceof SolveDetailV9Event.DoneEvent) {
            R0();
        } else if (event instanceof SolveDetailV9Event.ErrorEvent) {
            S0((SolveDetailV9Event.ErrorEvent) event);
        }
    }

    public final HistoryCompatPayloadDecision a2(String streamContent) {
        int i = 2;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObjectW0 = w0(new JSONObject(streamContent));
            return jSONObjectW0 != null ? new HistoryCompatPayloadDecision(HistoryCompatPayloadRoute.CHART_COMPONENT, jSONObjectW0) : new HistoryCompatPayloadDecision(HistoryCompatPayloadRoute.MARKDOWN_OR_GRAPH, jSONObject, i, jSONObject);
        } catch (Exception unused) {
            return new HistoryCompatPayloadDecision(HistoryCompatPayloadRoute.MARKDOWN_OR_GRAPH, jSONObject, i, jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a3() {
        ((AnswerAttemptV9ViewModel) getMViewModel()).updateUnreadStatus(H0());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b1(String cardStatus) {
        if (StringsKt.isBlank(cardStatus)) {
            cardStatus = QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.video_card_click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, H0()), TuplesKt.to("answerId", A0()), TuplesKt.to("card_status", cardStatus)}));
        switch (cardStatus.hashCode()) {
            case -1867169789:
                if (cardStatus.equals("success")) {
                    A1();
                    return;
                }
                return;
            case -1281977283:
                if (!cardStatus.equals("failed")) {
                    return;
                }
                break;
            case -1086574198:
                if (!cardStatus.equals("failure")) {
                    return;
                }
                break;
            case 1164372526:
                if (!cardStatus.equals(QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED)) {
                    return;
                }
                break;
            case 1948342084:
                if (!cardStatus.equals("initial")) {
                    return;
                }
                break;
            default:
                return;
        }
        ((AnswerAttemptV9ViewModel) getMViewModel()).requestQuestionVideoGeneration(H0(), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.r
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.c1(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2() {
        t0();
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(0);
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).errorView.setVisibility(8);
        I2();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$retryAnswer$1(this, null), 2, (Object) null);
    }

    public final void c2() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.z
            @Override // java.lang.Runnable
            public final void run() {
                AnswerAttemptFragmentV9.d2(this.a);
            }
        }, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1() {
        this.mAnimationHandler.removeCallbacksAndMessages(null);
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).tvSolveAnimation.animate().cancel();
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).tvSolveAnimation.setAlpha(0.0f);
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).tvSolveAnimation.setVisibility(8);
    }

    public final void e2() {
        Observer<JPushMessageBean> observer = this.pushObserver;
        if (observer != null) {
            LiveEventBus.get(JPushReceiverKt.PUSH_SOLVE_SUCCESS_KEY, JPushMessageBean.class).removeObserver(observer);
        }
        Observer<JPushMessageBean> observer2 = new Observer() { // from class: com.mathsolvenow.panda.ui.detail.v9.t
            public final void onChanged(Object obj) {
                AnswerAttemptFragmentV9.f2(this.a, (JPushMessageBean) obj);
            }
        };
        this.pushObserver = observer2;
        LiveEventBus.get(JPushReceiverKt.PUSH_SOLVE_SUCCESS_KEY, JPushMessageBean.class).observe(getViewLifecycleOwner(), observer2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.HistoryRenderHost
    public void ensureWebViewVisible() {
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).errorView.setVisibility(8);
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g2() {
        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).errorView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "errorView");
        ViewExtKt.clickNoRepeat$default(linearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.y0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragmentV9.h2(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.HistoryRenderHost
    @NotNull
    public CompatRenderMeta getCompatRenderMeta() {
        String str;
        String language = LanguageUtil.INSTANCE.getLanguage();
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zIsDarkMode = appearanceManager.isDarkMode(contextRequireContext);
        String str2 = this.latestCompatSolveLanguage;
        if (str2 == null) {
            str = language;
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                str = language;
            } else {
                str = str2;
            }
        }
        int i = getResources().getDisplayMetrics().widthPixels;
        boolean zR1 = r1();
        Boolean bool = this.latestCompatHasThinking;
        boolean z = this.compatShowFollowUpHistory;
        String str3 = this.currentQuestionRenderProtocol;
        return new CompatRenderMeta(zIsDarkMode, str, language, i, false, null, false, zR1, bool, null, z, str3, Intrinsics.areEqual(str3, RenderProtocol.LEGACY_V4) && CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(this.currentQuestionRenderProtocol), true, false, false, !CacheUtil.INSTANCE.isPlusUser(), 49776, null);
    }

    public final String i0(CommonGenerationState status) {
        int i = WhenMappings.$EnumSwitchMapping$1[status.ordinal()];
        if (i != 1) {
            return i != 3 ? "initial" : "failure";
        }
        return "success";
    }

    public final boolean i2() {
        return CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(this.currentQuestionRenderProtocol);
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        LogUtils.INSTANCE.debugInfo(this.TAG, "Fragment初始化: questionId=" + H0() + ", answerId=" + A0() + ", attemptNo=" + B0() + ", isLast=" + p1());
        this.hasShownBreathingLight = false;
        this.graphMarkdownContentBuilder = null;
        this.latestGraphDataForCompatStream = null;
        n1();
        l1();
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.detail.v9.u
            public final void onChanged(Object obj) throws JSONException {
                AnswerAttemptFragmentV9.o1(this.a, (Boolean) obj);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        this.isInitialized = true;
        m1();
    }

    public final boolean j2(SolvedProblem problem) {
        String questionRenderProtocol;
        if (problem == null || (questionRenderProtocol = problem.getQuestionRenderProtocol()) == null) {
            questionRenderProtocol = RenderProtocol.LEGACY_V4;
        }
        return CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(questionRenderProtocol);
    }

    public final boolean k2(SolvedProblem problem) {
        String questionRenderProtocol;
        if (problem == null || (questionRenderProtocol = problem.getQuestionRenderProtocol()) == null) {
            questionRenderProtocol = RenderProtocol.LEGACY_V4;
        }
        return Intrinsics.areEqual(questionRenderProtocol, RenderProtocol.LEGACY_V4) && CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(questionRenderProtocol);
    }

    public final V9SolvingData m0(V9SolvingData solvingData, SolvedProblem problem) {
        String graphDesc;
        if (!k2(problem) || problem == null || (graphDesc = problem.getGraphDesc()) == null) {
            return solvingData;
        }
        if (StringsKt.isBlank(graphDesc)) {
            graphDesc = null;
        }
        if (graphDesc == null) {
            return solvingData;
        }
        V9FinalAnswer finalAnswer = solvingData.getFinalAnswer();
        V9FinalAnswerData data = finalAnswer != null ? finalAnswer.getData() : null;
        String content = data != null ? data.getContent() : null;
        if (content == null) {
            content = "";
        }
        if (StringsKt.contains(content, "<graph>", true)) {
            return solvingData;
        }
        if (StringsKt.contains$default(content, "\"axisType\"", false, 2, (Object) null) && StringsKt.contains$default(content, "\"commands\"", false, 2, (Object) null)) {
            return solvingData;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(StringsKt.trimEnd(content).toString());
        if (sb.length() > 0) {
            sb.append("\n\n");
        }
        sb.append("<graph>");
        sb.append(graphDesc);
        sb.append("</graph>");
        String string = sb.toString();
        return V9SolvingData.copy$default(solvingData, null, (finalAnswer == null || data == null) ? new V9FinalAnswer("legacy_graph_final_answer", "final_answer", null, new V9FinalAnswerData(string)) : V9FinalAnswer.copy$default(finalAnswer, null, null, null, data.copy(string), 7, null), null, null, null, null, 61, null);
    }

    public final void m1() {
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.setCallback(new AnswerAttemptFragmentV9$initTeXCallBack$1(this));
        }
        TeXViewV4 teXViewV5 = this.texViewV4;
        if (teXViewV5 != null) {
            teXViewV5.setOnScrollToBottomListener(new NestedScrollWebView.OnScrollToBottomListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initTeXCallBack$2
                @Override // com.mathsolvenow.panda.app.util.NestedScrollWebView.OnScrollToBottomListener
                public void onScrollToBottom() {
                    if (this.a.isActive()) {
                        LogUtils.INSTANCE.debugInfo(this.a.TAG, "✅ 原生监听：WebView滑动到底部");
                        this.a.s0();
                    }
                }
            });
        }
    }

    public final JSONObject n0(String streamContent, SolvedProblem problem, CompatRenderMeta meta, CompatRenderMedia media) {
        String others;
        HistoryCompatPayloadDecision historyCompatPayloadDecisionA2 = a2(streamContent);
        if (historyCompatPayloadDecisionA2.getRoute() == HistoryCompatPayloadRoute.CHART_COMPONENT) {
            JSONObject chartComponent = historyCompatPayloadDecisionA2.getChartComponent();
            return chartComponent == null ? D0().fromMarkdownContent(streamContent, meta, media) : D0().fromChartStepsComponent(chartComponent, meta, media);
        }
        RawGraphData rawGraphData = null;
        try {
            V9OthersData v9OthersData = (V9OthersData) GsonUtils.fromJson(streamContent, V9OthersData.class);
            String others2 = v9OthersData != null ? v9OthersData.getOthers() : null;
            others = (others2 == null || others2.length() == 0 || v9OthersData == null) ? null : v9OthersData.getOthers();
        } catch (Exception unused) {
        }
        if (others != null) {
            streamContent = others;
        }
        LegacyGraphContentExtractor.ExtractedLegacyGraph extractedLegacyGraphExtract$default = LegacyGraphContentExtractor.extract$default(LegacyGraphContentExtractor.INSTANCE, streamContent, false, 2, null);
        String markdownContent = extractedLegacyGraphExtract$default.getMarkdownContent();
        String graphJson = extractedLegacyGraphExtract$default.getGraphJson();
        if (graphJson == null) {
            graphJson = problem != null ? problem.getGraphDesc() : null;
        }
        RawGraphData graphData = extractedLegacyGraphExtract$default.getGraphData();
        if (graphData != null) {
            rawGraphData = graphData;
        } else if (graphJson != null) {
            if (graphJson.length() <= 0) {
                graphJson = null;
            }
            if (graphJson != null) {
                rawGraphData = (RawGraphData) GsonUtils.fromJson(graphJson, RawGraphData.class);
            }
        }
        if (rawGraphData != null) {
            CompatSolveContentMapper compatSolveContentMapperD0 = D0();
            if (markdownContent == null) {
                markdownContent = "";
            }
            return compatSolveContentMapperD0.fromGraphContent(markdownContent, rawGraphData, meta, media);
        }
        CompatSolveContentMapper compatSolveContentMapperD1 = D0();
        if (markdownContent == null) {
            markdownContent = "";
        }
        return compatSolveContentMapperD1.fromMarkdownContent(markdownContent, meta, media);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1() {
        View preloadedWebView;
        TeXViewV4 teXViewV4;
        TeXViewV4 teXViewV5 = null;
        try {
            FrameLayout frameLayout = ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).texViewV4Container;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "texViewV4Container");
            try {
                TeXViewPreloader teXViewPreloader = TeXViewPreloader.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                preloadedWebView = teXViewPreloader.getPreloadedWebView(contextRequireContext, TeXViewPreloader.TeXViewType.V4);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "获取预加载 WebView 失败: " + e.getMessage());
                preloadedWebView = null;
            }
            if (preloadedWebView == null || !(preloadedWebView instanceof TeXViewV4)) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "⚠️ 预加载的 TeXViewV4 不可用，创建新实例");
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                teXViewV4 = new TeXViewV4(contextRequireContext2, null, 0, 6, null);
                frameLayout.addView(teXViewV4);
                teXViewV4.markUsageStart();
            } else {
                LogUtils.INSTANCE.debugInfo(this.TAG, "✅ 使用预加载的 TeXViewV4");
                TeXViewV4 teXViewV6 = (TeXViewV4) preloadedWebView;
                frameLayout.addView(teXViewV6);
                teXViewV6.markUsageStart();
                teXViewV4 = (TeXViewV4) preloadedWebView;
            }
            this.texViewV4 = teXViewV4;
            m1();
        } catch (Exception e2) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "❌ 初始化 TeXViewV4 失败: " + e2.getMessage());
            try {
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                TeXViewV4 teXViewV7 = new TeXViewV4(contextRequireContext3, null, 0, 6, null);
                ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).texViewV4Container.addView(teXViewV7);
                teXViewV7.markUsageStart();
                m1();
                teXViewV5 = teXViewV7;
            } catch (Exception e3) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "❌ 降级创建 WebView 也失败: " + e3.getMessage());
            }
            this.texViewV4 = teXViewV5;
        }
    }

    public final CompatRenderMedia o0(SolvedProblem problem, String displayModulesJson) {
        if (problem == null || k2(problem)) {
            return null;
        }
        List<String> displayModules = QuestionStatusFieldMapper.INSTANCE.parseDisplayModules(displayModulesJson);
        u1(problem, displayModules);
        return new CompatRenderMedia(displayModules, problem.getHtmlVideoStatus(), problem.getHtmlVideoCoverUrl(), problem.getHtmlImages());
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmDbFragment
    public void onDestroyView() {
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.hideAnnotationEntry(A0());
        }
        P2();
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.onFragmentDestroyView();
        }
        super.onDestroyView();
        Job job = this.eventStreamJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.eventStreamJob = null;
        this.mAnimationHandler.removeCallbacksAndMessages(null);
        Observer<JPushMessageBean> observer = this.pushObserver;
        if (observer != null) {
            LiveEventBus.get(JPushReceiverKt.PUSH_SOLVE_SUCCESS_KEY, JPushMessageBean.class).removeObserver(observer);
        }
        this.pushObserver = null;
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        super.onResume();
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.onFragmentResume();
        }
        syncAnnotationEntry();
        if (this.isInitialized) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
            r0();
        }
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, savedInstanceState);
        view.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.s
            @Override // java.lang.Runnable
            public final void run() {
                AnswerAttemptFragmentV9.z1(this.a);
            }
        });
    }

    public final JSONObject p0(String streamContent, int questionType, SolvedProblem problem, CompatRenderMeta meta, CompatRenderMedia media) {
        JSONObject jSONObjectFromQuestionSingleData;
        JSONObject jSONObject = null;
        if (StringsKt.isBlank(streamContent)) {
            return null;
        }
        try {
            if (questionType != 1) {
                jSONObjectFromQuestionSingleData = questionType != 2 ? n0(streamContent, problem, meta, media) : D0().fromQuestionMultipleData((V9QuestionMultipleData) GsonUtils.fromJson(streamContent, V9QuestionMultipleData.class), meta, media);
            } else {
                jSONObjectFromQuestionSingleData = D0().fromQuestionSingleData((V9QuestionSingleData) GsonUtils.fromJson(streamContent, V9QuestionSingleData.class), meta, media);
            }
            jSONObject = jSONObjectFromQuestionSingleData;
            return jSONObject;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "buildFinalCompatSolveContentFromStoredPayload 失败: " + e.getMessage());
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Map<String, ? extends Object> mapI0 = I0();
            mapI0.put(V9EventType.ContentSection.QUESTION_TYPE, Integer.valueOf(questionType));
            Object questionRenderProtocol = problem != null ? problem.getQuestionRenderProtocol() : jSONObject;
            if (questionRenderProtocol == null) {
                questionRenderProtocol = "";
            }
            mapI0.put("renderProtocol", questionRenderProtocol);
            String message = e.getMessage();
            mapI0.put("error", StringsKt.take(message != null ? message : "", 80));
            Unit unit = Unit.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.Solve_Compat_Render_Rebuild_Fail, mapI0);
            return jSONObject;
        }
    }

    public final boolean p1() {
        return ((Boolean) this.isLast.getValue()).booleanValue();
    }

    public final RenderStrategy q0(SolvedProblem problem) {
        return RenderStrategyFactory.INSTANCE.create(j2(problem), this, G0(), D0());
    }

    public final void r0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragmentV9$checkAndShowAskHistory$1(this, null), 3, (Object) null);
    }

    public final boolean r1() {
        return MoreAIType.INSTANCE.isMultiModel(z0());
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.HistoryRenderHost
    public boolean renderCompatHistoryMarkdownOrGraphQuestion(@NotNull String streamContent, @Nullable SolvedProblem problem, @NotNull String feedbackState, @Nullable CompatRenderMedia media) {
        Intrinsics.checkNotNullParameter(streamContent, "streamContent");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        try {
            ensureWebViewVisible();
            M0().ensureCompatPageLoaded();
            CompatRenderMeta compatRenderMetaC0 = C0(problem);
            G0().renderCompatHistorySolveContent(n0(streamContent, problem, compatRenderMetaC0.copy((130559 & 1) != 0 ? compatRenderMetaC0.darkMode : false, (130559 & 2) != 0 ? compatRenderMetaC0.language : null, (130559 & 4) != 0 ? compatRenderMetaC0.uiLanguage : null, (130559 & 8) != 0 ? compatRenderMetaC0.containerWidth : 0, (130559 & 16) != 0 ? compatRenderMetaC0.isStreamDone : false, (130559 & 32) != 0 ? compatRenderMetaC0.experimentTags : null, (130559 & 64) != 0 ? compatRenderMetaC0.isVisualAnnotation : false, (130559 & 128) != 0 ? compatRenderMetaC0.isMultiModel : false, (130559 & 256) != 0 ? compatRenderMetaC0.hasThinking : null, (130559 & 512) != 0 ? compatRenderMetaC0.feedbackState : feedbackState, (130559 & 1024) != 0 ? compatRenderMetaC0.showFollowUpHistory : false, (130559 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? compatRenderMetaC0.renderProtocol : null, (130559 & 4096) != 0 ? compatRenderMetaC0.legacyCompatMode : false, (130559 & 8192) != 0 ? compatRenderMetaC0.componentTabsInH5 : false, (130559 & 16384) != 0 ? compatRenderMetaC0.isAITutorV2EnterEnable : false, (130559 & 32768) != 0 ? compatRenderMetaC0.aitutorEntryDismissed : false, (130559 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? compatRenderMetaC0.showUpgradeVip : false), media));
            LogUtils.INSTANCE.debugInfo(this.TAG, "✅ [renderCompatHistoryMarkdownOrGraphQuestion] 已发送 compat 历史 fallback/图表内容");
            return true;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "renderCompatHistoryMarkdownOrGraphQuestion 失败，回退 legacy: " + e.getMessage());
            return false;
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.HistoryRenderHost
    public void renderLegacyHistoryMarkdownOrGraphQuestion(@NotNull String streamContent, @Nullable SolvedProblem problem) throws JSONException {
        Intrinsics.checkNotNullParameter(streamContent, "streamContent");
        Q1(streamContent, problem);
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.HistoryRenderHost
    public void renderLegacyStemSolvingResult(@NotNull V9SolvingData solvingData) {
        Intrinsics.checkNotNullParameter(solvingData, "solvingData");
        V1(solvingData);
    }

    public final void reportCurrentRenderStateForMonitoring() {
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.reportCurrentRenderState();
        }
    }

    public final void s1() {
        if (this.hasLoggedGraphView) {
            return;
        }
        this.hasLoggedGraphView = true;
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_View, I0());
    }

    public final void syncAnnotationEntry() {
        if (isActive()) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
        }
    }

    public final void t0() {
        P2();
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.clear();
        }
        TeXViewV4 teXViewV5 = this.texViewV4;
        if (teXViewV5 != null) {
            teXViewV5.setVisibility(8);
        }
    }

    public final void t1(String url, String reason, Map<String, ? extends Object> reportParams) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Map<String, ? extends Object> mutableMap = MapsKt.toMutableMap(reportParams);
        mutableMap.put("url", url);
        if (reason == null) {
            reason = "";
        }
        mutableMap.put("reason", reason);
        Unit unit = Unit.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.animation_download_failed, mutableMap);
    }

    public final void toAskForMsg(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragmentV9$toAskForMsg$1$1(this, msg, activity, null), 3, (Object) null);
        }
    }

    public final void u1(SolvedProblem problem, Collection<String> displayModules) {
        if (!this.hasLoggedVisualsSectionExpose && displayModules.contains(QuestionStatusFieldMapper.MODULE_IMAGE_GALLERY)) {
            List<ImageGalleryItem> listD1 = D1(problem.getHtmlImages());
            if (listD1.isEmpty()) {
                return;
            }
            this.hasLoggedVisualsSectionExpose = true;
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (ImageGalleryItem imageGalleryItem : listD1) {
                jSONArray.put(imageGalleryItem.getImageUrl());
                jSONArray2.put(imageGalleryItem.getDomain());
            }
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Map<String, ? extends Object> mapI0 = I0();
            mapI0.put("imageCount", Integer.valueOf(listD1.size()));
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            mapI0.put("visualUrl", string);
            String string2 = jSONArray2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            mapI0.put("visualSource", string2);
            Unit unit = Unit.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.visuals_section_expose, mapI0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0() {
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).animationLayout.setVisibility(8);
        ((LayoutAnswerAttemptPlaceholderV9Binding) getMDatabind()).errorView.setVisibility(8);
        TeXViewV4 teXViewV4 = this.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.setVisibility(0);
        }
    }

    public final JSONObject w0(JSONObject rawObject) throws JSONException {
        for (String str : CompatRenderWhitelist.INSTANCE.getChartComponentJsonKeys()) {
            JSONObject jSONObjectOptJSONObject = rawObject.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                if (!jSONObjectOptJSONObject.has("componentType")) {
                    jSONObjectOptJSONObject.put("componentType", str);
                }
                return jSONObjectOptJSONObject;
            }
        }
        return null;
    }

    public final CommonGenerationState w1(String status) {
        return CommonGenerationState.INSTANCE.fromRaw(status);
    }

    public final void x1() {
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.onCompatRealPayloadDispatched(A0());
        }
    }

    public final void y1() {
        SolveyStreamDetailActivityV9 activity = getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.setPageShowFinalTime();
        }
        FragmentActivity activity2 = getActivity();
        SolveDetailHelper solveDetailHelper = activity2 instanceof SolveDetailHelper ? (SolveDetailHelper) activity2 : null;
        if (solveDetailHelper != null) {
            solveDetailHelper.showBottomAsk();
        }
        c2();
        syncAnnotationEntry();
    }

    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadDecision;", "", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadRoute;", "route", "Lorg/json/JSONObject;", "chartComponent", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadRoute;Lorg/json/JSONObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadRoute;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$HistoryCompatPayloadRoute;", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HistoryCompatPayloadDecision {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final HistoryCompatPayloadRoute route;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final JSONObject chartComponent;

        public HistoryCompatPayloadDecision(@NotNull HistoryCompatPayloadRoute historyCompatPayloadRoute, @Nullable JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(historyCompatPayloadRoute, "route");
            this.route = historyCompatPayloadRoute;
            this.chartComponent = jSONObject;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final JSONObject getChartComponent() {
            return this.chartComponent;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HistoryCompatPayloadRoute getRoute() {
            return this.route;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoryCompatPayloadDecision)) {
                return false;
            }
            HistoryCompatPayloadDecision historyCompatPayloadDecision = (HistoryCompatPayloadDecision) other;
            return this.route == historyCompatPayloadDecision.route && Intrinsics.areEqual(this.chartComponent, historyCompatPayloadDecision.chartComponent);
        }

        public int hashCode() {
            int iHashCode = this.route.hashCode() * 31;
            JSONObject jSONObject = this.chartComponent;
            return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        @NotNull
        public String toString() {
            return "HistoryCompatPayloadDecision(route=" + this.route + ", chartComponent=" + this.chartComponent + ")";
        }

        public /* synthetic */ HistoryCompatPayloadDecision(HistoryCompatPayloadRoute historyCompatPayloadRoute, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(historyCompatPayloadRoute, (i & 2) != 0 ? null : jSONObject);
        }
    }
}
