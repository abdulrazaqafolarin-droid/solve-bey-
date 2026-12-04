package com.mathsolvenow.panda.ui.detail.v9;

import android.text.TextUtils;
import androidx.lifecycle.ViewModelKt;
import cn.jpush.android.api.JPushInterface;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.LanguageUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.SNAnalytics;
import com.mathsolvenow.panda.analytics.VisualAnnotationAnalytics;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.network.SolveStreamHelper;
import com.mathsolvenow.panda.app.network.V9HeaderInterceptorKt;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.service.VisualAnnotationAutoTriggerTracker;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.app.util.SolveLanguageConfig;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.dao.SolvedProblemDao;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.OcrErrorCode;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import com.mathsolvenow.panda.ui.detail.v9.render.route.HighlightAnnotationRouteConfig;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 Æ\u00012\u00020\u0001:\u0006Ç\u0001È\u0001Æ\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0014\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0016\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019JM\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0019J\u0017\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020+¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020+¢\u0006\u0004\b2\u0010.J\u000f\u00103\u001a\u0004\u0018\u00010+¢\u0006\u0004\b3\u00104J\u001d\u00107\u001a\u00020\n2\u0006\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020(¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\n¢\u0006\u0004\b9\u0010\u0003J\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?J#\u0010C\u001a\u00020\n2\n\u0010B\u001a\u00060@j\u0002`A2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\bC\u0010DJ#\u0010F\u001a\u00020\n2\n\u0010B\u001a\u00060@j\u0002`A2\u0006\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\u0004H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020+2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\bL\u0010MJ\u001f\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020N2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\n2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020\n2\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ+\u0010[\u001a\u00020Z2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b[\u0010\\J+\u0010]\u001a\u00020Z2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b]\u0010\\J \u0010_\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b_\u0010`J\u001b\u0010b\u001a\u0004\u0018\u00010\u00072\b\u0010a\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bb\u0010cJ\u001b\u0010d\u001a\u0004\u0018\u00010\u00072\b\u0010a\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bd\u0010cJ\u0019\u0010e\u001a\u00020+2\b\u0010a\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020+2\b\u0010a\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bg\u0010fJ\u001b\u0010h\u001a\u0004\u0018\u00010\u00072\b\u0010a\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bh\u0010cJ%\u0010m\u001a\u00020l2\u0014\u0010k\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020j\u0018\u00010iH\u0002¢\u0006\u0004\bm\u0010nJ3\u0010q\u001a\u00020+2\u0014\u0010k\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020j\u0018\u00010i2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00040oH\u0002¢\u0006\u0004\bq\u0010rJ9\u0010v\u001a\u0004\u0018\u00010\u00072\b\u0010a\u001a\u0004\u0018\u00010\u00042\b\u0010s\u001a\u0004\u0018\u00010\u00042\b\u0010t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010u\u001a\u00020+H\u0002¢\u0006\u0004\bv\u0010wJ)\u0010|\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010y\u001a\u00020x2\b\b\u0002\u0010{\u001a\u00020zH\u0002¢\u0006\u0004\b|\u0010}J)\u0010\u007f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010~\u001a\u00020\u0007H\u0082@¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0003J,\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0007\u0010\u0082\u0001\u001a\u00020!H\u0082@¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J+\u0010\u0085\u0001\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010~\u001a\u00020\u0007H\u0082@¢\u0006\u0006\b\u0085\u0001\u0010\u0080\u0001J1\u0010\u0088\u0001\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0014\u0010\u0087\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\u0086\u0001H\u0082@¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J)\u0010\u008d\u0001\u001a\u00030\u008a\u00012\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00012\b\u0010\u008c\u0001\u001a\u00030\u008a\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\"\u0010\u008f\u0001\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0005\b\u008f\u0001\u0010`J\"\u0010\u0091\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0007\u0010\u0090\u0001\u001a\u00020!H\u0002¢\u0006\u0005\b\u0091\u0001\u0010$J\u001b\u0010\u0092\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J4\u0010\u0096\u0001\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0007\u0010~\u001a\u00030\u0094\u00012\u0007\u0010\u0095\u0001\u001a\u00020!H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¥\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R*\u0010«\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010®\u0001R\u0019\u0010°\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010²\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010±\u0001R(\u0010³\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060@j\u0002`A0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010¬\u0001R$\u0010´\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010¬\u0001R%\u0010¶\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030µ\u00010ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010¬\u0001R%\u0010¸\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030·\u00010ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¬\u0001R(\u0010¹\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060@j\u0002`A0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010¬\u0001R%\u0010»\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030º\u00010ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¬\u0001R(\u0010¼\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060@j\u0002`A0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010¬\u0001R%\u0010¾\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030\u008a\u00010½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R$\u0010À\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020(0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010¬\u0001R$\u0010Á\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020+0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010¬\u0001R$\u0010Â\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020+0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010¬\u0001R\u0017\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010±\u0001R\u0019\u00101\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b1\u0010Ã\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010®\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010®\u0001¨\u0006É\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "answerId", "Lkotlinx/coroutines/flow/Flow;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "observeAnswerEvents", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "", "clearAnswerEventFlow", "(Ljava/lang/String;)V", "imagePath", "questionText", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "requestBean", "streamSolveV9Data", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;)V", "fromAnswerId", "streamReSolveV9Data", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;Ljava/lang/String;)V", "streamSolveV9ModelData", "ocrLanguage", "getSolveLanguage", "(Ljava/lang/String;)Ljava/lang/String;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "modelId", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "solveLanguage", "reAnswerForMoreAI", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;)V", "", "thinkingTime", "saveThinkingTime", "(Ljava/lang/String;I)V", "getThinkingTime", "(Ljava/lang/String;)Ljava/lang/Integer;", "getThinkingContent", "", "getAnswerStartTime", "(Ljava/lang/String;)Ljava/lang/Long;", "", "fromScan", "setFromScan", "(Z)V", "isFromScan", "()Z", "isMultipleMode", "setIsMultipleMode", "getIsMultipleMode", "()Ljava/lang/Boolean;", "stayTime", "finalAnswerStayTime", "uploadStayTime", "(JJ)V", "cleanup", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$QuestionEvent;", "s", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/MutableSharedFlow;", CampaignEx.JSON_KEY_AD_R, "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "experimental", "e", "(Ljava/lang/StringBuilder;Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;)V", "tag", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "rawTags", "renderProtocol", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "t", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;)Z", "Lokhttp3/Request$Builder;", "requestBuilder", "f", "(Lokhttp3/Request$Builder;Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;)V", "Lokhttp3/MultipartBody$Builder;", "multipartBuilder", "c", "(Lokhttp3/MultipartBody$Builder;)V", "Lorg/json/JSONObject;", "json", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/json/JSONObject;)V", "Lokhttp3/RequestBody;", "j", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;Ljava/lang/String;)Lokhttp3/RequestBody;", "h", "line", "x", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "content", "y", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "z", "v", "(Ljava/lang/String;)Z", "u", "B", "", "", "jsonObject", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$SolvingJsonPayloadRoute;", "D", "(Ljava/util/Map;)Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$SolvingJsonPayloadRoute;", "", "keys", "m", "(Ljava/util/Map;Ljava/util/Set;)Z", "contentType", "contentSectionType", "isGraph", "A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "", "throwable", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;", "errorType", "o", "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;)V", "event", "n", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "status", "E", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "Lkotlin/Function1;", "block", "F", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "previous", "incoming", "w", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;)Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "g", "answerPosition", "G", "H", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$QuestionTypeEvent;", "picCount", "I", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$QuestionTypeEvent;I)V", "Lokhttp3/Call;", "currentCall", "Lokhttp3/Call;", "Lcom/mathsolvenow/panda/data/AppDatabase;", "database", "Lcom/mathsolvenow/panda/data/AppDatabase;", "Lcom/mathsolvenow/panda/data/dao/SolvedProblemDao;", "solvedProblemDao", "Lcom/mathsolvenow/panda/data/dao/SolvedProblemDao;", "Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "answerAttemptDao", "Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "solvedProblemRepository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "answerAttemptRepository", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "", "answerEventFlowMap", "Ljava/util/Map;", "currentQuestionId", "Ljava/lang/String;", "currentAnswerId", "isInThinkingPhase", "Z", "currentIsGraph", "thinkingContentMap", "thinkingTimeMap", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingle;", "questionSingleMap", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultiple;", "questionMultipleMap", "graphMarkdownMap", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "graphDataMap", "markdownContentMap", "Ljava/util/concurrent/ConcurrentHashMap;", "solvingDataMap", "Ljava/util/concurrent/ConcurrentHashMap;", "answerStartTimeMap", "isUploadFirstTokenMap", "isUploadLastTokenMap", "Ljava/lang/Boolean;", "cachedQuestionCategory", "cachedRealSubject", "Companion", "QuestionEvent", "SolvingJsonPayloadRoute", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2058:1\n384#2,7:2059\n49#3:2066\n51#3:2070\n46#4:2067\n51#4:2069\n105#5:2068\n1563#6:2071\n1634#6,3:2072\n774#6:2075\n865#6,2:2076\n1761#6,3:2079\n1869#6,2:2082\n1#7:2078\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3\n*L\n176#1:2059,7\n195#1:2066\n195#1:2070\n195#1:2067\n195#1:2069\n195#1:2068\n655#1:2071\n655#1:2072,3\n656#1:2075\n656#1:2076,2\n1139#1:2079,3\n1287#1:2082,2\n*E\n"})
public final class AppResolveDetailViewModelV3 extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final AnswerAttemptDao answerAttemptDao;

    @NotNull
    private final AnswerAttemptRepository answerAttemptRepository;

    @NotNull
    private final Map<String, MutableSharedFlow<QuestionEvent>> answerEventFlowMap;

    @NotNull
    private final Map<String, Long> answerStartTimeMap;

    @Nullable
    private String cachedQuestionCategory;

    @Nullable
    private String cachedRealSubject;

    @Nullable
    private String currentAnswerId;

    @Nullable
    private Call currentCall;
    private boolean currentIsGraph;

    @Nullable
    private String currentQuestionId;

    @NotNull
    private final AppDatabase database;
    private boolean fromScan;

    @NotNull
    private final Map<String, RawGraphData> graphDataMap;

    @NotNull
    private final Map<String, StringBuilder> graphMarkdownMap;
    private boolean isInThinkingPhase;

    @Nullable
    private Boolean isMultipleMode;

    @NotNull
    private final Map<String, Boolean> isUploadFirstTokenMap;

    @NotNull
    private final Map<String, Boolean> isUploadLastTokenMap;

    @NotNull
    private final Map<String, StringBuilder> markdownContentMap;

    @NotNull
    private final Map<String, V9QuestionMultiple> questionMultipleMap;

    @NotNull
    private final Map<String, V9QuestionSingle> questionSingleMap;

    @NotNull
    private final SolvedProblemDao solvedProblemDao;

    @NotNull
    private final SolveyRepository solvedProblemRepository;

    @NotNull
    private final ConcurrentHashMap<String, V9SolvingData> solvingDataMap;

    @NotNull
    private final Map<String, StringBuilder> thinkingContentMap;

    @NotNull
    private final Map<String, Integer> thinkingTimeMap;

    /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$Companion;", "", "<init>", "()V", "generateQuestionId", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2058:1\n1563#2:2059\n1634#2,3:2060\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$Companion\n*L\n1796#1:2059\n1796#1:2060,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String generateQuestionId() {
            String str = new SimpleDateFormat("yyyy_MM_dd", Locale.US).format(new Date());
            IntRange intRange = new IntRange(1, 20);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
            IntIterator it = intRange.iterator();
            while (it.hasNext()) {
                it.nextInt();
                arrayList.add(Character.valueOf(StringsKt.random("0123456789abcdefghijklmnopqrstuvwxyz", Random.Default)));
            }
            return str + "_" + CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$QuestionEvent;", "", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "event", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getQuestionId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAnswerId", "c", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "()Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class QuestionEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String questionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String answerId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SolveDetailV9Event event;

        public QuestionEvent(@NotNull String str, @NotNull String str2, @NotNull SolveDetailV9Event solveDetailV9Event) {
            Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(str2, "answerId");
            Intrinsics.checkNotNullParameter(solveDetailV9Event, "event");
            this.questionId = str;
            this.answerId = str2;
            this.event = solveDetailV9Event;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final SolveDetailV9Event getEvent() {
            return this.event;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuestionEvent)) {
                return false;
            }
            QuestionEvent questionEvent = (QuestionEvent) other;
            return Intrinsics.areEqual(this.questionId, questionEvent.questionId) && Intrinsics.areEqual(this.answerId, questionEvent.answerId) && Intrinsics.areEqual(this.event, questionEvent.event);
        }

        public int hashCode() {
            return (((this.questionId.hashCode() * 31) + this.answerId.hashCode()) * 31) + this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuestionEvent(questionId=" + this.questionId + ", answerId=" + this.answerId + ", event=" + this.event + ")";
        }
    }

    /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$SolvingJsonPayloadRoute;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum SolvingJsonPayloadRoute {
        SOLVING_DATA,
        QUESTION_SINGLE,
        QUESTION_MULTIPLE,
        CHART,
        UNKNOWN;

        public static final /* synthetic */ EnumEntries g = EnumEntriesKt.enumEntries(d());
    }

    /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SolvingJsonPayloadRoute.values().length];
            try {
                iArr[SolvingJsonPayloadRoute.SOLVING_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SolvingJsonPayloadRoute.QUESTION_SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SolvingJsonPayloadRoute.QUESTION_MULTIPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SolvingJsonPayloadRoute.CHART.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SolvingJsonPayloadRoute.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$reAnswerForMoreAI$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$reAnswerForMoreAI$1", f = "AppResolveDetailViewModelV3.kt", i = {0, 1}, l = {573, 584, 606}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u242", "finalSolveLanguage"}, s = {"L$2", "L$0"})
    @SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$reAnswerForMoreAI$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2058:1\n1#2:2059\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ String $imagePath;
        final /* synthetic */ String $modelId;
        final /* synthetic */ SolvedProblem $problem;
        final /* synthetic */ String $questionId;
        final /* synthetic */ String $solveLanguage;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AppResolveDetailViewModelV3 this$0;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$reAnswerForMoreAI$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$reAnswerForMoreAI$1$2", f = "AppResolveDetailViewModelV3.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $fromAnswerId;
            final /* synthetic */ String $imagePath;
            final /* synthetic */ SolvedProblem $problem;
            final /* synthetic */ SolveV9RequestBean $requestBean;
            int label;
            final /* synthetic */ AppResolveDetailViewModelV3 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, SolvedProblem solvedProblem, SolveV9RequestBean solveV9RequestBean, String str2, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = appResolveDetailViewModelV3;
                this.$imagePath = str;
                this.$problem = solvedProblem;
                this.$requestBean = solveV9RequestBean;
                this.$fromAnswerId = str2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$imagePath, this.$problem, this.$requestBean, this.$fromAnswerId, continuation);
            }

            public final Object invokeSuspend(Object obj) throws JSONException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AppResolveDetailViewModelV3 appResolveDetailViewModelV3 = this.this$0;
                String str = this.$imagePath;
                SolvedProblem solvedProblem = this.$problem;
                appResolveDetailViewModelV3.streamSolveV9ModelData(str, solvedProblem != null ? solvedProblem.getQuestionText() : null, this.$requestBean, this.$fromAnswerId);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SolvedProblem solvedProblem, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str2, String str3, String str4, String str5, String str6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$solveLanguage = str;
            this.$problem = solvedProblem;
            this.this$0 = appResolveDetailViewModelV3;
            this.$questionId = str2;
            this.$answerId = str3;
            this.$modelId = str4;
            this.$imagePath = str5;
            this.$fromAnswerId = str6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$solveLanguage, this.$problem, this.this$0, this.$questionId, this.$answerId, this.$modelId, this.$imagePath, this.$fromAnswerId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x007c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0014, B:14:0x0029, B:49:0x00b1, B:51:0x00b5, B:53:0x00bd, B:58:0x00d6, B:60:0x00da, B:62:0x00e1, B:64:0x00e5, B:66:0x00ec, B:68:0x0106, B:73:0x0113, B:75:0x0139, B:77:0x013f, B:78:0x0142, B:17:0x003c, B:26:0x0068, B:28:0x006c, B:30:0x0072, B:40:0x008a, B:42:0x008e, B:46:0x009a, B:36:0x007e, B:38:0x0084, B:20:0x004a, B:22:0x004e), top: B:84:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:37:0x0083  */
        /* JADX WARN: Code duplicated, block: B:42:0x008e A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0014, B:14:0x0029, B:49:0x00b1, B:51:0x00b5, B:53:0x00bd, B:58:0x00d6, B:60:0x00da, B:62:0x00e1, B:64:0x00e5, B:66:0x00ec, B:68:0x0106, B:73:0x0113, B:75:0x0139, B:77:0x013f, B:78:0x0142, B:17:0x003c, B:26:0x0068, B:28:0x006c, B:30:0x0072, B:40:0x008a, B:42:0x008e, B:46:0x009a, B:36:0x007e, B:38:0x0084, B:20:0x004a, B:22:0x004e), top: B:84:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0094  */
        /* JADX WARN: Code duplicated, block: B:48:0x00b0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x00b5 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0014, B:14:0x0029, B:49:0x00b1, B:51:0x00b5, B:53:0x00bd, B:58:0x00d6, B:60:0x00da, B:62:0x00e1, B:64:0x00e5, B:66:0x00ec, B:68:0x0106, B:73:0x0113, B:75:0x0139, B:77:0x013f, B:78:0x0142, B:17:0x003c, B:26:0x0068, B:28:0x006c, B:30:0x0072, B:40:0x008a, B:42:0x008e, B:46:0x009a, B:36:0x007e, B:38:0x0084, B:20:0x004a, B:22:0x004e), top: B:84:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:60:0x00da A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0014, B:14:0x0029, B:49:0x00b1, B:51:0x00b5, B:53:0x00bd, B:58:0x00d6, B:60:0x00da, B:62:0x00e1, B:64:0x00e5, B:66:0x00ec, B:68:0x0106, B:73:0x0113, B:75:0x0139, B:77:0x013f, B:78:0x0142, B:17:0x003c, B:26:0x0068, B:28:0x006c, B:30:0x0072, B:40:0x008a, B:42:0x008e, B:46:0x009a, B:36:0x007e, B:38:0x0084, B:20:0x004a, B:22:0x004e), top: B:84:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:64:0x00e5 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0014, B:14:0x0029, B:49:0x00b1, B:51:0x00b5, B:53:0x00bd, B:58:0x00d6, B:60:0x00da, B:62:0x00e1, B:64:0x00e5, B:66:0x00ec, B:68:0x0106, B:73:0x0113, B:75:0x0139, B:77:0x013f, B:78:0x0142, B:17:0x003c, B:26:0x0068, B:28:0x006c, B:30:0x0072, B:40:0x008a, B:42:0x008e, B:46:0x009a, B:36:0x007e, B:38:0x0084, B:20:0x004a, B:22:0x004e), top: B:84:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:65:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:68:0x0106 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0014, B:14:0x0029, B:49:0x00b1, B:51:0x00b5, B:53:0x00bd, B:58:0x00d6, B:60:0x00da, B:62:0x00e1, B:64:0x00e5, B:66:0x00ec, B:68:0x0106, B:73:0x0113, B:75:0x0139, B:77:0x013f, B:78:0x0142, B:17:0x003c, B:26:0x0068, B:28:0x006c, B:30:0x0072, B:40:0x008a, B:42:0x008e, B:46:0x009a, B:36:0x007e, B:38:0x0084, B:20:0x004a, B:22:0x004e), top: B:84:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0110  */
        /* JADX WARN: Code duplicated, block: B:75:0x0139 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0014, B:14:0x0029, B:49:0x00b1, B:51:0x00b5, B:53:0x00bd, B:58:0x00d6, B:60:0x00da, B:62:0x00e1, B:64:0x00e5, B:66:0x00ec, B:68:0x0106, B:73:0x0113, B:75:0x0139, B:77:0x013f, B:78:0x0142, B:17:0x003c, B:26:0x0068, B:28:0x006c, B:30:0x0072, B:40:0x008a, B:42:0x008e, B:46:0x009a, B:36:0x007e, B:38:0x0084, B:20:0x004a, B:22:0x004e), top: B:84:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:80:0x0164 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            String solveLanguage;
            SolvedProblem solvedProblem;
            Object byAnswerId;
            AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
            SolvedProblem solvedProblem2;
            Object byQuestionId;
            String questionRenderProtocol;
            String language;
            SolveV9RequestBean solveV9RequestBean;
            String str;
            SolvedProblem solvedProblem3;
            String questionText;
            SolvedProblem solvedProblem4;
            String pictureKey;
            IUserInfoProvider userInfo;
            String userId;
            SolvedProblem solvedProblem5;
            MainCoroutineDispatcher main;
            AnonymousClass2 anonymousClass2;
            List<String> multiPictureKeyList;
            SolvedProblem solvedProblem6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        SolvedProblem solvedProblem7 = (SolvedProblem) this.L$1;
                        appResolveDetailViewModelV3 = (AppResolveDetailViewModelV3) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        solvedProblem = solvedProblem7;
                        byAnswerId = obj;
                    } else if (i == 2) {
                        solveLanguage = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        byQuestionId = obj;
                        solvedProblem6 = (SolvedProblem) byQuestionId;
                        if (solvedProblem6 != null) {
                            questionRenderProtocol = solvedProblem6.getQuestionRenderProtocol();
                        } else {
                            questionRenderProtocol = RenderProtocol.LEGACY_V4;
                        }
                        String str2 = solveLanguage;
                        String str3 = questionRenderProtocol;
                        String str4 = this.$questionId;
                        String str5 = this.$answerId;
                        if (CacheUtil.INSTANCE.isPlusUser()) {
                            str = "unlimited";
                        } else {
                            str = "ad";
                        }
                        String str6 = str;
                        solvedProblem3 = this.$problem;
                        if (solvedProblem3 != null) {
                            questionText = solvedProblem3.getQuestionText();
                        } else {
                            questionText = null;
                        }
                        solvedProblem4 = this.$problem;
                        if (solvedProblem4 != null) {
                            pictureKey = solvedProblem4.getPictureKey();
                        } else {
                            pictureKey = null;
                        }
                        String requestDisplayModelId = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$modelId);
                        String registrationID = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                        userInfo = UserManager.INSTANCE.getUserInfo();
                        if (userInfo != null || (userId = userInfo.getUserId()) == null) {
                            userId = "";
                        }
                        solveV9RequestBean = new SolveV9RequestBean(str4, str5, str2, "standard", str6, questionText, null, pictureKey, null, null, requestDisplayModelId, registrationID, null, userId, null, str2, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str3, 742208, null);
                        solvedProblem5 = this.$problem;
                        if (solvedProblem5 != null && (multiPictureKeyList = solvedProblem5.getMultiPictureKeyList()) != null) {
                            solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                        }
                        main = Dispatchers.getMain();
                        anonymousClass2 = new AnonymousClass2(this.this$0, this.$imagePath, this.$problem, solveV9RequestBean, this.$fromAnswerId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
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
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                String str7 = this.$solveLanguage;
                if (str7 == null) {
                    AppResolveDetailViewModelV3 appResolveDetailViewModelV4 = this.this$0;
                    String str8 = this.$answerId;
                    solvedProblem = this.$problem;
                    AnswerAttemptDao answerAttemptDao = appResolveDetailViewModelV4.answerAttemptDao;
                    this.L$0 = appResolveDetailViewModelV4;
                    this.L$1 = solvedProblem;
                    this.L$2 = coroutineScope;
                    this.label = 1;
                    byAnswerId = answerAttemptDao.getByAnswerId(str8, this);
                    if (byAnswerId == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appResolveDetailViewModelV3 = appResolveDetailViewModelV4;
                } else {
                    solveLanguage = str7;
                }
                solvedProblem2 = this.$problem;
                if (solvedProblem2 != null) {
                    questionRenderProtocol = solvedProblem2.getQuestionRenderProtocol();
                    if (questionRenderProtocol == null) {
                    }
                    String str9 = solveLanguage;
                    String str10 = questionRenderProtocol;
                    String str11 = this.$questionId;
                    String str12 = this.$answerId;
                    if (CacheUtil.INSTANCE.isPlusUser()) {
                        str = "unlimited";
                    } else {
                        str = "ad";
                    }
                    String str13 = str;
                    solvedProblem3 = this.$problem;
                    if (solvedProblem3 != null) {
                        questionText = solvedProblem3.getQuestionText();
                    } else {
                        questionText = null;
                    }
                    solvedProblem4 = this.$problem;
                    if (solvedProblem4 != null) {
                        pictureKey = solvedProblem4.getPictureKey();
                    } else {
                        pictureKey = null;
                    }
                    String requestDisplayModelId2 = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$modelId);
                    String registrationID2 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                    userInfo = UserManager.INSTANCE.getUserInfo();
                    if (userInfo != null) {
                        userId = "";
                    } else {
                        userId = "";
                    }
                    solveV9RequestBean = new SolveV9RequestBean(str11, str12, str9, "standard", str13, questionText, null, pictureKey, null, null, requestDisplayModelId2, registrationID2, null, userId, null, str9, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str10, 742208, null);
                    solvedProblem5 = this.$problem;
                    if (solvedProblem5 != null) {
                        solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                    }
                    main = Dispatchers.getMain();
                    anonymousClass2 = new AnonymousClass2(this.this$0, this.$imagePath, this.$problem, solveV9RequestBean, this.$fromAnswerId, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                SolvedProblemDao solvedProblemDao = this.this$0.solvedProblemDao;
                String str14 = this.$questionId;
                this.L$0 = solveLanguage;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                byQuestionId = solvedProblemDao.getByQuestionId(str14, this);
                if (byQuestionId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvedProblem6 = (SolvedProblem) byQuestionId;
                if (solvedProblem6 != null) {
                    questionRenderProtocol = solvedProblem6.getQuestionRenderProtocol();
                } else {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                }
                String str15 = solveLanguage;
                String str16 = questionRenderProtocol;
                String str17 = this.$questionId;
                String str18 = this.$answerId;
                if (CacheUtil.INSTANCE.isPlusUser()) {
                    str = "unlimited";
                } else {
                    str = "ad";
                }
                String str19 = str;
                solvedProblem3 = this.$problem;
                if (solvedProblem3 != null) {
                    questionText = solvedProblem3.getQuestionText();
                } else {
                    questionText = null;
                }
                solvedProblem4 = this.$problem;
                if (solvedProblem4 != null) {
                    pictureKey = solvedProblem4.getPictureKey();
                } else {
                    pictureKey = null;
                }
                String requestDisplayModelId3 = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$modelId);
                String registrationID3 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                userInfo = UserManager.INSTANCE.getUserInfo();
                if (userInfo != null) {
                    userId = "";
                } else {
                    userId = "";
                }
                solveV9RequestBean = new SolveV9RequestBean(str17, str18, str15, "standard", str19, questionText, null, pictureKey, null, null, requestDisplayModelId3, registrationID3, null, userId, null, str15, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str16, 742208, null);
                solvedProblem5 = this.$problem;
                if (solvedProblem5 != null) {
                    solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                }
                main = Dispatchers.getMain();
                anonymousClass2 = new AnonymousClass2(this.this$0, this.$imagePath, this.$problem, solveV9RequestBean, this.$fromAnswerId, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
                AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                if (answerAttemptEntity == null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                    if (solvedProblem != null) {
                        language = solvedProblem.getLanguage();
                    } else {
                        language = null;
                    }
                    solveLanguage = appResolveDetailViewModelV3.getSolveLanguage(language);
                } else {
                    if (solveLanguage.length() <= 0) {
                        solveLanguage = null;
                    }
                    if (solveLanguage == null) {
                        if (solvedProblem != null) {
                            language = solvedProblem.getLanguage();
                        } else {
                            language = null;
                        }
                        solveLanguage = appResolveDetailViewModelV3.getSolveLanguage(language);
                    }
                }
                solvedProblem2 = this.$problem;
                if (solvedProblem2 != null) {
                    questionRenderProtocol = solvedProblem2.getQuestionRenderProtocol();
                    if (questionRenderProtocol == null) {
                    }
                    String str110 = solveLanguage;
                    String str111 = questionRenderProtocol;
                    String str112 = this.$questionId;
                    String str113 = this.$answerId;
                    if (CacheUtil.INSTANCE.isPlusUser()) {
                        str = "unlimited";
                    } else {
                        str = "ad";
                    }
                    String str114 = str;
                    solvedProblem3 = this.$problem;
                    if (solvedProblem3 != null) {
                        questionText = solvedProblem3.getQuestionText();
                    } else {
                        questionText = null;
                    }
                    solvedProblem4 = this.$problem;
                    if (solvedProblem4 != null) {
                        pictureKey = solvedProblem4.getPictureKey();
                    } else {
                        pictureKey = null;
                    }
                    String requestDisplayModelId4 = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$modelId);
                    String registrationID4 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                    userInfo = UserManager.INSTANCE.getUserInfo();
                    if (userInfo != null) {
                        userId = "";
                    } else {
                        userId = "";
                    }
                    solveV9RequestBean = new SolveV9RequestBean(str112, str113, str110, "standard", str114, questionText, null, pictureKey, null, null, requestDisplayModelId4, registrationID4, null, userId, null, str110, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str111, 742208, null);
                    solvedProblem5 = this.$problem;
                    if (solvedProblem5 != null) {
                        solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                    }
                    main = Dispatchers.getMain();
                    anonymousClass2 = new AnonymousClass2(this.this$0, this.$imagePath, this.$problem, solveV9RequestBean, this.$fromAnswerId, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                SolvedProblemDao solvedProblemDao2 = this.this$0.solvedProblemDao;
                String str115 = this.$questionId;
                this.L$0 = solveLanguage;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                byQuestionId = solvedProblemDao2.getByQuestionId(str115, this);
                if (byQuestionId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvedProblem6 = (SolvedProblem) byQuestionId;
                if (solvedProblem6 != null) {
                    questionRenderProtocol = solvedProblem6.getQuestionRenderProtocol();
                } else {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                }
                String str116 = solveLanguage;
                String str117 = questionRenderProtocol;
                String str118 = this.$questionId;
                String str119 = this.$answerId;
                if (CacheUtil.INSTANCE.isPlusUser()) {
                    str = "unlimited";
                } else {
                    str = "ad";
                }
                String str1110 = str;
                solvedProblem3 = this.$problem;
                if (solvedProblem3 != null) {
                    questionText = solvedProblem3.getQuestionText();
                } else {
                    questionText = null;
                }
                solvedProblem4 = this.$problem;
                if (solvedProblem4 != null) {
                    pictureKey = solvedProblem4.getPictureKey();
                } else {
                    pictureKey = null;
                }
                String requestDisplayModelId5 = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$modelId);
                String registrationID5 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                userInfo = UserManager.INSTANCE.getUserInfo();
                if (userInfo != null) {
                    userId = "";
                } else {
                    userId = "";
                }
                solveV9RequestBean = new SolveV9RequestBean(str118, str119, str116, "standard", str1110, questionText, null, pictureKey, null, null, requestDisplayModelId5, registrationID5, null, userId, null, str116, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str117, 742208, null);
                solvedProblem5 = this.$problem;
                if (solvedProblem5 != null) {
                    solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                }
                main = Dispatchers.getMain();
                anonymousClass2 = new AnonymousClass2(this.this$0, this.$imagePath, this.$problem, solveV9RequestBean, this.$fromAnswerId, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "重解网络请求失败: " + e.getMessage());
                AppResolveDetailViewModelV3.p(this.this$0, this.$questionId, e, null, 4, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$uploadStayTime$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$uploadStayTime$1", f = "AppResolveDetailViewModelV3.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $finalAnswerStayTime;
        final /* synthetic */ long $stayTime;
        int label;
        final /* synthetic */ AppResolveDetailViewModelV3 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, long j2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stayTime = j;
            this.this$0 = appResolveDetailViewModelV3;
            this.$finalAnswerStayTime = j2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$stayTime, this.this$0, this.$finalAnswerStayTime, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Pair pair = TuplesKt.to("stay_time", Boxing.boxLong(this.$stayTime));
                String str = this.this$0.cachedQuestionCategory;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                Pair pair2 = TuplesKt.to("questionCategory", str);
                String str3 = this.this$0.cachedRealSubject;
                if (str3 != null) {
                    str2 = str3;
                }
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.page_answer_stay_time, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("realSubject", str2), TuplesKt.to("finalAnswerStayTime", Boxing.boxLong(this.$finalAnswerStayTime))}));
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "上报停留时间: stayTime=" + this.$stayTime + ", finalAnswerStayTime=" + this.$finalAnswerStayTime);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "上报停留时间失败: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AppResolveDetailViewModelV3() {
        AppDatabase database = AppDatabase.INSTANCE.getDatabase();
        this.database = database;
        SolvedProblemDao solvedProblemDao = database.solvedProblemDao();
        this.solvedProblemDao = solvedProblemDao;
        AnswerAttemptDao answerAttemptDao = database.answerAttemptDao();
        this.answerAttemptDao = answerAttemptDao;
        this.solvedProblemRepository = new SolveyRepository(solvedProblemDao);
        this.answerAttemptRepository = new AnswerAttemptRepository(answerAttemptDao);
        this.answerEventFlowMap = new LinkedHashMap();
        this.thinkingContentMap = new LinkedHashMap();
        this.thinkingTimeMap = new LinkedHashMap();
        this.questionSingleMap = new LinkedHashMap();
        this.questionMultipleMap = new LinkedHashMap();
        this.graphMarkdownMap = new LinkedHashMap();
        this.graphDataMap = new LinkedHashMap();
        this.markdownContentMap = new LinkedHashMap();
        this.solvingDataMap = new ConcurrentHashMap<>();
        this.answerStartTimeMap = new LinkedHashMap();
        this.isUploadFirstTokenMap = new LinkedHashMap();
        this.isUploadLastTokenMap = new LinkedHashMap();
    }

    public static /* synthetic */ RequestBody i(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, SolveV9RequestBean solveV9RequestBean, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return appResolveDetailViewModelV3.h(str, solveV9RequestBean, str2);
    }

    public static /* synthetic */ RequestBody k(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, SolveV9RequestBean solveV9RequestBean, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return appResolveDetailViewModelV3.j(str, solveV9RequestBean, str2);
    }

    public static /* synthetic */ void p(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, Throwable th, SolveDetailV9Event.ErrorEvent.ErrorType errorType, int i, Object obj) {
        if ((i & 4) != 0) {
            errorType = SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR;
        }
        appResolveDetailViewModelV3.o(str, th, errorType);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final SolveDetailV9Event A(String content, String contentType, String contentSectionType, boolean isGraph) throws NoWhenBranchMatchedException {
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        RawGraphData rawGraphData = null;
        if (content == null || content.length() == 0) {
            return null;
        }
        if (Intrinsics.areEqual(contentType, "json") || V9EventType.ContentSectionType.INSTANCE.isJson(contentSectionType)) {
            try {
                Map<String, ? extends Object> map = (Map) GsonUtils.fromJson(content, Map.class);
                int i = WhenMappings.$EnumSwitchMapping$0[D(map).ordinal()];
                if (i == 1) {
                    return new SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent((V9SolvingData) GsonUtils.fromJson(content, V9SolvingData.class));
                }
                if (i == 2) {
                    Object obj = map.get("question_single");
                    V9QuestionSingle v9QuestionSingle = (V9QuestionSingle) GsonUtils.fromJson(GsonUtils.toJson(obj instanceof Map ? (Map) obj : null), V9QuestionSingle.class);
                    Intrinsics.checkNotNull(v9QuestionSingle);
                    return new SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent(v9QuestionSingle);
                }
                if (i == 3) {
                    Object obj2 = map.get("question_multiple");
                    V9QuestionMultiple v9QuestionMultiple = (V9QuestionMultiple) GsonUtils.fromJson(GsonUtils.toJson(obj2 instanceof Map ? (Map) obj2 : null), V9QuestionMultiple.class);
                    Intrinsics.checkNotNull(v9QuestionMultiple);
                    return new SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent(v9QuestionMultiple);
                }
                if (i == 4) {
                    return new SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent(content);
                }
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "未知Solving事件格式: content=" + content);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解析Solving事件失败: " + content + ", error: " + e.getMessage());
            }
        }
        if (!Intrinsics.areEqual(contentType, "markdown") && !V9EventType.ContentSectionType.INSTANCE.isMarkdown(contentSectionType)) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "未知contentType: " + contentType + ", contentSectionType: " + contentSectionType + ", content=" + content);
            return null;
        }
        Regex regex = new Regex("<graph>(.*?)</graph>");
        MatchResult matchResultFind$default = Regex.find$default(regex, content, 0, 2, (Object) null);
        if (matchResultFind$default == null && !isGraph) {
            return new SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent(content);
        }
        String value = (matchResultFind$default == null || (groups = matchResultFind$default.getGroups()) == null || (matchGroup = groups.get(1)) == null) ? null : matchGroup.getValue();
        String string = StringsKt.trim(regex.replace(content, "")).toString();
        if (value != null) {
            try {
                rawGraphData = (RawGraphData) GsonUtils.fromJson(value, RawGraphData.class);
            } catch (Exception e2) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解析graph数据失败: " + value + ", error: " + e2.getMessage());
            }
        }
        return new SolveDetailV9Event.SolvingEvent.SolvingGraphEvent(string, rawGraphData);
    }

    public final SolveDetailV9Event B(String content) {
        String thinking;
        String thinkingTime;
        if (content == null || content.length() == 0) {
            return null;
        }
        try {
            List<V9ThinkingComponent> components = ((V9ThinkingComponentsData) GsonUtils.fromJson(content, V9ThinkingComponentsData.class)).getComponents();
            V9ThinkingComponent v9ThinkingComponent = components != null ? (V9ThinkingComponent) CollectionsKt.firstOrNull(components) : null;
            if (v9ThinkingComponent == null || !Intrinsics.areEqual(v9ThinkingComponent.getComponentType(), V9EventType.ComponentType.QUESTION_THINKING)) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "Thinking事件格式异常: componentType=" + (v9ThinkingComponent != null ? v9ThinkingComponent.getComponentType() : null));
                return null;
            }
            V9ThinkingComponentData data = v9ThinkingComponent.getData();
            if (data == null || (thinking = data.getContent()) == null) {
                V9ThinkingComponentData data2 = v9ThinkingComponent.getData();
                thinking = data2 != null ? data2.getThinking() : null;
                if (thinking == null) {
                    thinking = "";
                }
            }
            String str = thinking;
            V9ThinkingComponentData data3 = v9ThinkingComponent.getData();
            Integer intOrNull = (data3 == null || (thinkingTime = data3.getThinkingTime()) == null) ? null : StringsKt.toIntOrNull(thinkingTime);
            String componentId = v9ThinkingComponent.getComponentId();
            V9ThinkingComponentData data4 = v9ThinkingComponent.getData();
            String thinking2 = data4 != null ? data4.getThinking() : null;
            V9ThinkingComponentData data5 = v9ThinkingComponent.getData();
            return new SolveDetailV9Event.ThinkingEvent(str, componentId, thinking2, data5 != null ? data5.getStatus() : null, intOrNull);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解析Thinking事件失败: " + content + ", error: " + e.getMessage());
            return null;
        }
    }

    public final Object C(String str, String str2, SolveDetailV9Event solveDetailV9Event, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AppResolveDetailViewModelV3$persistEvent$2(solveDetailV9Event, this, str, str2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final SolvingJsonPayloadRoute D(Map<String, ? extends Object> jsonObject) {
        CompatRenderWhitelist compatRenderWhitelist = CompatRenderWhitelist.INSTANCE;
        if (m(jsonObject, compatRenderWhitelist.getSolvingDataJsonKeys())) {
            return SolvingJsonPayloadRoute.SOLVING_DATA;
        }
        if (jsonObject != null && jsonObject.containsKey("question_single")) {
            return SolvingJsonPayloadRoute.QUESTION_SINGLE;
        }
        if (jsonObject == null || !jsonObject.containsKey("question_multiple")) {
            return m(jsonObject, compatRenderWhitelist.getChartComponentJsonKeySet()) ? SolvingJsonPayloadRoute.CHART : SolvingJsonPayloadRoute.UNKNOWN;
        }
        return SolvingJsonPayloadRoute.QUESTION_MULTIPLE;
    }

    public final Object E(String str, String str2, int i, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2(this, str2, i, str, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(String str, Function1<? super SolvedProblem, Unit> function1, Continuation<? super Unit> continuation) {
        AppResolveDetailViewModelV3$updateSolvedProblem$1 appResolveDetailViewModelV3$updateSolvedProblem$1;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
        if (continuation instanceof AppResolveDetailViewModelV3$updateSolvedProblem$1) {
            appResolveDetailViewModelV3$updateSolvedProblem$1 = (AppResolveDetailViewModelV3$updateSolvedProblem$1) continuation;
            int i = appResolveDetailViewModelV3$updateSolvedProblem$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                appResolveDetailViewModelV3$updateSolvedProblem$1.label = i - Integer.MIN_VALUE;
            } else {
                appResolveDetailViewModelV3$updateSolvedProblem$1 = new AppResolveDetailViewModelV3$updateSolvedProblem$1(this, continuation);
            }
        } else {
            appResolveDetailViewModelV3$updateSolvedProblem$1 = new AppResolveDetailViewModelV3$updateSolvedProblem$1(this, continuation);
        }
        Object byQuestionId = appResolveDetailViewModelV3$updateSolvedProblem$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = appResolveDetailViewModelV3$updateSolvedProblem$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                function1 = (Function1) appResolveDetailViewModelV3$updateSolvedProblem$1.L$1;
                appResolveDetailViewModelV3 = (AppResolveDetailViewModelV3) appResolveDetailViewModelV3$updateSolvedProblem$1.L$0;
                ResultKt.throwOnFailure(byQuestionId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(byQuestionId);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(byQuestionId);
        SolveyRepository solveyRepository = this.solvedProblemRepository;
        appResolveDetailViewModelV3$updateSolvedProblem$1.L$0 = this;
        appResolveDetailViewModelV3$updateSolvedProblem$1.L$1 = function1;
        appResolveDetailViewModelV3$updateSolvedProblem$1.label = 1;
        byQuestionId = solveyRepository.getByQuestionId(str, appResolveDetailViewModelV3$updateSolvedProblem$1);
        if (byQuestionId == coroutine_suspended) {
            return coroutine_suspended;
        }
        appResolveDetailViewModelV3 = this;
        SolvedProblem solvedProblem = (SolvedProblem) byQuestionId;
        if (solvedProblem == null) {
            return Unit.INSTANCE;
        }
        function1.invoke(solvedProblem);
        SolveyRepository solveyRepository2 = appResolveDetailViewModelV3.solvedProblemRepository;
        appResolveDetailViewModelV3$updateSolvedProblem$1.L$0 = null;
        appResolveDetailViewModelV3$updateSolvedProblem$1.L$1 = null;
        appResolveDetailViewModelV3$updateSolvedProblem$1.label = 2;
        if (solveyRepository2.save(solvedProblem, appResolveDetailViewModelV3$updateSolvedProblem$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final void G(String answerId, int answerPosition) {
        Long answerStartTime = getAnswerStartTime(answerId);
        if (answerStartTime != null) {
            long jLongValue = answerStartTime.longValue();
            Boolean bool = this.isUploadFirstTokenMap.get(answerId);
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                return;
            }
            this.isUploadFirstTokenMap.put(answerId, bool2);
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.solve_time_net_first_token, MapsKt.mapOf(new Pair[]{TuplesKt.to("use_time", Long.valueOf(jCurrentTimeMillis)), TuplesKt.to("answerPosition", Integer.valueOf(answerPosition)), TuplesKt.to("answerId", answerId)}));
            firebaseLogger.logEvent(FirebaseEvent.solve_time_first_token, MapsKt.mapOf(new Pair[]{TuplesKt.to("use_time", Long.valueOf(jCurrentTimeMillis)), TuplesKt.to("answerPosition", Integer.valueOf(answerPosition)), TuplesKt.to("answerId", answerId)}));
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "上报 solve_time_net_first_token 和 solve_time_first_token: answerId=" + answerId + ", use_time=" + jCurrentTimeMillis + ", answerPosition=" + answerPosition);
        }
    }

    public final Object H(String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AppResolveDetailViewModelV3$uploadLastToken$2(this, str, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void I(String questionId, String answerId, SolveDetailV9Event.QuestionTypeEvent event, int picCount) {
        if (this.fromScan) {
            try {
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                firebaseLogger.logEvent("Photograph_Picpro");
                firebaseLogger.logEvent("Question_FigureProblem");
                String questionCategory = event.getQuestionCategory();
                String str = "";
                if (questionCategory == null) {
                    questionCategory = "";
                }
                Pair pair = TuplesKt.to("questionCategory", questionCategory);
                String realSubject = event.getRealSubject();
                if (realSubject != null) {
                    str = realSubject;
                }
                firebaseLogger.logEvent("Solve_Success", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("realSubject", str), TuplesKt.to("picCount", String.valueOf(picCount)), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("answerId", answerId)}));
                firebaseLogger.logEvent(FirebaseEvent.Purchase_TryToPurchase, MapsKt.mapOf(new Pair[]{TuplesKt.to("trigger", "Photograph"), TuplesKt.to("PurchaseStatus", InitializationStatus.SUCCESS)}));
                SNAnalytics.INSTANCE.increaseSolveySuccessCount();
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "上报 OCR 扫描成功日志: questionId=" + questionId + ", picCount=" + picCount);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "上报 OCR 成功日志失败: " + e.getMessage());
            }
        }
    }

    public final void b(StringBuilder experimental, String tag) {
        String string = experimental.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List listSplit$default = StringsKt.split$default(string, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (CollectionsKt.toSet(arrayList2).contains(tag)) {
            return;
        }
        if (experimental.length() > 0) {
            experimental.append(",");
        }
        experimental.append(tag);
    }

    public final void c(MultipartBody.Builder multipartBuilder) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        multipartBuilder.addFormDataPart("requestTime", String.valueOf(jCurrentTimeMillis));
        multipartBuilder.addFormDataPart("solvelyTime", String.valueOf(jCurrentTimeMillis / ((long) 1000)));
        multipartBuilder.addFormDataPart("platform", "android");
        multipartBuilder.addFormDataPart("userGroupLabel", V9HeaderInterceptorKt.USER_GROUP_LABEL);
        multipartBuilder.addFormDataPart("installationTimestamp", CacheUtil.INSTANCE.getFirstInstallTime());
    }

    public final void cleanup() {
        Call call = this.currentCall;
        if (call != null) {
            call.cancel();
        }
        this.currentCall = null;
        this.currentQuestionId = null;
        this.currentAnswerId = null;
        this.answerEventFlowMap.clear();
        this.answerStartTimeMap.clear();
        this.isUploadFirstTokenMap.clear();
        this.isUploadLastTokenMap.clear();
        l();
        this.thinkingTimeMap.clear();
        this.isInThinkingPhase = false;
        this.currentIsGraph = false;
        this.fromScan = false;
        this.isMultipleMode = null;
        this.cachedQuestionCategory = null;
        this.cachedRealSubject = null;
        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "清理 ViewModel 数据和请求");
    }

    public final void clearAnswerEventFlow(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        this.answerEventFlowMap.remove(answerId);
        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "清理 answerId 的事件流: " + answerId);
    }

    public final void d(JSONObject json) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        json.put("requestTime", String.valueOf(jCurrentTimeMillis));
        json.put("solvelyTime", String.valueOf(jCurrentTimeMillis / ((long) 1000)));
        json.put("platform", "android");
        json.put("userGroupLabel", V9HeaderInterceptorKt.USER_GROUP_LABEL);
        json.put("installationTimestamp", CacheUtil.INSTANCE.getFirstInstallTime());
    }

    public final void e(StringBuilder experimental, SolveV9RequestBean requestBean) {
        if (MoreAIType.INSTANCE.isMultiModel(requestBean.getDisplayModelId())) {
            b(experimental, FirebaseEvent.TEST_MultiModel_NoAuto_New);
        }
    }

    public final void f(Request.Builder requestBuilder, SolveV9RequestBean requestBean) {
        if (t(requestBean) && !StringsKt.isBlank(requestBean.getAnswerLanguage())) {
            requestBuilder.addHeader("x-solvely-answer-language", requestBean.getAnswerLanguage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:62:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0128 A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x003c, blocks: (B:14:0x0037, B:63:0x0120, B:65:0x0128, B:55:0x00d3, B:57:0x00e1, B:60:0x00e9), top: B:70:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, String str2, Continuation<? super Unit> continuation) {
        AppResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1 appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
        AnswerAttemptEntity answerAttemptEntity;
        VisualAnnotationAutoTriggerTracker visualAnnotationAutoTriggerTracker;
        IUserInfoProvider userInfo;
        String userId;
        if (continuation instanceof AppResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1) {
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1 = (AppResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1) continuation;
            int i = appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.label = i - Integer.MIN_VALUE;
            } else {
                appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1 = new AppResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1(this, continuation);
            }
        } else {
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1 = new AppResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1(this, continuation);
        }
        Object byQuestionId = appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    str2 = (String) appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$2;
                    str = (String) appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$1;
                    appResolveDetailViewModelV3 = (AppResolveDetailViewModelV3) appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$0;
                    ResultKt.throwOnFailure(byQuestionId);
                } else if (i2 == 2) {
                    str = (String) appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$1;
                    str2 = (String) appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$0;
                    ResultKt.throwOnFailure(byQuestionId);
                    answerAttemptEntity = (AnswerAttemptEntity) byQuestionId;
                    if (answerAttemptEntity == null) {
                        return Unit.INSTANCE;
                    }
                    if (!answerAttemptEntity.getHasHighlightAnnotation()) {
                        return Unit.INSTANCE;
                    }
                    if (CommonGenerationState.INSTANCE.fromRaw(answerAttemptEntity.getVisualAnnotationsStatus()) != CommonGenerationState.NOT_STARTED) {
                        return Unit.INSTANCE;
                    }
                    visualAnnotationAutoTriggerTracker = VisualAnnotationAutoTriggerTracker.INSTANCE;
                    if (visualAnnotationAutoTriggerTracker.isAutoTriggered(str)) {
                        return Unit.INSTANCE;
                    }
                    visualAnnotationAutoTriggerTracker.mark(str);
                    ApiService apiService = ApiServiceKt.getApiService();
                    userInfo = UserManager.INSTANCE.getUserInfo();
                    if (userInfo != null || (userId = userInfo.getUserId()) == null) {
                        userId = "";
                    }
                    Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to("deviceId", userId), TuplesKt.to("clickTime", Boxing.boxLong(System.currentTimeMillis())), TuplesKt.to("answerId", str), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str2)}));
                    appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$0 = str2;
                    appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$1 = str;
                    appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.label = 3;
                    byQuestionId = apiService.visualAnnotationGenerator(mapAddCommonParts, appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1);
                    if (byQuestionId == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$1;
                    str2 = (String) appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$0;
                    ResultKt.throwOnFailure(byQuestionId);
                }
                if (!((ApiResponse) byQuestionId).isSucces()) {
                    VisualAnnotationAnalytics.INSTANCE.logGenerateResult(str2, str, VisualAnnotationAnalytics.RESULT_FAIL, VisualAnnotationAnalytics.SOURCE_AUTO);
                    VisualAnnotationAutoTriggerTracker.INSTANCE.markAsUserTriggered(str);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(byQuestionId);
            SolvedProblemDao solvedProblemDao = this.solvedProblemDao;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$0 = this;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$1 = str;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$2 = str2;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.label = 1;
            byQuestionId = solvedProblemDao.getByQuestionId(str, appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            appResolveDetailViewModelV3 = this;
            SolvedProblem solvedProblem = (SolvedProblem) byQuestionId;
            if (solvedProblem == null) {
                return Unit.INSTANCE;
            }
            if (!HighlightAnnotationRouteConfig.INSTANCE.shouldEnable(solvedProblem.getQuestionRenderProtocol())) {
                return Unit.INSTANCE;
            }
            AnswerAttemptDao answerAttemptDao = appResolveDetailViewModelV3.answerAttemptDao;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$0 = str;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$1 = str2;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$2 = null;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.label = 2;
            byQuestionId = answerAttemptDao.getByAnswerId(str2, appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str3 = str2;
            str2 = str;
            str = str3;
            answerAttemptEntity = (AnswerAttemptEntity) byQuestionId;
            if (answerAttemptEntity == null) {
                return Unit.INSTANCE;
            }
            if (!answerAttemptEntity.getHasHighlightAnnotation()) {
                return Unit.INSTANCE;
            }
            if (CommonGenerationState.INSTANCE.fromRaw(answerAttemptEntity.getVisualAnnotationsStatus()) != CommonGenerationState.NOT_STARTED) {
                return Unit.INSTANCE;
            }
            visualAnnotationAutoTriggerTracker = VisualAnnotationAutoTriggerTracker.INSTANCE;
            if (visualAnnotationAutoTriggerTracker.isAutoTriggered(str)) {
                return Unit.INSTANCE;
            }
            visualAnnotationAutoTriggerTracker.mark(str);
            ApiService apiService2 = ApiServiceKt.getApiService();
            userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo != null) {
                userId = "";
            } else {
                userId = "";
            }
            Map<String, Object> mapAddCommonParts2 = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to("deviceId", userId), TuplesKt.to("clickTime", Boxing.boxLong(System.currentTimeMillis())), TuplesKt.to("answerId", str), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str2)}));
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$0 = str2;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.L$1 = str;
            appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1.label = 3;
            byQuestionId = apiService2.visualAnnotationGenerator(mapAddCommonParts2, appResolveDetailViewModelV3$autoTriggerHighlightAnnotationIfNeeded$1);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (!((ApiResponse) byQuestionId).isSucces()) {
                VisualAnnotationAnalytics.INSTANCE.logGenerateResult(str2, str, VisualAnnotationAnalytics.RESULT_FAIL, VisualAnnotationAnalytics.SOURCE_AUTO);
                VisualAnnotationAutoTriggerTracker.INSTANCE.markAsUserTriggered(str);
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            VisualAnnotationAnalytics.INSTANCE.logGenerateResult(str2, str, VisualAnnotationAnalytics.RESULT_FAIL, VisualAnnotationAnalytics.SOURCE_AUTO);
            VisualAnnotationAutoTriggerTracker.INSTANCE.markAsUserTriggered(str);
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "自动触发高亮引用失败: answerId=" + str + ", error=" + e.getMessage());
        }
    }

    @Nullable
    public final Long getAnswerStartTime(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        return this.answerStartTimeMap.get(answerId);
    }

    @Nullable
    public final Boolean getIsMultipleMode() {
        return this.isMultipleMode;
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
                if (TextUtils.isEmpty(ocrLanguage) || languageUtil.isLanguageSupported(ocrLanguage)) {
                    return language;
                }
                return ocrLanguage == null ? language : ocrLanguage;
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
    public final String getThinkingContent(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        StringBuilder sb = this.thinkingContentMap.get(answerId);
        if (sb == null) {
            return "";
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public final Integer getThinkingTime(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        return this.thinkingTimeMap.get(answerId);
    }

    public final RequestBody h(String questionText, SolveV9RequestBean requestBean, String fromAnswerId) throws JSONException {
        String strR = r(requestBean);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, requestBean.getQuestionId());
        jSONObject.put("answerId", requestBean.getAnswerId());
        jSONObject.put("answerLanguage", requestBean.getAnswerLanguage());
        jSONObject.put("answerStyle", requestBean.getAnswerStyle());
        jSONObject.put("solveModel", requestBean.getSolveModel());
        jSONObject.put("experimental", strR);
        if (fromAnswerId != null) {
            jSONObject.put("fromAnswerId", fromAnswerId);
        }
        jSONObject.put("questionText", questionText);
        Object instructions = requestBean.getInstructions();
        if (instructions != null) {
            jSONObject.put("instructions", instructions);
        }
        Object pictureKey = requestBean.getPictureKey();
        if (pictureKey != null) {
            jSONObject.put("pictureKey", pictureKey);
        }
        Object objIsResumingQuestion = requestBean.isResumingQuestion();
        if (objIsResumingQuestion != null) {
            jSONObject.put("isResumingQuestion", objIsResumingQuestion);
        }
        Object displayModelId = requestBean.getDisplayModelId();
        if (displayModelId != null) {
            jSONObject.put("displayModelId", displayModelId);
        }
        Object pushToken = requestBean.getPushToken();
        if (pushToken != null) {
            jSONObject.put("pushToken", pushToken);
        }
        Object adid = requestBean.getAdid();
        if (adid != null) {
            jSONObject.put("adid", adid);
        }
        Object deviceId = requestBean.getDeviceId();
        if (deviceId != null) {
            jSONObject.put("deviceId", deviceId);
        }
        jSONObject.put("curLanguage", requestBean.getCurLanguage());
        jSONObject.put("language", requestBean.getLanguage());
        jSONObject.put("system", requestBean.getSystem());
        jSONObject.put(FlashcardsHeaders.APP_VERSION, requestBean.getAppVersion());
        Object systemLanguage = requestBean.getSystemLanguage();
        if (systemLanguage != null) {
            jSONObject.put("systemLanguage", systemLanguage);
        }
        List<String> multiPictureKey = requestBean.getMultiPictureKey();
        if (multiPictureKey != null && !multiPictureKey.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = multiPictureKey.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("multiPictureKey", jSONArray);
        }
        if (t(requestBean)) {
            d(jSONObject);
        }
        RequestBody.Companion companion = RequestBody.Companion;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.create(string, MediaType.Companion.parse("application/json; charset=utf-8"));
    }

    /* JADX INFO: renamed from: isFromScan, reason: from getter */
    public final boolean getFromScan() {
        return this.fromScan;
    }

    public final RequestBody j(String imagePath, SolveV9RequestBean requestBean, String fromAnswerId) {
        File file = new File(imagePath);
        MultipartBody.Builder builderAddPart = new MultipartBody.Builder((String) null, 1, (DefaultConstructorMarker) null).setType(MultipartBody.FORM).addPart(MultipartBody.Part.Companion.createFormData("files[]", file.getName(), RequestBody.Companion.create(file, MediaType.Companion.parse("image/*"))));
        String strR = r(requestBean);
        builderAddPart.addFormDataPart(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, requestBean.getQuestionId());
        builderAddPart.addFormDataPart("answerId", requestBean.getAnswerId());
        builderAddPart.addFormDataPart("answerLanguage", requestBean.getAnswerLanguage());
        builderAddPart.addFormDataPart("answerStyle", requestBean.getAnswerStyle());
        builderAddPart.addFormDataPart("solveModel", requestBean.getSolveModel());
        builderAddPart.addFormDataPart("experimental", strR);
        if (fromAnswerId != null) {
            builderAddPart.addFormDataPart("fromAnswerId", fromAnswerId);
        }
        String questionText = requestBean.getQuestionText();
        if (questionText != null) {
            builderAddPart.addFormDataPart("questionText", questionText);
        }
        String instructions = requestBean.getInstructions();
        if (instructions != null) {
            builderAddPart.addFormDataPart("instructions", instructions);
        }
        String pictureKey = requestBean.getPictureKey();
        if (pictureKey != null) {
            builderAddPart.addFormDataPart("pictureKey", pictureKey);
        }
        String strIsResumingQuestion = requestBean.isResumingQuestion();
        if (strIsResumingQuestion != null) {
            builderAddPart.addFormDataPart("isResumingQuestion", strIsResumingQuestion);
        }
        String displayModelId = requestBean.getDisplayModelId();
        if (displayModelId != null) {
            builderAddPart.addFormDataPart("displayModelId", displayModelId);
        }
        String pushToken = requestBean.getPushToken();
        if (pushToken != null) {
            builderAddPart.addFormDataPart("pushToken", pushToken);
        }
        String adid = requestBean.getAdid();
        if (adid != null) {
            builderAddPart.addFormDataPart("adid", adid);
        }
        String deviceId = requestBean.getDeviceId();
        if (deviceId != null) {
            builderAddPart.addFormDataPart("deviceId", deviceId);
        }
        builderAddPart.addFormDataPart("curLanguage", requestBean.getCurLanguage());
        builderAddPart.addFormDataPart("language", requestBean.getLanguage());
        builderAddPart.addFormDataPart("system", requestBean.getSystem());
        builderAddPart.addFormDataPart(FlashcardsHeaders.APP_VERSION, requestBean.getAppVersion());
        String systemLanguage = requestBean.getSystemLanguage();
        if (systemLanguage != null) {
            builderAddPart.addFormDataPart("systemLanguage", systemLanguage);
        }
        List<String> multiPictureKey = requestBean.getMultiPictureKey();
        if (multiPictureKey != null && !multiPictureKey.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = multiPictureKey.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            builderAddPart.addFormDataPart("multiPictureKey", string);
        }
        if (t(requestBean)) {
            c(builderAddPart);
        }
        return builderAddPart.build();
    }

    public final void l() {
        this.thinkingContentMap.clear();
        this.questionSingleMap.clear();
        this.questionMultipleMap.clear();
        this.graphMarkdownMap.clear();
        this.graphDataMap.clear();
        this.markdownContentMap.clear();
        this.solvingDataMap.clear();
    }

    public final boolean m(Map<String, ? extends Object> jsonObject, Set<String> keys) {
        Set<String> setKeySet;
        if (jsonObject == null || (setKeySet = jsonObject.keySet()) == null) {
            return false;
        }
        Set<String> set = setKeySet;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (keys.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, String str2, SolveDetailV9Event solveDetailV9Event, Continuation<? super Unit> continuation) {
        AppResolveDetailViewModelV3$dispatchEvent$1 appResolveDetailViewModelV3$dispatchEvent$1;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
        V9SolvingData solvingData;
        if (continuation instanceof AppResolveDetailViewModelV3$dispatchEvent$1) {
            appResolveDetailViewModelV3$dispatchEvent$1 = (AppResolveDetailViewModelV3$dispatchEvent$1) continuation;
            int i = appResolveDetailViewModelV3$dispatchEvent$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                appResolveDetailViewModelV3$dispatchEvent$1.label = i - Integer.MIN_VALUE;
            } else {
                appResolveDetailViewModelV3$dispatchEvent$1 = new AppResolveDetailViewModelV3$dispatchEvent$1(this, continuation);
            }
        } else {
            appResolveDetailViewModelV3$dispatchEvent$1 = new AppResolveDetailViewModelV3$dispatchEvent$1(this, continuation);
        }
        Object obj = appResolveDetailViewModelV3$dispatchEvent$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = appResolveDetailViewModelV3$dispatchEvent$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                solveDetailV9Event = (SolveDetailV9Event) appResolveDetailViewModelV3$dispatchEvent$1.L$3;
                str2 = (String) appResolveDetailViewModelV3$dispatchEvent$1.L$2;
                str = (String) appResolveDetailViewModelV3$dispatchEvent$1.L$1;
                appResolveDetailViewModelV3 = (AppResolveDetailViewModelV3) appResolveDetailViewModelV3$dispatchEvent$1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        appResolveDetailViewModelV3$dispatchEvent$1.L$0 = this;
        appResolveDetailViewModelV3$dispatchEvent$1.L$1 = str;
        appResolveDetailViewModelV3$dispatchEvent$1.L$2 = str2;
        appResolveDetailViewModelV3$dispatchEvent$1.L$3 = solveDetailV9Event;
        appResolveDetailViewModelV3$dispatchEvent$1.label = 1;
        if (C(str, str2, solveDetailV9Event, appResolveDetailViewModelV3$dispatchEvent$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        appResolveDetailViewModelV3 = this;
        if (solveDetailV9Event instanceof SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent) {
            SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent solvingCompleteEvent = (SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent) solveDetailV9Event;
            if (solvingCompleteEvent.getSolvingData() != null) {
                solvingData = appResolveDetailViewModelV3.solvingDataMap.get(str2);
                if (solvingData == null) {
                    solvingData = solvingCompleteEvent.getSolvingData();
                }
            } else {
                solvingData = null;
            }
            solveDetailV9Event = solvingCompleteEvent.copy(solvingData);
        }
        MutableSharedFlow<QuestionEvent> mutableSharedFlowS = appResolveDetailViewModelV3.s(str2);
        QuestionEvent questionEvent = new QuestionEvent(str, str2, solveDetailV9Event);
        appResolveDetailViewModelV3$dispatchEvent$1.L$0 = null;
        appResolveDetailViewModelV3$dispatchEvent$1.L$1 = null;
        appResolveDetailViewModelV3$dispatchEvent$1.L$2 = null;
        appResolveDetailViewModelV3$dispatchEvent$1.L$3 = null;
        appResolveDetailViewModelV3$dispatchEvent$1.label = 2;
        if (mutableSharedFlowS.emit(questionEvent, appResolveDetailViewModelV3$dispatchEvent$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final void o(String questionId, Throwable throwable, SolveDetailV9Event.ErrorEvent.ErrorType errorType) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AppResolveDetailViewModelV3$emitErrorEvent$1(this, questionId, throwable, errorType, null), 3, (Object) null);
    }

    @NotNull
    public final Flow<SolveDetailV9Event> observeAnswerEvents(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        final MutableSharedFlow<QuestionEvent> mutableSharedFlowS = s(answerId);
        return new Flow<SolveDetailV9Event>() { // from class: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$observeAnswerEvents$$inlined$map$1

            /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$observeAnswerEvents$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3\n*L\n1#1,49:1\n50#2:50\n195#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$observeAnswerEvents$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$observeAnswerEvents$$inlined$map$1$2", f = "AppResolveDetailViewModelV3.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.a;
                        SolveDetailV9Event event = ((AppResolveDetailViewModelV3.QuestionEvent) obj).getEvent();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(event, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlowS.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final String q(String rawTags, String renderProtocol) {
        return RenderProtocol.INSTANCE.buildExperimentalTags(renderProtocol, rawTags);
    }

    public final String r(SolveV9RequestBean requestBean) {
        StringBuilder sb = new StringBuilder();
        sb.append(HighlightAnnotationRouteConfig.INSTANCE.filterExperimentalTags(q(ABTest.INSTANCE.getABTestParams(), requestBean.getRenderProtocol()), requestBean.getRenderProtocol()));
        e(sb, requestBean);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void reAnswerForMoreAI(@NotNull String questionId, @NotNull String answerId, @NotNull String fromAnswerId, @NotNull String modelId, @Nullable String imagePath, @Nullable SolvedProblem problem, @Nullable String solveLanguage) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(solveLanguage, problem, this, questionId, answerId, modelId, imagePath, fromAnswerId, null), 2, (Object) null);
    }

    public final MutableSharedFlow<QuestionEvent> s(String answerId) {
        Map<String, MutableSharedFlow<QuestionEvent>> map = this.answerEventFlowMap;
        MutableSharedFlow<QuestionEvent> MutableSharedFlow = map.get(answerId);
        if (MutableSharedFlow == null) {
            MutableSharedFlow = SharedFlowKt.MutableSharedFlow(Integer.MAX_VALUE, Integer.MAX_VALUE, BufferOverflow.SUSPEND);
            map.put(answerId, MutableSharedFlow);
        }
        return MutableSharedFlow;
    }

    public final void saveThinkingTime(@NotNull String answerId, int thinkingTime) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        this.thinkingTimeMap.put(answerId, Integer.valueOf(thinkingTime));
        LogUtils.INSTANCE.debugInfo(LogExtKt.TAG, "保存thinking时间: answerId=" + answerId + ", time=" + thinkingTime + "秒");
    }

    public final void setFromScan(boolean fromScan) {
        this.fromScan = fromScan;
        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "设置 fromScan: " + fromScan);
    }

    public final void setIsMultipleMode(boolean isMultipleMode) {
        this.isMultipleMode = Boolean.valueOf(isMultipleMode);
        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "设置 isMultipleMode: " + isMultipleMode);
    }

    public final void streamReSolveV9Data(@Nullable String imagePath, @Nullable String questionText, @NotNull SolveV9RequestBean requestBean, @NotNull String fromAnswerId) throws JSONException {
        RequestBody requestBodyJ;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        final String questionId = requestBean.getQuestionId();
        String answerId = requestBean.getAnswerId();
        this.currentQuestionId = questionId;
        this.currentAnswerId = answerId;
        this.isInThinkingPhase = false;
        l();
        this.answerStartTimeMap.put(answerId, Long.valueOf(System.currentTimeMillis()));
        Map<String, Boolean> map = this.isUploadFirstTokenMap;
        Boolean bool = Boolean.FALSE;
        map.put(answerId, bool);
        this.isUploadLastTokenMap.put(answerId, bool);
        String str = AppUrlConfig.INSTANCE.getBASE_API_URL() + SolveStreamHelper.SOLVE_RE_SOLVE_V9_URL;
        if (questionText != null && questionText.length() != 0) {
            requestBodyJ = h(questionText, requestBean, fromAnswerId);
        } else {
            if (imagePath == null || !new File(imagePath).exists()) {
                p(this, questionId, new IllegalArgumentException("imagePath和questionText不能同时为空"), null, 4, null);
                return;
            }
            requestBodyJ = j(imagePath, requestBean, fromAnswerId);
        }
        Request.Builder builderPost = new Request.Builder().url(str).post(requestBodyJ);
        f(builderPost, requestBean);
        Request requestBuild = builderPost.build();
        Call call = this.currentCall;
        if (call != null) {
            call.cancel();
        }
        Call callNewCall = SolveStreamHelper.INSTANCE.getV9OkHttpClient().newCall(requestBuild);
        this.currentCall = callNewCall;
        if (callNewCall != null) {
            FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3.streamReSolveV9Data.1
                public void onFailure(Call call2, IOException e) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    AppResolveDetailViewModelV3.this.o(questionId, e, SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR);
                }

                public void onResponse(Call call2, Response response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.isSuccessful()) {
                        BuildersKt.launch$default(ViewModelKt.getViewModelScope(AppResolveDetailViewModelV3.this), Dispatchers.getIO(), (CoroutineStart) null, new AppResolveDetailViewModelV3$streamReSolveV9Data$1$onResponse$1(response, AppResolveDetailViewModelV3.this, questionId, null), 2, (Object) null);
                        return;
                    }
                    AppResolveDetailViewModelV3.this.o(questionId, new IOException("Unexpected code " + response.code() + ": " + response.message()), SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR);
                }
            });
        }
    }

    public final void streamSolveV9Data(@Nullable String imagePath, @Nullable String questionText, @NotNull SolveV9RequestBean requestBean) {
        RequestBody requestBodyK;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        final String questionId = requestBean.getQuestionId();
        String answerId = requestBean.getAnswerId();
        this.currentQuestionId = questionId;
        this.currentAnswerId = answerId;
        this.isInThinkingPhase = false;
        l();
        this.answerStartTimeMap.put(answerId, Long.valueOf(System.currentTimeMillis()));
        Map<String, Boolean> map = this.isUploadFirstTokenMap;
        Boolean bool = Boolean.FALSE;
        map.put(answerId, bool);
        this.isUploadLastTokenMap.put(answerId, bool);
        String str = AppUrlConfig.INSTANCE.getBASE_API_URL() + SolveStreamHelper.SOLVE_V9_URL;
        if (questionText != null && questionText.length() != 0) {
            requestBodyK = i(this, questionText, requestBean, null, 4, null);
        } else {
            if (imagePath == null || !new File(imagePath).exists()) {
                p(this, questionId, new IllegalArgumentException("imagePath和questionText不能同时为空"), null, 4, null);
                return;
            }
            requestBodyK = k(this, imagePath, requestBean, null, 4, null);
        }
        Request.Builder builderPost = new Request.Builder().url(str).post(requestBodyK);
        f(builderPost, requestBean);
        Request requestBuild = builderPost.build();
        Call call = this.currentCall;
        if (call != null) {
            call.cancel();
        }
        Call callNewCall = SolveStreamHelper.INSTANCE.getV9OkHttpClient().newCall(requestBuild);
        this.currentCall = callNewCall;
        if (callNewCall != null) {
            FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3.streamSolveV9Data.1
                public void onFailure(Call call2, IOException e) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    AppResolveDetailViewModelV3.this.o(questionId, e, SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR);
                }

                public void onResponse(Call call2, Response response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.isSuccessful()) {
                        BuildersKt.launch$default(ViewModelKt.getViewModelScope(AppResolveDetailViewModelV3.this), Dispatchers.getIO(), (CoroutineStart) null, new AppResolveDetailViewModelV3$streamSolveV9Data$1$onResponse$1(response, AppResolveDetailViewModelV3.this, questionId, null), 2, (Object) null);
                        return;
                    }
                    AppResolveDetailViewModelV3.this.o(questionId, new IOException("Unexpected code " + response.code() + ": " + response.message()), SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR);
                }
            });
        }
    }

    public final void streamSolveV9ModelData(@Nullable String imagePath, @Nullable String questionText, @NotNull SolveV9RequestBean requestBean, @Nullable String fromAnswerId) throws JSONException {
        RequestBody requestBodyH;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        final String questionId = requestBean.getQuestionId();
        String answerId = requestBean.getAnswerId();
        this.currentQuestionId = questionId;
        this.currentAnswerId = answerId;
        this.isInThinkingPhase = false;
        StringBuilder sb = this.thinkingContentMap.get(answerId);
        if (sb != null) {
            StringsKt.clear(sb);
        }
        this.questionSingleMap.remove(answerId);
        this.questionMultipleMap.remove(answerId);
        this.graphMarkdownMap.remove(answerId);
        this.graphDataMap.remove(answerId);
        this.markdownContentMap.remove(answerId);
        this.answerStartTimeMap.put(answerId, Long.valueOf(System.currentTimeMillis()));
        Map<String, Boolean> map = this.isUploadFirstTokenMap;
        Boolean bool = Boolean.FALSE;
        map.put(answerId, bool);
        this.isUploadLastTokenMap.put(answerId, bool);
        String str = AppUrlConfig.INSTANCE.getBASE_API_URL() + SolveStreamHelper.SOLVE_MODEL_V9_URL;
        if (imagePath != null && new File(imagePath).exists()) {
            requestBodyH = j(imagePath, requestBean, fromAnswerId);
        } else {
            if (questionText == null || questionText.length() == 0) {
                p(this, questionId, new IllegalArgumentException("imagePath和questionText不能同时为空"), null, 4, null);
                return;
            }
            requestBodyH = h(questionText, requestBean, fromAnswerId);
        }
        Request.Builder builderPost = new Request.Builder().url(str).post(requestBodyH);
        f(builderPost, requestBean);
        Request requestBuild = builderPost.build();
        Call call = this.currentCall;
        if (call != null) {
            call.cancel();
        }
        Call callNewCall = SolveStreamHelper.INSTANCE.getV9OkHttpClient().newCall(requestBuild);
        this.currentCall = callNewCall;
        if (callNewCall != null) {
            FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3.streamSolveV9ModelData.1
                public void onFailure(Call call2, IOException e) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    AppResolveDetailViewModelV3.this.o(questionId, e, SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR);
                }

                public void onResponse(Call call2, Response response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.isSuccessful()) {
                        BuildersKt.launch$default(ViewModelKt.getViewModelScope(AppResolveDetailViewModelV3.this), Dispatchers.getIO(), (CoroutineStart) null, new AppResolveDetailViewModelV3$streamSolveV9ModelData$1$onResponse$1(response, AppResolveDetailViewModelV3.this, questionId, null), 2, (Object) null);
                        return;
                    }
                    AppResolveDetailViewModelV3.this.o(questionId, new IOException("Unexpected code " + response.code() + ": " + response.message()), SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR);
                }
            });
        }
    }

    public final boolean t(SolveV9RequestBean requestBean) {
        return Intrinsics.areEqual(requestBean.getRenderProtocol(), RenderProtocol.COMPAT_V1);
    }

    public final boolean u(String content) {
        if (content == null || content.length() == 0) {
            return false;
        }
        try {
            Map map = (Map) GsonUtils.fromJson(content, Map.class);
            if ((map == null || !map.containsKey("final_answer")) && ((map == null || !map.containsKey("questions_step_style")) && ((map == null || !map.containsKey("question_single")) && (map == null || !map.containsKey("question_multiple"))))) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void uploadStayTime(long stayTime, long finalAnswerStayTime) {
        if (this.fromScan) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(stayTime, this, finalAnswerStayTime, null), 3, (Object) null);
        }
    }

    public final boolean v(String content) {
        if (content == null || content.length() == 0) {
            return false;
        }
        try {
            List<V9ThinkingComponent> components = ((V9ThinkingComponentsData) GsonUtils.fromJson(content, V9ThinkingComponentsData.class)).getComponents();
            V9ThinkingComponent v9ThinkingComponent = components != null ? (V9ThinkingComponent) CollectionsKt.firstOrNull(components) : null;
            return Intrinsics.areEqual(v9ThinkingComponent != null ? v9ThinkingComponent.getComponentType() : null, V9EventType.ComponentType.QUESTION_THINKING);
        } catch (Exception unused) {
            return false;
        }
    }

    public final V9SolvingData w(V9SolvingData previous, V9SolvingData incoming) {
        if (previous == null) {
            return incoming;
        }
        V9AnswerChemistryPic answerChemistryPic = incoming.getAnswerChemistryPic();
        if (answerChemistryPic == null) {
            answerChemistryPic = previous.getAnswerChemistryPic();
        }
        V9AnswerChemistryPic v9AnswerChemistryPic = answerChemistryPic;
        V9FinalAnswer finalAnswer = incoming.getFinalAnswer();
        if (finalAnswer == null) {
            finalAnswer = previous.getFinalAnswer();
        }
        V9FinalAnswer v9FinalAnswer = finalAnswer;
        V9QuestionsStepStyle questionsStepStyle = incoming.getQuestionsStepStyle();
        if (questionsStepStyle == null) {
            questionsStepStyle = previous.getQuestionsStepStyle();
        }
        V9QuestionsStepStyle v9QuestionsStepStyle = questionsStepStyle;
        V9AnimatedIllustration animatedIllustration = incoming.getAnimatedIllustration();
        if (animatedIllustration == null) {
            animatedIllustration = previous.getAnimatedIllustration();
        }
        V9AnimatedIllustration v9AnimatedIllustration = animatedIllustration;
        V9VideoEntry videoEntry = incoming.getVideoEntry();
        if (videoEntry == null) {
            videoEntry = previous.getVideoEntry();
        }
        V9VideoEntry v9VideoEntry = videoEntry;
        V9ImageGallery imageGallery = incoming.getImageGallery();
        return new V9SolvingData(v9AnswerChemistryPic, v9FinalAnswer, v9QuestionsStepStyle, v9AnimatedIllustration, v9VideoEntry, imageGallery == null ? previous.getImageGallery() : imageGallery);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public final Object x(String str, String str2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AppResolveDetailViewModelV3$parseAndEmitV9Event$1 appResolveDetailViewModelV3$parseAndEmitV9Event$1;
        String content;
        if (continuation instanceof AppResolveDetailViewModelV3$parseAndEmitV9Event$1) {
            appResolveDetailViewModelV3$parseAndEmitV9Event$1 = (AppResolveDetailViewModelV3$parseAndEmitV9Event$1) continuation;
            int i = appResolveDetailViewModelV3$parseAndEmitV9Event$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                appResolveDetailViewModelV3$parseAndEmitV9Event$1.label = i - Integer.MIN_VALUE;
            } else {
                appResolveDetailViewModelV3$parseAndEmitV9Event$1 = new AppResolveDetailViewModelV3$parseAndEmitV9Event$1(this, continuation);
            }
        } else {
            appResolveDetailViewModelV3$parseAndEmitV9Event$1 = new AppResolveDetailViewModelV3$parseAndEmitV9Event$1(this, continuation);
        }
        Object obj = appResolveDetailViewModelV3$parseAndEmitV9Event$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = appResolveDetailViewModelV3$parseAndEmitV9Event$1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i2 == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i2 == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (StringsKt.isBlank(str2)) {
                return Unit.INSTANCE;
            }
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "收到数据: " + str2);
            V9StreamResponse v9StreamResponse = (V9StreamResponse) GsonUtils.fromJson(str2, V9StreamResponse.class);
            SolveDetailV9Event errorEvent = null;
            errorEvent = null;
            errorEvent = null;
            if (!v9StreamResponse.isSuccess()) {
                V9StreamData data = v9StreamResponse.getData();
                if (data == null || (content = data.getContent()) == null) {
                    content = "Server error: " + v9StreamResponse.getStatusCode();
                }
                OcrErrorCode.Companion companion = OcrErrorCode.INSTANCE;
                V9StreamData data2 = v9StreamResponse.getData();
                OcrErrorCode ocrErrorCodeFromCode = companion.fromCode(data2 != null ? data2.getErrorCode() : null);
                Integer numBoxInt = ocrErrorCodeFromCode != null ? Boxing.boxInt(ocrErrorCodeFromCode.getCode()) : null;
                logUtils.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "收到服务端错误响应: statusCode=" + v9StreamResponse.getStatusCode() + ", message=" + content);
                String str3 = this.currentAnswerId;
                if (str3 == null) {
                    return Unit.INSTANCE;
                }
                IOException iOException = new IOException("Server error: " + v9StreamResponse.getStatusCode());
                SolveDetailV9Event.ErrorEvent.ErrorType errorType = SolveDetailV9Event.ErrorEvent.ErrorType.SERVER_ERROR;
                Integer numBoxInt2 = Boxing.boxInt(v9StreamResponse.getStatusCode());
                V9StreamData data3 = v9StreamResponse.getData();
                SolveDetailV9Event.ErrorEvent errorEvent2 = new SolveDetailV9Event.ErrorEvent(iOException, content, errorType, numBoxInt2, data3 != null ? data3.getContentSection() : null, numBoxInt);
                appResolveDetailViewModelV3$parseAndEmitV9Event$1.L$0 = str2;
                appResolveDetailViewModelV3$parseAndEmitV9Event$1.label = 1;
                if (n(str, str3, errorEvent2, appResolveDetailViewModelV3$parseAndEmitV9Event$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (v9StreamResponse.getData() == null) {
                return Unit.INSTANCE;
            }
            V9StreamData data4 = v9StreamResponse.getData();
            if (Intrinsics.areEqual(data4.getContentSection(), V9EventType.ContentSection.THINKING)) {
                String content2 = data4.getContent();
                if (content2 != null && content2.length() != 0) {
                    String str4 = this.currentAnswerId;
                    if (str4 == null) {
                        return Unit.INSTANCE;
                    }
                    SolveDetailV9Event solveDetailV9EventB = B(data4.getContent());
                    if (solveDetailV9EventB != null) {
                        appResolveDetailViewModelV3$parseAndEmitV9Event$1.L$0 = str2;
                        appResolveDetailViewModelV3$parseAndEmitV9Event$1.label = 2;
                        if (n(str, str4, solveDetailV9EventB, appResolveDetailViewModelV3$parseAndEmitV9Event$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                this.isInThinkingPhase = true;
                logUtils.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "Thinking阶段开始: hasFinalAnswer=" + data4.getHasFinalAnswer());
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(data4.getContentSection(), V9EventType.ContentSection.SOLVING)) {
                this.isInThinkingPhase = false;
                String content3 = data4.getContent();
                if (content3 == null || content3.length() == 0) {
                    logUtils.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "Solving阶段开始，思考阶段结束");
                    String str5 = this.currentAnswerId;
                    if (str5 == null) {
                        return Unit.INSTANCE;
                    }
                    SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent solvingCompleteEvent = new SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent(null, 1, null);
                    appResolveDetailViewModelV3$parseAndEmitV9Event$1.L$0 = str2;
                    appResolveDetailViewModelV3$parseAndEmitV9Event$1.label = 3;
                    if (n(str, str5, solvingCompleteEvent, appResolveDetailViewModelV3$parseAndEmitV9Event$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            }
            if (Intrinsics.areEqual(data4.getCommand(), "error") || Intrinsics.areEqual(data4.getContentSection(), "error")) {
                this.isInThinkingPhase = false;
                String content4 = data4.getContent();
                if (content4 == null) {
                    content4 = "Unknown error";
                }
                logUtils.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "收到Error事件: " + content4);
                errorEvent = new SolveDetailV9Event.ErrorEvent(new IOException(content4), content4, null, null, null, null, 60, null);
            } else if (Intrinsics.areEqual(data4.getCommand(), V9EventType.Command.DONE)) {
                this.isInThinkingPhase = false;
                logUtils.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "收到Done事件");
                errorEvent = new SolveDetailV9Event.DoneEvent(0L, 1, null);
            } else if (Intrinsics.areEqual(data4.getType(), V9EventType.Type.INIT)) {
                String renderStyle = data4.getRenderStyle();
                if (renderStyle == null) {
                    renderStyle = "v9";
                }
                errorEvent = new SolveDetailV9Event.InitEvent(renderStyle);
            } else if (Intrinsics.areEqual(data4.getContentSection(), "ocr") && V9EventType.ContentSectionType.INSTANCE.isJson(data4.getContentSectionType())) {
                errorEvent = y(data4.getContent());
            } else if (Intrinsics.areEqual(data4.getContentSection(), V9EventType.ContentSection.QUESTION_TYPE) && V9EventType.ContentSectionType.INSTANCE.isJson(data4.getContentSectionType())) {
                errorEvent = z(data4.getContent());
            } else if (Intrinsics.areEqual(data4.getContentSection(), V9EventType.ContentSection.SOLVING)) {
                errorEvent = A(data4.getContent(), data4.getContentType(), data4.getContentSectionType(), this.currentIsGraph);
            } else {
                String contentSection = data4.getContentSection();
                if ((contentSection != null && contentSection.length() != 0) || Intrinsics.areEqual(data4.getCommand(), V9EventType.Command.DONE) || !this.isInThinkingPhase) {
                    String contentSection2 = data4.getContentSection();
                    if ((contentSection2 != null && contentSection2.length() != 0) || Intrinsics.areEqual(data4.getCommand(), V9EventType.Command.DONE) || this.isInThinkingPhase) {
                        logUtils.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "未知事件类型: command=" + data4.getCommand() + ", type=" + data4.getType() + ", contentSection=" + data4.getContentSection() + ", isInThinkingPhase=" + this.isInThinkingPhase);
                    } else if (Intrinsics.areEqual(data4.getContentType(), "json") || u(data4.getContent()) || Intrinsics.areEqual(data4.getContentType(), "markdown")) {
                        errorEvent = A(data4.getContent(), data4.getContentType(), data4.getContentSectionType(), this.currentIsGraph);
                    }
                } else if (v(data4.getContent())) {
                    errorEvent = B(data4.getContent());
                }
            }
            if (errorEvent != null) {
                String str6 = this.currentAnswerId;
                if (str6 == null) {
                    return Unit.INSTANCE;
                }
                appResolveDetailViewModelV3$parseAndEmitV9Event$1.L$0 = str2;
                appResolveDetailViewModelV3$parseAndEmitV9Event$1.label = 4;
                if (n(str, str6, errorEvent, appResolveDetailViewModelV3$parseAndEmitV9Event$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解析V9事件失败: " + str2 + ", error: " + e.getMessage());
        }
    }

    public final SolveDetailV9Event y(String content) {
        if (content == null || content.length() == 0) {
            return null;
        }
        try {
            return (SolveDetailV9Event) GsonUtils.fromJson(content, SolveDetailV9Event.OcrEvent.class);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解析OCR事件失败: " + content + ", error: " + e.getMessage());
            return null;
        }
    }

    public final SolveDetailV9Event z(String content) {
        if (content == null || content.length() == 0) {
            return null;
        }
        try {
            return (SolveDetailV9Event) GsonUtils.fromJson(content, SolveDetailV9Event.QuestionTypeEvent.class);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解析QuestionType事件失败: " + content + ", error: " + e.getMessage());
            return null;
        }
    }
}
