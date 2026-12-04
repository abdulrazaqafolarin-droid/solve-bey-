package com.mathsolvenow.panda.ui.detail;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.EncryptUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseFragment;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.AppReviewManager;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.DevicePerformanceDetector;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.app.util.TeXViewV2;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.AnswerJsonObject;
import com.mathsolvenow.panda.data.model.bean.ArtMoreSelectAnswerInfo;
import com.mathsolvenow.panda.data.model.bean.ArtSingleSelectAnswerInfo;
import com.mathsolvenow.panda.data.model.bean.QuestionSteps;
import com.mathsolvenow.panda.data.model.bean.Questions;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderBinding;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerBottomSheetDialog;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.dialog.SubmitListener;
import com.mathsolvenow.panda.ui.view.GoodReviewDialogV2;
import com.mathsolvenow.panda.ui.view.SolutionFeedbackDialog;
import com.mathsolvenow.panda.ui.view.UpgradeVipView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import me.grantland.widget.AutofitTextView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ø\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002ø\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0005J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0005J\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b(\u0010$J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\u0005J3\u00109\u001a\u00020\b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b042\u0006\u00106\u001a\u00020\u000b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020704H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0005J3\u0010<\u001a\u00020\b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b042\u0006\u00106\u001a\u00020\u000b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020704H\u0002¢\u0006\u0004\b<\u0010:J\u000f\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0005J\u001f\u0010F\u001a\u00020\b2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u001b\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020I0HH\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010N\u001a\u00020\b2\u0006\u0010L\u001a\u00020B2\b\u0010M\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u00020\b2\b\b\u0002\u0010P\u001a\u00020\u0010H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\b2\u0006\u0010E\u001a\u00020SH\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\bH\u0002¢\u0006\u0004\bV\u0010\u0005J\u0017\u0010Y\u001a\u00020\b2\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\bH\u0002¢\u0006\u0004\b[\u0010\u0005J\u001f\u0010]\u001a\u00020\b2\u0006\u0010L\u001a\u00020B2\u0006\u0010E\u001a\u00020\\H\u0002¢\u0006\u0004\b]\u0010^J'\u0010b\u001a\u00020\b2\u0006\u0010`\u001a\u00020_2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020aH\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\b2\u0006\u0010E\u001a\u00020dH\u0002¢\u0006\u0004\be\u0010fJ)\u0010h\u001a\u00020\b2\u0006\u0010`\u001a\u00020_2\u0006\u0010C\u001a\u00020B2\b\u0010g\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bh\u0010iJ/\u0010p\u001a\u00020\b2\u0006\u0010k\u001a\u00020j2\u0006\u0010C\u001a\u00020l2\u0006\u0010m\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bp\u0010qJ/\u0010t\u001a\u00020\b2\u0006\u0010k\u001a\u00020j2\u0006\u0010C\u001a\u00020l2\u0006\u0010r\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020\u000bH\u0002¢\u0006\u0004\bt\u0010uJ!\u0010v\u001a\u00020\b2\u0006\u0010L\u001a\u00020B2\b\u0010g\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\bv\u0010wJ!\u0010x\u001a\u00020\b2\u0006\u0010L\u001a\u00020B2\b\u0010g\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\bx\u0010yJ!\u0010z\u001a\u00020\b2\u0006\u0010L\u001a\u00020B2\b\u0010g\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\bz\u0010wJ%\u0010{\u001a\u00020\b2\u0006\u00106\u001a\u00020\u000b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b04H\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\u000bH\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u00020\u000b2\u0007\u0010\u0080\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u007fJ!\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b042\u0007\u0010\u0080\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0005J\u0011\u0010\u0085\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0005Jf\u0010\u0092\u0001\u001a\u00020\b2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\b\u0010\u008a\u0001\u001a\u00030\u0088\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008b\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0012\b\u0002\u0010\u0091\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0090\u0001H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001e\u0010\u001b\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010>R\u001e\u0010\u001c\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0097\u0001\u0010\u0095\u0001\u001a\u0005\b\u0098\u0001\u0010>R\u001f\u0010\u009b\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u0095\u0001\u001a\u0005\b\u009a\u0001\u0010>R!\u0010 \u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0095\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001f\u0010¢\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¡\u0001\u0010\u0095\u0001\u001a\u0005\b¢\u0001\u0010\u0012R\u0017\u0010¥\u0001\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0017\u0010§\u0001\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\b\n\u0006\b¦\u0001\u0010¤\u0001R$\u0010«\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0005\u0012\u00030¨\u00010H8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R$\u0010®\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0005\u0012\u00030¬\u00010H8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010ª\u0001R\u001f\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001e\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020S0´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0019\u0010º\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010P\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¹\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Ã\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010¹\u0001R\u0019\u0010Å\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010¹\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Í\u0001\u001a\u00030Ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001b\u0010Ð\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010Ï\u0001R\u0018\u0010Ó\u0001\u001a\u00030\u009c\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001a\u0010Õ\u0001\u001a\u00030\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Ò\u0001R\u0019\u0010×\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010¹\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0018\u0010Ü\u0001\u001a\u00030Ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ì\u0001R!\u0010á\u0001\u001a\u00030Ý\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÞ\u0001\u0010\u0095\u0001\u001a\u0006\bß\u0001\u0010à\u0001R\u0018\u0010ä\u0001\u001a\u00030Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001a\u0010æ\u0001\u001a\u00030\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010Ò\u0001R\u0019\u0010è\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010¹\u0001R\u0018\u0010ê\u0001\u001a\u00030Ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010Ì\u0001R\u001f\u0010í\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bë\u0001\u0010\u0095\u0001\u001a\u0005\bì\u0001\u0010\u0012R\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u0019\u0010ó\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010¤\u0001R\u001a\u0010÷\u0001\u001a\u0005\u0018\u00010ô\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bõ\u0001\u0010ö\u0001¨\u0006ù\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "Lcom/mathsolvenow/panda/ui/detail/AnswerAttemptViewModel;", "Lcom/mathsolvenow/panda/databinding/LayoutAnswerAttemptPlaceholderBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "", "msg", "toAskForMsg", "(Ljava/lang/String;)V", "onNoLongerLast", "", "isPositiveHeight", "()Z", "onResume", "onPause", "onDestroyView", "c1", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "attempt", "m1", "(Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;)V", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "S0", "(Ljava/lang/String;Ljava/lang/String;)V", "q1", "G1", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", DataSchemeDataSource.SCHEME_DATA, "y0", "(Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;)V", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "x0", "(Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;)V", "z0", "l1", "O1", "w0", "", "t", "r1", "(Ljava/lang/Throwable;)V", "T0", "C1", "x1", "t1", "", "selectedTags", "userInput", "Landroid/net/Uri;", "imageUris", "h1", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "B1", "i1", "J0", "()Ljava/lang/String;", "j1", "A1", "p1", "Landroid/widget/LinearLayout;", TtmlNode.TAG_LAYOUT, "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveGraphTypeV2;", "event", "h0", "(Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveGraphTypeV2;)V", "", "", "K0", "()Ljava/util/Map;", "lySteps", "content", "m0", "(Landroid/widget/LinearLayout;Ljava/lang/String;)V", "isDone", "Q0", "(Z)V", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "P0", "(Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;)V", "A0", "Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;", "obj", "n1", "(Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;)V", "e0", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveRenderTypeV2;", "f0", "(Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveRenderTypeV2;)V", "Landroid/content/Context;", "context", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveCreateWebViewV2;", "s0", "(Landroid/content/Context;Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveCreateWebViewV2;)V", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;", "o0", "(Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;)V", "answerData", "k0", "(Landroid/content/Context;Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "step", "Landroid/graphics/Rect;", "marginRect", "r0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Ljava/lang/String;Landroid/graphics/Rect;)V", "stepTitleContent", "stepContentText", "n0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;)V", "c0", "(Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;)V", "Y", "(Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;)V", "a0", "P1", "(Ljava/lang/String;Ljava/util/List;)V", "finalAnswer", "G0", "(Ljava/lang/String;)Ljava/lang/String;", "line", "L0", "N0", "(Ljava/lang/String;)Ljava/util/List;", "Z0", "H1", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "from", "to", "", "duration", "startDelay", "Landroid/animation/TimeInterpolator;", "interpolator", "Lkotlin/Function0;", "onEnd", "B0", "(Landroid/view/View;FFJJLandroid/animation/TimeInterpolator;Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/Lazy;", "I0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "E0", "c", "D0", "answerDisplayModel", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F0", "()I", "attemptNo", "e", "isLast", "f", "Ljava/lang/String;", "TAG", "g", "TAG_V2", "Lcom/mathsolvenow/panda/app/util/TeXView;", "h", "Ljava/util/Map;", "webViewMap", "Lcom/mathsolvenow/panda/ui/detail/StepTitleData;", "i", "mStepTitleMap", "", "Landroidx/appcompat/widget/AppCompatTextView;", "j", "Ljava/util/List;", "questionList", "Lkotlin/collections/ArrayDeque;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/collections/ArrayDeque;", "eventQueue", "l", "Z", "isProcessing", "m", "Lcom/mathsolvenow/panda/app/util/TeXView;", "lastTeXView", "n", "o", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveRenderTypeV2;", "mCurType", TtmlNode.TAG_P, "isHelpfulSolutionViewExposed", CampaignEx.JSON_KEY_AD_Q, "isHaveAsk", "Lkotlinx/coroutines/Job;", CampaignEx.JSON_KEY_AD_R, "Lkotlinx/coroutines/Job;", "streamJob", "Ljava/util/concurrent/atomic/AtomicBoolean;", "s", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isSetHeightWrap", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "curAddType", "u", "I", "reAnswerGroup", "v", "questionNumber", "w", "isUploadShowVipBuy", "x", "Ljava/lang/Long;", "mPageShowFinalTime", "y", "isUploadFirstToken", "Landroid/os/Handler;", "z", "H0", "()Landroid/os/Handler;", "mBaseHandler", "A", "Landroid/os/Handler;", "mAnimationHandler", "B", V9EventType.ContentSection.QUESTION_TYPE, "C", "currentAttemptIsLegacyData", "D", "isSetAnswerOcclusionHandler", "E", "O0", "useTeXViewV2", "Lcom/mathsolvenow/panda/app/util/TeXViewV2;", "F", "Lcom/mathsolvenow/panda/app/util/TeXViewV2;", "texViewV2", "G", "v2CurrentQid", "Lcom/mathsolvenow/panda/ui/detail/SolveDetailHelper;", "M0", "()Lcom/mathsolvenow/panda/ui/detail/SolveDetailHelper;", "solveHelper", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnswerAttemptFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragment.kt\ncom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2298:1\n216#2,2:2299\n216#2,2:2307\n1#3:2301\n1878#4,2:2302\n1869#4,2:2304\n1880#4:2306\n1869#4:2309\n1563#4:2310\n1634#4,3:2311\n1869#4,2:2314\n1870#4:2316\n254#5:2317\n254#5:2332\n254#5:2333\n254#5:2341\n296#5:2342\n256#5,2:2343\n256#5,2:2345\n538#6:2318\n523#6,6:2319\n538#6:2325\n523#6,6:2326\n538#6:2334\n523#6,6:2335\n*S KotlinDebug\n*F\n+ 1 AnswerAttemptFragment.kt\ncom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment\n*L\n962#1:2299,2\n1841#1:2307,2\n1539#1:2302,2\n1550#1:2304,2\n1539#1:2306\n1902#1:2309\n1910#1:2310\n1910#1:2311,3\n1913#1:2314,2\n1902#1:2316\n2148#1:2317\n2159#1:2332\n2164#1:2333\n2166#1:2341\n2202#1:2342\n713#1:2343,2\n714#1:2345,2\n2149#1:2318\n2149#1:2319,6\n2155#1:2325\n2155#1:2326,6\n2164#1:2334\n2164#1:2335,6\n*E\n"})
public final class AnswerAttemptFragment extends BaseFragment<AnswerAttemptViewModel, LayoutAnswerAttemptPlaceholderBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean currentAttemptIsLegacyData;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TeXViewV2 texViewV2;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isProcessing;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public TeXView lastTeXView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isDone;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public WebViewEventV2.SolveRenderTypeV2 mCurType;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean isHelpfulSolutionViewExposed;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean isHaveAsk;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Job streamJob;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public SectionTypeV2 curAddType;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int questionNumber;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public boolean isUploadShowVipBuy;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Long mPageShowFinalTime;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy questionId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.i
        public final Object invoke() {
            return AnswerAttemptFragment.k1(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy answerId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.j
        public final Object invoke() {
            return AnswerAttemptFragment.u0(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy answerDisplayModel = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.k
        public final Object invoke() {
            return AnswerAttemptFragment.t0(this.a);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy attemptNo = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.l
        public final Object invoke() {
            return Integer.valueOf(AnswerAttemptFragment.v0(this.a));
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy isLast = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.m
        public final Object invoke() {
            return Boolean.valueOf(AnswerAttemptFragment.f1(this.a));
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "流式";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String TAG_V2 = "TeXViewV2";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<String, TeXView> webViewMap = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Map<String, StepTitleData> mStepTitleMap = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<AppCompatTextView> questionList = new ArrayList();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<WebViewEventV2> eventQueue = new ArrayDeque<>();

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isSetHeightWrap = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final int reAnswerGroup = 1;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isUploadFirstToken = new AtomicBoolean(false);

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBaseHandler = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.n
        public final Object invoke() {
            return AnswerAttemptFragment.g1();
        }
    });

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Handler mAnimationHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int questionType = SolveQuestionType.NORMAL.getValue();

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isSetAnswerOcclusionHandler = new AtomicBoolean(false);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy useTeXViewV2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.p
        public final Object invoke() {
            return Boolean.valueOf(AnswerAttemptFragment.R1());
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    public String v2CurrentQid = "q0";

    /* JADX INFO: compiled from: AnswerAttemptFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment$Companion;", "", "<init>", "()V", "ARG_QID", "", "ARG_ATTEMPT", "ARG_MODEL", "ARG_IS_LAST", "ARG_ANSWER_ID", "newInstance", "Lcom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "attemptNo", "", "isLastPage", "", "answerId", "answerDisplayModel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AnswerAttemptFragment newInstance(@NotNull String questionId, int attemptNo, boolean isLastPage, @NotNull String answerId, @Nullable String answerDisplayModel) {
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            AnswerAttemptFragment answerAttemptFragment = new AnswerAttemptFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_qid", questionId);
            bundle.putInt("arg_attempt", attemptNo);
            bundle.putString("arg_answer_model", answerDisplayModel);
            bundle.putBoolean("arg_is_last", isLastPage);
            bundle.putString("answer_id", answerId);
            answerAttemptFragment.setArguments(bundle);
            return answerAttemptFragment;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: AnswerAttemptFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SolveQuestionType.values().length];
            try {
                iArr[SolveQuestionType.ART_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SolveQuestionType.ART_TRUE_FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SolveQuestionType.ART_MORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$1", f = "AnswerAttemptFragment.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public static final void c(AnswerAttemptFragment answerAttemptFragment, Boolean bool) {
            if (answerAttemptFragment.isActive()) {
                boolean z = !answerAttemptFragment.currentAttemptIsLegacyData && TextUtils.isEmpty(answerAttemptFragment.D0()) && bool.booleanValue();
                TeXViewV2 teXViewV2 = answerAttemptFragment.texViewV2;
                if (teXViewV2 != null) {
                    teXViewV2.setReAnswerVisible(z);
                }
                LogUtils.INSTANCE.debugInfo(answerAttemptFragment.TAG_V2, "📝 [EVENT_HIDE_RE_ANSWER] 设置ReAnswer显示: " + z + " (shouldShow=" + bool + ", isLegacyData=" + answerAttemptFragment.currentAttemptIsLegacyData + ", hasModel=" + (!TextUtils.isEmpty(answerAttemptFragment.D0())) + ")");
            }
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptFragment.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            FragmentActivity activity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!AnswerAttemptFragment.this.isActive()) {
                    return Unit.INSTANCE;
                }
                AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
                String strI0 = AnswerAttemptFragment.this.I0();
                int iF0 = AnswerAttemptFragment.this.F0();
                this.label = 1;
                obj = answerAttemptDao.getAttempt(strI0, iF0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            AnswerAttemptFragment.this.questionType = answerAttemptEntity != null ? answerAttemptEntity.getQuestionType() : SolveQuestionType.NORMAL.getValue();
            AnswerAttemptFragment.this.currentAttemptIsLegacyData = answerAttemptEntity != null && answerAttemptEntity.isLegacyData() == 1;
            ((LayoutAnswerAttemptPlaceholderBinding) AnswerAttemptFragment.this.getMDatabind()).animationLayout.setVisibility(0);
            if (answerAttemptEntity == null || !SetsKt.setOf(Boxing.boxInt(SolvedProblemStatus.SUCCESS.getValue())).contains(Boxing.boxInt(answerAttemptEntity.getStatus()))) {
                LogUtils logUtils = LogUtils.INSTANCE;
                logUtils.debugInfo("流式", "loading情况，调用 updatePagerHeightForCurrentPage");
                SolveDetailHelper solveDetailHelperM0 = AnswerAttemptFragment.this.M0();
                if (solveDetailHelperM0 != null) {
                    solveDetailHelperM0.updatePagerHeightForCurrentPage(false, AnswerAttemptFragment.this.F0(), AnswerAttemptFragment.this.D0());
                }
                AnswerAttemptFragment.this.H1();
                if (AnswerAttemptFragment.this.O0() && AnswerAttemptFragment.this.texViewV2 == null && (activity = AnswerAttemptFragment.this.getActivity()) != null) {
                    final LifecycleOwner lifecycleOwner = AnswerAttemptFragment.this;
                    TeXViewV2 teXViewV2 = new TeXViewV2(activity, null, 0, 6, null);
                    teXViewV2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
                    teXViewV2.setCallback(new AnswerAttemptFragment$initView$1$1$1$1(lifecycleOwner));
                    lifecycleOwner.texViewV2 = teXViewV2;
                    ((LayoutAnswerAttemptPlaceholderBinding) lifecycleOwner.getMDatabind()).lySteps.removeAllViews();
                    ((LayoutAnswerAttemptPlaceholderBinding) lifecycleOwner.getMDatabind()).lySteps.addView(lifecycleOwner.texViewV2);
                    Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("final_answer", StringUtils.getString(R.string.final_answer)), TuplesKt.to("answer", StringUtils.getString(R.string.answer)), TuplesKt.to("re_answer", StringUtils.getString(R.string.re_answer_button))});
                    TeXViewV2 teXViewV3 = lifecycleOwner.texViewV2;
                    if (teXViewV3 != null) {
                        teXViewV3.setI18nStrings(mapMapOf);
                    }
                    logUtils.debugInfo(lifecycleOwner.TAG_V2, "📝 [V2初始化] 设置多语言字符串: " + mapMapOf);
                    LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).observe(lifecycleOwner, new Observer() { // from class: com.mathsolvenow.panda.ui.detail.a1
                        public final void onChanged(Object obj2) {
                            AnswerAttemptFragment.AnonymousClass1.c(lifecycleOwner, (Boolean) obj2);
                        }
                    });
                }
                AnswerAttemptFragment.this.G1();
                AppResolveDetailViewModelV2.ensureActiveAttemptStarted$default(App.INSTANCE.getAppResolveDetailViewModelV2(), AnswerAttemptFragment.this.I0(), true, AnswerAttemptFragment.this.J0(), null, 8, null);
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Start_Solve_Model, AnswerAttemptFragment.this.K0());
            } else {
                AnswerAttemptFragment.this.H1();
                AnswerAttemptFragment.this.m1(answerAttemptEntity);
            }
            ((LayoutAnswerAttemptPlaceholderBinding) AnswerAttemptFragment.this.getMDatabind()).helpfulSolutionView.hasFeedback(String.valueOf(answerAttemptEntity != null ? answerAttemptEntity.getFeedback() : null));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void C0(AnswerAttemptFragment answerAttemptFragment, View view, float f, float f2, long j, long j2, TimeInterpolator timeInterpolator, Function0 function0, int i, Object obj) {
        answerAttemptFragment.B0(view, f, f2, j, (i & 16) != 0 ? 0L : j2, (i & 32) != 0 ? new PathInterpolator(0.4f, 0.0f, 0.8f, 1.0f) : timeInterpolator, (i & 64) != 0 ? null : function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit D1(AnswerAttemptFragment answerAttemptFragment, String str, List list, int i) {
        String solvelyTime;
        Intrinsics.checkNotNullParameter(str, "feedback");
        Intrinsics.checkNotNullParameter(list, "selectedTags");
        if (i == 5) {
            answerAttemptFragment.x1();
        }
        if (str.length() > 0 || !list.isEmpty()) {
            AnswerAttemptViewModel answerAttemptViewModel = (AnswerAttemptViewModel) answerAttemptFragment.getMViewModel();
            String strI0 = answerAttemptFragment.I0();
            SolvedProblem solvedProblem = (SolvedProblem) App.INSTANCE.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            if (solvedProblem == null || (solvelyTime = solvedProblem.getSolvelyTime()) == null) {
                solvelyTime = "";
            }
            answerAttemptViewModel.feedback(strI0, solvelyTime, list, str, Integer.valueOf(i), answerAttemptFragment.F0(), answerAttemptFragment.E0(), new Function0() { // from class: com.mathsolvenow.panda.ui.detail.l0
                public final Object invoke() {
                    return AnswerAttemptFragment.E1();
                }
            });
        }
        return Unit.INSTANCE;
    }

    private final String E0() {
        Object value = this.answerId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public static final Unit E1() {
        CacheUtil.INSTANCE.setAlreadyFeedback(true);
        return Unit.INSTANCE;
    }

    public static final void F1(AnswerAttemptFragment answerAttemptFragment, DialogInterface dialogInterface) {
        FirebaseLogger.INSTANCE.logEvent("Rate_Popup_Viewed", answerAttemptFragment.K0());
        CacheUtil.INSTANCE.setLastShowGoodeReviewTime(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler H0() {
        return (Handler) this.mBaseHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String I0() {
        Object value = this.questionId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public static final void I1(AnswerAttemptFragment answerAttemptFragment, AutofitTextView autofitTextView) {
        C0(answerAttemptFragment, autofitTextView, 1.0f, 0.0f, 340L, 0L, null, null, 112, null);
    }

    public static final void J1(AutofitTextView autofitTextView, AnswerAttemptFragment answerAttemptFragment) {
        autofitTextView.setText(R.string.understanding_your_question);
        C0(answerAttemptFragment, autofitTextView, 0.0f, 1.0f, 340L, 0L, null, null, 112, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> K0() {
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, I0()), TuplesKt.to("answerPosition", Integer.valueOf(F0())), TuplesKt.to("answerId", E0()), TuplesKt.to("modelName", D0())});
        Boolean isMultipleMode = App.INSTANCE.getAppResolveDetailViewModelV2().getIsMultipleMode();
        if (isMultipleMode != null) {
            mapMutableMapOf.put(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
        }
        return mapMutableMapOf;
    }

    public static final void K1(AnswerAttemptFragment answerAttemptFragment, AutofitTextView autofitTextView) {
        C0(answerAttemptFragment, autofitTextView, 1.0f, 0.0f, 330L, 0L, null, null, 112, null);
    }

    public static final void L1(AutofitTextView autofitTextView, AnswerAttemptFragment answerAttemptFragment) {
        autofitTextView.setText(R.string.finding_the_best_explanations_for_you);
        C0(answerAttemptFragment, autofitTextView, 0.0f, 1.0f, 340L, 0L, null, null, 112, null);
    }

    public static final void M1(final AnswerAttemptFragment answerAttemptFragment, AutofitTextView autofitTextView) {
        C0(answerAttemptFragment, autofitTextView, 1.0f, 0.0f, 370L, 0L, null, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v
            public final Object invoke() {
                return AnswerAttemptFragment.N1(this.a);
            }
        }, 48, null);
    }

    public static final Unit N1(AnswerAttemptFragment answerAttemptFragment) {
        answerAttemptFragment.H1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Q1(AnswerAttemptFragment answerAttemptFragment) {
        ((AnswerAttemptViewModel) answerAttemptFragment.getMViewModel()).setFeedback(MBridgeConstans.API_REUQEST_CATEGORY_APP, answerAttemptFragment.I0(), Integer.valueOf(answerAttemptFragment.F0()));
        ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).helpfulSolutionView.hasFeedback(MBridgeConstans.API_REUQEST_CATEGORY_APP);
        CacheUtil.INSTANCE.setAlreadyFeedback(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void R0(AnswerAttemptFragment answerAttemptFragment) {
        if (answerAttemptFragment.isActive()) {
            ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).animationLayout.setVisibility(8);
            SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
            if (solveDetailHelperM0 != null) {
                solveDetailHelperM0.setLayoutAnswerOcclusion(true);
            }
        }
    }

    public static final boolean R1() {
        return !FirebaseConfigManager.INSTANCE.getBoolean("isCloseNewTexViewV2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T0() {
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).helpfulSolutionView.setOnYesButtonClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.a0
            public final Object invoke() {
                return AnswerAttemptFragment.U0(this.a);
            }
        });
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).helpfulSolutionView.setOnNoButtonClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.b0
            public final Object invoke() {
                return AnswerAttemptFragment.W0(this.a);
            }
        });
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).helpfulSolutionView.setLlTellSolvelyClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.c0
            public final Object invoke() {
                return AnswerAttemptFragment.Y0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit U0(final AnswerAttemptFragment answerAttemptFragment) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter_helpful_click, answerAttemptFragment.K0());
        ((AnswerAttemptViewModel) answerAttemptFragment.getMViewModel()).questionFeedback(answerAttemptFragment.I0(), "1", answerAttemptFragment.F0(), answerAttemptFragment.E0(), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.h0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragment.V0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        answerAttemptFragment.C1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit V0(AnswerAttemptFragment answerAttemptFragment, boolean z) {
        if (answerAttemptFragment.isActive()) {
            ((AnswerAttemptViewModel) answerAttemptFragment.getMViewModel()).setFeedback("1", answerAttemptFragment.I0(), Integer.valueOf(answerAttemptFragment.F0()));
            ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).helpfulSolutionView.hasFeedback("1");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit W0(final AnswerAttemptFragment answerAttemptFragment) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter_nohelp_click, answerAttemptFragment.K0());
        ((AnswerAttemptViewModel) answerAttemptFragment.getMViewModel()).questionFeedback(answerAttemptFragment.I0(), "0", answerAttemptFragment.F0(), answerAttemptFragment.E0(), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.g0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragment.X0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        answerAttemptFragment.t1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit X0(AnswerAttemptFragment answerAttemptFragment, boolean z) {
        if (answerAttemptFragment.isActive()) {
            ((AnswerAttemptViewModel) answerAttemptFragment.getMViewModel()).setFeedback("0", answerAttemptFragment.I0(), Integer.valueOf(answerAttemptFragment.F0()));
            ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).helpfulSolutionView.hasFeedback("0");
        }
        return Unit.INSTANCE;
    }

    public static final Unit Y0(AnswerAttemptFragment answerAttemptFragment) {
        answerAttemptFragment.t1();
        return Unit.INSTANCE;
    }

    public static final int Z(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            return solveDetailHelperM0.getAttemptCount();
        }
        return 1;
    }

    public static final Unit a1(AnswerAttemptFragment answerAttemptFragment) {
        if (!answerAttemptFragment.isActive()) {
            return Unit.INSTANCE;
        }
        answerAttemptFragment.w0();
        return Unit.INSTANCE;
    }

    public static final int b0(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            return solveDetailHelperM0.getAttemptCount();
        }
        return 1;
    }

    public static final Unit b1(AnswerAttemptFragment answerAttemptFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FragmentActivity activity = answerAttemptFragment.getActivity();
        if (activity != null) {
            LifecycleOwner viewLifecycleOwner = answerAttemptFragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragment$initView$3$1$1(answerAttemptFragment, activity, null), 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static final int d0(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            return solveDetailHelperM0.getAttemptCount();
        }
        return 1;
    }

    public static final void d1(AnswerAttemptFragment answerAttemptFragment, Boolean bool) {
        answerAttemptFragment.p1();
    }

    public static final Unit e1(AnswerAttemptFragment answerAttemptFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FragmentActivity activity = answerAttemptFragment.getActivity();
        if (activity != null) {
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) activity, VipBuyMoreAIActivity.FROM_ANSWER, false, false, 12, (Object) null);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Page_Plus_Entry_Click, answerAttemptFragment.K0());
        }
        return Unit.INSTANCE;
    }

    public static final boolean f1(AnswerAttemptFragment answerAttemptFragment) {
        return answerAttemptFragment.requireArguments().getBoolean("arg_is_last", true);
    }

    public static final int g0(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            return solveDetailHelperM0.getAttemptCount();
        }
        return 1;
    }

    public static final Handler g1() {
        return new Handler(Looper.getMainLooper());
    }

    public static final Unit i0(WebViewEventV2.SolveGraphTypeV2 solveGraphTypeV2, AnswerAttemptFragment answerAttemptFragment, View view) {
        Context activity;
        Intrinsics.checkNotNullParameter(view, "it");
        String content = solveGraphTypeV2.getContent();
        if (content != null && (activity = answerAttemptFragment.getActivity()) != null) {
            GraphActivity.INSTANCE.start(activity, content);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Click, answerAttemptFragment.K0());
        }
        return Unit.INSTANCE;
    }

    public static final void j0(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.scrollOuterToBottom();
        }
    }

    public static final String k1(AnswerAttemptFragment answerAttemptFragment) {
        return answerAttemptFragment.requireArguments().getString("arg_qid", "");
    }

    public static final int l0(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            return solveDetailHelperM0.getAttemptCount();
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o1(AnswerAttemptFragment answerAttemptFragment, WebViewEventV2.SolveGraphTypeV2 solveGraphTypeV2) {
        if (answerAttemptFragment.isAdded()) {
            LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).lySteps;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
            answerAttemptFragment.h0(linearLayout, solveGraphTypeV2);
        }
    }

    public static final Unit p0(AnswerAttemptFragment answerAttemptFragment, ImageView imageView, TeXView teXView, WebViewEventV2.SolveAppendStepTitleV2 solveAppendStepTitleV2, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (!answerAttemptFragment.isActive() || !imageView.isEnabled()) {
            return Unit.INSTANCE;
        }
        String contentText = teXView.getContentText();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = teXView.getHeight();
        StepTitleData stepTitleData = answerAttemptFragment.mStepTitleMap.get(solveAppendStepTitleV2.getStepId());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (stepTitleData != null) {
            Map<String, TeXView> map = answerAttemptFragment.webViewMap;
            WebViewEventV2.SolveUpdateStepTitleV2 updateTitleEvent = stepTitleData.getUpdateTitleEvent();
            TeXView teXView2 = map.get(updateTitleEvent != null ? updateTitleEvent.getContentStepId() : null);
            if (teXView2 != null) {
                String contentText2 = teXView2.getContentText();
                String str = contentText2 != null ? contentText2 : "";
                objectRef.element = str;
                if (!TextUtils.isEmpty(str)) {
                }
                intRef.element += teXView2.getHeight();
            }
        }
        LifecycleOwner viewLifecycleOwner = answerAttemptFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragment$addStepTitleView$1$2$1(answerAttemptFragment, objectRef, intRef, contentText, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    public static final Unit q0(AnswerAttemptFragment answerAttemptFragment, String str, String str2, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        LifecycleOwner viewLifecycleOwner = answerAttemptFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragment$addStepTitleView$2$1(answerAttemptFragment, str, str2, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit s1(AnswerAttemptFragment answerAttemptFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        String strJ0 = answerAttemptFragment.J0();
        ConstraintLayout constraintLayout = ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).animationLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "animationLayout");
        constraintLayout.setVisibility(0);
        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).errorView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "errorView");
        linearLayout.setVisibility(8);
        ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).lySteps.setVisibility(0);
        answerAttemptFragment.curAddType = null;
        answerAttemptFragment.isDone = false;
        TeXViewV2 teXViewV2 = answerAttemptFragment.texViewV2;
        if (teXViewV2 != null) {
            teXViewV2.clear();
        }
        if (!answerAttemptFragment.O0()) {
            ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).lySteps.removeAllViews();
            answerAttemptFragment.webViewMap.clear();
            answerAttemptFragment.mStepTitleMap.clear();
        }
        answerAttemptFragment.H1();
        AppResolveDetailViewModelV2.ensureActiveAttemptStarted$default(App.INSTANCE.getAppResolveDetailViewModelV2(), answerAttemptFragment.I0(), true, strJ0, null, 8, null);
        return Unit.INSTANCE;
    }

    public static final String t0(AnswerAttemptFragment answerAttemptFragment) {
        return answerAttemptFragment.requireArguments().getString("arg_answer_model", "");
    }

    public static final String u0(AnswerAttemptFragment answerAttemptFragment) {
        return answerAttemptFragment.requireArguments().getString("answer_id", "");
    }

    public static final Unit u1() {
        return Unit.INSTANCE;
    }

    public static final int v0(AnswerAttemptFragment answerAttemptFragment) {
        return answerAttemptFragment.requireArguments().getInt("arg_attempt", 0);
    }

    public static final Unit v1() {
        return Unit.INSTANCE;
    }

    public static final Unit w1(AnswerAttemptFragment answerAttemptFragment, SolutionFeedbackDialog solutionFeedbackDialog, String str, List list) {
        Intrinsics.checkNotNullParameter(str, "feedback");
        Intrinsics.checkNotNullParameter(list, "selectedTags");
        answerAttemptFragment.P1(str, list);
        solutionFeedbackDialog.dismiss();
        return Unit.INSTANCE;
    }

    private final void x1() {
        if (getActivity() == null || !isAdded()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Activity is finishing or destroyed, skip showing Google review dialog");
            return;
        }
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                AppReviewManager appReviewManager = new AppReviewManager(activity);
                LogUtils.INSTANCE.debugInfo("appReviewManager onClick");
                appReviewManager.launchReviewFlow(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.m0
                    public final Object invoke() {
                        return AnswerAttemptFragment.y1();
                    }
                }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.n0
                    public final Object invoke(Object obj) {
                        return AnswerAttemptFragment.z1((Exception) obj);
                    }
                });
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Failed to show Google review dialog: " + e.getMessage());
        }
    }

    public static final Unit y1() {
        LogUtils.INSTANCE.debugInfo("appReviewManager success");
        return Unit.INSTANCE;
    }

    public static final Unit z1(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        LogUtils.INSTANCE.debugInfo("ReviewFlow", "Error launching review flow exception:" + exc);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0() {
        FragmentActivity activity;
        if (this.texViewV2 != null || getActivity() == null || (activity = getActivity()) == null) {
            return;
        }
        TeXViewV2 teXViewV2 = new TeXViewV2(activity, null, 0, 6, null);
        teXViewV2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        teXViewV2.setCallback(new AnswerAttemptFragment$ensureV2Container$1$1$1(this, teXViewV2));
        this.texViewV2 = teXViewV2;
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps.removeAllViews();
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps.addView(this.texViewV2);
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("final_answer", StringUtils.getString(R.string.final_answer)), TuplesKt.to("answer", StringUtils.getString(R.string.answer)), TuplesKt.to("re_answer", StringUtils.getString(R.string.re_answer_button))});
        TeXViewV2 teXViewV3 = this.texViewV2;
        if (teXViewV3 != null) {
            teXViewV3.setI18nStrings(mapMapOf);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG_V2, "📝 [ensureV2Container] 设置多语言字符串: " + mapMapOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1() {
        this.mPageShowFinalTime = Long.valueOf(System.currentTimeMillis());
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).helpfulSolutionView.setVisibility(0);
        p1();
        SolveDetailHelper solveDetailHelperM0 = M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.showBottomAsk();
        }
        w0();
    }

    public final void B0(View view, float from, float to, long duration, long startDelay, TimeInterpolator interpolator, final Function0<Unit> onEnd) {
        view.setAlpha(from);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, from, to);
        objectAnimatorOfFloat.setDuration(duration);
        objectAnimatorOfFloat.setStartDelay(startDelay);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        if (onEnd != null) {
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$fadeToAlpha$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    onEnd.invoke();
                }
            });
        }
        objectAnimatorOfFloat.start();
    }

    public final void B1() {
        ToastUtils toastUtils = new ToastUtils();
        toastUtils.setGravity(17, -1, -1);
        if (AppearanceManager.INSTANCE.isDarkMode(KtxKt.getAppContext())) {
            toastUtils.setMode("light");
        } else {
            toastUtils.setMode("dark");
        }
        toastUtils.show(StringUtils.getString(R.string.max_2_regenerations_per_question), new Object[0]);
    }

    public final void C1() {
        FragmentActivity activity;
        try {
            if (getActivity() == null || !isAdded() || (activity = getActivity()) == null) {
                return;
            }
            GoodReviewDialogV2 goodReviewDialogV2 = new GoodReviewDialogV2(activity);
            GoodReviewDialogV2.setTitle$default(goodReviewDialogV2, getString(R.string.enjoy_solvely), null, 2, null).setActionButton(getString(R.string.submit), new Function3() { // from class: com.mathsolvenow.panda.ui.detail.i0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AnswerAttemptFragment.D1(this.a, (String) obj, (List) obj2, ((Integer) obj3).intValue());
                }
            });
            goodReviewDialogV2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.detail.j0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    AnswerAttemptFragment.F1(this.a, dialogInterface);
                }
            });
            goodReviewDialogV2.show();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Failed to show review dialog: " + e.getMessage());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(K0());
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            linkedHashMap.put("error", message);
            FirebaseLogger.INSTANCE.logEvent("review_dialog_show_error", linkedHashMap);
        }
    }

    public final String D0() {
        Object value = this.answerDisplayModel.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final int F0() {
        return ((Number) this.attemptNo.getValue()).intValue();
    }

    public final String G0(String finalAnswer) {
        String strReplaceFirst$default = StringsKt.startsWith$default(finalAnswer, "\n", false, 2, (Object) null) ? StringsKt.replaceFirst$default(finalAnswer, "\n", "", false, 4, (Object) null) : finalAnswer;
        if (StringsKt.contains$default(strReplaceFirst$default, "\n", false, 2, (Object) null)) {
            List listSplit$default = StringsKt.split$default(strReplaceFirst$default, new String[]{"\n"}, false, 2, 2, (Object) null);
            finalAnswer = listSplit$default.size() > 1 ? (String) listSplit$default.get(1) : "";
        }
        return Intrinsics.areEqual(finalAnswer, "") ? strReplaceFirst$default : finalAnswer;
    }

    public final void G1() {
        if (isAdded()) {
            Job job = this.streamJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            this.streamJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragment$startStreamingBinding$1(this, null), 3, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H1() {
        if (isActive()) {
            ConstraintLayout constraintLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "animationLayout");
            if (constraintLayout.getVisibility() == 8) {
                return;
            }
            final AutofitTextView autofitTextView = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).tvSolveAnimation;
            Intrinsics.checkNotNullExpressionValue(autofitTextView, "tvSolveAnimation");
            this.mAnimationHandler.removeCallbacksAndMessages(null);
            autofitTextView.setText(R.string.analyzing_question_concepts);
            autofitTextView.setAlpha(1.0f);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.o
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment.I1(this.a, autofitTextView);
                }
            }, 1330L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.z
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment.J1(autofitTextView, this);
                }
            }, 1670L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.k0
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment.K1(this.a, autofitTextView);
                }
            }, 3800L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.o0
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment.L1(autofitTextView, this);
                }
            }, 4130L);
            this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.p0
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment.M1(this.a, autofitTextView);
                }
            }, 6630L);
        }
    }

    public final String J0() {
        return TextUtils.isEmpty(E0()) ? App.INSTANCE.getAppResolveDetailViewModelV2().getAnswerId() : E0();
    }

    public final String L0(String line) {
        try {
            return StringsKt.contains$default(line, "\n", false, 2, (Object) null) ? StringsKt.trimStart((String) StringsKt.split$default(line, new String[]{"\n"}, false, 0, 6, (Object) null).get(0)).toString() : line;
        } catch (Exception unused) {
            return line;
        }
    }

    public final SolveDetailHelper M0() {
        SolveDetailHelper activity = getActivity();
        if (activity instanceof SolveDetailHelper) {
            return activity;
        }
        return null;
    }

    public final List<String> N0(String line) {
        try {
            if (StringsKt.contains$default(line, "\n", false, 2, (Object) null)) {
                return StringsKt.split$default(line, new String[]{"\n"}, false, 2, 2, (Object) null);
            }
        } catch (Exception unused) {
        }
        return CollectionsKt.emptyList();
    }

    public final boolean O0() {
        return ((Boolean) this.useTeXViewV2.getValue()).booleanValue();
    }

    public final void O1() {
        Long answerStartTime = App.INSTANCE.getAppResolveDetailViewModelV2().getAnswerStartTime(E0());
        if (answerStartTime != null) {
            long jLongValue = answerStartTime.longValue();
            if (this.isUploadFirstToken.get()) {
                return;
            }
            this.isUploadFirstToken.set(true);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solve_time_first_token, MapsKt.mapOf(new Pair[]{TuplesKt.to("use_time", Long.valueOf(System.currentTimeMillis() - jLongValue)), TuplesKt.to("answerPosition", Integer.valueOf(F0())), TuplesKt.to("answerId", E0())}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(WebViewEventV2 event) {
        String str;
        String string;
        String str2 = "";
        if (event instanceof WebViewEventV2.SolveAppendContentV2) {
            str = "stepId=" + ((WebViewEventV2.SolveAppendContentV2) event).getStepId();
        } else if (event instanceof WebViewEventV2.SolveAppendStepTitleV2) {
            str = "stepId=" + ((WebViewEventV2.SolveAppendStepTitleV2) event).getStepId();
        } else if (event instanceof WebViewEventV2.SolveCreateWebViewV2) {
            str = "stepId=" + ((WebViewEventV2.SolveCreateWebViewV2) event).getStepId();
        } else if (event instanceof WebViewEventV2.SolveUpdateStepTitleV2) {
            str = "stepId=" + ((WebViewEventV2.SolveUpdateStepTitleV2) event).getStepId();
        } else if (event instanceof WebViewEventV2.SolveGraphTypeV2) {
            str = "stepId=" + ((WebViewEventV2.SolveGraphTypeV2) event).getStepId();
        } else if (event instanceof WebViewEventV2.SolveAppendQuestionV2) {
            str = "stepId=" + ((WebViewEventV2.SolveAppendQuestionV2) event).getStepId();
        } else {
            str = "";
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(this.TAG_V2, "🔵 [handleEventForTeXViewV2] 收到V2事件: " + event.getClass().getSimpleName() + " " + str);
        TeXViewV2 teXViewV2 = this.texViewV2;
        if (teXViewV2 == null) {
            logUtils.debugInfo(this.TAG_V2, "❌ [handleEventForTeXViewV2] texViewV2为空，跳过事件");
            return;
        }
        if (event instanceof WebViewEventV2.SolveUpdateStepTitleV2) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "step_mapping");
                jSONObject.put("titleStepId", ((WebViewEventV2.SolveUpdateStepTitleV2) event).getStepId());
                jSONObject.put("contentStepId", ((WebViewEventV2.SolveUpdateStepTitleV2) event).getContentStepId());
                teXViewV2.applyEvent(jSONObject);
            } catch (Exception unused) {
            }
            Q0(false);
            return;
        }
        try {
            if (event instanceof WebViewEventV2.SolveRenderTypeV2) {
                WebViewEventV2.SolveRenderTypeV2 solveRenderTypeV2 = (WebViewEventV2.SolveRenderTypeV2) event;
                if (solveRenderTypeV2.getRenderType() == RenderTypeV2.STEP_AND_ANSWER) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("renderType", "STEP_AND_ANSWER");
                        teXViewV2.initOptions(jSONObject2);
                    } catch (Exception unused2) {
                    }
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type", "final_pre");
                        teXViewV2.applyEvent(jSONObject3);
                    } catch (Exception unused3) {
                    }
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("type", "step_content_create");
                        jSONObject4.put("stepId", ((WebViewEventV2.SolveRenderTypeV2) event).getStepId());
                        jSONObject4.put("sectionType", ((WebViewEventV2.SolveRenderTypeV2) event).getSectionType().name());
                        jSONObject4.put("isAnswer", true);
                        LogUtils.INSTANCE.debugInfo(this.TAG_V2, "📝 [handleEventForTeXViewV2] [STEP_AND_ANSWER] 创建前置final answer容器: stepId=" + ((WebViewEventV2.SolveRenderTypeV2) event).getStepId());
                        teXViewV2.applyEvent(jSONObject4);
                    } catch (Exception unused4) {
                    }
                    Q0(false);
                    return;
                }
                if (solveRenderTypeV2.getRenderType() != RenderTypeV2.ONLY_ANSWER) {
                    return;
                }
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("renderType", "ONLY_ANSWER");
                    teXViewV2.initOptions(jSONObject5);
                } catch (Exception unused5) {
                }
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("type", "step_content_create");
                jSONObject6.put("stepId", ((WebViewEventV2.SolveRenderTypeV2) event).getStepId());
                jSONObject6.put("sectionType", ((WebViewEventV2.SolveRenderTypeV2) event).getSectionType().name());
                jSONObject6.put("isAnswer", true);
                LogUtils.INSTANCE.debugInfo(this.TAG_V2, "📝 [handleEventForTeXViewV2] [ONLY_ANSWER] 创建final answer容器: stepId=" + ((WebViewEventV2.SolveRenderTypeV2) event).getStepId());
                teXViewV2.applyEvent(jSONObject6);
            } else {
                if (event instanceof WebViewEventV2.SolveAppendQuestionV2) {
                    this.v2CurrentQid = "q0";
                    try {
                        JSONObject jSONObject7 = new JSONObject();
                        String content = ((WebViewEventV2.SolveAppendQuestionV2) event).getContent();
                        if (content == null) {
                            content = "";
                        }
                        String strL0 = L0(content);
                        if (strL0.length() == 0) {
                            String content2 = ((WebViewEventV2.SolveAppendQuestionV2) event).getContent();
                            if (content2 != null) {
                                str2 = content2;
                            }
                            strL0 = str2;
                        }
                        jSONObject7.put("type", "question");
                        jSONObject7.put("qid", ((WebViewEventV2.SolveAppendQuestionV2) event).getStepId());
                        jSONObject7.put(CampaignEx.JSON_KEY_TITLE, strL0);
                        jSONObject7.put(TtmlNode.TAG_BODY, strL0);
                        logUtils.debugInfo(this.TAG_V2, "📝 [handleEventForTeXViewV2] 发送question事件到H5: stepId=" + ((WebViewEventV2.SolveAppendQuestionV2) event).getStepId());
                        teXViewV2.applyEvent(jSONObject7);
                        return;
                    } catch (Exception e) {
                        LogUtils.INSTANCE.debugInfo(this.TAG_V2, "❌ [handleEventForTeXViewV2] question事件发送失败: " + e.getMessage());
                        return;
                    }
                }
                if (event instanceof WebViewEventV2.SolveAppendStepTitleV2) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("type", "step_title");
                    jSONObject8.put("qid", this.v2CurrentQid);
                    jSONObject8.put("stepId", ((WebViewEventV2.SolveAppendStepTitleV2) event).getStepId());
                    String content3 = ((WebViewEventV2.SolveAppendStepTitleV2) event).getContent();
                    if (content3 != null) {
                        str2 = content3;
                    }
                    jSONObject8.put(CampaignEx.JSON_KEY_TITLE, str2);
                    teXViewV2.applyEvent(jSONObject8);
                } else {
                    if (event instanceof WebViewEventV2.SolveCreateWebViewV2) {
                        try {
                            if (((WebViewEventV2.SolveCreateWebViewV2) event).getSectionType() == SectionTypeV2.FINAL_ANSWER && App.INSTANCE.getAppResolveDetailViewModelV2().getMCurRenderType() != RenderTypeV2.ONLY_ANSWER) {
                                JSONObject jSONObject9 = new JSONObject();
                                jSONObject9.put("type", "bottom_answer_title");
                                logUtils.debugInfo(this.TAG_V2, "📝 [handleEventForTeXViewV2] 创建底部Answer标题");
                                teXViewV2.applyEvent(jSONObject9);
                            }
                            JSONObject jSONObject10 = new JSONObject();
                            jSONObject10.put("type", "step_content_create");
                            jSONObject10.put("stepId", ((WebViewEventV2.SolveCreateWebViewV2) event).getStepId());
                            jSONObject10.put("sectionType", ((WebViewEventV2.SolveCreateWebViewV2) event).getSectionType().name());
                            jSONObject10.put("isAnswer", ((WebViewEventV2.SolveCreateWebViewV2) event).isAnswer());
                            logUtils.debugInfo(this.TAG_V2, "📝 [handleEventForTeXViewV2] 创建step容器: stepId=" + ((WebViewEventV2.SolveCreateWebViewV2) event).getStepId() + ", isAnswer=" + ((WebViewEventV2.SolveCreateWebViewV2) event).isAnswer());
                            teXViewV2.applyEvent(jSONObject10);
                            String content4 = ((WebViewEventV2.SolveCreateWebViewV2) event).getContent();
                            if (content4 != null && content4.length() != 0) {
                                JSONObject jSONObject11 = new JSONObject();
                                jSONObject11.put("type", "step_content_chunk");
                                jSONObject11.put("stepId", ((WebViewEventV2.SolveCreateWebViewV2) event).getStepId());
                                String content5 = ((WebViewEventV2.SolveCreateWebViewV2) event).getContent();
                                if (content5 != null && (string = content5.toString()) != null) {
                                    str2 = string;
                                }
                                jSONObject11.put("content", str2);
                                jSONObject11.put("isFirst", true);
                                teXViewV2.applyEvent(jSONObject11);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            LogUtils.INSTANCE.debugInfo(this.TAG_V2, "❌ [handleEventForTeXViewV2] CreateWebView事件发送失败: " + e2.getMessage());
                            return;
                        }
                    }
                    if (event instanceof WebViewEventV2.SolveAppendContentV2) {
                        try {
                            JSONObject jSONObject12 = new JSONObject();
                            jSONObject12.put("type", "step_content_chunk");
                            jSONObject12.put("stepId", ((WebViewEventV2.SolveAppendContentV2) event).getStepId());
                            String detailContent = ((WebViewEventV2.SolveAppendContentV2) event).getDetailContent();
                            if (detailContent != null) {
                                str2 = detailContent;
                            }
                            jSONObject12.put("content", str2);
                            jSONObject12.put("isFirst", false);
                            String str3 = this.TAG_V2;
                            String stepId = ((WebViewEventV2.SolveAppendContentV2) event).getStepId();
                            String detailContent2 = ((WebViewEventV2.SolveAppendContentV2) event).getDetailContent();
                            logUtils.debugInfo(str3, "📝 [handleEventForTeXViewV2] 发送content事件到H5: stepId=" + stepId + ", contentLength=" + (detailContent2 != null ? detailContent2.length() : 0));
                            teXViewV2.applyEvent(jSONObject12);
                            return;
                        } catch (Exception e3) {
                            LogUtils.INSTANCE.debugInfo(this.TAG_V2, "❌ [handleEventForTeXViewV2] content事件发送失败: " + e3.getMessage());
                            return;
                        }
                    }
                    if (!(event instanceof WebViewEventV2.SolveEmitFinalAnswerV2)) {
                        if (event instanceof WebViewEventV2.SolveDoneV2) {
                            try {
                                JSONObject jSONObject13 = new JSONObject();
                                jSONObject13.put("type", V9EventType.Command.DONE);
                                teXViewV2.applyEvent(jSONObject13);
                            } catch (Exception unused6) {
                            }
                            this.isDone = true;
                            App.INSTANCE.getAppResolveDetailViewModelV2().updateSolveUnred();
                            if (F0() > 0) {
                                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Reanswer_Solve_Success, K0());
                            }
                            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.TRUE);
                            return;
                        }
                        if (!(event instanceof WebViewEventV2.SolveGraphTypeV2)) {
                            if (event instanceof WebViewEventV2.SolveErrorV2) {
                                ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout.setVisibility(8);
                                ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps.setVisibility(8);
                                LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.TRUE);
                                r1(((WebViewEventV2.SolveErrorV2) event).getError());
                                return;
                            }
                            return;
                        }
                        WebViewEventV2.SolveGraphTypeV2 solveGraphTypeV2 = (WebViewEventV2.SolveGraphTypeV2) event;
                        logUtils.debugInfo(this.TAG_V2, "📝 [handleEventForTeXViewV2] 图表事件，使用旧版Native处理: stepId=" + solveGraphTypeV2.getStepId());
                        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
                        h0(linearLayout, solveGraphTypeV2);
                        return;
                    }
                    JSONObject jSONObject14 = new JSONObject();
                    jSONObject14.put("type", "final_answer");
                    jSONObject14.put("html", "");
                    teXViewV2.applyEvent(jSONObject14);
                }
            }
        } catch (Exception unused7) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P1(String userInput, List<String> selectedTags) {
        String solvelyTime;
        AnswerAttemptViewModel answerAttemptViewModel = (AnswerAttemptViewModel) getMViewModel();
        String strI0 = I0();
        SolvedProblem solvedProblem = (SolvedProblem) App.INSTANCE.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
        if (solvedProblem == null || (solvelyTime = solvedProblem.getSolvelyTime()) == null) {
            solvelyTime = "";
        }
        answerAttemptViewModel.feedback(strI0, solvelyTime, selectedTags, userInput, null, F0(), E0(), new Function0() { // from class: com.mathsolvenow.panda.ui.detail.u
            public final Object invoke() {
                return AnswerAttemptFragment.Q1(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(boolean isDone) {
        SolveDetailHelper solveDetailHelperM0 = M0();
        if (solveDetailHelperM0 == null || !solveDetailHelperM0.isNeedShowAnswerOcclusion()) {
            ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout.setVisibility(8);
            return;
        }
        if (!isDone) {
            if (this.isSetAnswerOcclusionHandler.get()) {
                return;
            }
            H0().postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.s
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment.R0(this.a);
                }
            }, 8000L);
            this.isSetAnswerOcclusionHandler.set(true);
            return;
        }
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout.setVisibility(8);
        SolveDetailHelper solveDetailHelperM1 = M0();
        if (solveDetailHelperM1 != null) {
            solveDetailHelperM1.setLayoutAnswerOcclusion(true);
        }
    }

    public final void S0(String questionId, String answerId) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnswerAttemptFragment$initHaveAsk$1(questionId, answerId, this, null), 3, (Object) null);
    }

    public final void Y(LinearLayout lySteps, ArtMoreSelectAnswerInfo answerData) {
        FragmentActivity activity;
        if (answerData == null || (activity = getActivity()) == null) {
            return;
        }
        ArtMoreQuestionView artMoreQuestionView = new ArtMoreQuestionView(activity, null, 0, 6, null);
        artMoreQuestionView.setData(answerData);
        artMoreQuestionView.setupReAnswer(new ReAnswerConfig(activity, I0(), J0(), new SubmitListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addArtMoreQuestionView$1$1$cfg$1
            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.h1(selectedTags, userInput, imageUris);
            }

            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onSubmitAndReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.i1(selectedTags, userInput, imageUris);
            }

            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onSubmitOnly(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.P1(userInput, selectedTags);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.d
            public final Object invoke() {
                return Integer.valueOf(AnswerAttemptFragment.Z(this.a));
            }
        }, this.currentAttemptIsLegacyData || !TextUtils.isEmpty(D0())));
        lySteps.addView(artMoreQuestionView);
        Q0(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0() {
        if (DevicePerformanceDetector.INSTANCE.isLowEndDevice()) {
            try {
                ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).solveAnimationView.setAnimation("lottie/ask_message_loading.json");
                ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).solveAnimationView.setRepeatCount(-1);
                LogUtils.INSTANCE.debugInfo(this.TAG, "✅ 低端设备，使用轻量级 Lottie: ask_message_loading.json");
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "❌ 设置轻量级 Lottie 失败: " + e.getMessage());
            }
        }
    }

    public final void a0(LinearLayout lySteps, ArtSingleSelectAnswerInfo answerData) {
        FragmentActivity activity;
        if (answerData == null || (activity = getActivity()) == null) {
            return;
        }
        ArtSingleJudgeQuestionView artSingleJudgeQuestionView = new ArtSingleJudgeQuestionView(activity, null, 0, 6, null);
        artSingleJudgeQuestionView.setData(answerData);
        artSingleJudgeQuestionView.setupReAnswer(new ReAnswerConfig(activity, I0(), J0(), new SubmitListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addArtSingleJudgeQuestionView$1$1$cfg$1
            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.h1(selectedTags, userInput, imageUris);
            }

            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onSubmitAndReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.i1(selectedTags, userInput, imageUris);
            }

            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onSubmitOnly(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.P1(userInput, selectedTags);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.r
            public final Object invoke() {
                return Integer.valueOf(AnswerAttemptFragment.b0(this.a));
            }
        }, this.currentAttemptIsLegacyData || !TextUtils.isEmpty(D0())));
        lySteps.addView(artSingleJudgeQuestionView);
        Q0(true);
    }

    public final void c0(LinearLayout lySteps, ArtSingleSelectAnswerInfo answerData) {
        FragmentActivity activity;
        if (answerData == null || (activity = getActivity()) == null) {
            return;
        }
        ArtSingleQuestionView artSingleQuestionView = new ArtSingleQuestionView(activity, null, 0, 6, null);
        artSingleQuestionView.setData(answerData);
        artSingleQuestionView.setupReAnswer(new ReAnswerConfig(activity, I0(), J0(), new SubmitListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addArtSingleQuestionView$1$1$cfg$1
            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.h1(selectedTags, userInput, imageUris);
            }

            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onSubmitAndReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.i1(selectedTags, userInput, imageUris);
            }

            @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
            public void onSubmitOnly(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                this.a.P1(userInput, selectedTags);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.g
            public final Object invoke() {
                return Integer.valueOf(AnswerAttemptFragment.d0(this.a));
            }
        }, this.currentAttemptIsLegacyData || !TextUtils.isEmpty(D0())));
        lySteps.addView(artSingleQuestionView);
        Q0(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1() {
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.detail.w
            public final void onChanged(Object obj) {
                AnswerAttemptFragment.d1(this.a, (Boolean) obj);
            }
        });
        UpgradeVipView upgradeVipView = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).upgradeVipView;
        Intrinsics.checkNotNullExpressionValue(upgradeVipView, "upgradeVipView");
        ViewExtKt.clickNoRepeat$default(upgradeVipView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.x
            public final Object invoke(Object obj) {
                return AnswerAttemptFragment.e1(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps.addView(LayoutInflater.from(activity).inflate(R.layout.solvey_stream_detail_item_bootom_answer, (ViewGroup) ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps, false));
        }
    }

    public final void f0(LinearLayout lySteps, final WebViewEventV2.SolveRenderTypeV2 event) {
        Context activity = getActivity();
        if (activity != null) {
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.solvey_stream_detail_item_answer, (ViewGroup) lySteps, false);
            TeXView teXView = (TeXView) viewInflate.findViewById(R.id.answerWebView);
            ReAnswerEntryView reAnswerEntryView = (ReAnswerEntryView) viewInflate.findViewById(R.id.detailReAnswerEntry);
            final LottieAnimationView lottieAnimationViewFindViewById = viewInflate.findViewById(R.id.lottieFinalAnswer);
            RenderTypeV2 renderType = event.getRenderType();
            RenderTypeV2 renderTypeV2 = RenderTypeV2.STEP_AND_ANSWER;
            if (renderType == renderTypeV2) {
                lottieAnimationViewFindViewById.setVisibility(0);
                if (AppearanceManager.INSTANCE.isDarkMode(activity)) {
                    lottieAnimationViewFindViewById.setAnimation("lottie/finalanswer_loading_dark.json");
                } else {
                    lottieAnimationViewFindViewById.setAnimation("lottie/finalanswer_loading.json");
                }
            }
            teXView.setTypingListener(new TeXView.TypingListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addFinalAnswerView$1$1
                @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
                public void onTypingComplete() {
                    if (this.a.isActive()) {
                        this.a.isProcessing = false;
                        this.a.j1();
                        this.a.Q0(true);
                        lottieAnimationViewFindViewById.setVisibility(8);
                        if (event.getRenderType() == RenderTypeV2.STEP_AND_ANSWER) {
                            this.a.isDone = true;
                        }
                    }
                }
            });
            if (event.getRenderType() == renderTypeV2) {
                this.webViewMap.put(event.getStepId(), teXView);
            }
            lySteps.addView(viewInflate);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                reAnswerEntryView.bind(new ReAnswerConfig(activity2, I0(), J0(), new SubmitListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addFinalAnswerView$1$2$cfg$1
                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.h1(selectedTags, userInput, imageUris);
                    }

                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onSubmitAndReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.i1(selectedTags, userInput, imageUris);
                    }

                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onSubmitOnly(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.P1(userInput, selectedTags);
                    }
                }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.h
                    public final Object invoke() {
                        return Integer.valueOf(AnswerAttemptFragment.g0(this.a));
                    }
                }, this.currentAttemptIsLegacyData || !TextUtils.isEmpty(D0())), this);
                reAnswerEntryView.updateVisibilityWithEvent(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(LinearLayout layout, final WebViewEventV2.SolveGraphTypeV2 event) {
        if (getActivity() == null || TextUtils.isEmpty(event.getContent())) {
            return;
        }
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.solvey_stream_graph_item, (ViewGroup) layout, false);
        TeXView teXView = (TeXView) viewInflate.findViewById(R.id.graphView);
        final View viewFindViewById = viewInflate.findViewById(R.id.groupGraphLoading);
        View viewFindViewById2 = viewInflate.findViewById(R.id.layoutGraphFull);
        View viewFindViewById3 = viewInflate.findViewById(R.id.groupGraphFull);
        viewFindViewById3.setVisibility(8);
        teXView.setVisibility(8);
        viewFindViewById.setVisibility(0);
        Intrinsics.checkNotNull(viewFindViewById2);
        ViewExtKt.clickNoRepeat$default(viewFindViewById2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.e
            public final Object invoke(Object obj) {
                return AnswerAttemptFragment.i0(event, this, (View) obj);
            }
        }, 1, null);
        teXView.setIsReplaceFinalAnswer(true);
        teXView.setTypingListener(new AnswerAttemptFragment$addGraphView$2(this, viewFindViewById3, viewFindViewById, teXView));
        teXView.setOnLoadGraphErrorListener(new TeXView.LoadGraphErrorListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addGraphView$3
            @Override // com.mathsolvenow.panda.app.util.TeXView.LoadGraphErrorListener
            public void onError() {
                if (this.a.isActive()) {
                    viewFindViewById.setVisibility(8);
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Load_Graph_Error, this.a.K0());
                }
            }
        });
        int width = teXView.getWidth() > 0 ? teXView.getWidth() : getResources().getDisplayMetrics().widthPixels - NumberExtKt.getDp(48);
        String language = LanguageUtil.INSTANCE.getLanguage();
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = App.INSTANCE.getAppResolveDetailViewModelV2();
        String content = event.getContent();
        if (content == null) {
            content = "";
        }
        String andBuildGraphData$default = AppResolveDetailViewModelV2.parseAndBuildGraphData$default(appResolveDetailViewModelV2, content, width, width, language, false, 16, null);
        if (andBuildGraphData$default != null) {
            teXView.addGraphContent(andBuildGraphData$default);
        }
        this.lastTeXView = teXView;
        this.webViewMap.put(event.getStepId(), teXView);
        layout.addView(viewInflate);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_View, K0());
        if (((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout.getVisibility() != 0) {
            ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).getRoot().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.f
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment.j0(this.a);
                }
            });
        }
    }

    public final void h1(List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
        SolveDetailHelper solveDetailHelperM0 = M0();
        if ((solveDetailHelperM0 != null ? solveDetailHelperM0.getAttemptCount() : 1) > 3) {
            B1();
            return;
        }
        SolveDetailHelper solveDetailHelperM1 = M0();
        if (solveDetailHelperM1 != null) {
            solveDetailHelperM1.performReAnswer(F0(), J0(), selectedTags, userInput, imageUris, false);
        }
    }

    public final void i1(List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
        P1(userInput, selectedTags);
        SolveDetailHelper solveDetailHelperM0 = M0();
        if ((solveDetailHelperM0 != null ? solveDetailHelperM0.getAttemptCount() : 1) > 3) {
            B1();
            return;
        }
        SolveDetailHelper solveDetailHelperM1 = M0();
        if (solveDetailHelperM1 != null) {
            solveDetailHelperM1.performReAnswer(F0(), J0(), selectedTags, userInput, imageUris, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        Z0();
        T0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        SolveDetailHelper solveDetailHelperM0 = M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.addScrollBottomListener(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.s0
                public final Object invoke() {
                    return AnswerAttemptFragment.a1(this.a);
                }
            });
        }
        ConstraintLayout constraintLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).layoutAskHistory;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutAskHistory");
        ViewExtKt.clickNoRepeat$default(constraintLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.t0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragment.b1(this.a, (View) obj);
            }
        }, 1, null);
        c1();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isPositiveHeight() {
        boolean z;
        boolean z2;
        LogUtils logUtils = LogUtils.INSTANCE;
        int i = this.questionType;
        boolean z3 = this.isDone;
        ConstraintLayout constraintLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "animationLayout");
        if (constraintLayout.getVisibility() == 0) {
            z = true;
        } else {
            LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).errorView;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "errorView");
            if (linearLayout.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        Map<String, TeXView> map = this.webViewMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, TeXView> entry : map.entrySet()) {
            if (entry.getValue().getIsTypingRendering()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        boolean zIsEmpty = linkedHashMap.isEmpty();
        TeXViewV2 teXViewV2 = this.texViewV2;
        Boolean boolValueOf = teXViewV2 != null ? Boolean.valueOf(teXViewV2.getIsTypingRendering()) : null;
        logUtils.debugInfo("流式", "questionType:" + i + ",isDone :" + z3 + " animationVisible:" + z + " isEmpty:" + zIsEmpty + " texViewV2Rendering:" + boolValueOf + " mapRendering:" + this.webViewMap.size());
        if (O0()) {
            if (this.questionType == SolveQuestionType.NORMAL.getValue()) {
                TeXViewV2 teXViewV3 = this.texViewV2;
                if (teXViewV3 != null ? teXViewV3.getIsTypingRendering() : true) {
                    z2 = false;
                } else {
                    Map<String, TeXView> map2 = this.webViewMap;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, TeXView> entry2 : map2.entrySet()) {
                        if (entry2.getValue().getIsTypingRendering()) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (linkedHashMap2.isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            } else {
                z2 = this.isDone;
            }
            ConstraintLayout constraintLayout2 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "animationLayout");
            if (!(constraintLayout2.getVisibility() == 0)) {
                LinearLayout linearLayout2 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).errorView;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "errorView");
                if (!(linearLayout2.getVisibility() == 0) && !z2) {
                    return false;
                }
            }
            return true;
        }
        if (this.questionType == SolveQuestionType.NORMAL.getValue()) {
            ConstraintLayout constraintLayout3 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "animationLayout");
            if (!(constraintLayout3.getVisibility() == 0)) {
                LinearLayout linearLayout3 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).errorView;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "errorView");
                if (!(linearLayout3.getVisibility() == 0)) {
                    Map<String, TeXView> map3 = this.webViewMap;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry<String, TeXView> entry3 : map3.entrySet()) {
                        if (entry3.getValue().getIsTypingRendering()) {
                            linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                    if (!linkedHashMap3.isEmpty()) {
                        return false;
                    }
                }
            }
        } else {
            ConstraintLayout constraintLayout4 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "animationLayout");
            if (!(constraintLayout4.getVisibility() == 0)) {
                LinearLayout linearLayout4 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).errorView;
                Intrinsics.checkNotNullExpressionValue(linearLayout4, "errorView");
                if (!(linearLayout4.getVisibility() == 0) && !this.isDone) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j1() {
        String string;
        SolveDetailHelper solveDetailHelperM0;
        if (!isActive() || this.isProcessing || this.eventQueue.isEmpty()) {
            return;
        }
        WebViewEventV2 webViewEventV2 = (WebViewEventV2) this.eventQueue.first();
        if (webViewEventV2 instanceof WebViewEventV2.ArtSingleJudgeFinishDataV2) {
            this.eventQueue.removeFirst();
            LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
            WebViewEventV2.ArtSingleJudgeFinishDataV2 artSingleJudgeFinishDataV2 = (WebViewEventV2.ArtSingleJudgeFinishDataV2) webViewEventV2;
            a0(linearLayout, artSingleJudgeFinishDataV2.getAnswerData());
            if (artSingleJudgeFinishDataV2.isStream()) {
                O1();
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.ArtMoreFinishDataV2) {
            this.eventQueue.removeFirst();
            LinearLayout linearLayout2 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "lySteps");
            WebViewEventV2.ArtMoreFinishDataV2 artMoreFinishDataV2 = (WebViewEventV2.ArtMoreFinishDataV2) webViewEventV2;
            Y(linearLayout2, artMoreFinishDataV2.getAnswerData());
            if (artMoreFinishDataV2.isStream()) {
                O1();
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.ArtSingleFinishDataV2) {
            this.eventQueue.removeFirst();
            LinearLayout linearLayout3 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
            Intrinsics.checkNotNullExpressionValue(linearLayout3, "lySteps");
            WebViewEventV2.ArtSingleFinishDataV2 artSingleFinishDataV2 = (WebViewEventV2.ArtSingleFinishDataV2) webViewEventV2;
            c0(linearLayout3, artSingleFinishDataV2.getAnswerData());
            if (artSingleFinishDataV2.isStream()) {
                O1();
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveGraphTypeV2) {
            this.eventQueue.removeFirst();
            LinearLayout linearLayout4 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
            Intrinsics.checkNotNullExpressionValue(linearLayout4, "lySteps");
            h0(linearLayout4, (WebViewEventV2.SolveGraphTypeV2) webViewEventV2);
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveDoneV2) {
            this.eventQueue.removeFirst();
            this.isDone = true;
            l1();
            App.INSTANCE.getAppResolveDetailViewModelV2().updateSolveUnred();
            for (Map.Entry<String, StepTitleData> entry : this.mStepTitleMap.entrySet()) {
                entry.getValue().getAskView().setVisibility(0);
                entry.getValue().getAskView().setImageResource(R.mipmap.ic_step_doubt);
                entry.getValue().getAskView().setEnabled(true);
            }
            SolveDetailHelper solveDetailHelperM1 = M0();
            if (solveDetailHelperM1 != null) {
                solveDetailHelperM1.showBottomAsk();
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Success_Model, K0());
            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boolean.TRUE);
            if (this.questionType != SolveQuestionType.NORMAL.getValue() && (solveDetailHelperM0 = M0()) != null) {
                solveDetailHelperM0.updatePagerHeightForCurrentPage(true, F0(), D0());
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveRenderTypeV2) {
            this.eventQueue.removeFirst();
            LinearLayout linearLayout5 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
            Intrinsics.checkNotNullExpressionValue(linearLayout5, "lySteps");
            WebViewEventV2.SolveRenderTypeV2 solveRenderTypeV2 = (WebViewEventV2.SolveRenderTypeV2) webViewEventV2;
            f0(linearLayout5, solveRenderTypeV2);
            if (solveRenderTypeV2.getRenderType() == RenderTypeV2.STEP_AND_ANSWER) {
                Q0(false);
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveEmitFinalAnswerV2) {
            this.eventQueue.removeFirst();
            this.curAddType = ((WebViewEventV2.SolveEmitFinalAnswerV2) webViewEventV2).getSectionType();
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveAppendStepTitleV2) {
            TeXView teXView = this.lastTeXView;
            if (teXView != null && teXView.getIsTyping()) {
                return;
            }
            this.eventQueue.removeFirst();
            if (O0()) {
                this.curAddType = ((WebViewEventV2.SolveAppendStepTitleV2) webViewEventV2).getSectionType();
                Q0(false);
            } else {
                WebViewEventV2.SolveAppendStepTitleV2 solveAppendStepTitleV2 = (WebViewEventV2.SolveAppendStepTitleV2) webViewEventV2;
                o0(solveAppendStepTitleV2);
                this.curAddType = solveAppendStepTitleV2.getSectionType();
                Q0(false);
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveUpdateStepTitleV2) {
            this.eventQueue.removeFirst();
            WebViewEventV2.SolveUpdateStepTitleV2 solveUpdateStepTitleV2 = (WebViewEventV2.SolveUpdateStepTitleV2) webViewEventV2;
            StepTitleData stepTitleData = this.mStepTitleMap.get(solveUpdateStepTitleV2.getStepId());
            if (stepTitleData != null) {
                stepTitleData.setUpdateTitleEvent(solveUpdateStepTitleV2);
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveCreateWebViewV2) {
            TeXView teXView2 = this.lastTeXView;
            if (teXView2 != null && teXView2.getIsTyping()) {
                return;
            }
            this.eventQueue.removeFirst();
            if (O0()) {
                this.curAddType = ((WebViewEventV2.SolveCreateWebViewV2) webViewEventV2).getSectionType();
            } else {
                WebViewEventV2.SolveCreateWebViewV2 solveCreateWebViewV2 = (WebViewEventV2.SolveCreateWebViewV2) webViewEventV2;
                if (solveCreateWebViewV2.getSectionType() == SectionTypeV2.FINAL_ANSWER && App.INSTANCE.getAppResolveDetailViewModelV2().getMCurRenderType() != RenderTypeV2.ONLY_ANSWER) {
                    e0();
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    LinearLayout linearLayout6 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
                    Intrinsics.checkNotNullExpressionValue(linearLayout6, "lySteps");
                    s0(activity, linearLayout6, solveCreateWebViewV2);
                }
                this.curAddType = solveCreateWebViewV2.getSectionType();
            }
            Q0(false);
            O1();
            TeXView teXView3 = this.lastTeXView;
            if (teXView3 != null && teXView3.getIsTyping()) {
                return;
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveAppendQuestionV2) {
            TeXView teXView4 = this.lastTeXView;
            if (teXView4 != null && teXView4.getIsTyping()) {
                return;
            }
            this.eventQueue.removeFirst();
            if (O0()) {
                this.curAddType = ((WebViewEventV2.SolveAppendQuestionV2) webViewEventV2).getSectionType();
            } else {
                LinearLayout linearLayout7 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
                Intrinsics.checkNotNullExpressionValue(linearLayout7, "lySteps");
                WebViewEventV2.SolveAppendQuestionV2 solveAppendQuestionV2 = (WebViewEventV2.SolveAppendQuestionV2) webViewEventV2;
                m0(linearLayout7, solveAppendQuestionV2.getContent());
                this.curAddType = solveAppendQuestionV2.getSectionType();
            }
        } else if (webViewEventV2 instanceof WebViewEventV2.SolveAppendContentV2) {
            this.eventQueue.removeFirst();
            if (!O0()) {
                if (this.curAddType == SectionTypeV2.QUESTION) {
                    String strL0 = L0(((WebViewEventV2.SolveAppendContentV2) webViewEventV2).getDetailContent());
                    if (this.questionNumber == 1) {
                        getResources().getString(R.string.solving_steps);
                        string = StringUtils.getString(R.string.solving_steps);
                    } else {
                        string = strL0;
                    }
                    AppCompatTextView appCompatTextView = (AppCompatTextView) CollectionsKt.lastOrNull(this.questionList);
                    if (appCompatTextView != null) {
                        appCompatTextView.setText(string);
                    }
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) CollectionsKt.lastOrNull(this.questionList);
                    if (appCompatTextView2 != null) {
                        appCompatTextView2.setTag(strL0);
                    }
                } else {
                    WebViewEventV2.SolveAppendContentV2 solveAppendContentV2 = (WebViewEventV2.SolveAppendContentV2) webViewEventV2;
                    TeXView teXView5 = this.webViewMap.get(solveAppendContentV2.getStepId());
                    if (teXView5 != null) {
                        TeXView.appendContent$default(teXView5, solveAppendContentV2.getDetailContent(), null, 2, null);
                    }
                }
            }
        }
        j1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(Context context, LinearLayout layout, AnswerJsonObject answerData) {
        String value;
        ArrayList<String> arrayList;
        if (answerData == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        String finalAnswer = answerData.getFinalAnswer();
        if (finalAnswer == null) {
            finalAnswer = "";
        }
        Regex regex = new Regex("<graph>(.*?)</graph>");
        MatchResult matchResultFind$default = Regex.find$default(regex, finalAnswer, 0, 2, (Object) null);
        if (matchResultFind$default != null) {
            MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
            value = matchGroup != null ? matchGroup.getValue() : null;
            finalAnswer = StringsKt.trim(regex.replace(finalAnswer, "")).toString();
        } else {
            value = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(R.layout.solvey_stream_detail_item_answer, (ViewGroup) layout, false);
        TeXView teXView = (TeXView) viewInflate.findViewById(R.id.answerWebView);
        if (TextUtils.isEmpty(finalAnswer)) {
            teXView.setVisibility(8);
        } else {
            teXView.setVisibility(0);
            teXView.refreshAllContent(G0(finalAnswer));
            this.webViewMap.put(String.valueOf(teXView.hashCode()), teXView);
        }
        ReAnswerEntryView reAnswerEntryView = (ReAnswerEntryView) viewInflate.findViewById(R.id.detailReAnswerEntry);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            reAnswerEntryView.bind(new ReAnswerConfig(activity, I0(), J0(), new SubmitListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addMoreQuestionAllViews$1$cfg$1
                @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                public void onReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                    Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                    Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                    Intrinsics.checkNotNullParameter(userInput, "userInput");
                    Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                    this.a.h1(selectedTags, userInput, imageUris);
                }

                @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                public void onSubmitAndReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                    Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                    Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                    Intrinsics.checkNotNullParameter(userInput, "userInput");
                    Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                    this.a.i1(selectedTags, userInput, imageUris);
                }

                @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                public void onSubmitOnly(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                    Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                    Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                    Intrinsics.checkNotNullParameter(userInput, "userInput");
                    Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                    this.a.P1(userInput, selectedTags);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.q
                public final Object invoke() {
                    return Integer.valueOf(AnswerAttemptFragment.l0(this.a));
                }
            }, this.currentAttemptIsLegacyData || !TextUtils.isEmpty(D0())), this);
            reAnswerEntryView.updateVisibilityWithEvent(true);
        }
        layout.addView(viewInflate);
        List<Questions> questions = answerData.getQuestions();
        int i = 24;
        if (questions != null) {
            for (Questions questions2 : questions) {
                String strL0 = L0(questions2.getQuestion());
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.solvey_stream_detail_item_question, (ViewGroup) layout, false);
                AppCompatTextView appCompatTextViewFindViewById = viewInflate2.findViewById(R.id.tvQuestion);
                if (!TextUtils.isEmpty(strL0)) {
                    appCompatTextViewFindViewById.setText(strL0);
                    layout.addView(viewInflate2);
                }
                List<QuestionSteps> questionSteps = questions2.getQuestionSteps();
                if (questionSteps != null) {
                    List<QuestionSteps> list = questionSteps;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((QuestionSteps) it.next()).getQuestionStepBody());
                    }
                } else {
                    arrayList = null;
                }
                Rect rect = new Rect(NumberExtKt.getDp(i), NumberExtKt.getDp(i), NumberExtKt.getDp(i), NumberExtKt.getDp(8));
                Rect rect2 = new Rect(NumberExtKt.getDp(i), NumberExtKt.getDp(0), NumberExtKt.getDp(i), NumberExtKt.getDp(8));
                if (arrayList != null) {
                    for (String str : arrayList) {
                        String finalAnswer2 = answerData.getFinalAnswer();
                        if (finalAnswer2 == null || finalAnswer2.length() == 0) {
                            Intrinsics.checkNotNull(layoutInflaterFrom);
                            r0(layoutInflaterFrom, layout, str, rect);
                        } else {
                            List<String> listN0 = N0(str);
                            if (listN0.size() == 2) {
                                Intrinsics.checkNotNull(layoutInflaterFrom);
                                n0(layoutInflaterFrom, layout, listN0.get(0), listN0.get(1));
                                r0(layoutInflaterFrom, layout, listN0.get(1), rect2);
                            } else {
                                Intrinsics.checkNotNull(layoutInflaterFrom);
                                r0(layoutInflaterFrom, layout, str, rect);
                            }
                        }
                    }
                }
                i = 24;
            }
        }
        if (!TextUtils.isEmpty(finalAnswer)) {
            String strG0 = G0(finalAnswer);
            e0();
            View viewInflate3 = layoutInflaterFrom.inflate(R.layout.solvey_stream_detail_item, (ViewGroup) layout, false);
            TeXView teXView2 = (TeXView) viewInflate3.findViewById(R.id.webview);
            teXView2.setIsReplaceFinalAnswer(true);
            LinearLayout linearLayout = (LinearLayout) viewInflate3.findViewById(R.id.layoutItem);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(NumberExtKt.getDp(24), NumberExtKt.getDp(16), NumberExtKt.getDp(24), NumberExtKt.getDp(0));
            linearLayout.setLayoutParams(layoutParams2);
            teXView2.refreshAllContent(strG0);
            layout.addView(viewInflate3);
        }
        if (value != null && value.length() != 0) {
            h0(layout, new WebViewEventV2.SolveGraphTypeV2("graph_" + System.currentTimeMillis(), "<graph>" + value + "</graph>"));
        }
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout.setVisibility(8);
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).helpfulSolutionView.setVisibility(0);
        A1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1() {
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout.setVisibility(8);
        if (this.eventQueue.isEmpty() && this.isDone) {
            A1();
        }
    }

    public final void m0(LinearLayout lySteps, String content) {
        AppCompatTextView appCompatTextView;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i = this.questionNumber + 1;
            this.questionNumber = i;
            if (i > 1 && (appCompatTextView = (AppCompatTextView) CollectionsKt.getOrNull(this.questionList, 0)) != null) {
                Object tag = appCompatTextView.getTag();
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = "";
                }
                appCompatTextView.setText(str);
            }
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.solvey_stream_detail_item_question, (ViewGroup) lySteps, false);
            AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(R.id.tvQuestion);
            appCompatTextViewFindViewById.setText(content);
            List<AppCompatTextView> list = this.questionList;
            Intrinsics.checkNotNull(appCompatTextViewFindViewById);
            list.add(appCompatTextViewFindViewById);
            lySteps.addView(viewInflate);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(AnswerAttemptEntity attempt) {
        if (!isAdded() || attempt == null) {
            return;
        }
        String streamContent = attempt.getStreamContent();
        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
        linearLayout.removeAllViews();
        SolveQuestionType solveQuestionTypeFromValue = SolveQuestionType.INSTANCE.fromValue(this.questionType);
        int i = solveQuestionTypeFromValue == null ? -1 : WhenMappings.$EnumSwitchMapping$0[solveQuestionTypeFromValue.ordinal()];
        ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo = null;
        AnswerJsonObject answerJsonObject = null;
        ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo = null;
        ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo2 = null;
        if (i == 1) {
            if (streamContent == null) {
                streamContent = "";
            }
            try {
                artSingleSelectAnswerInfo = (ArtSingleSelectAnswerInfo) GsonUtils.fromJson(streamContent, ArtSingleSelectAnswerInfo.class);
            } catch (Exception unused) {
            }
            y0(artSingleSelectAnswerInfo);
        } else if (i == 2) {
            if (streamContent == null) {
                streamContent = "";
            }
            try {
                artSingleSelectAnswerInfo2 = (ArtSingleSelectAnswerInfo) GsonUtils.fromJson(streamContent, ArtSingleSelectAnswerInfo.class);
            } catch (Exception unused2) {
            }
            z0(artSingleSelectAnswerInfo2);
        } else if (i != 3) {
            if (streamContent == null) {
                streamContent = "";
            }
            try {
                answerJsonObject = (AnswerJsonObject) GsonUtils.fromJson(streamContent, AnswerJsonObject.class);
            } catch (Exception unused3) {
            }
            if (!O0() || answerJsonObject == null) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    LinearLayout linearLayout2 = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
                    Intrinsics.checkNotNullExpressionValue(linearLayout2, "lySteps");
                    k0(activity, linearLayout2, answerJsonObject);
                }
            } else {
                A0();
                n1(answerJsonObject);
            }
        } else {
            if (streamContent == null) {
                streamContent = "";
            }
            try {
                artMoreSelectAnswerInfo = (ArtMoreSelectAnswerInfo) GsonUtils.fromJson(streamContent, ArtMoreSelectAnswerInfo.class);
            } catch (Exception unused4) {
            }
            x0(artMoreSelectAnswerInfo);
        }
        S0(attempt.getQuestionId(), attempt.getAnswerId());
        LogUtils.INSTANCE.debugInfo("流式", "历史记录渲染，renderHistoryFromContent，调用 updatePagerHeightForCurrentPage");
        SolveDetailHelper solveDetailHelperM0 = M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.updatePagerHeightForCurrentPage(false, F0(), D0());
        }
    }

    public final void n0(LayoutInflater inflater, ViewGroup layout, final String stepTitleContent, final String stepContentText) {
        View viewInflate = inflater.inflate(R.layout.solvey_stream_detail_step_item, layout, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.viewDoubt);
        imageView.setImageResource(R.mipmap.ic_step_doubt);
        imageView.setVisibility(0);
        Intrinsics.checkNotNull(imageView);
        ViewExtKt.clickNoRepeat$default(imageView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.y
            public final Object invoke(Object obj) {
                return AnswerAttemptFragment.q0(this.a, stepTitleContent, stepContentText, (View) obj);
            }
        }, 1, null);
        ((TeXView) viewInflate.findViewById(R.id.latexViewTitle)).refreshAllContent(stepTitleContent);
        layout.addView(viewInflate);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n1(AnswerJsonObject obj) {
        boolean z;
        String questionStepBody;
        String str;
        TeXViewV2 teXViewV2 = this.texViewV2;
        if (teXViewV2 == null) {
            return;
        }
        try {
            LogUtils.INSTANCE.debugInfo(this.TAG_V2, "📚 [sendHistoryToTeXViewV2] 开始发送历史数据到H5");
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            List<Questions> questions = obj.getQuestions();
            if (questions != null) {
                Iterator it = questions.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Questions questions2 = (Questions) next;
                    String strL0 = L0(questions2.getQuestion());
                    if (strL0.length() == 0) {
                        strL0 = questions2.getQuestion();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", String.valueOf(questions2.hashCode()));
                    jSONObject2.put(CampaignEx.JSON_KEY_TITLE, strL0);
                    jSONObject2.put(TtmlNode.TAG_BODY, strL0);
                    JSONArray jSONArray2 = new JSONArray();
                    List<QuestionSteps> questionSteps = questions2.getQuestionSteps();
                    if (questionSteps != null) {
                        Iterator it2 = questionSteps.iterator();
                        while (it2.hasNext()) {
                            QuestionSteps questionSteps2 = (QuestionSteps) it2.next();
                            JSONObject jSONObject3 = new JSONObject();
                            Iterator it3 = it;
                            int i3 = i2;
                            Iterator it4 = it2;
                            jSONObject3.put("id", String.valueOf((questionSteps2.getQuestionStepTitle() + questionSteps2.getQuestionStepBody()).hashCode()));
                            String finalAnswer = obj.getFinalAnswer();
                            if (finalAnswer == null || finalAnswer.length() == 0) {
                                questionStepBody = questionSteps2.getQuestionStepBody();
                            } else {
                                List<String> listN0 = N0(questionSteps2.getQuestionStepBody());
                                if (listN0.size() == 2) {
                                    str = listN0.get(0);
                                    questionStepBody = listN0.get(1);
                                } else {
                                    questionStepBody = questionSteps2.getQuestionStepBody();
                                }
                                jSONObject3.put(CampaignEx.JSON_KEY_TITLE, str);
                                jSONObject3.put(TtmlNode.TAG_BODY, questionStepBody);
                                JSONArray jSONArray3 = new JSONArray();
                                jSONArray3.put(questionStepBody);
                                jSONObject3.put("contents", jSONArray3);
                                jSONArray2.put(jSONObject3);
                                it = it3;
                                i2 = i3;
                                it2 = it4;
                            }
                            str = "";
                            jSONObject3.put(CampaignEx.JSON_KEY_TITLE, str);
                            jSONObject3.put(TtmlNode.TAG_BODY, questionStepBody);
                            JSONArray jSONArray4 = new JSONArray();
                            jSONArray4.put(questionStepBody);
                            jSONObject3.put("contents", jSONArray4);
                            jSONArray2.put(jSONObject3);
                            it = it3;
                            i2 = i3;
                            it2 = it4;
                        }
                    }
                    Iterator it5 = it;
                    int i4 = i2;
                    jSONObject2.put("steps", jSONArray2);
                    jSONArray.put(jSONObject2);
                    LogUtils logUtils = LogUtils.INSTANCE;
                    String str2 = this.TAG_V2;
                    List<QuestionSteps> questionSteps3 = questions2.getQuestionSteps();
                    logUtils.debugInfo(str2, "📚 [sendHistoryToTeXViewV2] Question " + i + ": stepsCount=" + (questionSteps3 != null ? questionSteps3.size() : 0));
                    it = it5;
                    i = i4;
                }
            }
            jSONObject.put("questions", jSONArray);
            String finalAnswer2 = obj.getFinalAnswer();
            if (finalAnswer2 == null) {
                finalAnswer2 = "";
            }
            Regex regex = new Regex("<graph>(.*?)</graph>");
            String value = null;
            MatchResult matchResultFind$default = Regex.find$default(regex, finalAnswer2, 0, 2, (Object) null);
            if (matchResultFind$default != null) {
                z = true;
                MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
                value = matchGroup != null ? matchGroup.getValue() : null;
                finalAnswer2 = StringsKt.trim(regex.replace(finalAnswer2, "")).toString();
                LogUtils.INSTANCE.debugInfo(this.TAG_V2, "📚 [sendHistoryToTeXViewV2] 检测到图表内容，长度=" + (value != null ? value.length() : 0));
            } else {
                z = true;
            }
            jSONObject.put("finalAnswer", finalAnswer2);
            if (value != null) {
                jSONObject.put("graphContent", value);
            }
            jSONObject.put("renderType", "HISTORY");
            jSONObject.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, I0());
            jSONObject.put("answerId", J0());
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", "history");
            jSONObject4.put("payload", jSONObject);
            LogUtils logUtils2 = LogUtils.INSTANCE;
            String str3 = this.TAG_V2;
            List<Questions> questions3 = obj.getQuestions();
            logUtils2.debugInfo(str3, "📚 [sendHistoryToTeXViewV2] 发送历史数据: questionsCount=" + (questions3 != null ? questions3.size() : 0) + ", hasFinalAnswer=" + (finalAnswer2.length() > 0 ? z : false) + ", hasGraph=" + (value != null ? z : false));
            teXViewV2.applyEvent(jSONObject4);
            if (value != null) {
                logUtils2.debugInfo(this.TAG_V2, "📚 [sendHistoryToTeXViewV2] 使用旧版Native逻辑渲染图表");
                final WebViewEventV2.SolveGraphTypeV2 solveGraphTypeV2 = new WebViewEventV2.SolveGraphTypeV2("history_graph_" + System.currentTimeMillis(), "<graph>" + value + "</graph>");
                H0().postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnswerAttemptFragment.o1(this.a, solveGraphTypeV2);
                    }
                }, 300L);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG_V2, "❌ [sendHistoryToTeXViewV2] 发送历史数据失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(final WebViewEventV2.SolveAppendStepTitleV2 event) {
        if (getActivity() != null) {
            View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.solvey_stream_detail_step_item, (ViewGroup) ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps, false);
            final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.viewDoubt);
            final TeXView teXView = (TeXView) viewInflate.findViewById(R.id.latexViewTitle);
            teXView.setTypingListener(new TeXView.TypingListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addStepTitleView$1$1$1
                @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
                public void onTypingComplete() {
                    if (this.a.isActive()) {
                        this.a.isProcessing = false;
                        this.a.j1();
                        this.a.Q0(false);
                    }
                }
            });
            teXView.setOnRequestScrollToBottomListener(new TeXView.OnRequestScrollToBottomListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addStepTitleView$1$1$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.mathsolvenow.panda.app.util.TeXView.OnRequestScrollToBottomListener
                public void onRequestScrollToBottom() {
                    SolveDetailHelper solveDetailHelperM0;
                    if (this.a.isActive()) {
                        this.a.Q0(false);
                        SolveDetailHelper solveDetailHelperM1 = this.a.M0();
                        if (solveDetailHelperM1 == null || !solveDetailHelperM1.getAutoScrollEnabled() || ((LayoutAnswerAttemptPlaceholderBinding) this.a.getMDatabind()).animationLayout.getVisibility() == 0 || (solveDetailHelperM0 = this.a.M0()) == null) {
                            return;
                        }
                        solveDetailHelperM0.scrollOuterToBottom();
                    }
                }
            });
            Intrinsics.checkNotNull(imageView);
            ViewExtKt.clickNoRepeat$default(imageView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.t
                public final Object invoke(Object obj) {
                    return AnswerAttemptFragment.p0(this.a, imageView, teXView, event, (View) obj);
                }
            }, 1, null);
            for (Map.Entry<String, StepTitleData> entry : this.mStepTitleMap.entrySet()) {
                entry.getValue().getAskView().setVisibility(0);
                entry.getValue().getAskView().setEnabled(false);
            }
            this.lastTeXView = teXView;
            this.webViewMap.put(event.getStepId(), teXView);
            this.mStepTitleMap.put(event.getStepId(), new StepTitleData(event, imageView, null, 4, null));
            ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps.addView(viewInflate);
        }
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmDbFragment
    public void onDestroyView() {
        super.onDestroyView();
        LogUtils.INSTANCE.debugInfo("AnswerAttemptFragment destory");
        this.webViewMap.clear();
        H0().removeCallbacksAndMessages(null);
        this.mAnimationHandler.removeCallbacksAndMessages(null);
        TeXViewV2 teXViewV2 = this.texViewV2;
        if (teXViewV2 != null) {
            teXViewV2.onFragmentDestroyView();
        }
    }

    public final void onNoLongerLast() {
        Job job = this.streamJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.streamJob = null;
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment
    public void onPause() {
        super.onPause();
        TeXViewV2 teXViewV2 = this.texViewV2;
        if (teXViewV2 != null) {
            teXViewV2.onFragmentPause();
        }
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        super.onResume();
        TeXViewV2 teXViewV2 = this.texViewV2;
        if (teXViewV2 != null) {
            teXViewV2.onFragmentResume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1() {
        if (CacheUtil.INSTANCE.isPlusUser()) {
            ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).upgradeVipView.setVisibility(8);
            return;
        }
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).upgradeVipView.setVisibility(0);
        if (this.isUploadShowVipBuy) {
            return;
        }
        this.isUploadShowVipBuy = true;
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Page_Plus_Entry_Show, K0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1() {
        if (this.isHaveAsk) {
            ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).layoutAskHistory.setVisibility(0);
            SolveDetailHelper solveDetailHelperM0 = M0();
            if (solveDetailHelperM0 != null) {
                solveDetailHelperM0.setPagerHeightWrap(F0(), D0());
            }
            SolveDetailHelper solveDetailHelperM1 = M0();
            if (solveDetailHelperM1 != null) {
                solveDetailHelperM1.updatePagerHeightForCurrentPage(false, F0(), D0());
            }
        }
    }

    public final void r0(LayoutInflater inflater, ViewGroup layout, String step, Rect marginRect) {
        View viewInflate = inflater.inflate(R.layout.solvey_stream_detail_item, layout, false);
        TeXView teXView = (TeXView) viewInflate.findViewById(R.id.webview);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layoutItem);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(marginRect.left, marginRect.top, marginRect.right, marginRect.bottom);
        linearLayout.setLayoutParams(layoutParams2);
        teXView.refreshAllContent(step);
        teXView.setTypingListener(new TeXView.TypingListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addStepView$1
            @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
            public void onTypingComplete() {
                this.a.Q0(true);
            }
        });
        layout.addView(viewInflate);
        String strEncryptMD5ToString = EncryptUtils.encryptMD5ToString(step);
        Intrinsics.checkNotNullExpressionValue(strEncryptMD5ToString, "encryptMD5ToString(...)");
        String lowerCase = strEncryptMD5ToString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.webViewMap.put(lowerCase, teXView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r1(Throwable t) {
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).animationLayout.setVisibility(8);
        ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).errorView.setVisibility(0);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String message = t.getMessage();
        if (message == null) {
            message = "";
        }
        firebaseLogger.logEvent("solve_stream_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("error", message), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, I0()), TuplesKt.to("answerPosition", Integer.valueOf(F0())), TuplesKt.to("answerId", E0())}));
        SolveDetailHelper solveDetailHelperM0 = M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.updatePagerHeightForCurrentPage(false, F0(), D0());
        }
        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).errorView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "errorView");
        ViewExtKt.clickNoRepeat$default(linearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.q0
            public final Object invoke(Object obj) {
                return AnswerAttemptFragment.s1(this.a, (View) obj);
            }
        }, 1, null);
    }

    public final void s0(Context context, LinearLayout layout, final WebViewEventV2.SolveCreateWebViewV2 event) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.solvey_stream_detail_item, (ViewGroup) layout, false);
        TeXView teXView = (TeXView) viewInflate.findViewById(R.id.webview);
        teXView.setIsReplaceFinalAnswer(true);
        teXView.setTypingListener(new TeXView.TypingListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$addViews$1
            @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
            public void onTypingComplete() {
                if (this.a.isActive()) {
                    this.a.isProcessing = false;
                    this.a.j1();
                    WebViewEventV2.SolveRenderTypeV2 solveRenderTypeV2 = this.a.mCurType;
                    if ((solveRenderTypeV2 != null ? solveRenderTypeV2.getRenderType() : null) == RenderTypeV2.STEP_AND_ANSWER && event.isAnswer()) {
                        this.a.isDone = true;
                    }
                    this.a.Q0(false);
                    if (this.a.eventQueue.isEmpty() && this.a.isDone) {
                        this.a.A1();
                    }
                }
            }
        });
        teXView.setOnRequestScrollToBottomListener(new AnswerAttemptFragment$addViews$2(this));
        TeXView.appendContent$default(teXView, String.valueOf(event.getContent()), null, 2, null);
        this.lastTeXView = teXView;
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.layoutItem);
        this.webViewMap.put(event.getStepId(), teXView);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (!event.isAnswer() || this.questionList.isEmpty()) {
            marginLayoutParams.setMargins(NumberExtKt.getDp(24), NumberExtKt.getDp(8), NumberExtKt.getDp(24), NumberExtKt.getDp(8));
        } else {
            marginLayoutParams.setMargins(NumberExtKt.getDp(24), NumberExtKt.getDp(16), NumberExtKt.getDp(24), NumberExtKt.getDp(0));
        }
        viewGroup.setLayoutParams(marginLayoutParams);
        layout.addView(viewInflate);
    }

    public final void t1() {
        if (this.reAnswerGroup <= 0) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                final SolutionFeedbackDialog solutionFeedbackDialog = new SolutionFeedbackDialog(activity);
                solutionFeedbackDialog.show(new Function2() { // from class: com.mathsolvenow.panda.ui.detail.f0
                    public final Object invoke(Object obj, Object obj2) {
                        return AnswerAttemptFragment.w1(this.a, solutionFeedbackDialog, (String) obj, (List) obj2);
                    }
                });
                return;
            }
            return;
        }
        if (isAdded()) {
            SolveDetailHelper solveDetailHelperM0 = M0();
            int i = ((solveDetailHelperM0 != null ? solveDetailHelperM0.getAttemptCount() : 1) > 2 || !TextUtils.isEmpty(D0())) ? 2 : 1;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                ReAnswerBottomSheetDialog.INSTANCE.show(activity2, I0(), J0(), i, new SubmitListener() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$showFeedBackDialog$1$1
                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.h1(selectedTags, userInput, imageUris);
                    }

                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onSubmitAndReAnswer(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.i1(selectedTags, userInput, imageUris);
                    }

                    @Override // com.mathsolvenow.panda.ui.dialog.SubmitListener
                    public void onSubmitOnly(String questionId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris) {
                        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
                        Intrinsics.checkNotNullParameter(userInput, "userInput");
                        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
                        this.a.P1(userInput, selectedTags);
                    }
                }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.d0
                    public final Object invoke() {
                        return AnswerAttemptFragment.u1();
                    }
                }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.e0
                    public final Object invoke() {
                        return AnswerAttemptFragment.v1();
                    }
                });
            }
        }
    }

    public final void toAskForMsg(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragment$toAskForMsg$1$1(this, msg, activity, null), 2, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0() {
        String questionCategory;
        String realSubject;
        List<String> subType;
        String string;
        if (this.isHelpfulSolutionViewExposed || ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).helpfulSolutionView.getVisibility() != 0) {
            return;
        }
        App.Companion companion = App.INSTANCE;
        if (Intrinsics.areEqual(companion.getAppResolveDetailViewModelV2().getFrom(), "ocr")) {
            if (!((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).helpfulSolutionView.getLocalVisibleRect(new Rect()) || this.isHelpfulSolutionViewExposed) {
                return;
            }
            this.isHelpfulSolutionViewExposed = true;
            SolvedProblem solvedProblem = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            String str = "";
            if (solvedProblem == null || (questionCategory = solvedProblem.getQuestionCategory()) == null) {
                questionCategory = "";
            }
            Pair pair = TuplesKt.to("questionCategory", questionCategory);
            if (solvedProblem == null || (realSubject = solvedProblem.getRealSubject()) == null) {
                realSubject = "";
            }
            Pair pair2 = TuplesKt.to("realSubject", realSubject);
            if (solvedProblem != null && (subType = solvedProblem.getSubType()) != null && (string = subType.toString()) != null) {
                str = string;
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.page_answer_slide_bottom, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("subType", str), TuplesKt.to("answerId", E0()), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, I0()), TuplesKt.to("answerPosition", Integer.valueOf(F0()))}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0(ArtMoreSelectAnswerInfo data) {
        if (data == null) {
            r1(new Exception("art more null"));
            return;
        }
        this.isDone = true;
        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
        Y(linearLayout, data);
        l1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0(ArtSingleSelectAnswerInfo data) {
        if (data == null) {
            r1(new Exception("art single null"));
            return;
        }
        this.isDone = true;
        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
        c0(linearLayout, data);
        l1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(ArtSingleSelectAnswerInfo data) {
        if (data == null) {
            r1(new Exception("art judge null"));
            return;
        }
        this.isDone = true;
        LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) getMDatabind()).lySteps;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
        a0(linearLayout, data);
        l1();
    }
}
