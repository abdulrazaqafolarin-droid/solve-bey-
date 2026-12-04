package com.mathsolvenow.panda.app.util;

import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.App;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveLanguageConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rR!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/app/util/SolveLanguageConfig;", "", "<init>", "()V", "", "isoCode", "Lcom/mathsolvenow/panda/app/util/SolveLanguageItem;", "getLanguageItemByIsoCode", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/app/util/SolveLanguageItem;", "getAppLocaleAbbrByIsoCode", "(Ljava/lang/String;)Ljava/lang/String;", "", "getAllLanguages", "()Ljava/util/List;", "languageCode", "", "isLanguageSupported", "(Ljava/lang/String;)Z", "getDisplayTextForLanguage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Lkotlin/Lazy;", "getSolveLanguageList", "solveLanguageList", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveLanguageConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveLanguageConfig.kt\ncom/mathsolvenow/panda/app/util/SolveLanguageConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
public final class SolveLanguageConfig {

    @NotNull
    public static final SolveLanguageConfig INSTANCE = new SolveLanguageConfig();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy solveLanguageList = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.util.l
        public final Object invoke() {
            return SolveLanguageConfig.c();
        }
    });

    public static final List c() {
        return INSTANCE.b();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<SolveLanguageItem> b() {
        ArrayList arrayList = new ArrayList();
        try {
            XmlResourceParser xml = App.INSTANCE.getInstance().getResources().getXml(R.xml.solve_language);
            Intrinsics.checkNotNullExpressionValue(xml, "getXml(...)");
            int eventType = xml.getEventType();
            while (eventType != 2 && eventType != 1) {
                eventType = xml.next();
            }
            LinkedHashMap linkedHashMap = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xml.getName();
                    if (name != null) {
                        switch (name.hashCode()) {
                            case -2090215976:
                                if (name.equals("app_locale_abbr") && linkedHashMap != null) {
                                    String strNextText = xml.nextText();
                                    Intrinsics.checkNotNullExpressionValue(strNextText, "nextText(...)");
                                }
                                break;
                            case -1613589672:
                                if (name.equals("language")) {
                                    linkedHashMap = new LinkedHashMap();
                                }
                                break;
                            case -1261713698:
                                if (name.equals("language_native") && linkedHashMap != null) {
                                    String strNextText2 = xml.nextText();
                                    Intrinsics.checkNotNullExpressionValue(strNextText2, "nextText(...)");
                                }
                                break;
                            case 255445396:
                                if (name.equals("iso_639_1") && linkedHashMap != null) {
                                    String strNextText3 = xml.nextText();
                                    Intrinsics.checkNotNullExpressionValue(strNextText3, "nextText(...)");
                                }
                                break;
                            case 504233097:
                                if (name.equals("language_english") && linkedHashMap != null) {
                                    String strNextText4 = xml.nextText();
                                    Intrinsics.checkNotNullExpressionValue(strNextText4, "nextText(...)");
                                }
                                break;
                        }
                    }
                } else if (eventType == 3 && Intrinsics.areEqual(xml.getName(), "language") && linkedHashMap != null) {
                    String str = (String) linkedHashMap.get("englishName");
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String upperCase = (String) linkedHashMap.get("appLocaleAbbr");
                    if (upperCase == null) {
                        upperCase = "";
                    }
                    String str3 = (String) linkedHashMap.get("iso6391");
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = (String) linkedHashMap.get("nativeName");
                    if (str4 != null) {
                        str2 = str4;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        String str5 = str.length() > 0 ? str : "Unknown";
                        if (upperCase.length() <= 0) {
                            Locale locale = Locale.ROOT;
                            String upperCase2 = str3.toUpperCase(locale);
                            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                            String str6 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(upperCase2, new String[]{"-"}, false, 0, 6, (Object) null));
                            if (str6 == null) {
                                upperCase = str3.toUpperCase(locale);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            } else {
                                upperCase = str6;
                            }
                        }
                        if (str2.length() <= 0) {
                            if (str.length() == 0) {
                                str = "Unknown";
                            }
                            str2 = str;
                        }
                        arrayList.add(new SolveLanguageItem(str5, upperCase, str3, str2));
                    }
                    linkedHashMap = null;
                }
                eventType = xml.next();
            }
            xml.close();
            LogUtils.INSTANCE.debugInfo("SolveLanguageConfig", "成功解析 " + arrayList.size() + " 种语言配置");
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("SolveLanguageConfig", "解析语言配置XML失败: " + e.getMessage());
            e.printStackTrace();
        }
        return arrayList;
    }

    @NotNull
    public final List<SolveLanguageItem> getAllLanguages() {
        return getSolveLanguageList();
    }

    @NotNull
    public final String getAppLocaleAbbrByIsoCode(@NotNull String isoCode) {
        String appLocaleAbbr;
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        SolveLanguageItem languageItemByIsoCode = getLanguageItemByIsoCode(isoCode);
        if (languageItemByIsoCode != null && (appLocaleAbbr = languageItemByIsoCode.getAppLocaleAbbr()) != null) {
            return appLocaleAbbr;
        }
        Locale locale = Locale.ROOT;
        String upperCase = isoCode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(upperCase, new String[]{"-"}, false, 0, 6, (Object) null));
        if (str != null) {
            return str;
        }
        String upperCase2 = isoCode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }

    @NotNull
    public final String getDisplayTextForLanguage(@Nullable String languageCode) {
        if (languageCode == null || languageCode.length() == 0) {
            return "EN";
        }
        SolveLanguageItem languageItemByIsoCode = getLanguageItemByIsoCode(languageCode);
        if (languageItemByIsoCode != null) {
            return languageItemByIsoCode.getAppLocaleAbbr();
        }
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(languageCode, new String[]{"-"}, false, 0, 6, (Object) null));
        if (str != null) {
            languageCode = str;
        }
        SolveLanguageItem languageItemByIsoCode2 = getLanguageItemByIsoCode(languageCode);
        if (languageItemByIsoCode2 != null) {
            return languageItemByIsoCode2.getAppLocaleAbbr();
        }
        String upperCase = languageCode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Nullable
    public final SolveLanguageItem getLanguageItemByIsoCode(@NotNull String isoCode) {
        Object next;
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        Iterator<T> it = getSolveLanguageList().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (StringsKt.equals(((SolveLanguageItem) next).getIso6391(), isoCode, true)) {
                return (SolveLanguageItem) next;
            }
        }
        next = null;
        return (SolveLanguageItem) next;
    }

    @NotNull
    public final List<SolveLanguageItem> getSolveLanguageList() {
        return (List) solveLanguageList.getValue();
    }

    public final boolean isLanguageSupported(@Nullable String languageCode) {
        if (languageCode == null || languageCode.length() == 0) {
            return false;
        }
        if (getLanguageItemByIsoCode(languageCode) != null) {
            return true;
        }
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(languageCode, new String[]{"-"}, false, 0, 6, (Object) null));
        if (str != null) {
            languageCode = str;
        }
        return getLanguageItemByIsoCode(languageCode) != null;
    }
}
