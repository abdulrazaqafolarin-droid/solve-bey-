package com.mathsolvenow.panda.ui.studyset;

import java.net.URI;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetPrintPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetPrintPolicy;", "", "<init>", "()V", "", "method", "", "mainFrame", "url", "localDocument", "(Ljava/lang/String;ZLjava/lang/String;)Z", "value", "inlineRaster", "(Ljava/lang/String;)Z", "optionalIcon", "remoteImage", "fontAsset", "(Ljava/lang/String;)Ljava/lang/String;", "DOCUMENT_URL", "Ljava/lang/String;", "", "MAX_IMAGE_BYTES", "I", "MAX_TOTAL_BYTES", "MAX_IMAGES", "", "a", "Ljava/util/Set;", "getImageTypes", "()Ljava/util/Set;", "imageTypes", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudySetPrintPolicy {

    @NotNull
    public static final String DOCUMENT_URL = "https://appassets.androidplatform.net/study-set-print/document.html";
    public static final int MAX_IMAGES = 32;
    public static final int MAX_IMAGE_BYTES = 5242880;
    public static final int MAX_TOTAL_BYTES = 20971520;

    @NotNull
    public static final StudySetPrintPolicy INSTANCE = new StudySetPrintPolicy();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> imageTypes = SetsKt.setOf(new String[]{"image/png", "image/jpeg", "image/webp", "image/gif"});

    @Nullable
    public final String fontAsset(@NotNull String value) {
        Object obj;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Result.Companion companion = Result.Companion;
            URI uri = new URI(value);
            if (Intrinsics.areEqual(uri.getScheme(), "https") && Intrinsics.areEqual(uri.getHost(), "appassets.androidplatform.net") && uri.getPort() == -1 && uri.getUserInfo() == null && uri.getQuery() == null && uri.getFragment() == null) {
                String rawPath = uri.getRawPath();
                Regex regex = new Regex("/assets/solvely_h5/Shared/fonts/(Inter-(Regular|SemiBold)\\.ttf|katex/KaTeX_[A-Za-z0-9-]+\\.woff2)");
                Intrinsics.checkNotNull(rawPath);
                if (!regex.matches(rawPath)) {
                    return null;
                }
                obj = Result.constructor-impl(StringsKt.removePrefix(rawPath, "/assets/"));
                return (String) (Result.isFailure-impl(obj) ? null : obj);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @NotNull
    public final Set<String> getImageTypes() {
        return imageTypes;
    }

    public final boolean inlineRaster(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.length() <= 6990634 && new Regex("data:image/(png|jpeg|webp|gif);base64,[A-Za-z0-9+/=\\r\\n]+").matches(value);
    }

    public final boolean localDocument(@NotNull String method, boolean mainFrame, @NotNull String url) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        return Intrinsics.areEqual(method, "GET") && mainFrame && Intrinsics.areEqual(url, DOCUMENT_URL);
    }

    public final boolean optionalIcon(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return Intrinsics.areEqual(value, "https://appassets.androidplatform.net/favicon.ico");
    }

    public final boolean remoteImage(@NotNull String value) {
        Object obj;
        String host;
        String host2;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Result.Companion companion = Result.Companion;
            URI uri = new URI(value);
            boolean z = false;
            if (Intrinsics.areEqual(uri.getScheme(), "https") && SetsKt.setOf(new Integer[]{-1, 443}).contains(Integer.valueOf(uri.getPort())) && uri.getUserInfo() == null && uri.getFragment() == null && (Intrinsics.areEqual(uri.getHost(), "storage.googleapis.com") || Intrinsics.areEqual(uri.getHost(), "firebasestorage.googleapis.com") || (((host = uri.getHost()) != null && StringsKt.endsWith$default(host, ".solvely.ai", false, 2, (Object) null)) || ((host2 = uri.getHost()) != null && StringsKt.endsWith$default(host2, ".amazonaws.com", false, 2, (Object) null))))) {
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
