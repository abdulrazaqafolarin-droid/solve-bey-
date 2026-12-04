package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonObject;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetActivity$paywall$1$5", f = "StudySetActivity.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudySetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetActivity.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetActivity$paywall$1$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n1#2:350\n*E\n"})
public final class StudySetActivity$paywall$1$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $document;
    final /* synthetic */ String $id;
    final /* synthetic */ PackagedH5Page $source;
    int label;
    final /* synthetic */ StudySetActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetActivity$paywall$1$5(StudySetActivity studySetActivity, PackagedH5Page packagedH5Page, long j, String str, Continuation<? super StudySetActivity$paywall$1$5> continuation) {
        super(2, continuation);
        this.this$0 = studySetActivity;
        this.$source = packagedH5Page;
        this.$document = j;
        this.$id = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetActivity$paywall$1$5(this.this$0, this.$source, this.$document, this.$id, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StudySetViewModel studySetViewModelQ = this.this$0.Q();
                this.label = 1;
                obj = StudySetViewModel.refreshMembership$default(studySetViewModelQ, false, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.$source && this.this$0.P() && this.$source.getDocumentGeneration() == this.$document && this.this$0.Q().validSession()) {
                if (zBooleanValue) {
                    StudySetActivity studySetActivity = this.this$0;
                    JsonObject jsonObject = new JsonObject();
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("isMember", Boxing.boxBoolean(true));
                    Unit unit = Unit.INSTANCE;
                    jsonObject.add("entitlement", jsonObject2);
                    studySetActivity.K("entitlementChanged", jsonObject);
                }
                StudySetActivity studySetActivity2 = this.this$0;
                String str = this.$id;
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("unlocked", Boxing.boxBoolean(zBooleanValue));
                Unit unit2 = Unit.INSTANCE;
                studySetActivity2.g0(str, jsonObject3);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            PackagedH5Page packagedH5Page = this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String;
            PackagedH5Page packagedH5Page2 = this.$source;
            if (packagedH5Page == packagedH5Page2 && packagedH5Page2.getDocumentGeneration() == this.$document) {
                this.this$0.M(this.$id, "failed");
            }
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
