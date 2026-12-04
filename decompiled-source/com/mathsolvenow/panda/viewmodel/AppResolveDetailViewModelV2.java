package com.mathsolvenow.panda.viewmodel;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import cn.jpush.android.api.JPushInterface;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.LanguageUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.Gson;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.SolveStreamHelper;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.SolveLanguageConfig;
import com.mathsolvenow.panda.app.util.compress.CompressOptions;
import com.mathsolvenow.panda.app.util.compress.ImageCompressManager;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.bean.AnswerType;
import com.mathsolvenow.panda.data.model.bean.ArtQuestionMultipleInfo;
import com.mathsolvenow.panda.data.model.bean.ArtQuestionSingleInfo;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.QuestionAnwserRequest;
import com.mathsolvenow.panda.data.model.bean.QuestionScan;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.CommandType;
import com.mathsolvenow.panda.ui.detail.ContentSectionType;
import com.mathsolvenow.panda.ui.detail.GraphData;
import com.mathsolvenow.panda.ui.detail.JsonRenderCategory;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import com.mathsolvenow.panda.ui.detail.RenderStyleV2;
import com.mathsolvenow.panda.ui.detail.RenderTypeV2;
import com.mathsolvenow.panda.ui.detail.SectionTypeV2;
import com.mathsolvenow.panda.ui.detail.SolveModel;
import com.mathsolvenow.panda.ui.detail.SolveQuestionType;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mathsolvenow.panda.ui.detail.StepItemV2;
import com.mathsolvenow.panda.ui.detail.StreamDataInfoV2;
import com.mathsolvenow.panda.ui.detail.StreamResponseDataV2;
import com.mathsolvenow.panda.ui.detail.WebViewEventV2;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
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
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0003J]\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0014\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010#\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010'J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010(J'\u0010)\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020 ¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020 ¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\u0003J\u0017\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u0010\u0003J\r\u00105\u001a\u00020 ¢\u0006\u0004\b5\u0010,J9\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020 ¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010\u0003J\u0018\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020DH\u0082@¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\nH\u0082@¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0004H\u0002¢\u0006\u0004\bJ\u0010(J$\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0082@¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0004H\u0002¢\u0006\u0004\bO\u0010'J\u0017\u0010Q\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0004H\u0002¢\u0006\u0004\bQ\u0010'J0\u0010V\u001a\u00020 2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0004H\u0082@¢\u0006\u0004\bV\u0010WJ\u0018\u0010X\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\bX\u0010YJ)\u0010Z\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\bZ\u0010*JY\u0010]\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b]\u0010^J'\u0010_\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b_\u0010`J!\u0010d\u001a\u00020\n2\u0006\u0010b\u001a\u00020a2\b\b\u0002\u0010c\u001a\u00020\u0004H\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010h\u001a\u00020 2\u0006\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\nH\u0002¢\u0006\u0004\bj\u0010\u0003J\u0017\u0010k\u001a\u00020\n2\u0006\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\n2\u0006\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bm\u0010lJ\u0017\u0010o\u001a\u00020\n2\u0006\u0010n\u001a\u00020\u0004H\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\nH\u0002¢\u0006\u0004\bq\u0010\u0003J\u0017\u0010t\u001a\u00020\n2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\bt\u0010uJ#\u0010x\u001a\u00020\n2\b\u0010s\u001a\u0004\u0018\u00010\u00042\b\u0010w\u001a\u0004\u0018\u00010vH\u0002¢\u0006\u0004\bx\u0010yJ\u001f\u0010{\u001a\u00020\n2\u0006\u0010s\u001a\u00020r2\u0006\u0010z\u001a\u00020\u0004H\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\n2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\b}\u0010uJ\u0017\u0010~\u001a\u00020\n2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\b~\u0010uJ\u0017\u0010\u007f\u001a\u00020\n2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\b\u007f\u0010uJ\u001c\u0010\u0081\u0001\u001a\u00020\u00042\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0005\b\u0081\u0001\u0010'J\u0019\u0010\u0082\u0001\u001a\u00020\n2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0005\b\u0082\u0001\u0010uJ\u0019\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0005\b\u0083\u0001\u0010uJ\u001a\u0010\u0085\u0001\u001a\u00020\n2\u0007\u0010\u0084\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u0085\u0001\u0010pJ\u001b\u0010\u0087\u0001\u001a\u00020\n2\u0007\u0010\u0086\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JQ\u0010\u008f\u0001\u001a\u00020\n2\u0007\u0010\u0089\u0001\u001a\u00020\u00042\u0007\u0010\u008a\u0001\u001a\u00020\u00042\u0014\u0010\u008c\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u008b\u00012\u0015\u0010\u008e\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u008d\u0001\u0012\u0004\u0012\u00020\n0\u008b\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0091\u0001\u001a\u00020\n2\b\u0010\u0081\u0001\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0011\u0010\u0093\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0093\u0001\u0010\u0003J\u0011\u0010\u0094\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0094\u0001\u0010\u0003J\u0011\u0010\u0095\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0095\u0001\u0010\u0003J\u001a\u0010\u0096\u0001\u001a\u00020\u00042\u0007\u0010\u0089\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u0096\u0001\u0010'J,\u0010\u0099\u0001\u001a\u00020\u00042\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\t\b\u0002\u0010\u0098\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001e\u0010\u009b\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000f\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010(R*\u0010\u009e\u0001\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0005\b \u0001\u0010?\"\u0006\b¡\u0001\u0010¢\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R'\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0005\u0010\u009c\u0001\u001a\u0005\b¥\u0001\u0010(\"\u0005\b¦\u0001\u0010pR'\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0006\u0010\u009c\u0001\u001a\u0005\b§\u0001\u0010(\"\u0005\b¨\u0001\u0010pR)\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\b\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R'\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\t\u0010\u009c\u0001\u001a\u0005\b®\u0001\u0010(\"\u0005\b¯\u0001\u0010pR+\u0010°\u0001\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b°\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R1\u0010·\u0001\u001a\n\u0012\u0005\u0012\u00030¶\u00010µ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u001d\u0010¾\u0001\u001a\u00030½\u00018\u0006¢\u0006\u0010\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\b¾\u0001\u0010À\u0001R$\u0010Â\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002010Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010Ä\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010¿\u0001R\u0019\u0010Å\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R$\u0010È\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020v0\u00120Ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R,\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001b\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010\u009c\u0001R\u0019\u0010Û\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Æ\u0001R\u0019\u0010Ü\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Æ\u0001R \u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020D0Ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R%\u0010á\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020D0à\u00010Ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010É\u0001R*\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020D0â\u00018\u0006¢\u0006\u0017\n\u0006\bã\u0001\u0010ä\u0001\u0012\u0005\bç\u0001\u0010\u0003\u001a\u0006\bå\u0001\u0010æ\u0001R\u0018\u0010é\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0018\u0010ë\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ê\u0001R\u001f\u0010í\u0001\u001a\u00030ì\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\bí\u0001\u0010î\u0001\u0012\u0005\bï\u0001\u0010\u0003R\u0018\u0010ð\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010¿\u0001R\u0018\u0010ñ\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010¿\u0001R+\u0010ò\u0001\u001a\u0004\u0018\u00010v8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R\u001a\u0010ø\u0001\u001a\u00030½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010¿\u0001R,\u0010ú\u0001\u001a\u0005\u0018\u00010ù\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0085\u0001R%\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u000e\u0010\u009c\u0001\u001a\u0005\b\u0081\u0002\u0010(\"\u0005\b\u0082\u0002\u0010pR\u001c\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0018\u0010\u0086\u0002\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010¿\u0001R\u001e\u0010\u0088\u0002\u001a\t\u0012\u0004\u0012\u00020D0\u0087\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u0017\u0010\u008a\u0002\u001a\u00020\u00108\u0002X\u0082D¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u0085\u0001R\u0018\u0010\u008b\u0002\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010¿\u0001R\u0018\u0010\u008c\u0002\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010¿\u0001¨\u0006\u008d\u0002"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "from", "Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;", "questionScan", "questionPicPath", "", "setInitData", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;Ljava/lang/String;)V", "startProcessingEvents", "answerId", "fromAnswerId", "", "reAnswerCount", "", "selectedTags", "userInput", "Landroid/net/Uri;", "imageUris", "solveLanguage", "reAnswer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "curAnswerAIType", "reAnswerForMoreAI", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "ensureAttemptZeroExists", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isReenter", "isFirstStart", "ensureActiveAttemptStarted", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;)V", "ocrLanguage", "getSolveLanguage", "(Ljava/lang/String;)Ljava/lang/String;", "()Ljava/lang/String;", "questionAnswer", "(Ljava/lang/String;ZLjava/lang/String;)V", "isReAnswerIng", "()Z", "isSwitching", "setLanguageSwitching", "(Z)V", "updateSolveUnred", "", "getAnswerStartTime", "(Ljava/lang/String;)Ljava/lang/Long;", "cleanup", "isHaveRequest", "rawContent", "width", "height", "language", "isFullScreen", "parseAndBuildGraphData", "(Ljava/lang/String;IILjava/lang/String;Z)Ljava/lang/String;", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "s", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", CampaignEx.JSON_KEY_AD_R, "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "A", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "event", "m", "(Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "compressedFilePaths", "R", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RewardPlus.NAME, "u", "md5Hex", "z", "Ljava/io/File;", "file", "uploadUrl", "contentType", "T", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "selectTagString", "pathUrls", "D", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "L", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/data/model/bean/QuestionAnwserRequest;", TtmlNode.TAG_BODY, "requestUrl", "E", "(Lcom/mathsolvenow/panda/data/model/bean/QuestionAnwserRequest;Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/ui/detail/StreamResponseDataV2;", "streamData", "v", "(Lcom/mathsolvenow/panda/ui/detail/StreamResponseDataV2;)Z", "n", CampaignEx.JSON_KEY_AD_K, "(Lcom/mathsolvenow/panda/ui/detail/StreamResponseDataV2;)V", "C", "contentError", "K", "(Ljava/lang/String;)V", "S", "Lcom/mathsolvenow/panda/ui/detail/StreamDataInfoV2;", DataSchemeDataSource.SCHEME_DATA, "w", "(Lcom/mathsolvenow/panda/ui/detail/StreamDataInfoV2;)V", "Lcom/mathsolvenow/panda/ui/detail/StepItemV2;", "stepTitle", "l", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/StepItemV2;)V", "renderType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/ui/detail/StreamDataInfoV2;Ljava/lang/String;)V", "y", "g", "f", "line", "t", "e", "x", "solvelyTime", "I", V9EventType.ContentSection.QUESTION_TYPE, "O", "(I)V", "url", "jsonBody", "Lkotlin/Function1;", "onLine", "", "onError", "N", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "J", "(Ljava/lang/Throwable;)V", "Q", "j", "B", "o", "urls", "maxLen", "h", "(Ljava/util/List;I)Ljava/lang/String;", "GRAPH_REGEX", "Ljava/lang/String;", "getGRAPH_REGEX", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "getRepository", "setRepository", "(Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;)V", "attemptRepository", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "getQuestionId", "setQuestionId", "getFrom", "setFrom", "Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;", "getQuestionScan", "()Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;", "setQuestionScan", "(Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;)V", "getQuestionPicPath", "setQuestionPicPath", "isMultipleMode", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setMultipleMode", "(Ljava/lang/Boolean;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "solvedProblem", "Landroidx/lifecycle/MutableLiveData;", "getSolvedProblem", "()Landroidx/lifecycle/MutableLiveData;", "setSolvedProblem", "(Landroidx/lifecycle/MutableLiveData;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFirstParse", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "", "answerStartTimeMap", "Ljava/util/Map;", "isNotConsume", "isStreamError", "Z", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_steps", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lokhttp3/Call;", "currentCall", "Lokhttp3/Call;", "Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;", "mCurRenderType", "Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;", "getMCurRenderType", "()Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;", "setMCurRenderType", "(Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;)V", "Lcom/mathsolvenow/panda/ui/detail/RenderStyleV2;", "mRenderStyle", "Lcom/mathsolvenow/panda/ui/detail/RenderStyleV2;", "Lcom/mathsolvenow/panda/ui/detail/JsonRenderCategory;", "mHumanitiesCategory", "Lcom/mathsolvenow/panda/ui/detail/JsonRenderCategory;", "humanitiesBuffer", "humanitiesStarted", "humanitiesFirstTokenUploaded", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_webViewEventV2", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "_eventSource", "Lkotlinx/coroutines/flow/Flow;", "webViewEventsV2", "Lkotlinx/coroutines/flow/Flow;", "getWebViewEventsV2", "()Lkotlinx/coroutines/flow/Flow;", "getWebViewEventsV2$annotations", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "queueMutex", "Lkotlinx/coroutines/CoroutineDispatcher;", "emitDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getEmitDispatcher$annotations", "isUploadFirstToken", "isUploadLastToken", "finalAnswerItem", "Lcom/mathsolvenow/panda/ui/detail/StepItemV2;", "getFinalAnswerItem", "()Lcom/mathsolvenow/panda/ui/detail/StepItemV2;", "setFinalAnswerItem", "(Lcom/mathsolvenow/panda/ui/detail/StepItemV2;)V", "isSaveQuestionType", "Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType;", "mCurrentQuestionType", "Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType;", "getMCurrentQuestionType", "()Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType;", "setMCurrentQuestionType", "(Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType;)V", "answerPosition", "getAnswerId", "setAnswerId", "Lkotlinx/coroutines/Job;", "uploadsJob", "Lkotlinx/coroutines/Job;", "isCollectorReady", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "preEventsQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "PRE_EVENTS_MAX", "isRequest", "isLanguageSwitching", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,1715:1\n189#2:1716\n116#3,10:1717\n126#3:1728\n116#3,8:1731\n125#3:1741\n1#4:1727\n1869#5,2:1729\n295#5,2:1739\n1563#5:1742\n1634#5,3:1743\n774#5:1746\n865#5,2:1747\n1563#5:1779\n1634#5,3:1780\n230#6,5:1749\n230#6,5:1754\n230#6,5:1759\n230#6,5:1764\n230#6,5:1769\n230#6,5:1774\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2\n*L\n148#1:1716\n287#1:1717,10\n287#1:1728\n558#1:1731,8\n558#1:1741\n304#1:1729,2\n561#1:1739,2\n592#1:1742\n592#1:1743,3\n592#1:1746\n592#1:1747,2\n1695#1:1779\n1695#1:1780,3\n1173#1:1749,5\n1196#1:1754,5\n1223#1:1759,5\n1263#1:1764,5\n1289#1:1769,5\n1424#1:1774,5\n*E\n"})
public final class AppResolveDetailViewModelV2 extends BaseViewModel {
    private final int PRE_EVENTS_MAX;

    @NotNull
    private final MutableStateFlow<SharedFlow<WebViewEventV2>> _eventSource;

    @NotNull
    private MutableSharedFlow<WebViewEventV2> _webViewEventV2;

    @NotNull
    private String answerId;
    private int answerPosition;

    @Nullable
    private AnswerAttemptRepository attemptRepository;

    @Nullable
    private Call currentCall;

    @NotNull
    private final CoroutineDispatcher emitDispatcher;

    @Nullable
    private StepItemV2 finalAnswerItem;

    @Nullable
    private String from;

    @Nullable
    private String humanitiesBuffer;
    private boolean humanitiesFirstTokenUploaded;
    private boolean humanitiesStarted;

    @NotNull
    private final AtomicBoolean isCollectorReady;

    @NotNull
    private final AtomicBoolean isLanguageSwitching;

    @Nullable
    private Boolean isMultipleMode;

    @NotNull
    private final AtomicBoolean isRequest;

    @NotNull
    private AtomicBoolean isSaveQuestionType;
    private boolean isStreamError;

    @NotNull
    private final AtomicBoolean isUploadFirstToken;

    @NotNull
    private final AtomicBoolean isUploadLastToken;

    @Nullable
    private RenderTypeV2 mCurRenderType;

    @Nullable
    private SolveQuestionType mCurrentQuestionType;

    @Nullable
    private JsonRenderCategory mHumanitiesCategory;

    @Nullable
    private RenderStyleV2 mRenderStyle;

    @NotNull
    private final Mutex mutex;

    @NotNull
    private final ConcurrentLinkedQueue<WebViewEventV2> preEventsQueue;

    @Nullable
    private String questionId;

    @Nullable
    private QuestionScan questionScan;

    @NotNull
    private final Mutex queueMutex;

    @Nullable
    private SolveyRepository repository;

    @Nullable
    private Job uploadsJob;

    @NotNull
    private final Flow<WebViewEventV2> webViewEventsV2;

    @NotNull
    private final String GRAPH_REGEX = "<graph>(.*?)</graph>";

    @Nullable
    private String questionPicPath = "";

    @NotNull
    private MutableLiveData<SolvedProblem> solvedProblem = new MutableLiveData<>();

    @NotNull
    private final AtomicBoolean isFirstParse = new AtomicBoolean(false);

    @NotNull
    private final Map<String, Long> answerStartTimeMap = new LinkedHashMap();

    @NotNull
    private final AtomicBoolean isNotConsume = new AtomicBoolean(true);

    @NotNull
    private final MutableStateFlow<List<StepItemV2>> _steps = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());

    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JsonRenderCategory.values().length];
            try {
                iArr[JsonRenderCategory.QUESTION_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JsonRenderCategory.QUESTION_MULTIPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$ensureActiveAttemptStarted$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$ensureActiveAttemptStarted$1", f = "AppResolveDetailViewModelV2.kt", i = {0, 2, 2, 3, 4}, l = {650, 657, 667, 674, 678}, m = "invokeSuspend", n = {"repo", "last", "needRetry", "last", "last"}, s = {"L$4", "L$3", "I$0", "L$2", "L$3"})
    @SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$ensureActiveAttemptStarted$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1715:1\n1999#2,14:1716\n1#3:1730\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$ensureActiveAttemptStarted$1\n*L\n659#1:1716,14\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ Boolean $isFirstStart;
        final /* synthetic */ boolean $isReenter;
        final /* synthetic */ String $questionId;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z, String str2, Boolean bool, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$isReenter = z;
            this.$answerId = str2;
            this.$isFirstStart = bool;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AppResolveDetailViewModelV2.this.new AnonymousClass1(this.$questionId, this.$isReenter, this.$answerId, this.$isFirstStart, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0216  */
        /* JADX WARN: Code duplicated, block: B:105:0x0222  */
        /* JADX WARN: Code duplicated, block: B:106:0x0224  */
        /* JADX WARN: Code duplicated, block: B:109:0x022b A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:111:0x0238 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:118:0x025b  */
        /* JADX WARN: Code duplicated, block: B:121:0x0265  */
        /* JADX WARN: Code duplicated, block: B:56:0x0143 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x014c A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0168  */
        /* JADX WARN: Code duplicated, block: B:69:0x0183 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:70:0x0184  */
        /* JADX WARN: Code duplicated, block: B:73:0x018a A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0193 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x019c A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x01a2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:79:0x01a4 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x01b4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:82:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:86:0x01c5 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x01d0 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:89:0x01d2 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x01e3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:92:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:94:0x01ed  */
        /* JADX WARN: Code duplicated, block: B:97:0x0207 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x020d A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:95:0x01f2, B:97:0x0207, B:99:0x020d, B:103:0x0218, B:107:0x0225, B:109:0x022b, B:110:0x0231, B:112:0x023f, B:111:0x0238, B:17:0x0049, B:84:0x01bb, B:86:0x01c5, B:87:0x01cb, B:20:0x0062, B:71:0x0186, B:73:0x018a, B:75:0x0193, B:76:0x019c, B:79:0x01a4, B:89:0x01d2, B:23:0x0078, B:41:0x0105, B:56:0x0143, B:57:0x014c, B:59:0x0152, B:62:0x0159, B:67:0x0169, B:26:0x0096, B:33:0x00d4, B:35:0x00dc, B:36:0x00e7, B:38:0x00ed, B:42:0x0108, B:54:0x013e, B:45:0x0116, B:48:0x0121, B:49:0x0128, B:52:0x0138, B:29:0x00b4), top: B:125:0x0011 }] */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
            Throwable th;
            String str;
            String str2;
            Boolean bool;
            AnswerAttemptRepository answerAttemptRepositoryR;
            Object objLoadAttempts;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
            boolean z;
            Object next;
            AnswerAttemptEntity answerAttemptEntity;
            Object byAnswerId;
            String streamContent;
            int i;
            Object byQuestionId;
            boolean z2;
            int i2;
            SolvedProblem solvedProblem;
            String str3;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV4;
            AnswerAttemptEntity answerAttemptEntity2;
            String str4;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV5;
            Boolean bool2;
            AnswerAttemptEntity answerAttemptEntity3;
            String str5;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV6;
            String answerDisplayModel;
            String solveLanguage;
            String str6;
            String fromAnswerId;
            String str7;
            String answerDisplayModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AppResolveDetailViewModelV2 appResolveDetailViewModelV7 = AppResolveDetailViewModelV2.this;
                    str = this.$questionId;
                    boolean z3 = this.$isReenter;
                    str2 = this.$answerId;
                    bool = this.$isFirstStart;
                    Result.Companion companion = Result.Companion;
                    answerAttemptRepositoryR = appResolveDetailViewModelV7.r();
                    this.L$0 = appResolveDetailViewModelV7;
                    this.L$1 = str;
                    this.L$2 = str2;
                    this.L$3 = bool;
                    this.L$4 = answerAttemptRepositoryR;
                    this.Z$0 = z3;
                    this.label = 1;
                    objLoadAttempts = answerAttemptRepositoryR.loadAttempts(str, this);
                    if (objLoadAttempts == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appResolveDetailViewModelV3 = appResolveDetailViewModelV7;
                    z = z3;
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            z = this.Z$0;
                            Boolean bool3 = (Boolean) this.L$2;
                            str = (String) this.L$1;
                            appResolveDetailViewModelV3 = (AppResolveDetailViewModelV2) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            bool = bool3;
                            byAnswerId = obj;
                            answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                            if (answerAttemptEntity == null) {
                                appResolveDetailViewModelV3.isRequest.set(false);
                            } else {
                                streamContent = answerAttemptEntity.getStreamContent();
                                if (streamContent == null && streamContent.length() != 0 && answerAttemptEntity.getStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
                                    i = 0;
                                } else {
                                    i = 1;
                                }
                                SolveyRepository solveyRepositoryS = appResolveDetailViewModelV3.s();
                                this.L$0 = appResolveDetailViewModelV3;
                                this.L$1 = str;
                                this.L$2 = bool;
                                this.L$3 = answerAttemptEntity;
                                this.L$4 = null;
                                this.Z$0 = z;
                                this.I$0 = i;
                                this.label = 3;
                                byQuestionId = solveyRepositoryS.getByQuestionId(str, this);
                                if (byQuestionId == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                z2 = z;
                                i2 = i;
                                solvedProblem = (SolvedProblem) byQuestionId;
                                if (solvedProblem != null) {
                                    appResolveDetailViewModelV3.getSolvedProblem().postValue(solvedProblem);
                                }
                                if (i2 == 0) {
                                    appResolveDetailViewModelV3.isRequest.set(false);
                                } else if (answerAttemptEntity.getAttemptNo() == 0) {
                                    if (z2) {
                                        this.L$0 = appResolveDetailViewModelV3;
                                        this.L$1 = str;
                                        this.L$2 = answerAttemptEntity;
                                        this.L$3 = null;
                                        this.label = 4;
                                        if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        answerAttemptEntity3 = answerAttemptEntity;
                                        str5 = str;
                                        appResolveDetailViewModelV6 = appResolveDetailViewModelV3;
                                        answerAttemptEntity = answerAttemptEntity3;
                                        str = str5;
                                        appResolveDetailViewModelV3 = appResolveDetailViewModelV6;
                                    }
                                    String answerId = answerAttemptEntity.getAnswerId();
                                    answerDisplayModel = answerAttemptEntity.getAnswerDisplayModel();
                                    if (answerDisplayModel == null) {
                                        answerDisplayModel = MoreAIType.Solvely.getValue();
                                    }
                                    appResolveDetailViewModelV3.L(str, answerId, answerDisplayModel);
                                } else {
                                    if (z2) {
                                        this.L$0 = appResolveDetailViewModelV3;
                                        this.L$1 = str;
                                        this.L$2 = bool;
                                        this.L$3 = answerAttemptEntity;
                                        this.label = 5;
                                        if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        answerAttemptEntity2 = answerAttemptEntity;
                                        str4 = str;
                                        appResolveDetailViewModelV5 = appResolveDetailViewModelV3;
                                        bool2 = bool;
                                        answerAttemptEntity = answerAttemptEntity2;
                                        bool = bool2;
                                        str3 = str4;
                                        appResolveDetailViewModelV4 = appResolveDetailViewModelV5;
                                    } else {
                                        AppResolveDetailViewModelV2 appResolveDetailViewModelV8 = appResolveDetailViewModelV3;
                                        str3 = str;
                                        appResolveDetailViewModelV4 = appResolveDetailViewModelV8;
                                    }
                                    LogUtils.INSTANCE.debugInfo("流式", "多模型重新生成答案");
                                    if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                                        solveLanguage = answerAttemptEntity.getSolveLanguage();
                                        if (solveLanguage != null) {
                                            str6 = null;
                                        } else {
                                            str6 = null;
                                        }
                                        String answerId2 = answerAttemptEntity.getAnswerId();
                                        fromAnswerId = answerAttemptEntity.getFromAnswerId();
                                        if (fromAnswerId == null) {
                                            str7 = "";
                                        } else {
                                            str7 = fromAnswerId;
                                        }
                                        answerDisplayModel2 = answerAttemptEntity.getAnswerDisplayModel();
                                        if (answerDisplayModel2 == null) {
                                            answerDisplayModel2 = MoreAIType.Solvely.getValue();
                                        }
                                        appResolveDetailViewModelV4.reAnswerForMoreAI(str3, answerId2, str7, 0, answerDisplayModel2, str6);
                                    } else {
                                        appResolveDetailViewModelV4.isRequest.set(false);
                                    }
                                }
                            }
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                th.printStackTrace();
                                String message = th.getMessage();
                                appResolveDetailViewModelV2.K(message != null ? message : "");
                            }
                            return Unit.INSTANCE;
                        }
                        if (i3 != 3) {
                            if (i3 == 4) {
                                answerAttemptEntity3 = (AnswerAttemptEntity) this.L$2;
                                str5 = (String) this.L$1;
                                appResolveDetailViewModelV6 = (AppResolveDetailViewModelV2) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                answerAttemptEntity = answerAttemptEntity3;
                                str = str5;
                                appResolveDetailViewModelV3 = appResolveDetailViewModelV6;
                                String answerId3 = answerAttemptEntity.getAnswerId();
                                answerDisplayModel = answerAttemptEntity.getAnswerDisplayModel();
                                if (answerDisplayModel == null) {
                                    answerDisplayModel = MoreAIType.Solvely.getValue();
                                }
                                appResolveDetailViewModelV3.L(str, answerId3, answerDisplayModel);
                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
                                th = Result.exceptionOrNull-impl(obj2);
                                if (th != null) {
                                    th.printStackTrace();
                                    String message2 = th.getMessage();
                                    appResolveDetailViewModelV2.K(message2 != null ? message2 : "");
                                }
                                return Unit.INSTANCE;
                            }
                            if (i3 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            answerAttemptEntity2 = (AnswerAttemptEntity) this.L$3;
                            bool2 = (Boolean) this.L$2;
                            str4 = (String) this.L$1;
                            appResolveDetailViewModelV5 = (AppResolveDetailViewModelV2) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            answerAttemptEntity = answerAttemptEntity2;
                            bool = bool2;
                            str3 = str4;
                            appResolveDetailViewModelV4 = appResolveDetailViewModelV5;
                            LogUtils.INSTANCE.debugInfo("流式", "多模型重新生成答案");
                            if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                                solveLanguage = answerAttemptEntity.getSolveLanguage();
                                if (solveLanguage != null || solveLanguage.length() <= 0) {
                                    str6 = null;
                                } else {
                                    str6 = solveLanguage;
                                }
                                String answerId4 = answerAttemptEntity.getAnswerId();
                                fromAnswerId = answerAttemptEntity.getFromAnswerId();
                                if (fromAnswerId == null) {
                                    str7 = "";
                                } else {
                                    str7 = fromAnswerId;
                                }
                                answerDisplayModel2 = answerAttemptEntity.getAnswerDisplayModel();
                                if (answerDisplayModel2 == null) {
                                    answerDisplayModel2 = MoreAIType.Solvely.getValue();
                                }
                                appResolveDetailViewModelV4.reAnswerForMoreAI(str3, answerId4, str7, 0, answerDisplayModel2, str6);
                            } else {
                                appResolveDetailViewModelV4.isRequest.set(false);
                            }
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                th.printStackTrace();
                                String message3 = th.getMessage();
                                appResolveDetailViewModelV2.K(message3 != null ? message3 : "");
                            }
                            return Unit.INSTANCE;
                        }
                        i2 = this.I$0;
                        z2 = this.Z$0;
                        answerAttemptEntity = (AnswerAttemptEntity) this.L$3;
                        Boolean bool4 = (Boolean) this.L$2;
                        str = (String) this.L$1;
                        appResolveDetailViewModelV3 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        byQuestionId = obj;
                        bool = bool4;
                        solvedProblem = (SolvedProblem) byQuestionId;
                        if (solvedProblem != null) {
                            appResolveDetailViewModelV3.getSolvedProblem().postValue(solvedProblem);
                        }
                        if (i2 == 0) {
                            appResolveDetailViewModelV3.isRequest.set(false);
                        } else if (answerAttemptEntity.getAttemptNo() == 0) {
                            if (z2) {
                                this.L$0 = appResolveDetailViewModelV3;
                                this.L$1 = str;
                                this.L$2 = answerAttemptEntity;
                                this.L$3 = null;
                                this.label = 4;
                                if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                answerAttemptEntity3 = answerAttemptEntity;
                                str5 = str;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV3;
                                answerAttemptEntity = answerAttemptEntity3;
                                str = str5;
                                appResolveDetailViewModelV3 = appResolveDetailViewModelV6;
                            }
                            String answerId5 = answerAttemptEntity.getAnswerId();
                            answerDisplayModel = answerAttemptEntity.getAnswerDisplayModel();
                            if (answerDisplayModel == null) {
                                answerDisplayModel = MoreAIType.Solvely.getValue();
                            }
                            appResolveDetailViewModelV3.L(str, answerId5, answerDisplayModel);
                        } else {
                            if (z2) {
                                this.L$0 = appResolveDetailViewModelV3;
                                this.L$1 = str;
                                this.L$2 = bool;
                                this.L$3 = answerAttemptEntity;
                                this.label = 5;
                                if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                answerAttemptEntity2 = answerAttemptEntity;
                                str4 = str;
                                appResolveDetailViewModelV5 = appResolveDetailViewModelV3;
                                bool2 = bool;
                                answerAttemptEntity = answerAttemptEntity2;
                                bool = bool2;
                                str3 = str4;
                                appResolveDetailViewModelV4 = appResolveDetailViewModelV5;
                            } else {
                                AppResolveDetailViewModelV2 appResolveDetailViewModelV9 = appResolveDetailViewModelV3;
                                str3 = str;
                                appResolveDetailViewModelV4 = appResolveDetailViewModelV9;
                            }
                            LogUtils.INSTANCE.debugInfo("流式", "多模型重新生成答案");
                            if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                                solveLanguage = answerAttemptEntity.getSolveLanguage();
                                if (solveLanguage != null) {
                                    str6 = null;
                                } else {
                                    str6 = null;
                                }
                                String answerId6 = answerAttemptEntity.getAnswerId();
                                fromAnswerId = answerAttemptEntity.getFromAnswerId();
                                if (fromAnswerId == null) {
                                    str7 = "";
                                } else {
                                    str7 = fromAnswerId;
                                }
                                answerDisplayModel2 = answerAttemptEntity.getAnswerDisplayModel();
                                if (answerDisplayModel2 == null) {
                                    answerDisplayModel2 = MoreAIType.Solvely.getValue();
                                }
                                appResolveDetailViewModelV4.reAnswerForMoreAI(str3, answerId6, str7, 0, answerDisplayModel2, str6);
                            } else {
                                appResolveDetailViewModelV4.isRequest.set(false);
                            }
                        }
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.printStackTrace();
                            String message4 = th.getMessage();
                            appResolveDetailViewModelV2.K(message4 != null ? message4 : "");
                        }
                        return Unit.INSTANCE;
                    }
                    z = this.Z$0;
                    AnswerAttemptRepository answerAttemptRepository = (AnswerAttemptRepository) this.L$4;
                    Boolean bool5 = (Boolean) this.L$3;
                    str2 = (String) this.L$2;
                    String str8 = (String) this.L$1;
                    AppResolveDetailViewModelV2 appResolveDetailViewModelV10 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objLoadAttempts = obj;
                    answerAttemptRepositoryR = answerAttemptRepository;
                    str = str8;
                    bool = bool5;
                    appResolveDetailViewModelV3 = appResolveDetailViewModelV10;
                }
                List list = (List) objLoadAttempts;
                if (list.isEmpty()) {
                    appResolveDetailViewModelV3.M(str, z, MoreAIType.Solvely.getValue());
                } else {
                    if (TextUtils.isEmpty(str2)) {
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                int attemptNo = ((AnswerAttemptEntity) next).getAttemptNo();
                                do {
                                    Object next2 = it.next();
                                    int attemptNo2 = ((AnswerAttemptEntity) next2).getAttemptNo();
                                    if (attemptNo < attemptNo2) {
                                        attemptNo = attemptNo2;
                                        next = next2;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        answerAttemptEntity = (AnswerAttemptEntity) next;
                    } else {
                        Intrinsics.checkNotNull(str2);
                        this.L$0 = appResolveDetailViewModelV3;
                        this.L$1 = str;
                        this.L$2 = bool;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.Z$0 = z;
                        this.label = 2;
                        byAnswerId = answerAttemptRepositoryR.getByAnswerId(str2, this);
                        if (byAnswerId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                    }
                    if (answerAttemptEntity == null) {
                        appResolveDetailViewModelV3.isRequest.set(false);
                    } else {
                        streamContent = answerAttemptEntity.getStreamContent();
                        if (streamContent == null) {
                            i = 1;
                        } else {
                            i = 1;
                        }
                        SolveyRepository solveyRepositoryS2 = appResolveDetailViewModelV3.s();
                        this.L$0 = appResolveDetailViewModelV3;
                        this.L$1 = str;
                        this.L$2 = bool;
                        this.L$3 = answerAttemptEntity;
                        this.L$4 = null;
                        this.Z$0 = z;
                        this.I$0 = i;
                        this.label = 3;
                        byQuestionId = solveyRepositoryS2.getByQuestionId(str, this);
                        if (byQuestionId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z2 = z;
                        i2 = i;
                        solvedProblem = (SolvedProblem) byQuestionId;
                        if (solvedProblem != null) {
                            appResolveDetailViewModelV3.getSolvedProblem().postValue(solvedProblem);
                        }
                        if (i2 == 0) {
                            appResolveDetailViewModelV3.isRequest.set(false);
                        } else if (answerAttemptEntity.getAttemptNo() == 0) {
                            if (z2) {
                                this.L$0 = appResolveDetailViewModelV3;
                                this.L$1 = str;
                                this.L$2 = answerAttemptEntity;
                                this.L$3 = null;
                                this.label = 4;
                                if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                answerAttemptEntity3 = answerAttemptEntity;
                                str5 = str;
                                appResolveDetailViewModelV6 = appResolveDetailViewModelV3;
                                answerAttemptEntity = answerAttemptEntity3;
                                str = str5;
                                appResolveDetailViewModelV3 = appResolveDetailViewModelV6;
                            }
                            String answerId7 = answerAttemptEntity.getAnswerId();
                            answerDisplayModel = answerAttemptEntity.getAnswerDisplayModel();
                            if (answerDisplayModel == null) {
                                answerDisplayModel = MoreAIType.Solvely.getValue();
                            }
                            appResolveDetailViewModelV3.L(str, answerId7, answerDisplayModel);
                        } else {
                            if (z2) {
                                this.L$0 = appResolveDetailViewModelV3;
                                this.L$1 = str;
                                this.L$2 = bool;
                                this.L$3 = answerAttemptEntity;
                                this.label = 5;
                                if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                answerAttemptEntity2 = answerAttemptEntity;
                                str4 = str;
                                appResolveDetailViewModelV5 = appResolveDetailViewModelV3;
                                bool2 = bool;
                                answerAttemptEntity = answerAttemptEntity2;
                                bool = bool2;
                                str3 = str4;
                                appResolveDetailViewModelV4 = appResolveDetailViewModelV5;
                            } else {
                                AppResolveDetailViewModelV2 appResolveDetailViewModelV11 = appResolveDetailViewModelV3;
                                str3 = str;
                                appResolveDetailViewModelV4 = appResolveDetailViewModelV11;
                            }
                            LogUtils.INSTANCE.debugInfo("流式", "多模型重新生成答案");
                            if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                                solveLanguage = answerAttemptEntity.getSolveLanguage();
                                if (solveLanguage != null) {
                                    str6 = null;
                                } else {
                                    str6 = null;
                                }
                                String answerId8 = answerAttemptEntity.getAnswerId();
                                fromAnswerId = answerAttemptEntity.getFromAnswerId();
                                if (fromAnswerId == null) {
                                    str7 = "";
                                } else {
                                    str7 = fromAnswerId;
                                }
                                answerDisplayModel2 = answerAttemptEntity.getAnswerDisplayModel();
                                if (answerDisplayModel2 == null) {
                                    answerDisplayModel2 = MoreAIType.Solvely.getValue();
                                }
                                appResolveDetailViewModelV4.reAnswerForMoreAI(str3, answerId8, str7, 0, answerDisplayModel2, str6);
                            } else {
                                appResolveDetailViewModelV4.isRequest.set(false);
                            }
                        }
                    }
                }
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
            th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                th.printStackTrace();
                String message5 = th.getMessage();
                appResolveDetailViewModelV2.K(message5 != null ? message5 : "");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$ensureAttemptZeroExists$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2", f = "AppResolveDetailViewModelV2.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3}, l = {1721, 560, 566, 570}, m = "ensureAttemptZeroExists", n = {"this", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "fromAnswerId", "curAnswerAIType", "$this$withLock_u24default$iv", "this", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "fromAnswerId", "curAnswerAIType", "$this$withLock_u24default$iv", "repo", "this", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "fromAnswerId", "curAnswerAIType", "$this$withLock_u24default$iv", "repo", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppResolveDetailViewModelV2.this.ensureAttemptZeroExists(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$reAnswer$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$reAnswer$1", f = "AppResolveDetailViewModelV2.kt", i = {1, 1, 2}, l = {326, 347, 348}, m = "invokeSuspend", n = {"selectTagString", "compressedFiles", "selectTagString"}, s = {"L$6", "L$7", "L$6"})
    @SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$reAnswer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1715:1\n1563#2:1716\n1634#2,3:1717\n1563#2:1720\n1634#2,3:1721\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$reAnswer$1\n*L\n342#1:1716\n342#1:1717,3\n348#1:1720\n348#1:1721,3\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ List<Uri> $imageUris;
        final /* synthetic */ String $questionId;
        final /* synthetic */ int $reAnswerCount;
        final /* synthetic */ List<String> $selectedTags;
        final /* synthetic */ String $solveLanguage;
        final /* synthetic */ String $userInput;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, List<? extends Uri> list, List<String> list2, String str2, String str3, String str4, int i, String str5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answerId = str;
            this.$imageUris = list;
            this.$selectedTags = list2;
            this.$questionId = str2;
            this.$userInput = str3;
            this.$fromAnswerId = str4;
            this.$reAnswerCount = i;
            this.$solveLanguage = str5;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AppResolveDetailViewModelV2.this.new AnonymousClass1(this.$answerId, this.$imageUris, this.$selectedTags, this.$questionId, this.$userInput, this.$fromAnswerId, this.$reAnswerCount, this.$solveLanguage, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x01de A[Catch: all -> 0x0042, LOOP:0: B:39:0x01d8->B:41:0x01de, LOOP_END, TryCatch #0 {all -> 0x0042, blocks: (B:8:0x0031, B:46:0x0213, B:15:0x006f, B:38:0x01c7, B:39:0x01d8, B:41:0x01de, B:42:0x01ec, B:18:0x009b, B:26:0x013f, B:28:0x0162, B:29:0x0174, B:31:0x017a, B:32:0x0188, B:34:0x0191, B:22:0x00c6), top: B:60:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0208 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x0209  */
        /* JADX WARN: Code duplicated, block: B:51:0x0266  */
        /* JADX WARN: Code duplicated, block: B:53:0x026a  */
        /* JADX WARN: Code duplicated, block: B:55:0x0272  */
        /* JADX WARN: Code duplicated, block: B:57:0x0284  */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2;
            Throwable th;
            String message;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
            String str;
            List<String> list;
            int i;
            String str2;
            Object objCompressUris;
            Object obj3;
            String str3;
            String str4;
            String str5;
            String json;
            List list2;
            String str6;
            String str7;
            String str8;
            String str9;
            int i2;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
            String str10;
            ArrayList arrayList;
            Iterator it;
            Object objR;
            int i3;
            String str11;
            String str12;
            String str13;
            String str14;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            try {
                if (i4 != 0) {
                    if (i4 == 1) {
                        int i5 = this.I$0;
                        String str15 = (String) this.L$6;
                        String str16 = (String) this.L$5;
                        String str17 = (String) this.L$4;
                        String str18 = (String) this.L$3;
                        list = (List) this.L$2;
                        str = (String) this.L$1;
                        appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj3 = coroutine_suspended;
                        i = i5;
                        str2 = str15;
                        str3 = str16;
                        str4 = str17;
                        str5 = str18;
                        objCompressUris = obj;
                    } else if (i4 == 2) {
                        int i6 = this.I$0;
                        list2 = (List) this.L$7;
                        String str19 = (String) this.L$6;
                        String str20 = (String) this.L$5;
                        String str21 = (String) this.L$4;
                        String str22 = (String) this.L$3;
                        String str23 = (String) this.L$2;
                        String str24 = (String) this.L$1;
                        AppResolveDetailViewModelV2 appResolveDetailViewModelV4 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj3 = coroutine_suspended;
                        i2 = i6;
                        str10 = str19;
                        str2 = str20;
                        str6 = str21;
                        str7 = str22;
                        str8 = str23;
                        str9 = str24;
                        appResolveDetailViewModelV3 = appResolveDetailViewModelV4;
                        List list3 = list2;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((File) it.next()).getAbsolutePath());
                        }
                        this.L$0 = appResolveDetailViewModelV3;
                        this.L$1 = str9;
                        this.L$2 = str8;
                        this.L$3 = str7;
                        this.L$4 = str6;
                        this.L$5 = str2;
                        this.L$6 = str10;
                        this.L$7 = null;
                        this.I$0 = i2;
                        this.label = 3;
                        objR = appResolveDetailViewModelV3.R(arrayList, this);
                        if (objR == obj3) {
                            return obj3;
                        }
                        i3 = i2;
                        str11 = str10;
                        str12 = str7;
                        str13 = str9;
                        str14 = str2;
                    } else {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i7 = this.I$0;
                        String str25 = (String) this.L$6;
                        String str26 = (String) this.L$5;
                        str6 = (String) this.L$4;
                        String str27 = (String) this.L$3;
                        str8 = (String) this.L$2;
                        String str28 = (String) this.L$1;
                        appResolveDetailViewModelV3 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i3 = i7;
                        str11 = str25;
                        str14 = str26;
                        str12 = str27;
                        str13 = str28;
                        objR = obj;
                    }
                    List list4 = (List) objR;
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Reanswer_Image, MapsKt.mapOf(new Pair[]{TuplesKt.to("fromAnswerId", str6), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str8), TuplesKt.to("answerId", str6), TuplesKt.to("picUrl", AppResolveDetailViewModelV2.i(appResolveDetailViewModelV3, list4, 0, 2, null))}));
                    appResolveDetailViewModelV3.D(str8, str13, str6, i3, str11, str12, list4, str14);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        if (!(th instanceof CancellationException)) {
                            throw th;
                        }
                        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                        message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        firebaseLogger.logEvent("image_upload_chain_err", MapsKt.mapOf(TuplesKt.to("error", message)));
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
                str = this.$answerId;
                List<Uri> list5 = this.$imageUris;
                list = this.$selectedTags;
                String str29 = this.$questionId;
                String str30 = this.$userInput;
                String str31 = this.$fromAnswerId;
                i = this.$reAnswerCount;
                str2 = this.$solveLanguage;
                Result.Companion companion = Result.Companion;
                appResolveDetailViewModelV2.answerStartTimeMap.put(str, Boxing.boxLong(System.currentTimeMillis()));
                ImageCompressManager imageCompressManager = ImageCompressManager.INSTANCE;
                Application appContext = KtxKt.getAppContext();
                CompressOptions compressOptions = new CompressOptions(1600, 1600, 819200L, CollectionsKt.listOf(new Integer[]{Boxing.boxInt(85), Boxing.boxInt(80), Boxing.boxInt(75), Boxing.boxInt(70)}), 102400L, 3, null, null, PsExtractor.AUDIO_STREAM, null);
                this.L$0 = appResolveDetailViewModelV2;
                this.L$1 = str;
                this.L$2 = list;
                this.L$3 = str29;
                this.L$4 = str30;
                this.L$5 = str31;
                this.L$6 = str2;
                this.I$0 = i;
                this.label = 1;
                objCompressUris = imageCompressManager.compressUris(appContext, list5, compressOptions, this);
                obj3 = coroutine_suspended;
                if (objCompressUris == obj3) {
                    return obj3;
                }
                str3 = str31;
                str4 = str30;
                str5 = str29;
                AppResolveDetailViewModelV2 appResolveDetailViewModelV5 = appResolveDetailViewModelV2;
                String str32 = str;
                List list6 = (List) objCompressUris;
                String strJoinToString$default = CollectionsKt.joinToString$default(list, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if (list6.isEmpty()) {
                    json = null;
                } else {
                    List list7 = list6;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                    Iterator it2 = list7.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((File) it2.next()).getAbsolutePath());
                    }
                    json = GsonUtils.toJson(arrayList2);
                }
                AnswerAttemptRepository answerAttemptRepositoryR = appResolveDetailViewModelV5.r();
                this.L$0 = appResolveDetailViewModelV5;
                this.L$1 = str32;
                this.L$2 = str5;
                this.L$3 = str4;
                this.L$4 = str3;
                this.L$5 = str2;
                this.L$6 = strJoinToString$default;
                this.L$7 = list6;
                this.I$0 = i;
                this.label = 2;
                if (answerAttemptRepositoryR.updateUserInputs(str5, str32, strJoinToString$default, str4, json, this) == obj3) {
                    return obj3;
                }
                list2 = list6;
                str6 = str3;
                str7 = str4;
                str8 = str5;
                str9 = str32;
                i2 = i;
                appResolveDetailViewModelV3 = appResolveDetailViewModelV5;
                str10 = strJoinToString$default;
                List list8 = list2;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                it = list8.iterator();
                while (it.hasNext()) {
                    arrayList.add(((File) it.next()).getAbsolutePath());
                }
                this.L$0 = appResolveDetailViewModelV3;
                this.L$1 = str9;
                this.L$2 = str8;
                this.L$3 = str7;
                this.L$4 = str6;
                this.L$5 = str2;
                this.L$6 = str10;
                this.L$7 = null;
                this.I$0 = i2;
                this.label = 3;
                objR = appResolveDetailViewModelV3.R(arrayList, this);
                if (objR == obj3) {
                    return obj3;
                }
                i3 = i2;
                str11 = str10;
                str12 = str7;
                str13 = str9;
                str14 = str2;
                List list9 = (List) objR;
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Reanswer_Image, MapsKt.mapOf(new Pair[]{TuplesKt.to("fromAnswerId", str6), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str8), TuplesKt.to("answerId", str6), TuplesKt.to("picUrl", AppResolveDetailViewModelV2.i(appResolveDetailViewModelV3, list9, 0, 2, null))}));
                appResolveDetailViewModelV3.D(str8, str13, str6, i3, str11, str12, list9, str14);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    if (!(th instanceof CancellationException)) {
                        throw th;
                    }
                    FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
                    message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    firebaseLogger2.logEvent("image_upload_chain_err", MapsKt.mapOf(TuplesKt.to("error", message)));
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$reAnswerForMoreAI$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$reAnswerForMoreAI$1", f = "AppResolveDetailViewModelV2.kt", i = {0, 1, 1}, l = {398, 402}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u244", "problem", "$this$invokeSuspend_u24lambda_u244_u24lambda_u243_u24lambda_u242"}, s = {"L$6", "L$5", "L$6"})
    @SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$reAnswerForMoreAI$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1715:1\n1#2:1716\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $curAnswerAIType;
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ String $questionId;
        final /* synthetic */ String $solveLanguage;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, String str3, String str4, String str5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$solveLanguage = str2;
            this.$curAnswerAIType = str3;
            this.$fromAnswerId = str4;
            this.$answerId = str5;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AppResolveDetailViewModelV2.this.new AnonymousClass1(this.$questionId, this.$solveLanguage, this.$curAnswerAIType, this.$fromAnswerId, this.$answerId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00d8 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:39:0x00da A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x002c, B:27:0x00c0, B:29:0x00c5, B:31:0x00cb, B:43:0x00fa, B:46:0x010d, B:51:0x0117, B:53:0x011f, B:59:0x012d, B:64:0x0139, B:66:0x0141, B:67:0x0143, B:69:0x014d, B:71:0x0159, B:77:0x0167, B:83:0x0175, B:88:0x0181, B:68:0x014a, B:39:0x00da, B:40:0x00de, B:14:0x005b, B:21:0x009c, B:23:0x00a0, B:17:0x0075), top: B:93:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0116  */
        /* JADX WARN: Code duplicated, block: B:57:0x0129  */
        /* JADX WARN: Code duplicated, block: B:63:0x0137  */
        /* JADX WARN: Code duplicated, block: B:66:0x0141 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x002c, B:27:0x00c0, B:29:0x00c5, B:31:0x00cb, B:43:0x00fa, B:46:0x010d, B:51:0x0117, B:53:0x011f, B:59:0x012d, B:64:0x0139, B:66:0x0141, B:67:0x0143, B:69:0x014d, B:71:0x0159, B:77:0x0167, B:83:0x0175, B:88:0x0181, B:68:0x014a, B:39:0x00da, B:40:0x00de, B:14:0x005b, B:21:0x009c, B:23:0x00a0, B:17:0x0075), top: B:93:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:68:0x014a A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x002c, B:27:0x00c0, B:29:0x00c5, B:31:0x00cb, B:43:0x00fa, B:46:0x010d, B:51:0x0117, B:53:0x011f, B:59:0x012d, B:64:0x0139, B:66:0x0141, B:67:0x0143, B:69:0x014d, B:71:0x0159, B:77:0x0167, B:83:0x0175, B:88:0x0181, B:68:0x014a, B:39:0x00da, B:40:0x00de, B:14:0x005b, B:21:0x009c, B:23:0x00a0, B:17:0x0075), top: B:93:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0162  */
        /* JADX WARN: Code duplicated, block: B:81:0x0171  */
        /* JADX WARN: Code duplicated, block: B:87:0x017f  */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            String str;
            String str2;
            Object byQuestionId;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
            String str3;
            String str4;
            String str5;
            SolvedProblem solvedProblem;
            String str6;
            String str7;
            String str8;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
            String str9;
            String str10;
            Object byAnswerId;
            SolvedProblem solvedProblem2;
            String str11;
            String str12;
            String str13;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV4;
            String str14;
            IUserInfoProvider userInfo;
            String str15;
            String str16;
            SolveModel solveModel;
            String subject;
            String str17;
            String str18;
            String realSubject;
            String questionCategory;
            String pictureKey;
            String userId;
            String questionText;
            AnswerAttemptEntity answerAttemptEntity;
            String solveLanguage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        coroutineScope = (CoroutineScope) this.L$6;
                        String str19 = (String) this.L$5;
                        str3 = (String) this.L$4;
                        str5 = (String) this.L$3;
                        str = (String) this.L$2;
                        str4 = (String) this.L$1;
                        appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str2 = str19;
                        byQuestionId = obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        solvedProblem2 = (SolvedProblem) this.L$5;
                        String str20 = (String) this.L$4;
                        str11 = (String) this.L$3;
                        str12 = (String) this.L$2;
                        str13 = (String) this.L$1;
                        appResolveDetailViewModelV4 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str2 = str20;
                        byAnswerId = obj;
                    }
                    answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                    if (answerAttemptEntity != null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                        solveLanguage = appResolveDetailViewModelV4.getSolveLanguage(solvedProblem2 != null ? solvedProblem2.getLanguage() : null);
                    } else {
                        if (solveLanguage.length() <= 0) {
                            solveLanguage = null;
                        }
                        if (solveLanguage == null) {
                            solveLanguage = appResolveDetailViewModelV4.getSolveLanguage(solvedProblem2 != null ? solvedProblem2.getLanguage() : null);
                        }
                    }
                    String str21 = solveLanguage;
                    str6 = str11;
                    appResolveDetailViewModelV3 = appResolveDetailViewModelV4;
                    str8 = str21;
                    str9 = str2;
                    str10 = str13;
                    String str22 = str12;
                    solvedProblem = solvedProblem2;
                    str7 = str22;
                    String registrationID = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                    Intrinsics.checkNotNullExpressionValue(registrationID, "getRegistrationID(...)");
                    if (solvedProblem != null || (questionText = solvedProblem.getQuestionText()) == null) {
                        str14 = "";
                    } else {
                        str14 = questionText;
                    }
                    userInfo = UserManager.INSTANCE.getUserInfo();
                    if (userInfo != null || (userId = userInfo.getUserId()) == null) {
                        str15 = "";
                    } else {
                        str15 = userId;
                    }
                    if (solvedProblem != null || (pictureKey = solvedProblem.getPictureKey()) == null) {
                        str16 = "";
                    } else {
                        str16 = pictureKey;
                    }
                    if (CacheUtil.INSTANCE.isPlusUser()) {
                        solveModel = SolveModel.UNLIMITED;
                    } else {
                        solveModel = SolveModel.AD;
                    }
                    String type = solveModel.getType();
                    String strQ = appResolveDetailViewModelV3.q();
                    String typeName = AnswerType.RE_GENERATION.getTypeName();
                    if (solvedProblem != null || (subject = solvedProblem.getSubject()) == null) {
                        subject = "math";
                    }
                    String str23 = subject;
                    if (solvedProblem != null || (questionCategory = solvedProblem.getQuestionCategory()) == null) {
                        str17 = "";
                    } else {
                        str17 = questionCategory;
                    }
                    if (solvedProblem != null || (realSubject = solvedProblem.getRealSubject()) == null) {
                        str18 = "";
                    } else {
                        str18 = realSubject;
                    }
                    QuestionAnwserRequest questionAnwserRequest = new QuestionAnwserRequest(null, registrationID, null, null, str10, str14, str23, str8, null, null, str15, type, null, str16, strQ, str18, str17, null, str6, str9, null, str8, typeName, null, null, null, MoreAIType.INSTANCE.toRealValue(str7), 59904781, null);
                    LogUtils.INSTANCE.debugInfo("流式", "多模型重试生成答案，模型类型：" + str7);
                    appResolveDetailViewModelV3.E(questionAnwserRequest, SolveStreamHelper.SOLVE_MORE_AI_URL);
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                AppResolveDetailViewModelV2 appResolveDetailViewModelV5 = AppResolveDetailViewModelV2.this;
                String str24 = this.$questionId;
                str = this.$solveLanguage;
                String str25 = this.$curAnswerAIType;
                String str26 = this.$fromAnswerId;
                str2 = this.$answerId;
                Result.Companion companion = Result.Companion;
                SolveyRepository solveyRepositoryS = appResolveDetailViewModelV5.s();
                this.L$0 = appResolveDetailViewModelV5;
                this.L$1 = str24;
                this.L$2 = str;
                this.L$3 = str25;
                this.L$4 = str26;
                this.L$5 = str2;
                this.L$6 = coroutineScope;
                this.label = 1;
                byQuestionId = solveyRepositoryS.getByQuestionId(str24, this);
                if (byQuestionId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appResolveDetailViewModelV2 = appResolveDetailViewModelV5;
                str3 = str26;
                str4 = str24;
                str5 = str25;
                solvedProblem = (SolvedProblem) byQuestionId;
                if (str == null) {
                    AnswerAttemptRepository answerAttemptRepositoryR = appResolveDetailViewModelV2.r();
                    this.L$0 = appResolveDetailViewModelV2;
                    this.L$1 = str4;
                    this.L$2 = str5;
                    this.L$3 = str3;
                    this.L$4 = str2;
                    this.L$5 = solvedProblem;
                    this.L$6 = coroutineScope;
                    this.label = 2;
                    byAnswerId = answerAttemptRepositoryR.getByAnswerId(str2, this);
                    if (byAnswerId == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    solvedProblem2 = solvedProblem;
                    str11 = str3;
                    str12 = str5;
                    str13 = str4;
                    appResolveDetailViewModelV4 = appResolveDetailViewModelV2;
                    answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                    if (answerAttemptEntity != null) {
                        solveLanguage = appResolveDetailViewModelV4.getSolveLanguage(solvedProblem2 != null ? solvedProblem2.getLanguage() : null);
                    } else {
                        solveLanguage = appResolveDetailViewModelV4.getSolveLanguage(solvedProblem2 != null ? solvedProblem2.getLanguage() : null);
                    }
                    String str27 = solveLanguage;
                    str6 = str11;
                    appResolveDetailViewModelV3 = appResolveDetailViewModelV4;
                    str8 = str27;
                    str9 = str2;
                    str10 = str13;
                    String str28 = str12;
                    solvedProblem = solvedProblem2;
                    str7 = str28;
                } else {
                    str6 = str3;
                    str7 = str5;
                    str8 = str;
                    appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
                    str9 = str2;
                    str10 = str4;
                }
                String registrationID2 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                Intrinsics.checkNotNullExpressionValue(registrationID2, "getRegistrationID(...)");
                if (solvedProblem != null) {
                    str14 = "";
                } else {
                    str14 = "";
                }
                userInfo = UserManager.INSTANCE.getUserInfo();
                if (userInfo != null) {
                    str15 = "";
                } else {
                    str15 = "";
                }
                if (solvedProblem != null) {
                    str16 = "";
                } else {
                    str16 = "";
                }
                if (CacheUtil.INSTANCE.isPlusUser()) {
                    solveModel = SolveModel.UNLIMITED;
                } else {
                    solveModel = SolveModel.AD;
                }
                String type2 = solveModel.getType();
                String strQ2 = appResolveDetailViewModelV3.q();
                String typeName2 = AnswerType.RE_GENERATION.getTypeName();
                if (solvedProblem != null) {
                    subject = "math";
                } else {
                    subject = "math";
                }
                String str29 = subject;
                if (solvedProblem != null) {
                    str17 = "";
                } else {
                    str17 = "";
                }
                if (solvedProblem != null) {
                    str18 = "";
                } else {
                    str18 = "";
                }
                QuestionAnwserRequest questionAnwserRequest2 = new QuestionAnwserRequest(null, registrationID2, null, null, str10, str14, str29, str8, null, null, str15, type2, null, str16, strQ2, str18, str17, null, str6, str9, null, str8, typeName2, null, null, null, MoreAIType.INSTANCE.toRealValue(str7), 59904781, null);
                LogUtils.INSTANCE.debugInfo("流式", "多模型重试生成答案，模型类型：" + str7);
                appResolveDetailViewModelV3.E(questionAnwserRequest2, SolveStreamHelper.SOLVE_MORE_AI_URL);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$startProcessingEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$startProcessingEvents$1", f = "AppResolveDetailViewModelV2.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppResolveDetailViewModelV2.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
                this.label = 1;
                if (appResolveDetailViewModelV2.p(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$updateSolveUnred$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$updateSolveUnred$1", f = "AppResolveDetailViewModelV2.kt", i = {}, l = {1496, 1502}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppResolveDetailViewModelV2.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0063  */
        /* JADX WARN: Code duplicated, block: B:26:0x006d A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
            SolvedProblem solvedProblem;
            SolveyRepository repository;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String questionId = AppResolveDetailViewModelV2.this.getQuestionId();
                if (questionId != null) {
                    appResolveDetailViewModelV2 = AppResolveDetailViewModelV2.this;
                    SolveyRepository repository2 = appResolveDetailViewModelV2.getRepository();
                    if (repository2 != null) {
                        this.L$0 = appResolveDetailViewModelV2;
                        this.label = 1;
                        obj = repository2.getByQuestionId(questionId, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        solvedProblem = (SolvedProblem) obj;
                    } else {
                        solvedProblem = null;
                    }
                    if (solvedProblem != null) {
                        solvedProblem.setUnread(Boxing.boxBoolean(false));
                        repository = appResolveDetailViewModelV2.getRepository();
                        if (repository != null) {
                            this.L$0 = null;
                            this.label = 2;
                            if (repository.update(solvedProblem, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
            } else if (i == 1) {
                appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblem = (SolvedProblem) obj;
                if (solvedProblem != null && Intrinsics.areEqual(solvedProblem.isStream(), Boxing.boxBoolean(true))) {
                    solvedProblem.setUnread(Boxing.boxBoolean(false));
                    repository = appResolveDetailViewModelV2.getRepository();
                    if (repository != null) {
                        this.L$0 = null;
                        this.label = 2;
                        if (repository.update(solvedProblem, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i != 2) {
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

    public AppResolveDetailViewModelV2() {
        MutableSharedFlow<WebViewEventV2> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 1024, BufferOverflow.SUSPEND);
        this._webViewEventV2 = MutableSharedFlow;
        MutableStateFlow<SharedFlow<WebViewEventV2>> MutableStateFlow = StateFlowKt.MutableStateFlow(FlowKt.asSharedFlow(MutableSharedFlow));
        this._eventSource = MutableStateFlow;
        this.webViewEventsV2 = FlowKt.transformLatest(MutableStateFlow, new AppResolveDetailViewModelV2$special$$inlined$flatMapLatest$1(null));
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
        this.queueMutex = MutexKt.Mutex$default(false, 1, (Object) null);
        this.emitDispatcher = CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, (String) null, 2, (Object) null);
        this.isUploadFirstToken = new AtomicBoolean(false);
        this.isUploadLastToken = new AtomicBoolean(false);
        this.isSaveQuestionType = new AtomicBoolean(false);
        this.answerId = "";
        this.isCollectorReady = new AtomicBoolean(false);
        this.preEventsQueue = new ConcurrentLinkedQueue<>();
        this.PRE_EVENTS_MAX = 512;
        this.isRequest = new AtomicBoolean(false);
        this.isLanguageSwitching = new AtomicBoolean(false);
    }

    public static /* synthetic */ void F(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, QuestionAnwserRequest questionAnwserRequest, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = SolveStreamHelper.SOLVE_V10_URL;
        }
        appResolveDetailViewModelV2.E(questionAnwserRequest, str);
    }

    public static final Unit G(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "t");
        th.printStackTrace();
        appResolveDetailViewModelV2.J(th);
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        appResolveDetailViewModelV2.K(message);
        return Unit.INSTANCE;
    }

    public static final Unit H(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str) {
        Intrinsics.checkNotNullParameter(str, "line");
        try {
            LogUtils.INSTANCE.debugInfo("流式", "获取到数据：" + str);
            StreamResponseDataV2 streamResponseDataV2 = (StreamResponseDataV2) GsonUtils.fromJson(str, StreamResponseDataV2.class);
            String renderStyle = streamResponseDataV2.getData().getRenderStyle();
            if (renderStyle != null) {
                RenderStyleV2 renderStyleV2 = RenderStyleV2.JSON;
                if (!StringsKt.equals(renderStyle, renderStyleV2.getTypeName(), true)) {
                    renderStyleV2 = RenderStyleV2.DSL;
                }
                appResolveDetailViewModelV2.mRenderStyle = renderStyleV2;
            }
            if (appResolveDetailViewModelV2.mRenderStyle == RenderStyleV2.JSON) {
                Intrinsics.checkNotNull(streamResponseDataV2);
                appResolveDetailViewModelV2.v(streamResponseDataV2);
                appResolveDetailViewModelV2.k(streamResponseDataV2);
                return Unit.INSTANCE;
            }
            SolveQuestionType solveQuestionType = appResolveDetailViewModelV2.mCurrentQuestionType;
            if (solveQuestionType == null || solveQuestionType == SolveQuestionType.NORMAL) {
                Intrinsics.checkNotNull(streamResponseDataV2);
                appResolveDetailViewModelV2.C(streamResponseDataV2);
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            e.printStackTrace();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            appResolveDetailViewModelV2.K(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object T(File file, String str, String str2, String str3, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AppResolveDetailViewModelV2$uploadOnePresigned$2(file, this, str3, str2, str, null), continuation);
    }

    public static /* synthetic */ void ensureActiveAttemptStarted$default(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, boolean z, String str2, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            bool = Boolean.FALSE;
        }
        appResolveDetailViewModelV2.ensureActiveAttemptStarted(str, z, str2, bool);
    }

    public static /* synthetic */ String i(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 99;
        }
        return appResolveDetailViewModelV2.h(list, i);
    }

    public static /* synthetic */ String parseAndBuildGraphData$default(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, int i, int i2, String str2, boolean z, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z = false;
        }
        return appResolveDetailViewModelV2.parseAndBuildGraphData(str, i, i2, str2, z);
    }

    public static /* synthetic */ void questionAnswer$default(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        appResolveDetailViewModelV2.questionAnswer(str, z, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnswerAttemptRepository r() {
        AnswerAttemptRepository answerAttemptRepository = this.attemptRepository;
        return answerAttemptRepository == null ? new AnswerAttemptRepository(AppDatabase.INSTANCE.getDatabase().answerAttemptDao()) : answerAttemptRepository;
    }

    public static /* synthetic */ void reAnswerForMoreAI$default(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, String str2, String str3, int i, String str4, String str5, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        appResolveDetailViewModelV2.reAnswerForMoreAI(str, str2, str3, i, str4, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String u(String name) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final String z(String md5Hex) {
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

    public final void B() {
        MutableSharedFlow<WebViewEventV2> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 1024, BufferOverflow.SUSPEND);
        this._webViewEventV2 = MutableSharedFlow;
        this._eventSource.setValue(FlowKt.asSharedFlow(MutableSharedFlow));
    }

    public final void C(StreamResponseDataV2 streamData) {
        if (!streamData.isSuccess()) {
            String message = streamData.getData().getMessage();
            if (message == null) {
                message = "error~";
            }
            K(message);
            return;
        }
        String contentSection = streamData.getData().getContentSection();
        String renderType = streamData.getData().getRenderType();
        if (renderType != null) {
            this.mCurRenderType = RenderTypeV2.INSTANCE.fromValue(renderType);
            d(streamData.getData(), renderType);
        }
        if (Intrinsics.areEqual(contentSection, ContentSectionType.QUESTION_STEP_BODY.getValue())) {
            w(streamData.getData());
        } else if (Intrinsics.areEqual(contentSection, ContentSectionType.FINAL_ANSWER.getValue())) {
            y(streamData.getData());
        } else if (Intrinsics.areEqual(contentSection, ContentSectionType.QUESTION.getValue())) {
            x(streamData.getData());
        }
        if (Intrinsics.areEqual(streamData.getData().getCommand(), CommandType.GRAPH.getValue())) {
            g(streamData.getData());
        } else {
            f(streamData.getData());
        }
        k(streamData);
    }

    public final void D(String questionId, String answerId, String fromAnswerId, int reAnswerCount, String selectTagString, String userInput, List<String> pathUrls, String solveLanguage) {
        j();
        this.isRequest.set(true);
        if (this.isLanguageSwitching.get()) {
            this.isLanguageSwitching.set(false);
            LogUtils.INSTANCE.debugInfo("流式", "reAnswerRequest: 清除语言切换标志位");
        }
        this.preEventsQueue.clear();
        this.answerPosition = reAnswerCount;
        this.answerId = answerId;
        LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.FALSE);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$reAnswerRequest$1(pathUrls, this, questionId, solveLanguage, fromAnswerId, answerId, userInput, selectTagString, null), 3, (Object) null);
    }

    public final void E(QuestionAnwserRequest body, String requestUrl) {
        String str = AppUrlConfig.INSTANCE.getBASE_API_URL() + requestUrl;
        String json = GsonUtils.toJson(body);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        N(str, json, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.a
            public final Object invoke(Object obj) {
                return AppResolveDetailViewModelV2.H(this.a, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.b
            public final Object invoke(Object obj) {
                return AppResolveDetailViewModelV2.G(this.a, (Throwable) obj);
            }
        });
    }

    public final void I(String solvelyTime) {
        QuestionScan questionScan = this.questionScan;
        if (questionScan != null) {
            getSolveLanguage(questionScan.getLanguage());
            String questionId = questionScan.getQuestionId();
            String questionText = questionScan.getQuestionText();
            String str = this.questionPicPath;
            String pictureKey = questionScan.getPictureKey();
            String language = questionScan.getLanguage();
            Boolean boolIsImageSolve = questionScan.isImageSolve();
            String subject = questionScan.getSubject();
            List<String> subType = questionScan.getSubType();
            String realSubject = questionScan.getRealSubject();
            String questionCategory = questionScan.getQuestionCategory();
            SolveQuestionType solveQuestionType = this.mCurrentQuestionType;
            int value = solveQuestionType != null ? solveQuestionType.getValue() : 0;
            Boolean bool = Boolean.TRUE;
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$saveSolveProblemToDB$1$1(new SolvedProblem(questionId, subject, str, null, solvelyTime, null, null, questionText, null, bool, null, null, null, bool, pictureKey, null, Integer.valueOf(value), questionCategory, realSubject, subType, language, boolIsImageSolve, null, null, null, null, null, null, null, null, null, null, null, null, null, -4154008, 7, null), this, null), 3, (Object) null);
        }
    }

    public final void J(Throwable t) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String message = t.getMessage();
        if (message == null) {
            message = "";
        }
        firebaseLogger.logEvent("solve_stream_request_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("error", message), TuplesKt.to("answerPosition", Integer.valueOf(this.answerPosition)), TuplesKt.to("answerId", this.answerId)}));
    }

    public final void K(String contentError) {
        this.isStreamError = true;
        this.isRequest.set(false);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$sendSolveErrorEvent$1(this, contentError, null), 3, (Object) null);
    }

    public final void L(String questionId, String answerId, String curAnswerAIType) {
        this._steps.setValue(CollectionsKt.emptyList());
        this.finalAnswerItem = null;
        this.isRequest.set(true);
        this.answerId = answerId;
        this.answerPosition = 0;
        this.answerStartTimeMap.put(answerId, Long.valueOf(System.currentTimeMillis()));
        LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.FALSE);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$solveAnswer$1(this, questionId, answerId, curAnswerAIType, null), 3, (Object) null);
    }

    public final void M(String questionId, boolean isReenter, String curAnswerAIType) {
        LogUtils.INSTANCE.debugInfo("流式", "startOrResumeInitialAnswer 方法，isHaveRequest：" + isHaveRequest() + " curAnswerAIType:" + curAnswerAIType);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1(this, questionId, curAnswerAIType, isReenter, null), 3, (Object) null);
    }

    public final void N(String url, String jsonBody, final Function1<? super String, Unit> onLine, final Function1<? super Throwable, Unit> onError) {
        Call callNewCall = SolveStreamHelper.INSTANCE.getOkHttpClient().newCall(new Request.Builder().url(url).post(RequestBody.Companion.create(MediaType.Companion.parse("application/json; charset=utf-8"), jsonBody)).build());
        this.currentCall = callNewCall;
        if (callNewCall != null) {
            FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$streamSolveData$1
                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    onError.invoke(e);
                }

                public void onResponse(Call call, Response response) {
                    Reader readerCharStream;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!response.isSuccessful()) {
                        onError.invoke(new IOException("Unexpected code " + response));
                        return;
                    }
                    try {
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody == null || (readerCharStream = responseBodyBody.charStream()) == null) {
                            return;
                        }
                        BufferedReader bufferedReader = readerCharStream instanceof BufferedReader ? (BufferedReader) readerCharStream : new BufferedReader(readerCharStream, 8192);
                        Function1<String, Unit> function1 = onLine;
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                    return;
                                } else {
                                    Intrinsics.checkNotNull(line);
                                    function1.invoke(line);
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                            onError.invoke(e);
                        }
                    } catch (Exception e) {
                        onError.invoke(e);
                    }
                }
            });
        }
    }

    public final void O(int questionType) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$updateProblemQuestionType$1(this, questionType, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P(String str, Continuation<? super Unit> continuation) {
        AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1 appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
        String str2;
        SolveyRepository solveyRepository;
        SolvedProblem solvedProblem;
        String str3;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
        SolvedProblem solvedProblem2;
        String questionId;
        if (continuation instanceof AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1) {
            appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1 = (AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1) continuation;
            int i = appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.label = i - Integer.MIN_VALUE;
            } else {
                appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1 = new AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1(this, continuation);
            }
        } else {
            appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1 = new AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1(this, continuation);
        }
        Object obj = appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                solveyRepository = (SolveyRepository) appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$2;
                str2 = (String) appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$1;
                appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                solvedProblem = (SolvedProblem) appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$2;
                str3 = (String) appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$1;
                appResolveDetailViewModelV3 = (AppResolveDetailViewModelV2) appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            solvedProblem2 = (SolvedProblem) appResolveDetailViewModelV3.solvedProblem.getValue();
            if (solvedProblem2 != null) {
                questionId = solvedProblem2.getQuestionId();
            } else {
                questionId = null;
            }
            if (Intrinsics.areEqual(questionId, str3)) {
                appResolveDetailViewModelV3.solvedProblem.postValue(solvedProblem);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SolveyRepository solveyRepositoryS = s();
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$0 = this;
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$1 = str;
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$2 = solveyRepositoryS;
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.label = 1;
        Object byQuestionId = solveyRepositoryS.getByQuestionId(str, appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1);
        if (byQuestionId == coroutine_suspended) {
            return coroutine_suspended;
        }
        appResolveDetailViewModelV2 = this;
        str2 = str;
        solveyRepository = solveyRepositoryS;
        obj = byQuestionId;
        SolvedProblem solvedProblem3 = (SolvedProblem) obj;
        if (solvedProblem3 == null) {
            return Unit.INSTANCE;
        }
        solvedProblem3.setSolvelyTime(String.valueOf(System.currentTimeMillis()));
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$0 = appResolveDetailViewModelV2;
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$1 = str2;
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.L$2 = solvedProblem3;
        appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1.label = 2;
        if (solveyRepository.update(solvedProblem3, appResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        solvedProblem = solvedProblem3;
        str3 = str2;
        appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
        solvedProblem2 = (SolvedProblem) appResolveDetailViewModelV3.solvedProblem.getValue();
        if (solvedProblem2 != null) {
            questionId = solvedProblem2.getQuestionId();
        } else {
            questionId = null;
        }
        if (Intrinsics.areEqual(questionId, str3)) {
            appResolveDetailViewModelV3.solvedProblem.postValue(solvedProblem);
        }
        return Unit.INSTANCE;
    }

    public final void Q() {
        if (this.isUploadFirstToken.get()) {
            return;
        }
        Long l = this.answerStartTimeMap.get(this.answerId);
        if (l != null) {
            this.isUploadFirstToken.set(true);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solve_time_net_first_token, MapsKt.mapOf(new Pair[]{TuplesKt.to("use_time", Long.valueOf(System.currentTimeMillis() - l.longValue())), TuplesKt.to("answerPosition", Integer.valueOf(this.answerPosition)), TuplesKt.to("answerId", this.answerId)}));
        }
    }

    public final Object R(List<String> list, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AppResolveDetailViewModelV2$uploadImages$2(list, this, null), continuation);
    }

    public final void S() {
        if (!Intrinsics.areEqual(this.from, "ocr") || this.isUploadLastToken.get()) {
            return;
        }
        Long l = this.answerStartTimeMap.get(this.answerId);
        long jLongValue = l != null ? l.longValue() : -1L;
        if (jLongValue != -1) {
            this.isUploadLastToken.set(true);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solve_time_last_token, MapsKt.mapOf(new Pair[]{TuplesKt.to("use_time", Long.valueOf(System.currentTimeMillis() - jLongValue)), TuplesKt.to("answerPosition", Integer.valueOf(this.answerPosition)), TuplesKt.to("answerId", this.answerId)}));
        }
    }

    public final void cleanup() {
        j();
        this.questionScan = null;
        this.questionId = null;
        this.questionPicPath = null;
        this.repository = null;
        this.attemptRepository = null;
        this.from = null;
        this.isMultipleMode = null;
        this.isCollectorReady.set(false);
        this.preEventsQueue.clear();
    }

    public final void d(StreamDataInfoV2 data, String renderType) {
        Object value;
        StringBuilder sb = new StringBuilder();
        sb.append(data.getContent());
        StepItemV2 stepItemV2 = new StepItemV2(sb, SectionTypeV2.FINAL_ANSWER, null, false, false, 28, null);
        MutableStateFlow<List<StepItemV2>> mutableStateFlow = this._steps;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((List) value, stepItemV2)));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        RenderTypeV2 renderTypeV2 = RenderTypeV2.ONLY_ANSWER;
        if (Intrinsics.areEqual(renderType, renderTypeV2.getValue())) {
            objectRef.element = renderTypeV2;
        } else {
            RenderTypeV2 renderTypeV3 = RenderTypeV2.STEP_AND_ANSWER;
            if (Intrinsics.areEqual(renderType, renderTypeV3.getValue())) {
                objectRef.element = renderTypeV3;
            }
        }
        Object obj = objectRef.element;
        if (((RenderTypeV2) obj) != null) {
            LogUtils.INSTANCE.debugInfo("流式", "发送 RenderTypeV2 事件:" + obj);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$advanceFinalAnswer$2$1(this, objectRef, stepItemV2, data, null), 3, (Object) null);
        }
    }

    public final void e(StreamDataInfoV2 data) {
        StepItemV2 stepItemV2 = (StepItemV2) CollectionsKt.lastOrNull((List) this._steps.getValue());
        if (stepItemV2 != null) {
            String content = data.getContent();
            if (TextUtils.isEmpty(content)) {
                return;
            }
            stepItemV2.getContent().append(content);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$appendItem$1$1(this, stepItemV2, stepItemV2, null), 3, (Object) null);
        }
    }

    public final void ensureActiveAttemptStarted(@NotNull String questionId, boolean isReenter, @Nullable String answerId, @Nullable Boolean isFirstStart) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("流式", "ensureActiveAttemptStarted 方法，isHaveRequest：" + isHaveRequest() + " isFirstStart:" + isFirstStart);
        if (this.isLanguageSwitching.get()) {
            logUtils.debugInfo("流式", "正在进行语言切换，跳过 ensureActiveAttemptStarted");
        } else if (this.isRequest.compareAndSet(false, true)) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(questionId, isReenter, answerId, isFirstStart, null), 3, (Object) null);
        } else {
            logUtils.debugInfo("流式", "请求已存在，忽略重复调用");
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00fa A[Catch: all -> 0x008d, TryCatch #2 {all -> 0x008d, blocks: (B:28:0x0085, B:41:0x00ec, B:42:0x00f4, B:44:0x00fa, B:48:0x0109, B:52:0x0111), top: B:82:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0111 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x008d, blocks: (B:28:0x0085, B:41:0x00ec, B:42:0x00f4, B:44:0x00fa, B:48:0x0109, B:52:0x0111), top: B:82:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0133 A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:56:0x012f, B:58:0x0133, B:60:0x0139, B:65:0x0144, B:67:0x014a), top: B:84:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x0144 A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:56:0x012f, B:58:0x0133, B:60:0x0139, B:65:0x0144, B:67:0x014a), top: B:84:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x0168 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Code duplicated, block: B:88:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Nullable
    public final Object ensureAttemptZeroExists(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super AnswerAttemptEntity> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String str4;
        String str5;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
        String str6;
        Mutex mutex;
        Mutex mutex2;
        AnswerAttemptRepository answerAttemptRepository;
        Mutex mutex3;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
        String str7;
        Iterator it;
        Object next;
        AnswerAttemptEntity answerAttemptEntity;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV4;
        String str8;
        String str9;
        String str10;
        Mutex mutex4;
        SolvedProblem solvedProblem;
        int iIntValue;
        String language;
        Integer questionType;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object byQuestionId = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(byQuestionId);
                Mutex mutex5 = this.mutex;
                anonymousClass2.L$0 = this;
                str4 = str;
                anonymousClass2.L$1 = str4;
                str5 = str2;
                anonymousClass2.L$2 = str5;
                anonymousClass2.L$3 = str3;
                anonymousClass2.L$4 = mutex5;
                anonymousClass2.label = 1;
                if (mutex5.lock((Object) null, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appResolveDetailViewModelV2 = this;
                str6 = str3;
                mutex = mutex5;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutex2 = (Mutex) anonymousClass2.L$0;
                            try {
                                ResultKt.throwOnFailure(byQuestionId);
                                AnswerAttemptEntity answerAttemptEntity2 = (AnswerAttemptEntity) byQuestionId;
                                mutex2.unlock((Object) null);
                                return answerAttemptEntity2;
                            } catch (Throwable th) {
                                th = th;
                                mutex2.unlock((Object) null);
                                throw th;
                            }
                        }
                        answerAttemptRepository = (AnswerAttemptRepository) anonymousClass2.L$5;
                        Mutex mutex6 = (Mutex) anonymousClass2.L$4;
                        String str11 = (String) anonymousClass2.L$3;
                        str9 = (String) anonymousClass2.L$2;
                        str10 = (String) anonymousClass2.L$1;
                        AppResolveDetailViewModelV2 appResolveDetailViewModelV5 = (AppResolveDetailViewModelV2) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(byQuestionId);
                            mutex4 = mutex6;
                            appResolveDetailViewModelV4 = appResolveDetailViewModelV5;
                            str8 = str11;
                            try {
                                solvedProblem = (SolvedProblem) byQuestionId;
                                if (solvedProblem != null || (questionType = solvedProblem.getQuestionType()) == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = questionType.intValue();
                                }
                                if (solvedProblem != null) {
                                    language = solvedProblem.getLanguage();
                                } else {
                                    language = null;
                                }
                                String solveLanguage = appResolveDetailViewModelV4.getSolveLanguage(language);
                                anonymousClass2.L$0 = mutex4;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.label = 4;
                                byQuestionId = answerAttemptRepository.createAttempt(str10, iIntValue, 0, str9, str8, solveLanguage, anonymousClass2);
                                if (byQuestionId == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex2 = mutex4;
                                AnswerAttemptEntity answerAttemptEntity3 = (AnswerAttemptEntity) byQuestionId;
                                mutex2.unlock((Object) null);
                                return answerAttemptEntity3;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2 = mutex4;
                                mutex2.unlock((Object) null);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            mutex2 = mutex6;
                            mutex2.unlock((Object) null);
                            throw th;
                        }
                    }
                    answerAttemptRepository = (AnswerAttemptRepository) anonymousClass2.L$5;
                    mutex3 = (Mutex) anonymousClass2.L$4;
                    str6 = (String) anonymousClass2.L$3;
                    str5 = (String) anonymousClass2.L$2;
                    String str12 = (String) anonymousClass2.L$1;
                    AppResolveDetailViewModelV2 appResolveDetailViewModelV6 = (AppResolveDetailViewModelV2) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure(byQuestionId);
                        str7 = str12;
                        appResolveDetailViewModelV3 = appResolveDetailViewModelV6;
                        it = ((List) byQuestionId).iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((AnswerAttemptEntity) next).getAttemptNo() != 0);
                        answerAttemptEntity = (AnswerAttemptEntity) next;
                        if (answerAttemptEntity != null) {
                            mutex3.unlock((Object) null);
                            return answerAttemptEntity;
                        }
                        SolveyRepository solveyRepositoryS = appResolveDetailViewModelV3.s();
                        anonymousClass2.L$0 = appResolveDetailViewModelV3;
                        anonymousClass2.L$1 = str7;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = str6;
                        anonymousClass2.L$4 = mutex3;
                        anonymousClass2.L$5 = answerAttemptRepository;
                        anonymousClass2.label = 3;
                        byQuestionId = solveyRepositoryS.getByQuestionId(str7, anonymousClass2);
                        if (byQuestionId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
                        str8 = str6;
                        str9 = str5;
                        str10 = str7;
                        mutex4 = mutex3;
                        solvedProblem = (SolvedProblem) byQuestionId;
                        if (solvedProblem != null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = 0;
                        }
                        if (solvedProblem != null) {
                            language = solvedProblem.getLanguage();
                        } else {
                            language = null;
                        }
                        String solveLanguage2 = appResolveDetailViewModelV4.getSolveLanguage(language);
                        anonymousClass2.L$0 = mutex4;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.label = 4;
                        byQuestionId = answerAttemptRepository.createAttempt(str10, iIntValue, 0, str9, str8, solveLanguage2, anonymousClass2);
                        if (byQuestionId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex2 = mutex4;
                        AnswerAttemptEntity answerAttemptEntity4 = (AnswerAttemptEntity) byQuestionId;
                        mutex2.unlock((Object) null);
                        return answerAttemptEntity4;
                    } catch (Throwable th4) {
                        th = th4;
                        mutex2 = mutex3;
                        mutex2.unlock((Object) null);
                        throw th;
                    }
                }
                Mutex mutex7 = (Mutex) anonymousClass2.L$4;
                str6 = (String) anonymousClass2.L$3;
                str5 = (String) anonymousClass2.L$2;
                String str13 = (String) anonymousClass2.L$1;
                appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) anonymousClass2.L$0;
                ResultKt.throwOnFailure(byQuestionId);
                mutex = mutex7;
                str4 = str13;
            }
            AnswerAttemptRepository answerAttemptRepositoryR = appResolveDetailViewModelV2.r();
            anonymousClass2.L$0 = appResolveDetailViewModelV2;
            anonymousClass2.L$1 = str4;
            anonymousClass2.L$2 = str5;
            anonymousClass2.L$3 = str6;
            anonymousClass2.L$4 = mutex;
            anonymousClass2.L$5 = answerAttemptRepositoryR;
            anonymousClass2.label = 2;
            Object objLoadAttempts = answerAttemptRepositoryR.loadAttempts(str4, anonymousClass2);
            if (objLoadAttempts == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str14 = str4;
            answerAttemptRepository = answerAttemptRepositoryR;
            byQuestionId = objLoadAttempts;
            mutex3 = mutex;
            appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
            str7 = str14;
            it = ((List) byQuestionId).iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AnswerAttemptEntity) next).getAttemptNo() != 0);
            answerAttemptEntity = (AnswerAttemptEntity) next;
            if (answerAttemptEntity != null) {
                mutex3.unlock((Object) null);
                return answerAttemptEntity;
            }
            SolveyRepository solveyRepositoryS2 = appResolveDetailViewModelV3.s();
            anonymousClass2.L$0 = appResolveDetailViewModelV3;
            anonymousClass2.L$1 = str7;
            anonymousClass2.L$2 = str5;
            anonymousClass2.L$3 = str6;
            anonymousClass2.L$4 = mutex3;
            anonymousClass2.L$5 = answerAttemptRepository;
            anonymousClass2.label = 3;
            byQuestionId = solveyRepositoryS2.getByQuestionId(str7, anonymousClass2);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
            str8 = str6;
            str9 = str5;
            str10 = str7;
            mutex4 = mutex3;
            solvedProblem = (SolvedProblem) byQuestionId;
            if (solvedProblem != null) {
                iIntValue = 0;
            } else {
                iIntValue = 0;
            }
            if (solvedProblem != null) {
                language = solvedProblem.getLanguage();
            } else {
                language = null;
            }
            String solveLanguage3 = appResolveDetailViewModelV4.getSolveLanguage(language);
            anonymousClass2.L$0 = mutex4;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.L$3 = null;
            anonymousClass2.L$4 = null;
            anonymousClass2.L$5 = null;
            anonymousClass2.label = 4;
            byQuestionId = answerAttemptRepository.createAttempt(str10, iIntValue, 0, str9, str8, solveLanguage3, anonymousClass2);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex4;
            AnswerAttemptEntity answerAttemptEntity5 = (AnswerAttemptEntity) byQuestionId;
            mutex2.unlock((Object) null);
            return answerAttemptEntity5;
        } catch (Throwable th5) {
            th = th5;
            mutex2 = mutex;
            mutex2.unlock((Object) null);
            throw th;
        }
    }

    public final synchronized void f(StreamDataInfoV2 data) {
        try {
            LogUtils.INSTANCE.debugInfo("流式", "finalAnswerItem:" + this.finalAnswerItem + ",添加数据：" + data.getContent());
            StepItemV2 stepItemV2 = this.finalAnswerItem;
            if (stepItemV2 == null) {
                stepItemV2 = (StepItemV2) CollectionsKt.lastOrNull((List) this._steps.getValue());
            }
            if (stepItemV2 != null) {
                String content = data.getContent();
                if (!TextUtils.isEmpty(content)) {
                    if (Intrinsics.areEqual(stepItemV2, this.finalAnswerItem)) {
                        stepItemV2.getContent().append(content);
                        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$appendToCurrentStep$1$1(this, stepItemV2, stepItemV2, null), 3, (Object) null);
                        if (this.mCurRenderType != RenderTypeV2.ONLY_ANSWER) {
                            e(data);
                        }
                    } else if (stepItemV2.getSectionType() == SectionTypeV2.STEP_TITLE) {
                        String str = ((Object) stepItemV2.getContent()) + content;
                        if (StringsKt.contains$default(str, "\n", false, 2, (Object) null)) {
                            List listSplit$default = StringsKt.split$default(str, new String[]{"\n"}, false, 2, 2, (Object) null);
                            StringsKt.clear(stepItemV2.getContent());
                            stepItemV2.getContent().append((String) listSplit$default.get(0));
                            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$appendToCurrentStep$1$2(this, stepItemV2, stepItemV2, null), 3, (Object) null);
                            l((String) listSplit$default.get(1), stepItemV2);
                        } else {
                            stepItemV2.getContent().append(content);
                            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$appendToCurrentStep$1$3(this, stepItemV2, stepItemV2, null), 3, (Object) null);
                        }
                    } else {
                        stepItemV2.getContent().append(content);
                        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$appendToCurrentStep$1$4(this, stepItemV2, stepItemV2, null), 3, (Object) null);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(StreamDataInfoV2 data) {
        Object value;
        StringBuilder sb = new StringBuilder();
        sb.append(data.getContent());
        StepItemV2 stepItemV2 = new StepItemV2(sb, SectionTypeV2.GRAPH, null, false, false, 28, null);
        MutableStateFlow<List<StepItemV2>> mutableStateFlow = this._steps;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((List) value, stepItemV2)));
        LogUtils.INSTANCE.debugInfo("流式", "发送 画图题:" + stepItemV2);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$appendToGraph$2(this, stepItemV2, data, null), 3, (Object) null);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Stream_Token);
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final Long getAnswerStartTime(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        return this.answerStartTimeMap.get(answerId);
    }

    @Nullable
    public final StepItemV2 getFinalAnswerItem() {
        return this.finalAnswerItem;
    }

    @Nullable
    public final String getFrom() {
        return this.from;
    }

    @NotNull
    public final String getGRAPH_REGEX() {
        return this.GRAPH_REGEX;
    }

    @Nullable
    public final RenderTypeV2 getMCurRenderType() {
        return this.mCurRenderType;
    }

    @Nullable
    public final SolveQuestionType getMCurrentQuestionType() {
        return this.mCurrentQuestionType;
    }

    @Nullable
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    public final String getQuestionPicPath() {
        return this.questionPicPath;
    }

    @Nullable
    public final QuestionScan getQuestionScan() {
        return this.questionScan;
    }

    @Nullable
    public final SolveyRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final String getSolveLanguage(@Nullable String ocrLanguage) {
        String preferredSolveLanguage;
        try {
            int i = Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2);
            if (i == 3 && (preferredSolveLanguage = LanguageUtil.INSTANCE.getPreferredSolveLanguage()) != null && SolveLanguageConfig.INSTANCE.isLanguageSupported(preferredSolveLanguage)) {
                return preferredSolveLanguage;
            }
            LanguageUtil languageUtil = LanguageUtil.INSTANCE;
            String language = languageUtil.getLanguage();
            String language2 = LanguageUtils.getSystemLanguage().getLanguage();
            if (i <= 0) {
                if (TextUtils.isEmpty(ocrLanguage)) {
                    return language;
                }
                if (!languageUtil.isLanguageSupported(ocrLanguage) && ocrLanguage != null) {
                    return ocrLanguage;
                }
                return language;
            }
            if (!Intrinsics.areEqual(language, "en")) {
                return language;
            }
            if (Intrinsics.areEqual(language2, "en")) {
                return "en";
            }
            if (i == 1) {
                return ocrLanguage == null ? "en" : ocrLanguage;
            }
            if (!SolveLanguageConfig.INSTANCE.isLanguageSupported(language2)) {
                return "en";
            }
            Intrinsics.checkNotNull(language2);
            return language2;
        } catch (Exception unused) {
            return LanguageUtil.INSTANCE.getLanguage();
        }
    }

    @NotNull
    public final MutableLiveData<SolvedProblem> getSolvedProblem() {
        return this.solvedProblem;
    }

    @NotNull
    public final Flow<WebViewEventV2> getWebViewEventsV2() {
        return this.webViewEventsV2;
    }

    public final String h(List<String> urls, int maxLen) {
        if (urls.isEmpty()) {
            return "";
        }
        List<String> list = urls;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(o((String) it.next()));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (strJoinToString$default.length() <= maxLen) {
            return strJoinToString$default;
        }
        if (arrayList.size() >= 2) {
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.dropLast(arrayList, 1), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            if (strJoinToString$default.length() <= maxLen) {
                return strJoinToString$default;
            }
        }
        return StringsKt.take(strJoinToString$default, maxLen);
    }

    @NotNull
    /* JADX INFO: renamed from: isFirstParse, reason: from getter */
    public final AtomicBoolean getIsFirstParse() {
        return this.isFirstParse;
    }

    public final boolean isHaveRequest() {
        return this.isRequest.get();
    }

    @Nullable
    /* JADX INFO: renamed from: isMultipleMode, reason: from getter */
    public final Boolean getIsMultipleMode() {
        return this.isMultipleMode;
    }

    public final boolean isReAnswerIng() {
        return this.uploadsJob != null;
    }

    public final void j() {
        this.isStreamError = false;
        this.finalAnswerItem = null;
        this.isSaveQuestionType.set(false);
        this.mCurrentQuestionType = null;
        Call call = this.currentCall;
        if (call != null) {
            call.cancel();
        }
        B();
        this._steps.setValue(CollectionsKt.emptyList());
        this.currentCall = null;
        this.isFirstParse.set(false);
        this.isNotConsume.set(true);
        this.isUploadFirstToken.set(false);
        this.isUploadLastToken.set(false);
        this.answerPosition = 0;
        this.answerId = "";
        this.isRequest.set(false);
        this.mRenderStyle = null;
        Job job = this.uploadsJob;
        if (job != null) {
            job.cancel(new CancellationException("cancelRequest"));
        }
        this.uploadsJob = null;
        this.humanitiesBuffer = null;
        this.humanitiesStarted = false;
        this.humanitiesFirstTokenUploaded = false;
        this.mHumanitiesCategory = null;
        LogUtils.INSTANCE.debugInfo("流式", "cancelRequest 调用，hash:" + this._eventSource.hashCode() + "," + this.webViewEventsV2.hashCode());
    }

    public final void k(StreamResponseDataV2 streamData) {
        if (Intrinsics.areEqual(streamData.getData().getCommand(), CommandType.DONE.getValue())) {
            n();
            WebViewEventV2.SolveDoneV2 solveDoneV2 = new WebViewEventV2.SolveDoneV2((List) this._steps.getValue());
            S();
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$checkDoneEvent$1(this, solveDoneV2, null), 3, (Object) null);
            this.uploadsJob = null;
        }
    }

    public final void l(String data, StepItemV2 stepTitle) {
        Object value;
        StringBuilder sb = new StringBuilder();
        sb.append(data);
        StepItemV2 stepItemV2 = new StepItemV2(sb, SectionTypeV2.STEP_BODY, null, false, false, 28, null);
        MutableStateFlow<List<StepItemV2>> mutableStateFlow = this._steps;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((List) value, stepItemV2)));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$createStepContent$2(this, stepItemV2, stepTitle, null), 3, (Object) null);
        Q();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(WebViewEventV2 webViewEventV2, Continuation<? super Unit> continuation) {
        AppResolveDetailViewModelV2$emitEvent$1 appResolveDetailViewModelV2$emitEvent$1;
        if (continuation instanceof AppResolveDetailViewModelV2$emitEvent$1) {
            appResolveDetailViewModelV2$emitEvent$1 = (AppResolveDetailViewModelV2$emitEvent$1) continuation;
            int i = appResolveDetailViewModelV2$emitEvent$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                appResolveDetailViewModelV2$emitEvent$1.label = i - Integer.MIN_VALUE;
            } else {
                appResolveDetailViewModelV2$emitEvent$1 = new AppResolveDetailViewModelV2$emitEvent$1(this, continuation);
            }
        } else {
            appResolveDetailViewModelV2$emitEvent$1 = new AppResolveDetailViewModelV2$emitEvent$1(this, continuation);
        }
        Object obj = appResolveDetailViewModelV2$emitEvent$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = appResolveDetailViewModelV2$emitEvent$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LogUtils.INSTANCE.debugInfo("流式", "发送event:" + webViewEventV2 + "，isCollectorReady：" + this.isCollectorReady.get());
            if (!this.isCollectorReady.get()) {
                this.preEventsQueue.offer(webViewEventV2);
                return Unit.INSTANCE;
            }
            CoroutineDispatcher coroutineDispatcher = this.emitDispatcher;
            AppResolveDetailViewModelV2$emitEvent$2 appResolveDetailViewModelV2$emitEvent$2 = new AppResolveDetailViewModelV2$emitEvent$2(this, webViewEventV2, null);
            appResolveDetailViewModelV2$emitEvent$1.label = 1;
            if (BuildersKt.withContext(coroutineDispatcher, appResolveDetailViewModelV2$emitEvent$2, appResolveDetailViewModelV2$emitEvent$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LogUtils.INSTANCE.debugInfo("流式", "当前event的个数");
        return Unit.INSTANCE;
    }

    public final void n() {
        ArtQuestionSingleInfo artQuestionSingleInfo;
        ArtQuestionMultipleInfo artQuestionMultipleInfo;
        String str = this.humanitiesBuffer;
        if (str == null) {
            return;
        }
        JsonRenderCategory jsonRenderCategory = this.mHumanitiesCategory;
        int i = jsonRenderCategory == null ? -1 : WhenMappings.$EnumSwitchMapping$0[jsonRenderCategory.ordinal()];
        if (i == 1) {
            try {
                artQuestionSingleInfo = (ArtQuestionSingleInfo) GsonUtils.fromJson(new JSONObject(str).getJSONObject(JsonRenderCategory.QUESTION_SINGLE.getTypeName()).toString(), ArtQuestionSingleInfo.class);
            } catch (Exception unused) {
                artQuestionSingleInfo = null;
            }
            if (artQuestionSingleInfo != null) {
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$emitHumanitiesFinishFromBuffer$1(this, artQuestionSingleInfo, null), 3, (Object) null);
            }
        } else if (i == 2) {
            try {
                artQuestionMultipleInfo = (ArtQuestionMultipleInfo) GsonUtils.fromJson(new JSONObject(str).getJSONObject(JsonRenderCategory.QUESTION_MULTIPLE.getTypeName()).toString(), ArtQuestionMultipleInfo.class);
            } catch (Exception unused2) {
                artQuestionMultipleInfo = null;
            }
            if (artQuestionMultipleInfo != null) {
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$emitHumanitiesFinishFromBuffer$2(this, artQuestionMultipleInfo, null), 3, (Object) null);
            }
        }
        this.humanitiesBuffer = null;
        this.humanitiesStarted = false;
        this.humanitiesFirstTokenUploaded = false;
        this.mHumanitiesCategory = null;
    }

    public final String o(String url) {
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.trim(url).toString(), '/', (String) null, 2, (Object) null);
        return TextUtils.isEmpty(strSubstringAfterLast$default) ? "" : strSubstringAfterLast$default;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00dd -> B:40:0x00e0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2.p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final String parseAndBuildGraphData(@NotNull String rawContent, int width, int height, @NotNull String language, boolean isFullScreen) {
        MatchGroup matchGroup;
        String value;
        Intrinsics.checkNotNullParameter(rawContent, "rawContent");
        Intrinsics.checkNotNullParameter(language, "language");
        try {
            try {
                MatchResult matchResultFind$default = Regex.find$default(new Regex(this.GRAPH_REGEX), rawContent, 0, 2, (Object) null);
                if (matchResultFind$default != null && (matchGroup = matchResultFind$default.getGroups().get(1)) != null && (value = matchGroup.getValue()) != null) {
                    RawGraphData rawGraphData = (RawGraphData) GsonUtils.fromJson(value, RawGraphData.class);
                    return new Gson().toJson(new GraphData("graph_" + System.currentTimeMillis(), rawGraphData.getAxisType(), rawGraphData.getCoordSystem(), rawGraphData.getCommands(), rawGraphData.getLatex_expressions(), width, height, "", language, isFullScreen));
                }
                return null;
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                return null;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final String q() {
        StringBuilder sb = new StringBuilder();
        sb.append("deepseek_all");
        sb.append(",TEST_multiple_choice_style_NewB");
        sb.append(",TEST_Step_Answer");
        sb.append(",Solve_Graph_Gpt");
        sb.append(",Test_Android_Reanswer_TestADS");
        sb.append(",DeepSeek_Ctl_NewB");
        sb.append(",Test_Android_LocalizationV2_TestB");
        sb.append("," + ABTest.INSTANCE.getABTestParams());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void questionAnswer(@NotNull String questionId, boolean isReenter, @NotNull String curAnswerAIType) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(curAnswerAIType, "curAnswerAIType");
        LogUtils.INSTANCE.debugInfo("流式", "questionAnswer 方法，isHaveRequest：" + isHaveRequest() + " curAnswerAIType:" + curAnswerAIType);
        j();
        this.isCollectorReady.set(false);
        this.preEventsQueue.clear();
        this.isRequest.set(true);
        M(questionId, isReenter, curAnswerAIType);
    }

    public final void reAnswer(@NotNull String questionId, @NotNull String answerId, @NotNull String fromAnswerId, int reAnswerCount, @NotNull List<String> selectedTags, @NotNull String userInput, @NotNull List<? extends Uri> imageUris, @Nullable String solveLanguage) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
        Intrinsics.checkNotNullParameter(userInput, "userInput");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        LogUtils.INSTANCE.debugInfo("流式", "重试生成答案 questionAnswer：fromAnswerId：" + fromAnswerId + ",selectedTags:" + selectedTags);
        Job job = this.uploadsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.uploadsJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(answerId, imageUris, selectedTags, questionId, userInput, fromAnswerId, reAnswerCount, solveLanguage, null), 3, (Object) null);
    }

    public final void reAnswerForMoreAI(@NotNull String questionId, @NotNull String answerId, @NotNull String fromAnswerId, int reAnswerCount, @NotNull String curAnswerAIType, @Nullable String solveLanguage) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        Intrinsics.checkNotNullParameter(curAnswerAIType, "curAnswerAIType");
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("流式", "多模型重新生成答案 fromAnswerId：" + fromAnswerId + ",curAnswerAIType:" + curAnswerAIType);
        j();
        this.isRequest.set(true);
        if (this.isLanguageSwitching.get()) {
            this.isLanguageSwitching.set(false);
            logUtils.debugInfo("流式", "reAnswerForMoreAI: 清除语言切换标志位");
        }
        this.preEventsQueue.clear();
        this.answerPosition = reAnswerCount;
        this.answerId = answerId;
        LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.FALSE);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(questionId, solveLanguage, curAnswerAIType, fromAnswerId, answerId, null), 3, (Object) null);
    }

    public final SolveyRepository s() {
        SolveyRepository solveyRepository = this.repository;
        return solveyRepository == null ? new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao()) : solveyRepository;
    }

    public final void setAnswerId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.answerId = str;
    }

    public final void setFinalAnswerItem(@Nullable StepItemV2 stepItemV2) {
        this.finalAnswerItem = stepItemV2;
    }

    public final void setFrom(@Nullable String str) {
        this.from = str;
    }

    public final void setInitData(@NotNull String questionId, @NotNull String from, @Nullable QuestionScan questionScan, @NotNull String questionPicPath) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(questionPicPath, "questionPicPath");
        this.questionPicPath = questionPicPath;
        this.questionScan = questionScan;
        this.questionId = questionId;
        this.from = from;
        if (this.repository == null) {
            this.repository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
        }
        A();
    }

    public final void setLanguageSwitching(boolean isSwitching) {
        this.isLanguageSwitching.set(isSwitching);
        LogUtils.INSTANCE.debugInfo("流式", "设置语言切换标志位: " + isSwitching);
    }

    public final void setMCurRenderType(@Nullable RenderTypeV2 renderTypeV2) {
        this.mCurRenderType = renderTypeV2;
    }

    public final void setMCurrentQuestionType(@Nullable SolveQuestionType solveQuestionType) {
        this.mCurrentQuestionType = solveQuestionType;
    }

    public final void setMultipleMode(@Nullable Boolean bool) {
        this.isMultipleMode = bool;
    }

    public final void setQuestionId(@Nullable String str) {
        this.questionId = str;
    }

    public final void setQuestionPicPath(@Nullable String str) {
        this.questionPicPath = str;
    }

    public final void setQuestionScan(@Nullable QuestionScan questionScan) {
        this.questionScan = questionScan;
    }

    public final void setRepository(@Nullable SolveyRepository solveyRepository) {
        this.repository = solveyRepository;
    }

    public final void setSolvedProblem(@NotNull MutableLiveData<SolvedProblem> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.solvedProblem = mutableLiveData;
    }

    public final void startProcessingEvents() {
        LogUtils.INSTANCE.debugInfo("流式", "startProcessingEvents 开始发送事件流：" + this.isCollectorReady.get());
        this.isCollectorReady.set(true);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.emitDispatcher, (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }

    public final String t(String line) {
        if (line != null) {
            try {
                if (StringsKt.contains$default(line, "\n", false, 2, (Object) null)) {
                    String str = (String) CollectionsKt.lastOrNull(StringsKt.split$default(line, new String[]{"\n"}, false, 2, 2, (Object) null));
                    return str == null ? "" : str;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return line == null ? "" : line;
    }

    public final void updateSolveUnred() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final boolean v(StreamResponseDataV2 streamData) {
        String content = streamData.getData().getContent();
        if (content == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(content);
            JsonRenderCategory jsonRenderCategory = JsonRenderCategory.QUESTION_SINGLE;
            String typeName = jsonRenderCategory.getTypeName();
            JsonRenderCategory jsonRenderCategory2 = JsonRenderCategory.QUESTION_MULTIPLE;
            String typeName2 = jsonRenderCategory2.getTypeName();
            if (jSONObject.has(typeName)) {
                this.mRenderStyle = RenderStyleV2.JSON;
                this.mHumanitiesCategory = jsonRenderCategory;
                this.humanitiesBuffer = content;
                if (!this.humanitiesStarted) {
                    this.humanitiesStarted = true;
                    if (!this.humanitiesFirstTokenUploaded) {
                        this.humanitiesFirstTokenUploaded = true;
                        Q();
                    }
                    if (!this.isSaveQuestionType.get()) {
                        SolveQuestionType solveQuestionType = SolveQuestionType.ART_SINGLE;
                        this.mCurrentQuestionType = solveQuestionType;
                        O(solveQuestionType.getValue());
                        this.isSaveQuestionType.set(true);
                    }
                }
            } else {
                if (!jSONObject.has(typeName2)) {
                    return false;
                }
                this.mRenderStyle = RenderStyleV2.JSON;
                this.mHumanitiesCategory = jsonRenderCategory2;
                this.humanitiesBuffer = content;
                if (!this.humanitiesStarted) {
                    this.humanitiesStarted = true;
                    if (!this.humanitiesFirstTokenUploaded) {
                        this.humanitiesFirstTokenUploaded = true;
                        Q();
                    }
                    if (!this.isSaveQuestionType.get()) {
                        SolveQuestionType solveQuestionType2 = SolveQuestionType.ART_MORE;
                        this.mCurrentQuestionType = solveQuestionType2;
                        O(solveQuestionType2.getValue());
                        this.isSaveQuestionType.set(true);
                    }
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void w(StreamDataInfoV2 data) {
        Object value;
        StringBuilder sb = new StringBuilder();
        sb.append(data.getContent());
        StepItemV2 stepItemV2 = new StepItemV2(sb, SectionTypeV2.STEP_TITLE, null, false, false, 28, null);
        MutableStateFlow<List<StepItemV2>> mutableStateFlow = this._steps;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((List) value, stepItemV2)));
        if (this.mCurRenderType == RenderTypeV2.ONLY_ANSWER) {
            l(data.getContent(), null);
        } else {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$handleNewStepTitle$2(this, stepItemV2, data, null), 3, (Object) null);
        }
        Q();
    }

    public final void x(StreamDataInfoV2 data) {
        Object value;
        this.finalAnswerItem = null;
        StringBuilder sb = new StringBuilder();
        sb.append(data.getContent());
        StepItemV2 stepItemV2 = new StepItemV2(sb, SectionTypeV2.QUESTION, null, false, false, 28, null);
        MutableStateFlow<List<StepItemV2>> mutableStateFlow = this._steps;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((List) value, stepItemV2)));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$handleQuestion$2(this, stepItemV2, data, null), 3, (Object) null);
    }

    public final void y(StreamDataInfoV2 data) {
        Object next;
        Object value;
        Iterator it = ((Iterable) this._steps.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((StepItemV2) next).getSectionType() != SectionTypeV2.FINAL_ANSWER);
        this.finalAnswerItem = (StepItemV2) next;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$handlerFinalAnswer$2(this, null), 3, (Object) null);
        StringBuilder sb = new StringBuilder();
        sb.append(data.getContent());
        StepItemV2 stepItemV2 = new StepItemV2(sb, SectionTypeV2.FINAL_ANSWER, null, false, false, 28, null);
        MutableStateFlow<List<StepItemV2>> mutableStateFlow = this._steps;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((List) value, stepItemV2)));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV2$handlerFinalAnswer$4(this, stepItemV2, data, null), 3, (Object) null);
    }

    @NotNull
    public final String getSolveLanguage() {
        SolvedProblem solvedProblem = (SolvedProblem) this.solvedProblem.getValue();
        return getSolveLanguage(solvedProblem != null ? solvedProblem.getLanguage() : null);
    }

    public static /* synthetic */ void getWebViewEventsV2$annotations() {
    }

    public final void A() {
    }
}
