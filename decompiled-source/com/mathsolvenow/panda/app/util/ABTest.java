package com.mathsolvenow.panda.app.util;

import com.mathsolvenow.panda.app.util.abtest.ABTestConfig;
import com.mathsolvenow.panda.app.util.abtest.ABTestConfigManager;
import com.mathsolvenow.panda.app.util.abtest.BaseABTestConfig;
import com.mathsolvenow.panda.app.util.abtest.RemoteABTestManager;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestGroup;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestItem;
import com.mathsolvenow.panda.app.util.abtest.configs.GeminiFlashLitePreviewConfig;
import com.mathsolvenow.panda.app.util.abtest.configs.HighlightAnnotationConfig;
import com.mathsolvenow.panda.app.util.abtest.configs.LocalizationV2Config;
import com.mathsolvenow.panda.app.util.abtest.configs.OpenAdPaulConfig;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.preference.Preferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ABTest.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003R\u0014\u0010\u0017\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/util/ABTest;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/app/util/abtest/BaseABTestConfig;", "config", "", "registerTest", "(Lcom/mathsolvenow/panda/app/util/abtest/BaseABTestConfig;)V", "groupLoginTest", "", "isSubscribeOn", "()Z", "", "subscribeOnStr", "()Ljava/lang/String;", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfigManager;", "getConfigManager", "()Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfigManager;", "getABTestParams", "isHighlightAnnotationExperiment", "isCloudXExperiment", "a", "DO_KIT_AB_CUR", "Ljava/lang/String;", "KEY_NEW_USER_AD_ID_TEST", "KEY_OPEN_AD_PAUL_TEST", "KEY_GEMINI_2_5_FLASH_PREVIEW", "KEY_LOCALIZATION_SOLVE_TRANS_TEST", "KEY_HIGHLIGHT_ANNOTATION_TEST", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfigManager;", "configManager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nABTest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ABTest.kt\ncom/mathsolvenow/panda/app/util/ABTest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1617#2,9:143\n1869#2:152\n1870#2:154\n1626#2:155\n1869#2:156\n1870#2:158\n1#3:153\n1#3:157\n*S KotlinDebug\n*F\n+ 1 ABTest.kt\ncom/mathsolvenow/panda/app/util/ABTest\n*L\n97#1:143,9\n97#1:152\n97#1:154\n97#1:155\n105#1:156\n105#1:158\n97#1:153\n*E\n"})
public final class ABTest {

    @NotNull
    public static final String DO_KIT_AB_CUR = "dokitTestCur@@_";

    @NotNull
    public static final ABTest INSTANCE;

    @NotNull
    public static final String KEY_GEMINI_2_5_FLASH_PREVIEW = "androidGemini25FlashArtTest";

    @NotNull
    public static final String KEY_HIGHLIGHT_ANNOTATION_TEST = "highlightAnnotationTest";

    @NotNull
    public static final String KEY_LOCALIZATION_SOLVE_TRANS_TEST = "localizationSolveTransTest";

    @NotNull
    public static final String KEY_NEW_USER_AD_ID_TEST = "newUserAdIdTestV2";

    @NotNull
    public static final String KEY_OPEN_AD_PAUL_TEST = "openAdPaulTestV2";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ABTestConfigManager configManager;

    static {
        ABTest aBTest = new ABTest();
        INSTANCE = aBTest;
        configManager = new ABTestConfigManager();
        aBTest.a();
    }

    public final void a() {
        ABTestConfigManager aBTestConfigManager = configManager;
        aBTestConfigManager.registerTest(new OpenAdPaulConfig());
        aBTestConfigManager.registerTest(new LocalizationV2Config());
        aBTestConfigManager.registerTest(new GeminiFlashLitePreviewConfig());
        aBTestConfigManager.registerTest(new HighlightAnnotationConfig());
    }

    @NotNull
    public final String getABTestParams() {
        RemoteTestItem testConfig;
        Object next;
        String firebaseEvent;
        try {
            ArrayList arrayList = new ArrayList();
            List<ABTestConfig> allTestConfigs = INSTANCE.getConfigManager().getAllTestConfigs();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = allTestConfigs.iterator();
            while (it.hasNext()) {
                String currentTypeName = ((ABTestConfig) it.next()).getCurrentTypeName();
                if (currentTypeName != null) {
                    arrayList2.add(currentTypeName);
                }
            }
            arrayList.addAll(arrayList2);
            RemoteABTestManager companion = RemoteABTestManager.INSTANCE.getInstance();
            for (String str : companion.getAllTestKeys()) {
                int testGroup = companion.getTestGroup(str);
                if (testGroup >= 0 && (testConfig = companion.getTestConfig(str)) != null) {
                    Iterator<T> it2 = testConfig.getGroups().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((RemoteTestGroup) next).getId() != testGroup);
                    RemoteTestGroup remoteTestGroup = (RemoteTestGroup) next;
                    if (remoteTestGroup != null && (firebaseEvent = remoteTestGroup.getFirebaseEvent()) != null) {
                        arrayList.add(firebaseEvent);
                    }
                }
            }
            return CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @NotNull
    public final ABTestConfigManager getConfigManager() {
        return configManager;
    }

    public final void groupLoginTest() {
        configManager.initializeAllTests();
    }

    public final boolean isCloudXExperiment() {
        return (DevicePerformanceDetector.INSTANCE.isLowEndDevice() || FirebaseConfigManager.INSTANCE.getBoolean("isCloseCloudX")) ? false : true;
    }

    public final boolean isHighlightAnnotationExperiment() {
        return Preferences.INSTANCE.getGlobal().getInt(KEY_HIGHLIGHT_ANNOTATION_TEST, -2) > 0;
    }

    public final boolean isSubscribeOn() {
        return true;
    }

    public final void registerTest(@NotNull BaseABTestConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ABTestConfigManager aBTestConfigManager = configManager;
        aBTestConfigManager.registerTest(config);
        aBTestConfigManager.initializeTest(config.getTestKey());
    }

    @NotNull
    public final String subscribeOnStr() {
        return "C";
    }
}
