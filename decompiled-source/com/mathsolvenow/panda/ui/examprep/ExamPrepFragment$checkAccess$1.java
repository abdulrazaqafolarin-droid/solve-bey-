package com.mathsolvenow.panda.ui.examprep;

import android.os.Bundle;
import android.os.SystemClock;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.WithLifecycleStateKt;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.JsonElement;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import com.mathsolvenow.panda.ui.vip.VipBuySheet;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$checkAccess$1", f = "ExamPrepFragment.kt", i = {1}, l = {369, 671, 376}, m = "invokeSuspend", n = {"allowed"}, s = {"Z$0"})
@SourceDebugExtension({"SMAP\nExamPrepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$checkAccess$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,661:1\n84#2,2:662\n154#2,8:664\n87#2:672\n*S KotlinDebug\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$checkAccess$1\n*L\n370#1:662,2\n370#1:664,8\n370#1:672\n*E\n"})
public final class ExamPrepFragment$checkAccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ExamPrepHostPolicy.Action $action;
    final /* synthetic */ String $document;
    final /* synthetic */ boolean $mayOpenPaywall;
    final /* synthetic */ PackagedH5Page $source;
    final /* synthetic */ boolean $studyAction;
    boolean Z$0;
    int label;
    final /* synthetic */ ExamPrepFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepFragment$checkAccess$1(ExamPrepFragment examPrepFragment, ExamPrepHostPolicy.Action action, PackagedH5Page packagedH5Page, String str, boolean z, boolean z2, Continuation<? super ExamPrepFragment$checkAccess$1> continuation) {
        super(2, continuation);
        this.this$0 = examPrepFragment;
        this.$action = action;
        this.$source = packagedH5Page;
        this.$document = str;
        this.$studyAction = z;
        this.$mayOpenPaywall = z2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepFragment$checkAccess$1(this.this$0, this.$action, this.$source, this.$document, this.$studyAction, this.$mayOpenPaywall, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1 A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0 A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0149 A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0156 A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01c8 A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01cc A[Catch: all -> 0x001b, CancellationException -> 0x001e, Exception -> 0x021e, TryCatch #3 {CancellationException -> 0x001e, Exception -> 0x021e, blocks: (B:7:0x0016, B:16:0x002b, B:35:0x0097, B:37:0x00a1, B:39:0x00af, B:43:0x00bd, B:45:0x00c1, B:47:0x00d0, B:49:0x00d6, B:51:0x00df, B:52:0x0109, B:54:0x0118, B:57:0x0127, B:59:0x012f, B:61:0x0133, B:63:0x0144, B:62:0x013c, B:64:0x0149, B:67:0x0156, B:69:0x015a, B:71:0x0168, B:73:0x018e, B:75:0x0192, B:77:0x0196, B:79:0x019c, B:82:0x01aa, B:84:0x01af, B:81:0x01a4, B:85:0x01c8, B:87:0x01cc, B:89:0x01d4, B:95:0x01fe, B:17:0x002f, B:23:0x0047, B:25:0x006b, B:27:0x0073, B:29:0x007d, B:30:0x0080, B:31:0x0085, B:32:0x0086, B:20:0x0036), top: B:136:0x000e, outer: #2 }] */
    public final Object invokeSuspend(Object obj) {
        WebView webViewI;
        boolean zBooleanValue;
        Function0<Unit> function0;
        WebView webViewI2;
        String string;
        Bundle arguments;
        ExamPrepFragment examPrepFragment;
        ExamPrepHostPolicy.Action action;
        JsonElement jsonElement;
        String asString;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i == 2) {
                            zBooleanValue = this.Z$0;
                            ResultKt.throwOnFailure(obj);
                            if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && Intrinsics.areEqual(this.this$0.nonce, this.$document) && this.this$0.W(this.$action)) {
                                if (zBooleanValue) {
                                    if (this.$studyAction) {
                                        jsonElement = this.$action.getPayload().get("tool");
                                        if (jsonElement != null) {
                                            asString = jsonElement.getAsString();
                                        } else {
                                            asString = null;
                                        }
                                        if (Intrinsics.areEqual(asString, "studyGuide")) {
                                            this.this$0.studyGuideGrant = TuplesKt.to(this.$action.getPayload().get("epId").getAsString(), this.$action.getPayload().get("topicId").getAsString());
                                        }
                                    }
                                    if (!Intrinsics.areEqual(this.$action.getType(), "shareMockExam") || Intrinsics.areEqual(this.$action.getType(), "printMockExam")) {
                                        examPrepFragment = this.this$0;
                                        action = this.$action;
                                        this.label = 3;
                                        if (examPrepFragment.z(action, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        WebView webViewI3 = this.this$0.I();
                                        if (webViewI3 != null) {
                                            webViewI3.evaluateJavascript(this.$studyAction ? ExamPrepHostPolicy.INSTANCE.studyResult(this.$action, true) : ExamPrepHostPolicy.INSTANCE.grant(this.$action), null);
                                        }
                                    }
                                } else if (!this.$mayOpenPaywall && !Intrinsics.areEqual(this.$action.getType(), "getStudyToolAccess")) {
                                    ExamPrepFragment examPrepFragment2 = this.this$0;
                                    examPrepFragment2.com.mathsolvenow.panda.ui.detail.v9.V9EventType.Command.PENDING java.lang.String = new ExamPrepPending(this.$action, examPrepFragment2.G().getUid(), SystemClock.uptimeMillis());
                                    VipBuySheet vipBuySheetFindFragmentByTag = this.this$0.getChildFragmentManager().findFragmentByTag(VipBuySheet.TAG);
                                    VipBuySheet vipBuySheet = vipBuySheetFindFragmentByTag instanceof VipBuySheet ? vipBuySheetFindFragmentByTag : null;
                                    ExamPrepFragment examPrepFragment3 = this.this$0;
                                    if (vipBuySheet == null || (arguments = vipBuySheet.getArguments()) == null || (string = arguments.getString(VipBuySheet.DOCUMENT_KEY)) == null) {
                                        string = this.this$0.nonce;
                                    }
                                    examPrepFragment3.paywallDocument = string;
                                    if (vipBuySheet == null) {
                                        VipBuySheet.INSTANCE.newInstance("study_exam_prep", this.this$0.nonce).show(this.this$0.getChildFragmentManager(), VipBuySheet.TAG);
                                    }
                                } else if (this.$studyAction && (webViewI2 = this.this$0.I()) != null) {
                                    webViewI2.evaluateJavascript(ExamPrepHostPolicy.INSTANCE.studyResult(this.$action, false), null);
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                                this.this$0.busy = false;
                            }
                            return unit;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                        this.this$0.busy = false;
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                ExamPrepViewModel examPrepViewModelG = this.this$0.G();
                ExamPrepHostPolicy.Action action2 = this.$action;
                this.label = 1;
                obj = examPrepViewModelG.allows$Solvely_v3_0_6_11_27_00_41_release(action2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
                Lifecycle lifecycle = this.this$0.getViewLifecycleOwner().getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
                if (zIsDispatchNeeded) {
                    function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$checkAccess$1$invokeSuspend$$inlined$withResumed$1
                        public final Unit invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    this.Z$0 = zBooleanValue;
                    this.label = 2;
                    if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                        throw new LifecycleDestroyedException();
                    }
                    if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$checkAccess$1$invokeSuspend$$inlined$withResumed$1
                            public final Unit invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        this.Z$0 = zBooleanValue;
                        this.label = 2;
                        if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source) {
                    if (zBooleanValue) {
                        if (this.$studyAction) {
                            jsonElement = this.$action.getPayload().get("tool");
                            if (jsonElement != null) {
                                asString = jsonElement.getAsString();
                            } else {
                                asString = null;
                            }
                            if (Intrinsics.areEqual(asString, "studyGuide")) {
                                this.this$0.studyGuideGrant = TuplesKt.to(this.$action.getPayload().get("epId").getAsString(), this.$action.getPayload().get("topicId").getAsString());
                            }
                        }
                        if (Intrinsics.areEqual(this.$action.getType(), "shareMockExam")) {
                            examPrepFragment = this.this$0;
                            action = this.$action;
                            this.label = 3;
                            if (examPrepFragment.z(action, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            examPrepFragment = this.this$0;
                            action = this.$action;
                            this.label = 3;
                            if (examPrepFragment.z(action, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (!this.$mayOpenPaywall) {
                        if (this.$studyAction) {
                            webViewI2.evaluateJavascript(ExamPrepHostPolicy.INSTANCE.studyResult(this.$action, false), null);
                        }
                    } else if (this.$studyAction) {
                        webViewI2.evaluateJavascript(ExamPrepHostPolicy.INSTANCE.studyResult(this.$action, false), null);
                    }
                    if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source) {
                        this.this$0.busy = false;
                    }
                    return Unit.INSTANCE;
                }
                Unit unit3 = Unit.INSTANCE;
                if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source) {
                    this.this$0.busy = false;
                }
                return unit3;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                    this.this$0.com.mathsolvenow.panda.ui.detail.v9.V9EventType.Command.PENDING java.lang.String = null;
                    this.this$0.paywallDocument = null;
                    if (this.$studyAction && this.this$0.W(this.$action) && (webViewI = this.this$0.I()) != null) {
                        webViewI.evaluateJavascript(ExamPrepHostPolicy.INSTANCE.studyResult(this.$action, false), null);
                    }
                    ToastUtils.showShort(R.string.please_try_again_later);
                    if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                    }
                }
                Unit unit4 = Unit.INSTANCE;
                if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                    this.this$0.busy = false;
                }
                return unit4;
            }
        } catch (Throwable th) {
            if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                this.this$0.busy = false;
            }
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
