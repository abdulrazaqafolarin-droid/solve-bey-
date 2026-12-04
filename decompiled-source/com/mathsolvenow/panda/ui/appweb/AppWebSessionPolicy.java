package com.mathsolvenow.panda.ui.appweb;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebSessionPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebSessionPolicy;", "", "<init>", "()V", "PROFILE_PREFIX", "", "accountKey", "uid", "profileName", "staleProfiles", "", "allProfileNames", "", "currentUid", "shouldWipeSharedProfile", "", "dataOwnerKey", "currentKey", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebSessionPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebSessionPolicy.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebSessionPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1#2:37\n774#3:38\n865#3,2:39\n*S KotlinDebug\n*F\n+ 1 AppWebSessionPolicy.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebSessionPolicy\n*L\n29#1:38\n29#1:39,2\n*E\n"})
public final class AppWebSessionPolicy {

    @NotNull
    public static final AppWebSessionPolicy INSTANCE = new AppWebSessionPolicy();

    @NotNull
    public static final String PROFILE_PREFIX = "app_web_";

    public static final CharSequence b(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String accountKey(@NotNull String uid) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = uid.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return StringsKt.take(ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.q1
            public final Object invoke(Object obj) {
                return AppWebSessionPolicy.b(((Byte) obj).byteValue());
            }
        }, 30, (Object) null), 16);
    }

    @NotNull
    public final String profileName(@NotNull String uid) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return PROFILE_PREFIX + accountKey(uid);
    }

    public final boolean shouldWipeSharedProfile(@Nullable String dataOwnerKey, @NotNull String currentKey) {
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        return dataOwnerKey == null || StringsKt.isBlank(dataOwnerKey) || !Intrinsics.areEqual(dataOwnerKey, currentKey);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    @NotNull
    public final List<String> staleProfiles(@NotNull Collection<String> allProfileNames, @Nullable String currentUid) throws NoSuchAlgorithmException {
        String strProfileName;
        Intrinsics.checkNotNullParameter(allProfileNames, "allProfileNames");
        if (currentUid == null) {
            strProfileName = null;
        } else {
            if (StringsKt.isBlank(currentUid)) {
                currentUid = null;
            }
            if (currentUid != null) {
                strProfileName = INSTANCE.profileName(currentUid);
            } else {
                strProfileName = null;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : allProfileNames) {
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, PROFILE_PREFIX, false, 2, (Object) null) && !Intrinsics.areEqual(str, strProfileName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
