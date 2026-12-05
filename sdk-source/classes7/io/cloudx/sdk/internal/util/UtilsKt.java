package io.cloudx.sdk.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.cloudx.sdk.CloudXLogger;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\u0014\u0010\u0007\u001a\u00020\u0003*\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\n\u001a\u00020\u0003*\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u0001\u001a\f\u0010\u0013\u001a\u00020\u0014*\u00020\bH\u0000\u001a \u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001H\u0000¨\u0006\u001a"}, d2 = {"randomUUID", "", "toInt", "", "", "escapeSemicolons", "encodeBase64", "dpToPx", "Landroid/content/Context;", "dp", "pxToDp", "px", "density", "", "utcNowEpochMillis", "", "normalizeAndHash", "dataToHash", "algo", "createIabSharedPreferences", "Landroid/content/SharedPreferences;", "guardDestroyed", "isDestroyed", "logger", "Lio/cloudx/sdk/CloudXLogger;", "method", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt {
    @NotNull
    public static final SharedPreferences createIabSharedPreferences(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public static final int dpToPx(int i, float f) {
        return (int) (i * f);
    }

    @NotNull
    public static final String encodeBase64(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    @NotNull
    public static final String escapeSemicolons(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, ";", "%3B", false, 4, (Object) null);
    }

    public static final boolean guardDestroyed(boolean z, @NotNull CloudXLogger logger, @NotNull String method) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!z) {
            return false;
        }
        CloudXLogger.DefaultImpls.w$default(logger, method + " ignored - ad has been destroyed and cannot be reused", null, 2, null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007c  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    @NotNull
    public static final String normalizeAndHash(@NotNull String dataToHash, @NotNull String algo) throws NoSuchAlgorithmException {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(dataToHash, "dataToHash");
        Intrinsics.checkNotNullParameter(algo, "algo");
        String lowerCase = StringsKt.trim(dataToHash).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = algo.hashCode();
        if (iHashCode == -903629273) {
            if (algo.equals("sha256")) {
                str = "SHA-256";
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                byte[] bytes = lowerCase.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (Intrinsics.areEqual(str, "MD5")) {
                    i = 32;
                } else if (Intrinsics.areEqual(str, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1)) {
                    i = 40;
                } else {
                    i = 64;
                }
                return StringsKt.padStart(string, i, '0');
            }
            throw new IllegalArgumentException("Unsupported hash algorithm: " + algo);
        }
        if (iHashCode == 107902) {
            if (algo.equals("md5")) {
                str = "MD5";
                MessageDigest messageDigest2 = MessageDigest.getInstance(str);
                byte[] bytes2 = lowerCase.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                String string2 = new BigInteger(1, messageDigest2.digest(bytes2)).toString(16);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                if (Intrinsics.areEqual(str, "MD5")) {
                    i = 32;
                } else if (Intrinsics.areEqual(str, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1)) {
                    i = 40;
                } else {
                    i = 64;
                }
                return StringsKt.padStart(string2, i, '0');
            }
            throw new IllegalArgumentException("Unsupported hash algorithm: " + algo);
        }
        if (iHashCode == 3528965 && algo.equals("sha1")) {
            str = AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1;
            MessageDigest messageDigest3 = MessageDigest.getInstance(str);
            byte[] bytes3 = lowerCase.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            String string3 = new BigInteger(1, messageDigest3.digest(bytes3)).toString(16);
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            if (Intrinsics.areEqual(str, "MD5")) {
                i = 32;
            } else if (Intrinsics.areEqual(str, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1)) {
                i = 40;
            } else {
                i = 64;
            }
            return StringsKt.padStart(string3, i, '0');
        }
        throw new IllegalArgumentException("Unsupported hash algorithm: " + algo);
    }

    public static /* synthetic */ String normalizeAndHash$default(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "md5";
        }
        return normalizeAndHash(str, str2);
    }

    public static final int pxToDp(int i, float f) {
        return (int) (i / f);
    }

    @NotNull
    public static final String randomUUID() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final long utcNowEpochMillis() {
        return System.currentTimeMillis();
    }

    public static final int dpToPx(@NotNull Context context, int i) {
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Resources resources = context.getResources();
        return dpToPx(i, (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density);
    }

    public static final int pxToDp(@NotNull Context context, int i) {
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Resources resources = context.getResources();
        return pxToDp(i, (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density);
    }

    public static final int toInt(boolean z) {
        return z ? 1 : 0;
    }
}
