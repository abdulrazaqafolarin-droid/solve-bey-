package com.mathsolvenow.panda.ui.appweb;

import android.animation.ObjectAnimator;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleKt;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.NotchModeUtil;
import com.mathsolvenow.panda.app.web.AppBusinessHttpBridge;
import com.mathsolvenow.panda.app.web.AppWebRenderHealth;
import com.mathsolvenow.panda.app.web.WebkitBridgeScripts;
import com.mathsolvenow.panda.databinding.ActivityAppWebBinding;
import com.mathsolvenow.panda.databinding.ViewTitleBinding;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mathsolvenow.web.bridge.BridgeReadiness;
import com.mathsolvenow.web.bridge.BridgeRuntime;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineChromeClient;
import com.mathsolvenow.web.engine.WebEngineClient;
import com.mathsolvenow.web.engine.WebEngineSettings;
import com.mathsolvenow.web.network.NativeResourceProxy;
import com.mathsolvenow.web.page.BridgeMounter;
import com.mathsolvenow.web.page.DocumentMessageGate;
import com.mathsolvenow.web.page.MessageBridgeMounter;
import com.mathsolvenow.web.page.RemotePageProtocol;
import com.mathsolvenow.web.page.WebPageContainer;
import com.mathsolvenow.web.page.WebPageExtension;
import com.mathsolvenow.web.page.WebPageState;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t*\u0004¬\u0001ò\u0001\u0018\u0000 \u0086\u00022\u00020\u0001:\n\u0086\u0002\u0087\u0002\u0088\u0002\u0089\u0002\u008a\u0002B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u000eJ\u000f\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u0003J\u0017\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\u0017J\u000f\u00101\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0003J\u0017\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J!\u0010>\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\b\b\u0002\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J)\u0010C\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010@\u001a\u00020\u00102\b\u0010B\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u00020\u00042\u0006\u00107\u001a\u0002062\b\u0010E\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0004H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00042\u0006\u00103\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00042\u0006\u00103\u001a\u00020NH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00042\u0006\u00103\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020\u00042\f\u0010U\u001a\b\u0012\u0004\u0012\u00020A0TH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\bH\u0002¢\u0006\u0004\bY\u0010\u000eJ\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\nH\u0002¢\u0006\u0004\b_\u0010\u0017J\u000f\u0010`\u001a\u00020\u0004H\u0002¢\u0006\u0004\b`\u0010\u0003J\u0017\u0010a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\ba\u0010\fJ)\u0010e\u001a\u00020\u00042\u0006\u0010b\u001a\u00020\b2\b\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010E\u001a\u00020\bH\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0004H\u0002¢\u0006\u0004\bg\u0010\u0003J\u001f\u0010j\u001a\u00020\u00042\u0006\u0010h\u001a\u00020\b2\u0006\u0010i\u001a\u00020\nH\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\u00042\u0006\u00103\u001a\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ)\u0010q\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010p2\u0006\u0010@\u001a\u00020\u00102\b\u0010d\u001a\u0004\u0018\u00010oH\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u0004H\u0002¢\u0006\u0004\bs\u0010\u0003J\u000f\u0010t\u001a\u00020\u0004H\u0002¢\u0006\u0004\bt\u0010\u0003J+\u0010|\u001a\u00020{2\u0006\u0010v\u001a\u00020u2\b\u0010x\u001a\u0004\u0018\u00010w2\b\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\b|\u0010}J\u0019\u0010~\u001a\u00020\u00042\b\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u00020\u00042\u0007\u0010\u0080\u0001\u001a\u00020yH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u007fJ$\u0010\u0082\u0001\u001a\u00020\u00042\u0006\u0010#\u001a\u00020{2\b\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u0003J\u0011\u0010\u0085\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0085\u0001\u0010\u0003J\u0019\u0010\u0086\u0001\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0017J\u0011\u0010\u0087\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u0003J\u0011\u0010\u0088\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0088\u0001\u0010\u0003J\u001c\u0010\u008b\u0001\u001a\u00020\u00042\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010x\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R!\u0010\u0099\u0001\u001a\u00030\u0094\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R!\u0010\u009e\u0001\u001a\u00030\u009a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0096\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010©\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010«\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010VR\u0018\u0010¯\u0001\u001a\u00030¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0019\u0010µ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010¨\u0001R\u001c\u0010¹\u0001\u001a\u0005\u0018\u00010¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0019\u0010»\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¨\u0001R\u0019\u0010½\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¨\u0001R(\u0010Á\u0001\u001a\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0p\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Ã\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010¨\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010È\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\"\u0010Í\u0001\u001a\u000b\u0012\u0004\u0012\u00020\n\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010À\u0001R\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0019\u0010Ò\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010¨\u0001R\u001b\u0010Õ\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001c\u0010Ü\u0001\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R(\u0010à\u0001\u001a\u0011\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b\u0018\u00010Ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010â\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010¨\u0001R\u001c\u0010æ\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001c\u0010è\u0001\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010Û\u0001R\u0018\u0010é\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000f\u0010¨\u0001R(\u0010î\u0001\u001a\u0014\u0012\u000f\u0012\r ì\u0001*\u0005\u0018\u00010ë\u00010ë\u00010ê\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010í\u0001R)\u0010ð\u0001\u001a\u0014\u0012\u000f\u0012\r ì\u0001*\u0005\u0018\u00010ë\u00010ë\u00010ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010í\u0001R&\u0010ñ\u0001\u001a\u0012\u0012\r\u0012\u000b ì\u0001*\u0004\u0018\u00010o0o0ê\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010í\u0001R\u0017\u0010ô\u0001\u001a\u00030ò\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010ó\u0001R&\u0010õ\u0001\u001a\u0012\u0012\r\u0012\u000b ì\u0001*\u0004\u0018\u00010o0o0ê\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010í\u0001R&\u0010ö\u0001\u001a\u0012\u0012\r\u0012\u000b ì\u0001*\u0004\u0018\u00010o0o0ê\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010í\u0001R&\u0010÷\u0001\u001a\u0012\u0012\r\u0012\u000b ì\u0001*\u0004\u0018\u00010o0o0ê\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bY\u0010í\u0001R\u0018\u0010ú\u0001\u001a\u00030\u0090\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bø\u0001\u0010ù\u0001R\u0016\u0010û\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010JR\u0019\u0010þ\u0001\u001a\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\b\u001a\u0006\bü\u0001\u0010ý\u0001R\u0017\u0010\u0081\u0002\u001a\u00020*8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R\u0018\u0010\u0085\u0002\u001a\u00030\u0082\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002¨\u0006\u008b\u0002"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "finish", "G", "K", "", "url", "", "d1", "(Ljava/lang/String;)Z", "c1", "(Ljava/lang/String;)V", "C", "", "background", "E0", "(I)V", "s0", "force", "G0", "(Z)V", "M", "Lcom/mathsolvenow/web/engine/WebEngine;", "engine", "Lcom/mathsolvenow/web/page/WebPageExtension;", "I0", "(Lcom/mathsolvenow/web/engine/WebEngine;)Lcom/mathsolvenow/web/page/WebPageExtension;", "raw", "Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "runtime", "u0", "(Ljava/lang/String;Lcom/mathsolvenow/web/bridge/BridgeRuntime;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "D", "(Lcom/mathsolvenow/web/engine/WebEngine;)V", "V", "(Ljava/lang/String;)Ljava/lang/String;", "p0", "Q0", "", "generation", "m0", "(J)Z", "l0", "hidden", "r0", "F", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;", "command", "R0", "(Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;)V", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$PendingSave;", "request", "o0", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$PendingSave;)V", "Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave;", "save", "Ljava/io/File;", "cacheDir", "T", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave;Ljava/io/File;)V", "resultCode", "Landroid/net/Uri;", "uri", "H", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave;ILandroid/net/Uri;)V", "errorCode", "L0", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$PendingSave;Ljava/lang/String;)V", "F0", "n0", "()Z", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "e0", "(Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;)V", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenTutorPaywall;", "A0", "(Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenTutorPaywall;)V", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$PickTutorImages;", "D0", "(Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$PickTutorImages;)V", "", "uris", "I", "(Ljava/util/List;)V", "result", "J", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorVoice;", "message", "f0", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorVoice;)V", "show", "Y0", "z0", "y0", "requestId", "Lcom/google/gson/JsonObject;", DataSchemeDataSource.SCHEME_DATA, "M0", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "N0", "backId", "handled", "P0", "(Ljava/lang/String;Z)V", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveImage;", "U0", "(Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveImage;)V", "Landroid/content/Intent;", "", "B0", "(ILandroid/content/Intent;)[Landroid/net/Uri;", "X0", "S", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onHiddenChanged", "onStop", "onDestroyView", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/mathsolvenow/web/page/WebPageContainer;", "a", "Lcom/mathsolvenow/web/page/WebPageContainer;", "Lcom/mathsolvenow/panda/databinding/ActivityAppWebBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/databinding/ActivityAppWebBinding;", "binding", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel;", "c", "Lkotlin/Lazy;", "b0", "()Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel;", "mViewModel", "Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c0", "()Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel;", "tutorVoice", "Lcom/mathsolvenow/panda/ui/appweb/TutorPaymentReturn;", "e", "Lcom/mathsolvenow/panda/ui/appweb/TutorPaymentReturn;", "tutorPayment", "Lcom/mathsolvenow/panda/ui/appweb/TutorBackRequest;", "f", "Lcom/mathsolvenow/panda/ui/appweb/TutorBackRequest;", "tutorBack", "g", "Z", "imageSaveInFlight", "h", "statusBarTop", "com/mathsolvenow/panda/ui/appweb/AppWebFragment$backCallback$1", "i", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$backCallback$1;", "backCallback", "Lcom/mathsolvenow/web/page/RemotePageProtocol;", "j", "Lcom/mathsolvenow/web/page/RemotePageProtocol;", AppWebPayload.PRESENTATION_PAGE, CampaignEx.JSON_KEY_AD_K, "bridgeInstalled", "Lcom/mathsolvenow/panda/app/web/AppBusinessHttpBridge;", "l", "Lcom/mathsolvenow/panda/app/web/AppBusinessHttpBridge;", "businessHttp", "m", "mainFrameFailed", "n", "darkTheme", "Lcom/mathsolvenow/panda/ui/appweb/AppWebDocumentResult;", "o", "Lcom/mathsolvenow/panda/ui/appweb/AppWebDocumentResult;", "fileCallback", TtmlNode.TAG_P, "fileChooserInFlight", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$TutorImageRequest;", CampaignEx.JSON_KEY_AD_Q, "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$TutorImageRequest;", "tutorImageRequest", "Landroid/webkit/PermissionRequest;", CampaignEx.JSON_KEY_AD_R, "Landroid/webkit/PermissionRequest;", "microphoneRequest", "s", "microphoneResult", "t", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorVoice;", "tutorVoicePermission", "u", "saveFileInFlight", "v", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$PendingSave;", "pendingSave", "w", "Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave;", "stagedSave", "Lkotlinx/coroutines/Job;", "x", "Lkotlinx/coroutines/Job;", "saveStaging", "Lkotlin/Pair;", "y", "Lkotlin/Pair;", "pendingMembership", "z", "authRecoveryAttempted", "Landroid/animation/ObjectAnimator;", "A", "Landroid/animation/ObjectAnimator;", "tutorVoiceLoadingAnimator", "B", "membershipRefresh", "refreshMembershipAfterCurrent", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "kotlin.jvm.PlatformType", "Landroidx/activity/result/ActivityResultLauncher;", "tutorImagesLauncher", "E", "tutorImageLauncher", "tutorCameraLauncher", "com/mathsolvenow/panda/ui/appweb/AppWebFragment$screenReceiver$1", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$screenReceiver$1;", "screenReceiver", "paywallLauncher", "fileChooserLauncher", "saveFileLauncher", "a0", "()Lcom/mathsolvenow/panda/databinding/ActivityAppWebBinding;", "mDatabind", "embeddedInTab", "d0", "()Lcom/mathsolvenow/web/engine/WebEngine;", "webView", "X", "()J", "documentGeneration", "Lcom/mathsolvenow/web/page/DocumentMessageGate;", "Y", "()Lcom/mathsolvenow/web/page/DocumentMessageGate;", "documentMessages", "Companion", "PendingSave", "TutorImageRequest", "AppWebClient", "AppWebChromeClient", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1302:1\n106#2,15:1303\n106#2,15:1318\n1#3:1333\n256#4,2:1334\n256#4,2:1336\n157#4,8:1338\n256#4,2:1346\n256#4,2:1348\n256#4,2:1351\n256#4,2:1353\n157#4,8:1355\n256#4,2:1363\n256#4,2:1365\n29#5:1350\n*S KotlinDebug\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment\n*L\n105#1:1303,15\n106#1:1318,15\n279#1:1334,2\n283#1:1336,2\n334#1:1338,8\n625#1:1346,2\n991#1:1348,2\n1104#1:1351,2\n1105#1:1353,2\n320#1:1355,8\n501#1:1363,2\n502#1:1365,2\n1013#1:1350\n*E\n"})
public final class AppWebFragment extends Fragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @Nullable
    public ObjectAnimator tutorVoiceLoadingAnimator;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    public Job membershipRefresh;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean refreshMembershipAfterCurrent;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> tutorImagesLauncher;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> tutorImageLauncher;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> tutorCameraLauncher;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final AppWebFragment$screenReceiver$1 screenReceiver;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> paywallLauncher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> fileChooserLauncher;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> saveFileLauncher;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public WebPageContainer container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public ActivityAppWebBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy tutorVoice;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public TutorPaymentReturn tutorPayment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public TutorBackRequest tutorBack;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean imageSaveInFlight;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int statusBarTop;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AppWebFragment$backCallback$1 backCallback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public RemotePageProtocol page;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean bridgeInstalled;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public AppBusinessHttpBridge businessHttp;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean mainFrameFailed;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean darkTheme;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public AppWebDocumentResult<Uri[]> fileCallback;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean fileChooserInFlight;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TutorImageRequest tutorImageRequest;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public PermissionRequest microphoneRequest;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public AppWebDocumentResult<Boolean> microphoneResult;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public AppWebBridge.Message.TutorVoice tutorVoicePermission;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean saveFileInFlight;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public PendingSave pendingSave;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public AppWebPendingSave stagedSave;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Job saveStaging;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Pair<Long, String> pendingMembership;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public boolean authRecoveryAttempted;

    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J,\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebChromeClient;", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "<init>", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment;)V", "onPermissionRequest", "", "request", "Landroid/webkit/PermissionRequest;", "onPermissionRequestCanceled", "onProgressChanged", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/mathsolvenow/web/engine/WebEngine;", "newProgress", "", "onReceivedTitle", CampaignEx.JSON_KEY_TITLE, "", "onShowFileChooser", "", "callback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebChromeClient\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1302:1\n256#2,2:1303\n*S KotlinDebug\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebChromeClient\n*L\n1265#1:1303,2\n*E\n"})
    public final class AppWebChromeClient implements WebEngineChromeClient {
        public AppWebChromeClient() {
        }

        public static final void e(final AppWebFragment appWebFragment, final PermissionRequest permissionRequest) {
            final WebEngine webEngineD0 = appWebFragment.d0();
            if (webEngineD0 != null && appWebFragment.microphoneRequest == null) {
                AppWebPlatformPolicy appWebPlatformPolicy = AppWebPlatformPolicy.INSTANCE;
                boolean z = appWebFragment.b0().getDestination() == AppWebDestination.TUTOR;
                Uri origin = permissionRequest.getOrigin();
                String string = origin != null ? origin.toString() : null;
                String url = webEngineD0.getUrl();
                String h5Origin = appWebFragment.b0().getH5Origin();
                boolean zIsSessionValid = appWebFragment.b0().isSessionValid();
                boolean z2 = appWebFragment.n0() && !appWebFragment.mainFrameFailed;
                String[] resources = permissionRequest.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                if (appWebPlatformPolicy.acceptsMicrophone(z, string, url, h5Origin, zIsSessionValid, z2, ArraysKt.toSet(resources))) {
                    appWebFragment.microphoneRequest = permissionRequest;
                    appWebFragment.microphoneResult = new AppWebDocumentResult(appWebFragment.X(), new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.f1
                        public final Object invoke(Object obj) {
                            return AppWebFragment.AppWebChromeClient.f(appWebFragment, webEngineD0, permissionRequest, (Boolean) obj);
                        }
                    });
                    XXPermissions.with(appWebFragment.requireActivity()).permission(new String[]{"android.permission.RECORD_AUDIO"}).request(new AppWebFragment$AppWebChromeClient$onPermissionRequest$1$2(appWebFragment, permissionRequest));
                    return;
                }
            }
            permissionRequest.deny();
        }

        public static final Unit f(AppWebFragment appWebFragment, WebEngine webEngine, PermissionRequest permissionRequest, Boolean bool) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE) && appWebFragment.n0() && appWebFragment.d0() == webEngine && AppWebUrls.INSTANCE.isSameOrigin(webEngine.getUrl(), appWebFragment.b0().getH5Origin())) {
                permissionRequest.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
            } else {
                permissionRequest.deny();
            }
            return Unit.INSTANCE;
        }

        public static final void g(AppWebFragment appWebFragment, PermissionRequest permissionRequest) {
            if (appWebFragment.microphoneRequest == permissionRequest) {
                appWebFragment.F();
            }
        }

        public static final Unit h(ValueCallback valueCallback, Uri[] uriArr) {
            valueCallback.onReceiveValue(uriArr);
            return Unit.INSTANCE;
        }

        @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
        public void onPermissionRequest(@NotNull final PermissionRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            FragmentActivity activity = AppWebFragment.this.getActivity();
            if (activity != null) {
                final AppWebFragment appWebFragment = AppWebFragment.this;
                activity.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.c1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppWebFragment.AppWebChromeClient.e(appWebFragment, request);
                    }
                });
            }
        }

        @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
        public void onPermissionRequestCanceled(@NotNull final PermissionRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            FragmentActivity activity = AppWebFragment.this.getActivity();
            if (activity != null) {
                final AppWebFragment appWebFragment = AppWebFragment.this;
                activity.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppWebFragment.AppWebChromeClient.g(appWebFragment, request);
                    }
                });
            }
        }

        @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
        public void onProgressChanged(@NotNull WebEngine view, int newProgress) {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (view != AppWebFragment.this.d0() || AppWebFragment.this.mainFrameFailed) {
                return;
            }
            AppWebFragment.this.a0().progressLoading.setProgress(newProgress);
            ProgressBar progressBar = AppWebFragment.this.a0().progressLoading;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressLoading");
            progressBar.setVisibility(newProgress < 100 ? 0 : 8);
        }

        @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
        public void onReceivedTitle(@NotNull WebEngine view, @Nullable String title) {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (view != AppWebFragment.this.d0() || AppWebFragment.this.b0().getDestination().getInjectsAppData() || title == null || StringsKt.isBlank(title)) {
                return;
            }
            AppWebFragment.this.a0().titleView.setText(title);
        }

        @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
        public boolean onShowFileChooser(@NotNull WebEngine view, @NotNull final ValueCallback<Uri[]> callback, @NotNull WebChromeClient.FileChooserParams params) {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(params, "params");
            if (view != AppWebFragment.this.d0() || AppWebFragment.this.fileChooserInFlight || AppWebFragment.this.tutorImageRequest != null || !AppWebFragment.this.n0() || !AppWebFragment.this.b0().isSessionValid() || !AppWebUrls.INSTANCE.isSameOrigin(view.getUrl(), AppWebFragment.this.b0().getH5Origin())) {
                callback.onReceiveValue(null);
                return true;
            }
            AppWebDocumentResult appWebDocumentResult = AppWebFragment.this.fileCallback;
            if (appWebDocumentResult != null) {
                appWebDocumentResult.cancel();
            }
            AppWebFragment appWebFragment = AppWebFragment.this;
            appWebFragment.fileCallback = new AppWebDocumentResult(appWebFragment.X(), new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.d1
                public final Object invoke(Object obj) {
                    return AppWebFragment.AppWebChromeClient.h(callback, (Uri[]) obj);
                }
            });
            AppWebFragment.this.fileChooserInFlight = true;
            try {
                Intent intent = AppWebFileChooser.INSTANCE.intent(params);
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("Web 容器选择资源返回");
                AppWebFragment.this.fileChooserLauncher.launch(intent);
            } catch (Exception unused) {
                AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                LogUtils.INSTANCE.warnInfo("AppWebFragment", "no file chooser");
                AppWebFragment.this.fileChooserInFlight = false;
                AppWebDocumentResult appWebDocumentResult2 = AppWebFragment.this.fileCallback;
                if (appWebDocumentResult2 != null) {
                    appWebDocumentResult2.cancel();
                }
                AppWebFragment.this.fileCallback = null;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J)\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebClient;", "Lcom/mathsolvenow/web/engine/WebEngineClient;", "Lcom/mathsolvenow/web/page/RemotePageProtocol;", "owner", "<init>", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment;Lcom/mathsolvenow/web/page/RemotePageProtocol;)V", "Lcom/mathsolvenow/web/engine/WebEngine;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Lcom/mathsolvenow/web/engine/WebEngine;Landroid/webkit/WebResourceRequest;)Z", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Lcom/mathsolvenow/web/engine/WebEngine;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "", "url", "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Lcom/mathsolvenow/web/engine/WebEngine;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "engine", "onPageCommitVisible", "(Lcom/mathsolvenow/web/engine/WebEngine;Ljava/lang/String;)V", "onPageFinished", "isReload", "doUpdateVisitedHistory", "(Lcom/mathsolvenow/web/engine/WebEngine;Ljava/lang/String;Z)V", "", "code", "http", "onMainFrameError", "(Lcom/mathsolvenow/web/engine/WebEngine;IZ)V", "a", "Lcom/mathsolvenow/web/page/RemotePageProtocol;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebClient\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1302:1\n256#2,2:1303\n256#2,2:1305\n256#2,2:1307\n1#3:1309\n*S KotlinDebug\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebClient\n*L\n1166#1:1303,2\n1167#1:1305,2\n1182#1:1307,2\n*E\n"})
    public final class AppWebClient implements WebEngineClient {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final RemotePageProtocol owner;
        public final /* synthetic */ AppWebFragment b;

        public AppWebClient(@NotNull AppWebFragment appWebFragment, RemotePageProtocol remotePageProtocol) {
            Intrinsics.checkNotNullParameter(remotePageProtocol, "owner");
            this.b = appWebFragment;
            this.owner = remotePageProtocol;
        }

        @Override // com.mathsolvenow.web.engine.WebEngineClient
        public void doUpdateVisitedHistory(@NotNull WebEngine view, @Nullable String url, boolean isReload) {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (view != this.b.d0()) {
                return;
            }
            this.b.b0().onUrlVisited(url);
        }

        @Override // com.mathsolvenow.web.engine.WebEngineClient
        public void onMainFrameError(@NotNull WebEngine view, int code, boolean http) {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (view == this.b.d0()) {
                LogUtils.INSTANCE.warnInfo("AppWebFragment", "main frame load error code=" + code);
                this.b.mainFrameFailed = true;
                this.b.X0();
            }
        }

        @Override // com.mathsolvenow.web.engine.WebEngineClient
        public void onPageCommitVisible(@NotNull WebEngine engine, @Nullable String url) {
            Intrinsics.checkNotNullParameter(engine, "engine");
            if (engine != this.b.d0()) {
                return;
            }
            this.b.c1(url);
            this.b.D(engine);
        }

        @Override // com.mathsolvenow.web.engine.WebEngineClient
        public void onPageFinished(@NotNull WebEngine view, @Nullable String url) {
            String title;
            RemotePageProtocol remotePageProtocol;
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (view != this.b.d0()) {
                return;
            }
            ProgressBar progressBar = this.b.a0().progressLoading;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressLoading");
            progressBar.setVisibility(8);
            this.b.c1(url);
            this.b.b0().onPageFinished(url, this.b.mainFrameFailed);
            this.b.D(view);
            AppWebViewModel appWebViewModelB0 = this.b.b0();
            AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = this.b.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            String strThemeChangeScript = appWebViewModelB0.themeChangeScript(appearanceManager.isDarkMode(fragmentActivityRequireActivity));
            if (strThemeChangeScript != null) {
                AppWebFragment appWebFragment = this.b;
                if (!appWebFragment.mainFrameFailed && (remotePageProtocol = appWebFragment.page) != null) {
                    remotePageProtocol.send(strThemeChangeScript, BridgeReadiness.BRIDGE, "theme");
                }
            }
            if (this.b.tutorVoicePermission == null) {
                AppWebFragment appWebFragment2 = this.b;
                appWebFragment2.r0(!appWebFragment2.n0());
            }
            if (this.b.b0().getDestination().getInjectsAppData() || (title = view.getTitle()) == null) {
                return;
            }
            if (StringsKt.isBlank(title)) {
                title = null;
            }
            if (title != null) {
                this.b.a0().titleView.setText(title);
            }
        }

        @Override // com.mathsolvenow.web.engine.WebEngineClient
        public void onPageStarted(@NotNull WebEngine view, @Nullable String url, @Nullable Bitmap favicon) {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (view != this.b.d0()) {
                return;
            }
            this.b.mainFrameFailed = false;
            LinearLayout linearLayout = this.b.a0().layoutError;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutError");
            linearLayout.setVisibility(8);
            ProgressBar progressBar = this.b.a0().progressLoading;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressLoading");
            progressBar.setVisibility(0);
            this.b.c1(url);
        }

        @Override // com.mathsolvenow.web.engine.WebEngineClient
        public void onReceivedError(@NotNull WebEngine webEngine, @NotNull WebResourceRequest webResourceRequest, int i, @NotNull CharSequence charSequence) {
            WebEngineClient.DefaultImpls.onReceivedError(this, webEngine, webResourceRequest, i, charSequence);
        }

        @Override // com.mathsolvenow.web.engine.WebEngineClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@NotNull WebEngine view, @NotNull WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.checkNotNullParameter(request, "request");
            if (AppConstantInfo.INSTANCE.isDebug() && request.isForMainFrame()) {
                AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
                Uri url = request.getUrl();
                if (appWebUrls.isDebugTestPage(url != null ? url.toString() : null, this.b.b0().getH5Origin())) {
                    try {
                        return new WebResourceResponse("text/html", "utf-8", KtxKt.getAppContext().getAssets().open(AppWebUrls.DEBUG_TEST_PAGE_ASSET));
                    } catch (IOException e) {
                        LogUtils.INSTANCE.warnInfo("AppWebFragment", "test page asset missing: " + e.getMessage());
                        return null;
                    }
                }
            }
            return this.owner.intercept(request);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.mathsolvenow.web.engine.WebEngineClient
        public boolean shouldOverrideUrlLoading(@NotNull WebEngine view, @NotNull WebResourceRequest request) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.checkNotNullParameter(request, "request");
            if (view != this.b.d0()) {
                return true;
            }
            AppWebNavigation appWebNavigation = AppWebNavigation.INSTANCE;
            Uri url = request.getUrl();
            AppWebNavigation.Decision decisionForNavigation = appWebNavigation.forNavigation(url != null ? url.toString() : null, request.isForMainFrame());
            if (!Intrinsics.areEqual(decisionForNavigation, AppWebNavigation.Decision.Allow.INSTANCE)) {
                if (request.hasGesture()) {
                    AppWebFragment appWebFragment = this.b;
                    appWebFragment.e0(appWebFragment.b0().onUserLinkRequest(decisionForNavigation, this.b.n0(), SystemClock.uptimeMillis()));
                } else {
                    LogUtils.INSTANCE.debugInfo("AppWebFragment", "blocked navigation without user gesture");
                }
                return true;
            }
            if (request.isForMainFrame() && request.hasGesture()) {
                this.b.authRecoveryAttempted = false;
            }
            if (request.isForMainFrame() && StringsKt.equals(request.getMethod(), "GET", true)) {
                String string = request.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
                String strWithAppPresentation = appWebUrls.withAppPresentation(string, this.b.Z(), this.b.b0().getDestination().getInjectsAppData());
                if (appWebUrls.isSameOrigin(string, this.b.b0().getH5Origin())) {
                    strWithAppPresentation = appWebUrls.withAppAppearance(strWithAppPresentation, this.b.darkTheme, this.b.statusBarTop / this.b.getResources().getDisplayMetrics().density, this.b.d1(string));
                }
                if (!Intrinsics.areEqual(strWithAppPresentation, string)) {
                    this.b.p0(strWithAppPresentation);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$Companion;", "", "<init>", "()V", "TAG", "", "newInstance", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment;", "destination", "Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination;", "url", "entry", "embedded", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1302:1\n1#2:1303\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AppWebFragment newInstance$default(Companion companion, AppWebDestination appWebDestination, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.newInstance(appWebDestination, str, str2, z);
        }

        @NotNull
        public final AppWebFragment newInstance(@NotNull AppWebDestination destination, @Nullable String url, @Nullable String entry, boolean embedded) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            AppWebFragment appWebFragment = new AppWebFragment();
            appWebFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("destination", destination.name()), TuplesKt.to("url", url), TuplesKt.to("entry", entry), TuplesKt.to("embedded", Boolean.valueOf(embedded))}));
            return appWebFragment;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$PendingSave;", "", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;", "command", "", "generation", "<init>", "(Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;", "()Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "()J", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PendingSave {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppWebViewModel.Command.SaveFile command;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long generation;

        public PendingSave(@NotNull AppWebViewModel.Command.SaveFile saveFile, long j) {
            Intrinsics.checkNotNullParameter(saveFile, "command");
            this.command = saveFile;
            this.generation = j;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AppWebViewModel.Command.SaveFile getCommand() {
            return this.command;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingSave)) {
                return false;
            }
            PendingSave pendingSave = (PendingSave) other;
            return Intrinsics.areEqual(this.command, pendingSave.command) && this.generation == pendingSave.generation;
        }

        public int hashCode() {
            return (this.command.hashCode() * 31) + Long.hashCode(this.generation);
        }

        @NotNull
        public String toString() {
            return "PendingSave(command=" + this.command + ", generation=" + this.generation + ")";
        }
    }

    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$TutorImageRequest;", "", "", "id", "", "generation", "", "maxCount", "<init>", "(Ljava/lang/String;JI)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "()J", "c", "I", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TutorImageRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long generation;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int maxCount;

        public TutorImageRequest(@NotNull String str, long j, int i) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
            this.generation = j;
            this.maxCount = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getMaxCount() {
            return this.maxCount;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TutorImageRequest)) {
                return false;
            }
            TutorImageRequest tutorImageRequest = (TutorImageRequest) other;
            return Intrinsics.areEqual(this.id, tutorImageRequest.id) && this.generation == tutorImageRequest.generation && this.maxCount == tutorImageRequest.maxCount;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + Long.hashCode(this.generation)) * 31) + Integer.hashCode(this.maxCount);
        }

        @NotNull
        public String toString() {
            return "TutorImageRequest(id=" + this.id + ", generation=" + this.generation + ", maxCount=" + this.maxCount + ")";
        }
    }

    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WebPageState.values().length];
            try {
                iArr[WebPageState.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebPageState.RECOVERING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.AppWebFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$onViewCreated$2", f = "AppWebFragment.kt", i = {}, l = {MBSupportMuteAdType.INTERSTITIAL_VIDEO}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppWebFragment.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> starting = AppWebFragment.this.c0().getStarting();
                final AppWebFragment appWebFragment = AppWebFragment.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment.onViewCreated.2.1
                    public final Object a(boolean z, Continuation<? super Unit> continuation) {
                        appWebFragment.Y0(z);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return a(((Boolean) obj2).booleanValue(), continuation);
                    }
                };
                this.label = 1;
                if (starting.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.mathsolvenow.panda.ui.appweb.AppWebFragment$screenReceiver$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.mathsolvenow.panda.ui.appweb.AppWebFragment$backCallback$1] */
    public AppWebFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m170invoke() {
                return this;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, new Function0<ViewModelStoreOwner>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStoreOwner m172invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(AppWebViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m173invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m174invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m175invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return (hasDefaultViewModelProviderFactory2 == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        final Function0<Fragment> function2 = new Function0<Fragment>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m176invoke() {
                return this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(lazyThreadSafetyMode, new Function0<ViewModelStoreOwner>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStoreOwner m177invoke() {
                return (ViewModelStoreOwner) function2.invoke();
            }
        });
        this.tutorVoice = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(TutorVoiceViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m178invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy2).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m179invoke() {
                CreationExtras creationExtras;
                Function0 function3 = function1;
                if (function3 != null && (creationExtras = (CreationExtras) function3.invoke()) != null) {
                    return creationExtras;
                }
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$special$$inlined$viewModels$default$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m171invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return (hasDefaultViewModelProviderFactory2 == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.backCallback = new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$backCallback$1
            {
                super(false);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void handleOnBackPressed() throws NoWhenBranchMatchedException {
                if (this.a.b0().getDestination() == AppWebDestination.TUTOR) {
                    this.a.N0();
                    return;
                }
                WebEngine webEngineD0 = this.a.d0();
                if (webEngineD0 == null || !webEngineD0.canGoBack()) {
                    this.a.G();
                } else {
                    this.a.authRecoveryAttempted = false;
                    webEngineD0.goBack();
                }
            }
        };
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.PickMultipleVisualMedia(10), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.appweb.a1
            public final void onActivityResult(Object obj) {
                AppWebFragment.b1(this.a, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.tutorImagesLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.appweb.b1
            public final void onActivityResult(Object obj) {
                AppWebFragment.a1(this.a, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.tutorImageLauncher = activityResultLauncherRegisterForActivityResult2;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.appweb.c0
            public final void onActivityResult(Object obj) {
                AppWebFragment.Z0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult3, "registerForActivityResult(...)");
        this.tutorCameraLauncher = activityResultLauncherRegisterForActivityResult3;
        this.screenReceiver = new BroadcastReceiver() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$screenReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.SCREEN_OFF")) {
                    this.a.r0(true);
                    this.a.F();
                }
            }
        };
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.appweb.d0
            public final void onActivityResult(Object obj) {
                AppWebFragment.C0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult4, "registerForActivityResult(...)");
        this.paywallLauncher = activityResultLauncherRegisterForActivityResult4;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult5 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.appweb.e0
            public final void onActivityResult(Object obj) {
                AppWebFragment.W(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult5, "registerForActivityResult(...)");
        this.fileChooserLauncher = activityResultLauncherRegisterForActivityResult5;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult6 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.appweb.f0
            public final void onActivityResult(Object obj) {
                AppWebFragment.T0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult6, "registerForActivityResult(...)");
        this.saveFileLauncher = activityResultLauncherRegisterForActivityResult6;
    }

    public static final void C0(AppWebFragment appWebFragment, ActivityResult activityResult) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(activityResult, "result");
        appWebFragment.b0().onPaywallClosed();
        if (appWebFragment.b0().getDestination() != AppWebDestination.TUTOR) {
            appWebFragment.G0(true);
            return;
        }
        Intent data = activityResult.getData();
        if (data == null || (stringExtra = data.getStringExtra("tutorPaymentResult")) == null) {
            stringExtra = "dismissed";
        }
        appWebFragment.J(stringExtra);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit E(AppWebFragment appWebFragment, String str, DocumentMessageGate.Signals signals) throws NoWhenBranchMatchedException {
        BridgeMounter bridge;
        BridgeRuntime runtime;
        BridgeMounter bridge2;
        BridgeRuntime runtime2;
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(signals, "signals");
        RemotePageProtocol remotePageProtocol = appWebFragment.page;
        if (remotePageProtocol != null && (bridge2 = remotePageProtocol.getBridge()) != null && (runtime2 = bridge2.getRuntime()) != null) {
            BridgeRuntime.markBridgeReady$default(runtime2, 0L, 1, null);
        }
        appWebFragment.b0().onBridgeRequest(new AppWebBridge.Request(null, AppWebBridge.Message.BridgeReady.INSTANCE, "bridgeReady", str), appWebFragment.n0(), SystemClock.uptimeMillis());
        if (signals.getPageReady()) {
            RemotePageProtocol remotePageProtocol2 = appWebFragment.page;
            if (remotePageProtocol2 != null && (bridge = remotePageProtocol2.getBridge()) != null && (runtime = bridge.getRuntime()) != null) {
                BridgeRuntime.markPageReady$default(runtime, 0L, 1, null);
            }
            appWebFragment.b0().onBridgeRequest(new AppWebBridge.Request(null, AppWebBridge.Message.PageReady.INSTANCE, "pageReady", str), appWebFragment.n0(), SystemClock.uptimeMillis());
        }
        if (signals.getAuthExpired()) {
            appWebFragment.e0(appWebFragment.b0().onBridgeRequest(new AppWebBridge.Request(null, AppWebBridge.Message.AuthExpired.INSTANCE, "authExpired", str), appWebFragment.n0(), SystemClock.uptimeMillis()));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void H0(AppWebFragment appWebFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        appWebFragment.G0(z);
    }

    public static final boolean J0(AppWebFragment appWebFragment, WebEngine webEngine) {
        return appWebFragment.d0() == webEngine && appWebFragment.binding != null && !appWebFragment.mainFrameFailed && appWebFragment.b0().isSessionValid();
    }

    public static final boolean K0(AppWebFragment appWebFragment, WebEngine webEngine) {
        return appWebFragment.d0() == webEngine && appWebFragment.binding != null && !appWebFragment.mainFrameFailed && appWebFragment.b0().isSessionValid();
    }

    public static final WindowInsetsCompat L(AppWebFragment appWebFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        String strStartUrl;
        Intrinsics.checkNotNullParameter(view, "root");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        appWebFragment.statusBarTop = insets.top;
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        MainActivity activity = appWebFragment.getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
        view.setPadding(insets.left, view.getPaddingTop(), insets.right, appWebFragment.Z() ? RangesKt.coerceAtLeast(i - (mainActivity != null ? mainActivity.getBottomNavigationHeight() : 0), 0) : Math.max(insets.bottom, i));
        WebEngine webEngineD0 = appWebFragment.d0();
        if (webEngineD0 == null || (strStartUrl = webEngineD0.getUrl()) == null) {
            strStartUrl = appWebFragment.b0().startUrl();
        }
        appWebFragment.c1(strStartUrl);
        return windowInsetsCompat;
    }

    public static final boolean N(AppWebFragment appWebFragment, String str) {
        return AppWebUrls.INSTANCE.isSameOrigin(str, appWebFragment.b0().getH5Origin());
    }

    public static final String O(AppWebFragment appWebFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return AppWebUrls.INSTANCE.restorableUrl(str, appWebFragment.b0().getH5Origin());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit O0(AppWebFragment appWebFragment) throws NoWhenBranchMatchedException {
        appWebFragment.G();
        return Unit.INSTANCE;
    }

    public static final boolean P(final AppWebFragment appWebFragment, WebEngine webEngine, final Function0 function0) {
        WebView androidWebView;
        Intrinsics.checkNotNullParameter(webEngine, "engine");
        Intrinsics.checkNotNullParameter(function0, "ready");
        return appWebFragment.b0().isSessionValid() && (androidWebView = webEngine.getAndroidWebView()) != null && AppWebSessions.INSTANCE.prepare(androidWebView, appWebFragment.b0().getSessionUid(), new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.t0
            public final Object invoke() {
                return AppWebFragment.Q(this.a, function0);
            }
        });
    }

    public static final Unit Q(AppWebFragment appWebFragment, Function0 function0) {
        if (appWebFragment.b0().isSessionValid()) {
            function0.invoke();
        } else {
            appWebFragment.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit R(AppWebFragment appWebFragment, WebPageState webPageState) {
        Intrinsics.checkNotNullParameter(webPageState, "state");
        if (appWebFragment.binding != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[webPageState.ordinal()];
            if (i == 1) {
                appWebFragment.X0();
            } else if (i == 2) {
                ProgressBar progressBar = appWebFragment.a0().progressLoading;
                Intrinsics.checkNotNullExpressionValue(progressBar, "progressLoading");
                progressBar.setVisibility(0);
                LinearLayout linearLayout = appWebFragment.a0().layoutError;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutError");
                linearLayout.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit S0(AppWebFragment appWebFragment, Job job, String str, String str2, File file, Throwable th) {
        if (appWebFragment.saveStaging == job) {
            appWebFragment.saveStaging = null;
        }
        if (th instanceof CancellationException) {
            appWebFragment.saveFileInFlight = false;
            AppWebPendingSave appWebPendingSave = new AppWebPendingSave(str, str2);
            Intrinsics.checkNotNull(file);
            appWebFragment.T(appWebPendingSave, file);
        }
        return Unit.INSTANCE;
    }

    public static final void T0(AppWebFragment appWebFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        PendingSave pendingSave = appWebFragment.pendingSave;
        appWebFragment.pendingSave = null;
        Intent data = activityResult.getData();
        Uri data2 = data != null ? data.getData() : null;
        AppWebPendingSave appWebPendingSave = appWebFragment.stagedSave;
        appWebFragment.stagedSave = null;
        if (pendingSave == null && appWebPendingSave != null) {
            appWebFragment.saveFileInFlight = false;
            appWebFragment.H(appWebPendingSave, activityResult.getResultCode(), data2);
            return;
        }
        if (pendingSave == null || !appWebFragment.m0(pendingSave.getGeneration())) {
            appWebFragment.saveFileInFlight = false;
            if (appWebPendingSave != null) {
                U(appWebFragment, appWebPendingSave, null, 2, null);
                return;
            }
            return;
        }
        if (activityResult.getResultCode() == -1 && data2 != null) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), AppWebPendingSave.INSTANCE.getIo(), (CoroutineStart) null, new AppWebFragment$saveFileLauncher$1$3(appWebPendingSave, appWebFragment.requireContext().getApplicationContext(), pendingSave.getCommand(), data2, new WeakReference(appWebFragment), pendingSave, null), 2, (Object) null);
            return;
        }
        appWebFragment.saveFileInFlight = false;
        if (appWebPendingSave != null) {
            U(appWebFragment, appWebPendingSave, null, 2, null);
        }
        appWebFragment.L0(pendingSave, "CANCELLED");
    }

    public static /* synthetic */ void U(AppWebFragment appWebFragment, AppWebPendingSave appWebPendingSave, File file, int i, Object obj) {
        if ((i & 2) != 0) {
            file = KtxKt.getAppContext().getCacheDir();
        }
        appWebFragment.T(appWebPendingSave, file);
    }

    public static final boolean V0(AppWebFragment appWebFragment, LifecycleOwner lifecycleOwner, long j) {
        return appWebFragment.getViewLifecycleOwnerLiveData().getValue() == lifecycleOwner && appWebFragment.m0(j);
    }

    public static final void W(AppWebFragment appWebFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        appWebFragment.fileChooserInFlight = false;
        AppWebDocumentResult<Uri[]> appWebDocumentResult = appWebFragment.fileCallback;
        if (appWebDocumentResult == null) {
            return;
        }
        appWebFragment.fileCallback = null;
        appWebDocumentResult.complete(appWebFragment.X(), appWebFragment.b0().isSessionValid(), appWebFragment.B0(activityResult.getResultCode(), activityResult.getData()));
    }

    public static final Unit W0(Function0 function0, LifecycleOwner lifecycleOwner, AppWebFragment appWebFragment, AppWebViewModel.Command.SaveImage saveImage) {
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return Unit.INSTANCE;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AppWebFragment$saveImage$save$1$1(appWebFragment, function0, saveImage, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long X() {
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer != null) {
            return webPageContainer.getDocumentGeneration();
        }
        return -1L;
    }

    private final DocumentMessageGate Y() {
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer != null) {
            return webPageContainer.getDocumentMessages();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public static final void Z0(AppWebFragment appWebFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        Uri[] uriArrB0 = appWebFragment.B0(activityResult.getResultCode(), activityResult.getData());
        List<? extends Uri> list = uriArrB0 != null ? ArraysKt.toList(uriArrB0) : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        appWebFragment.I(list);
    }

    public static final void a1(AppWebFragment appWebFragment, Uri uri) {
        appWebFragment.I(CollectionsKt.listOfNotNull(uri));
    }

    public static final void b1(AppWebFragment appWebFragment, List list) {
        Intrinsics.checkNotNullParameter(list, "uris");
        appWebFragment.I(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish() {
        S();
        if (!Z()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        MainActivity activity2 = getActivity();
        MainActivity mainActivity = activity2 instanceof MainActivity ? activity2 : null;
        if (mainActivity != null) {
            mainActivity.closeWritingTab(this);
        }
    }

    public static final boolean g0(AppWebFragment appWebFragment, long j) {
        if (appWebFragment.m0(j) && appWebFragment.n0() && !appWebFragment.mainFrameFailed) {
            AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
            WebEngine webEngineD0 = appWebFragment.d0();
            if (appWebUrls.isSameOrigin(webEngineD0 != null ? webEngineD0.getUrl() : null, appWebFragment.b0().getH5Origin())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final Unit h0(AppWebFragment appWebFragment, String str, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(jsonObject, DataSchemeDataSource.SCHEME_DATA);
        WebEngine webEngineD0 = appWebFragment.d0();
        if (webEngineD0 != null) {
            WebEngine.DefaultImpls.evaluateJavascript$default(webEngineD0, WebkitBridgeScripts.INSTANCE.functionCall(str, jsonObject), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit i0(final AppWebFragment appWebFragment, final AppWebBridge.Message.TutorVoice tutorVoice, final long j, final Function0 function0, final Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, V9EventType.Command.DONE);
        boolean zIsGranted = XXPermissions.isGranted(appWebFragment.requireContext(), new String[]{"android.permission.RECORD_AUDIO"});
        final boolean z = !zIsGranted;
        final LifecycleOwner viewLifecycleOwner = appWebFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        appWebFragment.tutorVoicePermission = tutorVoice;
        if (!zIsGranted) {
            k0(appWebFragment, j, tutorVoice, "request");
        }
        XXPermissions.with(appWebFragment.requireActivity()).permission(new String[]{"android.permission.RECORD_AUDIO"}).request(new OnPermissionCallback() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$handleTutorVoice$2$1
            public void onDenied(List<String> permissions, boolean doNotAskAgain) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                AppWebFragment.j0(z, appWebFragment, tutorVoice, viewLifecycleOwner, j, tutorVoice, function0, function1, false);
            }

            public void onGranted(List<String> permissions, boolean allGranted) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                AppWebFragment.j0(z, appWebFragment, tutorVoice, viewLifecycleOwner, j, tutorVoice, function0, function1, allGranted);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void j0(boolean z, AppWebFragment appWebFragment, AppWebBridge.Message.TutorVoice tutorVoice, LifecycleOwner lifecycleOwner, long j, AppWebBridge.Message.TutorVoice tutorVoice2, Function0<Boolean> function0, Function1<? super Boolean, Unit> function1, boolean z2) {
        if (z) {
            k0(appWebFragment, j, tutorVoice2, z2 ? "allow" : "deny");
        }
        if (appWebFragment.tutorVoicePermission != tutorVoice) {
            return;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AppWebFragment$handleTutorVoice$2$completePermission$1(lifecycleOwner, appWebFragment, tutorVoice, function0, function1, z2, null), 3, (Object) null);
    }

    public static final void k0(AppWebFragment appWebFragment, long j, AppWebBridge.Message.TutorVoice tutorVoice, String str) {
        if (appWebFragment.m0(j)) {
            JsonElement jsonObject = new JsonObject();
            jsonObject.addProperty("id", tutorVoice.getId());
            jsonObject.addProperty("event", str);
            WebEngine webEngineD0 = appWebFragment.d0();
            if (webEngineD0 != null) {
                WebEngine.DefaultImpls.evaluateJavascript$default(webEngineD0, WebkitBridgeScripts.INSTANCE.functionCall("__aiTutorNativeBridgeRecordingPermission", jsonObject), null, 2, null);
            }
        }
    }

    public static final Unit q0(AppWebFragment appWebFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "actualUrl");
        appWebFragment.c1(str);
        RemotePageProtocol remotePageProtocol = appWebFragment.page;
        if (remotePageProtocol == null || !remotePageProtocol.configureDocument(appWebFragment.V(str))) {
            throw new IllegalStateException("Check failed.");
        }
        return Unit.INSTANCE;
    }

    public static final void t0(AppWebFragment appWebFragment, Boolean bool) {
        H0(appWebFragment, false, 1, null);
    }

    public static final Unit v0(AppWebFragment appWebFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        appWebFragment.Q0();
        return Unit.INSTANCE;
    }

    public static final void w0(AppWebFragment appWebFragment, View view) {
        appWebFragment.c0().interrupt();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void x0(AppWebFragment appWebFragment, View view) throws NoWhenBranchMatchedException {
        appWebFragment.G();
    }

    public final void A0(AppWebViewModel.Command.OpenTutorPaywall command) {
        if (this.tutorPayment != null) {
            return;
        }
        this.tutorPayment = new TutorPaymentReturn(command.getRequestId(), command.getSource(), b0().getSessionUid(), X(), SystemClock.uptimeMillis());
        try {
            VipBuyMoreAIActivity.Companion companion = VipBuyMoreAIActivity.INSTANCE;
            ActivityResultLauncher<Intent> activityResultLauncher = this.paywallLauncher;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion.startForTutor(activityResultLauncher, contextRequireContext, b0().getDestination().getPaywallFrom());
        } catch (Exception unused) {
            b0().onPaywallClosed();
            J("failed");
        }
    }

    public final Uri[] B0(int resultCode, Intent data) {
        if (resultCode != -1 || data == null) {
            return null;
        }
        ClipData clipData = data.getClipData();
        if (clipData == null || clipData.getItemCount() <= 0) {
            Uri data2 = data.getData();
            if (data2 != null) {
                return new Uri[]{data2};
            }
            return null;
        }
        int itemCount = clipData.getItemCount();
        Uri[] uriArr = new Uri[itemCount];
        for (int i = 0; i < itemCount; i++) {
            Uri uri = clipData.getItemAt(i).getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
            uriArr[i] = uri;
        }
        return uriArr;
    }

    public final void C() {
        if (!Z()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            EdgeToEdgeExtKt.setAppearanceLightStatusBars(fragmentActivityRequireActivity, !this.darkTheme);
        }
        int color = ContextCompat.getColor(requireContext(), Z() ? 2131099818 : 2131099817);
        int color2 = ContextCompat.getColor(requireContext(), 2131099840);
        a0().layoutRoot.setBackgroundColor(color);
        a0().layoutError.setBackgroundColor(color);
        a0().tvError.setTextColor(ContextCompat.getColor(requireContext(), 2131099845));
        a0().btnRetry.setTextColor(color2);
        a0().progressLoading.setProgressTintList(ColorStateList.valueOf(color2));
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer != null) {
            webPageContainer.setBackgroundColor(color);
        }
        E0(color);
    }

    public final void D(WebEngine view) {
        WebPageContainer webPageContainer;
        if (view != d0() || this.mainFrameFailed || (webPageContainer = this.container) == null) {
            return;
        }
        webPageContainer.bindDocumentIdentity("window.__solvelyBridgeNonce || null", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.h0
            public final Object invoke(Object obj, Object obj2) {
                return AppWebFragment.E(this.a, (String) obj, (DocumentMessageGate.Signals) obj2);
            }
        });
    }

    public final void D0(AppWebViewModel.Command.PickTutorImages command) {
        if (this.tutorImageRequest != null || this.fileChooserInFlight) {
            M0(command.getRequestId(), null, "image_picker_busy");
            return;
        }
        this.tutorImageRequest = new TutorImageRequest(command.getRequestId(), X(), command.getMaxCount());
        try {
            AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("Tutor 取图返回");
            if (command.getCamera()) {
                ActivityResultLauncher<Intent> activityResultLauncher = this.tutorCameraLauncher;
                StudySetCreationActivity.Companion companion = StudySetCreationActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                activityResultLauncher.launch(companion.tutorPhotoIntent(contextRequireContext));
            } else {
                PickVisualMediaRequest.Builder orderedSelection = new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).setOrderedSelection(true);
                if (command.getMaxCount() == 1) {
                    this.tutorImageLauncher.launch(orderedSelection.build());
                } else {
                    this.tutorImagesLauncher.launch(orderedSelection.setMaxItems(command.getMaxCount()).build());
                }
            }
        } catch (Exception unused) {
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
            this.tutorImageRequest = null;
            M0(command.getRequestId(), null, "image_picker_unavailable");
        }
    }

    public final void E0(int background) {
        View childAt = a0().titleView.getChildAt(0);
        if (childAt == null) {
            return;
        }
        try {
            ViewTitleBinding viewTitleBindingBind = ViewTitleBinding.bind(childAt);
            Intrinsics.checkNotNull(viewTitleBindingBind);
            viewTitleBindingBind.layoutTitle.setBackgroundColor(background);
            viewTitleBindingBind.titleTextView.setTextColor(ContextCompat.getColor(requireContext(), 2131099844));
            ImageViewCompat.setImageTintList(viewTitleBindingBind.backButton, ColorStateList.valueOf(ContextCompat.getColor(requireContext(), 2131099828)));
        } catch (NullPointerException unused) {
            LogUtils.INSTANCE.warnInfo("AppWebFragment", "title bar layout changed, skip recolor");
        }
    }

    public final void F() {
        AppWebDocumentResult<Boolean> appWebDocumentResult = this.microphoneResult;
        if (appWebDocumentResult != null) {
            appWebDocumentResult.cancel();
        }
        this.microphoneResult = null;
        this.microphoneRequest = null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final void F0() {
        WebEngine webEngineD0 = d0();
        if (webEngineD0 == null) {
            return;
        }
        if (this.authRecoveryAttempted) {
            webEngineD0.stopLoading();
            X0();
            return;
        }
        this.authRecoveryAttempted = true;
        long jX = X();
        String url = webEngineD0.getUrl();
        if (url == null) {
            url = b0().startUrl();
        } else {
            if (!AppWebUrls.INSTANCE.isSameOrigin(url, b0().getH5Origin())) {
                url = null;
            }
            if (url == null) {
                url = b0().startUrl();
            }
        }
        String str = url;
        r0(true);
        webEngineD0.stopLoading();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AppWebFragment$recoverWebSession$1(this, webEngineD0, jX, str, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void G() throws NoWhenBranchMatchedException {
        if (!Z()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        MainActivity activity2 = getActivity();
        MainActivity mainActivity = activity2 instanceof MainActivity ? activity2 : null;
        if (mainActivity != null) {
            mainActivity.openHomePage(4);
        }
    }

    public final void G0(boolean force) {
        Job job = this.membershipRefresh;
        if (job != null && job.isActive()) {
            if (force) {
                this.refreshMembershipAfterCurrent = true;
                return;
            }
            return;
        }
        WebEngine webEngineD0 = d0();
        if (webEngineD0 == null) {
            return;
        }
        long jX = X();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.membershipRefresh = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AppWebFragment$refreshMembership$1(this, webEngineD0, force, jX, null), 3, (Object) null);
    }

    public final void H(AppWebPendingSave save, int resultCode, Uri uri) {
        Context applicationContext = requireContext().getApplicationContext();
        AppWebPendingSave.Companion companion = AppWebPendingSave.INSTANCE;
        File cacheDir = applicationContext.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        File fileStagedFile = companion.stagedFile(cacheDir, save.getStagedName());
        if (fileStagedFile == null) {
            return;
        }
        if (resultCode == -1 && uri != null && Intrinsics.areEqual(AppWebSessions.INSTANCE.currentUid(), save.getUid())) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), companion.getIo(), (CoroutineStart) null, new AppWebFragment$completeRestoredSave$1(fileStagedFile, applicationContext, uri, null), 2, (Object) null);
        } else {
            U(this, save, null, 2, null);
        }
    }

    public final void I(List<? extends Uri> uris) {
        TutorImageRequest tutorImageRequest = this.tutorImageRequest;
        if (tutorImageRequest == null) {
            return;
        }
        if (!m0(tutorImageRequest.getGeneration()) || this.mainFrameFailed) {
            this.tutorImageRequest = null;
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AppWebFragment$completeTutorImages$1(this, uris, tutorImageRequest, null), 3, (Object) null);
    }

    public final WebPageExtension I0(final WebEngine engine) {
        MessageBridgeMounter messageBridgeMounter = new MessageBridgeMounter(engine, b0().getH5Origin(), "pocHybridCall", new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.y0
            public final Object invoke() {
                return Boolean.valueOf(AppWebFragment.J0(this.a, engine));
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.z0
            public final Object invoke() {
                return Boolean.valueOf(AppWebFragment.K0(this.a, engine));
            }
        }, new AppWebFragment$remoteProtocol$mount$3(this));
        RemotePageProtocol remotePageProtocol = new RemotePageProtocol(messageBridgeMounter, new NativeResourceProxy(AppWebContainerOptions.INSTANCE.network(b0().getH5Origin())));
        this.page = remotePageProtocol;
        return new AppWebFragment$remoteProtocol$1(this, remotePageProtocol, engine, messageBridgeMounter);
    }

    public final void J(String result) {
        String strComplete;
        RemotePageProtocol remotePageProtocol;
        TutorPaymentReturn tutorPaymentReturn = this.tutorPayment;
        if (tutorPaymentReturn == null) {
            return;
        }
        this.tutorPayment = null;
        if (!b0().isSessionValid() || (strComplete = tutorPaymentReturn.complete(b0().getSessionUid(), X(), SystemClock.uptimeMillis(), result)) == null || (remotePageProtocol = this.page) == null) {
            return;
        }
        RemotePageProtocol.send$default(remotePageProtocol, strComplete, BridgeReadiness.PAGE, null, 4, null);
    }

    public final void K() {
        ViewCompat.setOnApplyWindowInsetsListener(a0().layoutRoot, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.appweb.s0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AppWebFragment.L(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(a0().layoutRoot);
    }

    public final void L0(PendingSave request, String errorCode) {
        WebEngine webEngineD0;
        String requestId;
        JsonObject jsonObject;
        if (isAdded() && (webEngineD0 = d0()) != null && m0(request.getGeneration()) && AppWebUrls.INSTANCE.isSameOrigin(webEngineD0.getUrl(), b0().getH5Origin()) && (requestId = request.getCommand().getRequestId()) != null) {
            String str = null;
            if (errorCode == null) {
                jsonObject = new JsonObject();
                jsonObject.addProperty("saved", Boolean.TRUE);
            } else {
                jsonObject = null;
            }
            RemotePageProtocol remotePageProtocol = this.page;
            if (remotePageProtocol != null) {
                AppWebBridge appWebBridge = AppWebBridge.INSTANCE;
                if (errorCode != null) {
                    str = Intrinsics.areEqual(errorCode, "CANCELLED") ? "Save cancelled" : "Could not save document";
                }
                RemotePageProtocol.send$default(remotePageProtocol, appWebBridge.replyScript(requestId, jsonObject, errorCode, str), BridgeReadiness.BRIDGE, null, 4, null);
            }
        }
    }

    public final void M() {
        String str;
        if (this.container != null) {
            return;
        }
        AppWebDestination destination = b0().getDestination();
        if (destination.getIsWriting()) {
            str = "writing";
        } else if (destination == AppWebDestination.TUTOR) {
            str = "whiteboard";
        } else {
            str = destination == AppWebDestination.MINI_GAMES ? "mini_games" : "web_link";
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        WebPageContainer webPageContainer = new WebPageContainer(contextRequireContext, viewLifecycleOwner, new WebEngineSettings(AppConstantInfo.INSTANCE.isDebug(), false, false, destination != AppWebDestination.TUTOR, 0, false, Integer.valueOf(ContextCompat.getColor(requireContext(), 2131099817)), 54, null), null, AppWebRenderHealth.INSTANCE.monitoring(str, b0().getH5Origin(), new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.o0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppWebFragment.N(this.a, (String) obj));
            }
        }), new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.p0
            public final Object invoke(Object obj) {
                return AppWebFragment.O(this.a, (String) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.q0
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AppWebFragment.P(this.a, (WebEngine) obj, (Function0) obj2));
            }
        }, new AppWebFragment$createWebView$host$4(this), new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.r0
            public final Object invoke(Object obj) {
                return AppWebFragment.R(this.a, (WebPageState) obj);
            }
        }, 8, null);
        this.container = webPageContainer;
        webPageContainer.setVisible(!isHidden());
        a0().layoutWebContainer.addView(webPageContainer.getView(), new ViewGroup.LayoutParams(-1, -1));
        webPageContainer.start();
    }

    public final void M0(String requestId, JsonObject data, String errorCode) {
        int i;
        Object obj;
        JsonObject jsonObject;
        String str;
        String str2;
        RemotePageProtocol remotePageProtocol = this.page;
        if (remotePageProtocol != null) {
            AppWebBridge appWebBridge = AppWebBridge.INSTANCE;
            if (data != null) {
                i = 12;
                obj = null;
                str2 = null;
                str = null;
                jsonObject = data;
            } else {
                i = 10;
                obj = null;
                jsonObject = null;
                str = null;
                str2 = errorCode;
            }
            RemotePageProtocol.send$default(remotePageProtocol, AppWebBridge.replyScript$default(appWebBridge, requestId, jsonObject, str2, str, i, obj), BridgeReadiness.BRIDGE, null, 4, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void N0() throws NoWhenBranchMatchedException {
        if (this.tutorBack != null) {
            return;
        }
        WebEngine webEngineD0 = d0();
        if (webEngineD0 == null || this.mainFrameFailed || !Y().isBound() || !AppWebUrls.INSTANCE.isSameOrigin(webEngineD0.getUrl(), b0().getH5Origin())) {
            G();
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TutorBackRequest tutorBackRequest = new TutorBackRequest(string, webEngineD0.getView(), new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.g0
            public final Object invoke() {
                return AppWebFragment.O0(this.a);
            }
        });
        this.tutorBack = tutorBackRequest;
        RemotePageProtocol remotePageProtocol = this.page;
        if (remotePageProtocol == null || !RemotePageProtocol.send$default(remotePageProtocol, TutorNativeBridge.INSTANCE.backScript(tutorBackRequest.getId()), BridgeReadiness.BRIDGE, null, 4, null)) {
            P0(tutorBackRequest.getId(), false);
        } else {
            tutorBackRequest.schedule();
        }
    }

    public final void P0(String backId, boolean handled) {
        TutorBackRequest tutorBackRequest = this.tutorBack;
        if (tutorBackRequest != null) {
            if (!Intrinsics.areEqual(tutorBackRequest.getId(), backId)) {
                tutorBackRequest = null;
            }
            if (tutorBackRequest == null) {
                return;
            }
            this.tutorBack = null;
            tutorBackRequest.resolve(handled);
        }
    }

    public final void Q0() {
        this.authRecoveryAttempted = false;
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer != null) {
            webPageContainer.retry();
        }
    }

    public final void R0(AppWebViewModel.Command.SaveFile command) {
        RemotePageProtocol remotePageProtocol;
        WebEngine webEngineD0 = d0();
        if (webEngineD0 == null) {
            return;
        }
        if ((!b0().getDestination().getIsWriting() && b0().getDestination() != AppWebDestination.TUTOR) || this.saveFileInFlight || !n0() || !b0().isSessionValid() || !AppWebUrls.INSTANCE.isSameOrigin(webEngineD0.getUrl(), b0().getH5Origin())) {
            String requestId = command.getRequestId();
            if (requestId == null || (remotePageProtocol = this.page) == null) {
                return;
            }
            RemotePageProtocol.send$default(remotePageProtocol, AppWebBridge.replyScript$default(AppWebBridge.INSTANCE, requestId, null, "BUSY", null, 10, null), BridgeReadiness.BRIDGE, null, 4, null);
            return;
        }
        PendingSave pendingSave = new PendingSave(command, X());
        this.pendingSave = pendingSave;
        this.saveFileInFlight = true;
        final String sessionUid = b0().getSessionUid();
        final String strNewStagedName = AppWebPendingSave.INSTANCE.newStagedName();
        final File cacheDir = requireContext().getApplicationContext().getCacheDir();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        final Job jobLaunch$default = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AppWebFragment$saveFile$2(this, pendingSave, sessionUid, strNewStagedName, command, cacheDir, null), 3, (Object) null);
        jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.i0
            public final Object invoke(Object obj) {
                return AppWebFragment.S0(this.a, jobLaunch$default, sessionUid, strNewStagedName, cacheDir, (Throwable) obj);
            }
        });
        this.saveStaging = jobLaunch$default;
    }

    public final void S() {
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer != null) {
            webPageContainer.dispose();
        }
        this.container = null;
        l0();
        this.page = null;
    }

    public final void T(AppWebPendingSave save, File cacheDir) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), AppWebPendingSave.INSTANCE.getIo(), (CoroutineStart) null, new AppWebFragment$discardStaged$1(cacheDir, save, null), 2, (Object) null);
    }

    public final void U0(final AppWebViewModel.Command.SaveImage command) {
        if (this.imageSaveInFlight) {
            M0(command.getRequestId(), null, "image_save_busy");
            return;
        }
        final long jX = X();
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) getViewLifecycleOwnerLiveData().getValue();
        if (lifecycleOwner == null) {
            return;
        }
        final Function0 function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.m0
            public final Object invoke() {
                return Boolean.valueOf(AppWebFragment.V0(this.a, lifecycleOwner, jX));
            }
        };
        final Function0 function1 = new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.u0
            public final Object invoke() {
                return AppWebFragment.W0(function0, lifecycleOwner, this, command);
            }
        };
        if (TutorImageStore.INSTANCE.needsLegacyPermission()) {
            XXPermissions.with(requireActivity()).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).request(new OnPermissionCallback() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveImage$1
                public void onDenied(List<String> permissions, boolean doNotAskAgain) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        this.M0(command.getRequestId(), null, "photo_permission_denied");
                    }
                }

                public void onGranted(List<String> permissions, boolean allGranted) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        if (allGranted) {
                            function1.invoke();
                        } else {
                            this.M0(command.getRequestId(), null, "photo_permission_denied");
                        }
                    }
                }
            });
        } else {
            function1.invoke();
        }
    }

    public final String V(String url) {
        String str;
        String strDocumentStartScript = b0().documentStartScript(this.bridgeInstalled, this.darkTheme, Z(), n0(), Float.valueOf(this.statusBarTop / getResources().getDisplayMetrics().density), d1(url));
        if (strDocumentStartScript == null) {
            strDocumentStartScript = "";
        }
        if (b0().getDestination() == AppWebDestination.TUTOR) {
            str = "\n" + TutorNativeBridge.INSTANCE.getScript();
        } else {
            str = "";
        }
        AppBusinessHttpBridge appBusinessHttpBridge = this.businessHttp;
        String strDocumentScript = appBusinessHttpBridge != null ? appBusinessHttpBridge.documentScript() : null;
        return strDocumentStartScript + str + "\n" + (strDocumentScript != null ? strDocumentScript : "");
    }

    public final void X0() {
        this.mainFrameFailed = true;
        ProgressBar progressBar = a0().progressLoading;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressLoading");
        progressBar.setVisibility(8);
        LinearLayout linearLayout = a0().layoutError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutError");
        linearLayout.setVisibility(0);
    }

    public final void Y0(boolean show) {
        ActivityAppWebBinding activityAppWebBinding = this.binding;
        if (activityAppWebBinding == null) {
            return;
        }
        ObjectAnimator objectAnimator = this.tutorVoiceLoadingAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.tutorVoiceLoadingAnimator = null;
        activityAppWebBinding.ivTutorVoiceLoading.setAlpha(1.0f);
        FrameLayout frameLayout = activityAppWebBinding.layoutTutorVoiceLoading;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "layoutTutorVoiceLoading");
        frameLayout.setVisibility(show ? 0 : 8);
        if (show) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityAppWebBinding.ivTutorVoiceLoading, "alpha", 1.0f, 0.4f);
            objectAnimatorOfFloat.setDuration(600L);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.start();
            this.tutorVoiceLoadingAnimator = objectAnimatorOfFloat;
        }
    }

    public final boolean Z() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("embedded");
    }

    public final ActivityAppWebBinding a0() {
        ActivityAppWebBinding activityAppWebBinding = this.binding;
        if (activityAppWebBinding != null) {
            return activityAppWebBinding;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final AppWebViewModel b0() {
        return (AppWebViewModel) this.mViewModel.getValue();
    }

    public final TutorVoiceViewModel c0() {
        return (TutorVoiceViewModel) this.tutorVoice.getValue();
    }

    public final void c1(String url) {
        DocumentMessageGate documentMessages;
        RemotePageProtocol remotePageProtocol;
        boolean zD1 = d1(url);
        LinearLayout linearLayout = a0().layoutRoot;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutRoot");
        linearLayout.setPadding(linearLayout.getPaddingLeft(), zD1 ? 0 : this.statusBarTop, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        a0().progressLoading.setTranslationY(zD1 ? this.statusBarTop : 0.0f);
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer == null || (documentMessages = webPageContainer.getDocumentMessages()) == null || !documentMessages.getIsCommitted() || this.mainFrameFailed || !AppWebUrls.INSTANCE.isSameOrigin(url, b0().getH5Origin()) || (remotePageProtocol = this.page) == null) {
            return;
        }
        remotePageProtocol.send(AppWebPayload.INSTANCE.safeAreaChangeScript(this.statusBarTop / getResources().getDisplayMetrics().density, zD1), BridgeReadiness.NONE, "safeArea");
    }

    public final WebEngine d0() {
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer != null) {
            return webPageContainer.getEngine();
        }
        return null;
    }

    public final boolean d1(String url) {
        AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
        String h5Origin = b0().getH5Origin();
        boolean z = false;
        boolean z2 = b0().getDestination() == AppWebDestination.TUTOR;
        if (Z() && b0().getDestination().getIsWriting()) {
            z = true;
        }
        return appWebUrls.webOwnsTopInset(url, h5Origin, z2, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e0(AppWebViewModel.Command command) throws NoWhenBranchMatchedException {
        Object obj;
        RemotePageProtocol remotePageProtocol;
        if (Intrinsics.areEqual(command, AppWebViewModel.Command.OpenPaywall.INSTANCE)) {
            z0();
            return;
        }
        if (command instanceof AppWebViewModel.Command.OpenTutorPaywall) {
            A0((AppWebViewModel.Command.OpenTutorPaywall) command);
            return;
        }
        if (command instanceof AppWebViewModel.Command.OpenInApp) {
            AppWebActivity.Companion companion = AppWebActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AppWebActivity.Companion.start$default(companion, contextRequireContext, AppWebDestination.LINK, ((AppWebViewModel.Command.OpenInApp) command).getUrl(), null, 8, null);
            return;
        }
        if (command instanceof AppWebViewModel.Command.OpenExternal) {
            y0(((AppWebViewModel.Command.OpenExternal) command).getUrl());
            return;
        }
        if (command instanceof AppWebViewModel.Command.SaveFile) {
            R0((AppWebViewModel.Command.SaveFile) command);
            return;
        }
        if (command instanceof AppWebViewModel.Command.Reply) {
            RemotePageProtocol remotePageProtocol2 = this.page;
            if (remotePageProtocol2 != null) {
                AppWebViewModel.Command.Reply reply = (AppWebViewModel.Command.Reply) command;
                RemotePageProtocol.send$default(remotePageProtocol2, AppWebBridge.replyScript$default(AppWebBridge.INSTANCE, reply.getRequestId(), reply.getData(), null, null, 12, null), BridgeReadiness.BRIDGE, null, 4, null);
                return;
            }
            return;
        }
        if (command instanceof AppWebViewModel.Command.CloseTutor) {
            String requestId = ((AppWebViewModel.Command.CloseTutor) command).getRequestId();
            if (requestId != null && (remotePageProtocol = this.page) != null) {
                RemotePageProtocol.send$default(remotePageProtocol, AppWebBridge.replyScript$default(AppWebBridge.INSTANCE, requestId, new JsonObject(), null, null, 12, null), BridgeReadiness.BRIDGE, null, 4, null);
            }
            G();
            return;
        }
        if (command instanceof AppWebViewModel.Command.ResolveTutorBack) {
            AppWebViewModel.Command.ResolveTutorBack resolveTutorBack = (AppWebViewModel.Command.ResolveTutorBack) command;
            P0(resolveTutorBack.getBackId(), resolveTutorBack.getHandled());
            return;
        }
        if (command instanceof AppWebViewModel.Command.SaveImage) {
            U0((AppWebViewModel.Command.SaveImage) command);
            return;
        }
        if (command instanceof AppWebViewModel.Command.PickTutorImages) {
            D0((AppWebViewModel.Command.PickTutorImages) command);
            return;
        }
        JsonObject jsonObject = null;
        if (command instanceof AppWebViewModel.Command.OpenExternalUrl) {
            AppWebViewModel.Command.OpenExternalUrl openExternalUrl = (AppWebViewModel.Command.OpenExternalUrl) command;
            String requestId2 = openExternalUrl.getRequestId();
            if (y0(openExternalUrl.getUrl())) {
                jsonObject = new JsonObject();
                jsonObject.addProperty("opened", Boolean.TRUE);
                Unit unit = Unit.INSTANCE;
            }
            M0(requestId2, jsonObject, "open_failed");
            return;
        }
        boolean z = false;
        if (command instanceof AppWebViewModel.Command.CopyText) {
            Object systemService = requireContext().getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            if (clipboardManager != null) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Solvely", ((AppWebViewModel.Command.CopyText) command).getText()));
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isSuccess-impl(obj)) {
                    z = true;
                }
            }
            String requestId3 = ((AppWebViewModel.Command.CopyText) command).getRequestId();
            if (z) {
                jsonObject = new JsonObject();
                jsonObject.addProperty("copied", Boolean.TRUE);
                Unit unit2 = Unit.INSTANCE;
            }
            M0(requestId3, jsonObject, "copy_failed");
            return;
        }
        if (command instanceof AppWebViewModel.Command.ReplyError) {
            RemotePageProtocol remotePageProtocol3 = this.page;
            if (remotePageProtocol3 != null) {
                AppWebViewModel.Command.ReplyError replyError = (AppWebViewModel.Command.ReplyError) command;
                RemotePageProtocol.send$default(remotePageProtocol3, AppWebBridge.replyScript$default(AppWebBridge.INSTANCE, replyError.getRequestId(), null, replyError.getCode(), "Request failed", 2, null), BridgeReadiness.BRIDGE, null, 4, null);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(command, AppWebViewModel.Command.AuthExpired.INSTANCE)) {
            F0();
            return;
        }
        if (Intrinsics.areEqual(command, AppWebViewModel.Command.Close.INSTANCE)) {
            G();
            return;
        }
        if (!Intrinsics.areEqual(command, AppWebViewModel.Command.GoBack.INSTANCE)) {
            if (!Intrinsics.areEqual(command, AppWebViewModel.Command.None.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        WebEngine webEngineD0 = d0();
        if (webEngineD0 != null) {
            if (!webEngineD0.canGoBack()) {
                G();
            } else {
                this.authRecoveryAttempted = false;
                webEngineD0.goBack();
            }
        }
    }

    public final void f0(final AppWebBridge.Message.TutorVoice message) {
        if (b0().getDestination() != AppWebDestination.TUTOR) {
            return;
        }
        final long jX = X();
        final Function0<Boolean> function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.j0
            public final Object invoke() {
                return Boolean.valueOf(AppWebFragment.g0(this.a, jX));
            }
        };
        if (((Boolean) function0.invoke()).booleanValue()) {
            String action = message.getAction();
            int iHashCode = action.hashCode();
            if (iHashCode == -1018136561) {
                if (action.equals("stopRecording")) {
                    c0().stop(message.getId());
                }
            } else if (iHashCode == 639215535) {
                if (action.equals("startRecording")) {
                    c0().start(message.getId(), b0().getSessionUid(), function0, new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return AppWebFragment.h0(this.a, (String) obj, (JsonObject) obj2);
                        }
                    }, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.l0
                        public final Object invoke(Object obj) {
                            return AppWebFragment.i0(this.a, message, jX, function0, (Function1) obj);
                        }
                    });
                }
            } else if (iHashCode == 1254365335 && action.equals("cancelRecording")) {
                AppWebBridge.Message.TutorVoice tutorVoice = this.tutorVoicePermission;
                if (Intrinsics.areEqual(tutorVoice != null ? tutorVoice.getId() : null, message.getId())) {
                    this.tutorVoicePermission = null;
                }
                c0().cancel(message.getId());
            }
        }
    }

    public final void l0() {
        AppBusinessHttpBridge appBusinessHttpBridge = this.businessHttp;
        if (appBusinessHttpBridge != null) {
            appBusinessHttpBridge.reset();
        }
        this.tutorVoicePermission = null;
        c0().resetDocument();
        this.tutorPayment = null;
        TutorBackRequest tutorBackRequest = this.tutorBack;
        if (tutorBackRequest != null) {
            tutorBackRequest.cancel();
        }
        this.tutorBack = null;
        this.pendingMembership = null;
        AppWebDocumentResult<Uri[]> appWebDocumentResult = this.fileCallback;
        if (appWebDocumentResult != null) {
            appWebDocumentResult.cancel();
        }
        this.fileCallback = null;
        F();
        this.pendingSave = null;
    }

    public final boolean m0(long generation) {
        FragmentActivity activity;
        return isAdded() && this.binding != null && ((activity = getActivity()) == null || !activity.isFinishing()) && AppWebPlatformPolicy.INSTANCE.sameDocument(generation, X(), b0().isSessionValid());
    }

    public final boolean n0() {
        FragmentActivity activity;
        if (isAdded() && this.binding != null && (((activity = getActivity()) == null || !activity.isFinishing()) && !isHidden() && getViewLifecycleOwner().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED))) {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("keyguard") : null;
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
                return true;
            }
        }
        return false;
    }

    public final void o0(PendingSave request) {
        AppWebViewModel.Command.SaveFile command = request.getCommand();
        try {
            Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(command.getMimeType());
            intent.putExtra("android.intent.extra.TITLE", command.getFileName());
            AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("Web 容器保存文档返回");
            this.saveFileLauncher.launch(intent);
        } catch (Exception e) {
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
            this.pendingSave = null;
            this.saveFileInFlight = false;
            AppWebPendingSave appWebPendingSave = this.stagedSave;
            if (appWebPendingSave != null) {
                U(this, appWebPendingSave, null, 2, null);
            }
            this.stagedSave = null;
            LogUtils.INSTANCE.warnInfo("AppWebFragment", "document picker unavailable: " + e.getClass().getSimpleName());
            L0(request, "UNAVAILABLE");
        }
    }

    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        String strThemeChangeScript;
        RemotePageProtocol remotePageProtocol;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zIsDarkMode = appearanceManager.isDarkMode(contextRequireContext);
        if (zIsDarkMode == this.darkTheme) {
            return;
        }
        this.darkTheme = zIsDarkMode;
        C();
        if (d0() == null || (strThemeChangeScript = b0().themeChangeScript(zIsDarkMode)) == null || (remotePageProtocol = this.page) == null) {
            return;
        }
        remotePageProtocol.send(strThemeChangeScript, BridgeReadiness.BRIDGE, "theme");
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.stagedSave = AppWebPendingSave.INSTANCE.restore(savedInstanceState);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ActivityAppWebBinding activityAppWebBindingInflate = ActivityAppWebBinding.inflate(inflater, container, false);
        this.binding = activityAppWebBindingInflate;
        View root = activityAppWebBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        Job job = this.saveStaging;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.saveStaging = null;
        try {
            Result.Companion companion = Result.Companion;
            requireContext().unregisterReceiver(this.screenReceiver);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.refreshMembershipAfterCurrent = false;
        Job job2 = this.membershipRefresh;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.membershipRefresh = null;
        S();
        Y0(false);
        this.binding = null;
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer != null) {
            webPageContainer.setVisible(!hidden);
        }
        setEnabled(!hidden && n0());
        if (this.binding != null) {
            r0(!n0());
        }
    }

    public void onPause() {
        FragmentActivity activity;
        WindowInsetsControllerCompat windowInsetsController;
        setEnabled(false);
        View view = getView();
        if (view != null && (windowInsetsController = ViewCompat.getWindowInsetsController(view)) != null) {
            windowInsetsController.hide(WindowInsetsCompat.Type.ime());
        }
        F();
        if (Z()) {
            b0().refreshPurchaseInfoOnLeave();
        }
        if (this.tutorVoicePermission == null || isHidden() || ((activity = getActivity()) != null && activity.isFinishing())) {
            r0(true);
        }
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        if (Z()) {
            b0().onTabVisible();
        }
        if (d0() == null || b0().isSessionValid()) {
            return;
        }
        LogUtils.INSTANCE.debugInfo("AppWebFragment", "account changed while away, close");
        finish();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        AppWebPendingSave appWebPendingSave = this.stagedSave;
        if (appWebPendingSave != null) {
            appWebPendingSave.save(outState);
        }
    }

    public void onStop() {
        FragmentActivity activity;
        F();
        if (this.tutorVoicePermission != null) {
            r0(true);
        }
        super.onStop();
        if (Z() || (activity = getActivity()) == null || !activity.isFinishing()) {
            return;
        }
        b0().refreshPurchaseInfoOnLeave();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        AppWebDestination.Companion companion = AppWebDestination.INSTANCE;
        Bundle arguments = getArguments();
        AppWebDestination appWebDestinationFromName = companion.fromName(arguments != null ? arguments.getString("destination") : null);
        if (Z()) {
            Bundle arguments2 = getArguments();
            String string = arguments2 != null ? arguments2.getString("tabUid") : null;
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (!Intrinsics.areEqual(string, currentUser != null ? currentUser.getUid() : null)) {
                finish();
                return;
            }
        }
        if (appWebDestinationFromName != null) {
            AppWebViewModel appWebViewModelB0 = b0();
            Bundle arguments3 = getArguments();
            String string2 = arguments3 != null ? arguments3.getString("url") : null;
            Bundle arguments4 = getArguments();
            if (appWebViewModelB0.init(appWebDestinationFromName, string2, arguments4 != null ? arguments4.getString("entry") : null)) {
                AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                this.darkTheme = appearanceManager.isDarkMode(contextRequireContext);
                if (!Z()) {
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    EdgeToEdgeExtKt.setAppearanceLightStatusBars(fragmentActivityRequireActivity, !this.darkTheme);
                }
                if (Z()) {
                    TitleView titleView = a0().titleView;
                    Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
                    titleView.setVisibility(8);
                }
                K();
                if (appWebDestinationFromName == AppWebDestination.TUTOR) {
                    TitleView titleView2 = a0().titleView;
                    Intrinsics.checkNotNullExpressionValue(titleView2, "titleView");
                    titleView2.setVisibility(8);
                    a0().btnTutorVoiceCancel.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.appweb.v0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            AppWebFragment.w0(this.a, view2);
                        }
                    });
                    LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
                }
                TitleView titleView3 = a0().titleView;
                String string3 = appWebDestinationFromName.getInjectsAppData() ? getString(appWebDestinationFromName.getTitleRes()) : "";
                Intrinsics.checkNotNull(string3);
                titleView3.setText(string3);
                a0().titleView.setBackClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.appweb.w0
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws NoWhenBranchMatchedException {
                        AppWebFragment.x0(this.a, view2);
                    }
                });
                AppCompatTextView appCompatTextView = a0().btnRetry;
                Intrinsics.checkNotNullExpressionValue(appCompatTextView, "btnRetry");
                ViewExtKt.clickNoRepeat$default(appCompatTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.x0
                    public final Object invoke(Object obj) {
                        return AppWebFragment.v0(this.a, (View) obj);
                    }
                }, 1, null);
                OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
                LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                onBackPressedDispatcher.addCallback(viewLifecycleOwner2, this.backCallback);
                s0();
                getViewLifecycleOwner().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment.onViewCreated.5
                    public void onResume(LifecycleOwner owner) {
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        if (AppWebFragment.this.b0().isSessionValid()) {
                            setEnabled(AppWebFragment.this.n0());
                            AppWebFragment appWebFragment = AppWebFragment.this;
                            appWebFragment.r0(!appWebFragment.n0());
                            Pair pair = AppWebFragment.this.pendingMembership;
                            if (pair != null) {
                                AppWebFragment appWebFragment2 = AppWebFragment.this;
                                long jLongValue = ((Number) pair.component1()).longValue();
                                String str = (String) pair.component2();
                                appWebFragment2.pendingMembership = null;
                                if (appWebFragment2.m0(jLongValue)) {
                                    appWebFragment2.p0(str);
                                }
                            }
                        }
                    }
                });
                ContextCompat.registerReceiver(requireContext(), this.screenReceiver, new IntentFilter("android.intent.action.SCREEN_OFF"), 4);
                M();
                C();
                return;
            }
        }
        LogUtils.INSTANCE.warnInfo("AppWebFragment", "invalid destination or not logged in, close");
        finish();
    }

    public final void p0(String url) {
        int statusBarHeight;
        Insets insets;
        if (d0() == null) {
            return;
        }
        if (!b0().isSessionValid()) {
            finish();
            return;
        }
        this.mainFrameFailed = false;
        LinearLayout linearLayout = a0().layoutError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutError");
        linearLayout.setVisibility(8);
        b0().onDocumentNavigation();
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(a0().layoutRoot);
        if (rootWindowInsets == null || (insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout())) == null) {
            NotchModeUtil notchModeUtil = NotchModeUtil.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            statusBarHeight = notchModeUtil.getStatusBarHeight(contextRequireContext);
        } else {
            statusBarHeight = insets.top;
        }
        this.statusBarTop = statusBarHeight;
        float f = statusBarHeight / getResources().getDisplayMetrics().density;
        boolean zD1 = d1(url);
        c1(url);
        AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
        if (appWebUrls.isSameOrigin(url, b0().getH5Origin())) {
            url = appWebUrls.withAppAppearance(url, this.darkTheme, f, zD1);
        }
        String strWithAppPresentation = appWebUrls.withAppPresentation(url, Z(), b0().getDestination().getInjectsAppData());
        WebPageContainer webPageContainer = this.container;
        if (webPageContainer == null || !webPageContainer.load(strWithAppPresentation, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.b0
            public final Object invoke(Object obj) {
                return AppWebFragment.q0(this.a, (String) obj);
            }
        })) {
            X0();
        }
    }

    public final void r0(boolean hidden) {
        RemotePageProtocol remotePageProtocol;
        if (hidden) {
            this.tutorVoicePermission = null;
            c0().interrupt();
            Y0(false);
        } else if (b0().getDestination() == AppWebDestination.TUTOR) {
            TutorVoiceViewModel.prepare$default(c0(), false, 1, null);
        }
        WebEngine webEngineD0 = d0();
        if (webEngineD0 == null || this.mainFrameFailed || !b0().isSessionValid() || !AppWebUrls.INSTANCE.isSameOrigin(webEngineD0.getUrl(), b0().getH5Origin()) || (remotePageProtocol = this.page) == null) {
            return;
        }
        remotePageProtocol.send(AppWebPlatformPolicy.INSTANCE.visibilityScript(hidden, b0().getDestination() == AppWebDestination.TUTOR), BridgeReadiness.BRIDGE, "visibility");
    }

    public final void s0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AppWebFragment$observeAccountAndMembership$1(this, null), 3, (Object) null);
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(getViewLifecycleOwner(), new Observer() { // from class: com.mathsolvenow.panda.ui.appweb.n0
            public final void onChanged(Object obj) {
                AppWebFragment.t0(this.a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void u0(String raw, BridgeRuntime runtime) throws NoWhenBranchMatchedException {
        WebEngine webEngineD0;
        try {
            AppWebBridge appWebBridge = AppWebBridge.INSTANCE;
            AppWebBridge.Request request = appWebBridge.parseRequest(raw);
            String documentNonce = request.getDocumentNonce();
            if (documentNonce == null) {
                return;
            }
            if (Y().isBound()) {
                if (Y().accepts(documentNonce)) {
                    AppWebBridge.Message message = request.getMessage();
                    AppWebBridge.Message.TutorVoice tutorVoice = message instanceof AppWebBridge.Message.TutorVoice ? (AppWebBridge.Message.TutorVoice) message : null;
                    if (tutorVoice != null) {
                        f0(tutorVoice);
                        return;
                    } else {
                        AppWebBridge.routeRuntimeMessage$default(appWebBridge, request, runtime, 0L, 4, null);
                        e0(b0().onBridgeRequest(request, n0(), SystemClock.uptimeMillis()));
                        return;
                    }
                }
                return;
            }
            if ((request.getMessage() instanceof AppWebBridge.Message.BridgeReady) && (webEngineD0 = d0()) != null) {
                D(webEngineD0);
            }
            if (request.getMessage() instanceof AppWebBridge.Message.PageReady) {
                Y().rememberPageReady(documentNonce);
            } else if (request.getMessage() instanceof AppWebBridge.Message.AuthExpired) {
                Y().rememberAuthExpired(documentNonce);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.warnInfo("AppWebFragment", "bridge message failed: " + e.getClass().getSimpleName());
        }
    }

    public final boolean y0(String url) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addCategory("android.intent.category.BROWSABLE"));
            return true;
        } catch (ActivityNotFoundException unused) {
            LogUtils.INSTANCE.warnInfo("AppWebFragment", "no activity for external url");
            return false;
        } catch (SecurityException e) {
            LogUtils.INSTANCE.warnInfo("AppWebFragment", "external url blocked by target app: " + e.getMessage());
            return false;
        }
    }

    public final void z0() {
        try {
            VipBuyMoreAIActivity.Companion companion = VipBuyMoreAIActivity.INSTANCE;
            ActivityResultLauncher<Intent> activityResultLauncher = this.paywallLauncher;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            VipBuyMoreAIActivity.Companion.start$default(companion, (ActivityResultLauncher) activityResultLauncher, contextRequireContext, b0().getDestination().getPaywallFrom(), false, 8, (Object) null);
        } catch (Exception e) {
            LogUtils.INSTANCE.warnInfo("AppWebFragment", "open paywall failed: " + e.getMessage());
            b0().onPaywallClosed();
        }
    }
}
