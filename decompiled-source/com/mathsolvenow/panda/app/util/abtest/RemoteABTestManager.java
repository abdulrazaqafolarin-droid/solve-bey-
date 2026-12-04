package com.mathsolvenow.panda.app.util.abtest;

import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.abtest.RemoteABTestManager;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTestManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001e\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\r¢\u0006\u0004\b$\u0010\u0010J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0003J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010\u00152\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020!H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010;¨\u0006?"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestConfig;", "config", "", "initialize", "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestConfig;)V", "initializeLocalConfig", "testConfig", "onRemoteConfigReceived", "onAppStart", "", "", "getAllTestKeys", "()Ljava/util/List;", "Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", "getABTestPreferences", "()Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", "testKey", "", "getTestGroup", "(Ljava/lang/String;)I", "getCurrentGroup", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "getTestConfig", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "value", "updateTestValue", "(Ljava/lang/String;I)V", "getTestStatus", "(Ljava/lang/String;)Ljava/lang/String;", "", "hasTest", "(Ljava/lang/String;)Z", "getAllTestConfigs", "forceReassign", "(Ljava/lang/String;)V", "clearAllTests", "testItem", "e", "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;)Ljava/lang/Integer;", "groupId", "version", "j", "(Ljava/lang/String;II)V", "i", "(Ljava/lang/String;)Ljava/lang/Integer;", "f", "()Z", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "c", "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;)Z", "a", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestConfig;", "remoteConfig", "localConfig", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteABTestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteABTestManager.kt\ncom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,660:1\n1869#2,2:661\n774#2:663\n865#2,2:664\n1869#2,2:666\n1563#2:669\n1634#2,3:670\n1563#2:673\n1634#2,3:674\n1878#2,3:677\n1869#2,2:680\n1869#2,2:682\n1869#2,2:684\n1788#2,4:686\n1#3:668\n*S KotlinDebug\n*F\n+ 1 RemoteABTestManager.kt\ncom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager\n*L\n77#1:661,2\n185#1:663\n185#1:664,2\n196#1:666,2\n231#1:669\n231#1:670,3\n248#1:673\n248#1:674,3\n258#1:677,3\n359#1:680,2\n365#1:682,2\n373#1:684,2\n643#1:686,4\n*E\n"})
public final class RemoteABTestManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static volatile RemoteABTestManager c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public RemoteTestConfig remoteConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public RemoteTestConfig localConfig;

    /* JADX INFO: compiled from: RemoteABTestManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager$Companion;", "", "<init>", "()V", "TAG", "", "KEY_PREFIX", "VERSION_PREFIX", "MM_KV_ABTEST_ID", "PENDING_FORCE_GROUP_PREFIX", "DEBUG_OVERRIDE_PREFIX", "HAS_PERFORMED_REMOTE_AB_TEST_KEY", "DEFAULT_NOT_INITIALIZED_VALUE", "", "DEFAULT_VALUE", "instance", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", "getInstance", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRemoteABTestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteABTestManager.kt\ncom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,660:1\n1#2:661\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RemoteABTestManager getInstance() {
            RemoteABTestManager remoteABTestManager = RemoteABTestManager.c;
            if (remoteABTestManager == null) {
                synchronized (this) {
                    remoteABTestManager = RemoteABTestManager.c;
                    if (remoteABTestManager == null) {
                        remoteABTestManager = new RemoteABTestManager();
                        RemoteABTestManager.c = remoteABTestManager;
                    }
                }
            }
            return remoteABTestManager;
        }

        public Companion() {
        }
    }

    public static final Unit h(ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "result");
        LogUtils.INSTANCE.debugInfo("remote数据返回后同步用户ab测信息 : " + apiResponse);
        return Unit.INSTANCE;
    }

    public final Integer b(RemoteTestItem testItem) {
        List arrayList;
        try {
            Iterator<T> it = testItem.getGroups().iterator();
            int i = 0;
            int proportion = 0;
            while (it.hasNext()) {
                proportion += ((RemoteTestGroup) it.next()).getProportion();
            }
            if (proportion <= 0) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 总比例为0，无法分配分组: " + testItem.getTestKey());
                return null;
            }
            if (proportion > 100) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ " + testItem.getTestKey() + " 警告：总比例(" + proportion + "%)超过100%，将按比例缩放到100%");
                List<RemoteTestGroup> groups = testItem.getGroups();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(groups, 10));
                Iterator<T> it2 = groups.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf((int) ((((double) ((RemoteTestGroup) it2.next()).getProportion()) * 100.0d) / ((double) proportion))));
                }
                int iSumOfInt = 100 - CollectionsKt.sumOfInt(arrayList);
                if (iSumOfInt != 0) {
                    List mutableList = CollectionsKt.toMutableList(arrayList);
                    int size = mutableList.size() - 1;
                    mutableList.set(size, Integer.valueOf(((Number) mutableList.get(size)).intValue() + iSumOfInt));
                    arrayList = CollectionsKt.toList(mutableList);
                }
            } else {
                List<RemoteTestGroup> groups2 = testItem.getGroups();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(groups2, 10));
                Iterator<T> it3 = groups2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(Integer.valueOf(((RemoteTestGroup) it3.next()).getProportion()));
                }
            }
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", testItem.getTestKey() + " 使用比例: " + CollectionsKt.joinToString$default(arrayList, ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ", 总和: " + CollectionsKt.sumOfInt(arrayList));
            int iRandom = RangesKt.random(RangesKt.until(0, 100), Random.Default);
            int iIntValue = 0;
            for (Object obj : testItem.getGroups()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RemoteTestGroup remoteTestGroup = (RemoteTestGroup) obj;
                iIntValue += ((Number) arrayList.get(i)).intValue();
                if (iRandom < iIntValue) {
                    LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🎲 分组分配: " + testItem.getTestKey() + " -> " + remoteTestGroup.getId() + " (随机数: " + iRandom + ", 累计: " + iIntValue + ")");
                    return Integer.valueOf(remoteTestGroup.getId());
                }
                i = i2;
            }
            int iSumOfInt2 = CollectionsKt.sumOfInt(arrayList);
            if (iSumOfInt2 < 100) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", testItem.getTestKey() + " 用户未入组，随机数:" + iRandom + ", 总比例:" + iSumOfInt2 + "%, 剩余:" + (100 - iSumOfInt2) + "%");
            }
            return -1;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "❌ 分配测试分组失败: " + testItem.getTestKey() + ", 错误: " + e.getMessage());
            return null;
        }
    }

    public final boolean c(RemoteTestItem testItem) {
        Integer minAppVersion = testItem.getMinAppVersion();
        boolean z = true;
        if (minAppVersion != null) {
            int iIntValue = minAppVersion.intValue();
            int iD = d();
            z = iD >= iIntValue;
            if (z) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "✅ 应用版本满足要求: " + testItem.getTestKey() + " (当前版本: " + iD + ", 要求版本: >= " + iIntValue + ")");
            } else {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 应用版本不满足要求: " + testItem.getTestKey() + " (当前版本: " + iD + ", 要求版本: >= " + iIntValue + ")");
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    public final void clearAllTests() {
        boolean z;
        if (!AppConstantInfo.INSTANCE.isDebug()) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 非调试环境，不允许清除测试");
            return;
        }
        MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
        List<String> allTestKeys = getAllTestKeys();
        int i = 0;
        if (!(allTestKeys instanceof Collection) || !allTestKeys.isEmpty()) {
            int i2 = 0;
            for (String str : allTestKeys) {
                if (aBTestPreferences.getInt("remote_ab_test_" + str, -2) == -2) {
                    if (aBTestPreferences.getInt("debug_override_" + str, -1) == -1) {
                        if (aBTestPreferences.getInt("pending_force_group_" + str, -1) != -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
                if (z) {
                    aBTestPreferences.remove("remote_ab_test_" + str);
                    aBTestPreferences.remove("remote_ab_test_version_" + str);
                    aBTestPreferences.remove("debug_override_" + str);
                    aBTestPreferences.remove("pending_force_group_" + str);
                    aBTestPreferences.remove("pending_force_group_version_" + str);
                }
                if (z && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = i2;
        }
        LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🗑️ 已清除" + i + " 个测试数据");
    }

    public final int d() {
        return 126;
    }

    public final void e(RemoteTestItem testItem) {
        String testKey = testItem.getTestKey();
        Integer forceGroupId = testItem.getForceGroupId();
        if (forceGroupId != null) {
            int iIntValue = forceGroupId.intValue();
            MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
            int i = aBTestPreferences.getInt("remote_ab_test_version_" + testKey, 0);
            int i2 = aBTestPreferences.getInt("remote_ab_test_" + testKey, -2);
            if (testItem.getVersion() <= i) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⏭️ 推全版本不高于当前版本，跳过: " + testKey + " (当前: " + i + ", 远端: " + testItem.getVersion() + ")");
                return;
            }
            if (i2 == -2 || i2 == -1) {
                j(testKey, iIntValue, testItem.getVersion());
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚡ 推全立即生效: " + testKey + " = " + iIntValue + " (version: " + testItem.getVersion() + ", 未分组用户直接生效)");
                return;
            }
            aBTestPreferences.putInt("pending_force_group_" + testKey, iIntValue);
            aBTestPreferences.putInt("pending_force_group_version_" + testKey, testItem.getVersion());
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🚀 推全待生效: " + testKey + " = " + iIntValue + " (version: " + testItem.getVersion() + ", 已分组用户重启后生效，当前分组: " + i2 + ")");
        }
    }

    public final boolean f() {
        boolean z = getABTestPreferences().getBoolean("has_performed_remote_ab_test", false);
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("检查是否是新用户（远端AB测试）: ");
        sb.append(!z);
        logUtils.debugInfo("RemoteABTestManager", sb.toString());
        return !z;
    }

    public final void forceReassign(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        if (!AppConstantInfo.INSTANCE.isDebug()) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 非调试环境，不允许强制重新分组: " + testKey);
            return;
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("RemoteABTestManager", "🔧 强制重新分组: " + testKey);
        MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
        aBTestPreferences.remove("remote_ab_test_" + testKey);
        aBTestPreferences.remove("remote_ab_test_version_" + testKey);
        aBTestPreferences.remove("debug_override_" + testKey);
        Integer numI = i(testKey);
        if (numI == null) {
            logUtils.debugInfo("RemoteABTestManager", "❌ 重新分组失败: " + testKey);
            return;
        }
        j(testKey, numI.intValue(), 0);
        logUtils.debugInfo("RemoteABTestManager", "✅ 重新分组完成: " + testKey + " = " + numI);
    }

    public final void g() {
        getABTestPreferences().putBoolean("has_performed_remote_ab_test", true);
        LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "标记已进行过远端AB测试分组");
    }

    @NotNull
    public final MMKVGlobalPreferences getABTestPreferences() {
        return (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, "mmkvABTestId");
    }

    @NotNull
    public final List<RemoteTestItem> getAllTestConfigs() {
        List<RemoteTestItem> global;
        RemoteTestConfig remoteTestConfig = this.remoteConfig;
        return (remoteTestConfig == null || (global = remoteTestConfig.getGlobal()) == null) ? CollectionsKt.emptyList() : global;
    }

    @NotNull
    public final List<String> getAllTestKeys() {
        List<RemoteTestItem> global;
        List<RemoteTestItem> global2;
        ArrayList arrayList = new ArrayList();
        RemoteTestConfig remoteTestConfig = this.remoteConfig;
        if (remoteTestConfig != null && (global2 = remoteTestConfig.getGlobal()) != null) {
            Iterator<T> it = global2.iterator();
            while (it.hasNext()) {
                arrayList.add(((RemoteTestItem) it.next()).getTestKey());
            }
        }
        if (this.localConfig == null) {
            initializeLocalConfig();
        }
        RemoteTestConfig remoteTestConfig2 = this.localConfig;
        if (remoteTestConfig2 != null && (global = remoteTestConfig2.getGlobal()) != null) {
            Iterator<T> it2 = global.iterator();
            while (it2.hasNext()) {
                arrayList.add(((RemoteTestItem) it2.next()).getTestKey());
            }
        }
        if (arrayList.isEmpty()) {
            try {
                String string = FirebaseConfigManager.INSTANCE.getString("android_ab_test_local");
                if (!StringsKt.isBlank(string)) {
                    Iterator<T> it3 = ((RemoteTestConfig) GsonUtils.fromJson(string, RemoteTestConfig.class)).getGlobal().iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((RemoteTestItem) it3.next()).getTestKey());
                    }
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "❌ 直接从FirebaseConfigManager获取本地配置失败: " + e.getMessage());
            }
        }
        return CollectionsKt.distinct(arrayList);
    }

    public final int getCurrentGroup(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
        if (AppConstantInfo.INSTANCE.isDebug()) {
            int i = aBTestPreferences.getInt("debug_override_" + testKey, -1);
            if (i != -1) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🔧 调试覆盖: " + testKey + " = " + i);
                return i;
            }
        }
        int i2 = aBTestPreferences.getInt("remote_ab_test_" + testKey, -2);
        if (i2 == -2) {
            Integer numI = i(testKey);
            if (numI == null) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "❌ 未分组: " + testKey);
                return -1;
            }
            j(testKey, numI.intValue(), 0);
            if (numI.intValue() == -1) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🏠 本地分组: " + testKey + " = " + numI + " (未进组, version: 0)");
            } else {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🏠 本地分组: " + testKey + " = " + numI + " (version: 0)");
            }
            return numI.intValue();
        }
        int i3 = aBTestPreferences.getInt("remote_ab_test_version_" + testKey, 0);
        String str = i3 == 0 ? "本地XML" : "远端配置";
        if (i2 == -1) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "✅ 已确定不入组: " + testKey + " = " + i2 + " (version: " + i3 + ", 来源: " + str + ")");
        } else {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "✅ 已分组: " + testKey + " = " + i2 + " (version: " + i3 + ", 来源: " + str + ")");
        }
        return i2;
    }

    @Nullable
    public final RemoteTestItem getTestConfig(@NotNull String testKey) {
        List<RemoteTestItem> global;
        List<RemoteTestItem> global2;
        Object next;
        List<RemoteTestItem> global3;
        List<RemoteTestItem> global4;
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        int i = getABTestPreferences().getInt("remote_ab_test_version_" + testKey, -1);
        Object obj = null;
        if (i == 0) {
            if (this.localConfig == null) {
                initializeLocalConfig();
            }
            RemoteTestConfig remoteTestConfig = this.localConfig;
            if (remoteTestConfig == null || (global4 = remoteTestConfig.getGlobal()) == null) {
                return null;
            }
            for (Object obj2 : global4) {
                if (Intrinsics.areEqual(((RemoteTestItem) obj2).getTestKey(), testKey)) {
                    obj = obj2;
                    break;
                }
            }
            return (RemoteTestItem) obj;
        }
        if (i > 0) {
            RemoteTestConfig remoteTestConfig2 = this.remoteConfig;
            if (remoteTestConfig2 == null || (global3 = remoteTestConfig2.getGlobal()) == null) {
                return null;
            }
            for (Object obj3 : global3) {
                if (Intrinsics.areEqual(((RemoteTestItem) obj3).getTestKey(), testKey)) {
                    obj = obj3;
                    break;
                }
            }
            return (RemoteTestItem) obj;
        }
        RemoteTestConfig remoteTestConfig3 = this.remoteConfig;
        if (remoteTestConfig3 != null && (global2 = remoteTestConfig3.getGlobal()) != null) {
            Iterator<T> it = global2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((RemoteTestItem) next).getTestKey(), testKey));
            RemoteTestItem remoteTestItem = (RemoteTestItem) next;
            if (remoteTestItem != null) {
                return remoteTestItem;
            }
        }
        if (this.localConfig == null) {
            initializeLocalConfig();
        }
        RemoteTestConfig remoteTestConfig4 = this.localConfig;
        if (remoteTestConfig4 == null || (global = remoteTestConfig4.getGlobal()) == null) {
            return null;
        }
        for (Object obj4 : global) {
            if (Intrinsics.areEqual(((RemoteTestItem) obj4).getTestKey(), testKey)) {
                obj = obj4;
                break;
            }
        }
        return (RemoteTestItem) obj;
    }

    public final int getTestGroup(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
        if (AppConstantInfo.INSTANCE.isDebug()) {
            int i = aBTestPreferences.getInt("debug_override_" + testKey, -1);
            if (i != -1) {
                return i;
            }
        }
        return aBTestPreferences.getInt("remote_ab_test_" + testKey, -2);
    }

    @NotNull
    public final String getTestStatus(@NotNull String testKey) {
        String str;
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
        int currentGroup = getCurrentGroup(testKey);
        int i = aBTestPreferences.getInt("remote_ab_test_version_" + testKey, 0);
        int i2 = aBTestPreferences.getInt("debug_override_" + testKey, -1);
        int i3 = aBTestPreferences.getInt("pending_force_group_" + testKey, -1);
        if (i2 != -1) {
            str = "调试覆盖";
        } else if (i == 0) {
            str = "本地XML";
        } else {
            str = i > 0 ? "远端配置" : "未分组";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("测试: " + testKey + "\n");
        sb.append("分组: " + currentGroup + "\n");
        sb.append("版本: " + i + "\n");
        sb.append("来源: " + str + "\n");
        if (i2 != -1) {
            sb.append("调试覆盖: " + i2 + "\n");
        }
        if (i3 != -1) {
            sb.append("待推全: " + i3 + "\n");
        }
        return sb.toString();
    }

    public final boolean hasTest(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
        if (aBTestPreferences.getInt("remote_ab_test_" + testKey, -2) == -2) {
            if (aBTestPreferences.getInt("debug_override_" + testKey, -1) == -1) {
                if (aBTestPreferences.getInt("pending_force_group_" + testKey, -1) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public final Integer i(String testKey) {
        RemoteTestItem remoteTestItem;
        List<RemoteTestItem> global;
        Object next;
        try {
            if (this.localConfig == null) {
                initializeLocalConfig();
            }
            RemoteTestConfig remoteTestConfig = this.localConfig;
            if (remoteTestConfig == null || (global = remoteTestConfig.getGlobal()) == null) {
                remoteTestItem = null;
            } else {
                Iterator<T> it = global.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((RemoteTestItem) next).getTestKey(), testKey));
                remoteTestItem = (RemoteTestItem) next;
            }
            if (remoteTestItem == null) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 本地配置中未找到测试: " + testKey);
                return null;
            }
            if (!c(remoteTestItem)) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 应用版本不满足要求，本地分组跳过: " + testKey);
                return null;
            }
            if (remoteTestItem.isNewUser() && !f()) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 不是新用户，本地分组跳过: " + testKey + " (isNewUser=true)");
                return null;
            }
            Integer numB = b(remoteTestItem);
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🏠 本地分组计算: " + testKey + " = " + numB);
            return numB;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "❌ 本地分组失败: " + testKey + ", 错误: " + e.getMessage());
            return null;
        }
    }

    public final void initialize(@NotNull RemoteTestConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        onRemoteConfigReceived(config);
    }

    public final void initializeLocalConfig() {
        List<RemoteTestItem> global;
        try {
            String string = FirebaseConfigManager.INSTANCE.getString("android_ab_test_local");
            if (StringsKt.isBlank(string)) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 本地AB测试配置为空");
                return;
            }
            RemoteTestConfig remoteTestConfig = (RemoteTestConfig) GsonUtils.fromJson(string, RemoteTestConfig.class);
            this.localConfig = remoteTestConfig;
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🏠 本地AB测试配置初始化成功，共" + ((remoteTestConfig == null || (global = remoteTestConfig.getGlobal()) == null) ? 0 : global.size()) + "个测试");
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "❌ 本地AB测试配置初始化失败: " + e.getMessage());
        }
    }

    public final void j(String testKey, int groupId, int version) {
        List<RemoteTestGroup> groups;
        try {
            MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
            aBTestPreferences.putInt("remote_ab_test_" + testKey, groupId);
            aBTestPreferences.putInt("remote_ab_test_version_" + testKey, version);
            g();
            if (groupId == -1) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "保存分组,当前测试: " + testKey + ", value: " + groupId + "(未进组)");
                return;
            }
            RemoteTestItem testConfig = getTestConfig(testKey);
            RemoteTestGroup remoteTestGroup = null;
            Object obj = null;
            remoteTestGroup = null;
            if (testConfig != null && (groups = testConfig.getGroups()) != null) {
                for (Object obj2 : groups) {
                    if (((RemoteTestGroup) obj2).getId() == groupId) {
                        obj = obj2;
                        break;
                    }
                }
                remoteTestGroup = (RemoteTestGroup) obj;
            }
            if (remoteTestGroup == null) {
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "保存分组,当前测试: " + testKey + ", value: " + groupId + ", 但未找到对应分组配置");
                return;
            }
            Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("version", Integer.valueOf(version)));
            FirebaseLogger.INSTANCE.logEvent(remoteTestGroup.getFirebaseEvent(), mapMapOf);
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "保存分组,当前测试: " + testKey + ", value: " + groupId + ", 上报事件: " + remoteTestGroup.getFirebaseEvent() + ", 参数: " + mapMapOf);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "❌ 保存测试分组失败: " + e.getMessage());
        }
    }

    public final void onAppStart() {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("RemoteABTestManager", "🚀 应用启动，检查待推全分组");
        List<String> allTestKeys = getAllTestKeys();
        if (allTestKeys.isEmpty()) {
            logUtils.debugInfo("RemoteABTestManager", "✅ 无AB测试配置");
            return;
        }
        MMKVGlobalPreferences aBTestPreferences = getABTestPreferences();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : allTestKeys) {
            if (aBTestPreferences.getInt("pending_force_group_" + ((String) obj), -1) != -1) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "✅ 无待推全分组");
            return;
        }
        LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🔄 发现" + arrayList.size() + "个待推全分组");
        for (String str : arrayList) {
            int i = aBTestPreferences.getInt("pending_force_group_" + str, -1);
            int i2 = aBTestPreferences.getInt("pending_force_group_version_" + str, 0);
            if (i != -1) {
                j(str, i, i2);
                aBTestPreferences.remove("pending_force_group_" + str);
                aBTestPreferences.remove("pending_force_group_version_" + str);
                LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "✅ 推全生效: " + str + " = " + i + " (version: " + i2 + ")");
            }
        }
    }

    public final void onRemoteConfigReceived(@NotNull RemoteTestConfig testConfig) {
        Intrinsics.checkNotNullParameter(testConfig, "testConfig");
        LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "📡 远端配置拉取成功，共" + testConfig.getGlobal().size() + "个测试");
        this.remoteConfig = testConfig;
        boolean z = false;
        for (RemoteTestItem remoteTestItem : testConfig.getGlobal()) {
            String testKey = remoteTestItem.getTestKey();
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("RemoteABTestManager", "🔄 处理测试: " + testKey + " (version: " + remoteTestItem.getVersion() + ")");
            if (!c(remoteTestItem)) {
                logUtils.debugInfo("RemoteABTestManager", "⏭️ 应用版本不满足，跳过: " + testKey);
            } else if (!remoteTestItem.isNewUser() || f()) {
                if (!remoteTestItem.getEnableForceGroup() || remoteTestItem.getForceGroupId() == null) {
                    int i = getABTestPreferences().getInt("remote_ab_test_" + testKey, -2);
                    if (i == -2 || i == -1) {
                        Integer numB = b(remoteTestItem);
                        if (numB != null) {
                            j(testKey, numB.intValue(), remoteTestItem.getVersion());
                            if (numB.intValue() == -1) {
                                logUtils.debugInfo("RemoteABTestManager", "🌐 远端分组: " + testKey + " = " + numB + " (未进组, version: " + remoteTestItem.getVersion() + ")");
                            } else {
                                logUtils.debugInfo("RemoteABTestManager", "🌐 远端分组: " + testKey + " = " + numB + " (version: " + remoteTestItem.getVersion() + ")");
                            }
                        } else {
                            logUtils.debugInfo("RemoteABTestManager", "❌ 远端分组失败: " + testKey);
                        }
                    } else {
                        logUtils.debugInfo("RemoteABTestManager", "⏭️ 已分组，跳过: " + testKey + " = " + i);
                    }
                } else {
                    e(remoteTestItem);
                }
                z = true;
            } else {
                logUtils.debugInfo("RemoteABTestManager", "⏭️ 不是新用户，跳过: " + testKey + " (isNewUser=true)");
            }
        }
        if (z) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "remote数据返回后，有新的分组，需要同步用户信息");
            UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
            if (userInfoData != null) {
                FlutterMethodViewModel.postUserInfo$default(AppKt.getFlutterMethodViewModel(), userInfoData, null, new Function1() { // from class: z0.a
                    public final Object invoke(Object obj) {
                        return RemoteABTestManager.h((ApiResponse) obj);
                    }
                }, 2, null);
            }
        }
    }

    public final void updateTestValue(@NotNull String testKey, int value) {
        List<RemoteTestGroup> groups;
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        if (!AppConstantInfo.INSTANCE.isDebug()) {
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "⚠️ 非调试环境，不允许修改分组: " + testKey);
            return;
        }
        getABTestPreferences().putInt("debug_override_" + testKey, value);
        RemoteTestItem testConfig = getTestConfig(testKey);
        RemoteTestGroup remoteTestGroup = null;
        Object obj = null;
        remoteTestGroup = null;
        if (testConfig != null && (groups = testConfig.getGroups()) != null) {
            for (Object obj2 : groups) {
                if (((RemoteTestGroup) obj2).getId() == value) {
                    obj = obj2;
                    break;
                }
            }
            remoteTestGroup = (RemoteTestGroup) obj;
        }
        if (remoteTestGroup != null) {
            FirebaseLogger.INSTANCE.logEvent(remoteTestGroup.getFirebaseEvent(), MapsKt.mapOf(new Pair[]{TuplesKt.to("version", "debug_override"), TuplesKt.to("source", "debug_manual")}));
            LogUtils.INSTANCE.debugInfo("RemoteABTestManager", "🔧 调试修改: " + testKey + " = " + value + ", 事件: " + remoteTestGroup.getFirebaseEvent());
        }
    }
}
