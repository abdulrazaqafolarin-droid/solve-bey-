package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonObject;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetActivity$load$4", f = "StudySetActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class StudySetActivity$load$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $generation;
    final /* synthetic */ PackagedH5Page $host;
    int label;
    final /* synthetic */ StudySetActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetActivity$load$4(StudySetActivity studySetActivity, PackagedH5Page packagedH5Page, long j, Continuation<? super StudySetActivity$load$4> continuation) {
        super(2, continuation);
        this.this$0 = studySetActivity;
        this.$host = packagedH5Page;
        this.$generation = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetActivity$load$4(this.this$0, this.$host, this.$generation, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String strPageUrl$default;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            JsonObject jsonObjectBootstrap = this.this$0.Q().bootstrap(this.this$0.dark);
            PackagedH5Page packagedH5Page = this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String;
            PackagedH5Page packagedH5Page2 = this.$host;
            if (packagedH5Page == packagedH5Page2 && packagedH5Page2.getDocumentGeneration() == this.$generation && this.this$0.Q().validSession()) {
                String stringExtra = this.this$0.getIntent().getStringExtra("createdEntrance");
                if (CollectionsKt.contains(SetsKt.setOf(new String[]{"flashcards", "quiz", "guide"}), stringExtra) && this.this$0.getIntent().hasExtra("deckId")) {
                    String strReplace$default = StringsKt.replace$default(StudySetHostPolicy.pageUrl$default(StudySetHostPolicy.INSTANCE, this.this$0.getIntent().getStringExtra("deckId"), null, 2, null), "entry=home", "entry=home-create", false, 4, (Object) null);
                    String str = "";
                    String str2 = Intrinsics.areEqual(stringExtra, "quiz") ? "&autoCreateQuiz=1" : "";
                    if (!Intrinsics.areEqual(stringExtra, "guide")) {
                        str = "&createEntrance=" + stringExtra;
                    }
                    strPageUrl$default = strReplace$default + "&tab=" + stringExtra + str2 + str;
                } else {
                    strPageUrl$default = StudySetHostPolicy.pageUrl$default(StudySetHostPolicy.INSTANCE, this.this$0.getIntent().getStringExtra("deckId"), null, 2, null);
                }
                PackagedH5Page packagedH5Page3 = this.$host;
                String str3 = this.this$0.restoredUrl;
                if (str3 != null) {
                    strPageUrl$default = str3;
                }
                packagedH5Page3.load(strPageUrl$default, StudySetHostPolicy.INSTANCE.documentStartScript(jsonObjectBootstrap));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            this.$host.fail();
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
