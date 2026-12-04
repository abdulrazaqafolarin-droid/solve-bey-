package com.mathsolvenow.panda.ui.appweb;

import android.content.Intent;
import android.webkit.MimeTypeMap;
import android.webkit.WebChromeClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppWebFileChooser.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J5\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebFileChooser;", "", "<init>", "()V", "intent", "Landroid/content/Intent;", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "mimeTypes", "", "", "acceptTypes", "", "extensionType", "Lkotlin/Function1;", "([Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebFileChooser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFileChooser.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFileChooser\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n37#2:31\n36#2,3:32\n10135#3:35\n10557#3,5:36\n1563#4:41\n1634#4,3:42\n774#4:45\n865#4,2:46\n1563#4:48\n1634#4,3:49\n1761#4,3:52\n*S KotlinDebug\n*F\n+ 1 AppWebFileChooser.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFileChooser\n*L\n16#1:31\n16#1:32,3\n23#1:35\n23#1:36,5\n23#1:41\n23#1:42,3\n24#1:45\n24#1:46,2\n24#1:48\n24#1:49,3\n26#1:52,3\n*E\n"})
public final class AppWebFileChooser {

    @NotNull
    public static final AppWebFileChooser INSTANCE = new AppWebFileChooser();

    public static final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
    }

    @NotNull
    public final Intent intent(@NotNull WebChromeClient.FileChooserParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String[] acceptTypes = params.getAcceptTypes();
        Intrinsics.checkNotNullExpressionValue(acceptTypes, "getAcceptTypes(...)");
        List<String> listMimeTypes = mimeTypes(acceptTypes, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.a0
            public final Object invoke(Object obj) {
                return AppWebFileChooser.b((String) obj);
            }
        });
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        String str = (String) CollectionsKt.singleOrNull(listMimeTypes);
        if (str == null) {
            str = "*/*";
        }
        intent.setType(str);
        if (listMimeTypes.size() > 1) {
            intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) listMimeTypes.toArray(new String[0]));
        }
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", params.getMode() == 1);
        return intent;
    }

    @NotNull
    public final List<String> mimeTypes(@NotNull String[] acceptTypes, @NotNull Function1<? super String, String> extensionType) {
        Intrinsics.checkNotNullParameter(acceptTypes, "acceptTypes");
        Intrinsics.checkNotNullParameter(extensionType, "extensionType");
        ArrayList arrayList = new ArrayList();
        for (String str : acceptTypes) {
            CollectionsKt.addAll(arrayList, StringsKt.split$default(str, new char[]{','}, false, 0, 6, (Object) null));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String string = StringsKt.trim((String) it.next()).toString();
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList2.add(lowerCase);
        }
        ArrayList<String> arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        ArrayList<String> arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (String str2 : arrayList3) {
            if (StringsKt.startsWith$default(str2, '.', false, 2, (Object) null)) {
                str2 = (String) extensionType.invoke(StringsKt.drop(str2, 1));
            }
            arrayList4.add(str2);
        }
        Regex regex = new Regex("[a-z0-9!#$&^_.+-]+/(?:[a-z0-9!#$&^_.+-]+|\\*)");
        if (!arrayList4.isEmpty()) {
            if (!arrayList4.isEmpty()) {
                for (String str3 : arrayList4) {
                    if (str3 == null || Intrinsics.areEqual(str3, "*/*") || !regex.matches(str3)) {
                    }
                }
            }
            return CollectionsKt.distinct(CollectionsKt.filterNotNull(arrayList4));
        }
        return CollectionsKt.listOf("*/*");
    }
}
