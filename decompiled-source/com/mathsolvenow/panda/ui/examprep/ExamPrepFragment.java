package com.mathsolvenow.panda.ui.examprep;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.WithLifecycleStateKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.webkit.WebViewFeature;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseVbFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import com.mathsolvenow.panda.app.web.WebkitBridgeScripts;
import com.mathsolvenow.panda.databinding.FragmentExamPrepBinding;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.main.history.HistorySelectionActivity;
import com.mathsolvenow.panda.ui.main.home.NewHomeViewModel;
import com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.ui.vip.VipBuySheet;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineChromeClient;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b*\u0004\u0096\u0001\u0099\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002«\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u001f\u0010 \u001a\u00020\u00062\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\n (*\u0004\u0018\u00010\u001e0\u001e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b+\u0010%J-\u00100\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0005J\u0019\u00108\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\b¢\u0006\u0004\b;\u0010\u000bJ\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0005J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\rH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0005R\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010MR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010TR\u0016\u0010e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010TR\u0018\u0010g\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010QR\u0018\u0010i\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010QR\u0018\u0010k\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010QR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010MR$\u0010u\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR$\u0010y\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010MR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010\u0080\u0001R\u0019\u0010\u0082\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010QR\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010MR\u001e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010TR\u001b\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001a\u0010\u008d\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010TR'\u0010\u0093\u0001\u001a\u0013\u0012\u000e\u0012\f (*\u0005\u0018\u00010\u0091\u00010\u0091\u00010\u0090\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0092\u0001R(\u0010\u0095\u0001\u001a\u0013\u0012\u000e\u0012\f (*\u0005\u0018\u00010\u0091\u00010\u0091\u00010\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R\u0017\u0010\u0098\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010\u0097\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010 \u0001\u001a\u00020\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u009e\u0001R\u0017\u0010£\u0001\u001a\u00020\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001a\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010¦\u0001R\u0016\u0010©\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010\u000fR\u0016\u0010ª\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u000f¨\u0006¬\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbFragment;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentExamPrepBinding;", "<init>", "()V", "", "u", "", "raw", "J", "(Ljava/lang/String;)V", "K", "", "B", "()Z", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "action", "W", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;)Z", "Q", "T", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mayOpenPaywall", CampaignEx.JSON_KEY_AD_R, "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;Z)V", "z", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c0", "", "Landroid/net/Uri;", "values", "t", "([Landroid/net/Uri;)V", "Lcom/google/gson/JsonObject;", "request", "X", "(Lcom/google/gson/JsonObject;)V", "Ljava/io/File;", "file", "kotlin.jvm.PlatformType", "A", "(Ljava/io/File;)Landroid/net/Uri;", "b0", "id", "Lcom/google/gson/JsonElement;", DataSchemeDataSource.SCHEME_DATA, "error", "U", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;)V", "d0", "finish", "O", "y", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "intent", "requestNavigation", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onResume", "onPause", "hidden", "onHiddenChanged", "(Z)V", "onDestroyView", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", "a", "Lkotlin/Lazy;", "D", "()Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", VipBuyMoreAIActivity.FROM_HOME, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "navigationId", "Lkotlinx/coroutines/Job;", "c", "Lkotlinx/coroutines/Job;", "navigationTimeout", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "sheetReady", "e", "awaitingDecision", "f", "nonce", "Lcom/mathsolvenow/panda/app/web/PackagedH5Page;", "g", "Lcom/mathsolvenow/panda/app/web/PackagedH5Page;", AppWebPayload.PRESENTATION_PAGE, "", "h", "Ljava/lang/Integer;", "statusColor", "i", "closing", "j", "busy", CampaignEx.JSON_KEY_AD_K, "preparing", "l", "accessJob", "m", "refreshing", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepPending;", "n", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepPending;", V9EventType.Command.PENDING, "o", "paywallDocument", "Lkotlin/Pair;", TtmlNode.TAG_P, "Lkotlin/Pair;", "studyGuideGrant", "Landroid/webkit/ValueCallback;", CampaignEx.JSON_KEY_AD_Q, "Landroid/webkit/ValueCallback;", "fileCallback", "filePage", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRequests;", "s", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRequests;", "requests", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "materials", "selectionId", "v", "selectionJob", "w", "selectionFailure", "", "x", "Ljava/util/Set;", "consumedSelections", "externalFileInFlight", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$HistorySelectionRequest;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$HistorySelectionRequest;", "historySelection", "historyPickerInFlight", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "Landroidx/activity/result/ActivityResultLauncher;", "historyPicker", "C", "picker", "com/mathsolvenow/panda/ui/examprep/ExamPrepFragment$epChromeClient$1", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$epChromeClient$1;", "epChromeClient", "com/mathsolvenow/panda/ui/examprep/ExamPrepFragment$backCallback$1", "E", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$backCallback$1;", "backCallback", "H", "()Lcom/mathsolvenow/panda/databinding/FragmentExamPrepBinding;", "viewBinding", "binding", "G", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "model", "Landroid/webkit/WebView;", "I", "()Landroid/webkit/WebView;", "web", "F", "loaded", "loadFailed", "HistorySelectionRequest", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,661:1\n172#2,9:662\n1#3:671\n256#4,2:672\n256#4,2:687\n256#4,2:689\n84#5,2:674\n154#5,8:676\n87#5:684\n12434#6,2:685\n*S KotlinDebug\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment\n*L\n60#1:662,9\n306#1:672,2\n179#1:687,2\n180#1:689,2\n407#1:674,2\n407#1:676,8\n407#1:684\n463#1:685,2\n*E\n"})
public final class ExamPrepFragment extends BaseVbFragment<ExamPrepViewModel, FragmentExamPrepBinding> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public boolean historyPickerInFlight;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> historyPicker;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> picker;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final ExamPrepFragment$epChromeClient$1 epChromeClient;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final ExamPrepFragment$backCallback$1 backCallback;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy home;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String navigationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Job navigationTimeout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean sheetReady;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean awaitingDecision;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String nonce;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public PackagedH5Page page;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Integer statusColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean closing;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean busy;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Job preparing;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Job accessJob;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Job refreshing;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ExamPrepPending pending;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String paywallDocument;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Pair<String, String> studyGuideGrant;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public ValueCallback<Uri[]> fileCallback;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public String filePage;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public ExamPrepRequests requests;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public ExamPrepMaterials materials;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public String selectionId;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Job selectionJob;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String selectionFailure;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Set<String> consumedSelections;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public boolean externalFileInFlight;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @Nullable
    public HistorySelectionRequest historySelection;

    /* JADX INFO: compiled from: ExamPrepFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$HistorySelectionRequest;", "", "", "id", VipBuySheet.DOCUMENT_KEY, AppWebPayload.PRESENTATION_PAGE, "uid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HistorySelectionRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String document;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String page;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        public HistorySelectionRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, VipBuySheet.DOCUMENT_KEY);
            Intrinsics.checkNotNullParameter(str3, AppWebPayload.PRESENTATION_PAGE);
            Intrinsics.checkNotNullParameter(str4, "uid");
            this.id = str;
            this.document = str2;
            this.page = str3;
            this.uid = str4;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDocument() {
            return this.document;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPage() {
            return this.page;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistorySelectionRequest)) {
                return false;
            }
            HistorySelectionRequest historySelectionRequest = (HistorySelectionRequest) other;
            return Intrinsics.areEqual(this.id, historySelectionRequest.id) && Intrinsics.areEqual(this.document, historySelectionRequest.document) && Intrinsics.areEqual(this.page, historySelectionRequest.page) && Intrinsics.areEqual(this.uid, historySelectionRequest.uid);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.document.hashCode()) * 31) + this.page.hashCode()) * 31) + this.uid.hashCode();
        }

        @NotNull
        public String toString() {
            return "HistorySelectionRequest(id=" + this.id + ", document=" + this.document + ", page=" + this.page + ", uid=" + this.uid + ")";
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$onResume$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$onResume$1", f = "ExamPrepFragment.kt", i = {}, l = {615}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExamPrepFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExamPrepFragment examPrepFragment = ExamPrepFragment.this;
                this.label = 1;
                if (examPrepFragment.T(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$requestNavigation$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$requestNavigation$1", f = "ExamPrepFragment.kt", i = {}, l = {574, 577, 578}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExamPrepFragment.this.new AnonymousClass1(this.$id, continuation);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:20:0x0056
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 65000(0xfde8, double:3.21143E-319)
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L28
                if (r1 == r6) goto L24
                if (r1 == r5) goto L20
                if (r1 != r4) goto L18
                kotlin.ResultKt.throwOnFailure(r9)
                goto L82
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L20:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L4a
            L24:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L34
            L28:
                kotlin.ResultKt.throwOnFailure(r9)
                r8.label = r6
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r2, r8)
                if (r9 != r0) goto L34
                return r0
            L34:
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.this
                java.lang.String r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$getNavigationId$p(r9)
                java.lang.String r1 = r8.$id
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
                if (r9 == 0) goto L82
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.this
                boolean r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$getAwaitingDecision$p(r9)
                if (r9 == 0) goto L82
            L4a:
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.this
                java.lang.String r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$getNavigationId$p(r9)
                java.lang.String r1 = r8.$id
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
                if (r9 == 0) goto L6b
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.this
                boolean r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$getAwaitingDecision$p(r9)
                if (r9 == 0) goto L6b
                r8.label = r5
                r6 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
                if (r9 != r0) goto L4a
                return r0
            L6b:
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.this
                java.lang.String r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$getNavigationId$p(r9)
                java.lang.String r1 = r8.$id
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
                if (r9 == 0) goto L82
                r8.label = r4
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r2, r8)
                if (r9 != r0) goto L82
                return r0
            L82:
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.this
                java.lang.String r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$getNavigationId$p(r9)
                java.lang.String r0 = r8.$id
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
                if (r9 == 0) goto L9c
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r9 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.this
                r0 = 0
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$setNavigationId$p(r9, r0)
                r9 = 2131952423(0x7f130327, float:1.9541288E38)
                com.blankj.utilcode.util.ToastUtils.showShort(r9)
            L9c:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$epChromeClient$1] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$backCallback$1] */
    public ExamPrepFragment() {
        final Function0 function0 = null;
        this.home = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(NewHomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m190invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m191invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m192invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.nonce = string;
        this.consumedSelections = new LinkedHashSet();
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.examprep.a
            public final void onActivityResult(Object obj) {
                ExamPrepFragment.L(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.historyPicker = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.examprep.b
            public final void onActivityResult(Object obj) {
                ExamPrepFragment.P(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.picker = activityResultLauncherRegisterForActivityResult2;
        this.epChromeClient = new WebEngineChromeClient() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$epChromeClient$1
            @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
            public void onPermissionRequest(PermissionRequest permissionRequest) {
                WebEngineChromeClient.DefaultImpls.onPermissionRequest(this, permissionRequest);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
            public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
                WebEngineChromeClient.DefaultImpls.onPermissionRequestCanceled(this, permissionRequest);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
            public void onProgressChanged(WebEngine webEngine, int i) {
                WebEngineChromeClient.DefaultImpls.onProgressChanged(this, webEngine, i);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
            public void onReceivedTitle(WebEngine webEngine, String str) {
                WebEngineChromeClient.DefaultImpls.onReceivedTitle(this, webEngine, str);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineChromeClient
            public boolean onShowFileChooser(WebEngine engine, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(params, "params");
                if (!this.a.B() || !this.a.G().validSession() || this.a.fileCallback != null || this.a.externalFileInFlight) {
                    callback.onReceiveValue(null);
                    return true;
                }
                this.a.fileCallback = callback;
                this.a.filePage = engine.getUrl();
                try {
                    if (params.isCaptureEnabled()) {
                        String[] acceptTypes = params.getAcceptTypes();
                        Intrinsics.checkNotNullExpressionValue(acceptTypes, "getAcceptTypes(...)");
                        for (String str : acceptTypes) {
                            Intrinsics.checkNotNull(str);
                            if (StringsKt.startsWith$default(str, "image/", false, 2, (Object) null)) {
                                this.a.c0();
                            }
                        }
                        Intent intentCreateIntent = params.createIntent();
                        intentCreateIntent.addCategory("android.intent.category.OPENABLE");
                        AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("EP 选择资源返回");
                        this.a.externalFileInFlight = true;
                        this.a.picker.launch(intentCreateIntent);
                    } else {
                        Intent intentCreateIntent2 = params.createIntent();
                        intentCreateIntent2.addCategory("android.intent.category.OPENABLE");
                        AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("EP 选择资源返回");
                        this.a.externalFileInFlight = true;
                        this.a.picker.launch(intentCreateIntent2);
                    }
                } catch (Exception unused) {
                    this.a.externalFileInFlight = false;
                    AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                    this.a.t(null);
                }
                return true;
            }
        };
        this.backCallback = new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$backCallback$1
            {
                super(false);
            }

            public void handleOnBackPressed() {
                this.a.requestNavigation("back");
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean B() {
        FragmentActivity activity;
        return (this.page == null || !isAdded() || H() == null || this.closing || isHidden() || (activity = getActivity()) == null || activity.isFinishing() || !getViewLifecycleOwner().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NewHomeViewModel D() {
        return (NewHomeViewModel) this.home.getValue();
    }

    private final boolean F() {
        PackagedH5Page packagedH5Page = this.page;
        return packagedH5Page != null && packagedH5Page.getLoaded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebView I() {
        WebEngine engine;
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page == null || (engine = packagedH5Page.getEngine()) == null) {
            return null;
        }
        return engine.getAndroidWebView();
    }

    public static final void L(ExamPrepFragment examPrepFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        examPrepFragment.historyPickerInFlight = false;
        HistorySelectionRequest historySelectionRequest = examPrepFragment.historySelection;
        if (historySelectionRequest == null) {
            return;
        }
        if (examPrepFragment.H() == null) {
            examPrepFragment.historySelection = null;
            return;
        }
        LifecycleOwner viewLifecycleOwner = examPrepFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new ExamPrepFragment$historyPicker$1$1(examPrepFragment, historySelectionRequest, activityResult, null), 3, (Object) null);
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
    public static final void M(ExamPrepFragment examPrepFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual(bundle.getString(VipBuySheet.DOCUMENT_KEY), examPrepFragment.paywallDocument)) {
            ExamPrepPending examPrepPending = examPrepFragment.pending;
            ExamPrepHostPolicy.Action actionConsume = null;
            examPrepFragment.pending = null;
            examPrepFragment.paywallDocument = null;
            if (examPrepPending != null) {
                String uid = examPrepFragment.G().getUid();
                WebView webViewI = examPrepFragment.I();
                String url = webViewI != null ? webViewI.getUrl() : null;
                if (url == null) {
                    url = "";
                }
                actionConsume = examPrepPending.consume(uid, url, SystemClock.uptimeMillis());
            }
            if (actionConsume == null || examPrepFragment.H() == null || !examPrepFragment.G().validSession()) {
                return;
            }
            examPrepFragment.r(actionConsume, false);
        }
    }

    public static final void N(ExamPrepFragment examPrepFragment, View view) {
        PackagedH5Page packagedH5Page = examPrepFragment.page;
        if (packagedH5Page != null) {
            packagedH5Page.retry();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        this.nonce = UUID.randomUUID().toString();
        Job job = this.preparing;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.preparing = null;
        Job job2 = this.accessJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.accessJob = null;
        this.studyGuideGrant = null;
        this.historySelection = null;
        setEnabled(false);
        Job job3 = this.navigationTimeout;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.navigationId = null;
        this.sheetReady = false;
        this.awaitingDecision = false;
        ExamPrepRequests examPrepRequests = this.requests;
        if (examPrepRequests != null) {
            examPrepRequests.close();
        }
        this.requests = null;
        this.materials = null;
        this.selectionId = null;
        Job job4 = this.selectionJob;
        if (job4 != null) {
            Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.pending = null;
        this.paywallDocument = null;
        Job job5 = this.refreshing;
        if (job5 != null) {
            Job.DefaultImpls.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        t(null);
        this.refreshing = null;
        this.busy = false;
    }

    public static final void P(ExamPrepFragment examPrepFragment, ActivityResult activityResult) {
        Uri[] examPrepPickerResult;
        Intrinsics.checkNotNullParameter(activityResult, "result");
        examPrepFragment.externalFileInFlight = false;
        try {
            examPrepPickerResult = ExamPrepPickerResultKt.parseExamPrepPickerResult(activityResult.getResultCode(), activityResult.getData());
        } catch (Exception unused) {
            examPrepFragment.selectionFailure = "INVALID_MATERIAL";
            if (examPrepFragment.selectionId == null && examPrepFragment.fileCallback != null && examPrepFragment.H() != null && examPrepFragment.G().validSession()) {
                WebView webViewI = examPrepFragment.I();
                if (Intrinsics.areEqual(webViewI != null ? webViewI.getUrl() : null, examPrepFragment.filePage)) {
                    ToastUtils.showShort(R.string.please_try_again_later);
                }
            }
            examPrepPickerResult = null;
        }
        examPrepFragment.t(examPrepPickerResult);
    }

    public static final boolean R(ExamPrepFragment examPrepFragment, PackagedH5Page packagedH5Page, String str) {
        return examPrepFragment.page == packagedH5Page && examPrepFragment.H() != null && !examPrepFragment.closing && Intrinsics.areEqual(examPrepFragment.nonce, str) && examPrepFragment.G().validSession();
    }

    public static final Unit S(ExamPrepFragment examPrepFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        WebView webViewI = examPrepFragment.I();
        if (webViewI != null) {
            webViewI.evaluateJavascript(str, null);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void V(ExamPrepFragment examPrepFragment, String str, JsonElement jsonElement, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        examPrepFragment.U(str, jsonElement, str2);
    }

    public static final void Y(ExamPrepFragment examPrepFragment, String str, String str2, ExamPrepMaterials examPrepMaterials, String str3, Uri[] uriArr) {
        if (Intrinsics.areEqual(examPrepFragment.selectionId, str) && Intrinsics.areEqual(examPrepFragment.nonce, str2) && examPrepFragment.G().validSession()) {
            String str4 = examPrepFragment.selectionFailure;
            LifecycleOwner viewLifecycleOwner = examPrepFragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            examPrepFragment.selectionJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new ExamPrepFragment$selectMaterials$1$1(str4, uriArr, examPrepMaterials, examPrepFragment, str, str2, str3, null), 3, (Object) null);
        }
    }

    public static final void Z(String str, ExamPrepFragment examPrepFragment, JsonElement jsonElement, String str2) {
        WebkitBridgeScripts webkitBridgeScripts = WebkitBridgeScripts.INSTANCE;
        JsonObject jsonObjectSuccess = str2 == null ? webkitBridgeScripts.success(str, jsonElement) : webkitBridgeScripts.failure(str, str2, "Material selection failed");
        WebView webViewI = examPrepFragment.I();
        if (webViewI != null) {
            webViewI.evaluateJavascript(webkitBridgeScripts.resolverCall(ExamPrepRequests.HANDLER, jsonObjectSuccess), null);
        }
    }

    public static /* synthetic */ void a0(String str, ExamPrepFragment examPrepFragment, JsonElement jsonElement, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        Z(str, examPrepFragment, jsonElement, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0() {
        if (this.fileCallback != null && H() != null && G().validSession()) {
            WebView webViewI = I();
            if (Intrinsics.areEqual(webViewI != null ? webViewI.getUrl() : null, this.filePage)) {
                try {
                    AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("EP 拍照返回");
                    this.externalFileInFlight = true;
                    ActivityResultLauncher<Intent> activityResultLauncher = this.picker;
                    StudySetCreationActivity.Companion companion = StudySetCreationActivity.INSTANCE;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    activityResultLauncher.launch(companion.photoSelectionIntent(contextRequireContext));
                    return;
                } catch (Exception unused) {
                    this.externalFileInFlight = false;
                    AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                    t(null);
                    return;
                }
            }
        }
        t(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish() {
        FragmentActivity activity;
        this.closing = true;
        this.historySelection = null;
        ExamPrepRequests examPrepRequests = this.requests;
        if (examPrepRequests != null) {
            examPrepRequests.close();
        }
        this.selectionId = null;
        Job job = this.selectionJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        setEnabled(false);
        Job job2 = this.navigationTimeout;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.navigationId = null;
        if (!(getActivity() instanceof ExamPrepActivity) || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public static /* synthetic */ void s(ExamPrepFragment examPrepFragment, ExamPrepHostPolicy.Action action, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        examPrepFragment.r(action, z);
    }

    private final void u() {
        Object obj;
        if (H() == null || this.page != null || this.closing || !G().validSession()) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String uid = G().getUid();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Function0 function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.h
            public final Object invoke() {
                return Boolean.valueOf(ExamPrepFragment.v(this.a));
            }
        };
        ExamPrepHostPolicy examPrepHostPolicy = ExamPrepHostPolicy.INSTANCE;
        PackagedH5Page packagedH5Page = new PackagedH5Page(contextRequireContext, uid, viewLifecycleOwner, function0, new ExamPrepFragment$createPage$host$2(examPrepHostPolicy), new ExamPrepFragment$createPage$host$3(examPrepHostPolicy), "ep", Integer.valueOf(ContextCompat.getColor(requireContext(), 2131099818)), MapsKt.mapOf(new Pair[]{TuplesKt.to("Cache-Control", "no-store"), TuplesKt.to("Content-Security-Policy", "default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline'; font-src 'self' data:; img-src 'self' data: blob: https:; media-src 'self' blob:; connect-src 'self'; frame-src 'none'; object-src 'none'; base-uri 'none'; form-action 'none'")}), 2, false, null, null, new ExamPrepFragment$createPage$host$4(this, null), new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.i
            public final Object invoke() {
                return ExamPrepFragment.w(this.a);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.j
            public final Object invoke() {
                return ExamPrepFragment.x(this.a);
            }
        }, new ExamPrepFragment$createPage$host$7(this), new ExamPrepFragment$createPage$host$8(this), this.epChromeClient, 7168, null);
        this.page = packagedH5Page;
        packagedH5Page.setVisible(!isHidden());
        C().webContainer.addView(packagedH5Page.getView(), new ViewGroup.LayoutParams(-1, -1));
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Boolean.valueOf(packagedH5Page.initialize(MapsKt.mapOf(new Pair[]{TuplesKt.to("SolvelyEPTransport", new ExamPrepFragment$createPage$ready$1$1(this)), TuplesKt.to("SolvelyEPRequestTransport", new ExamPrepFragment$createPage$ready$1$2(this))}), new ExamPrepFragment$createPage$ready$1$3(this))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        if (((Boolean) obj).booleanValue()) {
            setEnabled(B());
        } else {
            y();
            finish();
        }
    }

    public static final boolean v(ExamPrepFragment examPrepFragment) {
        return !examPrepFragment.closing && examPrepFragment.G().validSession();
    }

    public static final Unit w(ExamPrepFragment examPrepFragment) {
        ProgressBar progressBar = examPrepFragment.C().loading;
        Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
        progressBar.setVisibility(8);
        examPrepFragment.backCallback.setEnabled(examPrepFragment.B());
        examPrepFragment.d0();
        return Unit.INSTANCE;
    }

    public static final Unit x(ExamPrepFragment examPrepFragment) {
        ProgressBar progressBar = examPrepFragment.C().loading;
        Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
        progressBar.setVisibility(8);
        Button button = examPrepFragment.C().retry;
        Intrinsics.checkNotNullExpressionValue(button, "retry");
        button.setVisibility(0);
        return Unit.INSTANCE;
    }

    private final void y() {
        PackagedH5Page packagedH5Page = this.page;
        this.page = null;
        if (packagedH5Page != null) {
            packagedH5Page.dispose();
        }
        O();
    }

    public final Uri A(File file) {
        return FileProvider.getUriForFile(requireContext(), requireContext().getPackageName() + ".epfiles", file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentExamPrepBinding C() {
        return (FragmentExamPrepBinding) getMViewBind();
    }

    public final boolean E() {
        PackagedH5Page packagedH5Page = this.page;
        return packagedH5Page != null && packagedH5Page.getFailed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ExamPrepViewModel G() {
        return (ExamPrepViewModel) getMViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentExamPrepBinding H() {
        return (FragmentExamPrepBinding) getBindingOrNull();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01eb  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r1.equals("allowAIConsent") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        if (r1.equals("getAIConsent") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (r1.equals("getLastUsedStudyTool") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012e, code lost:
    
        if (r1.equals("setLastUsedStudyTool") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015d, code lost:
    
        if (r1.equals("dismissDetailInsight") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0161, code lost:
    
        r10 = G().preferenceAction$Solvely_v3_0_6_11_27_00_41_release(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0169, code lost:
    
        if (r10 == null) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x016b, code lost:
    
        r0.evaluateJavascript(r10, null);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.J(java.lang.String):void");
    }

    public final void K(String raw) {
        Object obj;
        WebView webViewI = I();
        if (webViewI == null) {
            return;
        }
        ExamPrepHostPolicy examPrepHostPolicy = ExamPrepHostPolicy.INSTANCE;
        if (raw == null) {
            raw = "";
        }
        String str = this.nonce;
        String url = webViewI.getUrl();
        JsonObject jsonObjectRequestMessage = examPrepHostPolicy.requestMessage(raw, str, url != null ? url : "");
        if (jsonObjectRequestMessage != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(jsonObjectRequestMessage.get("requestId").getAsString());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str2 = (String) obj;
            JsonElement jsonElement = jsonObjectRequestMessage.get("type");
            if (Intrinsics.areEqual(jsonElement != null ? jsonElement.getAsString() : null, "cancelRequest") && Intrinsics.areEqual(str2, this.selectionId)) {
                this.selectionId = null;
                Job job = this.selectionJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                t(null);
                return;
            }
            JsonElement jsonElement2 = jsonObjectRequestMessage.get("type");
            if (Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.getAsString() : null, "cancelRequest")) {
                HistorySelectionRequest historySelectionRequest = this.historySelection;
                if (Intrinsics.areEqual(str2, historySelectionRequest != null ? historySelectionRequest.getId() : null)) {
                    this.historySelection = null;
                    return;
                }
            }
            JsonElement jsonElement3 = jsonObjectRequestMessage.get("type");
            if (Intrinsics.areEqual(jsonElement3 != null ? jsonElement3.getAsString() : null, "request")) {
                JsonElement jsonElement4 = jsonObjectRequestMessage.get("operation");
                if (Intrinsics.areEqual(jsonElement4 != null ? jsonElement4.getAsString() : null, "selectSolutionHistory")) {
                    b0(jsonObjectRequestMessage);
                    return;
                }
            }
            JsonElement jsonElement5 = jsonObjectRequestMessage.get("type");
            if (Intrinsics.areEqual(jsonElement5 != null ? jsonElement5.getAsString() : null, "request")) {
                JsonElement jsonElement6 = jsonObjectRequestMessage.get("operation");
                if (Intrinsics.areEqual(jsonElement6 != null ? jsonElement6.getAsString() : null, "selectMaterials")) {
                    X(jsonObjectRequestMessage);
                    return;
                }
            }
            ExamPrepRequests examPrepRequests = this.requests;
            if (examPrepRequests != null) {
                examPrepRequests.accept(jsonObjectRequestMessage);
            }
        }
    }

    public final void Q() {
        final PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page == null) {
            u();
            return;
        }
        if (this.busy || this.closing) {
            return;
        }
        this.studyGuideGrant = null;
        this.historySelection = null;
        ExamPrepRequests examPrepRequests = this.requests;
        if (examPrepRequests != null) {
            examPrepRequests.close();
        }
        Job job = this.selectionJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.selectionId = null;
        t(null);
        final String string = UUID.randomUUID().toString();
        this.nonce = string;
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ExamPrepMaterials examPrepMaterials = new ExamPrepMaterials(applicationContext, false, 2, null);
        this.materials = examPrepMaterials;
        ExamPrepViewModel examPrepViewModelG = G();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.requests = examPrepViewModelG.requests$Solvely_v3_0_6_11_27_00_41_release(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.d
            public final Object invoke() {
                return Boolean.valueOf(ExamPrepFragment.R(this.a, packagedH5Page, string));
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.e
            public final Object invoke(Object obj) {
                return ExamPrepFragment.S(this.a, (String) obj);
            }
        }, examPrepMaterials);
        this.sheetReady = false;
        packagedH5Page.beginLoad();
        this.busy = true;
        Button button = C().retry;
        Intrinsics.checkNotNullExpressionValue(button, "retry");
        button.setVisibility(8);
        ProgressBar progressBar = C().loading;
        Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
        progressBar.setVisibility(0);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        this.preparing = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), (CoroutineContext) null, (CoroutineStart) null, new ExamPrepFragment$prepare$3(this, packagedH5Page, string, null), 3, (Object) null);
    }

    public final Object T(Continuation<? super Unit> continuation) {
        try {
            G().environment();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            finish();
        }
        return Unit.INSTANCE;
    }

    public final void U(String id, JsonElement data, String error) {
        WebkitBridgeScripts webkitBridgeScripts = WebkitBridgeScripts.INSTANCE;
        JsonObject jsonObjectSuccess = error == null ? webkitBridgeScripts.success(id, data) : webkitBridgeScripts.failure(id, error, "History selection unavailable");
        WebView webViewI = I();
        if (webViewI != null) {
            webViewI.evaluateJavascript(webkitBridgeScripts.resolverCall(ExamPrepRequests.HANDLER, jsonObjectSuccess), null);
        }
    }

    public final boolean W(ExamPrepHostPolicy.Action action) {
        FragmentActivity activity;
        if (this.page != null && H() != null && !this.closing && G().validSession()) {
            WebView webViewI = I();
            if (Intrinsics.areEqual(webViewI != null ? webViewI.getUrl() : null, action.getPage()) && (activity = getActivity()) != null && !activity.isFinishing()) {
                return true;
            }
        }
        return false;
    }

    public final void X(JsonObject request) {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(request.get("requestId").getAsString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        final String str = (String) obj;
        if (str == null || !new Regex("[A-Za-z0-9_-]{1,120}").matches(str) || this.consumedSelections.contains(str)) {
            return;
        }
        if (this.consumedSelections.size() >= 4096) {
            Z(str, this, null, "BUSY");
            return;
        }
        this.consumedSelections.add(str);
        if (!B() || this.fileCallback != null || this.selectionId != null || this.externalFileInFlight || this.historyPickerInFlight) {
            Z(str, this, null, "BUSY");
            return;
        }
        try {
            obj2 = Result.constructor-impl(request.getAsJsonObject("payload").get("source").getAsString());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        if (!CollectionsKt.contains(SetsKt.setOf(new String[]{"files", "camera"}), str2)) {
            Z(str, this, null, "INVALID_PAYLOAD");
            return;
        }
        final String str3 = this.nonce;
        WebView webViewI = I();
        final String url = webViewI != null ? webViewI.getUrl() : null;
        final ExamPrepMaterials examPrepMaterials = this.materials;
        if (examPrepMaterials == null) {
            return;
        }
        this.selectionFailure = null;
        this.selectionId = str;
        WebView webViewI2 = I();
        this.filePage = webViewI2 != null ? webViewI2.getUrl() : null;
        this.fileCallback = new ValueCallback() { // from class: com.mathsolvenow.panda.ui.examprep.c
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj3) {
                ExamPrepFragment.Y(this.a, str, str3, examPrepMaterials, url, (Uri[]) obj3);
            }
        };
        try {
            if (Intrinsics.areEqual(str2, "camera")) {
                c0();
            } else {
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("EP 选择资源返回");
                this.externalFileInFlight = true;
                ActivityResultLauncher<Intent> activityResultLauncher = this.picker;
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "text/plain"});
                activityResultLauncher.launch(intent);
            }
        } catch (Exception unused) {
            this.externalFileInFlight = false;
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
            t(null);
        }
    }

    public final void b0(JsonObject request) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(request.get("requestId").getAsString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null || !new Regex("[A-Za-z0-9_-]{1,120}").matches(str) || this.consumedSelections.contains(str)) {
            return;
        }
        if (this.consumedSelections.size() >= 4096 || !B() || !G().validSession() || this.historyPickerInFlight || this.externalFileInFlight || this.fileCallback != null || this.selectionId != null) {
            U(str, null, "BUSY");
            return;
        }
        this.consumedSelections.add(str);
        String str2 = this.nonce;
        WebView webViewI = I();
        String url = webViewI != null ? webViewI.getUrl() : null;
        if (url == null) {
            url = "";
        }
        this.historySelection = new HistorySelectionRequest(str, str2, url, G().getUid());
        this.historyPickerInFlight = true;
        try {
            AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("EP 历史选题返回");
            this.historyPicker.launch(new Intent(requireContext(), (Class<?>) HistorySelectionActivity.class));
        } catch (Exception unused) {
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
            this.historyPickerInFlight = false;
            this.historySelection = null;
            U(str, null, "UNAVAILABLE");
        }
    }

    public final void d0() {
        WebView webViewI;
        if (F() && (webViewI = I()) != null) {
            AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            webViewI.evaluateJavascript("window.setExamPrepDarkMode && window.setExamPrepDarkMode(" + appearanceManager.isDarkMode(contextRequireContext) + ");", null);
        }
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        this.nonce = UUID.randomUUID().toString();
        getChildFragmentManager().setFragmentResultListener(VipBuySheet.RESULT_KEY, getViewLifecycleOwner(), new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.examprep.f
            public final void onFragmentResult(String str, Bundle bundle) {
                ExamPrepFragment.M(this.a, str, bundle);
            }
        });
        this.consumedSelections.clear();
        this.closing = false;
        if (!G().validSession() || !WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER")) {
            ToastUtils.showShort(R.string.please_try_again_later);
            finish();
            return;
        }
        LogUtils.INSTANCE.debugInfo("ExamPrepHost", "documentStart=" + WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT") + " multiProfile=" + WebViewFeature.isFeatureSupported("MULTI_PROFILE"));
        u();
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.addCallback(viewLifecycleOwner, this.backCallback);
        getViewLifecycleOwner().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.initView.2
            /* JADX WARN: Code duplicated, block: B:11:0x0053  */
            public void onResume(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                setEnabled(ExamPrepFragment.this.B());
                if (ExamPrepFragment.this.B()) {
                    FragmentActivity fragmentActivityRequireActivity = ExamPrepFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    Integer num = ExamPrepFragment.this.statusColor;
                    boolean z = false;
                    if (num == null) {
                        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
                        Context contextRequireContext = ExamPrepFragment.this.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        if (!appearanceManager.isDarkMode(contextRequireContext)) {
                            z = true;
                        }
                    } else if (ColorUtils.calculateLuminance(num.intValue()) > 0.5d) {
                        z = true;
                    }
                    EdgeToEdgeExtKt.setAppearanceLightStatusBars(fragmentActivityRequireActivity, z);
                }
            }
        });
        C().retry.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamPrepFragment.N(this.a, view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (H() == null) {
            return;
        }
        C().layoutRoot.setBackgroundResource(2131099818);
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page != null) {
            packagedH5Page.setBackgroundColor(ContextCompat.getColor(requireContext(), 2131099818));
        }
        if (B()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Integer num = this.statusColor;
            boolean z = false;
            if (num == null) {
                AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                if (!appearanceManager.isDarkMode(contextRequireContext)) {
                    z = true;
                }
            } else if (ColorUtils.calculateLuminance(num.intValue()) > 0.5d) {
                z = true;
            }
            EdgeToEdgeExtKt.setAppearanceLightStatusBars(fragmentActivityRequireActivity, z);
        }
        d0();
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmVbFragment
    public void onDestroyView() {
        y();
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page != null) {
            packagedH5Page.setVisible(!hidden);
        }
        if (hidden) {
            setEnabled(false);
            t(null);
        }
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseVbFragment
    public void onPause() {
        WindowInsetsControllerCompat windowInsetsController;
        setEnabled(false);
        View view = getView();
        if (view != null && (windowInsetsController = ViewCompat.getWindowInsetsController(view)) != null) {
            windowInsetsController.hide(WindowInsetsCompat.Type.ime());
        }
        super.onPause();
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        super.onResume();
        if (this.page == null) {
            return;
        }
        if (!G().validSession()) {
            finish();
        } else if (F()) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    public final void r(ExamPrepHostPolicy.Action action, boolean mayOpenPaywall) {
        WebView webViewI;
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page == null) {
            return;
        }
        String str = this.nonce;
        boolean zContains = SetsKt.setOf(new String[]{"getStudyToolAccess", "requestStudyToolAccess"}).contains(action.getType());
        if (!this.busy && this.pending == null) {
            this.busy = true;
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            this.accessJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new ExamPrepFragment$checkAccess$1(this, action, packagedH5Page, str, zContains, mayOpenPaywall, null), 3, (Object) null);
            return;
        }
        if (zContains && W(action) && (webViewI = I()) != null) {
            webViewI.evaluateJavascript(ExamPrepHostPolicy.INSTANCE.studyResult(action, false), null);
        }
    }

    public final void requestNavigation(@NotNull String intent) {
        WindowInsetsCompat rootWindowInsets;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (this.navigationId != null || this.closing) {
            return;
        }
        WebView webViewI = I();
        if (webViewI == null) {
            finish();
            return;
        }
        if (Intrinsics.areEqual(intent, "back") && (rootWindowInsets = ViewCompat.getRootWindowInsets(C().getRoot())) != null && rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime())) {
            WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(C().getRoot());
            if (windowInsetsController != null) {
                windowInsetsController.hide(WindowInsetsCompat.Type.ime());
            }
            webViewI.evaluateJavascript("document.activeElement && document.activeElement.blur && document.activeElement.blur();", null);
            return;
        }
        if (!F() || E()) {
            finish();
            return;
        }
        if (!this.sheetReady) {
            ToastUtils.showShort(R.string.please_try_again_later);
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.navigationId = string;
        webViewI.evaluateJavascript("window.dispatchEvent(new CustomEvent('solvely-ep-navigation',{detail:{requestId:'" + string + "',intent:'" + intent + "'}}));", null);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.navigationTimeout = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(string, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    public final void t(Uri[] values) {
        boolean z;
        ValueCallback<Uri[]> valueCallback = this.fileCallback;
        if (valueCallback == null) {
            return;
        }
        this.fileCallback = null;
        if (this.page == null || H() == null || !G().validSession()) {
            z = false;
        } else {
            WebView webViewI = I();
            if (Intrinsics.areEqual(webViewI != null ? webViewI.getUrl() : null, this.filePage)) {
                z = true;
            } else {
                z = false;
            }
        }
        this.filePage = null;
        if (values == null || !z || values.length > 30) {
            values = null;
            break;
        }
        for (Uri uri : values) {
            if (!Intrinsics.areEqual(uri.getScheme(), "content")) {
                values = null;
                break;
            }
        }
        valueCallback.onReceiveValue(values);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.lifecycle.LifecycleDestroyedException */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object z(ExamPrepHostPolicy.Action action, Continuation<? super Unit> continuation) throws Exception {
        ExamPrepFragment$export$1 examPrepFragment$export$1;
        ExamPrepFragment examPrepFragment;
        PackagedH5Page packagedH5Page;
        String str;
        final File file;
        ExamPrepHostPolicy.Action action2;
        File file2;
        String str2;
        PackagedH5Page packagedH5Page2;
        ExamPrepFragment examPrepFragment2;
        if (continuation instanceof ExamPrepFragment$export$1) {
            examPrepFragment$export$1 = (ExamPrepFragment$export$1) continuation;
            int i = examPrepFragment$export$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                examPrepFragment$export$1.label = i - Integer.MIN_VALUE;
            } else {
                examPrepFragment$export$1 = new ExamPrepFragment$export$1(this, continuation);
            }
        } else {
            examPrepFragment$export$1 = new ExamPrepFragment$export$1(this, continuation);
        }
        ExamPrepFragment$export$1 examPrepFragment$export$2 = examPrepFragment$export$1;
        Object obj = examPrepFragment$export$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = examPrepFragment$export$2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                String str3 = (String) examPrepFragment$export$2.L$3;
                PackagedH5Page packagedH5Page3 = (PackagedH5Page) examPrepFragment$export$2.L$2;
                ExamPrepHostPolicy.Action action3 = (ExamPrepHostPolicy.Action) examPrepFragment$export$2.L$1;
                ExamPrepFragment examPrepFragment3 = (ExamPrepFragment) examPrepFragment$export$2.L$0;
                ResultKt.throwOnFailure(obj);
                str = str3;
                packagedH5Page = packagedH5Page3;
                action = action3;
                examPrepFragment = examPrepFragment3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file2 = (File) examPrepFragment$export$2.L$4;
                str2 = (String) examPrepFragment$export$2.L$3;
                packagedH5Page2 = (PackagedH5Page) examPrepFragment$export$2.L$2;
                action2 = (ExamPrepHostPolicy.Action) examPrepFragment$export$2.L$1;
                examPrepFragment2 = (ExamPrepFragment) examPrepFragment$export$2.L$0;
                ResultKt.throwOnFailure(obj);
            }
            file = file2;
            str = str2;
            packagedH5Page = packagedH5Page2;
            action = action2;
            examPrepFragment = examPrepFragment2;
            if (examPrepFragment.page == packagedH5Page || !Intrinsics.areEqual(examPrepFragment.nonce, str) || !examPrepFragment.W(action)) {
                file.delete();
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(action.getType(), "shareMockExam")) {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("application/pdf");
                intent.putExtra("android.intent.extra.STREAM", examPrepFragment.A(file));
                intent.addFlags(1);
                intent.setClipData(ClipData.newRawUri("Exam", examPrepFragment.A(file)));
                Intent intentCreateChooser = Intent.createChooser(intent, null);
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("EP 分享试卷返回");
                try {
                    examPrepFragment.startActivity(intentCreateChooser);
                } catch (Exception e) {
                    AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                    throw e;
                }
            } else {
                Object systemService = examPrepFragment.requireContext().getSystemService("print");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.print.PrintManager");
                PrintManager printManager = (PrintManager) systemService;
                final String string = examPrepFragment.getString(R.string.please_try_again_later);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                PrintDocumentAdapter printDocumentAdapter = new PrintDocumentAdapter() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$export$adapter$1
                    @Override // android.print.PrintDocumentAdapter
                    public void onLayout(PrintAttributes oldAttributes, PrintAttributes newAttributes, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback callback, Bundle extras) {
                        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (cancellationSignal.isCanceled()) {
                            callback.onLayoutCancelled();
                        } else {
                            callback.onLayoutFinished(new PrintDocumentInfo.Builder("Exam.pdf").setContentType(0).build(), true);
                        }
                    }

                    @Override // android.print.PrintDocumentAdapter
                    public void onWrite(PageRange[] pages, ParcelFileDescriptor destination, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback callback) {
                        Intrinsics.checkNotNullParameter(pages, "pages");
                        Intrinsics.checkNotNullParameter(destination, "destination");
                        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (cancellationSignal.isCanceled()) {
                            callback.onWriteCancelled();
                            return;
                        }
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(destination);
                                try {
                                    ByteStreamsKt.copyTo$default(fileInputStream, autoCloseOutputStream, 0, 2, (Object) null);
                                    CloseableKt.closeFinally(autoCloseOutputStream, (Throwable) null);
                                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                                    callback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(autoCloseOutputStream, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(fileInputStream, th3);
                                    throw th4;
                                }
                            }
                        } catch (Exception unused) {
                            callback.onWriteFailed(string);
                        }
                    }
                };
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("EP 打印试卷返回");
                try {
                    Intrinsics.checkNotNull(printManager.print("Exam", printDocumentAdapter, null));
                } catch (Exception e2) {
                    AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                    throw e2;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        PackagedH5Page packagedH5Page4 = this.page;
        if (packagedH5Page4 == null) {
            return Unit.INSTANCE;
        }
        String str4 = this.nonce;
        ExamPrepViewModel examPrepViewModelG = G();
        String asString = action.getPayload().get("html").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        examPrepFragment$export$2.L$0 = this;
        examPrepFragment$export$2.L$1 = action;
        examPrepFragment$export$2.L$2 = packagedH5Page4;
        examPrepFragment$export$2.L$3 = str4;
        examPrepFragment$export$2.label = 1;
        Object objExportPdf = examPrepViewModelG.exportPdf(asString, examPrepFragment$export$2);
        if (objExportPdf == coroutine_suspended) {
            return coroutine_suspended;
        }
        examPrepFragment = this;
        packagedH5Page = packagedH5Page4;
        str = str4;
        obj = objExportPdf;
        file = (File) obj;
        Lifecycle lifecycle = examPrepFragment.getViewLifecycleOwner().getLifecycle();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(examPrepFragment$export$2.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                Unit unit = Unit.INSTANCE;
            }
            if (examPrepFragment.page == packagedH5Page) {
            }
            file.delete();
            return Unit.INSTANCE;
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$export$$inlined$withResumed$1
            public final Unit invoke() {
                return Unit.INSTANCE;
            }
        };
        examPrepFragment$export$2.L$0 = examPrepFragment;
        examPrepFragment$export$2.L$1 = action;
        examPrepFragment$export$2.L$2 = packagedH5Page;
        examPrepFragment$export$2.L$3 = str;
        examPrepFragment$export$2.L$4 = file;
        examPrepFragment$export$2.label = 2;
        if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, examPrepFragment$export$2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        action2 = action;
        file2 = file;
        str2 = str;
        packagedH5Page2 = packagedH5Page;
        examPrepFragment2 = examPrepFragment;
        file = file2;
        str = str2;
        packagedH5Page = packagedH5Page2;
        action = action2;
        examPrepFragment = examPrepFragment2;
        if (examPrepFragment.page == packagedH5Page) {
        }
        file.delete();
        return Unit.INSTANCE;
    }
}
