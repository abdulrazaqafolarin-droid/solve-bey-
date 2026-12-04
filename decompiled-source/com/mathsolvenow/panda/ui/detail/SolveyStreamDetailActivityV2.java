package com.mathsolvenow.panda.ui.detail;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.flyjingfish.openimagelib.OpenImage;
import com.flyjingfish.openimagelib.beans.CloseParams;
import com.flyjingfish.openimagelib.enums.MediaType;
import com.flyjingfish.openimagelib.utils.ScreenUtils;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.AppStatusManager;
import com.mathsolvenow.panda.app.ad.ADShowRejectReason;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.SolveBackAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.NotchModeUtil;
import com.mathsolvenow.panda.app.util.TeXViewMonitor;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.MoreAITypeKt;
import com.mathsolvenow.panda.data.model.bean.QuestionScan;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.ProblemMsgCommand;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailBinding;
import com.mathsolvenow.panda.databinding.ViewLanguageSwitchButtonBinding;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.FreeUserWatchAdDialog;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.gift.FlashDealViewModel;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.view.AnswerFeedbackButtonsView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import eightbitlab.com.blurview.RenderEffectBlur;
import eightbitlab.com.blurview.RenderScriptBlur;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002Ö\u0001\u0018\u0000 í\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002í\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0017J\u001d\u0010!\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0006J\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0006JK\u00100\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0*2\u0006\u0010,\u001a\u00020\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0*2\u0006\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0019H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\tH\u0014¢\u0006\u0004\b:\u0010\u0006J\u000f\u0010;\u001a\u00020\u0010H\u0002¢\u0006\u0004\b;\u0010\u0017J\u000f\u0010<\u001a\u00020\u0010H\u0002¢\u0006\u0004\b<\u0010\u0017J\u000f\u0010=\u001a\u00020\tH\u0003¢\u0006\u0004\b=\u0010\u0006J\u000f\u0010>\u001a\u00020\tH\u0002¢\u0006\u0004\b>\u0010\u0006J\u000f\u0010?\u001a\u00020\tH\u0002¢\u0006\u0004\b?\u0010\u0006J\u000f\u0010@\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010\u0006J\u000f\u0010A\u001a\u00020\tH\u0002¢\u0006\u0004\bA\u0010\u0006J\u000f\u0010B\u001a\u00020\tH\u0002¢\u0006\u0004\bB\u0010\u0006J\u0017\u0010E\u001a\u00020\t2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010\u0006J\u0011\u0010H\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\t2\u0006\u0010J\u001a\u00020\f2\u0006\u0010K\u001a\u00020\fH\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\bN\u0010\u000fJ\u000f\u0010O\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010\u0006J\u0017\u0010P\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\tH\u0002¢\u0006\u0004\bR\u0010\u0006J\u000f\u0010S\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010\u0006J\u000f\u0010T\u001a\u00020\tH\u0002¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\tH\u0002¢\u0006\u0004\bU\u0010\u0006J\u0019\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\tH\u0002¢\u0006\u0004\bY\u0010\u0006J\u000f\u0010Z\u001a\u00020\tH\u0002¢\u0006\u0004\bZ\u0010\u0006J\u0017\u0010\\\u001a\u00020\t2\u0006\u0010[\u001a\u00020\fH\u0002¢\u0006\u0004\b\\\u0010\u000fJ\u001f\u0010_\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u00192\u0006\u0010^\u001a\u00020\fH\u0002¢\u0006\u0004\b_\u00103J\u000f\u0010`\u001a\u00020\tH\u0002¢\u0006\u0004\b`\u0010\u0006J[\u0010c\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0*2\u0006\u0010,\u001a\u00020\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0*2\u0006\u0010/\u001a\u00020\u00102\u0006\u0010a\u001a\u00020\u00102\u0006\u0010b\u001a\u00020\fH\u0002¢\u0006\u0004\bc\u0010dJ\u001d\u0010h\u001a\u00020\t2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020f0eH\u0002¢\u0006\u0004\bh\u0010iJ\u001d\u0010j\u001a\u00020\t2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020f0eH\u0002¢\u0006\u0004\bj\u0010iJ\u000f\u0010k\u001a\u00020\tH\u0002¢\u0006\u0004\bk\u0010\u0006J\u000f\u0010l\u001a\u00020\tH\u0002¢\u0006\u0004\bl\u0010\u0006J\u000f\u0010m\u001a\u00020\u0010H\u0002¢\u0006\u0004\bm\u0010\u0017J#\u0010n\u001a\b\u0012\u0004\u0012\u00020f0e2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020f0*H\u0002¢\u0006\u0004\bn\u0010oJ\u001d\u0010p\u001a\u00020\t2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020f0eH\u0002¢\u0006\u0004\bp\u0010iJ\u0017\u0010r\u001a\u00020\t2\u0006\u0010q\u001a\u00020\fH\u0002¢\u0006\u0004\br\u0010\u000fJ\u001f\u0010w\u001a\u00020v2\u0006\u0010t\u001a\u00020s2\u0006\u0010u\u001a\u00020\u0010H\u0002¢\u0006\u0004\bw\u0010xJ\u0017\u0010{\u001a\u00020\t2\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\t2\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b}\u0010|J\u0018\u0010\u007f\u001a\u00020\t2\u0006\u0010~\u001a\u00020\u0019H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0006J'\u0010\u0085\u0001\u001a\u00020\t2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\t2\u0006\u0010t\u001a\u00020sH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J#\u0010\u0089\u0001\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010b\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0089\u0001\u0010MJ\u0011\u0010\u008a\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0006R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\f8\u0002X\u0082D¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0096\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0099\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0095\u0001R\u0017\u0010¡\u0001\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¥\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010ª\u0001\u001a\u00030¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¤\u0001R\u001a\u0010¬\u0001\u001a\u00030¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¤\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R$\u0010À\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001f\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020s0*8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010Å\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010 \u0001R\u0019\u0010Ç\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010\u0095\u0001R\u0019\u0010É\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u0095\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u008c\u0001R\u0019\u0010Í\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010\u0095\u0001R\u0017\u0010Ï\u0001\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010\u0095\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010\u0095\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ò\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010Ù\u0001\u001a\u00030Ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u0017\u0010Û\u0001\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010\u0095\u0001R#\u0010Ý\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f0e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Â\u0001R!\u0010ã\u0001\u001a\u00030Þ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001R\u0019\u0010å\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010 \u0001R\u001f\u0010ç\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010à\u0001\u001a\u0005\bæ\u0001\u0010\u0017R\u001f\u0010ì\u0001\u001a\n\u0012\u0005\u0012\u00030é\u00010è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001¨\u0006î\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivitySolveyStreamDetailBinding;", "Lcom/mathsolvenow/panda/ui/detail/SolveDetailHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "", "solveLanguage", "updateLanguageSwitchButtonWithLanguage", "(Ljava/lang/String;)V", "", "visible", "setLayoutAnswerOcclusion", "(Z)V", "answerId", "resetPagerHeightForFragment", "isNeedShowAnswerOcclusion", "()Z", "isSave", "", "position", "modelType", "updatePagerHeightForCurrentPage", "(ZILjava/lang/String;)V", "isAutoScrollEnabled", "Lkotlin/Function0;", "listener", "addScrollBottomListener", "(Lkotlin/jvm/functions/Function0;)V", "showBottomAsk", "disableBottomAsk", "feedBack", "setFeedback", "scrollOuterToBottom", "fromAnswerPosition", "fromAnswerId", "", "selectedTags", "userInput", "Landroid/net/Uri;", "imageUris", "isHaveSubmit", "performReAnswer", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Z)V", "setPagerHeightWrap", "(ILjava/lang/String;)V", "getAttemptCount", "()I", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "onDestroy", "N0", "M0", "n0", "W0", "i1", "u0", "c1", "z0", "Lcom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel$LanguageButtonState;", "state", "s1", "(Lcom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel$LanguageButtonState;)V", "f0", "d0", "()Ljava/lang/String;", "currentAnswerId", "newLanguageCode", "g0", "(Ljava/lang/String;Ljava/lang/String;)V", "t1", "u1", "b0", "(Ljava/lang/String;)I", "p1", "w1", "p0", "C0", "Lcom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment;", "c0", "(I)Lcom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment;", "j0", "k1", "selectedModelId", "h0", "command", "from", "O0", "x0", "isReAnswerForMoreAI", "answerDisplayModel", "Q0", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;)V", "", "Lcom/mathsolvenow/panda/ui/detail/AnswerFragmentData;", "attemptNos", "V0", "(Ljava/util/List;)V", "Z0", "recordLog", "A1", "J0", "n1", "(Ljava/util/List;)Ljava/util/List;", "X0", "msg", "m1", "Lcom/mathsolvenow/panda/ui/detail/ModelOption;", "modelOption", "isShowPro", "Landroid/view/View;", "a0", "(Lcom/mathsolvenow/panda/ui/detail/ModelOption;Z)Landroid/view/View;", "Lcom/hjq/shape/view/ShapeTextView;", "textView", "U0", "(Lcom/hjq/shape/view/ShapeTextView;)V", "T0", "selectedIndex", "y1", "(I)V", "i0", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "tabType", "z1", "(Lcom/google/android/material/tabs/TabLayout$Tab;I)V", "r1", "(Lcom/mathsolvenow/panda/ui/detail/ModelOption;)V", "o1", "B0", "a", "Ljava/lang/String;", "filePath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "TAG", "Lcom/mathsolvenow/panda/ui/gift/FlashDealViewModel;", "c", "Lcom/mathsolvenow/panda/ui/gift/FlashDealViewModel;", "flashDealViewModel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "autoScrollEnabled", "", "e", "F", "touchStartX", "f", "touchStartY", "g", "isScrolling", "h", "I", "SCROLL_THRESHOLD", "", "i", "J", "mPageCrateTime", "j", "Ljava/lang/Long;", "mPageShowFinalTime", CampaignEx.JSON_KEY_AD_K, "backTime", "l", "foregroundTime", "Lcom/mathsolvenow/panda/ui/detail/AnswersPagerAdapter;", "m", "Lcom/mathsolvenow/panda/ui/detail/AnswersPagerAdapter;", "answersAdapter", "Lcom/google/android/material/tabs/TabLayoutMediator;", "n", "Lcom/google/android/material/tabs/TabLayoutMediator;", "answersMediator", "Ljava/util/concurrent/CopyOnWriteArrayList;", "o", "Ljava/util/concurrent/CopyOnWriteArrayList;", "firstSetPageHeightList", "Landroid/opengl/GLSurfaceView;", TtmlNode.TAG_P, "Landroid/opengl/GLSurfaceView;", "glSurfaceView", "", CampaignEx.JSON_KEY_AD_Q, "Ljava/util/Map;", "fragmentHeightMap", CampaignEx.JSON_KEY_AD_R, "Ljava/util/List;", "multiModelOptions", "s", "selectedModelIndex", "t", "isMultiModelEnabled", "u", "isVip", "v", "currentSolvingModel", "w", "isSolving", "x", "isUSOcclusion", "y", "isAlreadyShowingAnswerOcclusion", "Lcom/mathsolvenow/panda/ui/dialog/FreeUserWatchAdDialog;", "z", "Lcom/mathsolvenow/panda/ui/dialog/FreeUserWatchAdDialog;", "freeUserWatchAdDialog", "com/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$appBackListener$1", "A", "Lcom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$appBackListener$1;", "appBackListener", "B", "isForceKilled", "C", "scrollBottomListeners", "Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", "D", "Lkotlin/Lazy;", "e0", "()Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", "mmkvGlobalPreferences", "E", "systemBarBottom", "K0", "isMore3Question", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "G", "Landroidx/activity/result/ActivityResultLauncher;", "vipBuyMoreLauncher", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,2152:1\n360#2,7:2153\n360#2,7:2161\n1761#2,3:2168\n360#2,7:2171\n1869#2,2:2182\n1878#2,3:2184\n360#2,7:2187\n360#2,7:2200\n1869#2,2:2215\n1#3:2160\n254#4:2178\n254#4:2179\n256#4,2:2180\n254#4:2199\n157#4,8:2207\n254#4:2217\n254#4:2218\n254#4:2219\n254#4:2220\n470#5:2194\n470#5:2195\n470#5:2196\n470#5:2197\n470#5:2198\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2\n*L\n936#1:2153,7\n1137#1:2161,7\n1146#1:2168,3\n1156#1:2171,7\n1621#1:2182,2\n1643#1:2184,3\n1664#1:2187,7\n1993#1:2200,7\n324#1:2215,2\n1166#1:2178\n1189#1:2179\n1454#1:2180,2\n1982#1:2199\n220#1:2207,8\n435#1:2217\n993#1:2218\n1023#1:2219\n1285#1:2220\n1865#1:2194\n1868#1:2195\n1869#1:2196\n1881#1:2197\n1883#1:2198\n*E\n"})
public final class SolveyStreamDetailActivityV2 extends BaseActivity<SolveyDetailViewModel, ActivitySolveyStreamDetailBinding> implements SolveDetailHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EVENT_HIDE_RE_ANSWER = "event_hide_re_answer";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final SolveyStreamDetailActivityV2$appBackListener$1 appBackListener;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final boolean isForceKilled;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final List<Function0<Unit>> scrollBottomListeners;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy mmkvGlobalPreferences;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int systemBarBottom;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy isMore3Question;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> vipBuyMoreLauncher;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public String filePath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FlashDealViewModel flashDealViewModel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float touchStartX;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float touchStartY;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isScrolling;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Long mPageShowFinalTime;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long backTime;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long foregroundTime;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public AnswersPagerAdapter answersAdapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TabLayoutMediator answersMediator;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public GLSurfaceView glSurfaceView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List<ModelOption> multiModelOptions;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int selectedModelIndex;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public String currentSolvingModel;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public boolean isSolving;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final boolean isUSOcclusion;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public boolean isAlreadyShowingAnswerOcclusion;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @Nullable
    public FreeUserWatchAdDialog freeUserWatchAdDialog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "流式数据";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean autoScrollEnabled = true;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int SCROLL_THRESHOLD = NumberExtKt.getDp(10);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final long mPageCrateTime = System.currentTimeMillis();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<Integer> firstSetPageHeightList = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Integer> fragmentHeightMap = new LinkedHashMap();

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean isMultiModelEnabled = true;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean isVip = CacheUtil.INSTANCE.isPlusUser();

    /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$Companion;", "", "<init>", "()V", "EVENT_HIDE_RE_ANSWER", "", "toSolveyStreamDetailActivity", "", "context", "Landroid/content/Context;", "questionData", "Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;", "from", "questionPicPath", "isMultipleMode", "", "(Landroid/content/Context;Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void toSolveyStreamDetailActivity$default(Companion companion, Context context, QuestionScan questionScan, String str, String str2, Boolean bool, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "ocr";
            }
            String str3 = str;
            if ((i & 16) != 0) {
                bool = null;
            }
            companion.toSolveyStreamDetailActivity(context, questionScan, str3, str2, bool);
        }

        public final void toSolveyStreamDetailActivity(@NotNull Context context, @NotNull QuestionScan questionData, @NotNull String from, @NotNull String questionPicPath, @Nullable Boolean isMultipleMode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(questionData, "questionData");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(questionPicPath, "questionPicPath");
            Intent intent = new Intent(context, (Class<?>) SolveyStreamDetailActivityV2.class);
            intent.setFlags(268435456);
            intent.putExtra("questionData", questionData);
            intent.putExtra("from", from);
            intent.putExtra("questionPicPath", questionPicPath);
            if (isMultipleMode != null) {
                intent.putExtra("isMultipleMode", isMultipleMode.booleanValue());
            }
            context.startActivity(intent);
        }

        public Companion() {
        }

        public static /* synthetic */ void toSolveyStreamDetailActivity$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = "history";
            }
            companion.toSolveyStreamDetailActivity(context, str, str2);
        }

        public final void toSolveyStreamDetailActivity(@NotNull Context context, @NotNull String questionId, @NotNull String from) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(from, "from");
            Intent intent = new Intent(context, (Class<?>) SolveyStreamDetailActivityV2.class);
            intent.setFlags(268435456);
            intent.putExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            intent.putExtra("from", from);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$initView$4, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$initView$4", f = "SolveyStreamDetailActivityV2.kt", i = {0, 1, 1, 1, 1}, l = {332, 346}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "attempts", "nos", "curAIType"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"})
    @SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$initView$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2152:1\n1869#2,2:2153\n2746#2,3:2155\n1056#2:2158\n295#2,2:2159\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$initView$4\n*L\n335#1:2153,2\n350#1:2155,3\n356#1:2158\n365#1:2159,2\n*E\n"})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$initView$4$3, reason: invalid class name */
        /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$initView$4$3", f = "SolveyStreamDetailActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<AnswerFragmentData> $sortedNos;
            int label;
            final /* synthetic */ SolveyStreamDetailActivityV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, List<AnswerFragmentData> list, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = solveyStreamDetailActivityV2;
                this.$sortedNos = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$sortedNos, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.V0(this.$sortedNos);
                AppResolveDetailViewModelV2.ensureActiveAttemptStarted$default(App.INSTANCE.getAppResolveDetailViewModelV2(), ((SolveyDetailViewModel) this.this$0.getMViewModel()).getQuestionId(), true, null, Boxing.boxBoolean(true), 4, null);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = SolveyStreamDetailActivityV2.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0132  */
        /* JADX WARN: Code duplicated, block: B:42:0x013c  */
        /* JADX WARN: Code duplicated, block: B:46:0x0157  */
        /* JADX WARN: Code duplicated, block: B:47:0x015e  */
        /* JADX WARN: Code duplicated, block: B:51:0x018b  */
        /* JADX WARN: Code duplicated, block: B:56:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:60:0x019e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:? A[LOOP:0: B:49:0x0185->B:61:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:62:0x0130 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            List<AnswerAttemptEntity> list;
            List arrayList;
            String string;
            String str;
            List list2;
            List list3;
            Iterator it;
            List mutableList;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope2;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$3;
                    arrayList = (List) this.L$2;
                    list2 = (List) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Boxing.boxBoolean(arrayList.add(new AnswerFragmentData(((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getQuestionId(), 0, ((AnswerAttemptEntity) obj).getAnswerId(), str)));
                list = list2;
                SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2 = SolveyStreamDetailActivityV2.this;
                list3 = arrayList;
                if (!(list3 instanceof Collection) && list3.isEmpty()) {
                    z = true;
                    break;
                }
                it = list3.iterator();
                do {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                } while (!TextUtils.isEmpty(((AnswerFragmentData) it.next()).getAnswerDisplayModel()));
                solveyStreamDetailActivityV2.isMultiModelEnabled = z;
                if (SolveyStreamDetailActivityV2.this.isMultiModelEnabled) {
                    mutableList = SolveyStreamDetailActivityV2.this.n1(arrayList);
                } else {
                    mutableList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(list3, new Comparator() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$initView$4$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((AnswerFragmentData) t).getAttemptNo()), Integer.valueOf(((AnswerFragmentData) t2).getAttemptNo()));
                        }
                    }));
                }
                obj2 = null;
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass3(SolveyStreamDetailActivityV2.this, mutableList, null), 2, (Object) null);
                for (Object obj3 : list) {
                    if (((AnswerAttemptEntity) obj3).getStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
                        obj2 = obj3;
                        break;
                    }
                }
                if (((AnswerAttemptEntity) obj2) != null) {
                    ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).synchronizeQuestionStatus();
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
            AnswerAttemptRepository answerAttemptRepo = ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getAnswerAttemptRepo();
            String questionId = ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getQuestionId();
            this.L$0 = coroutineScope3;
            this.label = 1;
            Object objLoadAttempts = answerAttemptRepo.loadAttempts(questionId, this);
            if (objLoadAttempts == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope3;
            obj = objLoadAttempts;
            list = (List) obj;
            arrayList = new ArrayList();
            if (list.isEmpty()) {
                if (CacheUtil.INSTANCE.isPlusUser() || SolveyStreamDetailActivityV2.this.N0()) {
                    IPreferences global = Preferences.INSTANCE.getGlobal();
                    MoreAIType moreAIType = MoreAIType.Solvely;
                    string = global.getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, moreAIType.getValue());
                    if (string == null) {
                        string = moreAIType.getValue();
                    }
                } else {
                    string = MoreAIType.Solvely.getValue();
                }
                AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = App.INSTANCE.getAppResolveDetailViewModelV2();
                String questionId2 = ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getQuestionId();
                this.L$0 = coroutineScope;
                this.L$1 = list;
                this.L$2 = arrayList;
                this.L$3 = string;
                this.label = 2;
                Object objEnsureAttemptZeroExists = appResolveDetailViewModelV2.ensureAttemptZeroExists(questionId2, "", string, this);
                if (objEnsureAttemptZeroExists == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = string;
                list2 = list;
                obj = objEnsureAttemptZeroExists;
                Boxing.boxBoolean(arrayList.add(new AnswerFragmentData(((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getQuestionId(), 0, ((AnswerAttemptEntity) obj).getAnswerId(), str)));
                list = list2;
            } else {
                SolveyStreamDetailActivityV2 solveyStreamDetailActivityV3 = SolveyStreamDetailActivityV2.this;
                for (AnswerAttemptEntity answerAttemptEntity : list) {
                    arrayList.add(new AnswerFragmentData(((SolveyDetailViewModel) solveyStreamDetailActivityV3.getMViewModel()).getQuestionId(), answerAttemptEntity.getAttemptNo(), answerAttemptEntity.getAnswerId(), answerAttemptEntity.getAnswerDisplayModel()));
                }
            }
            SolveyStreamDetailActivityV2 solveyStreamDetailActivityV4 = SolveyStreamDetailActivityV2.this;
            list3 = arrayList;
            if (!(list3 instanceof Collection)) {
                it = list3.iterator();
                do {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                } while (!TextUtils.isEmpty(((AnswerFragmentData) it.next()).getAnswerDisplayModel()));
            } else {
                it = list3.iterator();
                do {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                } while (!TextUtils.isEmpty(((AnswerFragmentData) it.next()).getAnswerDisplayModel()));
            }
            solveyStreamDetailActivityV4.isMultiModelEnabled = z;
            if (SolveyStreamDetailActivityV2.this.isMultiModelEnabled) {
                mutableList = SolveyStreamDetailActivityV2.this.n1(arrayList);
            } else {
                mutableList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(list3, new Comparator() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$initView$4$invokeSuspend$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((AnswerFragmentData) t).getAttemptNo()), Integer.valueOf(((AnswerFragmentData) t2).getAttemptNo()));
                    }
                }));
            }
            obj2 = null;
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass3(SolveyStreamDetailActivityV2.this, mutableList, null), 2, (Object) null);
            while (r13.hasNext()) {
                if (((AnswerAttemptEntity) obj3).getStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
                    obj2 = obj3;
                    break;
                }
            }
            if (((AnswerAttemptEntity) obj2) != null) {
                ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).synchronizeQuestionStatus();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$performReAnswer$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$performReAnswer$1", f = "SolveyStreamDetailActivityV2.kt", i = {0, 0, 1, 1, 1, 1}, l = {1303, 1316}, m = "invokeSuspend", n = {"$this$launch", "qid", "$this$launch", "qid", "attempts", "nextAttemptNo"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"})
    @SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$performReAnswer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2152:1\n1#2:2153\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerDisplayModel;
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ int $fromAnswerPosition;
        final /* synthetic */ List<Uri> $imageUris;
        final /* synthetic */ boolean $isHaveSubmit;
        final /* synthetic */ boolean $isReAnswerForMoreAI;
        final /* synthetic */ List<String> $selectedTags;
        final /* synthetic */ String $userInput;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$performReAnswer$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$performReAnswer$1$1", f = "SolveyStreamDetailActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SolveyStreamDetailActivityV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00361(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, Continuation<? super C00361> continuation) {
                super(2, continuation);
                this.this$0 = solveyStreamDetailActivityV2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00361(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2 = this.this$0;
                String string = StringUtils.getString(R.string.max_2_regenerations_per_question);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                solveyStreamDetailActivityV2.m1(string);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$performReAnswer$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$performReAnswer$1$2", f = "SolveyStreamDetailActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$performReAnswer$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2152:1\n1563#2:2153\n1634#2,3:2154\n1869#2,2:2157\n1056#2:2159\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$performReAnswer$1$2\n*L\n1347#1:2153\n1347#1:2154,3\n1367#1:2157,2\n1375#1:2159\n*E\n"})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AnswerAttemptEntity $answer;
            final /* synthetic */ String $answerDisplayModel;
            final /* synthetic */ List<AnswerAttemptEntity> $attempts;
            final /* synthetic */ String $fromAnswerId;
            final /* synthetic */ List<Uri> $imageUris;
            final /* synthetic */ boolean $isReAnswerForMoreAI;
            final /* synthetic */ AnswerFragmentData $newAnswerData;
            final /* synthetic */ int $nextAttemptNo;
            final /* synthetic */ String $qid;
            final /* synthetic */ List<String> $selectedTags;
            final /* synthetic */ String $userInput;
            int label;
            final /* synthetic */ SolveyStreamDetailActivityV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(boolean z, SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str, AnswerFragmentData answerFragmentData, List<AnswerAttemptEntity> list, String str2, AnswerAttemptEntity answerAttemptEntity, String str3, int i, List<String> list2, String str4, List<? extends Uri> list3, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$isReAnswerForMoreAI = z;
                this.this$0 = solveyStreamDetailActivityV2;
                this.$answerDisplayModel = str;
                this.$newAnswerData = answerFragmentData;
                this.$attempts = list;
                this.$qid = str2;
                this.$answer = answerAttemptEntity;
                this.$fromAnswerId = str3;
                this.$nextAttemptNo = i;
                this.$selectedTags = list2;
                this.$userInput = str4;
                this.$imageUris = list3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static final void e(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, int i) {
                ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.setCurrentItem(i, true);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static final void g(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
                int currentItem = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getCurrentItem();
                TabLayout.Tab tabAt = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersIndicator.getTabAt(currentItem);
                if (tabAt != null) {
                    ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersIndicator.selectTab(tabAt);
                    ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersIndicator.setScrollPosition(currentItem, 0.0f, true);
                }
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$isReAnswerForMoreAI, this.this$0, this.$answerDisplayModel, this.$newAnswerData, this.$attempts, this.$qid, this.$answer, this.$fromAnswerId, this.$nextAttemptNo, this.$selectedTags, this.$userInput, this.$imageUris, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$isReAnswerForMoreAI) {
                    this.this$0.currentSolvingModel = this.$answerDisplayModel;
                }
                AnswersPagerAdapter answersPagerAdapter = this.this$0.answersAdapter;
                if (answersPagerAdapter != null && this.$isReAnswerForMoreAI) {
                    List list = this.this$0.multiModelOptions;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                        list = null;
                    }
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ModelOption) it.next()).getId());
                    }
                    final int iAppendAttemptForModel = answersPagerAdapter.appendAttemptForModel(this.$newAnswerData, arrayList);
                    if (iAppendAttemptForModel >= 0) {
                        ViewPager2 viewPager2 = ((ActivitySolveyStreamDetailBinding) this.this$0.getMDatabind()).answersPager;
                        final SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2 = this.this$0;
                        viewPager2.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.a4
                            @Override // java.lang.Runnable
                            public final void run() {
                                SolveyStreamDetailActivityV2.AnonymousClass1.AnonymousClass2.e(solveyStreamDetailActivityV2, iAppendAttemptForModel);
                            }
                        });
                        LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "多模型答案已插入，位置: " + iAppendAttemptForModel + ", 模型: " + this.$answerDisplayModel);
                    }
                } else if (answersPagerAdapter != null) {
                    answersPagerAdapter.appendAttempt(this.$newAnswerData);
                    ((ActivitySolveyStreamDetailBinding) this.this$0.getMDatabind()).answersPager.setCurrentItem(CollectionsKt.getLastIndex(answersPagerAdapter.getAllData()), true);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    if (!this.$attempts.isEmpty()) {
                        List<AnswerAttemptEntity> list3 = this.$attempts;
                        String str = this.$qid;
                        for (AnswerAttemptEntity answerAttemptEntity : list3) {
                            arrayList2.add(new AnswerFragmentData(str, answerAttemptEntity.getAttemptNo(), answerAttemptEntity.getAnswerId(), answerAttemptEntity.getAnswerDisplayModel()));
                        }
                        arrayList2.add(this.$newAnswerData);
                    }
                    this.this$0.V0(this.$isReAnswerForMoreAI ? this.this$0.n1(arrayList2) : CollectionsKt.toMutableList(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$performReAnswer$1$2$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((AnswerFragmentData) t).getAttemptNo()), Integer.valueOf(((AnswerFragmentData) t2).getAttemptNo()));
                        }
                    })));
                }
                if (this.$isReAnswerForMoreAI) {
                    AppResolveDetailViewModelV2.reAnswerForMoreAI$default(App.INSTANCE.getAppResolveDetailViewModelV2(), this.$qid, this.$answer.getAnswerId(), this.$fromAnswerId, this.$nextAttemptNo, this.$answerDisplayModel, null, 32, null);
                } else {
                    App.INSTANCE.getAppResolveDetailViewModelV2().reAnswer(this.$qid, this.$answer.getAnswerId(), this.$fromAnswerId, this.$nextAttemptNo, this.$selectedTags, this.$userInput, this.$imageUris, (128 & 128) != 0 ? null : null);
                    AnswersPagerAdapter answersPagerAdapter2 = this.this$0.answersAdapter;
                    if ((answersPagerAdapter2 != null ? answersPagerAdapter2.getItemCount() : 0) > 1 && ((ActivitySolveyStreamDetailBinding) this.this$0.getMDatabind()).answersIndicator.getVisibility() != 0) {
                        ((ActivitySolveyStreamDetailBinding) this.this$0.getMDatabind()).answersIndicator.setVisibility(0);
                    }
                    TabLayoutMediator tabLayoutMediator = this.this$0.answersMediator;
                    if (tabLayoutMediator != null) {
                        tabLayoutMediator.detach();
                    }
                    SolveyStreamDetailActivityV2 solveyStreamDetailActivityV3 = this.this$0;
                    solveyStreamDetailActivityV3.answersMediator = new TabLayoutMediator(((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV3.getMDatabind()).answersIndicator, ((ActivitySolveyStreamDetailBinding) this.this$0.getMDatabind()).answersPager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.mathsolvenow.panda.ui.detail.b4
                        public final void onConfigureTab(TabLayout.Tab tab, int i) {
                            SolveyStreamDetailActivityV2.AnonymousClass1.AnonymousClass2.f(tab, i);
                        }
                    });
                    TabLayoutMediator tabLayoutMediator2 = this.this$0.answersMediator;
                    if (tabLayoutMediator2 != null) {
                        tabLayoutMediator2.attach();
                    }
                    TabLayout tabLayout = ((ActivitySolveyStreamDetailBinding) this.this$0.getMDatabind()).answersIndicator;
                    final SolveyStreamDetailActivityV2 solveyStreamDetailActivityV4 = this.this$0;
                    Boxing.boxBoolean(tabLayout.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.c4
                        @Override // java.lang.Runnable
                        public final void run() {
                            SolveyStreamDetailActivityV2.AnonymousClass1.AnonymousClass2.g(solveyStreamDetailActivityV4);
                        }
                    }));
                }
                LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public static final void f(TabLayout.Tab tab, int i) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(boolean z, String str, String str2, int i, List<String> list, String str3, List<? extends Uri> list2, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isReAnswerForMoreAI = z;
            this.$fromAnswerId = str;
            this.$answerDisplayModel = str2;
            this.$fromAnswerPosition = i;
            this.$selectedTags = list;
            this.$userInput = str3;
            this.$imageUris = list2;
            this.$isHaveSubmit = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SolveyStreamDetailActivityV2.this.new AnonymousClass1(this.$isReAnswerForMoreAI, this.$fromAnswerId, this.$answerDisplayModel, this.$fromAnswerPosition, this.$selectedTags, this.$userInput, this.$imageUris, this.$isHaveSubmit, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:51:0x01da  */
        /* JADX WARN: Code duplicated, block: B:52:0x01e0  */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            Object objLoadAttempts;
            CoroutineScope coroutineScope;
            String str;
            Integer numBoxInt;
            Object objCreateAttempt;
            String str2;
            CoroutineScope coroutineScope2;
            List list;
            int i;
            Integer questionType;
            Map<String, ? extends Object> mapMapOf;
            FirebaseLogger firebaseLogger;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    String str3 = (String) this.L$1;
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objLoadAttempts = obj;
                    str = str3;
                    coroutineScope = coroutineScope3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = this.I$0;
                    List list2 = (List) this.L$2;
                    String str4 = (String) this.L$1;
                    CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    list = list2;
                    str2 = str4;
                    coroutineScope2 = coroutineScope4;
                    i = i3;
                    objCreateAttempt = obj;
                }
                AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) objCreateAttempt;
                AnswerFragmentData answerFragmentData = new AnswerFragmentData(str2, i, answerAttemptEntity.getAnswerId(), this.$answerDisplayModel);
                mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str2), TuplesKt.to("answerId", answerAttemptEntity.getAnswerId()), TuplesKt.to("answerPosition", Boxing.boxInt(answerAttemptEntity.getAttemptNo())), TuplesKt.to("fromAnswerPosition", Boxing.boxInt(this.$fromAnswerPosition)), TuplesKt.to("fromAnswerId", this.$fromAnswerId), TuplesKt.to("selectedTags", CollectionsKt.joinToString$default(this.$selectedTags, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("Description", this.$userInput), TuplesKt.to("picCount", Boxing.boxInt(this.$imageUris.size())), TuplesKt.to("answerDisplayModel", this.$answerDisplayModel)});
                firebaseLogger = FirebaseLogger.INSTANCE;
                firebaseLogger.logEvent(FirebaseEvent.Solve_Reanswer_Click, mapMapOf);
                if (this.$isHaveSubmit) {
                    firebaseLogger.logEvent(FirebaseEvent.Feedback_Submit_Reanswer_Click, mapMapOf);
                } else {
                    firebaseLogger.logEvent(FirebaseEvent.Solve_Reanswer_Submit, mapMapOf);
                }
                BuildersKt.launch$default(coroutineScope2, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass2(this.$isReAnswerForMoreAI, SolveyStreamDetailActivityV2.this, this.$answerDisplayModel, answerFragmentData, list, str2, answerAttemptEntity, this.$fromAnswerId, i, this.$selectedTags, this.$userInput, this.$imageUris, null), 2, (Object) null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope5 = (CoroutineScope) this.L$0;
            String questionId = ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getQuestionId();
            AnswerAttemptRepository answerAttemptRepo = ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getAnswerAttemptRepo();
            this.L$0 = coroutineScope5;
            this.L$1 = questionId;
            this.label = 1;
            objLoadAttempts = answerAttemptRepo.loadAttempts(questionId, this);
            if (objLoadAttempts == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope5;
            str = questionId;
            List list3 = (List) objLoadAttempts;
            Iterator it = list3.iterator();
            if (it.hasNext()) {
                numBoxInt = Boxing.boxInt(((AnswerAttemptEntity) it.next()).getAttemptNo());
                while (it.hasNext()) {
                    Integer numBoxInt2 = Boxing.boxInt(((AnswerAttemptEntity) it.next()).getAttemptNo());
                    if (numBoxInt.compareTo(numBoxInt2) < 0) {
                        numBoxInt = numBoxInt2;
                    }
                }
            } else {
                numBoxInt = null;
            }
            int iIntValue = (numBoxInt != null ? numBoxInt.intValue() : -1) + 1;
            if (!this.$isReAnswerForMoreAI && iIntValue > 2) {
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new C00361(SolveyStreamDetailActivityV2.this, null), 2, (Object) null);
                return Unit.INSTANCE;
            }
            SolveyStreamDetailActivityV2.this.autoScrollEnabled = true;
            App.Companion companion = App.INSTANCE;
            SolvedProblem solvedProblem = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            int iIntValue2 = (solvedProblem == null || (questionType = solvedProblem.getQuestionType()) == null) ? 0 : questionType.intValue();
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = companion.getAppResolveDetailViewModelV2();
            SolvedProblem solvedProblem2 = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            String solveLanguage = appResolveDetailViewModelV2.getSolveLanguage(solvedProblem2 != null ? solvedProblem2.getLanguage() : null);
            AnswerAttemptRepository answerAttemptRepo2 = ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).getAnswerAttemptRepo();
            String str5 = this.$fromAnswerId;
            String value = this.$isReAnswerForMoreAI ? this.$answerDisplayModel : MoreAIType.Solvely.getValue();
            this.L$0 = coroutineScope;
            this.L$1 = str;
            this.L$2 = list3;
            this.I$0 = iIntValue;
            this.label = 2;
            objCreateAttempt = answerAttemptRepo2.createAttempt(str, iIntValue2, iIntValue, str5, value, solveLanguage, this);
            if (objCreateAttempt == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            coroutineScope2 = coroutineScope;
            list = list3;
            i = iIntValue;
            AnswerAttemptEntity answerAttemptEntity2 = (AnswerAttemptEntity) objCreateAttempt;
            AnswerFragmentData answerFragmentData2 = new AnswerFragmentData(str2, i, answerAttemptEntity2.getAnswerId(), this.$answerDisplayModel);
            mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str2), TuplesKt.to("answerId", answerAttemptEntity2.getAnswerId()), TuplesKt.to("answerPosition", Boxing.boxInt(answerAttemptEntity2.getAttemptNo())), TuplesKt.to("fromAnswerPosition", Boxing.boxInt(this.$fromAnswerPosition)), TuplesKt.to("fromAnswerId", this.$fromAnswerId), TuplesKt.to("selectedTags", CollectionsKt.joinToString$default(this.$selectedTags, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("Description", this.$userInput), TuplesKt.to("picCount", Boxing.boxInt(this.$imageUris.size())), TuplesKt.to("answerDisplayModel", this.$answerDisplayModel)});
            firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.Solve_Reanswer_Click, mapMapOf);
            if (this.$isHaveSubmit) {
                firebaseLogger.logEvent(FirebaseEvent.Feedback_Submit_Reanswer_Click, mapMapOf);
            } else {
                firebaseLogger.logEvent(FirebaseEvent.Solve_Reanswer_Submit, mapMapOf);
            }
            BuildersKt.launch$default(coroutineScope2, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass2(this.$isReAnswerForMoreAI, SolveyStreamDetailActivityV2.this, this.$answerDisplayModel, answerFragmentData2, list, str2, answerAttemptEntity2, this.$fromAnswerId, i, this.$selectedTags, this.$userInput, this.$imageUris, null), 2, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$appBackListener$1] */
    public SolveyStreamDetailActivityV2() {
        App.Companion companion = App.INSTANCE;
        this.isSolving = companion.getAppResolveDetailViewModelV2().isHaveRequest();
        this.isUSOcclusion = companion.getQsViewModel().isUS();
        this.appBackListener = new Utils.OnAppStatusChangedListener() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$appBackListener$1
            public void onBackground(Activity activity) {
                this.a.backTime = System.currentTimeMillis();
            }

            public void onForeground(Activity activity) {
                this.a.foregroundTime = System.currentTimeMillis();
            }
        };
        this.isForceKilled = AppStatusManager.INSTANCE.getAppStatus() == 0;
        this.scrollBottomListeners = new ArrayList();
        this.mmkvGlobalPreferences = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v2
            public final Object invoke() {
                return SolveyStreamDetailActivityV2.P0();
            }
        });
        this.isMore3Question = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.w2
            public final Object invoke() {
                return Boolean.valueOf(SolveyStreamDetailActivityV2.L0(this.a));
            }
        });
        this.vipBuyMoreLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.detail.x2
            public final void onActivityResult(Object obj) {
                SolveyStreamDetailActivityV2.B1(this.a, (ActivityResult) obj);
            }
        });
    }

    public static final void A0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, View view) {
        solveyStreamDetailActivityV2.f0();
    }

    public static final void B1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "<unused var>");
        solveyStreamDetailActivityV2.setLayoutAnswerOcclusion(false);
        if (CacheUtil.INSTANCE.isPlusUser()) {
            return;
        }
        solveyStreamDetailActivityV2.i1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void C0() {
        NotchModeUtil.INSTANCE.adapterNotchMode(this, CollectionsKt.listOf(((ActivitySolveyStreamDetailBinding) getMDatabind()).btnBack), Integer.valueOf(NumberExtKt.getDp(44)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat D0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
        int i2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        solveyStreamDetailActivityV2.systemBarBottom = i;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(i, i2));
        if (!((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solvelyInputView.isVoicePanelVisible()) {
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutSendAsk.setPadding(0, NumberExtKt.getDp(8), 0, NumberExtKt.getDp(i2 <= 0 ? 24 : 8));
        }
        return windowInsetsCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, SolvedProblem solvedProblem) {
        if (solvedProblem == null) {
            return Unit.INSTANCE;
        }
        String questionPicPath = App.INSTANCE.getAppResolveDetailViewModelV2().getQuestionPicPath();
        solveyStreamDetailActivityV2.filePath = questionPicPath;
        if (TextUtils.isEmpty(questionPicPath)) {
            solveyStreamDetailActivityV2.filePath = solvedProblem.getImagePath();
        }
        String str = solveyStreamDetailActivityV2.filePath;
        if (str != null) {
            Glide.with(solveyStreamDetailActivityV2).load(new File(str)).into(((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).viewImage);
        }
        return Unit.INSTANCE;
    }

    public static final void F0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, View view, int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
        if (childAt != null) {
            solveyStreamDetailActivityV2.autoScrollEnabled = ((ViewGroup) view).getHeight() + i2 >= childAt.getHeight();
        }
        if (Math.abs(i2 - i4) > 10) {
            Iterator<T> it = solveyStreamDetailActivityV2.scrollBottomListeners.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }

    public static final void G0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, Boolean bool) {
        solveyStreamDetailActivityV2.isVip = bool.booleanValue();
        solveyStreamDetailActivityV2.i0();
        solveyStreamDetailActivityV2.setLayoutAnswerOcclusion(false);
        FreeUserWatchAdDialog freeUserWatchAdDialog = solveyStreamDetailActivityV2.freeUserWatchAdDialog;
        if (freeUserWatchAdDialog != null) {
            freeUserWatchAdDialog.dismissAllowingStateLoss();
        }
        solveyStreamDetailActivityV2.y1(solveyStreamDetailActivityV2.selectedModelIndex);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void H0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, Boolean bool) {
        LogUtils.INSTANCE.debugInfo(solveyStreamDetailActivityV2.TAG, "收到 HIDE_RE_ANSWER 事件：visible=" + bool);
        solveyStreamDetailActivityV2.isSolving = bool.booleanValue() ^ true;
        if (bool.booleanValue()) {
            solveyStreamDetailActivityV2.currentSolvingModel = null;
        }
        if (solveyStreamDetailActivityV2.isMultiModelEnabled) {
            solveyStreamDetailActivityV2.y1(solveyStreamDetailActivityV2.selectedModelIndex);
        }
        ConstraintLayout constraintLayout = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutSendAsk;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutSendAsk");
        if (constraintLayout.getVisibility() == 0) {
            solveyStreamDetailActivityV2.p1();
        }
        solveyStreamDetailActivityV2.u1();
    }

    public static final boolean I0(View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean L0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        return CacheUtil.INSTANCE.getGlobalUniqueQuestionCount() >= 3 && !solveyStreamDetailActivityV2.e0().getBoolean("isShowAnswerOcclusion", false);
    }

    public static final MMKVGlobalPreferences P0() {
        return (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, SolveyStreamDetailActivityV2Kt.MM_KV_SOLVE_ID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void R0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        ConstraintLayout constraintLayout = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutAnswerOcclusion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutAnswerOcclusion");
        if (constraintLayout.getVisibility() == 0 || solveyStreamDetailActivityV2.isNeedShowAnswerOcclusion()) {
            return;
        }
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solveScrollView.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void S0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, int i) {
        if (solveyStreamDetailActivityV2.fragmentHeightMap.containsKey(Integer.valueOf(i))) {
            solveyStreamDetailActivityV2.fragmentHeightMap.remove(Integer.valueOf(i));
        }
        ViewGroup.LayoutParams layoutParams = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getLayoutParams();
        layoutParams.height = -2;
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.setLayoutParams(layoutParams);
    }

    public static final void Y0(TabLayout tabLayout, Ref.IntRef intRef, SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        TabLayout.Tab tabAt = tabLayout.getTabAt(intRef.element);
        if (tabAt != null) {
            tabLayout.setScrollPosition(intRef.element, 0.0f, false);
            tabLayout.selectTab(tabAt);
        }
        solveyStreamDetailActivityV2.y1(intRef.element);
        List<ModelOption> list = solveyStreamDetailActivityV2.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        solveyStreamDetailActivityV2.r1(list.get(intRef.element));
    }

    public static final void a1(TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "<unused var>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, int i) {
        TabLayout.Tab tabAt = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersIndicator.getTabAt(i);
        if (tabAt != null) {
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersIndicator.selectTab(tabAt);
        }
    }

    public static final Unit d1(Map map, Ref.LongRef longRef, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Success, map);
        longRef.element = System.currentTimeMillis();
        SolveBackAdHelper.INSTANCE.recordAdShown();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit e1(Map map, Ref.LongRef longRef, SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Closed, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis() - longRef.element));
        linkedHashMap.put(FirebaseEvent.PARAMS_AD_ID, str);
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_show_to_close_time, linkedHashMap);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "解题返回 onAdClosed 广告关闭");
        solveyStreamDetailActivityV2.finish();
        SolveBackAdHelper.INSTANCE.loadAds();
        return Unit.INSTANCE;
    }

    public static final Unit f1(Map map, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Clicked, map);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit g1(Map map, SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "adUid");
        map.put("errorMsg", str);
        map.put(FirebaseEvent.PARAMS_AD_ID, str2);
        map.put(FirebaseEvent.PARAMS_Error_Msg, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Fail, map);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "解题返回 onAdFailedToShow 广告异常");
        solveyStreamDetailActivityV2.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit h1(Map map, SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        map.put(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue());
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Reject, map);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "解题返回 onAdFailedOfReject 广告被拒绝");
        solveyStreamDetailActivityV2.finish();
        return Unit.INSTANCE;
    }

    public static final Unit j1() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Continue_Click);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit k0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Feedback_Reanswer_Clicked, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, ((SolveyDetailViewModel) solveyStreamDetailActivityV2.getMViewModel()).getQuestionId()), TuplesKt.to("isTryModel", Boolean.valueOf(solveyStreamDetailActivityV2.N0()))}));
        solveyStreamDetailActivityV2.k1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit l0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Feedback_Moredetailed_Clicked, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, ((SolveyDetailViewModel) solveyStreamDetailActivityV2.getMViewModel()).getQuestionId()), TuplesKt.to("isTryModel", Boolean.valueOf(solveyStreamDetailActivityV2.N0()))}));
        solveyStreamDetailActivityV2.O0(ProblemMsgCommand.MoreDetailed.getValue(), VipBuyMoreAIActivity.FROM_ANSWER_MORE_DETAIL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit l1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str) {
        Intrinsics.checkNotNullParameter(str, "selectedModelId");
        solveyStreamDetailActivityV2.h0(str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Feedback_Reanswer_ChooseModel, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, ((SolveyDetailViewModel) solveyStreamDetailActivityV2.getMViewModel()).getQuestionId()), TuplesKt.to("model", str), TuplesKt.to("isTryModel", Boolean.valueOf(solveyStreamDetailActivityV2.N0()))}));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit m0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Feedback_Moreconcise_Clicked, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, ((SolveyDetailViewModel) solveyStreamDetailActivityV2.getMViewModel()).getQuestionId())));
        solveyStreamDetailActivityV2.O0(ProblemMsgCommand.MoreConcise.getValue(), VipBuyMoreAIActivity.FROM_ANSWER_SIMPLIFY);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        int[] iArr = new int[2];
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solveRootView.getLocationInWindow(iArr2);
        int iDp2px = (iArr[1] - iArr2[1]) + ((int) ScreenUtils.dp2px(solveyStreamDetailActivityV2, 48.0f));
        ViewGroup.LayoutParams layoutParams = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutAnswerOcclusion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = iDp2px;
        layoutParams2.addRule(12);
        layoutParams2.removeRule(10);
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutAnswerOcclusion.setLayoutParams(layoutParams2);
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutAnswerOcclusion.setVisibility(0);
        solveyStreamDetailActivityV2.W0();
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solvelyInputView.getEditTextView().setClickable(false);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Page_Show);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p0() {
        KeyboardUtils.registerSoftInputChangedListener(getWindow(), new KeyboardUtils.OnSoftInputChangedListener() { // from class: com.mathsolvenow.panda.ui.detail.d3
            public final void onSoftInputChanged(int i) {
                SolveyStreamDetailActivityV2.q0(this.a, i);
            }
        });
        KeyboardUtils.fixAndroidBug5497(getWindow());
        KeyboardUtils.fixSoftInputLeaks(getWindow());
        final String questionId = ((SolveyDetailViewModel) getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.setQuestionId(questionId);
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.setLocked(!M0());
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.setOnSendClick(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.e3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV2.r0(questionId, this, (String) obj);
            }
        });
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.setOnLockedClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.f3
            public final Object invoke() {
                return SolveyStreamDetailActivityV2.s0(this.a);
            }
        });
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.setOnVoicePanelVisibilityChanged(new Function2() { // from class: com.mathsolvenow.panda.ui.detail.g3
            public final Object invoke(Object obj, Object obj2) {
                return SolveyStreamDetailActivityV2.t0(this.a, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, int i) {
        if (i > 0) {
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solvelyInputView.setVoicePanelHeight(i);
        }
        ConstraintLayout constraintLayout = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutSendAsk;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutSendAsk");
        if (constraintLayout.getVisibility() != 0) {
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solveScrollView.setPadding(0, NumberExtKt.getDp(8), 0, NumberExtKt.getDp(8));
        } else if (!((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solvelyInputView.isVoicePanelVisible()) {
            if (i > 0) {
                ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solveScrollView.setPadding(0, NumberExtKt.getDp(8), 0, NumberExtKt.getDp(24));
            } else {
                solveyStreamDetailActivityV2.w1();
            }
        }
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutSendAsk.setPadding(0, NumberExtKt.getDp(8), 0, i > 0 ? NumberExtKt.getDp(8) : NumberExtKt.getDp(24));
    }

    public static final void q1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        solveyStreamDetailActivityV2.w1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit r0(String str, SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str2) {
        Intrinsics.checkNotNullParameter(str2, MimeTypes.BASE_TYPE_TEXT);
        if (str2.length() > 0) {
            ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
            thirdPartyModelUsageTracker.recordFollowupUsage(str, thirdPartyModelUsageTracker.getFOLLOWUP_PURCHASE_CONFIG());
            AnswerAttemptFragment answerAttemptFragmentC0 = solveyStreamDetailActivityV2.c0(((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getCurrentItem());
            if (answerAttemptFragmentC0 != null) {
                answerAttemptFragmentC0.toAskForMsg(str2);
            }
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solvelyInputView.clearText();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void recordLog() {
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        if (cacheUtil.isFirstInSolveyDetail()) {
            FirebaseLogger.INSTANCE.logEvent("Solve_Solving_FirstPageEnter");
        }
        cacheUtil.recordInSolveyDetail();
        cacheUtil.recordUniqueSolveyDetail(((SolveyDetailViewModel) getMViewModel()).getQuestionId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean isMultipleMode = App.INSTANCE.getAppResolveDetailViewModelV2().getIsMultipleMode();
        if (isMultipleMode != null) {
            linkedHashMap.put(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter, linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit s0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) solveyStreamDetailActivityV2, VipBuyMoreAIActivity.FROM_ANSWER_ASK, true, false, 8, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit t0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, boolean z, int i) {
        if (z) {
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutSendAsk.setPadding(0, NumberExtKt.getDp(8), 0, NumberExtKt.getDp(8));
        } else {
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutSendAsk.setPadding(0, NumberExtKt.getDp(8), 0, NumberExtKt.getDp(24));
        }
        return Unit.INSTANCE;
    }

    public static final Unit v0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        solveyStreamDetailActivityV2.c1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str, int i, boolean z) {
        if (solveyStreamDetailActivityV2.isFinishing() || solveyStreamDetailActivityV2.isDestroyed()) {
            return;
        }
        int iB0 = (!solveyStreamDetailActivityV2.isMultiModelEnabled || str == null) ? i : solveyStreamDetailActivityV2.b0(str);
        if (iB0 < 0) {
            LogUtils.INSTANCE.debugInfo(solveyStreamDetailActivityV2.TAG, "找不到对应的 position, modelType=" + str);
            return;
        }
        AnswerAttemptFragment answerAttemptFragmentC0 = solveyStreamDetailActivityV2.c0(iB0);
        if (((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getAdapter() != null) {
            RecyclerView.Adapter adapter = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (adapter.getItemCount() > 1 && answerAttemptFragmentC0 != null && answerAttemptFragmentC0.isPositiveHeight()) {
                View view = answerAttemptFragmentC0.getView();
                if (view != null) {
                    Integer num = solveyStreamDetailActivityV2.fragmentHeightMap.get(Integer.valueOf(iB0));
                    int iIntValue = num != null ? num.intValue() : -1;
                    LogUtils logUtils = LogUtils.INSTANCE;
                    logUtils.debugInfo("流式", "updatePagerHeightForCurrentPage,设置可以更新高度,measuredHeight:" + iIntValue + " isSave:" + z);
                    if (iIntValue == -1) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        iIntValue = view.getMeasuredHeight();
                        if (iIntValue > 0 && z) {
                            solveyStreamDetailActivityV2.fragmentHeightMap.put(Integer.valueOf(iB0), Integer.valueOf(iIntValue));
                        }
                    }
                    if (iIntValue <= 0 || ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getLayoutParams().height == iIntValue) {
                        return;
                    }
                    logUtils.debugInfo("流式", "updatePagerHeightForCurrentPage,更新高度，position: " + i + " realPosition:" + iB0 + ",measuredHeight:" + iIntValue);
                    ViewGroup.LayoutParams layoutParams = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.getLayoutParams();
                    layoutParams.height = iIntValue;
                    ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answersPager.setLayoutParams(layoutParams);
                    return;
                }
                return;
            }
        }
        solveyStreamDetailActivityV2.setPagerHeightWrap(iB0, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        VipBuyMoreAIActivity.INSTANCE.start(solveyStreamDetailActivityV2.vipBuyMoreLauncher, (Context) solveyStreamDetailActivityV2, VipBuyMoreAIActivity.FROM_ANSWER_BLUR, true);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Page_Click);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2) {
        int height = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).layoutSendAsk.getHeight();
        if (height > 0) {
            ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solveScrollView.setPadding(0, NumberExtKt.getDp(8), 0, height);
            return;
        }
        AnswerFeedbackButtonsView answerFeedbackButtonsView = ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).answerFeedbackButtons;
        Intrinsics.checkNotNullExpressionValue(answerFeedbackButtonsView, "answerFeedbackButtons");
        ((ActivitySolveyStreamDetailBinding) solveyStreamDetailActivityV2.getMDatabind()).solveScrollView.setPadding(0, NumberExtKt.getDp(8), 0, answerFeedbackButtonsView.getVisibility() == 0 ? NumberExtKt.getDp(82) + NumberExtKt.getDp(48) : NumberExtKt.getDp(82));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y0(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, View view) {
        if (TextUtils.isEmpty(solveyStreamDetailActivityV2.filePath)) {
            return;
        }
        String str = solveyStreamDetailActivityV2.filePath;
        Intrinsics.checkNotNull(str);
        List listListOf = CollectionsKt.listOf(str);
        CloseParams closeParams = new CloseParams();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ScreenUtils.dp2px(solveyStreamDetailActivityV2, 24.0f), (int) ScreenUtils.dp2px(solveyStreamDetailActivityV2, 24.0f));
        layoutParams.gravity = 8388659;
        layoutParams.setMarginStart((int) ScreenUtils.dp2px(solveyStreamDetailActivityV2, 14.0f));
        int notchHeight = NotchModeUtil.INSTANCE.getNotchHeight(solveyStreamDetailActivityV2);
        if (notchHeight == 0) {
            notchHeight = (int) ScreenUtils.dp2px(solveyStreamDetailActivityV2, 32.0f);
        }
        layoutParams.topMargin = notchHeight;
        closeParams.setCloseLayoutParams(layoutParams);
        OpenImage.with(solveyStreamDetailActivityV2).setNoneClickView().setShowClose(closeParams).setSrcImageViewScaleType(ImageView.ScaleType.CENTER_CROP, true).setImageUrlList(listListOf, MediaType.IMAGE).setClickPosition(0).show();
    }

    public final void A1() {
        long j;
        String questionCategory;
        String realSubject;
        List<String> subType;
        String string;
        if (J0()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = this.foregroundTime - this.backTime;
            if (j2 < 0) {
                j2 = 0;
            }
            long j3 = (jCurrentTimeMillis - this.mPageCrateTime) - j2;
            Long l = this.mPageShowFinalTime;
            if (l != null) {
                long jLongValue = l.longValue();
                long j4 = this.foregroundTime;
                int i = j4 != 0 ? (int) (j4 - jLongValue) : 0;
                j = (jCurrentTimeMillis - jLongValue) - ((long) (i >= 0 ? i : 0));
            } else {
                j = -1;
            }
            Pair pair = TuplesKt.to("stay_time", Long.valueOf(j3));
            App.Companion companion = App.INSTANCE;
            SolvedProblem solvedProblem = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            String str = "";
            if (solvedProblem == null || (questionCategory = solvedProblem.getQuestionCategory()) == null) {
                questionCategory = "";
            }
            Pair pair2 = TuplesKt.to("questionCategory", questionCategory);
            SolvedProblem solvedProblem2 = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            if (solvedProblem2 == null || (realSubject = solvedProblem2.getRealSubject()) == null) {
                realSubject = "";
            }
            Pair pair3 = TuplesKt.to("realSubject", realSubject);
            SolvedProblem solvedProblem3 = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            if (solvedProblem3 != null && (subType = solvedProblem3.getSubType()) != null && (string = subType.toString()) != null) {
                str = string;
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.page_answer_stay_time, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("subType", str), TuplesKt.to("finalAnswerStayTime", Long.valueOf(j))}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0() {
        boolean z = Build.VERSION.SDK_INT > 29;
        if (FirebaseConfigManager.INSTANCE.getBoolean("isDisGLMaxHeight") && z) {
            return;
        }
        int i = z ? 16300 : 8100;
        Preferences preferences = Preferences.INSTANCE;
        if (preferences.getGlobal().getInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, -1) == -1) {
            try {
                Object systemService = getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                if (((ActivityManager) systemService).getDeviceConfigurationInfo().reqGlEsVersion < 131072) {
                    preferences.getGlobal().putInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, i);
                    FirebaseLogger.INSTANCE.logEvent("solve_get_gl_max_size_error", MapsKt.mapOf(TuplesKt.to("error", "notSupportGL2")));
                    return;
                }
                GLSurfaceView gLSurfaceView = new GLSurfaceView(this);
                gLSurfaceView.setEGLContextClientVersion(2);
                gLSurfaceView.setRenderer(new SolveyStreamDetailActivityV2$initMaxWebHeight$1$1(this, i));
                this.glSurfaceView = gLSurfaceView;
                ((ActivitySolveyStreamDetailBinding) getMDatabind()).solveRootView.addView(gLSurfaceView, 1, 1);
                GLSurfaceView gLSurfaceView2 = this.glSurfaceView;
                if (gLSurfaceView2 != null) {
                    gLSurfaceView2.onResume();
                }
            } catch (Exception e) {
                Preferences.INSTANCE.getGlobal().putInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, i);
                FirebaseLogger.INSTANCE.logEvent("solve_get_gl_max_size_error", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean J0() {
        return Intrinsics.areEqual(((SolveyDetailViewModel) getMViewModel()).getFrom(), "ocr");
    }

    public final boolean K0() {
        return ((Boolean) this.isMore3Question.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean M0() {
        return !ThirdPartyModelUsageTracker.INSTANCE.shouldLockFollowup(((SolveyDetailViewModel) getMViewModel()).getQuestionId());
    }

    public final boolean N0() {
        return CacheUtil.INSTANCE.isPlusUser();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(int command, String from) {
        List<AnswerFragmentData> listEmptyList;
        if (!M0()) {
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) this, from, true, false, 8, (Object) null);
            return;
        }
        int currentItem = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getCurrentItem();
        AnswersPagerAdapter adapter = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getAdapter();
        AnswersPagerAdapter answersPagerAdapter = adapter instanceof AnswersPagerAdapter ? adapter : null;
        if (answersPagerAdapter == null || (listEmptyList = answersPagerAdapter.getAllData()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        AnswerFragmentData answerFragmentData = (AnswerFragmentData) CollectionsKt.getOrNull(listEmptyList, currentItem);
        if (answerFragmentData == null) {
            return;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1(answerFragmentData.getAnswerId(), this, ((SolveyDetailViewModel) getMViewModel()).getQuestionId(), answerFragmentData.getAttemptNo(), command, null), 2, (Object) null);
    }

    public final void Q0(int fromAnswerPosition, String fromAnswerId, List<String> selectedTags, String userInput, List<? extends Uri> imageUris, boolean isHaveSubmit, boolean isReAnswerForMoreAI, String answerDisplayModel) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(isReAnswerForMoreAI, fromAnswerId, answerDisplayModel, fromAnswerPosition, selectedTags, userInput, imageUris, isHaveSubmit, null), 2, (Object) null);
    }

    public final void T0(ShapeTextView textView) {
        textView.setText(StringUtils.getString(R.string.pro));
        textView.setTextColor(Color.parseColor("#461702"));
        textView.getShapeDrawableBuilder().setSolidColor(Color.parseColor("#FFCE4F")).setRadius(ConvertUtils.dp2px(4.0f)).intoBackground();
    }

    public final void U0(ShapeTextView textView) {
        textView.setText(StringUtils.getString(R.string.free_trial));
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.getShapeDrawableBuilder().setSolidGradientColors(Color.parseColor("#FF7700"), Color.parseColor("#FF0D00")).setRadius(ConvertUtils.dp2px(4.0f)).intoBackground();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(List<AnswerFragmentData> attemptNos) {
        if (this.isMultiModelEnabled) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersIndicator.setVisibility(8);
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).multiModelContainer.setVisibility(0);
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setUserInputEnabled(false);
            X0(attemptNos);
            return;
        }
        boolean z = attemptNos.size() > 1;
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).multiModelContainer.setVisibility(8);
        TabLayout tabLayout = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersIndicator;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "answersIndicator");
        tabLayout.setVisibility(z ? 0 : 8);
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setUserInputEnabled(true);
        Z0(attemptNos);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        try {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).blurOcclusion.setupWith(viewGroup, Build.VERSION.SDK_INT >= 31 ? new RenderEffectBlur() : new RenderScriptBlur(this)).setFrameClearDrawable(viewGroup.getBackground()).setBlurRadius(16.0f).setBlurAutoUpdate(false).setBlurEnabled(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(List<AnswerFragmentData> attemptNos) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Switch_Model_Solve_Show, MapsKt.mapOf(new Pair[]{TuplesKt.to("state", this.isVip ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed), TuplesKt.to("isTryModel", Boolean.valueOf(N0()))}));
        final TabLayout tabLayout = ((ActivitySolveyStreamDetailBinding) getMDatabind()).multiModelTabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "multiModelTabLayout");
        tabLayout.removeAllTabs();
        List<ModelOption> list = this.multiModelOptions;
        List<ModelOption> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ModelOption modelOption = (ModelOption) obj;
            TabLayout.Tab tabNewTab = tabLayout.newTab();
            Intrinsics.checkNotNullExpressionValue(tabNewTab, "newTab(...)");
            tabNewTab.setCustomView(a0(modelOption, (this.isVip || N0()) ? false : true));
            tabNewTab.setTag(modelOption);
            tabLayout.addTab(tabNewTab);
            i = i2;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        List<AnswerFragmentData> list3 = attemptNos;
        if (!list3.isEmpty()) {
            String answerDisplayModel = ((AnswerFragmentData) CollectionsKt.first(attemptNos)).getAnswerDisplayModel();
            List<ModelOption> list4 = this.multiModelOptions;
            if (list4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            } else {
                list2 = list4;
            }
            Iterator<ModelOption> it = list2.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().getId(), answerDisplayModel)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                intRef.element = i3;
            }
        }
        int tabCount = tabLayout.getTabCount();
        int i4 = intRef.element;
        if (tabCount > i4) {
            this.selectedModelIndex = i4;
            tabLayout.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.z2
                @Override // java.lang.Runnable
                public final void run() {
                    SolveyStreamDetailActivityV2.Y0(tabLayout, intRef, this);
                }
            });
        }
        AnswersPagerAdapter answersPagerAdapter = new AnswersPagerAdapter(this, ((SolveyDetailViewModel) getMViewModel()).getQuestionId(), attemptNos);
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setAdapter(answersPagerAdapter);
        this.answersAdapter = answersPagerAdapter;
        if (!list3.isEmpty()) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setCurrentItem(0, false);
        }
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$setupMultiModelTabLayout$3
            public void onTabReselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v10, types: [android.content.Context, com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2] */
            public void onTabSelected(TabLayout.Tab tab) {
                List<AnswerFragmentData> listEmptyList;
                boolean z;
                Intrinsics.checkNotNullParameter(tab, "tab");
                LogUtils.INSTANCE.debugInfo(this.a.TAG, "onTabSelected Position: " + tab.getPosition() + ", selectedModelIndex: " + this.a.selectedModelIndex + ", isSolving: " + this.a.isSolving);
                if (this.a.selectedModelIndex == tab.getPosition()) {
                    return;
                }
                Object tag = tab.getTag();
                String answerId = null;
                ModelOption modelOption2 = tag instanceof ModelOption ? (ModelOption) tag : null;
                if (modelOption2 == null) {
                    return;
                }
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Switch_Model_Solve_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("state", this.a.isVip ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed), TuplesKt.to("modelName", modelOption2.getId()), TuplesKt.to("isTryModel", Boolean.valueOf(this.a.N0()))}));
                AnswersPagerAdapter adapter = ((ActivitySolveyStreamDetailBinding) this.a.getMDatabind()).answersPager.getAdapter();
                AnswersPagerAdapter answersPagerAdapter2 = adapter instanceof AnswersPagerAdapter ? adapter : null;
                if (answersPagerAdapter2 == null || (listEmptyList = answersPagerAdapter2.getAllData()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<AnswerFragmentData> list5 = listEmptyList;
                int i5 = 0;
                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                    Iterator<T> it2 = list5.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        } else if (Intrinsics.areEqual(((AnswerFragmentData) it2.next()).getAnswerDisplayModel(), modelOption2.getId())) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                int i6 = -1;
                if (this.a.isSolving) {
                    if (!Intrinsics.areEqual(this.a.currentSolvingModel, modelOption2.getId())) {
                        LogUtils.INSTANCE.debugInfo(this.a.TAG, "解析中，禁止切换到其他模型: " + modelOption2.getId());
                        ?? r11 = this.a;
                        String string = ContextCompat.getString((Context) r11, R.string.please_wait_the_answer);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        r11.m1(string);
                        TabLayout tabLayout2 = tabLayout;
                        tabLayout2.selectTab(tabLayout2.getTabAt(this.a.selectedModelIndex));
                        if (this.a.isMultiModelEnabled) {
                            SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2 = this.a;
                            solveyStreamDetailActivityV2.y1(solveyStreamDetailActivityV2.selectedModelIndex);
                            return;
                        }
                        return;
                    }
                    LogUtils.INSTANCE.debugInfo(this.a.TAG, "切换到正在解析的模型: " + modelOption2.getId());
                    Iterator<AnswerFragmentData> it3 = listEmptyList.iterator();
                    while (it3.hasNext()) {
                        if (Intrinsics.areEqual(it3.next().getAnswerDisplayModel(), modelOption2.getId())) {
                            i6 = i5;
                            break;
                        }
                        i5++;
                    }
                    if (i6 >= 0) {
                        ((ActivitySolveyStreamDetailBinding) this.a.getMDatabind()).answersPager.setCurrentItem(i6, true);
                        this.a.y1(tab.getPosition());
                        this.a.selectedModelIndex = tab.getPosition();
                        this.a.r1(modelOption2);
                        return;
                    }
                    return;
                }
                if (this.a.isVip || Intrinsics.areEqual(modelOption2.getId(), MoreAIType.Solvely.getValue()) || this.a.N0()) {
                    this.a.y1(tab.getPosition());
                    int currentItem = ((ActivitySolveyStreamDetailBinding) this.a.getMDatabind()).answersPager.getCurrentItem();
                    AnswersPagerAdapter adapter2 = ((ActivitySolveyStreamDetailBinding) this.a.getMDatabind()).answersPager.getAdapter();
                    AnswersPagerAdapter answersPagerAdapter3 = adapter2 instanceof AnswersPagerAdapter ? adapter2 : null;
                    if (answersPagerAdapter3 != null) {
                        AnswerFragmentData answerFragmentData = (AnswerFragmentData) CollectionsKt.getOrNull(answersPagerAdapter3.getAllData(), currentItem);
                        if (answerFragmentData != null) {
                            answerId = answerFragmentData.getAnswerId();
                        }
                    } else {
                        answerId = "";
                    }
                    this.a.selectedModelIndex = tab.getPosition();
                    this.a.r1(modelOption2);
                    this.a.o1(answerId, modelOption2.getId());
                    return;
                }
                if (!z) {
                    LogUtils.INSTANCE.debugInfo(this.a.TAG, "非VIP用户点击无历史记录的模型，跳转购买页: " + modelOption2.getId());
                    VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) this.a, VipBuyMoreAIActivity.FROM_ANSWER_SWITCH_MODEL, true, false, 8, (Object) null);
                    TabLayout tabLayout3 = tabLayout;
                    tabLayout3.selectTab(tabLayout3.getTabAt(this.a.selectedModelIndex));
                    SolveyStreamDetailActivityV2 solveyStreamDetailActivityV3 = this.a;
                    solveyStreamDetailActivityV3.y1(solveyStreamDetailActivityV3.selectedModelIndex);
                    return;
                }
                LogUtils.INSTANCE.debugInfo(this.a.TAG, "非VIP用户切换到已有历史记录的模型: " + modelOption2.getId());
                Iterator<AnswerFragmentData> it4 = listEmptyList.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.areEqual(it4.next().getAnswerDisplayModel(), modelOption2.getId())) {
                        i6 = i5;
                        break;
                    }
                    i5++;
                }
                if (i6 >= 0) {
                    ((ActivitySolveyStreamDetailBinding) this.a.getMDatabind()).answersPager.setCurrentItem(i6, true);
                    this.a.y1(tab.getPosition());
                    this.a.selectedModelIndex = tab.getPosition();
                    this.a.r1(modelOption2);
                }
            }

            public void onTabUnselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                this.a.z1(tab, 0);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(List<AnswerFragmentData> attemptNos) {
        AnswersPagerAdapter answersPagerAdapter = new AnswersPagerAdapter(this, ((SolveyDetailViewModel) getMViewModel()).getQuestionId(), attemptNos);
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setAdapter(answersPagerAdapter);
        this.answersAdapter = answersPagerAdapter;
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$setupReAnswerTabLayout$1
        });
        TabLayoutMediator tabLayoutMediator = this.answersMediator;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        TabLayoutMediator tabLayoutMediator2 = new TabLayoutMediator(((ActivitySolveyStreamDetailBinding) getMDatabind()).answersIndicator, ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.mathsolvenow.panda.ui.detail.k3
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                SolveyStreamDetailActivityV2.a1(tab, i);
            }
        });
        this.answersMediator = tabLayoutMediator2;
        tabLayoutMediator2.attach();
        final int lastIndex = CollectionsKt.getLastIndex(attemptNos);
        if (lastIndex >= 0) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setCurrentItem(lastIndex, false);
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersIndicator.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.r3
                @Override // java.lang.Runnable
                public final void run() {
                    SolveyStreamDetailActivityV2.b1(this.a, lastIndex);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a0(ModelOption modelOption, boolean isShowPro) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.tab_model_option, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivModelIcon);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvModelTitle);
        ShapeTextView shapeTextViewFindViewById = viewInflate.findViewById(R.id.tvProTag);
        imageView.setImageResource(modelOption.getIconResId());
        if (Intrinsics.areEqual(modelOption.getId(), MoreAIType.GPT.getValue())) {
            imageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, 2131099973)));
        }
        textView.setText(modelOption.getTitle());
        boolean z = modelOption.isProFeature() && isShowPro;
        if (z) {
            if (Intrinsics.areEqual(AppKt.getQsViewModel().getIsTrialPeriod(), Boolean.TRUE)) {
                Intrinsics.checkNotNull(shapeTextViewFindViewById);
                U0(shapeTextViewFindViewById);
            } else {
                Intrinsics.checkNotNull(shapeTextViewFindViewById);
                T0(shapeTextViewFindViewById);
            }
        }
        shapeTextViewFindViewById.setVisibility(z ? 0 : 8);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void addScrollBottomListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.scrollBottomListeners.add(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b0(String modelType) {
        AnswersPagerAdapter adapter = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getAdapter();
        AnswersPagerAdapter answersPagerAdapter = adapter instanceof AnswersPagerAdapter ? adapter : null;
        if (answersPagerAdapter == null) {
            return -1;
        }
        Iterator<AnswerFragmentData> it = answersPagerAdapter.getAllData().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getAnswerDisplayModel(), modelType)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnswerAttemptFragment c0(int position) {
        ViewPager2 viewPager2 = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "answersPager");
        AnswersPagerAdapter adapter = viewPager2.getAdapter();
        AnswersPagerAdapter answersPagerAdapter = adapter instanceof AnswersPagerAdapter ? adapter : null;
        if (answersPagerAdapter != null && position < answersPagerAdapter.getItemCount()) {
            return answersPagerAdapter.getFragmentAt(position);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1() {
        boolean zIsPlusUser = CacheUtil.INSTANCE.isPlusUser();
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.ads_int_back_check_sent, MapsKt.mapOf(TuplesKt.to("isVip", Boolean.valueOf(zIsPlusUser))));
        if (zIsPlusUser) {
            finish();
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, string), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.SolveBack.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, AdType.INTERSTITIAL.getTypeName())});
        LogUtils logUtils = LogUtils.INSTANCE;
        SolveBackAdHelper solveBackAdHelper = SolveBackAdHelper.INSTANCE;
        logUtils.debugInfo("InterstitialAd", "showInterstitialAd 解题返回:" + solveBackAdHelper.isReadyToShowAd());
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Request_Sent, mapMutableMapOf);
        if (!solveBackAdHelper.isReadyToShowAd()) {
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Fail, mapMutableMapOf);
            solveBackAdHelper.loadAds();
            finish();
        } else {
            final Ref.LongRef longRef = new Ref.LongRef();
            mapMutableMapOf.put(FirebaseEvent.PARAMS_AD_ID, solveBackAdHelper.getReadyAdId());
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Success, mapMutableMapOf);
            logUtils.debugInfo("InterstitialAd", "showInterstitialAd 解题返回可以显示广告");
            solveBackAdHelper.showAd(this, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.t3
                public final Object invoke(Object obj) {
                    return SolveyStreamDetailActivityV2.d1(mapMutableMapOf, longRef, (String) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.u3
                public final Object invoke(Object obj) {
                    return SolveyStreamDetailActivityV2.e1(mapMutableMapOf, longRef, this, (String) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v3
                public final Object invoke(Object obj) {
                    return SolveyStreamDetailActivityV2.f1(mapMutableMapOf, (String) obj);
                }
            }, new Function2() { // from class: com.mathsolvenow.panda.ui.detail.w3
                public final Object invoke(Object obj, Object obj2) {
                    return SolveyStreamDetailActivityV2.g1(mapMutableMapOf, this, (String) obj, (String) obj2);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.x3
                public final Object invoke() {
                    return SolveyStreamDetailActivityV2.h1(mapMutableMapOf, this);
                }
            }));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String d0() {
        AnswersPagerAdapter adapter = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getAdapter();
        AnswersPagerAdapter answersPagerAdapter = adapter instanceof AnswersPagerAdapter ? adapter : null;
        int currentItem = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getCurrentItem();
        List<AnswerFragmentData> allData = answersPagerAdapter != null ? answersPagerAdapter.getAllData() : null;
        if (allData == null || currentItem < 0 || currentItem >= allData.size()) {
            return null;
        }
        return allData.get(currentItem).getAnswerId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void disableBottomAsk() {
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.getEditTextView().setEnabled(false);
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.touchStartX = ev.getRawX();
            this.touchStartY = ev.getRawY();
            this.isScrolling = false;
        } else if (action == 1) {
            if (!this.isScrolling) {
                ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.handleOutsideTouch(ev);
            }
            this.isScrolling = false;
        } else if (action == 2) {
            float fAbs = Math.abs(ev.getRawX() - this.touchStartX);
            float fAbs2 = Math.abs(ev.getRawY() - this.touchStartY);
            if (((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) > this.SCROLL_THRESHOLD) {
                this.isScrolling = true;
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(ev);
    }

    public final MMKVGlobalPreferences e0() {
        return (MMKVGlobalPreferences) this.mmkvGlobalPreferences.getValue();
    }

    public final void f0() {
        String strD0 = d0();
        if (strD0 == null || strD0.length() == 0) {
            return;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV2$handleLanguageButtonClick$1(this, strD0, null), 3, (Object) null);
    }

    public final void g0(String currentAnswerId, String newLanguageCode) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new SolveyStreamDetailActivityV2$handleLanguageSwitch$1(this, currentAnswerId, newLanguageCode, null), 2, (Object) null);
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public int getAttemptCount() {
        AnswersPagerAdapter answersPagerAdapter = this.answersAdapter;
        if (answersPagerAdapter != null) {
            return answersPagerAdapter.getItemCount();
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(String selectedModelId) {
        Object next;
        int i;
        List<AnswerFragmentData> listEmptyList;
        boolean z;
        String answerId;
        List<ModelOption> list = this.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ModelOption) next).getId(), selectedModelId));
        ModelOption modelOption = (ModelOption) next;
        if (modelOption == null) {
            return;
        }
        List<ModelOption> list2 = this.multiModelOptions;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list2 = null;
        }
        Iterator<ModelOption> it2 = list2.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            } else if (Intrinsics.areEqual(it2.next().getId(), selectedModelId)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            return;
        }
        TabLayout tabLayout = ((ActivitySolveyStreamDetailBinding) getMDatabind()).multiModelTabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "multiModelTabLayout");
        TabLayout.Tab tabAt = tabLayout.getTabAt(i3);
        if (tabAt == null) {
            return;
        }
        AnswersPagerAdapter adapter = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getAdapter();
        AnswersPagerAdapter answersPagerAdapter = adapter instanceof AnswersPagerAdapter ? adapter : null;
        if (answersPagerAdapter == null || (listEmptyList = answersPagerAdapter.getAllData()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<AnswerFragmentData> list3 = listEmptyList;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it3 = list3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                } else if (Intrinsics.areEqual(((AnswerFragmentData) it3.next()).getAnswerDisplayModel(), selectedModelId)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("ReAnswerDialog");
        ReAnswerDialog reAnswerDialog = fragmentFindFragmentByTag instanceof ReAnswerDialog ? (ReAnswerDialog) fragmentFindFragmentByTag : null;
        if (this.isVip || Intrinsics.areEqual(selectedModelId, MoreAIType.Solvely.getValue()) || N0()) {
            this.selectedModelIndex = i3;
            tabLayout.selectTab(tabAt);
            y1(i3);
            AnswerFragmentData answerFragmentData = (AnswerFragmentData) CollectionsKt.getOrNull(listEmptyList, ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getCurrentItem());
            if (answerFragmentData == null || (answerId = answerFragmentData.getAnswerId()) == null) {
                answerId = "";
            }
            r1(modelOption);
            AnswerFeedbackButtonsView answerFeedbackButtonsView = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons;
            Intrinsics.checkNotNullExpressionValue(answerFeedbackButtonsView, "answerFeedbackButtons");
            if (answerFeedbackButtonsView.getVisibility() == 0) {
                ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons.updateButtonVisibility(selectedModelId);
            }
            o1(answerId, selectedModelId);
            if (reAnswerDialog != null) {
                reAnswerDialog.dismiss();
                return;
            }
            return;
        }
        if (!z) {
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) this, VipBuyMoreAIActivity.FROM_ANSWER_DIALOG_SWITCH_MODEL, true, false, 8, (Object) null);
            return;
        }
        Iterator<AnswerFragmentData> it4 = listEmptyList.iterator();
        while (it4.hasNext()) {
            if (Intrinsics.areEqual(it4.next().getAnswerDisplayModel(), selectedModelId)) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i >= 0) {
            this.selectedModelIndex = i3;
            tabLayout.selectTab(tabAt);
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setCurrentItem(i, true);
            y1(i3);
            r1(modelOption);
            AnswerFeedbackButtonsView answerFeedbackButtonsView2 = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons;
            Intrinsics.checkNotNullExpressionValue(answerFeedbackButtonsView2, "answerFeedbackButtons");
            if (answerFeedbackButtonsView2.getVisibility() == 0) {
                ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons.updateButtonVisibility(selectedModelId);
            }
            if (reAnswerDialog != null) {
                reAnswerDialog.dismiss();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        View customView;
        TabLayout tabLayout = ((ActivitySolveyStreamDetailBinding) getMDatabind()).multiModelTabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "multiModelTabLayout");
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i);
            if (tabAt != null && (customView = tabAt.getCustomView()) != null) {
                View viewFindViewById = customView.findViewById(R.id.tvProTag);
                Object tag = tabAt.getTag();
                ModelOption modelOption = tag instanceof ModelOption ? (ModelOption) tag : null;
                if (this.isVip) {
                    viewFindViewById.setVisibility(8);
                } else if (Intrinsics.areEqual(modelOption != null ? modelOption.getId() : null, MoreAIType.Solvely.getValue()) || N0()) {
                    viewFindViewById.setVisibility(8);
                } else {
                    viewFindViewById.setVisibility(0);
                }
            }
        }
    }

    public final void i1() {
        FreeUserWatchAdDialog freeUserWatchAdDialogNewInstance$default = FreeUserWatchAdDialog.Companion.newInstance$default(FreeUserWatchAdDialog.INSTANCE, null, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.l3
            public final Object invoke() {
                return SolveyStreamDetailActivityV2.j1();
            }
        }, 1, null);
        this.freeUserWatchAdDialog = freeUserWatchAdDialogNewInstance$default;
        if (freeUserWatchAdDialogNewInstance$default != null) {
            freeUserWatchAdDialogNewInstance$default.show(getSupportFragmentManager(), "freeUserDialog");
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Continue_Pop);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        QuestionScan questionScan;
        String questionId;
        if (this.isForceKilled) {
            finish();
            MainActivity.INSTANCE.start(KtxKt.getAppContext(), 1);
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(((ActivitySolveyStreamDetailBinding) getMDatabind()).solveRootView, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.detail.p2
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SolveyStreamDetailActivityV2.D0(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(((ActivitySolveyStreamDetailBinding) getMDatabind()).solveRootView);
        this.flashDealViewModel = (FlashDealViewModel) new ViewModelProvider(this).get(FlashDealViewModel.class);
        String value = MoreAIType.Solvely.getValue();
        String string = ContextCompat.getString(this, R.string.fast);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = ContextCompat.getString(this, R.string.solvely_ai);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ModelOption modelOption = new ModelOption(value, string, string2, R.mipmap.ic_more_ai_solve_get, false);
        String value2 = MoreAIType.GPT.getValue();
        String string3 = ContextCompat.getString(this, R.string.gpt_5_pro);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = ContextCompat.getString(this, R.string.third_party_model);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        ModelOption modelOption2 = new ModelOption(value2, string3, string4, R.mipmap.ic_gpt_white, true);
        String value3 = MoreAIType.Google.getValue();
        String string5 = ContextCompat.getString(this, R.string.gemini_pro);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = ContextCompat.getString(this, R.string.third_party_model);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        ModelOption modelOption3 = new ModelOption(value3, string5, string6, R.mipmap.ic_google, true);
        String value4 = MoreAIType.Claude.getValue();
        String string7 = ContextCompat.getString(this, R.string.claude_max);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = ContextCompat.getString(this, R.string.third_party_model);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        this.multiModelOptions = CollectionsKt.listOf(new ModelOption[]{modelOption, modelOption2, modelOption3, new ModelOption(value4, string7, string8, R.mipmap.ic_claude, true)});
        App.Companion companion = App.INSTANCE;
        companion.getAppResolveDetailViewModelV2().setQuestionScan((QuestionScan) getIntent().getParcelableExtra("questionData"));
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = companion.getAppResolveDetailViewModelV2();
        if (companion.getAppResolveDetailViewModelV2().getQuestionScan() != null ? (questionScan = companion.getAppResolveDetailViewModelV2().getQuestionScan()) == null || (questionId = questionScan.getQuestionId()) == null : (questionId = getIntent().getStringExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID)) == null) {
            questionId = "";
        }
        appResolveDetailViewModelV2.setQuestionId(questionId);
        SolveyDetailViewModel solveyDetailViewModel = (SolveyDetailViewModel) getMViewModel();
        String questionId2 = companion.getAppResolveDetailViewModelV2().getQuestionId();
        if (questionId2 == null) {
            questionId2 = "";
        }
        solveyDetailViewModel.setQuestionId(questionId2);
        AppResolveDetailViewModelV2 appResolveDetailViewModelV3 = companion.getAppResolveDetailViewModelV2();
        String stringExtra = getIntent().getStringExtra("from");
        if (stringExtra == null) {
            stringExtra = "ocr";
        }
        appResolveDetailViewModelV3.setFrom(stringExtra);
        SolveyDetailViewModel solveyDetailViewModel2 = (SolveyDetailViewModel) getMViewModel();
        String from = companion.getAppResolveDetailViewModelV2().getFrom();
        solveyDetailViewModel2.setFrom(from != null ? from : "ocr");
        companion.getAppResolveDetailViewModelV2().setQuestionPicPath(getIntent().getStringExtra("questionPicPath"));
        companion.getAppResolveDetailViewModelV2().setMultipleMode(getIntent().hasExtra("isMultipleMode") ? Boolean.valueOf(getIntent().getBooleanExtra("isMultipleMode", false)) : null);
        ((SolveyDetailViewModel) getMViewModel()).readProblem(((SolveyDetailViewModel) getMViewModel()).getQuestionId());
        TeXViewMonitor.INSTANCE.resetLoadUrls();
        if (J0()) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Page_From_Scan);
        }
        x0();
        p0();
        j0();
        companion.getAppResolveDetailViewModelV2().getSolvedProblem().observe(this, new SolveyStreamDetailActivityV2Kt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.q2
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV2.E0(this.a, (SolvedProblem) obj);
            }
        }));
        LogUtils logUtils = LogUtils.INSTANCE;
        boolean zJ0 = J0();
        boolean z = companion.getAppResolveDetailViewModelV2().getQuestionScan() != null;
        logUtils.debugInfo("流式", "activity 初始化，isFromOcr()：" + zJ0 + "，scan:" + z + ",isHaveRequest:" + companion.getAppResolveDetailViewModelV2().isHaveRequest() + " ");
        if (J0() && companion.getAppResolveDetailViewModelV2().getQuestionScan() != null && companion.getAppResolveDetailViewModelV2().isHaveRequest()) {
            this.foregroundTime = 0L;
            this.backTime = 0L;
        } else {
            AppResolveDetailViewModelV2 appResolveDetailViewModelV4 = companion.getAppResolveDetailViewModelV2();
            String questionId3 = ((SolveyDetailViewModel) getMViewModel()).getQuestionId();
            String from2 = ((SolveyDetailViewModel) getMViewModel()).getFrom();
            QuestionScan questionScan2 = companion.getAppResolveDetailViewModelV2().getQuestionScan();
            String questionPicPath = companion.getAppResolveDetailViewModelV2().getQuestionPicPath();
            appResolveDetailViewModelV4.setInitData(questionId3, from2, questionScan2, questionPicPath != null ? questionPicPath : "");
            this.foregroundTime = 0L;
            this.backTime = 0L;
        }
        u0();
        recordLog();
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solveScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.mathsolvenow.panda.ui.detail.r2
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                SolveyStreamDetailActivityV2.F0(this.a, view, i, i2, i3, i4);
            }
        });
        C0();
        AppUtils.registerAppStatusChangedListener(this.appBackListener);
        B0();
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass4(null), 2, (Object) null);
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2.initView.5
            /* JADX WARN: Multi-variable type inference failed */
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                List<AnswerFragmentData> allData = null;
                if (!SolveyStreamDetailActivityV2.this.isMultiModelEnabled) {
                    if (SolveyStreamDetailActivityV2.this.firstSetPageHeightList.contains(Integer.valueOf(position))) {
                        SolveyStreamDetailActivityV2.this.updatePagerHeightForCurrentPage(true, position, "");
                    } else {
                        SolveyStreamDetailActivityV2.this.firstSetPageHeightList.add(Integer.valueOf(position));
                    }
                    AnswersPagerAdapter adapter = ((ActivitySolveyStreamDetailBinding) SolveyStreamDetailActivityV2.this.getMDatabind()).answersPager.getAdapter();
                    AnswersPagerAdapter answersPagerAdapter = adapter instanceof AnswersPagerAdapter ? adapter : null;
                    allData = answersPagerAdapter != null ? answersPagerAdapter.getAllData() : null;
                    if (allData == null || position >= allData.size()) {
                        return;
                    }
                    SolveyStreamDetailActivityV2.this.t1(allData.get(position).getAnswerId());
                    return;
                }
                AnswersPagerAdapter adapter2 = ((ActivitySolveyStreamDetailBinding) SolveyStreamDetailActivityV2.this.getMDatabind()).answersPager.getAdapter();
                AnswersPagerAdapter answersPagerAdapter2 = adapter2 instanceof AnswersPagerAdapter ? adapter2 : null;
                List<AnswerFragmentData> allData2 = answersPagerAdapter2 != null ? answersPagerAdapter2.getAllData() : null;
                if (allData2 == null || !SolveyStreamDetailActivityV2.this.isMultiModelEnabled || position >= allData2.size()) {
                    return;
                }
                String answerDisplayModel = allData2.get(position).getAnswerDisplayModel();
                List<AnswerFragmentData> list = SolveyStreamDetailActivityV2.this.multiModelOptions;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                } else {
                    allData = list;
                }
                Iterator<AnswerFragmentData> it = allData.iterator();
                while (it.hasNext() && !Intrinsics.areEqual(((ModelOption) it.next()).getId(), answerDisplayModel)) {
                }
                if (SolveyStreamDetailActivityV2.this.firstSetPageHeightList.contains(Integer.valueOf(position))) {
                    SolveyStreamDetailActivityV2.this.updatePagerHeightForCurrentPage(true, position, answerDisplayModel);
                } else {
                    SolveyStreamDetailActivityV2.this.firstSetPageHeightList.add(Integer.valueOf(position));
                }
                ((SolveyDetailViewModel) SolveyStreamDetailActivityV2.this.getMViewModel()).updateLanguageButtonState(allData2.get(position).getAnswerId());
            }
        });
        Class cls = Boolean.TYPE;
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, cls).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.detail.s2
            public final void onChanged(Object obj) {
                SolveyStreamDetailActivityV2.G0(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get(EVENT_HIDE_RE_ANSWER, cls).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.detail.t2
            public final void onChanged(Object obj) {
                SolveyStreamDetailActivityV2.H0(this.a, (Boolean) obj);
            }
        });
        if (isNeedShowAnswerOcclusion()) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).solveScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.detail.u2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SolveyStreamDetailActivityV2.I0(view, motionEvent);
                }
            });
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    /* JADX INFO: renamed from: isAutoScrollEnabled, reason: from getter */
    public boolean getAutoScrollEnabled() {
        return this.autoScrollEnabled;
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public boolean isNeedShowAnswerOcclusion() {
        return !this.isVip && this.isUSOcclusion && !this.isAlreadyShowingAnswerOcclusion && K0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        AnswerFeedbackButtonsView answerFeedbackButtonsView = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons;
        answerFeedbackButtonsView.setOnReAnswerClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.m3
            public final Object invoke() {
                return SolveyStreamDetailActivityV2.k0(this.a);
            }
        });
        answerFeedbackButtonsView.setOnMoreDetailedClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.n3
            public final Object invoke() {
                return SolveyStreamDetailActivityV2.l0(this.a);
            }
        });
        answerFeedbackButtonsView.setOnMoreConciseClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.o3
            public final Object invoke() {
                return SolveyStreamDetailActivityV2.m0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k1() {
        String value;
        List<ModelOption> list = this.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        ModelOption modelOption = (ModelOption) CollectionsKt.getOrNull(list, this.selectedModelIndex);
        if (modelOption == null || (value = modelOption.getId()) == null) {
            value = MoreAIType.Solvely.getValue();
        }
        ReAnswerDialog.Companion.newInstance$default(ReAnswerDialog.INSTANCE, value, ((SolveyDetailViewModel) getMViewModel()).getQuestionId(), false, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.p3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV2.l1(this.a, (String) obj);
            }
        }, null, 20, null).show(getSupportFragmentManager(), "ReAnswerDialog");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(String msg) {
        ToastUtils toastUtils = new ToastUtils();
        toastUtils.setGravity(17, -1, -1);
        if (AppearanceManager.INSTANCE.isDarkMode(this)) {
            toastUtils.setMode("light");
        } else {
            toastUtils.setMode("dark");
        }
        toastUtils.show(msg, new Object[0]);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void n0() {
        getMBaseHandler().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.s3
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV2.o0(this.a);
            }
        });
    }

    public final List<AnswerFragmentData> n1(List<AnswerFragmentData> attemptNos) {
        Object next;
        ArrayList arrayList = new ArrayList();
        List<ModelOption> list = this.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        for (ModelOption modelOption : list) {
            Iterator<T> it = attemptNos.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AnswerFragmentData) next).getAnswerDisplayModel(), modelOption.getId()));
            AnswerFragmentData answerFragmentData = (AnswerFragmentData) next;
            if (answerFragmentData != null) {
                arrayList.add(answerFragmentData);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1(String fromAnswerId, String answerDisplayModel) {
        List<AnswerFragmentData> allData;
        AnswersPagerAdapter adapter = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getAdapter();
        AnswersPagerAdapter answersPagerAdapter = adapter instanceof AnswersPagerAdapter ? adapter : null;
        if (answersPagerAdapter == null || (allData = answersPagerAdapter.getAllData()) == null) {
            return;
        }
        Iterator<AnswerFragmentData> it = allData.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getAnswerDisplayModel(), answerDisplayModel)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.setCurrentItem(i, true);
            return;
        }
        int currentItem = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answersPager.getCurrentItem();
        if (fromAnswerId == null) {
            fromAnswerId = "";
        }
        Q0(currentItem, fromAnswerId, new ArrayList(), "", new ArrayList(), false, true, answerDisplayModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        if (!this.isForceKilled) {
            A1();
            AppUtils.unregisterAppStatusChangedListener(this.appBackListener);
        }
        super.onDestroy();
        getMBaseHandler().removeCallbacksAndMessages(null);
        App.INSTANCE.getAppResolveDetailViewModelV2().cleanup();
        KeyboardUtils.unregisterSoftInputChangedListener(getWindow());
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1() {
        String value;
        if (this.isSolving) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons.setVisibility(8);
        } else {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons.setVisibility(0);
            List<ModelOption> list = this.multiModelOptions;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                list = null;
            }
            ModelOption modelOption = (ModelOption) CollectionsKt.getOrNull(list, this.selectedModelIndex);
            if (modelOption == null || (value = modelOption.getId()) == null) {
                value = MoreAIType.Solvely.getValue();
            }
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons.updateButtonVisibility(value);
        }
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).layoutSendAsk.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.c3
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV2.q1(this.a);
            }
        });
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void performReAnswer(int fromAnswerPosition, @NotNull String fromAnswerId, @NotNull List<String> selectedTags, @NotNull String userInput, @NotNull List<? extends Uri> imageUris, boolean isHaveSubmit) {
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
        Intrinsics.checkNotNullParameter(userInput, "userInput");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        Q0(fromAnswerPosition, fromAnswerId, selectedTags, userInput, imageUris, isHaveSubmit, false, MoreAIType.Solvely.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r1(ModelOption modelOption) {
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).tvCurrentModelName.setText(modelOption.getAiLabel());
        AnswerFeedbackButtonsView answerFeedbackButtonsView = ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons;
        Intrinsics.checkNotNullExpressionValue(answerFeedbackButtonsView, "answerFeedbackButtons");
        if (answerFeedbackButtonsView.getVisibility() == 0) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).answerFeedbackButtons.updateButtonVisibility(modelOption.getId());
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void resetPagerHeightForFragment(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s1(SolveyDetailViewModel.LanguageButtonState state) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        ViewLanguageSwitchButtonBinding viewLanguageSwitchButtonBinding = ((ActivitySolveyStreamDetailBinding) getMDatabind()).layoutLanguageSwitch;
        Intrinsics.checkNotNullExpressionValue(viewLanguageSwitchButtonBinding, "layoutLanguageSwitch");
        viewLanguageSwitchButtonBinding.getRoot().setVisibility(state.isVisible() ? 0 : 8);
        AppCompatTextView appCompatTextView = viewLanguageSwitchButtonBinding.tvLanguageText;
        String displayText = state.getDisplayText();
        if (displayText == null) {
            displayText = "";
        }
        appCompatTextView.setText(displayText);
        viewLanguageSwitchButtonBinding.getRoot().setAlpha(state.isEnabled() ? 1.0f : 0.3f);
        viewLanguageSwitchButtonBinding.getRoot().setEnabled(state.isEnabled());
        viewLanguageSwitchButtonBinding.getRoot().setClickable(state.isEnabled());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void scrollOuterToBottom() {
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solveScrollView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.o2
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV2.R0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void setFeedback(@NotNull String feedBack) {
        Intrinsics.checkNotNullParameter(feedBack, "feedBack");
        ((SolveyDetailViewModel) getMViewModel()).setFeedback(feedBack, ((SolveyDetailViewModel) getMViewModel()).getQuestionId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    @SuppressLint({"ClickableViewAccessibility"})
    public void setLayoutAnswerOcclusion(boolean visible) {
        if (!visible) {
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).blurOcclusion.setBlurEnabled(false);
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).layoutAnswerOcclusion.setVisibility(8);
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).solveScrollView.setOnTouchListener(null);
            ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.getEditTextView().setClickable(true);
            return;
        }
        if (isNeedShowAnswerOcclusion()) {
            n0();
            this.isAlreadyShowingAnswerOcclusion = true;
            e0().putBoolean("isShowAnswerOcclusion", true);
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void setPagerHeightWrap(final int position, @Nullable String modelType) {
        if (this.isMultiModelEnabled && modelType != null) {
            position = b0(modelType);
        }
        if (position >= 0) {
            getMBaseHandler().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.b3
                @Override // java.lang.Runnable
                public final void run() {
                    SolveyStreamDetailActivityV2.S0(this.a, position);
                }
            });
            return;
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "找不到对应的 position, modelType=" + modelType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void showBottomAsk() {
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).solvelyInputView.getEditTextView().setEnabled(true);
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).layoutSendAsk.setVisibility(0);
        p1();
        w1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(String answerId) {
        ((SolveyDetailViewModel) getMViewModel()).updateLanguageButtonState(answerId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0() {
        TextView textView = ((ActivitySolveyStreamDetailBinding) getMDatabind()).btnBack;
        Intrinsics.checkNotNullExpressionValue(textView, "btnBack");
        ViewExtKt.clickNoRepeat$default(textView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.i3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV2.v0(this.a, (View) obj);
            }
        }, 1, null);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$initClick$2
            {
                super(true);
            }

            public void handleOnBackPressed() {
                this.a.c1();
            }
        });
        z0();
        ShapeTextView shapeTextView = ((ActivitySolveyStreamDetailBinding) getMDatabind()).btnStartVip;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnStartVip");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.j3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV2.w0(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u1() {
        ((SolveyDetailViewModel) getMViewModel()).updateLanguageButtonEnabled(this.isSolving);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateLanguageSwitchButtonWithLanguage(@Nullable String solveLanguage) {
        ((SolveyDetailViewModel) getMViewModel()).updateLanguageButtonStateWithLanguage(solveLanguage);
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void updatePagerHeightForCurrentPage(final boolean isSave, final int position, @Nullable final String modelType) {
        getMBaseHandler().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.a3
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV2.v1(this.a, modelType, position, isSave);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1() {
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).layoutSendAsk.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.y2
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV2.x1(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0() {
        ((ActivitySolveyStreamDetailBinding) getMDatabind()).viewImage.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.h3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveyStreamDetailActivityV2.y0(this.a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(int selectedIndex) {
        int i;
        TabLayout tabLayout = ((ActivitySolveyStreamDetailBinding) getMDatabind()).multiModelTabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "multiModelTabLayout");
        ((SolveyDetailViewModel) getMViewModel()).getQuestionId();
        int tabCount = tabLayout.getTabCount();
        int i2 = 0;
        while (i2 < tabCount) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i2);
            if (i2 == selectedIndex) {
                i = 1;
            } else {
                i = (!this.isSolving || i2 == selectedIndex) ? 0 : 2;
            }
            z1(tabAt, i);
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0() {
        ViewLanguageSwitchButtonBinding viewLanguageSwitchButtonBinding = ((ActivitySolveyStreamDetailBinding) getMDatabind()).layoutLanguageSwitch;
        Intrinsics.checkNotNullExpressionValue(viewLanguageSwitchButtonBinding, "layoutLanguageSwitch");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV2$initLanguageSwitchButton$1(this, null), 3, (Object) null);
        viewLanguageSwitchButtonBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.q3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveyStreamDetailActivityV2.A0(this.a, view);
            }
        });
        ((SolveyDetailViewModel) getMViewModel()).initLanguageButtonState(d0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1(TabLayout.Tab tab, int tabType) {
        ShapeConstraintLayout customView;
        if (tab == null || (customView = tab.getCustomView()) == null) {
            return;
        }
        ShapeConstraintLayout shapeConstraintLayout = customView;
        ShapeConstraintLayout shapeConstraintLayoutFindViewById = customView.findViewById(R.id.layoutModelItem);
        if (tabType == 0) {
            shapeConstraintLayout.setAlpha(1.0f);
            shapeConstraintLayoutFindViewById.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(this, R.color.color_bg_ai_tab)).intoBackground();
        } else if (tabType == 1) {
            shapeConstraintLayout.setAlpha(1.0f);
            shapeConstraintLayoutFindViewById.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(this, R.color.color_bg_ai_tab_select)).intoBackground();
        } else {
            if (tabType != 2) {
                return;
            }
            shapeConstraintLayout.setAlpha(0.3f);
            shapeConstraintLayoutFindViewById.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(this, R.color.color_bg_ai_tab)).intoBackground();
        }
    }
}
