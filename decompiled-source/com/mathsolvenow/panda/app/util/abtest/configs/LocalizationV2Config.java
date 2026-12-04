package com.mathsolvenow.panda.app.util.abtest.configs;

import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.abtest.BaseABTestConfig;
import com.mathsolvenow.panda.app.util.abtest.TestGroupImpl;
import com.mathsolvenow.panda.app.util.abtest.configs.LocalizationV2Config;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocalizationV2Config.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/configs/LocalizationV2Config;", "Lcom/mathsolvenow/panda/app/util/abtest/BaseABTestConfig;", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getTestKey", "()Ljava/lang/String;", "testKey", "e", "getTestName", "testName", "", "Lcom/mathsolvenow/panda/app/util/abtest/TestGroupImpl;", "f", "Ljava/util/List;", "getGroups", "()Ljava/util/List;", "groups", "Lkotlin/Function1;", "", "", "getOnGroupChanged", "()Lkotlin/jvm/functions/Function1;", "onGroupChanged", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalizationV2Config extends BaseABTestConfig {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String testKey = ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String testName = "多语言解题实验V2";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<TestGroupImpl> groups = CollectionsKt.listOf(new TestGroupImpl[]{new TestGroupImpl(0, "对照组", "对照组", 25, FirebaseEvent.TEST_Android_LocalizationV3_Ctl), new TestGroupImpl(1, "实验组A", "手机设备语言不为英语，默认用OCR语言解", 25, FirebaseEvent.TEST_Android_LocalizationV3_TestA), new TestGroupImpl(2, "实验组B", "手机设备语言不为英语，默认用手机设备语言解", 25, FirebaseEvent.TEST_Android_LocalizationV3_TestB), new TestGroupImpl(3, "实验组C", "手机设备语言不为英语，默认用手机设备语言解；增加答案页切换语言功能，解题语言以答案页切换的语言为准", 25, FirebaseEvent.TEST_Android_LocalizationV3_TestC)});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(int i) {
        LanguageUtil.INSTANCE.clearPreferredSolveLanguage();
        return Unit.INSTANCE;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public List<TestGroupImpl> getGroups() {
        return this.groups;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.BaseABTestConfig, com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public Function1<Integer, Unit> getOnGroupChanged() {
        return new Function1() { // from class: a1.c
            public final Object invoke(Object obj) {
                return LocalizationV2Config.b(((Integer) obj).intValue());
            }
        };
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public String getTestKey() {
        return this.testKey;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public String getTestName() {
        return this.testName;
    }
}
