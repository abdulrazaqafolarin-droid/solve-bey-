package com.mathsolvenow.panda.ui.studyset;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationStore.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 02\u00020\u0001:\u00010B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010%\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001fR\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001f¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationStore;", "", "Landroid/content/Context;", "context", "", "env", "uid", "entrance", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;", "attempt", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "draft", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "input", "", "remember", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;)V", "forgetAttempt", "()V", "saveDraft", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "clearDraft", "key", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "getEntrance", "()Ljava/lang/String;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "preferences", "Lcom/google/gson/Gson;", "c", "Lcom/google/gson/Gson;", "gson", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "scope", "e", "attemptKey", "f", "draftKey", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetCreationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationStore.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class StudySetCreationStore {

    @NotNull
    public static final Object g = new Object();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String entrance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SharedPreferences preferences;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Gson gson;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String attemptKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String draftKey;

    public StudySetCreationStore(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "env");
        Intrinsics.checkNotNullParameter(str2, "uid");
        Intrinsics.checkNotNullParameter(str3, "entrance");
        this.entrance = str3;
        this.preferences = context.getSharedPreferences("study_set_native_creation", 0);
        this.gson = new Gson();
        String str4 = a(str) + ":" + a(str2);
        this.scope = str4;
        this.attemptKey = "study-set-attempt.v1:" + str4;
        this.draftKey = "study-set-creation.v1:" + str4 + ":" + str3;
    }

    public final String a(String value) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(value, C.UTF8_NAME);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    @Nullable
    public final StudySetCreationAttempt attempt() {
        StudySetCreationAttempt studySetCreationAttempt = null;
        String string = this.preferences.getString(this.attemptKey, null);
        if (string != null) {
            studySetCreationAttempt = (StudySetCreationAttempt) this.gson.fromJson(string, StudySetCreationAttempt.class);
            StudySetCreationPolicy.INSTANCE.body(studySetCreationAttempt.getInput());
            if (studySetCreationAttempt.getStartedAt() <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        return studySetCreationAttempt;
    }

    public final void b(String key, String value) {
        if (!this.preferences.edit().putString(key, value).commit() || !Intrinsics.areEqual(this.preferences.getString(key, null), value)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void clearDraft() {
        if (!this.preferences.edit().remove(this.draftKey).commit()) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void complete() {
        synchronized (g) {
            if (!this.preferences.edit().remove(this.attemptKey).remove(this.draftKey).commit()) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Nullable
    public final StudySetCreationInput draft() {
        Object obj;
        String string = this.preferences.getString(this.draftKey, null);
        if (string == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            JsonObject asJsonObject = JsonParser.parseString(string).getAsJsonObject();
            long jCurrentTimeMillis = System.currentTimeMillis() - asJsonObject.get("savedAt").getAsLong();
            if (0 > jCurrentTimeMillis || jCurrentTimeMillis >= 86400001) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Object objFromJson = this.gson.fromJson(asJsonObject.get("input"), StudySetCreationInput.class);
            StudySetCreationInput studySetCreationInput = (StudySetCreationInput) objFromJson;
            StudySetCreationPolicy studySetCreationPolicy = StudySetCreationPolicy.INSTANCE;
            Intrinsics.checkNotNull(studySetCreationInput);
            studySetCreationPolicy.body(studySetCreationInput);
            obj = Result.constructor-impl((StudySetCreationInput) objFromJson);
            return (StudySetCreationInput) (Result.isFailure-impl(obj) ? null : obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void forgetAttempt() {
        if (!this.preferences.edit().remove(this.attemptKey).commit()) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @NotNull
    public final String getEntrance() {
        return this.entrance;
    }

    public final void remember(@NotNull StudySetCreationInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        synchronized (g) {
            if (attempt() != null) {
                throw new IllegalStateException("Check failed.");
            }
            StudySetCreationPolicy.INSTANCE.body(input);
            String str = this.attemptKey;
            String json = this.gson.toJson(new StudySetCreationAttempt(input, System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            b(str, json);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void saveDraft(@NotNull StudySetCreationInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        StudySetCreationPolicy.INSTANCE.body(input);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("savedAt", Long.valueOf(System.currentTimeMillis()));
        jsonObject.add("input", this.gson.toJsonTree(input));
        String str = this.draftKey;
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        b(str, string);
    }
}
