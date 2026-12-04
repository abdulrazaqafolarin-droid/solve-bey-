package com.mathsolvenow.panda.app.network.flashcards;

import com.mathsolvenow.panda.data.model.bean.FlashcardsDeckList;
import com.mathsolvenow.panda.data.model.bean.FlashcardsResponse;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: FlashcardsApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ$\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJN\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\b\u0003\u0010\f\u001a\u00020\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u000eH§@¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiService;", "", "deleteDeck", "Lretrofit2/Response;", "Lcom/mathsolvenow/panda/data/model/bean/FlashcardsResponse;", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteExamPrep", "getDeckList", "Lcom/mathsolvenow/panda/data/model/bean/FlashcardsDeckList;", "tag", AppWebPayload.PRESENTATION_PAGE, "", "limit", "keywords", "showOnboarding", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FlashcardsApiService {

    /* JADX INFO: compiled from: FlashcardsApiService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getDeckList$default(FlashcardsApiService flashcardsApiService, String str, Integer num, Integer num2, String str2, Integer num3, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeckList");
            }
            if ((i & 1) != 0) {
                str = "ACTIVE";
            }
            return flashcardsApiService.getDeckList(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : num3, continuation);
        }
    }

    @DELETE("v1/decks/{id}")
    @Nullable
    Object deleteDeck(@Path("id") @NotNull String str, @NotNull Continuation<? super Response<FlashcardsResponse<Unit>>> continuation);

    @DELETE("v1/exam-predictions/pub/{id}")
    @Nullable
    Object deleteExamPrep(@Path("id") @NotNull String str, @NotNull Continuation<? super Response<FlashcardsResponse<Unit>>> continuation);

    @GET("v8/decks/list")
    @Nullable
    Object getDeckList(@NotNull @Query("tag") String str, @Nullable @Query(AppWebPayload.PRESENTATION_PAGE) Integer num, @Nullable @Query("limit") Integer num2, @Nullable @Query("keywords") String str2, @Nullable @Query("showOnboarding") Integer num3, @NotNull Continuation<? super FlashcardsResponse<FlashcardsDeckList>> continuation);
}
