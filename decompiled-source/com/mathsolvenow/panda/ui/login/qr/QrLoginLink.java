package com.mathsolvenow.panda.ui.login.qr;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginLink.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginLink;", "", "<init>", "()V", "parse", "", "value", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQrLoginLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QrLoginLink.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginLink\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,22:1\n1563#2:23\n1634#2,3:24\n774#2:27\n865#2,2:28\n1855#3,2:30\n*S KotlinDebug\n*F\n+ 1 QrLoginLink.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginLink\n*L\n13#1:23\n13#1:24,3\n14#1:27\n14#1:28,2\n18#1:30,2\n*E\n"})
public final class QrLoginLink {

    @NotNull
    public static final QrLoginLink INSTANCE = new QrLoginLink();

    @Nullable
    public final String parse(@NotNull String value) {
        Object obj;
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Result.Companion companion = Result.Companion;
            if (value.length() > 2048) {
                return null;
            }
            URI uri = new URI(value);
            if (Intrinsics.areEqual(uri.getScheme(), "https") && Intrinsics.areEqual(uri.getHost(), "solvely.go.link") && uri.getUserInfo() == null && CollectionsKt.listOf(new Integer[]{-1, 443}).contains(Integer.valueOf(uri.getPort())) && Intrinsics.areEqual(uri.getRawPath(), "/scan-to-login") && uri.getFragment() == null) {
                String rawQuery = uri.getRawQuery();
                if (rawQuery == null) {
                    rawQuery = "";
                }
                List listSplit$default = StringsKt.split$default(rawQuery, new char[]{'&'}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.split$default((String) it.next(), new char[]{'='}, false, 2, 2, (Object) null));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (Intrinsics.areEqual(URLDecoder.decode((String) ((List) obj2).get(0), C.UTF8_NAME), "qrcode_id")) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() == 1 && ((List) arrayList2.get(0)).size() == 2) {
                    String strDecode = URLDecoder.decode((String) ((List) arrayList2.get(0)).get(1), C.UTF8_NAME);
                    int length = strDecode.length();
                    if (1 > length || length >= 513) {
                        strDecode = null;
                        break;
                    }
                    Intrinsics.checkNotNull(strDecode);
                    while (i < strDecode.length()) {
                        char cCharAt = strDecode.charAt(i);
                        i = (CharsKt.isWhitespace(cCharAt) || Character.isISOControl(cCharAt)) ? 0 : i + 1;
                        strDecode = null;
                    }
                    obj = Result.constructor-impl(strDecode);
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }
}
