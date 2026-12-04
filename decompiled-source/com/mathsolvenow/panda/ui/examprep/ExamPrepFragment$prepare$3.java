package com.mathsolvenow.panda.ui.examprep;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$prepare$3", f = "ExamPrepFragment.kt", i = {0, 0}, l = {315}, m = "invokeSuspend", n = {"bootstrap", "entry"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nExamPrepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$prepare$3\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,661:1\n216#2,2:662\n1869#3:664\n1870#3:666\n1#4:665\n*S KotlinDebug\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$prepare$3\n*L\n323#1:662,2\n324#1:664\n324#1:666\n*E\n"})
public final class ExamPrepFragment$prepare$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $document;
    final /* synthetic */ PackagedH5Page $host;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ExamPrepFragment this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$prepare$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$prepare$3$1", f = "ExamPrepFragment.kt", i = {}, l = {336, 671, 338}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nExamPrepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$prepare$3$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,661:1\n84#2,2:662\n154#2,8:664\n87#2:672\n*S KotlinDebug\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$prepare$3$1\n*L\n337#1:662,2\n337#1:664,8\n337#1:672\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ExamPrepFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ExamPrepFragment examPrepFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = examPrepFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0030 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x004f  */
        /* JADX WARN: Code duplicated, block: B:20:0x0057  */
        /* JADX WARN: Code duplicated, block: B:22:0x0061  */
        /* JADX WARN: Code duplicated, block: B:23:0x0064  */
        /* JADX WARN: Code duplicated, block: B:25:0x006a  */
        /* JADX WARN: Code duplicated, block: B:27:0x0078 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x0083 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0081 -> B:13:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x006a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L22
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1a:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L79
            L1e:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L31
            L22:
                kotlin.ResultKt.throwOnFailure(r12)
            L25:
                r11.label = r4
                r5 = 300000(0x493e0, double:1.482197E-318)
                java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r5, r11)
                if (r12 != r0) goto L31
                return r0
            L31:
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r12 = r11.this$0
                androidx.lifecycle.LifecycleOwner r12 = r12.getViewLifecycleOwner()
                androidx.lifecycle.Lifecycle r5 = r12.getLifecycle()
                androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle.State.RESUMED
                kotlinx.coroutines.MainCoroutineDispatcher r12 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.MainCoroutineDispatcher r8 = r12.getImmediate()
                kotlin.coroutines.CoroutineContext r12 = r11.getContext()
                boolean r7 = r8.isDispatchNeeded(r12)
                if (r7 != 0) goto L6a
                androidx.lifecycle.Lifecycle$State r12 = r5.getCurrentState()
                androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.DESTROYED
                if (r12 == r1) goto L64
                androidx.lifecycle.Lifecycle$State r12 = r5.getCurrentState()
                int r12 = r12.compareTo(r6)
                if (r12 < 0) goto L6a
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                goto L79
            L64:
                androidx.lifecycle.LifecycleDestroyedException r12 = new androidx.lifecycle.LifecycleDestroyedException
                r12.<init>()
                throw r12
            L6a:
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$prepare$3$1$invokeSuspend$$inlined$withResumed$1 r9 = new com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$prepare$3$1$invokeSuspend$$inlined$withResumed$1
                r9.<init>()
                r11.label = r3
                r10 = r11
                java.lang.Object r12 = androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L79
                return r0
            L79:
                com.mathsolvenow.panda.ui.examprep.ExamPrepFragment r12 = r11.this$0
                r11.label = r2
                java.lang.Object r12 = com.mathsolvenow.panda.ui.examprep.ExamPrepFragment.access$refreshIdentity(r12, r11)
                if (r12 != r0) goto L25
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$prepare$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepFragment$prepare$3(ExamPrepFragment examPrepFragment, PackagedH5Page packagedH5Page, String str, Continuation<? super ExamPrepFragment$prepare$3> continuation) {
        super(2, continuation);
        this.this$0 = examPrepFragment;
        this.$host = packagedH5Page;
        this.$document = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepFragment$prepare$3(this.this$0, this.$host, this.$document, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3 A[Catch: all -> 0x0026, CancellationException -> 0x005c, Exception -> 0x0222, LOOP:0: B:47:0x00dd->B:49:0x00e3, LOOP_END, TryCatch #6 {CancellationException -> 0x005c, Exception -> 0x0222, blocks: (B:42:0x00a9, B:46:0x00cf, B:47:0x00dd, B:49:0x00e3, B:50:0x00f9, B:51:0x011c, B:53:0x0122, B:55:0x012e, B:57:0x0134, B:58:0x0138, B:62:0x0155, B:66:0x0174, B:68:0x0186, B:70:0x0194, B:72:0x019c, B:75:0x01a9, B:77:0x01c0, B:78:0x01c3, B:84:0x0202, B:40:0x00a4, B:39:0x009f, B:15:0x0037, B:17:0x0055, B:21:0x0060, B:23:0x0068, B:30:0x0077, B:41:0x00a5), top: B:112:0x0037, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[Catch: all -> 0x0026, CancellationException -> 0x005c, Exception -> 0x0222, TryCatch #6 {CancellationException -> 0x005c, Exception -> 0x0222, blocks: (B:42:0x00a9, B:46:0x00cf, B:47:0x00dd, B:49:0x00e3, B:50:0x00f9, B:51:0x011c, B:53:0x0122, B:55:0x012e, B:57:0x0134, B:58:0x0138, B:62:0x0155, B:66:0x0174, B:68:0x0186, B:70:0x0194, B:72:0x019c, B:75:0x01a9, B:77:0x01c0, B:78:0x01c3, B:84:0x0202, B:40:0x00a4, B:39:0x009f, B:15:0x0037, B:17:0x0055, B:21:0x0060, B:23:0x0068, B:30:0x0077, B:41:0x00a5), top: B:112:0x0037, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0152  */
    /* JADX WARN: Code duplicated, block: B:61:0x0153  */
    /* JADX WARN: Code duplicated, block: B:64:0x016f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c0 A[Catch: all -> 0x0026, CancellationException -> 0x005c, Exception -> 0x0222, TryCatch #6 {CancellationException -> 0x005c, Exception -> 0x0222, blocks: (B:42:0x00a9, B:46:0x00cf, B:47:0x00dd, B:49:0x00e3, B:50:0x00f9, B:51:0x011c, B:53:0x0122, B:55:0x012e, B:57:0x0134, B:58:0x0138, B:62:0x0155, B:66:0x0174, B:68:0x0186, B:70:0x0194, B:72:0x019c, B:75:0x01a9, B:77:0x01c0, B:78:0x01c3, B:84:0x0202, B:40:0x00a4, B:39:0x009f, B:15:0x0037, B:17:0x0055, B:21:0x0060, B:23:0x0068, B:30:0x0077, B:41:0x00a5), top: B:112:0x0037, outer: #3 }] */
    public final Object invokeSuspend(Object obj) {
        String strScript;
        String str;
        String str2;
        Object objFirstPlanPrefill;
        Map mapEmptyMap;
        String string;
        String str3;
        Uri.Builder builderAppendQueryParameter;
        ExamPrepFragment examPrepFragment;
        AppearanceManager appearanceManager;
        Context contextRequireContext;
        String str4;
        Uri uriBuild;
        Job job;
        Bundle arguments;
        String string2;
        String str5 = "1";
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        strScript = ExamPrepHostPolicy.INSTANCE.script(this.this$0.G().environment(), this.this$0.nonce);
                        Bundle arguments2 = this.this$0.getArguments();
                        String string3 = arguments2 != null ? arguments2.getString("epId") : null;
                        Bundle arguments3 = this.this$0.getArguments();
                        str = (arguments3 == null || (string = arguments3.getString("entry")) == null) ? string3 == null ? "create" : "plan" : string;
                        if (Intrinsics.areEqual(str, "create")) {
                            try {
                                OnboardingRepository onboardingRepository = new OnboardingRepository();
                                String uid = this.this$0.G().getUid();
                                this.L$0 = strScript;
                                this.L$1 = str;
                                this.label = 1;
                                objFirstPlanPrefill = onboardingRepository.firstPlanPrefill(uid, this);
                                if (objFirstPlanPrefill == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str2 = str;
                            } catch (Exception unused) {
                                str2 = str;
                                mapEmptyMap = MapsKt.emptyMap();
                            }
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        Uri.Builder builderAppendQueryParameter2 = Uri.parse(ExamPrepHostPolicy.URL).buildUpon().appendQueryParameter("hostSheet", "1").appendQueryParameter("presentationMode", AppWebPayload.PRESENTATION_PAGE).appendQueryParameter("entry", str);
                        if (Intrinsics.areEqual(str, "create")) {
                            str3 = "plan-create";
                        } else {
                            str3 = "study-plan-topics";
                        }
                        builderAppendQueryParameter = builderAppendQueryParameter2.appendQueryParameter(AppWebPayload.PRESENTATION_PAGE, str3);
                        examPrepFragment = this.this$0;
                        for (Map.Entry entry : mapEmptyMap.entrySet()) {
                            builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                        }
                        for (String str6 : CollectionsKt.listOf(new String[]{"epId", "outlineId", "packageId", "status", "examCode", "examFamily", "epType", "planTitle", "recheckOwnership", "experimentGroup"})) {
                            arguments = examPrepFragment.getArguments();
                            if (arguments == null && (string2 = arguments.getString(str6)) != null) {
                                builderAppendQueryParameter.appendQueryParameter(str6, string2);
                            }
                        }
                        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter.appendQueryParameter("lang", LanguageUtil.INSTANCE.getLanguage());
                        if (this.this$0.G().insightDismissed()) {
                            str5 = "0";
                        }
                        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("insightDismissed", str5);
                        appearanceManager = AppearanceManager.INSTANCE;
                        contextRequireContext = this.this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        if (appearanceManager.isDarkMode(contextRequireContext)) {
                            str4 = "dark";
                        } else {
                            str4 = "light";
                        }
                        uriBuild = builderAppendQueryParameter4.appendQueryParameter("theme", str4).build();
                        if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host && Intrinsics.areEqual(this.this$0.nonce, this.$document) && !this.this$0.closing && this.this$0.G().validSession()) {
                            PackagedH5Page packagedH5Page = this.$host;
                            String string4 = uriBuild.toString();
                            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                            packagedH5Page.load(string4, strScript);
                            job = this.this$0.refreshing;
                            if (job != null) {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            }
                            ExamPrepFragment examPrepFragment2 = this.this$0;
                            LifecycleOwner viewLifecycleOwner = examPrepFragment2.getViewLifecycleOwner();
                            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                            examPrepFragment2.refreshing = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this.this$0, null), 3, (Object) null);
                            if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                                this.this$0.busy = false;
                            }
                            return Unit.INSTANCE;
                        }
                        Unit unit = Unit.INSTANCE;
                        if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                            this.this$0.busy = false;
                        }
                        return unit;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception unused2) {
                        this.$host.fail();
                        if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) this.L$1;
                strScript = (String) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objFirstPlanPrefill = obj;
                } catch (Exception unused3) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                mapEmptyMap = (Map) objFirstPlanPrefill;
                str = str2;
                Uri.Builder builderAppendQueryParameter5 = Uri.parse(ExamPrepHostPolicy.URL).buildUpon().appendQueryParameter("hostSheet", "1").appendQueryParameter("presentationMode", AppWebPayload.PRESENTATION_PAGE).appendQueryParameter("entry", str);
                if (Intrinsics.areEqual(str, "create")) {
                    str3 = "plan-create";
                } else {
                    str3 = "study-plan-topics";
                }
                builderAppendQueryParameter = builderAppendQueryParameter5.appendQueryParameter(AppWebPayload.PRESENTATION_PAGE, str3);
                examPrepFragment = this.this$0;
                while (r5.hasNext()) {
                    builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                while (r5.hasNext()) {
                    arguments = examPrepFragment.getArguments();
                    if (arguments == null) {
                    }
                }
                Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter.appendQueryParameter("lang", LanguageUtil.INSTANCE.getLanguage());
                if (this.this$0.G().insightDismissed()) {
                    str5 = "0";
                }
                Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("insightDismissed", str5);
                appearanceManager = AppearanceManager.INSTANCE;
                contextRequireContext = this.this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                if (appearanceManager.isDarkMode(contextRequireContext)) {
                    str4 = "dark";
                } else {
                    str4 = "light";
                }
                uriBuild = builderAppendQueryParameter7.appendQueryParameter("theme", str4).build();
                if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host) {
                    PackagedH5Page packagedH5Page2 = this.$host;
                    String string5 = uriBuild.toString();
                    Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                    packagedH5Page2.load(string5, strScript);
                    job = this.this$0.refreshing;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    ExamPrepFragment examPrepFragment3 = this.this$0;
                    LifecycleOwner viewLifecycleOwner2 = examPrepFragment3.getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    examPrepFragment3.refreshing = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this.this$0, null), 3, (Object) null);
                    if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host) {
                        this.this$0.busy = false;
                    }
                    return Unit.INSTANCE;
                }
                Unit unit2 = Unit.INSTANCE;
                if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host) {
                    this.this$0.busy = false;
                }
                return unit2;
            } catch (Throwable th) {
                if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$host && Intrinsics.areEqual(this.this$0.nonce, this.$document)) {
                    this.this$0.busy = false;
                }
                throw th;
            }
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
