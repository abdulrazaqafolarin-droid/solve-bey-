package com.mathsolvenow.panda.config;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.config.FirebaseConfigManager$registerConfigUpdateListener$1;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FirebaseConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/mathsolvenow/panda/config/FirebaseConfigManager$registerConfigUpdateListener$1", "Lcom/google/firebase/remoteconfig/ConfigUpdateListener;", "onUpdate", "", "configUpdate", "Lcom/google/firebase/remoteconfig/ConfigUpdate;", "onError", "error", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigException;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebaseConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseConfigManager.kt\ncom/mathsolvenow/panda/config/FirebaseConfigManager$registerConfigUpdateListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n1761#2,3:192\n1761#2,3:195\n*S KotlinDebug\n*F\n+ 1 FirebaseConfigManager.kt\ncom/mathsolvenow/panda/config/FirebaseConfigManager$registerConfigUpdateListener$1\n*L\n95#1:192,3\n99#1:195,3\n*E\n"})
public final class FirebaseConfigManager$registerConfigUpdateListener$1 implements ConfigUpdateListener {
    public static final void b(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        FirebaseConfigManager.INSTANCE.j(task, null);
    }

    public void onError(FirebaseRemoteConfigException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "远程配置实时更新监听异常:" + error + " ");
    }

    public void onUpdate(ConfigUpdate configUpdate) {
        boolean z;
        Intrinsics.checkNotNullParameter(configUpdate, "configUpdate");
        LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "远程配置实时更新监听，Updated keys: " + configUpdate.getUpdatedKeys());
        Set updatedKeys = configUpdate.getUpdatedKeys();
        Intrinsics.checkNotNullExpressionValue(updatedKeys, "getUpdatedKeys(...)");
        Set set = updatedKeys;
        boolean z2 = true;
        if ((set instanceof Collection) && set.isEmpty()) {
            z = false;
        } else {
            Iterator it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    String str = (String) it.next();
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.startsWith$default(str, FirebaseConfigKeys.AD_TOP_KEY_PREFIX, false, 2, (Object) null) || StringsKt.startsWith$default(str, "adPreConfig", false, 2, (Object) null)) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        }
        Set updatedKeys2 = configUpdate.getUpdatedKeys();
        Intrinsics.checkNotNullExpressionValue(updatedKeys2, "getUpdatedKeys(...)");
        Set set2 = updatedKeys2;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator it2 = set2.iterator();
            do {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
            } while (!Intrinsics.areEqual((String) it2.next(), FirebaseConfigManager.ANDROID_AB_TEST));
        } else {
            z2 = false;
            break;
        }
        boolean zContains = configUpdate.getUpdatedKeys().contains(FirebaseConfigKeys.TUTOR_HOME_VOICE_STT_API_ONLY);
        if (z || z2 || zContains) {
            FirebaseConfigManager.INSTANCE.g().activate().addOnCompleteListener(new OnCompleteListener() { // from class: b1.d
                public final void onComplete(Task task) {
                    FirebaseConfigManager$registerConfigUpdateListener$1.b(task);
                }
            });
        }
    }
}
