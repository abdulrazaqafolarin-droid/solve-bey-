package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepHostPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010#R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy;", "", "<init>", "()V", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "allowedAsset", "(Ljava/lang/String;)Z", "url", "trustedPage", "Lcom/google/gson/JsonObject;", "payload", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "pageRoute", "(Lcom/google/gson/JsonObject;)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "raw", "nonce", AppWebPayload.PRESENTATION_PAGE, "pendingNavigationId", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "parse", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "environment", "script", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "requestMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "action", "allowed", "studyResult", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;Z)Ljava/lang/String;", "grant", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;)Ljava/lang/String;", "ORIGIN", "Ljava/lang/String;", "ASSET", "URL", "", "a", "Ljava/util/Set;", "getActions", "()Ljava/util/Set;", "actions", "Action", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepHostPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepHostPolicy.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1#2:169\n1761#3,3:170\n1761#3,3:173\n*S KotlinDebug\n*F\n+ 1 ExamPrepHostPolicy.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy\n*L\n74#1:170,3\n90#1:173,3\n*E\n"})
public final class ExamPrepHostPolicy {

    @NotNull
    public static final String ASSET = "solvely_h5/exam_prep/page/exam-prep.html";

    @NotNull
    public static final String ORIGIN = "https://appassets.androidplatform.net";

    @NotNull
    public static final String URL = "https://appassets.androidplatform.net/assets/solvely_h5/exam_prep/page/exam-prep.html";

    @NotNull
    public static final ExamPrepHostPolicy INSTANCE = new ExamPrepHostPolicy();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> actions = SetsKt.setOf(new String[]{"setSystemBars", "closePage", "popToRoot", "sheetState", "navigationResult", "refreshStudySetList", "openPrepPage", "requestMockExamAccess", "requestMockExamPreviewAccess", "shareMockExam", "printMockExam", "logEvent", "onClick", "getLastUsedStudyTool", "setLastUsedStudyTool", "dismissDetailInsight", "getStudyToolAccess", "requestStudyToolAccess", "getAIConsent", "allowAIConsent", "openPrivacyPolicy"});

    /* JADX INFO: compiled from: ExamPrepHostPolicy.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u000b¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "", "", "type", "Lcom/google/gson/JsonObject;", "payload", AppWebPayload.PRESENTATION_PAGE, "id", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/google/gson/JsonObject;", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/JsonObject;", "getPayload", "c", "getPage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Action {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final JsonObject payload;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String page;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String id;

        public Action(@NotNull String str, @NotNull JsonObject jsonObject, @NotNull String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(jsonObject, "payload");
            Intrinsics.checkNotNullParameter(str2, AppWebPayload.PRESENTATION_PAGE);
            this.type = str;
            this.payload = jsonObject;
            this.page = str2;
            this.id = str3;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, JsonObject jsonObject, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = action.type;
            }
            if ((i & 2) != 0) {
                jsonObject = action.payload;
            }
            if ((i & 4) != 0) {
                str2 = action.page;
            }
            if ((i & 8) != 0) {
                str3 = action.id;
            }
            return action.copy(str, jsonObject, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonObject getPayload() {
            return this.payload;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPage() {
            return this.page;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final Action copy(@NotNull String type, @NotNull JsonObject payload, @NotNull String page, @Nullable String id) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(page, AppWebPayload.PRESENTATION_PAGE);
            return new Action(type, payload, page, id);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.areEqual(this.type, action.type) && Intrinsics.areEqual(this.payload, action.payload) && Intrinsics.areEqual(this.page, action.page) && Intrinsics.areEqual(this.id, action.id);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getPage() {
            return this.page;
        }

        @NotNull
        public final JsonObject getPayload() {
            return this.payload;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.payload.hashCode()) * 31) + this.page.hashCode()) * 31;
            String str = this.id;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(type=" + this.type + ", payload=" + this.payload + ", page=" + this.page + ", id=" + this.id + ")";
        }

        public /* synthetic */ Action(String str, JsonObject jsonObject, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, jsonObject, str2, (i & 8) != 0 ? null : str3);
        }
    }

    public static /* synthetic */ Action parse$default(ExamPrepHostPolicy examPrepHostPolicy, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        return examPrepHostPolicy.parse(str, str2, str3, str4);
    }

    public final boolean allowedAsset(@Nullable String path) {
        if (path == null || StringsKt.contains$default(path, "..", false, 2, (Object) null) || StringsKt.contains$default(path, '%', false, 2, (Object) null) || StringsKt.contains$default(path, '\\', false, 2, (Object) null)) {
            return false;
        }
        return StringsKt.startsWith$default(path, "/assets/solvely_h5/exam_prep/", false, 2, (Object) null) || StringsKt.startsWith$default(path, "/assets/solvely_h5/Shared/", false, 2, (Object) null);
    }

    @NotNull
    public final Set<String> getActions() {
        return actions;
    }

    @NotNull
    public final String grant(@NotNull Action action) {
        String asString;
        Intrinsics.checkNotNullParameter(action, "action");
        boolean zAreEqual = Intrinsics.areEqual(action.getType(), "requestMockExamPreviewAccess");
        String str = zAreEqual ? "epv2-mock-exam-preview-access-granted" : "epv2-mock-exam-access-granted";
        JsonObject jsonObject = new JsonObject();
        if (zAreEqual) {
            JsonElement jsonElement = action.getPayload().get("action");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "view-more";
            }
            jsonObject.addProperty("action", asString);
        }
        return "window.dispatchEvent(new CustomEvent('" + str + "',{detail:" + jsonObject + "}));";
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    @Nullable
    public final ExamPrepRoute pageRoute(@NotNull JsonObject payload) {
        Object obj;
        ExamPrepRoute examPrepRoutePlan;
        String asString;
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            Result.Companion companion = Result.Companion;
            JsonElement jsonElement = payload.get("entry");
            String asString2 = jsonElement != null ? jsonElement.getAsString() : null;
            if (Intrinsics.areEqual(asString2, "create")) {
                examPrepRoutePlan = ExamPrepRoute.INSTANCE.create();
            } else {
                if (Intrinsics.areEqual(asString2, "plan")) {
                    JsonObject asJsonObject = payload.getAsJsonObject("location");
                    if (asJsonObject == null) {
                        return null;
                    }
                    JsonElement jsonElement2 = asJsonObject.get(CampaignEx.JSON_KEY_TITLE);
                    if (jsonElement2 == null) {
                        asString = null;
                    } else {
                        if (!jsonElement2.isJsonPrimitive()) {
                            jsonElement2 = null;
                        }
                        if (jsonElement2 != null) {
                            asString = jsonElement2.getAsString();
                        } else {
                            asString = null;
                        }
                    }
                    ExamPrepLocation examPrepLocationFrom = ExamPrepLocation.INSTANCE.from(asJsonObject, asString);
                    if (examPrepLocationFrom != null && !examPrepLocationFrom.getFailed()) {
                        if (new Regex("[A-Za-z0-9_-]{1,100}").matches(examPrepLocationFrom.getEpId())) {
                            examPrepRoutePlan = ExamPrepRoute.INSTANCE.plan(examPrepLocationFrom);
                        }
                    }
                    return null;
                }
                examPrepRoutePlan = null;
            }
            obj = Result.constructor-impl(examPrepRoutePlan);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (ExamPrepRoute) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX WARN: Code duplicated, block: B:243:0x0364  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa A[Catch: all -> 0x00c7, TRY_ENTER, TryCatch #0 {all -> 0x00c7, blocks: (B:6:0x0033, B:9:0x003c, B:16:0x0054, B:19:0x005b, B:21:0x0061, B:24:0x006a, B:27:0x0071, B:29:0x0080, B:32:0x0089, B:35:0x0092, B:45:0x00af, B:49:0x00bc, B:51:0x00c2, B:55:0x00cc, B:59:0x00d6, B:64:0x00e0, B:66:0x00e6, B:71:0x00f0, B:75:0x00fd, B:80:0x0113, B:83:0x0123, B:85:0x0129, B:87:0x012f, B:92:0x013d, B:95:0x0148, B:97:0x015d, B:99:0x0163, B:103:0x016b, B:108:0x0181, B:110:0x0189, B:112:0x018f, B:114:0x019a, B:116:0x01a2, B:118:0x01a8, B:120:0x01b3, B:122:0x01c8, B:124:0x01ce, B:128:0x01d6, B:131:0x01ec, B:148:0x0225, B:150:0x022d, B:152:0x0233, B:156:0x0249, B:158:0x0251, B:160:0x0257, B:134:0x01f6, B:135:0x01fa, B:137:0x0200, B:139:0x020c, B:141:0x0212, B:166:0x0265, B:168:0x026b, B:170:0x0273, B:172:0x0279, B:174:0x027f, B:176:0x0287, B:178:0x028d, B:180:0x0293, B:182:0x029b, B:184:0x02a1, B:189:0x02aa, B:191:0x02b0, B:193:0x02b6, B:195:0x02bc, B:197:0x02c2, B:202:0x02cb, B:204:0x02d1, B:206:0x02d7, B:208:0x02dd, B:210:0x02e8, B:212:0x02f0, B:214:0x02f6, B:219:0x02ff, B:221:0x0308, B:223:0x031b, B:226:0x0325, B:227:0x0329, B:229:0x032f, B:231:0x033b, B:233:0x0341, B:238:0x034f, B:240:0x0355, B:247:0x036a, B:249:0x0372, B:251:0x0378, B:254:0x0382, B:258:0x039b, B:261:0x03a5, B:265:0x03bd, B:267:0x03d0, B:269:0x03d8, B:272:0x03e0, B:275:0x03e7, B:277:0x03f0, B:280:0x03f8, B:284:0x0400, B:44:0x00aa), top: B:294:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    @Nullable
    public final Action parse(@NotNull String raw, @NotNull String nonce, @NotNull String page, @Nullable String pendingNavigationId) {
        Object obj;
        Object obj2;
        String asString;
        String asString2;
        JsonObject jsonObject;
        boolean z;
        boolean z2;
        String asString3;
        JsonElement jsonElement;
        String asString4;
        JsonElement jsonElement2;
        JsonPrimitive asJsonPrimitive;
        JsonElement jsonElement3;
        JsonPrimitive asJsonPrimitive2;
        JsonElement jsonElement4;
        JsonPrimitive asJsonPrimitive3;
        JsonElement jsonElement5;
        JsonPrimitive asJsonPrimitive4;
        JsonElement jsonElement6;
        JsonPrimitive asJsonPrimitive5;
        JsonElement jsonElement7;
        String asString5;
        JsonElement jsonElement8;
        String asString6;
        String asString7;
        JsonElement jsonElement9;
        String asString8;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(page, AppWebPayload.PRESENTATION_PAGE);
        try {
            Result.Companion companion = Result.Companion;
            if (raw.length() <= 2000000) {
                try {
                    if (trustedPage(page)) {
                        JsonObject asJsonObject = JsonParser.parseString(raw).getAsJsonObject();
                        JsonElement jsonElement10 = asJsonObject.get("nonce");
                        if (!Intrinsics.areEqual(jsonElement10 != null ? jsonElement10.getAsString() : null, nonce)) {
                            return null;
                        }
                        JsonElement jsonElement11 = asJsonObject.get(AppWebPayload.PRESENTATION_PAGE);
                        if (jsonElement11 == null || (asString = jsonElement11.getAsString()) == null) {
                            return null;
                        }
                        if (!trustedPage(asString)) {
                            return null;
                        }
                        JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("message");
                        JsonElement jsonElement12 = asJsonObject2.get("type");
                        if (jsonElement12 == null || (asString2 = jsonElement12.getAsString()) == null) {
                            return null;
                        }
                        if (!actions.contains(asString2)) {
                            return null;
                        }
                        JsonElement jsonElement13 = asJsonObject2.get("payload");
                        if (jsonElement13 == null) {
                            jsonObject = new JsonObject();
                        } else {
                            if (!jsonElement13.isJsonObject()) {
                                jsonElement13 = null;
                            }
                            if (jsonElement13 == null || (jsonObject = jsonElement13.getAsJsonObject()) == null) {
                                jsonObject = new JsonObject();
                            }
                        }
                        if (!Intrinsics.areEqual(asString2, "navigationResult") || pendingNavigationId == null) {
                            z = false;
                        } else {
                            JsonElement jsonElement14 = jsonObject.get("requestId");
                            if (Intrinsics.areEqual(jsonElement14 != null ? jsonElement14.getAsString() : null, pendingNavigationId)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (!Intrinsics.areEqual(asString, page) && !z) {
                            return null;
                        }
                        JsonElement jsonElement15 = asJsonObject2.get("id");
                        String asString9 = jsonElement15 != null ? jsonElement15.getAsString() : null;
                        if (asString9 != null && !new Regex("[A-Za-z0-9_-]{1,120}").matches(asString9)) {
                            return null;
                        }
                        if (SetsKt.setOf(new String[]{"getLastUsedStudyTool", "getAIConsent", "allowAIConsent"}).contains(asString2) && asString9 == null) {
                            return null;
                        }
                        if (SetsKt.setOf(new String[]{"getLastUsedStudyTool", "setLastUsedStudyTool"}).contains(asString2) && ((jsonElement9 = jsonObject.get("id")) == null || (asString8 = jsonElement9.getAsString()) == null || !new Regex("[A-Za-z0-9_-]{1,100}").matches(asString8))) {
                            return null;
                        }
                        if (Intrinsics.areEqual(asString2, "setLastUsedStudyTool")) {
                            Set of = SetsKt.setOf(new String[]{"quiz", "flashcard", "study-guide"});
                            JsonElement jsonElement16 = jsonObject.get("tool");
                            if (!CollectionsKt.contains(of, jsonElement16 != null ? jsonElement16.getAsString() : null)) {
                                return null;
                            }
                        }
                        if (SetsKt.setOf(new String[]{"getStudyToolAccess", "requestStudyToolAccess"}).contains(asString2)) {
                            if (asString9 == null || (jsonElement7 = jsonObject.get("epId")) == null || (asString5 = jsonElement7.getAsString()) == null || !new Regex("[A-Za-z0-9_-]{1,100}").matches(asString5) || (jsonElement8 = jsonObject.get("outlineId")) == null || (asString6 = jsonElement8.getAsString()) == null || !new Regex("[A-Za-z0-9_-]{1,100}").matches(asString6)) {
                                return null;
                            }
                            Set of2 = SetsKt.setOf(new String[]{"flashCard", "quiz", "studyGuide"});
                            JsonElement jsonElement17 = jsonObject.get("tool");
                            if (!CollectionsKt.contains(of2, jsonElement17 != null ? jsonElement17.getAsString() : null)) {
                                return null;
                            }
                            List listListOf = CollectionsKt.listOf(new String[]{"topicGroupId", "topicId"});
                            if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                                Iterator it = listListOf.iterator();
                                while (it.hasNext()) {
                                    JsonElement jsonElement18 = jsonObject.get((String) it.next());
                                    if (!((jsonElement18 == null || (asString7 = jsonElement18.getAsString()) == null || !new Regex("[0-9]{1,15}").matches(asString7)) ? false : true)) {
                                        return null;
                                    }
                                }
                            }
                            JsonElement jsonElement19 = jsonObject.get("packageId");
                            if (jsonElement19 != null && !jsonElement19.isJsonNull()) {
                                String asString10 = jsonElement19.getAsString();
                                Intrinsics.checkNotNullExpressionValue(asString10, "getAsString(...)");
                                if (!new Regex("[0-9]{1,15}").matches(asString10)) {
                                    return null;
                                }
                            }
                            JsonElement jsonElement20 = jsonObject.get("isExamPackage");
                            if (jsonElement20 != null && (!jsonElement20.isJsonPrimitive() || !jsonElement20.getAsJsonPrimitive().isBoolean())) {
                                return null;
                            }
                        }
                        if (Intrinsics.areEqual(asString2, "sheetState") && ((jsonElement4 = jsonObject.get("scrollTop")) == null || (asJsonPrimitive3 = jsonElement4.getAsJsonPrimitive()) == null || !asJsonPrimitive3.isNumber() || (jsonElement5 = jsonObject.get("keyboardVisible")) == null || (asJsonPrimitive4 = jsonElement5.getAsJsonPrimitive()) == null || !asJsonPrimitive4.isBoolean() || (jsonElement6 = jsonObject.get("busy")) == null || (asJsonPrimitive5 = jsonElement6.getAsJsonPrimitive()) == null || !asJsonPrimitive5.isBoolean())) {
                            return null;
                        }
                        if (Intrinsics.areEqual(asString2, "sheetState") && jsonObject.has("awaitingDecision") && ((jsonElement3 = jsonObject.get("awaitingDecision")) == null || (asJsonPrimitive2 = jsonElement3.getAsJsonPrimitive()) == null || !asJsonPrimitive2.isBoolean())) {
                            return null;
                        }
                        if (Intrinsics.areEqual(asString2, "navigationResult") && ((jsonElement = jsonObject.get("requestId")) == null || (asString4 = jsonElement.getAsString()) == null || !new Regex("[A-Za-z0-9_-]{1,120}").matches(asString4) || (jsonElement2 = jsonObject.get(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) == null || (asJsonPrimitive = jsonElement2.getAsJsonPrimitive()) == null || !asJsonPrimitive.isBoolean())) {
                            return null;
                        }
                        if (Intrinsics.areEqual(asString2, "setSystemBars")) {
                            List listListOf2 = CollectionsKt.listOf(new String[]{"top", "bottom"});
                            if (!(listListOf2 instanceof Collection) || !listListOf2.isEmpty()) {
                                Iterator it2 = listListOf2.iterator();
                                while (it2.hasNext()) {
                                    JsonElement jsonElement21 = jsonObject.get((String) it2.next());
                                    if (jsonElement21 == null) {
                                        z2 = false;
                                    } else {
                                        if (!jsonElement21.isJsonPrimitive() || !jsonElement21.getAsJsonPrimitive().isString()) {
                                            jsonElement21 = null;
                                        }
                                        if (jsonElement21 == null || (asString3 = jsonElement21.getAsString()) == null || !new Regex("#[0-9a-fA-F]{6}").matches(asString3)) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                    if (!z2) {
                                        return null;
                                    }
                                }
                            }
                        }
                        JsonElement jsonElement22 = jsonObject.get("action");
                        String asString11 = jsonElement22 != null ? jsonElement22.getAsString() : null;
                        if (Intrinsics.areEqual(asString2, "requestMockExamAccess") && asString11 != null && !SetsKt.setOf(new String[]{"start_exam", "continue", "review", "practice_weak_topics"}).contains(asString11)) {
                            return null;
                        }
                        if (Intrinsics.areEqual(asString2, "requestMockExamPreviewAccess") && asString11 != null && !SetsKt.setOf(new String[]{"view-more", "share", "print"}).contains(asString11)) {
                            return null;
                        }
                        if (SetsKt.setOf(new String[]{"shareMockExam", "printMockExam"}).contains(asString2)) {
                            JsonElement jsonElement23 = jsonObject.get("html");
                            String asString12 = jsonElement23 != null ? jsonElement23.getAsString() : null;
                            if (asString12 != null && !StringsKt.isBlank(asString12)) {
                                JsonElement jsonElement24 = jsonObject.get(CampaignEx.JSON_KEY_TITLE);
                                String asString13 = jsonElement24 != null ? jsonElement24.getAsString() : null;
                                if (asString13 == null || StringsKt.isBlank(asString13)) {
                                    return null;
                                }
                            }
                            return null;
                        }
                        obj2 = Result.constructor-impl(new Action(asString2, jsonObject, page, asString9));
                        obj = null;
                        return (Action) (Result.isFailure-impl(obj2) ? obj : obj2);
                    }
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    @Nullable
    public final JsonObject requestMessage(@NotNull String raw, @NotNull String nonce, @NotNull String page) {
        Object obj;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(page, AppWebPayload.PRESENTATION_PAGE);
        try {
            Result.Companion companion = Result.Companion;
            if (raw.length() <= 2000000 && trustedPage(page)) {
                JsonObject asJsonObject2 = JsonParser.parseString(raw).getAsJsonObject();
                JsonElement jsonElement5 = asJsonObject2.get("nonce");
                if (Intrinsics.areEqual(jsonElement5 != null ? jsonElement5.getAsString() : null, nonce)) {
                    JsonElement jsonElement6 = asJsonObject2.get(AppWebPayload.PRESENTATION_PAGE);
                    if (!Intrinsics.areEqual(jsonElement6 != null ? jsonElement6.getAsString() : null, page) || (asJsonObject = asJsonObject2.getAsJsonObject("message")) == null || (jsonElement = asJsonObject.get("type")) == null || !jsonElement.isJsonPrimitive() || (jsonElement2 = asJsonObject.get("requestId")) == null || !jsonElement2.isJsonPrimitive() || !SetsKt.setOf(new String[]{"request", "cancelRequest"}).contains(asJsonObject.get("type").getAsString())) {
                        return null;
                    }
                    if (asJsonObject.has("operation") && ((jsonElement4 = asJsonObject.get("operation")) == null || !jsonElement4.isJsonPrimitive())) {
                        return null;
                    }
                    if (asJsonObject.has("payload") && ((jsonElement3 = asJsonObject.get("payload")) == null || !jsonElement3.isJsonObject())) {
                        return null;
                    }
                    obj = Result.constructor-impl(asJsonObject);
                    return (JsonObject) (Result.isFailure-impl(obj) ? null : obj);
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @NotNull
    public final String script(@NotNull JsonObject environment, @NotNull String nonce) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        JsonObject jsonObjectDeepCopy = environment.deepCopy();
        jsonObjectDeepCopy.remove("solvingHeaders");
        jsonObjectDeepCopy.remove("courseHeaders");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("version", 1);
        jsonObject.addProperty("cancel", Boolean.TRUE);
        jsonObject.add("operations", new Gson().toJsonTree(CollectionsKt.listOf(new String[]{"selectMaterials", "uploadMaterial", "releaseMaterials", "selectSolutionHistory"})));
        return StringsKt.trimIndent("\n        if (window.top === window && location.origin + location.pathname === " + new Gson().toJson(URL) + ") {\n          window.__SOLVELY_EP_HOST__ = " + jsonObjectDeepCopy + ";\n          window.__SOLVELY_EP_REQUESTS__ = " + jsonObject + ";\n          window.webkit = window.webkit || {};\n          window.webkit.messageHandlers = window.webkit.messageHandlers || {};\n          window.webkit.messageHandlers.SolvelyEPHost = {postMessage: function(message) {\n            SolvelyEPTransport.postMessage(JSON.stringify({nonce:" + new Gson().toJson(nonce) + ", page:location.href, message:message}));\n          }};\n          window.webkit.messageHandlers.SolvelyEPRequests = {postMessage: function(message) {\n            SolvelyEPRequestTransport.postMessage(JSON.stringify({nonce:" + new Gson().toJson(nonce) + ", page:location.href, message:message}));\n          }};\n          window.ExamPrepH5Bridge = {postMessage: function(raw) {\n            window.webkit.messageHandlers.SolvelyEPHost.postMessage(JSON.parse(raw));\n          }};\n        }\n    ");
    }

    @NotNull
    public final String studyResult(@NotNull Action action, boolean allowed) {
        Intrinsics.checkNotNullParameter(action, "action");
        JsonObject jsonObject = new JsonObject();
        String id = action.getId();
        if (id == null) {
            throw new IllegalStateException("Required value was null.");
        }
        jsonObject.addProperty("id", id);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("allowed", Boolean.valueOf(allowed));
        Unit unit = Unit.INSTANCE;
        jsonObject.add("result", jsonObject2);
        return "window.__nativeBridgeResolvers?.SolvelyEPHost?.(" + jsonObject + ");";
    }

    public final boolean trustedPage(@Nullable String url) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            boolean z = false;
            if (url == null) {
                return false;
            }
            URI uri = new URI(url);
            if (Intrinsics.areEqual(uri.getScheme(), "https") && Intrinsics.areEqual(uri.getHost(), "appassets.androidplatform.net") && uri.getPort() == -1 && uri.getRawUserInfo() == null && Intrinsics.areEqual(uri.getRawPath(), "/assets/solvely_h5/exam_prep/page/exam-prep.html")) {
                z = true;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }
}
