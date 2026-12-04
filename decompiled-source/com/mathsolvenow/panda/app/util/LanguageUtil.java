package com.mathsolvenow.panda.app.util;

import com.blankj.utilcode.util.LanguageUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.preference.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LanguageUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0006J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u0006J\r\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0003R'\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/app/util/LanguageUtil;", "", "<init>", "()V", "", "getLanguage", "()Ljava/lang/String;", "languageCode", "", "isLanguageSupported", "(Ljava/lang/String;)Z", "currentLanguage", "", "Lcom/mathsolvenow/panda/app/util/LanguageItem;", "getSupportedLanguages", "(Ljava/lang/String;)Ljava/util/List;", "", "()Ljava/util/Map;", "getLanguageItem", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/app/util/LanguageItem;", "getSpeechLocale", "language", "", "savePreferredSolveLanguage", "(Ljava/lang/String;)V", "getPreferredSolveLanguage", "clearPreferredSolveLanguage", "a", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "languageMap", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLanguageUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageUtil.kt\ncom/mathsolvenow/panda/app/util/LanguageUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1563#2:160\n1634#2,3:161\n1#3:164\n*S KotlinDebug\n*F\n+ 1 LanguageUtil.kt\ncom/mathsolvenow/panda/app/util/LanguageUtil\n*L\n103#1:160\n103#1:161,3\n*E\n"})
public final class LanguageUtil {

    @NotNull
    public static final LanguageUtil INSTANCE = new LanguageUtil();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy languageMap = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.util.h
        public final Object invoke() {
            return LanguageUtil.c();
        }
    });

    public static final Map c() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("en", new LanguageItem("en", "English", "English 英语", "en-US", false, 16, null)), TuplesKt.to("ko", new LanguageItem("ko", "한국어", "Korean 韩语", "ko-KR", false, 16, null)), TuplesKt.to("es", new LanguageItem("es", "Español", "Spanish 西班牙语（拉美）", "es-US", false, 16, null)), TuplesKt.to("es-es", new LanguageItem("es-es", "Español (España)", "Spanish (Spain) 西班牙语（西班牙）", "es-ES", false, 16, null)), TuplesKt.to("pt", new LanguageItem("pt", "Português", "Portuguese 葡萄牙语", "pt-BR", false, 16, null)), TuplesKt.to("fr", new LanguageItem("fr", "Français", "French 法语", "fr-FR", false, 16, null)), TuplesKt.to(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, new LanguageItem(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "Deutsch", "German 德语", "de-DE", false, 16, null)), TuplesKt.to("it", new LanguageItem("it", "Italiano", "Italian 意大利语", "it-IT", false, 16, null)), TuplesKt.to("ja", new LanguageItem("ja", "日本語", "Japanese 日语", "ja-JP", false, 16, null)), TuplesKt.to("ru", new LanguageItem("ru", "Русский", "Russian 俄语", "ru-RU", false, 16, null)), TuplesKt.to("th", new LanguageItem("th", "ไทย", "Thai 泰语", "th-TH", false, 16, null)), TuplesKt.to("tr", new LanguageItem("tr", "Türkçe", "Turkish 土耳其语", "tr-TR", false, 16, null)), TuplesKt.to("vi", new LanguageItem("vi", "Tiếng Việt", "Vietnamese 越南语", "vi-VN", false, 16, null)), TuplesKt.to("id", new LanguageItem("id", "Bahasa Indonesia", "Indonesian 印尼语", "id-ID", false, 16, null)), TuplesKt.to("bn", new LanguageItem("bn", "বাংলা", "Bengali 孟加拉语", "bn-IN", false, 16, null)), TuplesKt.to("tl", new LanguageItem("tl", "Filipino/Tagalog", "Filipino 菲律宾语", "fil-PH", false, 16, null)), TuplesKt.to("hi", new LanguageItem("hi", "हिन्दी", "Hindi 印地语", "hi-IN", false, 16, null))});
    }

    public static /* synthetic */ List getSupportedLanguages$default(LanguageUtil languageUtil, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return languageUtil.getSupportedLanguages(str);
    }

    public final Map<String, LanguageItem> b() {
        return (Map) languageMap.getValue();
    }

    public final void clearPreferredSolveLanguage() {
        Preferences.INSTANCE.getGlobal().remove("user_preferred_solve_language");
    }

    @NotNull
    public final String getLanguage() {
        try {
            App.Companion companion = App.INSTANCE;
            Locale contextLanguage = companion.getMCurrentActivity() != null ? LanguageUtils.getContextLanguage(companion.getMCurrentActivity()) : LanguageUtils.getAppContextLanguage();
            String language = contextLanguage.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
            Locale locale = Locale.ROOT;
            String lowerCase = language.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String country = contextLanguage.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
            String lowerCase2 = country.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String str = lowerCase + "-" + lowerCase2;
            if (b().containsKey(str)) {
                return str;
            }
            if (Intrinsics.areEqual(lowerCase, "in")) {
                lowerCase = "id";
            }
            return b().containsKey(lowerCase) ? lowerCase : "en";
        } catch (Exception e) {
            e.printStackTrace();
            return "en";
        }
    }

    @Nullable
    public final LanguageItem getLanguageItem(@NotNull String languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        return b().get(languageCode);
    }

    @Nullable
    public final String getPreferredSolveLanguage() {
        String string = Preferences.INSTANCE.getGlobal().getString("user_preferred_solve_language");
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    @NotNull
    public final String getSpeechLocale() {
        String speechLocale;
        LanguageItem languageItem = b().get(getLanguage());
        return (languageItem == null || (speechLocale = languageItem.getSpeechLocale()) == null) ? "en-US" : speechLocale;
    }

    @NotNull
    public final List<LanguageItem> getSupportedLanguages(@NotNull String currentLanguage) {
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Collection<LanguageItem> collectionValues = b().values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        for (LanguageItem languageItem : collectionValues) {
            arrayList.add(LanguageItem.copy$default(languageItem, null, null, null, null, Intrinsics.areEqual(languageItem.getCode(), currentLanguage), 15, null));
        }
        return arrayList;
    }

    public final boolean isLanguageSupported(@Nullable String languageCode) {
        String lowerCase;
        String str = null;
        if (languageCode != null) {
            lowerCase = languageCode.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            List listSplit$default = StringsKt.split$default(lowerCase, new String[]{"-"}, false, 2, 2, (Object) null);
            if (listSplit$default != null) {
                str = (String) CollectionsKt.firstOrNull(listSplit$default);
            }
        }
        if (!Intrinsics.areEqual(lowerCase, "es-es")) {
            lowerCase = str;
        }
        if (Intrinsics.areEqual(lowerCase, "in")) {
            lowerCase = "id";
        }
        return b().containsKey(lowerCase);
    }

    public final void savePreferredSolveLanguage(@NotNull String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        Preferences.INSTANCE.getGlobal().putString("user_preferred_solve_language", language);
    }

    @NotNull
    public final Map<String, LanguageItem> getSupportedLanguages() {
        return b();
    }
}
