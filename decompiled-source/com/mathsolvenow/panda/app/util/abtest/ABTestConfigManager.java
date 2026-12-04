package com.mathsolvenow.panda.app.util.abtest;

import android.util.Log;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.preference.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ABTestConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfigManager;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;", "config", "", "registerTest", "(Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;)V", "", "key", "getTestConfig", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;", "", "getAllTestConfigs", "()Ljava/util/List;", "initializeAllTests", "testKey", "initializeTest", "(Ljava/lang/String;)V", "", "value", "updateTestValue", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "(Ljava/lang/String;)I", "c", "Ljava/lang/String;", "TAG", "", "Ljava/util/Map;", "testConfigs", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestDebugManager;", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestDebugManager;", "debugManager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nABTestConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ABTestConfigManager.kt\ncom/mathsolvenow/panda/app/util/abtest/ABTestConfigManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1869#2,2:230\n1563#2:233\n1634#2,3:234\n1563#2:237\n1634#2,3:238\n1878#2,3:241\n1#3:232\n*S KotlinDebug\n*F\n+ 1 ABTestConfigManager.kt\ncom/mathsolvenow/panda/app/util/abtest/ABTestConfigManager\n*L\n42#1:230,2\n151#1:233\n151#1:234,3\n168#1:237\n168#1:238,3\n178#1:241,3\n*E\n"})
public final class ABTestConfigManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ABTestConfigManager";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ABTestConfig> testConfigs = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ABTestDebugManager debugManager = new ABTestDebugManager();

    public final int a(String testKey) {
        List arrayList;
        ABTestConfig testConfig = getTestConfig(testKey);
        if (testConfig == null) {
            return -1;
        }
        Iterator<T> it = testConfig.getGroups().iterator();
        int i = 0;
        int proportion = 0;
        while (it.hasNext()) {
            proportion += ((TestGroup) it.next()).getProportion();
        }
        if (proportion > 100) {
            Log.e(this.TAG, testKey + " 警告：总比例(" + proportion + "%)超过100%，将按比例缩放到100%");
            List<TestGroup> groups = testConfig.getGroups();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(groups, 10));
            Iterator<T> it2 = groups.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf((int) ((((double) ((TestGroup) it2.next()).getProportion()) * 100.0d) / ((double) proportion))));
            }
            int iSumOfInt = 100 - CollectionsKt.sumOfInt(arrayList);
            if (iSumOfInt != 0) {
                List mutableList = CollectionsKt.toMutableList(arrayList);
                int size = mutableList.size() - 1;
                mutableList.set(size, Integer.valueOf(((Number) mutableList.get(size)).intValue() + iSumOfInt));
                arrayList = CollectionsKt.toList(mutableList);
            }
        } else {
            List<TestGroup> groups2 = testConfig.getGroups();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(groups2, 10));
            Iterator<T> it3 = groups2.iterator();
            while (it3.hasNext()) {
                arrayList.add(Integer.valueOf(((TestGroup) it3.next()).getProportion()));
            }
        }
        List list = arrayList;
        Log.i(this.TAG, testKey + " 使用比例: " + CollectionsKt.joinToString$default(list, ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ", 总和: " + CollectionsKt.sumOfInt(list));
        int iRandom = RangesKt.random(RangesKt.until(0, 100), Random.Default);
        int iIntValue = 0;
        for (Object obj : testConfig.getGroups()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TestGroup testGroup = (TestGroup) obj;
            iIntValue += ((Number) arrayList.get(i)).intValue();
            if (iRandom < iIntValue) {
                return testGroup.getId();
            }
            i = i2;
        }
        int iSumOfInt2 = CollectionsKt.sumOfInt(list);
        if (iSumOfInt2 < 100) {
            Log.i(this.TAG, testKey + " 用户未入组，随机数:" + iRandom + ", 总比例:" + iSumOfInt2 + "%, 剩余:" + (100 - iSumOfInt2) + "%");
        }
        return -1;
    }

    public final void b(String testKey) {
        Log.i(this.TAG, testKey + " 调试模式处理");
        int i = Preferences.INSTANCE.getGlobal().getInt(testKey, -2);
        int testValue = this.debugManager.getTestValue(testKey);
        Log.i(this.TAG, testKey + " 调试模式状态: oldValue=" + i + ", curValue=" + testValue);
        if (testValue != -2) {
            if (i == testValue) {
                Log.i(this.TAG, testKey + " 调试值与正式值一致，使用已存在的值:" + testValue);
                return;
            }
            Log.i(this.TAG, testKey + " 调试值覆盖正式值，oldValue:" + i + ", curValue:" + testValue);
            c(testKey, testValue);
            return;
        }
        if (i != -2) {
            Log.i(this.TAG, testKey + " 同步正式值到调试环境，oldValue:" + i);
            this.debugManager.updateTestValue(testKey, i);
            return;
        }
        ABTestConfig testConfig = getTestConfig(testKey);
        if (testConfig == null) {
            return;
        }
        if (testConfig.getIsNewUser()) {
            String str = this.TAG;
            CacheUtil cacheUtil = CacheUtil.INSTANCE;
            Log.i(str, "是否是新用户才进实验分组,检查isFirst：" + cacheUtil.isFirst());
            if (!cacheUtil.isFirst()) {
                return;
            }
        }
        int iA = a(testKey);
        Log.i(this.TAG, "初始化新的测试值，testKey:" + testKey + ", groupId:" + iA);
        c(testKey, iA);
    }

    public final void c(String testKey, int value) {
        Object next;
        ABTestConfig testConfig = getTestConfig(testKey);
        if (testConfig == null) {
            return;
        }
        Preferences.INSTANCE.getGlobal().putInt(testKey, value);
        this.debugManager.updateTestValue(testKey, value);
        if (value == -1) {
            Log.i(this.TAG, "保存分组,当前" + testConfig.getTestName() + ",value:" + value + "(未进组)");
            return;
        }
        Log.i(this.TAG, "保存分组,当前" + testConfig.getTestName() + ",value:" + value);
        Iterator<T> it = testConfig.getGroups().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((TestGroup) next).getId() != value);
        TestGroup testGroup = (TestGroup) next;
        if (testGroup != null) {
            FirebaseLogger.INSTANCE.logEvent(testGroup.getFirebaseEvent());
            Log.i(this.TAG, "保存分组,description:" + testGroup.getDescription() + "上报firebase:" + testGroup.getFirebaseEvent());
        }
    }

    @NotNull
    public final List<ABTestConfig> getAllTestConfigs() {
        return CollectionsKt.toList(this.testConfigs.values());
    }

    @Nullable
    public final ABTestConfig getTestConfig(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.testConfigs.get(key);
    }

    public final void initializeAllTests() {
        Iterator<T> it = this.testConfigs.values().iterator();
        while (it.hasNext()) {
            initializeTest(((ABTestConfig) it.next()).getTestKey());
        }
    }

    public final void initializeTest(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        ABTestConfig testConfig = getTestConfig(testKey);
        if (testConfig == null) {
            return;
        }
        if (AppConstantInfo.INSTANCE.isDebug()) {
            b(testKey);
            return;
        }
        if (testConfig.getIsNewUser()) {
            String str = this.TAG;
            CacheUtil cacheUtil = CacheUtil.INSTANCE;
            Log.i(str, "是否是新用户才进实验分组,检查isFirst：" + cacheUtil.isFirst());
            if (!cacheUtil.isFirst()) {
                return;
            }
        }
        int i = Preferences.INSTANCE.getGlobal().getInt(testKey, -2);
        Log.i(this.TAG, "保存分组,检查" + testKey + "是否已初始化，当前值:" + i);
        if (i != -2) {
            return;
        }
        c(testKey, a(testKey));
    }

    public final void registerTest(@NotNull ABTestConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.testConfigs.put(config.getTestKey(), config);
    }

    public final void updateTestValue(@NotNull String testKey, int value) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        Log.i(this.TAG, "更新测试值,testKey:" + testKey + ",value:" + value);
        ABTestConfig testConfig = getTestConfig(testKey);
        if (testConfig == null) {
            return;
        }
        this.debugManager.updateTestValue(testKey, value);
        Function1<Integer, Unit> onGroupChanged = testConfig.getOnGroupChanged();
        if (onGroupChanged != null) {
            onGroupChanged.invoke(Integer.valueOf(value));
        }
    }
}
