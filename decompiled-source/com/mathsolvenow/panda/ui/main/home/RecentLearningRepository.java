package com.mathsolvenow.panda.ui.main.home;

import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsApiService;
import com.mathsolvenow.panda.data.model.bean.FlashcardsDeckList;
import com.mathsolvenow.panda.data.model.bean.FlashcardsPagination;
import com.mathsolvenow.panda.data.model.bean.FlashcardsResponse;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: compiled from: RecentLearning.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningRepository;", "", "Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiService;", HeadInterceptorKt.KEY_API, "<init>", "(Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiService;)V", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "record", "", "delete", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "load", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiService;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentLearning.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentLearning.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearningRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1#2:101\n1869#3,2:102\n*S KotlinDebug\n*F\n+ 1 RecentLearning.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearningRepository\n*L\n93#1:102,2\n*E\n"})
public final class RecentLearningRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FlashcardsApiService api;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.RecentLearningRepository$delete$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecentLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.RecentLearningRepository", f = "RecentLearning.kt", i = {}, l = {74, 74}, m = "delete", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecentLearningRepository.this.delete(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.RecentLearningRepository$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecentLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.RecentLearningRepository", f = "RecentLearning.kt", i = {0, 0, 0}, l = {83}, m = "load", n = {"this", "records", AppWebPayload.PRESENTATION_PAGE}, s = {"L$0", "L$1", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecentLearningRepository.this.load(this);
        }
    }

    public RecentLearningRepository(@NotNull FlashcardsApiService flashcardsApiService) {
        Intrinsics.checkNotNullParameter(flashcardsApiService, HeadInterceptorKt.KEY_API);
        this.api = flashcardsApiService;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object delete(@NotNull RecentLearning recentLearning, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Response response;
        FlashcardsResponse flashcardsResponse;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objDeleteDeck = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDeleteDeck);
            if (!recentLearning.getOwned()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            RecentLearning.Kind kind = recentLearning.getKind();
            RecentLearning.Kind kind2 = RecentLearning.Kind.EXAM_PREP;
            String epId = kind == kind2 ? recentLearning.getEpId() : recentLearning.getId();
            if (epId == null || StringsKt.isBlank(epId) || !new Regex("[A-Za-z0-9_-]{1,100}").matches(epId)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (recentLearning.getKind() == kind2) {
                FlashcardsApiService flashcardsApiService = this.api;
                anonymousClass1.label = 1;
                objDeleteDeck = flashcardsApiService.deleteExamPrep(epId, anonymousClass1);
                if (objDeleteDeck == coroutine_suspended) {
                    return coroutine_suspended;
                }
                response = (Response) objDeleteDeck;
            } else {
                FlashcardsApiService flashcardsApiService2 = this.api;
                anonymousClass1.label = 2;
                objDeleteDeck = flashcardsApiService2.deleteDeck(epId, anonymousClass1);
                if (objDeleteDeck == coroutine_suspended) {
                    return coroutine_suspended;
                }
                response = (Response) objDeleteDeck;
            }
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(objDeleteDeck);
            response = (Response) objDeleteDeck;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDeleteDeck);
            response = (Response) objDeleteDeck;
        }
        if (!response.isSuccessful() || (response.code() != 204 && ((flashcardsResponse = (FlashcardsResponse) response.body()) == null || !flashcardsResponse.isSuccess()))) {
            throw new IllegalStateException("Delete failed");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0072 -> B:19:0x0077). Please report as a decompilation issue!!! */
    @Nullable
    public final Object load(@NotNull Continuation<? super List<RecentLearning>> continuation) {
        AnonymousClass1 anonymousClass1;
        RecentLearningRepository recentLearningRepository;
        List arrayList;
        RecentLearningRepository recentLearningRepository2;
        int i;
        Object deckList$default;
        List<RecentLearning> list;
        LinkedHashMap linkedHashMap;
        String epId;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                recentLearningRepository = this;
            } else {
                recentLearningRepository = this;
                anonymousClass1 = recentLearningRepository.new AnonymousClass1(continuation);
            }
        } else {
            recentLearningRepository = this;
            anonymousClass1 = recentLearningRepository.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            recentLearningRepository2 = recentLearningRepository;
            i = 1;
            FlashcardsApiService flashcardsApiService = recentLearningRepository2.api;
            Integer numBoxInt = Boxing.boxInt(i);
            Integer numBoxInt2 = Boxing.boxInt(100);
            Integer numBoxInt3 = Boxing.boxInt(1);
            anonymousClass1.L$0 = recentLearningRepository2;
            anonymousClass1.L$1 = arrayList;
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 1;
            deckList$default = FlashcardsApiService.DefaultImpls.getDeckList$default(flashcardsApiService, "ACTIVE", numBoxInt, numBoxInt2, null, numBoxInt3, anonymousClass1, 8, null);
            if (deckList$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = deckList$default;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = anonymousClass1.I$0;
            list = (List) anonymousClass1.L$1;
            RecentLearningRepository recentLearningRepository3 = (RecentLearningRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            recentLearningRepository2 = recentLearningRepository3;
        }
        FlashcardsResponse flashcardsResponse = (FlashcardsResponse) obj;
        if (flashcardsResponse.isSuccess()) {
            throw new IllegalStateException("Could not load recent learning");
        }
        List list2 = list;
        RecentLearning.Companion companion = RecentLearning.INSTANCE;
        Object data = flashcardsResponse.getData();
        if (data != null) {
            throw new IllegalStateException("Missing recent learning data");
        }
        CollectionsKt.addAll(list2, companion.from((FlashcardsDeckList) data));
        FlashcardsPagination pagination = flashcardsResponse.getPagination();
        if (pagination != null || (!pagination.getHasNext() && i >= pagination.getTotalPages())) {
            linkedHashMap = new LinkedHashMap();
            for (RecentLearning recentLearning : list) {
                RecentLearning.Kind kind = recentLearning.getKind();
                epId = recentLearning.getEpId();
                if (epId == null) {
                    epId = recentLearning.getId();
                }
                str = kind + ":" + epId;
                if (linkedHashMap.get(str) != null || recentLearning.getOwned()) {
                    linkedHashMap.put(str, recentLearning);
                }
            }
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return CollectionsKt.toList(collectionValues);
        }
        if (pagination.getPage() != 0 && pagination.getPage() != i) {
            throw new IllegalStateException("Invalid list pagination");
        }
        i++;
        arrayList = list;
        FlashcardsApiService flashcardsApiService2 = recentLearningRepository2.api;
        Integer numBoxInt4 = Boxing.boxInt(i);
        Integer numBoxInt5 = Boxing.boxInt(100);
        Integer numBoxInt6 = Boxing.boxInt(1);
        anonymousClass1.L$0 = recentLearningRepository2;
        anonymousClass1.L$1 = arrayList;
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 1;
        deckList$default = FlashcardsApiService.DefaultImpls.getDeckList$default(flashcardsApiService2, "ACTIVE", numBoxInt4, numBoxInt5, null, numBoxInt6, anonymousClass1, 8, null);
        if (deckList$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        list = arrayList;
        obj = deckList$default;
        FlashcardsResponse flashcardsResponse2 = (FlashcardsResponse) obj;
        if (flashcardsResponse2.isSuccess()) {
            throw new IllegalStateException("Could not load recent learning");
        }
        List list3 = list;
        RecentLearning.Companion companion2 = RecentLearning.INSTANCE;
        Object data2 = flashcardsResponse2.getData();
        if (data2 != null) {
            throw new IllegalStateException("Missing recent learning data");
        }
        CollectionsKt.addAll(list3, companion2.from((FlashcardsDeckList) data2));
        FlashcardsPagination pagination2 = flashcardsResponse2.getPagination();
        if (pagination2 != null) {
        }
        linkedHashMap = new LinkedHashMap();
        while (r1.hasNext()) {
            RecentLearning.Kind kind2 = recentLearning.getKind();
            epId = recentLearning.getEpId();
            if (epId == null) {
                epId = recentLearning.getId();
            }
            str = kind2 + ":" + epId;
            if (linkedHashMap.get(str) != null) {
            }
            linkedHashMap.put(str, recentLearning);
        }
        Collection collectionValues2 = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues2);
    }
}
