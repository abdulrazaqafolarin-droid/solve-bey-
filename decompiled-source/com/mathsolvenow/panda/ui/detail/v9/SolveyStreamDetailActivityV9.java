package com.mathsolvenow.panda.ui.detail.v9;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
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
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.flyjingfish.openimagelib.OpenImage;
import com.flyjingfish.openimagelib.beans.CloseParams;
import com.flyjingfish.openimagelib.enums.MediaType;
import com.flyjingfish.openimagelib.utils.ScreenUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.reflect.TypeToken;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.ad.ADShowRejectReason;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.SolveBackAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.service.VisualAnnotationAutoTriggerTracker;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.NotchModeUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.app.util.TeXViewPreloader;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.ProblemMsgCommand;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import com.mathsolvenow.panda.databinding.ViewLanguageSwitchButtonBinding;
import com.mathsolvenow.panda.databinding.ViewSolveModelSelectorEntryBinding;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.SolveDetailHelper;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2Kt;
import com.mathsolvenow.panda.ui.detail.v9.monitor.SolveRenderMonitoringCoordinator;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.FreeUserWatchAdDialog;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.view.AnswerFeedbackButtonsView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import eightbitlab.com.blurview.RenderEffectBlur;
import eightbitlab.com.blurview.RenderScriptBlur;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002´\u0002\u0018\u0000 ð\u00022\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002ð\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0015J!\u0010\u001a\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001a\u0010\u0015J\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0006J#\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&J1\u0010*\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00112\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0(¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b,\u0010\u001fJ\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u0010\u0006J\u001d\u00104\u001a\u00020\f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\f02H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\tJ\u000f\u00108\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u0010\u0006J\u000f\u00109\u001a\u00020\fH\u0016¢\u0006\u0004\b9\u0010\u0006J\u0017\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u0011H\u0016¢\u0006\u0004\b;\u0010\u001fJK\u0010D\u001a\u00020\f2\u0006\u0010=\u001a\u00020<2\u0006\u0010\u0016\u001a\u00020\u00112\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00110>2\u0006\u0010@\u001a\u00020\u00112\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0>2\u0006\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010EJ!\u0010H\u001a\u00020\f2\u0006\u0010F\u001a\u00020<2\b\u0010G\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bH\u0010IJ)\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u00020\u00072\u0006\u0010F\u001a\u00020<2\b\u0010G\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020<H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0007H\u0016¢\u0006\u0004\bO\u0010\tJ\u0017\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u00020\u0007H\u0017¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bS\u0010\u001fJ\u001d\u0010U\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\u0011¢\u0006\u0004\bU\u0010\u0015J\u0015\u0010V\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bV\u0010\u001fJ\u001d\u0010W\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\u0011¢\u0006\u0004\bW\u0010\u0015J\u0015\u0010X\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bX\u0010\u001fJ\u0019\u0010Y\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bY\u0010\u001fJ\u0015\u0010Z\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bZ\u0010\u001fJ\u0015\u0010[\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b[\u0010\u001fJ\u000f\u0010\\\u001a\u00020\fH\u0014¢\u0006\u0004\b\\\u0010\u0006J\r\u0010]\u001a\u00020\f¢\u0006\u0004\b]\u0010\u0006J\u000f\u0010^\u001a\u00020\u0007H\u0002¢\u0006\u0004\b^\u0010\tJ\u000f\u0010_\u001a\u00020\u0007H\u0002¢\u0006\u0004\b_\u0010\tJ\u000f\u0010`\u001a\u00020\fH\u0002¢\u0006\u0004\b`\u0010\u0006J\u000f\u0010a\u001a\u00020\fH\u0002¢\u0006\u0004\ba\u0010\u0006J\u000f\u0010b\u001a\u00020\fH\u0002¢\u0006\u0004\bb\u0010\u0006J\u0019\u0010d\u001a\u00020\f2\b\u0010c\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bd\u0010\u001fJ\u0017\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u00020\u0011H\u0002¢\u0006\u0004\bf\u0010\u001fJ\u001f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00110>2\b\u0010g\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bh\u0010iJ!\u0010l\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010>2\b\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0004\bl\u0010mJ\u001d\u0010o\u001a\u00020\f2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00110>H\u0002¢\u0006\u0004\bo\u0010pJ\u001f\u0010s\u001a\u00020\f2\u0006\u0010q\u001a\u00020<2\u0006\u0010r\u001a\u00020<H\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\f2\u0006\u0010u\u001a\u00020<H\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\fH\u0002¢\u0006\u0004\bx\u0010\u0006J\u001d\u0010|\u001a\u00020\f2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z0yH\u0002¢\u0006\u0004\b|\u0010pJ\u0018\u0010\u007f\u001a\u00020\f2\u0006\u0010~\u001a\u00020}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0006J\u001a\u0010\u0082\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020}H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0080\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\f2\u0007\u0010\u0083\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0084\u0001\u0010RJ\u0011\u0010\u0085\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0006J\u0019\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0086\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001a\u0010\u0089\u0001\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J,\u0010\u008d\u0001\u001a\u00020\u00072\u0006\u0010~\u001a\u00020}2\u0007\u0010\u008b\u0001\u001a\u00020\u00112\u0007\u0010\u008c\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J#\u0010\u0090\u0001\u001a\u00020\f2\u0007\u0010\u008f\u0001\u001a\u00020<2\u0006\u0010~\u001a\u00020}H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0011\u0010\u0092\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u0006J\u0011\u0010\u0093\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0093\u0001\u0010\u0006J\u001a\u0010\u0095\u0001\u001a\u00020\f2\u0007\u0010\u0094\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0095\u0001\u0010\u001fJ#\u0010\u0098\u0001\u001a\u00020\f2\u0007\u0010\u0096\u0001\u001a\u00020<2\u0007\u0010\u0097\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0098\u0001\u0010IJ\u0011\u0010\u0099\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u0006J#\u0010\u009a\u0001\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0015J\"\u0010\u009c\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00112\u0007\u0010\u009b\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u009c\u0001\u0010\u0015J\u0011\u0010\u009d\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u009d\u0001\u0010\u0006J\u001a\u0010\u009f\u0001\u001a\u00020\f2\u0007\u0010\u009e\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u009f\u0001\u0010\u001fJ\u0011\u0010 \u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b \u0001\u0010\u0006J\u0011\u0010¡\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b¡\u0001\u0010\u0006J\u0011\u0010¢\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b¢\u0001\u0010\u0006J\u001c\u0010¥\u0001\u001a\u00020\f2\b\u0010¤\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0011\u0010§\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b§\u0001\u0010\u0006J\u0011\u0010¨\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b¨\u0001\u0010\u0006J\u0011\u0010©\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b©\u0001\u0010\u0006J%\u0010ª\u0001\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0005\bª\u0001\u0010\u0015J\u0014\u0010«\u0001\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J#\u0010¯\u0001\u001a\u00020\f2\u0007\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010®\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¯\u0001\u0010\u0015J\u001b\u0010°\u0001\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0005\b°\u0001\u0010\u001fJ\u0011\u0010±\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b±\u0001\u0010\u0006J\u0011\u0010²\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b²\u0001\u0010\u0006J\u0015\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001d\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00012\u0006\u0010F\u001a\u00020<H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001b\u0010¹\u0001\u001a\u00020\f2\u0007\u0010¸\u0001\u001a\u00020zH\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0011\u0010»\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b»\u0001\u0010\u0006J\u0011\u0010¼\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b¼\u0001\u0010\u0006J\u001b\u0010½\u0001\u001a\u00020\f2\u0007\u0010¸\u0001\u001a\u00020zH\u0002¢\u0006\u0006\b½\u0001\u0010º\u0001J\u0011\u0010¾\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b¾\u0001\u0010\u0006J\u0011\u0010¿\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b¿\u0001\u0010\u0006J\u001a\u0010Á\u0001\u001a\u00020\f2\u0007\u0010À\u0001\u001a\u00020<H\u0002¢\u0006\u0005\bÁ\u0001\u0010wJ\u0011\u0010Â\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bÂ\u0001\u0010\u0006J\u0011\u0010Ã\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\bÃ\u0001\u0010\tJ\u001e\u0010Å\u0001\u001a\u00020\f2\u000b\b\u0002\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0005\bÅ\u0001\u0010\u001fJ\u001b\u0010Ç\u0001\u001a\u00020\u00112\u0007\u0010G\u001a\u00030Æ\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001b\u0010É\u0001\u001a\u00020\u00112\u0007\u0010G\u001a\u00030Æ\u0001H\u0002¢\u0006\u0006\bÉ\u0001\u0010È\u0001J\u001b\u0010Ê\u0001\u001a\u00020<2\u0007\u0010G\u001a\u00030Æ\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0011\u0010Ì\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bÌ\u0001\u0010\u0006J&\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020z0y2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z0>H\u0002¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J \u0010Ï\u0001\u001a\u00020\u00072\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z0>H\u0002¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J/\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020z0y2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z0>2\u0007\u0010Ñ\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u001f\u0010Ô\u0001\u001a\u00020\f2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z0yH\u0002¢\u0006\u0005\bÔ\u0001\u0010pJ\u001c\u0010Ö\u0001\u001a\u00020\f2\t\b\u0002\u0010Õ\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\bÖ\u0001\u0010RJ\u0011\u0010×\u0001\u001a\u00020\fH\u0003¢\u0006\u0005\b×\u0001\u0010\u0006J\u0011\u0010Ø\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bØ\u0001\u0010\u0006J\u001c\u0010Ú\u0001\u001a\u00020\f2\t\b\u0002\u0010Ù\u0001\u001a\u00020\u0007H\u0003¢\u0006\u0005\bÚ\u0001\u0010RJ\u0011\u0010Û\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bÛ\u0001\u0010\u0006J\u0011\u0010Ü\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bÜ\u0001\u0010\u0006J\u001b\u0010Ý\u0001\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0005\bÝ\u0001\u0010\u001fJ\u0011\u0010Þ\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bÞ\u0001\u0010\u0006J\u0011\u0010ß\u0001\u001a\u00020\fH\u0003¢\u0006\u0005\bß\u0001\u0010\u0006J \u0010á\u0001\u001a\u00020\f2\r\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020\f02H\u0002¢\u0006\u0005\bá\u0001\u00105J\u0011\u0010â\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bâ\u0001\u0010\u0006J\u0011\u0010ã\u0001\u001a\u00020<H\u0002¢\u0006\u0005\bã\u0001\u0010NJ\u0011\u0010ä\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bä\u0001\u0010\u0006J\u0011\u0010å\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bå\u0001\u0010\u0006J\u0011\u0010æ\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\bæ\u0001\u0010\u0006R!\u0010ì\u0001\u001a\u00030ç\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bè\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R!\u0010ñ\u0001\u001a\u00030í\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bî\u0001\u0010é\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R\u001b\u0010ô\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R!\u0010÷\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u001c\u0010û\u0001\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u001b\u0010ý\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ó\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u001f\u0010\u0082\u0002\u001a\b\u0012\u0004\u0012\u00020}0>8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0002\u0010ö\u0001R\u0019\u0010\u0085\u0002\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0019\u0010\u0087\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010ÿ\u0001R\u001b\u0010\u0089\u0002\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010ó\u0001R\u0019\u0010\u008b\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010ÿ\u0001R\u001c\u0010\u008f\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001b\u0010\u0092\u0002\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u001e\u0010\u0096\u0002\u001a\t\u0012\u0004\u0012\u00020\u00110\u0093\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0017\u0010\u0098\u0002\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0002\u0010ÿ\u0001R\u0019\u0010\u009a\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010ÿ\u0001R\u0019\u0010\u009c\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010ÿ\u0001R\u001c\u0010 \u0002\u001a\u0005\u0018\u00010\u009d\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R!\u0010¥\u0002\u001a\u00030¡\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¢\u0002\u0010é\u0001\u001a\u0006\b£\u0002\u0010¤\u0002R\u001f\u0010¨\u0002\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¦\u0002\u0010é\u0001\u001a\u0005\b§\u0002\u0010\tR\u0018\u0010¬\u0002\u001a\u00030©\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R\u001a\u0010®\u0002\u001a\u00030©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010«\u0002R\u001a\u0010°\u0002\u001a\u00030©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010«\u0002R\u001c\u0010³\u0002\u001a\u0005\u0018\u00010©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R\u0018\u0010·\u0002\u001a\u00030´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R\u001c\u0010»\u0002\u001a\u0005\u0018\u00010¸\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002R\u001f\u0010À\u0002\u001a\n\u0012\u0005\u0012\u00030½\u00020¼\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u001c\u0010Ä\u0002\u001a\u0005\u0018\u00010Á\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0002\u0010Ã\u0002R\"\u0010È\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010Å\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010Ç\u0002R\"\u0010Ê\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010Å\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0002\u0010Ç\u0002R\u0019\u0010Ì\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0002\u0010ÿ\u0001R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010Í\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010Ï\u0002R\u001c\u0010Ô\u0002\u001a\u0005\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010Ó\u0002R\u001c\u0010×\u0002\u001a\u0005\u0018\u00010Õ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010Ö\u0002R\u001a\u0010Ù\u0002\u001a\u00030Ø\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010Ë\u0002R\u001a\u0010Û\u0002\u001a\u00030Ø\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010Ë\u0002R\u0019\u0010Ý\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0002\u0010ÿ\u0001R\u0017\u0010ß\u0002\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010\u0084\u0002R\u0019\u0010á\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0002\u0010ÿ\u0001R\u001c\u0010ã\u0002\u001a\u0005\u0018\u00010Í\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0002\u0010Ï\u0002R\u0019\u0010å\u0002\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0002\u0010\u0084\u0002R\u0019\u0010ç\u0002\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0002\u0010\u0084\u0002R\u0019\u0010é\u0002\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0002\u0010\u0084\u0002R\u001c\u0010í\u0002\u001a\u0005\u0018\u00010ê\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0002\u0010ì\u0002R\u001c\u0010ï\u0002\u001a\u0005\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010Ó\u0002¨\u0006ñ\u0002"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivitySolveyStreamDetailV9Binding;", "Lcom/mathsolvenow/panda/ui/detail/SolveDetailHelper;", "<init>", "()V", "", "navigationBarContrastEnforced", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "", "answerId", "answerDisplayModel", "retryFirstSolve", "(Ljava/lang/String;Ljava/lang/String;)V", "fromAnswerId", "retryAnswer", "tabKey", "tabTitle", "onSectionTabClickFromH5", "collapseThinkingIfExpanded", "solveLanguage", "updateLanguageSwitchButtonWithLanguage", "onCompatRealPayloadDispatched", "(Ljava/lang/String;)V", "Lorg/json/JSONObject;", "payload", "onCompatH5Analytics", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "didCrash", "onCompatWebViewRenderProcessGone", "(Ljava/lang/String;Z)V", "status", "Lkotlin/Function1;", "onClick", "updateAnnotationEntry", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "hideAnnotationEntry", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "createObserver", "Lkotlin/Function0;", "listener", "addScrollBottomListener", "(Lkotlin/jvm/functions/Function0;)V", "scrollOuterToBottom", "isAutoScrollEnabled", "showBottomAsk", "disableBottomAsk", "feedBack", "setFeedback", "", "attemptNo", "", "selectedTags", "userInput", "Landroid/net/Uri;", "imageUris", "isHaveSubmit", "performReAnswer", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Z)V", "position", "modelType", "setPagerHeightWrap", "(ILjava/lang/String;)V", "isSave", "updatePagerHeightForCurrentPage", "(ZILjava/lang/String;)V", "getAttemptCount", "()I", "isNeedShowAnswerOcclusion", "visible", "setLayoutAnswerOcclusion", "(Z)V", "resetPagerHeightForFragment", "content", "appendThinkingContent", "onSolvingCompleteEvent", "updateThinkingContent", "showThinkingView", "hideThinkingView", "handleQuestionTypeEventInternal", "syncThinkingViewForAnswer", "onDestroy", "setPageShowFinalTime", "q1", "p1", "b2", "V0", "a1", "imagePath", "r0", "firstImagePath", "v1", "json", "C1", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "H1", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)Ljava/util/List;", "imagePaths", "s0", "(Ljava/util/List;)V", "current", "total", "x2", "(II)V", "startPosition", "B1", "(I)V", "j1", "", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;", "attemptDataList", "S1", "Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;", "modelOption", "s2", "(Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;)V", "E1", "w2", "isExpanded", "P1", "d2", "", "x0", "()Ljava/util/Set;", "A1", "(Ljava/lang/String;)Ljava/lang/String;", "purchaseFrom", "dismissReAnswerDialog", "G0", "(Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;Ljava/lang/String;Z)Z", "modelIndex", "n2", "(ILcom/mathsolvenow/panda/ui/detail/v9/ModelOption;)V", "J0", "g2", "selectedModelId", "H0", "command", "from", "r1", "y2", "p2", "modelId", "D1", "I0", "msg", "i2", "W0", "V1", "c1", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LanguageButtonState;", "state", "t2", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LanguageButtonState;)V", "E0", "O1", "p0", "w1", "v0", "()Ljava/lang/String;", "currentAnswerId", "newLanguageCode", "F0", "u2", "v2", "R0", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9;", "w0", "()Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9;", "u0", "(I)Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9;", "answerData", "e0", "(Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;)V", "k1", "m2", "G1", "n0", "h1", "navBottomPx", "g0", "recordLog", "l1", "renderProtocol", "f1", "Lcom/mathsolvenow/panda/data/model/bean/MoreAIType;", "B0", "(Lcom/mathsolvenow/panda/data/model/bean/MoreAIType;)Ljava/lang/String;", "z0", "A0", "(Lcom/mathsolvenow/panda/data/model/bean/MoreAIType;)I", "s1", "k2", "(Ljava/util/List;)Ljava/util/List;", "m1", "(Ljava/util/List;)Z", "isLegacySingleModelData", "h0", "(Ljava/util/List;Z)Ljava/util/List;", "Q1", "requestShow", "l2", "U1", "q2", "logEvent", "N0", "f0", "R1", "o2", "k0", "i0", "onReady", "I1", "o0", "q0", "x1", "z2", "e1", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "a", "Lkotlin/Lazy;", "D0", "()Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "solveViewModel", "Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "C0", "()Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator;", "renderMonitoringCoordinator", "c", "Ljava/lang/String;", "currentImagePath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "multiPhotoImagePaths", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "e", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "multiPhotoPageChangeCallback", "f", "currentDisplayAnswerId", "g", "Z", "layoutSendAskWasVisibleBeforeExpand", "h", "multiModelOptions", "i", "I", "selectedModelIndex", "j", "isVip", CampaignEx.JSON_KEY_AD_K, "currentSolvingModel", "l", "isSolving", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveModelSelectorPopup;", "m", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveModelSelectorPopup;", "modelSelectorPopup", "n", "Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;", "pendingModelAfterPaywall", "", "o", "Ljava/util/Set;", "loggedMultiModelResultAnswerIds", TtmlNode.TAG_P, "isUSOcclusion", CampaignEx.JSON_KEY_AD_Q, "isAlreadyShowingAnswerOcclusion", CampaignEx.JSON_KEY_AD_R, "pendingOcclusionRestore", "Landroid/view/View$OnLayoutChangeListener;", "s", "Landroid/view/View$OnLayoutChangeListener;", "occlusionAdjustListener", "Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", "t", "y0", "()Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", "mmkvGlobalPreferences", "u", "n1", "isMore3Question", "", "v", "J", "mPageCrateTime", "w", "backTime", "x", "foregroundTime", "y", "Ljava/lang/Long;", "mPageShowFinalTime", "com/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$appBackListener$1", "z", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$appBackListener$1;", "appBackListener", "Landroid/opengl/GLSurfaceView;", "A", "Landroid/opengl/GLSurfaceView;", "glSurfaceView", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "B", "Landroidx/activity/result/ActivityResultLauncher;", "vipBuyMoreLauncher", "Lcom/mathsolvenow/panda/ui/dialog/FreeUserWatchAdDialog;", "C", "Lcom/mathsolvenow/panda/ui/dialog/FreeUserWatchAdDialog;", "freeUserWatchAdDialog", "Landroidx/lifecycle/Observer;", "D", "Landroidx/lifecycle/Observer;", "vipBuyStatusObserver", "E", "hideReAnswerObserver", "F", "isCalculatingHeight", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "G", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "heightCalculationObserver", "Ljava/lang/Runnable;", "H", "Ljava/lang/Runnable;", "heightCalculationTimeoutRunnable", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswersPagerAdapterV9;", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswersPagerAdapterV9;", "answersAdapterV9", "", "touchStartX", "K", "touchStartY", "L", "isScrolling", "M", "SCROLL_THRESHOLD", "N", "autoScrollEnabled", "O", "currentHeightObserver", "P", "currentObservedPosition", "Q", "lastObservedHeight", "R", "systemBarBottom", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "S", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "appBarExpandWaitListener", "T", "appBarExpandWaitTimeout", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,3284:1\n774#2:3285\n865#2,2:3286\n1740#2,3:3288\n360#2,7:3292\n1563#2:3302\n1634#2,3:3303\n360#2,7:3306\n1761#2,3:3313\n360#2,7:3316\n360#2,7:3323\n1761#2,3:3330\n360#2,7:3333\n360#2,7:3340\n1563#2:3348\n1634#2,3:3349\n1869#2,2:3352\n1761#2,3:3354\n295#2,2:3359\n1#3:3291\n254#4:3299\n256#4,2:3300\n254#4:3347\n254#4:3357\n254#4:3358\n254#4:3361\n157#4,8:3362\n254#4:3370\n254#4:3371\n254#4:3372\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9\n*L\n674#1:3285\n674#1:3286,2\n693#1:3288,3\n835#1:3292,7\n988#1:3302\n988#1:3303,3\n1013#1:3306,7\n1017#1:3313,3\n1023#1:3316,7\n1045#1:3323,7\n1118#1:3330,3\n1207#1:3333,7\n1211#1:3340,7\n2145#1:3348\n2145#1:3349,3\n2318#1:3352,2\n2331#1:3354,3\n2793#1:3359,2\n881#1:3299\n902#1:3300,2\n2010#1:3347\n2448#1:3357\n2451#1:3358\n843#1:3361\n2091#1:3362,8\n2302#1:3370\n2901#1:3371\n2912#1:3372\n*E\n"})
public final class SolveyStreamDetailActivityV9 extends BaseActivity<SolveDetailV9ViewModel, ActivitySolveyStreamDetailV9Binding> implements SolveDetailHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int U = NumberExtKt.getDp(600);

    @NotNull
    public static final String V9_HEIGHT_TAG = "v9Height";

    @NotNull
    public static final String V9_TAG = "v9Tag";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @Nullable
    public GLSurfaceView glSurfaceView;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    public FreeUserWatchAdDialog freeUserWatchAdDialog;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @Nullable
    public Observer<Boolean> vipBuyStatusObserver;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @Nullable
    public Observer<Boolean> hideReAnswerObserver;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean isCalculatingHeight;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener heightCalculationObserver;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @Nullable
    public Runnable heightCalculationTimeoutRunnable;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @Nullable
    public AnswersPagerAdapterV9 answersAdapterV9;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public float touchStartX;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public float touchStartY;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean isScrolling;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener currentHeightObserver;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public int systemBarBottom;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @Nullable
    public AppBarLayout.OnOffsetChangedListener appBarExpandWaitListener;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @Nullable
    public Runnable appBarExpandWaitTimeout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public String currentImagePath;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public List<String> multiPhotoImagePaths;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public ViewPager2.OnPageChangeCallback multiPhotoPageChangeCallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public String currentDisplayAnswerId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean layoutSendAskWasVisibleBeforeExpand;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<ModelOption> multiModelOptions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int selectedModelIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String currentSolvingModel;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isSolving;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public SolveModelSelectorPopup modelSelectorPopup;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ModelOption pendingModelAfterPaywall;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean isAlreadyShowingAnswerOcclusion;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean pendingOcclusionRestore;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public View.OnLayoutChangeListener occlusionAdjustListener;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public long backTime;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public long foregroundTime;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Long mPageShowFinalTime;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy solveViewModel = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.b4
        public final Object invoke() {
            return SolveyStreamDetailActivityV9.j2();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy renderMonitoringCoordinator = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.p2
        public final Object invoke() {
            return SolveyStreamDetailActivityV9.F1(this.a);
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isVip = CacheUtil.INSTANCE.isPlusUser();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Set<String> loggedMultiModelResultAnswerIds = new LinkedHashSet();

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final boolean isUSOcclusion = App.INSTANCE.getQsViewModel().isUS();

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy mmkvGlobalPreferences = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.q2
        public final Object invoke() {
            return SolveyStreamDetailActivityV9.z1();
        }
    });

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy isMore3Question = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.r2
        public final Object invoke() {
            return Boolean.valueOf(SolveyStreamDetailActivityV9.o1(this.a));
        }
    });

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final long mPageCrateTime = System.currentTimeMillis();

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final SolveyStreamDetailActivityV9$appBackListener$1 appBackListener = new Utils.OnAppStatusChangedListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$appBackListener$1
        public void onBackground(Activity activity) {
            this.a.backTime = System.currentTimeMillis();
        }

        public void onForeground(Activity activity) {
            this.a.foregroundTime = System.currentTimeMillis();
        }
    };

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> vipBuyMoreLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.detail.v9.s2
        public final void onActivityResult(Object obj) {
            SolveyStreamDetailActivityV9.A2(this.a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final int SCROLL_THRESHOLD = NumberExtKt.getDp(10);

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean autoScrollEnabled = true;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public int currentObservedPosition = -1;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public int lastObservedHeight = -1;

    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$Companion;", "", "<init>", "()V", "V9_TAG", "", "V9_HEIGHT_TAG", "LOADING_HEIGHT_PX", "", "HEIGHT_CHANGE_THRESHOLD", "KEY_ANSWER_OCCLUSION_VISIBLE", "launch", "", "context", "Landroid/content/Context;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "imagePath", "fromScan", "", "isMultipleMode", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "launchFromHistory", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3284:1\n1#2:3285\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void launch(@NotNull Context context, @NotNull String questionId, @NotNull String answerId, @Nullable String imagePath, boolean fromScan, @Nullable Boolean isMultipleMode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            Intent intent = new Intent(context, (Class<?>) SolveyStreamDetailActivityV9.class);
            intent.setFlags(268435456);
            intent.putExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            intent.putExtra("answerId", answerId);
            if (imagePath != null) {
                intent.putExtra("imagePath", imagePath);
            }
            intent.putExtra("fromScan", fromScan);
            if (isMultipleMode != null) {
                TuplesKt.to(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
            }
            context.startActivity(intent);
        }

        public final void launchFromHistory(@NotNull Context context, @NotNull String questionId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intent intent = new Intent(context, (Class<?>) SolveyStreamDetailActivityV9.class);
            intent.setFlags(268435456);
            intent.putExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            intent.putExtra("from", "history");
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MoreAIType.values().length];
            try {
                iArr[MoreAIType.Solvely.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MoreAIType.MultiModel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MoreAIType.GPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MoreAIType.Google.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MoreAIType.Claude.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initView$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initView$2", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {442, 445, 465}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initView$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initView$2$2", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00422(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Continuation<? super C00422> continuation) {
                super(2, continuation);
                this.this$0 = solveyStreamDetailActivityV9;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00422(this.this$0, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                    return Unit.INSTANCE;
                }
                ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).layoutImage.setVisibility(8);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyStreamDetailActivityV9.this.new AnonymousClass2(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0060 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:10:0x001f, B:15:0x002a, B:24:0x005c, B:26:0x0060, B:28:0x0066, B:18:0x0031, B:20:0x004e), top: B:36:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0065  */
        /* JADX WARN: Code duplicated, block: B:30:0x0079 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9;
            SolvedProblem solvedProblem;
            String imagePath;
            MainCoroutineDispatcher main;
            SolveyStreamDetailActivityV9$initView$2$1$1 solveyStreamDetailActivityV9$initView$2$1$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SolveyRepository solveyRepository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
                    String questionId = ((SolveDetailV9ViewModel) SolveyStreamDetailActivityV9.this.getMViewModel()).getQuestionId();
                    if (questionId != null) {
                        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV10 = SolveyStreamDetailActivityV9.this;
                        this.L$0 = solveyStreamDetailActivityV10;
                        this.label = 1;
                        obj = solveyRepository.getByQuestionId(questionId, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        solveyStreamDetailActivityV9 = solveyStreamDetailActivityV10;
                        solvedProblem = (SolvedProblem) obj;
                        if (solvedProblem != null) {
                            imagePath = solvedProblem.getImagePath();
                        } else {
                            imagePath = null;
                        }
                        main = Dispatchers.getMain();
                        solveyStreamDetailActivityV9$initView$2$1$1 = new SolveyStreamDetailActivityV9$initView$2$1$1(solveyStreamDetailActivityV9, imagePath, solvedProblem, null);
                        this.L$0 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(main, solveyStreamDetailActivityV9$initView$2$1$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (i == 1) {
                    solveyStreamDetailActivityV9 = (SolveyStreamDetailActivityV9) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    solvedProblem = (SolvedProblem) obj;
                    if (solvedProblem != null) {
                        imagePath = solvedProblem.getImagePath();
                    } else {
                        imagePath = null;
                    }
                    main = Dispatchers.getMain();
                    solveyStreamDetailActivityV9$initView$2$1$1 = new SolveyStreamDetailActivityV9$initView$2$1$1(solveyStreamDetailActivityV9, imagePath, solvedProblem, null);
                    this.L$0 = null;
                    this.label = 2;
                    if (BuildersKt.withContext(main, solveyStreamDetailActivityV9$initView$2$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "加载图片失败: " + e.getMessage());
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                C00422 c00422 = new C00422(SolveyStreamDetailActivityV9.this, null);
                this.L$0 = null;
                this.label = 3;
                if (BuildersKt.withContext(main2, c00422, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$retryAnswer$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$retryAnswer$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {1281}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$retryAnswer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3284:1\n360#2,7:3285\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$retryAnswer$1\n*L\n1302#1:3285,7\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerDisplayModel;
        final /* synthetic */ String $fromAnswerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fromAnswerId = str;
            this.$answerDisplayModel = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyStreamDetailActivityV9.this.new AnonymousClass1(this.$fromAnswerId, this.$answerDisplayModel, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) throws JSONException, NoWhenBranchMatchedException {
            List<AnswerFragmentDataV9> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveDetailV9ViewModel solveDetailV9ViewModel = (SolveDetailV9ViewModel) SolveyStreamDetailActivityV9.this.getMViewModel();
                String str = this.$fromAnswerId;
                String str2 = this.$answerDisplayModel;
                this.label = 1;
                obj = solveDetailV9ViewModel.buildRetryAnswerRequest(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SolveDetailV9ViewModel.RetryAnswerResult retryAnswerResult = (SolveDetailV9ViewModel.RetryAnswerResult) obj;
            if (retryAnswerResult instanceof SolveDetailV9ViewModel.RetryAnswerResult.Success) {
                SolveDetailV9ViewModel.RetryAnswerResult.Success success = (SolveDetailV9ViewModel.RetryAnswerResult.Success) retryAnswerResult;
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Reanswer_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, success.getQuestionId()), TuplesKt.to("answerId", success.getAnswerId()), TuplesKt.to("answerPosition", Boxing.boxInt(success.getAttemptNo())), TuplesKt.to("fromAnswerId", success.getFromAnswerId()), TuplesKt.to("answerDisplayModel", success.getModelId())}));
                SolveyStreamDetailActivityV9.this.currentSolvingModel = success.getModelId();
                AnswersPagerAdapterV9 answersPagerAdapterV9 = SolveyStreamDetailActivityV9.this.answersAdapterV9;
                if (answersPagerAdapterV9 == null || (listEmptyList = answersPagerAdapterV9.getAllData()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                String str3 = this.$fromAnswerId;
                Iterator<AnswerFragmentDataV9> it = listEmptyList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getAnswerId(), str3)) {
                        break;
                    }
                    i2++;
                }
                if (i2 >= 0) {
                    ((ActivitySolveyStreamDetailV9Binding) SolveyStreamDetailActivityV9.this.getMDatabind()).answersPager.setCurrentItem(i2, true);
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "重试答案，复用现有Fragment: answerId=" + this.$fromAnswerId + ", position=" + i2);
                }
                SolveyStreamDetailActivityV9.this.E1();
                LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boxing.boxBoolean(false));
                String imagePath = success.getImagePath();
                if (imagePath == null) {
                    imagePath = SolveyStreamDetailActivityV9.this.currentImagePath;
                }
                AppResolveDetailViewModelV3 solveVMV3 = App.INSTANCE.getSolveVMV3();
                SolvedProblem problem = success.getProblem();
                solveVMV3.streamReSolveV9Data(imagePath, problem != null ? problem.getQuestionText() : null, success.getRequestBean(), success.getFromAnswerId());
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "重试答案，调用重解接口: answerId=" + this.$fromAnswerId + ", fromAnswerId=" + success.getFromAnswerId() + ", answerDisplayModel=" + this.$answerDisplayModel);
            } else {
                if (!(retryAnswerResult instanceof SolveDetailV9ViewModel.RetryAnswerResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "重试答案失败: " + ((SolveDetailV9ViewModel.RetryAnswerResult.Error) retryAnswerResult).getMessage());
                SolveyStreamDetailActivityV9.this.E1();
                SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = SolveyStreamDetailActivityV9.this;
                String string = StringUtils.getString(R.string.please_wait_the_answer);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                solveyStreamDetailActivityV9.i2(string);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$retryFirstSolve$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$retryFirstSolve$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {1255}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerDisplayModel;
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answerId = str;
            this.$answerDisplayModel = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyStreamDetailActivityV9.this.new AnonymousClass1(this.$answerId, this.$answerDisplayModel, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveDetailV9ViewModel solveDetailV9ViewModel = (SolveDetailV9ViewModel) SolveyStreamDetailActivityV9.this.getMViewModel();
                String str = this.$answerId;
                String str2 = this.$answerDisplayModel;
                this.label = 1;
                obj = solveDetailV9ViewModel.buildRetryFirstSolveRequest(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SolveDetailV9ViewModel.RetryFirstSolveResult retryFirstSolveResult = (SolveDetailV9ViewModel.RetryFirstSolveResult) obj;
            if (retryFirstSolveResult instanceof SolveDetailV9ViewModel.RetryFirstSolveResult.Success) {
                SolveDetailV9ViewModel.RetryFirstSolveResult.Success success = (SolveDetailV9ViewModel.RetryFirstSolveResult.Success) retryFirstSolveResult;
                String imagePath = success.getImagePath();
                if (imagePath == null) {
                    imagePath = SolveyStreamDetailActivityV9.this.currentImagePath;
                }
                App.INSTANCE.getSolveVMV3().streamSolveV9Data(imagePath, success.getQuestionText(), success.getRequestBean());
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "首解重试: questionId=" + ((SolveDetailV9ViewModel) SolveyStreamDetailActivityV9.this.getMViewModel()).getQuestionId() + ", answerId=" + this.$answerId + ", answerDisplayModel=" + this.$answerDisplayModel);
            } else {
                if (!(retryFirstSolveResult instanceof SolveDetailV9ViewModel.RetryFirstSolveResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "首解重试失败: " + ((SolveDetailV9ViewModel.RetryFirstSolveResult.Error) retryFirstSolveResult).getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$syncThinkingViewForAnswer$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$syncThinkingViewForAnswer$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {2845, 2847}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        int label;
        final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$syncThinkingViewForAnswer$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$syncThinkingViewForAnswer$1$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $answerId;
            final /* synthetic */ AnswerAttemptEntity $attempt;
            int label;
            final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00431(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, AnswerAttemptEntity answerAttemptEntity, Continuation<? super C00431> continuation) {
                super(2, continuation);
                this.this$0 = solveyStreamDetailActivityV9;
                this.$answerId = str;
                this.$attempt = answerAttemptEntity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00431(this.this$0, this.$answerId, this.$attempt, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                    return Unit.INSTANCE;
                }
                if (!Intrinsics.areEqual(this.$answerId, this.this$0.currentDisplayAnswerId)) {
                    return Unit.INSTANCE;
                }
                AnswerAttemptEntity answerAttemptEntity = this.$attempt;
                if (answerAttemptEntity == null) {
                    this.this$0.hideThinkingView(this.$answerId);
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "syncThinkingViewForAnswer: 答案不存在，隐藏: answerId=" + this.$answerId);
                } else if (answerAttemptEntity.getStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
                    String thinking = this.$attempt.getThinking();
                    if (thinking == null || thinking.length() == 0) {
                        this.this$0.hideThinkingView(this.$answerId);
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "syncThinkingViewForAnswer: 历史记录无thinking，隐藏: answerId=" + this.$answerId);
                    } else {
                        this.this$0.updateThinkingContent(this.$answerId, this.$attempt.getThinking());
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "syncThinkingViewForAnswer: 显示历史记录: answerId=" + this.$answerId + ", contentLength=" + this.$attempt.getThinking().length());
                    }
                } else {
                    this.this$0.hideThinkingView(this.$answerId);
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "syncThinkingViewForAnswer: 其他状态，隐藏: answerId=" + this.$answerId + ", status=" + this.$attempt.getStatus());
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answerId = str;
            this.this$0 = solveyStreamDetailActivityV9;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$answerId, this.this$0, continuation);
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
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            String str = this.$answerId;
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C00431 c00431 = new C00431(this.this$0, this.$answerId, (AnswerAttemptEntity) obj, null);
            this.label = 2;
            if (BuildersKt.withContext(main, c00431, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void A2(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "<unused var>");
        boolean zIsPlusUser = CacheUtil.INSTANCE.isPlusUser();
        solveyStreamDetailActivityV9.setLayoutAnswerOcclusion(false);
        if (zIsPlusUser) {
            return;
        }
        solveyStreamDetailActivityV9.b2();
    }

    private final void E0() {
        String strV0 = v0();
        if (strV0 == null || strV0.length() == 0) {
            return;
        }
        O1();
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV9$handleLanguageButtonClick$1(this, strV0, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(String currentAnswerId, String newLanguageCode) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new SolveyStreamDetailActivityV9$handleLanguageSwitch$1(this, currentAnswerId, newLanguageCode, null), 2, (Object) null);
    }

    public static final SolveRenderMonitoringCoordinator F1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        return (SolveRenderMonitoringCoordinator) new ViewModelProvider(solveyStreamDetailActivityV9).get(SolveRenderMonitoringCoordinator.class);
    }

    private final void H0(String selectedModelId) {
        List<ModelOption> list = this.multiModelOptions;
        Object obj = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((ModelOption) obj2).getId(), selectedModelId)) {
                obj = obj2;
                break;
            }
        }
        ModelOption modelOption = (ModelOption) obj;
        if (modelOption == null) {
            return;
        }
        G0(modelOption, VipBuyMoreAIActivity.FROM_ANSWER_DIALOG_SWITCH_MODEL, true);
    }

    private final void I0() {
        E1();
        SolveModelSelectorPopup solveModelSelectorPopup = this.modelSelectorPopup;
        if (solveModelSelectorPopup != null) {
            solveModelSelectorPopup.updateVipState((this.isVip || q1()) ? false : true, Intrinsics.areEqual(AppKt.getQsViewModel().getIsTrialPeriod(), Boolean.TRUE));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void J0() {
        AnswerFeedbackButtonsView answerFeedbackButtonsView = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answerFeedbackButtons;
        answerFeedbackButtonsView.setOnReAnswerClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.a3
            public final Object invoke() {
                return SolveyStreamDetailActivityV9.K0(this.a);
            }
        });
        answerFeedbackButtonsView.setOnMoreDetailedClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.b3
            public final Object invoke() {
                return SolveyStreamDetailActivityV9.L0(this.a);
            }
        });
        answerFeedbackButtonsView.setOnMoreConciseClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.c3
            public final Object invoke() {
                return SolveyStreamDetailActivityV9.M0(this.a);
            }
        });
    }

    public static final void J1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, AppBarLayout appBarLayout) {
        AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = solveyStreamDetailActivityV9.appBarExpandWaitListener;
        if (onOffsetChangedListener != null) {
            appBarLayout.removeOnOffsetChangedListener(onOffsetChangedListener);
        }
        solveyStreamDetailActivityV9.appBarExpandWaitListener = null;
        Runnable runnable = solveyStreamDetailActivityV9.appBarExpandWaitTimeout;
        if (runnable != null) {
            solveyStreamDetailActivityV9.getMBaseHandler().removeCallbacks(runnable);
        }
        solveyStreamDetailActivityV9.appBarExpandWaitTimeout = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit K0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String questionId = ((SolveDetailV9ViewModel) solveyStreamDetailActivityV9.getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.Answer_Feedback_Reanswer_Clicked, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("isTryModel", Boolean.valueOf(solveyStreamDetailActivityV9.q1()))}));
        String questionId2 = ((SolveDetailV9ViewModel) solveyStreamDetailActivityV9.getMViewModel()).getQuestionId();
        firebaseLogger.logEvent(FirebaseEvent.Solution_TryAgain_Click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId2 != null ? questionId2 : "")));
        solveyStreamDetailActivityV9.g2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void K1(Ref.BooleanRef booleanRef, final SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, AppBarLayout appBarLayout, final Function0<Unit> function0) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        J1(solveyStreamDetailActivityV9, appBarLayout);
        if (solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed()) {
            return;
        }
        ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).thinkingView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.q3
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV9.L1(this.a, function0);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit L0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String questionId = ((SolveDetailV9ViewModel) solveyStreamDetailActivityV9.getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.Answer_Feedback_Moredetailed_Clicked, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId)));
        solveyStreamDetailActivityV9.r1(ProblemMsgCommand.MoreDetailed.getValue(), VipBuyMoreAIActivity.FROM_ANSWER_MORE_DETAIL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void L1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Function0 function0) {
        if (solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed()) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit M0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String questionId = ((SolveDetailV9ViewModel) solveyStreamDetailActivityV9.getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.Answer_Feedback_Moreconcise_Clicked, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId)));
        solveyStreamDetailActivityV9.r1(ProblemMsgCommand.MoreConcise.getValue(), VipBuyMoreAIActivity.FROM_ANSWER_SIMPLIFY);
        return Unit.INSTANCE;
    }

    public static final void M1(Ref.BooleanRef booleanRef, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, AppBarLayout appBarLayout, Function0 function0, AppBarLayout appBarLayout2, int i) {
        if (i == 0) {
            K1(booleanRef, solveyStreamDetailActivityV9, appBarLayout, function0);
        }
    }

    public static final void N1(Ref.BooleanRef booleanRef, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, AppBarLayout appBarLayout, Function0 function0) {
        LogUtils.INSTANCE.debugInfo(V9_TAG, "等待 AppBar 滚到顶超时，强制测量 Thinking 高度");
        K1(booleanRef, solveyStreamDetailActivityV9, appBarLayout, function0);
    }

    public static /* synthetic */ void O0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        solveyStreamDetailActivityV9.N0(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void O1() {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).appBarLayout.setExpanded(true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P0(final SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, final boolean z, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutAnswerOcclusion.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.j3
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV9.Q0(this.a, z);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Q0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, boolean z) {
        solveyStreamDetailActivityV9.f0();
        if (((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutAnswerOcclusion.getVisibility() == 0) {
            View.OnLayoutChangeListener onLayoutChangeListener = solveyStreamDetailActivityV9.occlusionAdjustListener;
            if (onLayoutChangeListener != null) {
                ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutTop.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            solveyStreamDetailActivityV9.occlusionAdjustListener = null;
            return;
        }
        ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutAnswerOcclusion.setVisibility(0);
        solveyStreamDetailActivityV9.R1();
        ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solvelyInputView.getEditTextView().setClickable(false);
        if (z) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Page_Show);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Q1(List<AnswerFragmentDataV9> attemptDataList) {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).multiModelContainer.setVisibility(0);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).navModelSelectorEntry.navModelSelectorEntryRoot.setVisibility(0);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.setUserInputEnabled(false);
        S1(attemptDataList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R0() {
        KeyboardUtils.registerSoftInputChangedListener(getWindow(), new KeyboardUtils.OnSoftInputChangedListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.w2
            public final void onSoftInputChanged(int i) {
                SolveyStreamDetailActivityV9.S0(this.a, i);
            }
        });
        KeyboardUtils.fixAndroidBug5497(getWindow());
        KeyboardUtils.fixSoftInputLeaks(getWindow());
        final String questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.setQuestionId(questionId);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.setLocked(!p1());
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.setOnSendClick(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.x2
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV9.T0(questionId, this, (String) obj);
            }
        });
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.setOnLockedClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.y2
            public final Object invoke() {
                return SolveyStreamDetailActivityV9.U0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R1() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        try {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).blurOcclusion.setupWith(viewGroup, Build.VERSION.SDK_INT >= 31 ? new RenderEffectBlur() : new RenderScriptBlur(this)).setFrameClearDrawable(viewGroup.getBackground()).setBlurRadius(16.0f).setBlurAutoUpdate(false).setBlurEnabled(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void S0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, int i) {
        if (i > 0) {
            ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solvelyInputView.setVoicePanelHeight(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T0(String str, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str2) {
        Intrinsics.checkNotNullParameter(str2, MimeTypes.BASE_TYPE_TEXT);
        if (str2.length() > 0) {
            ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
            thirdPartyModelUsageTracker.recordFollowupUsage(str, thirdPartyModelUsageTracker.getFOLLOWUP_PURCHASE_CONFIG());
            AnswerAttemptFragmentV9 answerAttemptFragmentV9U0 = solveyStreamDetailActivityV9.u0(((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).answersPager.getCurrentItem());
            if (answerAttemptFragmentV9U0 != null) {
                answerAttemptFragmentV9U0.toAskForMsg(str2);
            }
            ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solvelyInputView.clearText();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void T1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        ShapeFrameLayout shapeFrameLayout = ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutImage;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "layoutImage");
        if (shapeFrameLayout.getVisibility() == 0) {
            LogUtils.INSTANCE.debugInfo(V9_TAG, "图片存在，等待图片加载完成后计算高度");
        } else {
            solveyStreamDetailActivityV9.k0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit U0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) solveyStreamDetailActivityV9, VipBuyMoreAIActivity.FROM_ANSWER_ASK, true, false, 8, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void V1() {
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
            solveBackAdHelper.showAd(this, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.z2
                public final Object invoke(Object obj) {
                    return SolveyStreamDetailActivityV9.W1(mapMutableMapOf, longRef, (String) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.k3
                public final Object invoke(Object obj) {
                    return SolveyStreamDetailActivityV9.X1(mapMutableMapOf, longRef, this, (String) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.v3
                public final Object invoke(Object obj) {
                    return SolveyStreamDetailActivityV9.Y1(mapMutableMapOf, (String) obj);
                }
            }, new Function2() { // from class: com.mathsolvenow.panda.ui.detail.v9.w3
                public final Object invoke(Object obj, Object obj2) {
                    return SolveyStreamDetailActivityV9.Z1(mapMutableMapOf, this, (String) obj, (String) obj2);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.x3
                public final Object invoke() {
                    return SolveyStreamDetailActivityV9.a2(mapMutableMapOf, this);
                }
            }));
        }
    }

    public static final Unit W1(Map map, Ref.LongRef longRef, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Success, map);
        longRef.element = System.currentTimeMillis();
        SolveBackAdHelper.INSTANCE.recordAdShown();
        return Unit.INSTANCE;
    }

    public static final Unit X0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        solveyStreamDetailActivityV9.V1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit X1(Map map, Ref.LongRef longRef, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Closed, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis() - longRef.element));
        linkedHashMap.put(FirebaseEvent.PARAMS_AD_ID, str);
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_show_to_close_time, linkedHashMap);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "解题返回 onAdClosed 广告关闭");
        solveyStreamDetailActivityV9.finish();
        SolveBackAdHelper.INSTANCE.loadAds();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Y0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String questionId = ((SolveDetailV9ViewModel) solveyStreamDetailActivityV9.getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.Solution_SwitchModes_Click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId)));
        solveyStreamDetailActivityV9.d2();
        return Unit.INSTANCE;
    }

    public static final Unit Y1(Map map, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Clicked, map);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Z0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        VipBuyMoreAIActivity.INSTANCE.start(solveyStreamDetailActivityV9.vipBuyMoreLauncher, (Context) solveyStreamDetailActivityV9, VipBuyMoreAIActivity.FROM_ANSWER_BLUR, true);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Page_Click);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Z1(Map map, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "adUid");
        map.put("errorMsg", str);
        map.put(FirebaseEvent.PARAMS_AD_ID, str2);
        map.put(FirebaseEvent.PARAMS_Error_Msg, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Fail, map);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "解题返回 onAdFailedToShow 广告异常");
        solveyStreamDetailActivityV9.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit a2(Map map, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        map.put(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue());
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Reject, map);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "解题返回 onAdFailedOfReject 广告被拒绝");
        solveyStreamDetailActivityV9.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, View view) {
        String str = solveyStreamDetailActivityV9.currentImagePath;
        if (str != null) {
            List listListOf = CollectionsKt.listOf(str);
            CloseParams closeParams = new CloseParams();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ScreenUtils.dp2px(solveyStreamDetailActivityV9, 24.0f), (int) ScreenUtils.dp2px(solveyStreamDetailActivityV9, 24.0f));
            layoutParams.gravity = 8388659;
            layoutParams.setMarginStart((int) ScreenUtils.dp2px(solveyStreamDetailActivityV9, 14.0f));
            int notchHeight = NotchModeUtil.INSTANCE.getNotchHeight(solveyStreamDetailActivityV9);
            if (notchHeight == 0) {
                notchHeight = (int) ScreenUtils.dp2px(solveyStreamDetailActivityV9, 32.0f);
            }
            layoutParams.topMargin = notchHeight;
            closeParams.setCloseLayoutParams(layoutParams);
            OpenImage.with(solveyStreamDetailActivityV9).setNoneClickView().setShowClose(closeParams).setSrcImageViewScaleType(ImageView.ScaleType.CENTER_CROP, true).setImageUrlList(listListOf, MediaType.IMAGE).setClickPosition(0).show();
        }
    }

    private final void b2() {
        FreeUserWatchAdDialog freeUserWatchAdDialogNewInstance$default = FreeUserWatchAdDialog.Companion.newInstance$default(FreeUserWatchAdDialog.INSTANCE, null, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.n3
            public final Object invoke() {
                return SolveyStreamDetailActivityV9.c2();
            }
        }, 1, null);
        this.freeUserWatchAdDialog = freeUserWatchAdDialogNewInstance$default;
        if (freeUserWatchAdDialogNewInstance$default != null) {
            freeUserWatchAdDialogNewInstance$default.show(getSupportFragmentManager(), "freeUserDialog");
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Continue_Pop);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c1() {
        ViewLanguageSwitchButtonBinding viewLanguageSwitchButtonBinding = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutLanguageSwitch;
        Intrinsics.checkNotNullExpressionValue(viewLanguageSwitchButtonBinding, "layoutLanguageSwitch");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV9$initLanguageSwitchButton$1(this, null), 3, (Object) null);
        viewLanguageSwitchButtonBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.u3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveyStreamDetailActivityV9.d1(this.a, view);
            }
        });
        ((SolveDetailV9ViewModel) getMViewModel()).initLanguageButtonState(v0());
    }

    public static final Unit c2() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Lock_Continue_Click);
        return Unit.INSTANCE;
    }

    public static final void d1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, View view) {
        solveyStreamDetailActivityV9.E0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e1() {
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
                gLSurfaceView.setRenderer(new SolveyStreamDetailActivityV9$initMaxWebHeight$1$1(this, i));
                this.glSurfaceView = gLSurfaceView;
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solveRootView.addView(gLSurfaceView, 1, 1);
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

    public static final Unit e2(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, ModelOption modelOption) {
        SolveModelSelectorPopup solveModelSelectorPopup;
        Intrinsics.checkNotNullParameter(modelOption, "modelOption");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Switch_Model_Solve_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("state", solveyStreamDetailActivityV9.isVip ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed), TuplesKt.to("modelName", modelOption.getId()), TuplesKt.to("isTryModel", Boolean.valueOf(solveyStreamDetailActivityV9.q1()))}));
        if (solveyStreamDetailActivityV9.G0(modelOption, VipBuyMoreAIActivity.FROM_ANSWER_SWITCH_MODEL, false) && (solveModelSelectorPopup = solveyStreamDetailActivityV9.modelSelectorPopup) != null) {
            solveModelSelectorPopup.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final Unit f2(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        solveyStreamDetailActivityV9.P1(false);
        solveyStreamDetailActivityV9.modelSelectorPopup = null;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void g1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = RenderProtocol.LEGACY_V4;
        }
        solveyStreamDetailActivityV9.f1(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g2() {
        String value;
        boolean z;
        List<ModelOption> list = this.multiModelOptions;
        List<ModelOption> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        ModelOption modelOption = (ModelOption) CollectionsKt.getOrNull(list, this.selectedModelIndex);
        if (modelOption == null || (value = modelOption.getId()) == null) {
            value = MoreAIType.Solvely.getValue();
        }
        String str = value;
        ReAnswerDialog.Companion companion = ReAnswerDialog.INSTANCE;
        String questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        String str2 = questionId;
        List<ModelOption> list3 = this.multiModelOptions;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
        } else {
            list2 = list3;
        }
        List<ModelOption> list4 = list2;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = list4.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((ModelOption) it.next()).getId(), MoreAIType.MultiModel.getValue())) {
                    z = true;
                }
            }
            z = false;
        }
        ReAnswerDialog.Companion.newInstance$default(companion, str, str2, z, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.t3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV9.h2(this.a, (String) obj);
            }
        }, null, 16, null).show(getSupportFragmentManager(), "ReAnswerDialog");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void h1() {
        try {
            ViewCompat.setOnApplyWindowInsetsListener(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.d3
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return SolveyStreamDetailActivityV9.i1(this.a, view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot);
            NotchModeUtil.INSTANCE.adapterNotchMode(this, CollectionsKt.listOf(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).btnBack), Integer.valueOf(NumberExtKt.getDp(44)));
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(V9_TAG, "initStatusBar 失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit h2(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str) {
        Intrinsics.checkNotNullParameter(str, "selectedModelId");
        solveyStreamDetailActivityV9.H0(str);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String questionId = ((SolveDetailV9ViewModel) solveyStreamDetailActivityV9.getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.Solution_TryAgain_Mode_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("modelName", str)}));
        String questionId2 = ((SolveDetailV9ViewModel) solveyStreamDetailActivityV9.getMViewModel()).getQuestionId();
        firebaseLogger.logEvent(FirebaseEvent.Answer_Feedback_Reanswer_ChooseModel, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId2 != null ? questionId2 : ""), TuplesKt.to("model", str), TuplesKt.to("isTryModel", Boolean.valueOf(solveyStreamDetailActivityV9.q1()))}));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void hideAnnotationEntry$default(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        solveyStreamDetailActivityV9.hideAnnotationEntry(str);
    }

    public static /* synthetic */ void hideThinkingView$default(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        solveyStreamDetailActivityV9.hideThinkingView(str);
    }

    public static final WindowInsetsCompat i1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
        int i2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        solveyStreamDetailActivityV9.systemBarBottom = i;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(i, i2));
        solveyStreamDetailActivityV9.g0(i);
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void i2(String msg) {
        ToastUtils toastUtils = new ToastUtils();
        toastUtils.setGravity(17, -1, -1);
        if (AppearanceManager.INSTANCE.isDarkMode(this)) {
            toastUtils.setMode("light");
        } else {
            toastUtils.setMode("dark");
        }
        toastUtils.show(msg, new Object[0]);
    }

    public static final Unit j0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        solveyStreamDetailActivityV9.x1();
        return Unit.INSTANCE;
    }

    public static final AppResolveDetailViewModelV3 j2() {
        return App.INSTANCE.getSolveVMV3();
    }

    private final List<AnswerFragmentDataV9> k2(List<AnswerFragmentDataV9> attemptDataList) {
        Object next;
        ArrayList arrayList = new ArrayList();
        List<ModelOption> list = this.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        for (ModelOption modelOption : list) {
            Iterator<T> it = attemptDataList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(A1(((AnswerFragmentDataV9) next).getAnswerDisplayModel()), modelOption.getId()));
            AnswerFragmentDataV9 answerFragmentDataV9 = (AnswerFragmentDataV9) next;
            if (answerFragmentDataV9 != null) {
                arrayList.add(answerFragmentDataV9);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        int height = ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solveRootView.getHeight();
        ShapeFrameLayout shapeFrameLayout = ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutImage;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "layoutImage");
        int height2 = shapeFrameLayout.getVisibility() == 0 ? ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutImage.getHeight() : 0;
        if (height <= 0 || height != intRef.element) {
            intRef2.element = 0;
            intRef.element = height;
            return;
        }
        boolean z = true;
        intRef2.element++;
        ShapeFrameLayout shapeFrameLayout2 = ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutImage;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout2, "layoutImage");
        if (shapeFrameLayout2.getVisibility() == 0 && height2 <= 0) {
            z = false;
        }
        if (intRef2.element < i || !z || solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed()) {
            return;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = solveyStreamDetailActivityV9.heightCalculationObserver;
        if (onGlobalLayoutListener != null) {
            ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solveRootView.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        Runnable runnable = solveyStreamDetailActivityV9.heightCalculationTimeoutRunnable;
        if (runnable != null) {
            solveyStreamDetailActivityV9.getMBaseHandler().removeCallbacks(runnable);
        }
        solveyStreamDetailActivityV9.heightCalculationObserver = null;
        solveyStreamDetailActivityV9.heightCalculationTimeoutRunnable = null;
        solveyStreamDetailActivityV9.isCalculatingHeight = false;
        solveyStreamDetailActivityV9.i0();
        LogUtils.INSTANCE.debugInfo(V9_TAG, "布局稳定，计算ThinkingView最大高度: rootHeight=" + height + ", imageHeight=" + height2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean l1() {
        return ((SolveDetailV9ViewModel) getMViewModel()).getFromScan();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        if (!solveyStreamDetailActivityV9.isCalculatingHeight || solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed()) {
            return;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = solveyStreamDetailActivityV9.heightCalculationObserver;
        if (onGlobalLayoutListener != null && ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solveRootView.isAttachedToWindow()) {
            ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solveRootView.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        solveyStreamDetailActivityV9.heightCalculationObserver = null;
        solveyStreamDetailActivityV9.isCalculatingHeight = false;
        if (!solveyStreamDetailActivityV9.isFinishing() && !solveyStreamDetailActivityV9.isDestroyed()) {
            solveyStreamDetailActivityV9.i0();
        }
        LogUtils.INSTANCE.debugInfo(V9_TAG, "布局稳定超时，强制计算ThinkingView最大高度");
    }

    private final boolean n1() {
        return ((Boolean) this.isMore3Question.getValue()).booleanValue();
    }

    public static final boolean o1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        return CacheUtil.INSTANCE.getGlobalUniqueQuestionCount() >= 3 && !solveyStreamDetailActivityV9.y0().getBoolean("isShowAnswerOcclusion", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean p1() {
        ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
        String questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        return !thirdPartyModelUsageTracker.shouldLockFollowup(questionId);
    }

    private final void p2(String fromAnswerId, String answerDisplayModel) {
        List<AnswerFragmentDataV9> allData;
        int i;
        int i2;
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        if (answersPagerAdapterV9 == null || (allData = answersPagerAdapterV9.getAllData()) == null) {
            return;
        }
        Iterator<AnswerFragmentDataV9> it = allData.iterator();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else {
                if (Intrinsics.areEqual(A1(it.next().getAnswerDisplayModel()), answerDisplayModel)) {
                    i = i4;
                    break;
                }
                i4++;
            }
        }
        if (i < 0) {
            if (fromAnswerId == null) {
                fromAnswerId = "";
            }
            D1(fromAnswerId, answerDisplayModel);
            return;
        }
        AnswerFragmentDataV9 answerFragmentDataV9 = allData.get(i);
        List<ModelOption> list = this.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        Iterator<ModelOption> it2 = list.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next().getId(), answerDisplayModel)) {
                i2 = i3;
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV9$triggerModelRequest$1(this, answerFragmentDataV9, i, i2, answerDisplayModel, fromAnswerId, null), 3, (Object) null);
            }
            i3++;
        }
        i2 = -1;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV9$triggerModelRequest$1(this, answerFragmentDataV9, i, i2, answerDisplayModel, fromAnswerId, null), 3, (Object) null);
    }

    private final boolean q1() {
        return CacheUtil.INSTANCE.isPlusUser();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q2() {
        String value;
        if (this.isSolving) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answerFeedbackButtons.setVisibility(8);
        } else {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answerFeedbackButtons.setVisibility(0);
            List<ModelOption> list = this.multiModelOptions;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                list = null;
            }
            ModelOption modelOption = (ModelOption) CollectionsKt.getOrNull(list, this.selectedModelIndex);
            if (modelOption == null || (value = modelOption.getId()) == null) {
                value = MoreAIType.Solvely.getValue();
            }
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answerFeedbackButtons.updateButtonVisibility(value);
        }
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSendAsk.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.v2
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV9.r2(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r1(int command, String from) {
        List<AnswerFragmentDataV9> listEmptyList;
        String questionId;
        if (!p1()) {
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) this, from, true, false, 8, (Object) null);
            return;
        }
        int currentItem = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.getCurrentItem();
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        if (answersPagerAdapterV9 == null || (listEmptyList = answersPagerAdapterV9.getAllData()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        AnswerFragmentDataV9 answerFragmentDataV9 = (AnswerFragmentDataV9) CollectionsKt.getOrNull(listEmptyList, currentItem);
        if (answerFragmentDataV9 == null || (questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId()) == null) {
            return;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1(questionId, answerFragmentDataV9.getAnswerId(), answerFragmentDataV9.getAttemptNo(), command, this, null), 2, (Object) null);
    }

    public static final void r2(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        solveyStreamDetailActivityV9.y2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void recordLog() {
        ((SolveDetailV9ViewModel) getMViewModel()).recordLog();
    }

    public static final Unit t0(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, int i) {
        solveyStreamDetailActivityV9.B1(i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, boolean z) {
        ModelOption modelOption;
        SolveModelSelectorPopup solveModelSelectorPopup;
        if (solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed()) {
            return;
        }
        solveyStreamDetailActivityV9.isVip = z;
        solveyStreamDetailActivityV9.I0();
        SolveModelSelectorPopup solveModelSelectorPopup2 = solveyStreamDetailActivityV9.modelSelectorPopup;
        if (solveModelSelectorPopup2 != null) {
            solveModelSelectorPopup2.updateVipState((solveyStreamDetailActivityV9.isVip || solveyStreamDetailActivityV9.q1()) ? false : true, Intrinsics.areEqual(AppKt.getQsViewModel().getIsTrialPeriod(), Boolean.TRUE));
        }
        solveyStreamDetailActivityV9.setLayoutAnswerOcclusion(!z);
        FreeUserWatchAdDialog freeUserWatchAdDialog = solveyStreamDetailActivityV9.freeUserWatchAdDialog;
        if (freeUserWatchAdDialog != null) {
            freeUserWatchAdDialog.dismissAllowingStateLoss();
        }
        if (!z || (modelOption = solveyStreamDetailActivityV9.pendingModelAfterPaywall) == null) {
            return;
        }
        solveyStreamDetailActivityV9.pendingModelAfterPaywall = null;
        if (!solveyStreamDetailActivityV9.G0(modelOption, VipBuyMoreAIActivity.FROM_ANSWER_SWITCH_MODEL, false) || (solveModelSelectorPopup = solveyStreamDetailActivityV9.modelSelectorPopup) == null) {
            return;
        }
        solveModelSelectorPopup.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, boolean z) {
        if (solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed()) {
            return;
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(V9_TAG, "收到 HIDE_RE_ANSWER 事件：visible=" + z);
        solveyStreamDetailActivityV9.isSolving = z ^ true;
        List<ModelOption> list = null;
        if (z) {
            solveyStreamDetailActivityV9.currentSolvingModel = null;
        } else if (solveyStreamDetailActivityV9.currentSolvingModel == null) {
            int i = solveyStreamDetailActivityV9.selectedModelIndex;
            List<ModelOption> list2 = solveyStreamDetailActivityV9.multiModelOptions;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                list2 = null;
            }
            if (i < list2.size()) {
                List<ModelOption> list3 = solveyStreamDetailActivityV9.multiModelOptions;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                } else {
                    list = list3;
                }
                String id = list.get(solveyStreamDetailActivityV9.selectedModelIndex).getId();
                solveyStreamDetailActivityV9.currentSolvingModel = id;
                logUtils.debugInfo(V9_TAG, "解析开始，设置currentSolvingModel: " + id);
            }
        }
        solveyStreamDetailActivityV9.E1();
        solveyStreamDetailActivityV9.v2();
        ShapeConstraintLayout shapeConstraintLayout = ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).layoutSendAsk;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout, "layoutSendAsk");
        if (shapeConstraintLayout.getVisibility() == 0) {
            solveyStreamDetailActivityV9.q2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u2(String answerId) {
        ((SolveDetailV9ViewModel) getMViewModel()).updateLanguageButtonState(answerId);
    }

    public static /* synthetic */ void updateLanguageSwitchButtonWithLanguage$default(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        solveyStreamDetailActivityV9.updateLanguageSwitchButtonWithLanguage(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String v0() {
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        List<AnswerFragmentDataV9> allData = answersPagerAdapterV9 != null ? answersPagerAdapterV9.getAllData() : null;
        int currentItem = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.getCurrentItem();
        if (allData != null && currentItem >= 0 && currentItem < allData.size()) {
            return allData.get(currentItem).getAnswerId();
        }
        String str = this.currentDisplayAnswerId;
        return str == null ? ((SolveDetailV9ViewModel) getMViewModel()).getAnswerId() : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void v2() {
        ((SolveDetailV9ViewModel) getMViewModel()).updateLanguageButtonEnabled(this.isSolving);
    }

    private final MMKVGlobalPreferences y0() {
        return (MMKVGlobalPreferences) this.mmkvGlobalPreferences.getValue();
    }

    public static final void y1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        solveyStreamDetailActivityV9.i0();
    }

    public static final MMKVGlobalPreferences z1() {
        return (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, SolveyStreamDetailActivityV2Kt.MM_KV_SOLVE_ID);
    }

    private final void z2() {
        long j;
        if (l1()) {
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
            D0().uploadStayTime(j3, j);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int A0(MoreAIType modelType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[modelType.ordinal()];
        if (i == 1) {
            return R.mipmap.ic_more_ai_solve_get;
        }
        if (i == 2) {
            return R.mipmap.ic_solve_model_multi_model;
        }
        if (i == 3) {
            return R.mipmap.ic_gpt_white;
        }
        if (i == 4) {
            return R.mipmap.ic_google;
        }
        if (i == 5) {
            return R.mipmap.ic_claude;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String A1(String answerDisplayModel) {
        return SolveAIModelConfig.INSTANCE.normalizeModelId(answerDisplayModel);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final String B0(MoreAIType modelType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[modelType.ordinal()];
        if (i == 1) {
            String string = ContextCompat.getString(this, R.string.fast);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i == 2) {
            String string2 = ContextCompat.getString(this, R.string.mode_name_2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i == 3) {
            String string3 = ContextCompat.getString(this, R.string.gpt_5_pro);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i == 4) {
            String string4 = ContextCompat.getString(this, R.string.gemini_pro);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        String string5 = ContextCompat.getString(this, R.string.claude_max);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B1(int startPosition) {
        List<String> list = this.multiPhotoImagePaths;
        if (list == null) {
            return;
        }
        CloseParams closeParams = new CloseParams();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ScreenUtils.dp2px(this, 24.0f), (int) ScreenUtils.dp2px(this, 24.0f));
        layoutParams.gravity = 8388659;
        layoutParams.setMarginStart((int) ScreenUtils.dp2px(this, 14.0f));
        int notchHeight = NotchModeUtil.INSTANCE.getNotchHeight(this);
        if (notchHeight == 0) {
            notchHeight = (int) ScreenUtils.dp2px(this, 32.0f);
        }
        layoutParams.topMargin = notchHeight;
        closeParams.setCloseLayoutParams(layoutParams);
        OpenImage.with(this).setNoneClickView().setShowClose(closeParams).setSrcImageViewScaleType(ImageView.ScaleType.CENTER_CROP, true).setImageUrlList(list, MediaType.IMAGE).setClickPosition(startPosition).show();
    }

    public final SolveRenderMonitoringCoordinator C0() {
        return (SolveRenderMonitoringCoordinator) this.renderMonitoringCoordinator.getValue();
    }

    public final List<String> C1(String json) {
        if (json == null || json.length() == 0) {
            return CollectionsKt.emptyList();
        }
        try {
            List list = (List) GsonUtils.fromJson(json, new TypeToken<List<? extends String>>() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$parseMultiPhotoUrls$1
            }.getType());
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final AppResolveDetailViewModelV3 D0() {
        return (AppResolveDetailViewModelV3) this.solveViewModel.getValue();
    }

    public final void D1(String fromAnswerId, String modelId) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1(this, fromAnswerId, modelId, null), 3, (Object) null);
    }

    public final void E1() {
        List<ModelOption> list = this.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        ModelOption modelOption = (ModelOption) CollectionsKt.getOrNull(list, this.selectedModelIndex);
        if (modelOption != null) {
            s2(modelOption);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean G0(ModelOption modelOption, String purchaseFrom, boolean dismissReAnswerDialog) {
        int i;
        List<AnswerFragmentDataV9> listEmptyList;
        boolean z;
        String answerId;
        List<ModelOption> list = this.multiModelOptions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        }
        Iterator<ModelOption> it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getId(), modelOption.getId())) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            return false;
        }
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        if (answersPagerAdapterV9 == null || (listEmptyList = answersPagerAdapterV9.getAllData()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<AnswerFragmentDataV9> list2 = listEmptyList;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (Intrinsics.areEqual(A1(((AnswerFragmentDataV9) it2.next()).getAnswerDisplayModel()), modelOption.getId())) {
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
        String str = "";
        if (this.isSolving) {
            String str2 = this.currentSolvingModel;
            if (str2 == null) {
                str2 = "";
            }
            if (Intrinsics.areEqual(A1(str2), modelOption.getId())) {
                LogUtils.INSTANCE.debugInfo(V9_TAG, "切换到正在解析的模型: " + modelOption.getId());
                Iterator<AnswerFragmentDataV9> it3 = listEmptyList.iterator();
                int i4 = 0;
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(A1(it3.next().getAnswerDisplayModel()), modelOption.getId())) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                if (i >= 0) {
                    ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.setCurrentItem(i, true);
                    n2(i3, modelOption);
                    if (dismissReAnswerDialog && reAnswerDialog != null) {
                        reAnswerDialog.dismiss();
                    }
                    return true;
                }
            }
            LogUtils.INSTANCE.debugInfo(V9_TAG, "解析中，禁止切换到其他模型: " + modelOption.getId());
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            String questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
            firebaseLogger.logEvent(FirebaseEvent.Solution_WaitForAnswer_Toast_Show, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId != null ? questionId : ""), TuplesKt.to("modelName", modelOption.getId())}));
            String string = ContextCompat.getString(this, R.string.please_wait_the_answer);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2(string);
            E1();
            return false;
        }
        if (!this.isVip && !Intrinsics.areEqual(modelOption.getId(), MoreAIType.Solvely.getValue()) && !q1()) {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(V9_TAG, "第三方模型被锁定，处理模型切换: " + modelOption.getId());
            if (!z) {
                logUtils.debugInfo(V9_TAG, "非VIP用户点击无历史记录的模型，跳转购买页: " + modelOption.getId());
                this.pendingModelAfterPaywall = modelOption;
                VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) this, purchaseFrom, true, false, 8, (Object) null);
                E1();
                return false;
            }
            Iterator<AnswerFragmentDataV9> it4 = listEmptyList.iterator();
            while (it4.hasNext()) {
                if (Intrinsics.areEqual(A1(it4.next().getAnswerDisplayModel()), modelOption.getId())) {
                    i = i2;
                    break;
                }
                i2++;
            }
            if (i >= 0) {
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.setCurrentItem(i, true);
                n2(i3, modelOption);
                if (dismissReAnswerDialog && reAnswerDialog != null) {
                    reAnswerDialog.dismiss();
                }
                return true;
            }
        }
        AnswerFragmentDataV9 answerFragmentDataV9 = (AnswerFragmentDataV9) CollectionsKt.getOrNull(listEmptyList, ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.getCurrentItem());
        if (answerFragmentDataV9 != null && (answerId = answerFragmentDataV9.getAnswerId()) != null) {
            str = answerId;
        }
        n2(i3, modelOption);
        p2(str, modelOption.getId());
        if (dismissReAnswerDialog && reAnswerDialog != null) {
            reAnswerDialog.dismiss();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    public final void G1(AnswerFragmentDataV9 answerData) {
        if (MoreAIType.INSTANCE.isMultiModel(answerData.getAnswerDisplayModel()) && this.loggedMultiModelResultAnswerIds.add(answerData.getAnswerId())) {
            String fromAnswerId = answerData.getFromAnswerId();
            if (fromAnswerId == null) {
                fromAnswerId = answerData.getAnswerId();
            } else {
                if (StringsKt.isBlank(fromAnswerId)) {
                    fromAnswerId = null;
                }
                if (fromAnswerId == null) {
                    fromAnswerId = answerData.getAnswerId();
                }
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.multimodel_result_show, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, fromAnswerId), TuplesKt.to("question_id", answerData.getQuestionId()), TuplesKt.to("answer_id", answerData.getAnswerId()), TuplesKt.to("sessionId", fromAnswerId), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, answerData.getQuestionId()), TuplesKt.to("answerId", answerData.getAnswerId()), TuplesKt.to("answerPosition", Integer.valueOf(answerData.getAttemptNo()))}));
        }
    }

    public final List<String> H1(SolvedProblem problem) {
        String imagePath;
        if (problem == null) {
            return null;
        }
        Integer multiPhotoCount = problem.getMultiPhotoCount();
        int iIntValue = multiPhotoCount != null ? multiPhotoCount.intValue() : 1;
        if (iIntValue <= 1 || (imagePath = problem.getImagePath()) == null) {
            return null;
        }
        int i = iIntValue - 1;
        List<String> listC1 = C1(problem.getMultiPhotoLocalPaths());
        if (listC1.size() == i) {
            List<String> list = listC1;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (new File((String) it.next()).exists());
            }
            List<String> listMutableListOf = CollectionsKt.mutableListOf(new String[]{imagePath});
            listMutableListOf.addAll(listC1);
            return listMutableListOf;
        }
        List<String> listC2 = C1(problem.getMultiPhotoImageUrls());
        if (listC2.isEmpty()) {
            return null;
        }
        List<String> listMutableListOf2 = CollectionsKt.mutableListOf(new String[]{imagePath});
        listMutableListOf2.addAll(listC2);
        return listMutableListOf2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I1(final Function0<Unit> onReady) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        final AppBarLayout appBarLayout = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).appBarLayout;
        Intrinsics.checkNotNullExpressionValue(appBarLayout, "appBarLayout");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        J1(this, appBarLayout);
        if (q0() == 0 && appBarLayout.getHeight() > 0) {
            K1(booleanRef, this, appBarLayout, onReady);
            return;
        }
        AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = new AppBarLayout.OnOffsetChangedListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.e3
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                SolveyStreamDetailActivityV9.M1(booleanRef, this, appBarLayout, onReady, appBarLayout2, i);
            }
        };
        this.appBarExpandWaitListener = onOffsetChangedListener;
        appBarLayout.addOnOffsetChangedListener(onOffsetChangedListener);
        appBarLayout.setExpanded(true, true);
        this.appBarExpandWaitTimeout = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.f3
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV9.N1(booleanRef, this, appBarLayout, onReady);
            }
        };
        Handler mBaseHandler = getMBaseHandler();
        Runnable runnable = this.appBarExpandWaitTimeout;
        Intrinsics.checkNotNull(runnable);
        mBaseHandler.postDelayed(runnable, 450L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void N0(final boolean logEvent) {
        View.OnLayoutChangeListener onLayoutChangeListener = this.occlusionAdjustListener;
        if (onLayoutChangeListener != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.o2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                SolveyStreamDetailActivityV9.P0(this.a, logEvent, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.addOnLayoutChangeListener(onLayoutChangeListener2);
        this.occlusionAdjustListener = onLayoutChangeListener2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P1(boolean isExpanded) {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).navModelSelectorEntry.ivNavModelArrow.setImageResource(isExpanded ? R.mipmap.ic_solve_model_arrow_up : R.mipmap.ic_solve_model_arrow_down);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void S1(List<AnswerFragmentDataV9> attemptDataList) {
        int iIntValue;
        String answerDisplayModel;
        AnswerFragmentDataV9 answerFragmentDataV9 = (AnswerFragmentDataV9) CollectionsKt.firstOrNull(attemptDataList);
        if (answerFragmentDataV9 == null || (answerDisplayModel = answerFragmentDataV9.getAnswerDisplayModel()) == null) {
            iIntValue = 0;
        } else {
            List<ModelOption> list = this.multiModelOptions;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                list = null;
            }
            Iterator<ModelOption> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().getId(), answerDisplayModel)) {
                    break;
                } else {
                    i++;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        }
        this.selectedModelIndex = iIntValue;
        E1();
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).multiModelContainer.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.y3
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV9.T1(this.a);
            }
        });
        String questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
        if (questionId == null) {
            questionId = "";
        }
        this.answersAdapterV9 = new AnswersPagerAdapterV9(this, questionId, attemptDataList);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.setAdapter((RecyclerView.Adapter) null);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.setAdapter(this.answersAdapterV9);
        if (!attemptDataList.isEmpty()) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.setCurrentItem(0, false);
            String answerId = attemptDataList.get(0).getAnswerId();
            this.currentDisplayAnswerId = answerId;
            o2(answerId);
            G1(attemptDataList.get(0));
            e0(attemptDataList.get(0));
        }
        k1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void U1() {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setOnScrollEnabledChangeListener(new SolveyStreamDetailActivityV9$setupThinkingViewListeners$1(this));
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setOnExpandStateChangeListener(new SolveyStreamDetailActivityV9$setupThinkingViewListeners$2(this));
    }

    public final void V0() {
        a1();
        j1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0() {
        AppCompatImageView appCompatImageView = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).btnBack;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "btnBack");
        ViewExtKt.clickNoRepeat$default(appCompatImageView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.g3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV9.X0(this.a, (View) obj);
            }
        }, 1, null);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initClickListeners$2
            {
                super(true);
            }

            public void handleOnBackPressed() {
                this.a.V1();
            }
        });
        c1();
        ShapeConstraintLayout shapeConstraintLayout = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).navModelSelectorEntry.navModelSelectorEntryRoot;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout, "navModelSelectorEntryRoot");
        ViewExtKt.clickNoRepeat$default(shapeConstraintLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.h3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV9.Y0(this.a, (View) obj);
            }
        }, 1, null);
        ShapeTextView shapeTextView = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).btnStartVip;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnStartVip");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.i3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV9.Z0(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1() {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).viewImage.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.l3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveyStreamDetailActivityV9.b1(this.a, view);
            }
        });
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void addScrollBottomListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void appendThinkingContent(@NotNull String answerId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(content, "content");
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (!Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            LogUtils.INSTANCE.debugInfo(V9_TAG, "忽略非当前答案的Thinking事件: answerId=" + answerId + ", current=" + this.currentDisplayAnswerId);
            return;
        }
        o2(answerId);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.appendContent(content);
        LogUtils.INSTANCE.debugInfo(V9_TAG, "追加Thinking内容: answerId=" + answerId + ", contentLength=" + content.length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void collapseThinkingIfExpanded() {
        if (((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.isExpanded()) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.onUserCollapseRequest();
            LogUtils.INSTANCE.debugInfo(V9_TAG, "collapseThinkingIfExpanded: 已收起 ThinkingView");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d2() {
        String value;
        List<ModelOption> list;
        if (this.multiModelOptions == null) {
            return;
        }
        SolveModelSelectorPopup solveModelSelectorPopup = this.modelSelectorPopup;
        if (solveModelSelectorPopup != null && solveModelSelectorPopup.isShowing()) {
            SolveModelSelectorPopup solveModelSelectorPopup2 = this.modelSelectorPopup;
            if (solveModelSelectorPopup2 != null) {
                solveModelSelectorPopup2.dismiss();
                return;
            }
            return;
        }
        SolveModelSelectorPopup solveModelSelectorPopup3 = this.modelSelectorPopup;
        if (solveModelSelectorPopup3 != null) {
            solveModelSelectorPopup3.dismiss();
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Switch_Model_Solve_Show, MapsKt.mapOf(new Pair[]{TuplesKt.to("state", this.isVip ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed), TuplesKt.to("isTryModel", Boolean.valueOf(q1()))}));
        List<ModelOption> list2 = this.multiModelOptions;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list2 = null;
        }
        ModelOption modelOption = (ModelOption) CollectionsKt.getOrNull(list2, this.selectedModelIndex);
        if (modelOption == null || (value = modelOption.getId()) == null) {
            value = MoreAIType.Solvely.getValue();
        }
        String str = value;
        List<ModelOption> list3 = this.multiModelOptions;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
            list = null;
        } else {
            list = list3;
        }
        this.modelSelectorPopup = new SolveModelSelectorPopup(this, list, str, x0(), this.isSolving, this.currentSolvingModel, (this.isVip || q1()) ? false : true, Intrinsics.areEqual(AppKt.getQsViewModel().getIsTrialPeriod(), Boolean.TRUE), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.r3
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV9.e2(this.a, (ModelOption) obj);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.s3
            public final Object invoke() {
                return SolveyStreamDetailActivityV9.f2(this.a);
            }
        });
        P1(true);
        SolveModelSelectorPopup solveModelSelectorPopup4 = this.modelSelectorPopup;
        if (solveModelSelectorPopup4 != null) {
            ShapeConstraintLayout shapeConstraintLayout = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).navModelSelectorEntry.navModelSelectorEntryRoot;
            Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout, "navModelSelectorEntryRoot");
            solveModelSelectorPopup4.showPoPTo(shapeConstraintLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void disableBottomAsk() {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.getEditTextView().setEnabled(false);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answerFeedbackButtons.setVisibility(8);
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
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.handleOutsideTouch(ev);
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

    public final void e0(AnswerFragmentDataV9 answerData) {
        AnswerAttemptFragmentV9 answerAttemptFragmentV9W0;
        if (!C0().activateSession(answerData.getQuestionId(), answerData.getAnswerId(), Integer.valueOf(answerData.getStatus()), answerData.getRenderProtocol(), answerData.getAnswerDisplayModel(), App.INSTANCE.getSolveVMV3().getIsMultipleMode()) || (answerAttemptFragmentV9W0 = w0()) == null) {
            return;
        }
        answerAttemptFragmentV9W0.reportCurrentRenderStateForMonitoring();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        int[] iArr = new int[2];
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).multiModelContainer.getLocationInWindow(iArr2);
        int i = iArr2[1] - iArr[1];
        ConstraintLayout.LayoutParams layoutParams = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutAnswerOcclusion.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? layoutParams : null;
        if (layoutParams2 == null || ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin == i) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i;
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutAnswerOcclusion.setLayoutParams(layoutParams2);
    }

    public final void f1(String renderProtocol) {
        SolveAIModelConfig solveAIModelConfig = SolveAIModelConfig.INSTANCE;
        List<MoreAIType> listAvailableModelTypes = solveAIModelConfig.availableModelTypes(solveAIModelConfig.shouldEnableMultiModelForRenderProtocol(renderProtocol));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAvailableModelTypes, 10));
        for (MoreAIType moreAIType : listAvailableModelTypes) {
            arrayList.add(new ModelOption(moreAIType.getValue(), B0(moreAIType), z0(moreAIType), A0(moreAIType), SolveAIModelConfig.INSTANCE.isProModel(moreAIType.getValue())));
        }
        this.multiModelOptions = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(int navBottomPx) {
        int color = ContextCompat.getColor(this, 2131099818);
        int color2 = ContextCompat.getColor(this, 2131099823);
        if (navBottomPx <= 0) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot.setBackgroundColor(color);
            return;
        }
        LayerDrawable layerDrawable = new LayerDrawable(new ColorDrawable[]{new ColorDrawable(color), new ColorDrawable(color2)});
        layerDrawable.setLayerGravity(1, 80);
        layerDrawable.setLayerHeight(1, navBottomPx);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot.setBackground(layerDrawable);
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public int getAttemptCount() {
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        if (answersPagerAdapterV9 != null) {
            return answersPagerAdapterV9.getItemCount();
        }
        return 0;
    }

    public final List<AnswerFragmentDataV9> h0(List<AnswerFragmentDataV9> attemptDataList, boolean isLegacySingleModelData) {
        List<AnswerFragmentDataV9> listMutableListOf;
        List<AnswerFragmentDataV9> listMutableListOf2;
        if (isLegacySingleModelData) {
            AnswerFragmentDataV9 answerFragmentDataV9 = (AnswerFragmentDataV9) CollectionsKt.firstOrNull(attemptDataList);
            return (answerFragmentDataV9 == null || (listMutableListOf2 = CollectionsKt.mutableListOf(new AnswerFragmentDataV9[]{answerFragmentDataV9})) == null) ? new ArrayList() : listMutableListOf2;
        }
        List<AnswerFragmentDataV9> listK2 = k2(attemptDataList);
        if (!listK2.isEmpty()) {
            return listK2;
        }
        AnswerFragmentDataV9 answerFragmentDataV10 = (AnswerFragmentDataV9) CollectionsKt.firstOrNull(attemptDataList);
        return (answerFragmentDataV10 == null || (listMutableListOf = CollectionsKt.mutableListOf(new AnswerFragmentDataV9[]{answerFragmentDataV10})) == null) ? new ArrayList() : listMutableListOf;
    }

    public final void handleQuestionTypeEventInternal(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        setLayoutAnswerOcclusion(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideAnnotationEntry(@Nullable String answerId) {
        if (answerId == null || Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).annotationEntryView.setVisibility(8);
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).annotationEntryView.setEntryClickListener(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideThinkingView(@Nullable String answerId) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (answerId == null || Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.clearContent();
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setVisibility(8);
            return;
        }
        LogUtils.INSTANCE.debugInfo(V9_TAG, "忽略非当前答案的hideThinkingView: answerId=" + answerId + ", current=" + this.currentDisplayAnswerId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void i0() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        I1(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.t2
            public final Object invoke() {
                return SolveyStreamDetailActivityV9.j0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        String questionId;
        addLoadingObserve(D0());
        String stringExtra = getIntent().getStringExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        String stringExtra2 = getIntent().getStringExtra("answerId");
        String stringExtra3 = getIntent().getStringExtra("imagePath");
        boolean booleanExtra = getIntent().getBooleanExtra("fromScan", false);
        Boolean boolValueOf = getIntent().hasExtra("isMultipleMode") ? Boolean.valueOf(getIntent().getBooleanExtra("isMultipleMode", false)) : null;
        boolean zAreEqual = Intrinsics.areEqual(getIntent().getStringExtra("from"), "history");
        ((SolveDetailV9ViewModel) getMViewModel()).initArgs(stringExtra, stringExtra2, stringExtra3, booleanExtra, zAreEqual);
        D0().setFromScan(booleanExtra);
        if (boolValueOf != null) {
            D0().setIsMultipleMode(boolValueOf.booleanValue());
        }
        LogUtils.INSTANCE.debugInfo(V9_TAG, "初始化: questionId=" + ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId() + ", answerId=" + ((SolveDetailV9ViewModel) getMViewModel()).getAnswerId() + ", imagePath=" + stringExtra3 + ", fromScan=" + booleanExtra + ", isMultipleMode=" + boolValueOf);
        String questionId2 = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
        if (questionId2 == null || questionId2.length() == 0) {
            finish();
            return;
        }
        V0();
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setVisibility(8);
        String imagePath = ((SolveDetailV9ViewModel) getMViewModel()).getImagePath();
        if (!TextUtils.isEmpty(imagePath)) {
            this.currentImagePath = imagePath;
            Intrinsics.checkNotNull(imagePath);
            v1(imagePath);
        } else if (!zAreEqual || (questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId()) == null || questionId.length() == 0) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage.setVisibility(8);
        } else {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass2(null), 2, (Object) null);
        }
        g1(this, null, 1, null);
        W0();
        R0();
        h1();
        U1();
        J0();
        recordLog();
        AppUtils.registerAppStatusChangedListener(this.appBackListener);
        s1();
        String answerId = ((SolveDetailV9ViewModel) getMViewModel()).getAnswerId();
        if (answerId != null) {
            this.currentDisplayAnswerId = answerId;
        }
        ((SolveDetailV9ViewModel) getMViewModel()).updateUnreadStatus();
        ((SolveDetailV9ViewModel) getMViewModel()).synchronizeQuestionStatus();
        e1();
        if (savedInstanceState == null || !savedInstanceState.getBoolean("key_answer_occlusion_visible", false)) {
            return;
        }
        this.isAlreadyShowingAnswerOcclusion = true;
        this.pendingOcclusionRestore = true;
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    /* JADX INFO: renamed from: isAutoScrollEnabled, reason: from getter */
    public boolean getAutoScrollEnabled() {
        return this.autoScrollEnabled;
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public boolean isNeedShowAnswerOcclusion() {
        return !this.isVip && this.isUSOcclusion && !this.isAlreadyShowingAnswerOcclusion && n1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        if (this.isCalculatingHeight) {
            return;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.heightCalculationObserver;
        if (onGlobalLayoutListener != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solveRootView.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        this.isCalculatingHeight = true;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final int i = 2;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.z3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SolveyStreamDetailActivityV9.l0(this.a, intRef, intRef2, i);
            }
        };
        this.heightCalculationObserver = onGlobalLayoutListener2;
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solveRootView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener2);
        Runnable runnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.a4
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV9.m0(this.a);
            }
        };
        this.heightCalculationTimeoutRunnable = runnable;
        getMBaseHandler().postDelayed(runnable, 2000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k1() {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initViewPagerPageChangeCallback$1
            public void onPageSelected(int position) {
                List<AnswerFragmentDataV9> allData;
                super.onPageSelected(position);
                AnswersPagerAdapterV9 answersPagerAdapterV9 = this.a.answersAdapterV9;
                if (answersPagerAdapterV9 == null || (allData = answersPagerAdapterV9.getAllData()) == null || position < 0 || position >= allData.size()) {
                    return;
                }
                String answerId = allData.get(position).getAnswerId();
                AnswerFragmentDataV9 answerFragmentDataV9 = allData.get(position);
                this.a.G1(answerFragmentDataV9);
                this.a.currentDisplayAnswerId = answerId;
                this.a.e0(answerFragmentDataV9);
                this.a.o2(answerId);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_HEIGHT_TAG, "onPageSelected: position=" + position + ", answerId=" + answerId);
                this.a.u2(answerId);
                this.a.syncThinkingViewForAnswer(answerId);
                this.a.m2();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l2(boolean requestShow) {
        if (!((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.isExpanded()) {
            if (requestShow || this.layoutSendAskWasVisibleBeforeExpand) {
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSendAsk.setVisibility(0);
                this.layoutSendAskWasVisibleBeforeExpand = false;
                q2();
                y2();
                return;
            }
            return;
        }
        ShapeConstraintLayout shapeConstraintLayout = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSendAsk;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout, "layoutSendAsk");
        if (shapeConstraintLayout.getVisibility() == 0 || requestShow) {
            this.layoutSendAskWasVisibleBeforeExpand = true;
        }
        ShapeConstraintLayout shapeConstraintLayout2 = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSendAsk;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout2, "layoutSendAsk");
        if (shapeConstraintLayout2.getVisibility() == 0) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSendAsk.setVisibility(8);
            LogUtils.INSTANCE.debugInfo(V9_TAG, "syncBottomAsk: Thinking 展开中，隐藏 layoutSendAsk");
        }
    }

    public final boolean m1(List<AnswerFragmentDataV9> attemptDataList) {
        List<AnswerFragmentDataV9> list = attemptDataList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((AnswerFragmentDataV9) it.next()).getAnswerDisplayModel().length() == 0) {
                return true;
            }
        }
        return false;
    }

    public final void m2() {
        AnswerAttemptFragmentV9 answerAttemptFragmentV9W0 = w0();
        if (answerAttemptFragmentV9W0 == null) {
            hideAnnotationEntry$default(this, null, 1, null);
        } else {
            answerAttemptFragmentV9W0.syncAnnotationEntry();
        }
    }

    public final void n0() {
        AnswerAttemptFragmentV9 answerAttemptFragmentV9U0;
        View view;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.currentHeightObserver;
        if (onGlobalLayoutListener != null) {
            int i = this.currentObservedPosition;
            if (i >= 0 && (answerAttemptFragmentV9U0 = u0(i)) != null && (view = answerAttemptFragmentV9U0.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.currentHeightObserver = null;
            this.currentObservedPosition = -1;
            this.lastObservedHeight = -1;
        }
    }

    public final void n2(int modelIndex, ModelOption modelOption) {
        this.selectedModelIndex = modelIndex;
        s2(modelOption);
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public boolean navigationBarContrastEnforced() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() {
        AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = this.appBarExpandWaitListener;
        if (onOffsetChangedListener != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).appBarLayout.removeOnOffsetChangedListener(onOffsetChangedListener);
        }
        this.appBarExpandWaitListener = null;
        Runnable runnable = this.appBarExpandWaitTimeout;
        if (runnable != null) {
            getMBaseHandler().removeCallbacks(runnable);
        }
        this.appBarExpandWaitTimeout = null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o2(String answerId) {
        String value;
        List<AnswerFragmentDataV9> allData;
        Object next;
        String answerDisplayModel;
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        if (answersPagerAdapterV9 == null || (allData = answersPagerAdapterV9.getAllData()) == null) {
            value = MoreAIType.Solvely.getValue();
        } else {
            Iterator<T> it = allData.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AnswerFragmentDataV9) next).getAnswerId(), answerId));
            AnswerFragmentDataV9 answerFragmentDataV9 = (AnswerFragmentDataV9) next;
            if (answerFragmentDataV9 == null || (answerDisplayModel = answerFragmentDataV9.getAnswerDisplayModel()) == null || (value = A1(answerDisplayModel)) == null) {
                value = MoreAIType.Solvely.getValue();
            }
        }
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setAnswerDisplayModel(value);
    }

    public final void onCompatH5Analytics(@NotNull String answerId, @NotNull JSONObject payload) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        C0().onH5Analytics(answerId, payload);
    }

    public final void onCompatRealPayloadDispatched(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        C0().onRealPayloadDispatched(answerId);
    }

    public final void onCompatWebViewRenderProcessGone(@NotNull String answerId, boolean didCrash) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        C0().onWebViewRenderProcessGone(answerId, didCrash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        z2();
        AppUtils.unregisterAppStatusChangedListener(this.appBackListener);
        n0();
        o0();
        SolveModelSelectorPopup solveModelSelectorPopup = this.modelSelectorPopup;
        if (solveModelSelectorPopup != null) {
            solveModelSelectorPopup.dismiss();
        }
        this.modelSelectorPopup = null;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.heightCalculationObserver;
        if (onGlobalLayoutListener != null) {
            if (((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solveRootView.isAttachedToWindow()) {
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solveRootView.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.heightCalculationObserver = null;
        }
        Runnable runnable = this.heightCalculationTimeoutRunnable;
        if (runnable != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solveRootView.removeCallbacks(runnable);
            this.heightCalculationTimeoutRunnable = null;
        }
        this.isCalculatingHeight = false;
        Observer<Boolean> observer = this.vipBuyStatusObserver;
        if (observer != null) {
            LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).removeObserver(observer);
            this.vipBuyStatusObserver = null;
        }
        Observer<Boolean> observer2 = this.hideReAnswerObserver;
        if (observer2 != null) {
            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).removeObserver(observer2);
            this.hideReAnswerObserver = null;
        }
        try {
            if (!isFinishing() && !isDestroyed()) {
                Glide.with(this).clear(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).viewImage);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(V9_TAG, "清理 Glide 请求失败: " + e.getMessage());
        }
        View.OnLayoutChangeListener onLayoutChangeListener = this.occlusionAdjustListener;
        if (onLayoutChangeListener != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.occlusionAdjustListener = null;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.multiPhotoPageChangeCallback;
        if (onPageChangeCallback != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).vpMultiPhoto.unregisterOnPageChangeCallback(onPageChangeCallback);
        }
        this.multiPhotoPageChangeCallback = null;
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.release();
        D0().cleanup();
        if (isFinishing()) {
            VisualAnnotationAutoTriggerTracker.INSTANCE.clearAllWaiting();
            C0().closeAllSessions();
            TeXViewPreloader.INSTANCE.clearAll();
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
        outState.putBoolean("key_answer_occlusion_visible", ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutAnswerOcclusion.getVisibility() == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onSectionTabClickFromH5(@Nullable String tabKey, @Nullable String tabTitle) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        LogUtils.INSTANCE.debugInfo(V9_TAG, "H5 section tab click: key=" + tabKey + ", title=" + tabTitle);
        w1(tabKey, tabTitle);
        p0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onSolvingCompleteEvent(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (!Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            LogUtils.INSTANCE.debugInfo(V9_TAG, "忽略非当前答案的SolvingComplete事件: answerId=" + answerId + ", current=" + this.currentDisplayAnswerId);
            return;
        }
        o2(answerId);
        int iOnSolvingCompleteEvent = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.onSolvingCompleteEvent();
        App.INSTANCE.getSolveVMV3().saveThinkingTime(answerId, iOnSolvingCompleteEvent);
        LogUtils.INSTANCE.debugInfo(V9_TAG, "Thinking完成: answerId=" + answerId + ", thinkingTime=" + iOnSolvingCompleteEvent + "秒");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0() {
        o0();
        collapseThinkingIfExpanded();
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).appBarLayout.setExpanded(false, true);
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void performReAnswer(int attemptNo, @NotNull String fromAnswerId, @NotNull List<String> selectedTags, @NotNull String userInput, @NotNull List<? extends Uri> imageUris, boolean isHaveSubmit) {
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        Intrinsics.checkNotNullParameter(selectedTags, "selectedTags");
        Intrinsics.checkNotNullParameter(userInput, "userInput");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        LogUtils.INSTANCE.debugInfo(V9_TAG, "重解功能暂不支持");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int q0() {
        CoordinatorLayout.LayoutParams layoutParams = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).appBarLayout.getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? layoutParams : null;
        CoordinatorLayout.Behavior behavior = layoutParams2 != null ? layoutParams2.getBehavior() : null;
        AppBarLayout.Behavior behavior2 = behavior instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) behavior : null;
        if (behavior2 != null) {
            return behavior2.getTopAndBottomOffset();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(final String imagePath) {
        RequestBuilder requestBuilderLoad;
        if (TextUtils.isEmpty(imagePath)) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage.setVisibility(8);
            k0();
            return;
        }
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage.setVisibility(0);
        if (imagePath != null) {
            try {
                if (StringsKt.startsWith$default(imagePath, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(imagePath, "https://", false, 2, (Object) null)) {
                    requestBuilderLoad = Glide.with(this).load(imagePath);
                } else {
                    File file = new File(imagePath);
                    if (!file.exists()) {
                        LogUtils.INSTANCE.debugInfo(V9_TAG, "图片文件不存在: " + imagePath);
                        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage.setVisibility(8);
                        k0();
                        return;
                    }
                    requestBuilderLoad = Glide.with(this).load(file);
                }
                Intrinsics.checkNotNull(requestBuilderLoad);
                requestBuilderLoad.listener(new RequestListener<Drawable>() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$displayImage$1$1
                    /* JADX WARN: Multi-variable type inference failed */
                    public boolean onLoadFailed(GlideException p2, Object p3, Target<Drawable> p4, boolean p5) {
                        Intrinsics.checkNotNullParameter(p4, "p2");
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "图片加载失败: " + imagePath);
                        ((ActivitySolveyStreamDetailV9Binding) this.getMDatabind()).layoutImage.setVisibility(8);
                        this.k0();
                        return false;
                    }

                    public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                        return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z);
                    }

                    public boolean onResourceReady(Drawable p2, Object p3, Target<Drawable> p4, DataSource p5, boolean p6) {
                        Intrinsics.checkNotNullParameter(p2, "p0");
                        Intrinsics.checkNotNullParameter(p3, "p1");
                        Intrinsics.checkNotNullParameter(p5, "p3");
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "图片加载完成: " + imagePath);
                        this.k0();
                        return false;
                    }
                }).into(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).viewImage);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(V9_TAG, "加载图片失败: " + imagePath + ", error: " + e.getMessage());
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage.setVisibility(8);
                k0();
            }
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void resetPagerHeightForFragment(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
    }

    public final void retryAnswer(@NotNull String fromAnswerId, @NotNull String answerDisplayModel) {
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        Intrinsics.checkNotNullParameter(answerDisplayModel, "answerDisplayModel");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(fromAnswerId, answerDisplayModel, null), 3, (Object) null);
    }

    public final void retryFirstSolve(@NotNull String answerId, @NotNull String answerDisplayModel) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(answerDisplayModel, "answerDisplayModel");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(answerId, answerDisplayModel, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(final List<String> imagePaths) {
        if (imagePaths.isEmpty()) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage.setVisibility(8);
            k0();
            return;
        }
        if (imagePaths.size() == 1) {
            r0(imagePaths.get(0));
            return;
        }
        this.multiPhotoImagePaths = imagePaths;
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage.setVisibility(0);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).viewImage.setVisibility(8);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).vpMultiPhoto.setVisibility(0);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).tvPhotoIndicator.setVisibility(0);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).vpMultiPhoto.setAdapter(new MultiPhotoImageAdapter(imagePaths, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.u2
            public final Object invoke(Object obj) {
                return SolveyStreamDetailActivityV9.t0(this.a, ((Integer) obj).intValue());
            }
        }));
        x2(0, imagePaths.size());
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.multiPhotoPageChangeCallback;
        if (onPageChangeCallback != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).vpMultiPhoto.unregisterOnPageChangeCallback(onPageChangeCallback);
        }
        ViewPager2.OnPageChangeCallback onPageChangeCallback2 = new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$displayMultiImages$callback$1
            /* JADX WARN: Multi-variable type inference failed */
            public void onPageSelected(int position) {
                this.a.x2(position, imagePaths.size());
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                String questionId = ((SolveDetailV9ViewModel) this.a.getMViewModel()).getQuestionId();
                if (questionId == null) {
                    questionId = "";
                }
                firebaseLogger.logEvent(FirebaseEvent.Solve_Question_Swipe, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("position", Integer.valueOf(position)), TuplesKt.to("total", Integer.valueOf(imagePaths.size()))}));
            }
        };
        this.multiPhotoPageChangeCallback = onPageChangeCallback2;
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).vpMultiPhoto.registerOnPageChangeCallback(onPageChangeCallback2);
        k0();
    }

    public final void s1() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyStreamDetailActivityV9$loadAttemptsAndSetupMultiModel$1(this, null), 3, (Object) null);
        Observer<Boolean> observer = new Observer() { // from class: com.mathsolvenow.panda.ui.detail.v9.o3
            public final void onChanged(Object obj) {
                SolveyStreamDetailActivityV9.t1(this.a, ((Boolean) obj).booleanValue());
            }
        };
        this.vipBuyStatusObserver = observer;
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(this, observer);
        Observer<Boolean> observer2 = new Observer() { // from class: com.mathsolvenow.panda.ui.detail.v9.p3
            public final void onChanged(Object obj) {
                SolveyStreamDetailActivityV9.u1(this.a, ((Boolean) obj).booleanValue());
            }
        };
        this.hideReAnswerObserver = observer2;
        LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).observe(this, observer2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s2(ModelOption modelOption) {
        w2(modelOption);
        AnswerFeedbackButtonsView answerFeedbackButtonsView = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answerFeedbackButtons;
        Intrinsics.checkNotNullExpressionValue(answerFeedbackButtonsView, "answerFeedbackButtons");
        if (answerFeedbackButtonsView.getVisibility() == 0) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answerFeedbackButtons.updateButtonVisibility(modelOption.getId());
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void setFeedback(@NotNull String feedBack) {
        Intrinsics.checkNotNullParameter(feedBack, "feedBack");
        LogUtils.INSTANCE.debugInfo(V9_TAG, "设置反馈: " + feedBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    @SuppressLint({"ClickableViewAccessibility"})
    public void setLayoutAnswerOcclusion(boolean visible) {
        if (visible) {
            if (isNeedShowAnswerOcclusion()) {
                this.isAlreadyShowingAnswerOcclusion = true;
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).appBarLayout.setExpanded(true, false);
                AppBarLayout.LayoutParams layoutParams = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.getLayoutParams();
                AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.setScrollFlags(0);
                    ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.setLayoutParams(layoutParams2);
                }
                y0().putBoolean("isShowAnswerOcclusion", true);
                O0(this, false, 1, null);
                return;
            }
            return;
        }
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).blurOcclusion.setBlurEnabled(false);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutAnswerOcclusion.setVisibility(8);
        View.OnLayoutChangeListener onLayoutChangeListener = this.occlusionAdjustListener;
        if (onLayoutChangeListener != null) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.occlusionAdjustListener = null;
        AppBarLayout.LayoutParams layoutParams3 = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.getLayoutParams();
        AppBarLayout.LayoutParams layoutParams4 = layoutParams3 instanceof AppBarLayout.LayoutParams ? layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.setScrollFlags(3);
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutTop.setLayoutParams(layoutParams4);
        }
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.getEditTextView().setClickable(true);
    }

    public final void setPageShowFinalTime() {
        this.mPageShowFinalTime = Long.valueOf(System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void showBottomAsk() {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).solvelyInputView.getEditTextView().setEnabled(true);
        l2(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showThinkingView(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            o2(answerId);
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setVisibility(0);
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.showWaitState();
            return;
        }
        LogUtils.INSTANCE.debugInfo(V9_TAG, "忽略非当前答案的showThinkingView: answerId=" + answerId + ", current=" + this.currentDisplayAnswerId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void syncThinkingViewForAnswer(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(answerId, this, null), 2, (Object) null);
            return;
        }
        LogUtils.INSTANCE.debugInfo(V9_TAG, "syncThinkingViewForAnswer: 忽略非当前答案: answerId=" + answerId + ", current=" + this.currentDisplayAnswerId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t2(SolveDetailV9ViewModel.LanguageButtonState state) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        ViewLanguageSwitchButtonBinding viewLanguageSwitchButtonBinding = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutLanguageSwitch;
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

    public final AnswerAttemptFragmentV9 u0(int position) {
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        if (answersPagerAdapterV9 != null) {
            return answersPagerAdapterV9.getFragmentAt(position);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateAnnotationEntry(@NotNull String answerId, @NotNull String status, @NotNull Function1<? super String, Unit> onClick) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        if (Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            ShapeFrameLayout shapeFrameLayout = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutImage;
            Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "layoutImage");
            if (shapeFrameLayout.getVisibility() == 0) {
                ViewPager2 viewPager2 = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).vpMultiPhoto;
                Intrinsics.checkNotNullExpressionValue(viewPager2, "vpMultiPhoto");
                if (viewPager2.getVisibility() != 0) {
                    ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).annotationEntryView.setEntryClickListener(onClick);
                    ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).annotationEntryView.updateStatus(status);
                    return;
                }
            }
            hideAnnotationEntry(answerId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateLanguageSwitchButtonWithLanguage(@Nullable String solveLanguage, @Nullable String answerId) {
        if (answerId == null || Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            ((SolveDetailV9ViewModel) getMViewModel()).updateLanguageButtonStateWithLanguage(solveLanguage);
            return;
        }
        LogUtils.INSTANCE.debugInfo(V9_TAG, "忽略非当前答案的updateLanguageSwitchButtonWithLanguage: answerId=" + answerId + ", current=" + this.currentDisplayAnswerId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateThinkingContent(@NotNull String answerId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(content, "content");
        if (isFinishing() || isDestroyed() || !Intrinsics.areEqual(answerId, this.currentDisplayAnswerId)) {
            return;
        }
        if (content.length() <= 0) {
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setVisibility(8);
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.clearContent();
            LogUtils.INSTANCE.debugInfo(V9_TAG, "清空Thinking内容");
            return;
        }
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.setVisibility(0);
        o2(answerId);
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.updateContent(content, true, true);
        LogUtils.INSTANCE.debugInfo(V9_TAG, "更新Thinking内容（历史记录）: contentLength=" + content.length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v1(String firstImagePath) {
        String questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
        if (questionId == null || questionId.length() == 0) {
            r0(firstImagePath);
        } else {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new SolveyStreamDetailActivityV9$loadMultiPhotoImages$1(questionId, this, firstImagePath, null), 2, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnswerAttemptFragmentV9 w0() {
        return u0(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).answersPager.getCurrentItem());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(String tabKey, String tabTitle) {
        String questionId = ((SolveDetailV9ViewModel) getMViewModel()).getQuestionId();
        String str = "";
        if (questionId == null) {
            questionId = "";
        }
        String strV0 = v0();
        if (strV0 == null) {
            strV0 = "";
        }
        if (tabTitle != null) {
            if (StringsKt.isBlank(tabTitle)) {
                tabTitle = null;
            }
            if (tabTitle != null) {
                str = tabTitle;
            } else if (tabKey != null) {
                str = tabKey;
            }
        } else if (tabKey != null) {
            str = tabKey;
        }
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Solution_SectionTab_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("tabName", str), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("answerId", strV0)}));
        if (Intrinsics.areEqual(tabKey, "practice")) {
            firebaseLogger.logEvent(FirebaseEvent.click_tab_practice, MapsKt.mapOf(new Pair[]{TuplesKt.to("question_id", questionId), TuplesKt.to("answer_id", strV0)}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w2(ModelOption modelOption) {
        ViewSolveModelSelectorEntryBinding viewSolveModelSelectorEntryBinding = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).navModelSelectorEntry;
        Intrinsics.checkNotNullExpressionValue(viewSolveModelSelectorEntryBinding, "navModelSelectorEntry");
        ShapeConstraintLayout shapeConstraintLayout = viewSolveModelSelectorEntryBinding.navModelSelectorEntryRoot;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout, "navModelSelectorEntryRoot");
        shapeConstraintLayout.setVisibility(0);
        viewSolveModelSelectorEntryBinding.ivNavModelIcon.setImageResource(modelOption.getIconResId());
        viewSolveModelSelectorEntryBinding.ivNavModelIcon.setImageTintList(Intrinsics.areEqual(modelOption.getId(), MoreAIType.GPT.getValue()) ? ColorStateList.valueOf(ContextCompat.getColor(this, 2131099973)) : null);
        viewSolveModelSelectorEntryBinding.tvNavModelName.setText(modelOption.getTitle());
    }

    public final Set<String> x0() {
        List<AnswerFragmentDataV9> allData;
        AnswersPagerAdapterV9 answersPagerAdapterV9 = this.answersAdapterV9;
        if (answersPagerAdapterV9 != null && (allData = answersPagerAdapterV9.getAllData()) != null) {
            List<AnswerFragmentDataV9> list = allData;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(A1(((AnswerFragmentDataV9) it.next()).getAnswerDisplayModel()));
            }
            Set<String> set = CollectionsKt.toSet(arrayList);
            if (set != null) {
                return set;
            }
        }
        return SetsKt.emptySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void x1() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        try {
            if (((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.isExpanded()) {
                l2(false);
            }
            int height = ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot.getHeight();
            if (height <= 0) {
                LogUtils.INSTANCE.debugInfo(V9_TAG, "parentView高度无效，延迟计算");
                ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.m3
                    @Override // java.lang.Runnable
                    public final void run() {
                        SolveyStreamDetailActivityV9.y1(this.a);
                    }
                });
                return;
            }
            int[] iArr = new int[2];
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot.getLocationInWindow(iArr2);
            int i = iArr[1] - iArr2[1];
            int iCoerceAtLeast = RangesKt.coerceAtLeast(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).layoutSolveRoot.getPaddingBottom(), this.systemBarBottom);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast((height - i) - iCoerceAtLeast, 0);
            ThinkingView.initThinkData$default(((ActivitySolveyStreamDetailV9Binding) getMDatabind()).thinkingView, iCoerceAtLeast2, false, 2, null);
            LogUtils.INSTANCE.debugInfo(V9_TAG, "计算ThinkingView最大高度: rootH=" + height + ", thinkingStartY=" + i + ", bottomInset=" + iCoerceAtLeast + ", maxHeight=" + iCoerceAtLeast2);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(V9_TAG, "计算ThinkingView最大Height失败: " + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(int current, int total) {
        ((ActivitySolveyStreamDetailV9Binding) getMDatabind()).tvPhotoIndicator.setText((current + 1) + "/" + total);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final String z0(MoreAIType modelType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[modelType.ordinal()];
        if (i == 1) {
            String string = ContextCompat.getString(this, R.string.solvely_ai);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i == 2) {
            String string2 = ContextCompat.getString(this, R.string.mode_desc_2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i != 3 && i != 4 && i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = ContextCompat.getString(this, R.string.third_party_model);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final void y2() {
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
    }

    public final void j1() {
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void scrollOuterToBottom() {
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void setPagerHeightWrap(int position, @Nullable String modelType) {
    }

    @Override // com.mathsolvenow.panda.ui.detail.SolveDetailHelper
    public void updatePagerHeightForCurrentPage(boolean isSave, int position, @Nullable String modelType) {
    }
}
