package com.mathsolvenow.panda.ui.examprep;

import android.net.Uri;
import android.webkit.WebView;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$selectMaterials$1$1", f = "ExamPrepFragment.kt", i = {}, l = {492}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExamPrepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$selectMaterials$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,661:1\n1#2:662\n1869#3,2:663\n*S KotlinDebug\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$selectMaterials$1$1\n*L\n495#1:663,2\n*E\n"})
public final class ExamPrepFragment$selectMaterials$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $document;
    final /* synthetic */ String $failure;
    final /* synthetic */ String $id;
    final /* synthetic */ String $page;
    final /* synthetic */ ExamPrepMaterials $registry;
    final /* synthetic */ Uri[] $uris;
    int label;
    final /* synthetic */ ExamPrepFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepFragment$selectMaterials$1$1(String str, Uri[] uriArr, ExamPrepMaterials examPrepMaterials, ExamPrepFragment examPrepFragment, String str2, String str3, String str4, Continuation<? super ExamPrepFragment$selectMaterials$1$1> continuation) {
        super(2, continuation);
        this.$failure = str;
        this.$uris = uriArr;
        this.$registry = examPrepMaterials;
        this.this$0 = examPrepFragment;
        this.$id = str2;
        this.$document = str3;
        this.$page = str4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepFragment$selectMaterials$1$1(this.$failure, this.$uris, this.$registry, this.this$0, this.$id, this.$document, this.$page, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b A[Catch: all -> 0x0010, Exception -> 0x0013, CancellationException -> 0x0016, TryCatch #1 {Exception -> 0x0013, blocks: (B:5:0x000c, B:25:0x003e, B:26:0x0041, B:28:0x004f, B:30:0x005d, B:32:0x0069, B:34:0x0071, B:36:0x0077, B:38:0x007f, B:39:0x008b, B:40:0x009d, B:42:0x00a3, B:43:0x00b7, B:16:0x0024, B:18:0x0028, B:20:0x002c, B:22:0x0033, B:47:0x00d4, B:48:0x00db), top: B:80:0x0008, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3 A[Catch: all -> 0x0010, Exception -> 0x0013, CancellationException -> 0x0016, LOOP:0: B:40:0x009d->B:42:0x00a3, LOOP_END, TryCatch #1 {Exception -> 0x0013, blocks: (B:5:0x000c, B:25:0x003e, B:26:0x0041, B:28:0x004f, B:30:0x005d, B:32:0x0069, B:34:0x0071, B:36:0x0077, B:38:0x007f, B:39:0x008b, B:40:0x009d, B:42:0x00a3, B:43:0x00b7, B:16:0x0024, B:18:0x0028, B:20:0x002c, B:22:0x0033, B:47:0x00d4, B:48:0x00db), top: B:80:0x0008, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    public final Object invokeSuspend(Object obj) {
        String code;
        JsonArray jsonArray;
        JsonArray jsonArray2;
        JsonArray jsonArray3;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$failure != null) {
                            throw new ExamPrepOperations.Failure(this.$failure);
                        }
                        Uri[] uriArr = this.$uris;
                        if (uriArr == null) {
                            jsonArray = new JsonArray();
                        } else {
                            ExamPrepMaterials examPrepMaterials = this.$registry;
                            this.label = 1;
                            obj = examPrepMaterials.register(uriArr, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        jsonArray2 = jsonArray;
                        if (!Intrinsics.areEqual(this.this$0.selectionId, this.$id) && Intrinsics.areEqual(this.this$0.nonce, this.$document) && this.this$0.G().validSession()) {
                            WebView webViewI = this.this$0.I();
                            if (Intrinsics.areEqual(webViewI != null ? webViewI.getUrl() : null, this.$page)) {
                                ExamPrepFragment.a0(this.$id, this.this$0, jsonArray2, null, 8, null);
                            } else {
                                ExamPrepMaterials examPrepMaterials2 = this.$registry;
                                JsonObject jsonObject = new JsonObject();
                                jsonArray3 = new JsonArray();
                                it = jsonArray2.iterator();
                                while (it.hasNext()) {
                                    jsonArray3.add(((JsonElement) it.next()).getAsJsonObject().get("handle"));
                                }
                                Unit unit = Unit.INSTANCE;
                                jsonObject.add("handles", jsonArray3);
                                examPrepMaterials2.release(jsonObject);
                            }
                        } else {
                            ExamPrepMaterials examPrepMaterials3 = this.$registry;
                            JsonObject jsonObject2 = new JsonObject();
                            jsonArray3 = new JsonArray();
                            it = jsonArray2.iterator();
                            while (it.hasNext()) {
                                jsonArray3.add(((JsonElement) it.next()).getAsJsonObject().get("handle"));
                            }
                            Unit unit2 = Unit.INSTANCE;
                            jsonObject2.add("handles", jsonArray3);
                            examPrepMaterials3.release(jsonObject2);
                        }
                        if (Intrinsics.areEqual(this.this$0.selectionId, this.$id)) {
                            this.this$0.selectionId = null;
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    jsonArray = (JsonArray) obj;
                    jsonArray2 = jsonArray;
                    if (!Intrinsics.areEqual(this.this$0.selectionId, this.$id)) {
                        ExamPrepMaterials examPrepMaterials4 = this.$registry;
                        JsonObject jsonObject3 = new JsonObject();
                        jsonArray3 = new JsonArray();
                        it = jsonArray2.iterator();
                        while (it.hasNext()) {
                            jsonArray3.add(((JsonElement) it.next()).getAsJsonObject().get("handle"));
                        }
                        Unit unit3 = Unit.INSTANCE;
                        jsonObject3.add("handles", jsonArray3);
                        examPrepMaterials4.release(jsonObject3);
                    } else {
                        ExamPrepMaterials examPrepMaterials5 = this.$registry;
                        JsonObject jsonObject4 = new JsonObject();
                        jsonArray3 = new JsonArray();
                        it = jsonArray2.iterator();
                        while (it.hasNext()) {
                            jsonArray3.add(((JsonElement) it.next()).getAsJsonObject().get("handle"));
                        }
                        Unit unit4 = Unit.INSTANCE;
                        jsonObject4.add("handles", jsonArray3);
                        examPrepMaterials5.release(jsonObject4);
                    }
                    if (Intrinsics.areEqual(this.this$0.selectionId, this.$id)) {
                        this.this$0.selectionId = null;
                    }
                } catch (Exception e) {
                    if (Intrinsics.areEqual(this.this$0.selectionId, this.$id) && Intrinsics.areEqual(this.this$0.nonce, this.$document) && this.this$0.G().validSession()) {
                        WebView webViewI2 = this.this$0.I();
                        if (Intrinsics.areEqual(webViewI2 != null ? webViewI2.getUrl() : null, this.$page)) {
                            String str = this.$id;
                            ExamPrepFragment examPrepFragment = this.this$0;
                            ExamPrepOperations.Failure failure = e instanceof ExamPrepOperations.Failure ? (ExamPrepOperations.Failure) e : null;
                            if (failure == null || (code = failure.getCode()) == null) {
                                code = "INVALID_MATERIAL";
                            }
                            ExamPrepFragment.Z(str, examPrepFragment, null, code);
                        }
                    }
                    if (Intrinsics.areEqual(this.this$0.selectionId, this.$id)) {
                    }
                }
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            if (Intrinsics.areEqual(this.this$0.selectionId, this.$id)) {
                this.this$0.selectionId = null;
            }
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
