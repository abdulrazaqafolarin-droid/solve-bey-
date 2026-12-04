package com.mathsolvenow.panda.dokit;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.gate.DenyReason;
import com.mathsolvenow.panda.app.gate.StudyAccessGate;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.web.LocalH5Assets;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import com.mathsolvenow.panda.app.web.WebkitBridgeScripts;
import com.mathsolvenow.panda.databinding.ActivityStudyFoundationDebugBinding;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.web.engine.WebEngine;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudyFoundationDebugActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/dokit/StudyFoundationDebugActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "S", "", "line", "z", "(Ljava/lang/String;)V", "C", "B", "F", "Lcom/mathsolvenow/panda/databinding/ActivityStudyFoundationDebugBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ActivityStudyFoundationDebugBinding;", "binding", "Lcom/mathsolvenow/panda/app/web/PackagedH5Page;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/app/web/PackagedH5Page;", "bridge", "Lcom/mathsolvenow/panda/app/gate/StudyAccessGate;", "c", "Lcom/mathsolvenow/panda/app/gate/StudyAccessGate;", "gate", "Lcom/mathsolvenow/panda/dokit/BridgeDemoHandler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/dokit/BridgeDemoHandler;", "bridgeDemoHandler", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudyFoundationDebugActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyFoundationDebugActivity.kt\ncom/mathsolvenow/panda/dokit/StudyFoundationDebugActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1#2:141\n1869#3,2:142\n*S KotlinDebug\n*F\n+ 1 StudyFoundationDebugActivity.kt\ncom/mathsolvenow/panda/dokit/StudyFoundationDebugActivity\n*L\n126#1:142,2\n*E\n"})
public final class StudyFoundationDebugActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityStudyFoundationDebugBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public PackagedH5Page bridge;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate gate = new StudyAccessGate((ComponentActivity) this, "debug_foundation", false, new Function1() { // from class: com.mathsolvenow.panda.dokit.u
        public final Object invoke(Object obj) {
            return StudyFoundationDebugActivity.D(this.a, (DenyReason) obj);
        }
    }, new Function0() { // from class: com.mathsolvenow.panda.dokit.a0
        public final Object invoke() {
            return StudyFoundationDebugActivity.E(this.a);
        }
    }, 4, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BridgeDemoHandler bridgeDemoHandler = new BridgeDemoHandler(new Function2() { // from class: com.mathsolvenow.panda.dokit.b0
        public final Object invoke(Object obj, Object obj2) {
            return StudyFoundationDebugActivity.A((String) obj, (JsonElement) obj2);
        }
    });

    public static final Unit A(String str, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(str, "type");
        ToastUtils.showShort("H5 action: " + str, new Object[0]);
        return Unit.INSTANCE;
    }

    public static final Unit D(StudyFoundationDebugActivity studyFoundationDebugActivity, DenyReason denyReason) {
        Intrinsics.checkNotNullParameter(denyReason, "reason");
        studyFoundationDebugActivity.z("gate denied: " + denyReason);
        return Unit.INSTANCE;
    }

    public static final Unit E(StudyFoundationDebugActivity studyFoundationDebugActivity) {
        studyFoundationDebugActivity.z("gate granted ✓");
        return Unit.INSTANCE;
    }

    public static final boolean G(String str, String str2) {
        if (Intrinsics.areEqual(str2, str)) {
            return true;
        }
        if (str2 != null) {
            if (StringsKt.startsWith$default(str2, str + "?", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static final Unit H(StudyFoundationDebugActivity studyFoundationDebugActivity) {
        studyFoundationDebugActivity.z("正式容器已加载");
        return Unit.INSTANCE;
    }

    public static final Unit I(StudyFoundationDebugActivity studyFoundationDebugActivity) {
        studyFoundationDebugActivity.z("正式容器加载失败");
        return Unit.INSTANCE;
    }

    public static final Unit J(StudyFoundationDebugActivity studyFoundationDebugActivity) {
        studyFoundationDebugActivity.z("会话已失效");
        return Unit.INSTANCE;
    }

    public static final Unit K() {
        return Unit.INSTANCE;
    }

    public static final Unit L(StudyFoundationDebugActivity studyFoundationDebugActivity, PackagedH5Page packagedH5Page, String str) {
        WebkitBridgeScripts webkitBridgeScripts = WebkitBridgeScripts.INSTANCE;
        if (str == null) {
            str = "";
        }
        JsonElement message = webkitBridgeScripts.parseMessage(str);
        if (message != null) {
            Iterator<T> it = studyFoundationDebugActivity.bridgeDemoHandler.handle(message).iterator();
            while (it.hasNext()) {
                JsonElement jsonElement = (JsonObject) it.next();
                WebEngine engine = packagedH5Page.getEngine();
                if (engine != null) {
                    engine.evaluateJavascript(WebkitBridgeScripts.INSTANCE.resolverCall(BridgeDemoHandler.HANDLER_NAME, jsonElement), null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit M(PackagedH5Page packagedH5Page, String str) {
        packagedH5Page.load(str, "window.webkit=window.webkit||{};window.webkit.messageHandlers=window.webkit.messageHandlers||{};window.webkit.messageHandlers.BridgeDemo={postMessage:function(m){BridgeDemoTransport.postMessage(JSON.stringify(m));}};");
        return Unit.INSTANCE;
    }

    public static final boolean N(String str) {
        return AppWebSessions.INSTANCE.isCurrentUser(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit O(StudyFoundationDebugActivity studyFoundationDebugActivity, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        studyFoundationDebugActivity.gate.launch();
        return Unit.INSTANCE;
    }

    public static final Unit P(StudyFoundationDebugActivity studyFoundationDebugActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        studyFoundationDebugActivity.C();
        return Unit.INSTANCE;
    }

    public static final Unit Q(StudyFoundationDebugActivity studyFoundationDebugActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        studyFoundationDebugActivity.B();
        return Unit.INSTANCE;
    }

    public static final Unit R(StudyFoundationDebugActivity studyFoundationDebugActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        studyFoundationDebugActivity.F();
        return Unit.INSTANCE;
    }

    public final void B() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudyFoundationDebugActivity$fetchDeckList$1(this, null), 3, (Object) null);
    }

    public final void C() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudyFoundationDebugActivity$fetchIdToken$1(this, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        final String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        if (strCurrentUid == null) {
            z("请先登录");
            return;
        }
        PackagedH5Page packagedH5Page = this.bridge;
        if (packagedH5Page != null) {
            packagedH5Page.dispose();
        }
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding = this.binding;
        if (activityStudyFoundationDebugBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding = null;
        }
        activityStudyFoundationDebugBinding.webBridgeDemo.removeAllViews();
        LocalH5Assets localH5Assets = LocalH5Assets.INSTANCE;
        final String strUrl = localH5Assets.url("bridge/bridge_demo.html");
        Function2 function2 = null;
        final PackagedH5Page packagedH5Page2 = new PackagedH5Page(this, strCurrentUid, this, new Function0() { // from class: com.mathsolvenow.panda.dokit.g0
            public final Object invoke() {
                return Boolean.valueOf(StudyFoundationDebugActivity.N(strCurrentUid));
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.dokit.h0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(StudyFoundationDebugActivity.G(strUrl, (String) obj));
            }
        }, new StudyFoundationDebugActivity$loadBridgeDemo$page$3(localH5Assets), "debug", null, null, 0, false, null, function2, function2, new Function0() { // from class: com.mathsolvenow.panda.dokit.i0
            public final Object invoke() {
                return StudyFoundationDebugActivity.H(this.a);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.dokit.v
            public final Object invoke() {
                return StudyFoundationDebugActivity.I(this.a);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.dokit.w
            public final Object invoke() {
                return StudyFoundationDebugActivity.J(this.a);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.dokit.x
            public final Object invoke() {
                return StudyFoundationDebugActivity.K();
            }
        }, null, 278400, null);
        this.bridge = packagedH5Page2;
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding2 = this.binding;
        if (activityStudyFoundationDebugBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding2 = null;
        }
        activityStudyFoundationDebugBinding2.webBridgeDemo.addView(packagedH5Page2.getView(), new ViewGroup.LayoutParams(-1, -1));
        packagedH5Page2.initialize(MapsKt.mapOf(TuplesKt.to("BridgeDemoTransport", new Function1() { // from class: com.mathsolvenow.panda.dokit.y
            public final Object invoke(Object obj) {
                return StudyFoundationDebugActivity.L(this.a, packagedH5Page2, (String) obj);
            }
        })), new Function0() { // from class: com.mathsolvenow.panda.dokit.z
            public final Object invoke() {
                return StudyFoundationDebugActivity.M(packagedH5Page2, strUrl);
            }
        });
    }

    public final void S() {
        UserManager userManager = UserManager.INSTANCE;
        IUserInfoProvider userInfo = userManager.getUserInfo();
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding = this.binding;
        if (activityStudyFoundationDebugBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding = null;
        }
        AppCompatTextView appCompatTextView = activityStudyFoundationDebugBinding.tvStatus;
        StringBuilder sb = new StringBuilder();
        sb.append("realLoggedIn=");
        sb.append(userManager.isRealLoggedIn());
        sb.append(" anonymous=");
        sb.append(userManager.isAnonymous());
        sb.append("\nuid=");
        String userId = userInfo != null ? userInfo.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        sb.append(StringsKt.take(userId, 8));
        sb.append("…");
        sb.append("\nisPlusUser=");
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        sb.append(cacheUtil.isPlusUser());
        sb.append(" (qonversion=");
        sb.append(cacheUtil.isQonversionPlusUser());
        sb.append(", backend=");
        sb.append(CacheUtil.isBackendPlusUser$default(cacheUtil, null, 1, null));
        sb.append(")");
        sb.append("\nflashcards=");
        sb.append(AppUrlConfig.INSTANCE.getFLASHCARDS_API_URL());
        appCompatTextView.setText(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBindingInflate = ActivityStudyFoundationDebugBinding.inflate(getLayoutInflater());
        this.binding = activityStudyFoundationDebugBindingInflate;
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding = null;
        if (activityStudyFoundationDebugBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBindingInflate = null;
        }
        setContentView(activityStudyFoundationDebugBindingInflate.getRoot());
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding2 = this.binding;
        if (activityStudyFoundationDebugBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding2 = null;
        }
        LinearLayout linearLayout = activityStudyFoundationDebugBinding2.layoutRoot;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutRoot");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(linearLayout, false, false, false, false, false, false, false, 127, null);
        setTitle("Study foundation (SOL-536)");
        S();
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding3 = this.binding;
        if (activityStudyFoundationDebugBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding3 = null;
        }
        AppCompatButton appCompatButton = activityStudyFoundationDebugBinding3.btnGate;
        Intrinsics.checkNotNullExpressionValue(appCompatButton, "btnGate");
        ViewExtKt.clickNoRepeat$default(appCompatButton, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.c0
            public final Object invoke(Object obj) {
                return StudyFoundationDebugActivity.O(this.a, (View) obj);
            }
        }, 1, null);
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding4 = this.binding;
        if (activityStudyFoundationDebugBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding4 = null;
        }
        AppCompatButton appCompatButton2 = activityStudyFoundationDebugBinding4.btnIdToken;
        Intrinsics.checkNotNullExpressionValue(appCompatButton2, "btnIdToken");
        ViewExtKt.clickNoRepeat$default(appCompatButton2, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.d0
            public final Object invoke(Object obj) {
                return StudyFoundationDebugActivity.P(this.a, (View) obj);
            }
        }, 1, null);
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding5 = this.binding;
        if (activityStudyFoundationDebugBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding5 = null;
        }
        AppCompatButton appCompatButton3 = activityStudyFoundationDebugBinding5.btnDeckList;
        Intrinsics.checkNotNullExpressionValue(appCompatButton3, "btnDeckList");
        ViewExtKt.clickNoRepeat$default(appCompatButton3, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.e0
            public final Object invoke(Object obj) {
                return StudyFoundationDebugActivity.Q(this.a, (View) obj);
            }
        }, 1, null);
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding6 = this.binding;
        if (activityStudyFoundationDebugBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStudyFoundationDebugBinding = activityStudyFoundationDebugBinding6;
        }
        AppCompatButton appCompatButton4 = activityStudyFoundationDebugBinding.btnLoadBridgeDemo;
        Intrinsics.checkNotNullExpressionValue(appCompatButton4, "btnLoadBridgeDemo");
        ViewExtKt.clickNoRepeat$default(appCompatButton4, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.f0
            public final Object invoke(Object obj) {
                return StudyFoundationDebugActivity.R(this.a, (View) obj);
            }
        }, 1, null);
    }

    public void onDestroy() {
        PackagedH5Page packagedH5Page = this.bridge;
        if (packagedH5Page != null) {
            packagedH5Page.dispose();
        }
        this.bridge = null;
        super.onDestroy();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        S();
    }

    public final void z(String line) {
        LogUtils.INSTANCE.debugInfo("StudyFoundationDebug", line);
        ActivityStudyFoundationDebugBinding activityStudyFoundationDebugBinding = this.binding;
        if (activityStudyFoundationDebugBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyFoundationDebugBinding = null;
        }
        activityStudyFoundationDebugBinding.tvStatus.append("\n" + line);
    }
}
