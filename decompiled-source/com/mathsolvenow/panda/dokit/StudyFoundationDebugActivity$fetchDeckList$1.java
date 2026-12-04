package com.mathsolvenow.panda.dokit;

import com.google.gson.JsonElement;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsApiService;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsApiServiceKt;
import com.mathsolvenow.panda.data.model.bean.FlashcardsDeckList;
import com.mathsolvenow.panda.data.model.bean.FlashcardsPagination;
import com.mathsolvenow.panda.data.model.bean.FlashcardsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudyFoundationDebugActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.dokit.StudyFoundationDebugActivity$fetchDeckList$1", f = "StudyFoundationDebugActivity.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
public final class StudyFoundationDebugActivity$fetchDeckList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StudyFoundationDebugActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudyFoundationDebugActivity$fetchDeckList$1(StudyFoundationDebugActivity studyFoundationDebugActivity, Continuation<? super StudyFoundationDebugActivity$fetchDeckList$1> continuation) {
        super(2, continuation);
        this.this$0 = studyFoundationDebugActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyFoundationDebugActivity$fetchDeckList$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        List<JsonElement> decks;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlashcardsApiService flashcardsApiService = FlashcardsApiServiceKt.getFlashcardsApiService();
                Integer numBoxInt = Boxing.boxInt(2);
                Integer numBoxInt2 = Boxing.boxInt(5);
                this.label = 1;
                obj = FlashcardsApiService.DefaultImpls.getDeckList$default(flashcardsApiService, null, numBoxInt, numBoxInt2, null, null, this, 25, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FlashcardsResponse flashcardsResponse = (FlashcardsResponse) obj;
            int code = flashcardsResponse.getCode();
            FlashcardsDeckList flashcardsDeckList = (FlashcardsDeckList) flashcardsResponse.getData();
            Integer numBoxInt3 = (flashcardsDeckList == null || (decks = flashcardsDeckList.getDecks()) == null) ? null : Boxing.boxInt(decks.size());
            FlashcardsPagination pagination = flashcardsResponse.getPagination();
            str = "v8/decks/list code=" + code + " decks=" + numBoxInt3 + " page=" + (pagination != null ? Boxing.boxInt(pagination.getPage()) : null);
        } catch (Exception e) {
            str = "v8/decks/list ✗ " + e.getClass().getSimpleName() + ": " + e.getMessage();
        }
        this.this$0.z(str);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
