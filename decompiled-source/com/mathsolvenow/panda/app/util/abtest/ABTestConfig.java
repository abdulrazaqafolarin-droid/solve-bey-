package com.mathsolvenow.panda.app.util.abtest;

import com.mathsolvenow.panda.preference.Preferences;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ABTestConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR \u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;", "", "testKey", "", "getTestKey", "()Ljava/lang/String;", "testName", "getTestName", "isNewUser", "", "()Z", "groups", "", "Lcom/mathsolvenow/panda/app/util/abtest/TestGroup;", "getGroups", "()Ljava/util/List;", "requireRestart", "getRequireRestart", "onGroupChanged", "Lkotlin/Function1;", "", "", "getOnGroupChanged", "()Lkotlin/jvm/functions/Function1;", "getCurrentTypeName", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ABTestConfig {

    /* JADX INFO: compiled from: ABTestConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nABTestConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ABTestConfig.kt\ncom/mathsolvenow/panda/app/util/abtest/ABTestConfig$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
    public static final class DefaultImpls {
        @Nullable
        public static String getCurrentTypeName(@NotNull ABTestConfig aBTestConfig) {
            Object next;
            int i = Preferences.INSTANCE.getGlobal().getInt(aBTestConfig.getTestKey(), -2);
            if (i < 0) {
                return null;
            }
            Iterator<T> it = aBTestConfig.getGroups().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((TestGroup) next).getId() != i);
            TestGroup testGroup = (TestGroup) next;
            if (testGroup != null) {
                return testGroup.getFirebaseEvent();
            }
            return null;
        }
    }

    @Nullable
    String getCurrentTypeName();

    @NotNull
    List<TestGroup> getGroups();

    @Nullable
    Function1<Integer, Unit> getOnGroupChanged();

    boolean getRequireRestart();

    @NotNull
    String getTestKey();

    @NotNull
    String getTestName();

    /* JADX INFO: renamed from: isNewUser */
    boolean getIsNewUser();
}
