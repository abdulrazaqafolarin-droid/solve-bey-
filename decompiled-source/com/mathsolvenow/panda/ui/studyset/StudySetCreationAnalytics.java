package com.mathsolvenow.panda.ui.studyset;

import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B/\u0012&\b\u0002\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u000bJ\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J#\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001e\u0010\u000bJ\u0015\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0011J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\rJ+\u0010$\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00032\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0004H\u0002¢\u0006\u0004\b$\u0010%R2\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAnalytics;", "", "Lkotlin/Function2;", "", "", "", "rawSink", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "source", "sourceChosen", "(Ljava/lang/String;)V", "photoTaken", "()V", "", "success", "photoUpload", "(Z)V", "stage", "fileUploadFailed", "images", "generationStarted", "", "deckId", "", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationResource;", "resources", "created", "(JLjava/util/List;)V", "reason", "creationFailed", "allowed", "consentDecided", "consentShown", RewardPlus.NAME, "params", "a", "(Ljava/lang/String;Ljava/util/Map;)V", "Lkotlin/jvm/functions/Function2;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetCreationAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationAnalytics.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1740#2,3:92\n*S KotlinDebug\n*F\n+ 1 StudySetCreationAnalytics.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationAnalytics\n*L\n64#1:92,3\n*E\n"})
public final class StudySetCreationAnalytics {

    @NotNull
    public static final String PHOTO_SOURCE = "AI notes";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, Map<String, ? extends Object>, Unit> rawSink;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationAnalytics$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationAnalytics.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, FirebaseLogger.class, "logEvent", "logEvent(Ljava/lang/String;Ljava/util/Map;)V", 0);
        }

        public final void a(String str, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(map, "p1");
            ((FirebaseLogger) ((CallableReference) this).receiver).logEvent(str, map);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) obj, (Map) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StudySetCreationAnalytics() {
        Function2 function2 = null;
        this(function2, 1, function2);
    }

    public final void a(String name, Map<String, ? extends Object> params) {
        try {
            this.rawSink.invoke(name, params);
        } catch (RuntimeException unused) {
        }
    }

    public final void consentDecided(boolean allowed) {
        a(allowed ? "ai_consent_allow_click" : "ai_consent_decline_click", MapsKt.mapOf(TuplesKt.to("source", "aio")));
    }

    public final void consentShown() {
        a("ai_consent_popup_exposure", MapsKt.mapOf(TuplesKt.to("source", "aio")));
    }

    public final void created(long deckId, @NotNull List<StudySetCreationResource> resources) {
        String type;
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (!resources.isEmpty()) {
            List<StudySetCreationResource> list = resources;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (Intrinsics.areEqual(((StudySetCreationResource) it.next()).getType(), "IMAGE"));
            }
            a("Flashcard_iOS_UpPhoto_DeckSuccess", MapsKt.mapOf(TuplesKt.to("source", PHOTO_SOURCE)));
            a("Flashcard_iOS_Creation_Success", MapsKt.mapOf(new Pair[]{TuplesKt.to("source", PHOTO_SOURCE), TuplesKt.to("deckId", Long.valueOf(deckId)), TuplesKt.to("Filetype", "IMAGE")}));
            return;
        }
        Pair pair = TuplesKt.to("source", "normal");
        StudySetCreationResource studySetCreationResource = (StudySetCreationResource) CollectionsKt.firstOrNull(resources);
        if (studySetCreationResource == null || (type = studySetCreationResource.getType()) == null) {
            type = "";
        }
        a("Flashcard_iOS_Creation_Success", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("fileType", type), TuplesKt.to("deckId", Long.valueOf(deckId))}));
    }

    public final void creationFailed(@Nullable String reason) {
        String str;
        if (Intrinsics.areEqual(reason, "EXCEED_LIMIT")) {
            str = "reach_limit";
        } else {
            str = Intrinsics.areEqual(reason, "INVALID_RESPONSE") ? "empty_response" : "network_request_failure";
        }
        a("Flashcard_iOS_Upfile_Failure", MapsKt.mapOf(new Pair[]{TuplesKt.to("stage", "createDeck_afterFileUploaded"), TuplesKt.to("reason", str)}));
    }

    public final void fileUploadFailed(@NotNull String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        a("Flashcard_iOS_Upfile_Failure", MapsKt.mapOf(new Pair[]{TuplesKt.to("stage", stage), TuplesKt.to("reason", "network_request_failure")}));
    }

    public final void generationStarted(boolean images) {
        a("AS_iOS_Notes_Start_Generating", MapsKt.mapOf(TuplesKt.to("source", PHOTO_SOURCE)));
        if (images) {
            a("Flashcard_iOS_UpPhoto_Generate", MapsKt.mapOf(TuplesKt.to("source", PHOTO_SOURCE)));
        }
    }

    public final void photoTaken() {
        a("Flashcard_iOS_UpPhoto_take", MapsKt.mapOf(TuplesKt.to("source", PHOTO_SOURCE)));
    }

    public final void photoUpload(boolean success) {
        a(success ? "Flashcard_iOS_UpPhoto_PhotoSuccess" : "Flashcard_iOS_UpPhoto_PhotoFail", MapsKt.mapOf(TuplesKt.to("source", PHOTO_SOURCE)));
    }

    public final void sourceChosen(@NotNull String source) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        int iHashCode = source.hashCode();
        if (iHashCode != -989034367) {
            if (iHashCode != 95852938) {
                if (iHashCode != 97434231 || !source.equals("files")) {
                    return;
                } else {
                    str = "iphone_files";
                }
            } else if (!source.equals("drive")) {
                return;
            } else {
                str = "google_drive";
            }
        } else if (!source.equals("photos")) {
            return;
        } else {
            str = "camera_photos";
        }
        a("upload_sheet_item_click", MapsKt.mapOf(TuplesKt.to("item_name", str)));
        if (Intrinsics.areEqual(source, "photos")) {
            a("Flashcard_iOS_UpPhoto", MapsKt.emptyMap());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StudySetCreationAnalytics(@NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "rawSink");
        this.rawSink = function2;
    }

    public /* synthetic */ StudySetCreationAnalytics(Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new AnonymousClass1(FirebaseLogger.INSTANCE) : function2);
    }
}
