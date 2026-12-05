package com.hjq.permissions;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class AndroidManifestInfo {
    public String a;

    @Nullable
    public UsesSdkInfo b;
    public ApplicationInfo d;

    @NonNull
    public final List<PermissionInfo> c = new ArrayList();

    @NonNull
    public final List<ActivityInfo> e = new ArrayList();

    @NonNull
    public final List<ServiceInfo> f = new ArrayList();

    public static final class ActivityInfo {
        public String a;
        public boolean b;
    }

    public static final class ApplicationInfo {
        public String a;
        public boolean b;
    }

    public static final class PermissionInfo {
        public String a;
        public int b;
        public int c;

        public boolean a() {
            return (this.c & 65536) != 0;
        }
    }

    public static final class ServiceInfo {
        public String a;
        public String b;
    }

    public static final class UsesSdkInfo {
        public int a;
    }
}
