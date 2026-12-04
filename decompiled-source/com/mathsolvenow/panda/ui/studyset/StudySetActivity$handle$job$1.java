package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetActivity$handle$job$1", f = "StudySetActivity.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudySetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetActivity.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetActivity$handle$job$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,349:1\n1#2:350\n375#3:351\n*S KotlinDebug\n*F\n+ 1 StudySetActivity.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetActivity$handle$job$1\n*L\n244#1:351\n*E\n"})
public final class StudySetActivity$handle$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StudySetHostPolicy.Call $call;
    final /* synthetic */ long $generation;
    final /* synthetic */ String $id;
    final /* synthetic */ PackagedH5Page $source;
    int label;
    final /* synthetic */ StudySetActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetActivity$handle$job$1(StudySetActivity studySetActivity, StudySetHostPolicy.Call call, PackagedH5Page packagedH5Page, long j, String str, Continuation<? super StudySetActivity$handle$job$1> continuation) {
        super(2, continuation);
        this.this$0 = studySetActivity;
        this.$call = call;
        this.$source = packagedH5Page;
        this.$generation = j;
        this.$id = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetActivity$handle$job$1(this.this$0, this.$call, this.$source, this.$generation, this.$id, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StudySetViewModel studySetViewModelQ = this.this$0.Q();
                String asString = this.$call.getParams().get("url").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                JsonElement jsonElement = this.$call.getParams().get("fileName");
                String asString2 = null;
                if (jsonElement != null) {
                    if (!jsonElement.isJsonPrimitive()) {
                        jsonElement = null;
                    }
                    if (jsonElement != null) {
                        asString2 = jsonElement.getAsString();
                    }
                }
                this.label = 1;
                obj = studySetViewModelQ.download(asString, asString2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            PackagedH5Page packagedH5Page = this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String;
            PackagedH5Page packagedH5Page2 = this.$source;
            if (packagedH5Page == packagedH5Page2 && packagedH5Page2.getDocumentGeneration() == this.$generation) {
                if (str == null) {
                    StudySetActivity studySetActivity = this.this$0;
                    String str2 = this.$id;
                    Intrinsics.checkNotNull(str2);
                    studySetActivity.M(str2, "failed");
                } else {
                    StudySetActivity studySetActivity2 = this.this$0;
                    String str3 = this.$id;
                    Intrinsics.checkNotNull(str3);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("fileRef", str);
                    Unit unit = Unit.INSTANCE;
                    studySetActivity2.g0(str3, jsonObject);
                }
                TypeIntrinsics.asMutableCollection(this.this$0.downloads).remove(getContext().get(Job.Key));
                return Unit.INSTANCE;
            }
            Unit unit2 = Unit.INSTANCE;
            TypeIntrinsics.asMutableCollection(this.this$0.downloads).remove(getContext().get(Job.Key));
            return unit2;
        } catch (Throwable th) {
            TypeIntrinsics.asMutableCollection(this.this$0.downloads).remove(getContext().get(Job.Key));
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
