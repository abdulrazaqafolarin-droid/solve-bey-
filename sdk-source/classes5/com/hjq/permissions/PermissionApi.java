package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class PermissionApi {

    @NonNull
    public static final PermissionDelegate a;

    static {
        if (AndroidVersion.f()) {
            a = new PermissionDelegateImplV33();
            return;
        }
        if (AndroidVersion.e()) {
            a = new PermissionDelegateImplV31();
            return;
        }
        if (AndroidVersion.d()) {
            a = new PermissionDelegateImplV30();
            return;
        }
        if (AndroidVersion.c()) {
            a = new PermissionDelegateImplV29();
            return;
        }
        if (AndroidVersion.o()) {
            a = new PermissionDelegateImplV28();
            return;
        }
        if (AndroidVersion.n()) {
            a = new PermissionDelegateImplV26();
            return;
        }
        if (AndroidVersion.l()) {
            a = new PermissionDelegateImplV23();
            return;
        }
        if (AndroidVersion.j()) {
            a = new PermissionDelegateImplV21();
            return;
        }
        if (AndroidVersion.i()) {
            a = new PermissionDelegateImplV19();
        } else if (AndroidVersion.h()) {
            a = new PermissionDelegateImplV18();
        } else {
            a = new PermissionDelegateImplV14();
        }
    }

    public static boolean a(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (k(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List<String> b(@NonNull Context context, @NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (!g(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static List<String> c(@NonNull List<String> list, @NonNull int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] == -1) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public static List<String> d(@NonNull Context context, @NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (g(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static List<String> e(@NonNull List<String> list, @NonNull int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] == 0) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public static Intent f(@NonNull Context context, @NonNull String str) {
        return a.getPermissionIntent(context, str);
    }

    public static boolean g(@NonNull Context context, @NonNull String str) {
        return a.isGrantedPermission(context, str);
    }

    public static boolean h(@NonNull Context context, @NonNull List<String> list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!g(context, it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean i(@NonNull Activity activity, @NonNull String str) {
        return a.isPermissionPermanentDenied(activity, str);
    }

    public static boolean j(@NonNull Activity activity, @NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (i(activity, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(@NonNull String str) {
        return PermissionUtils.q(str);
    }
}
