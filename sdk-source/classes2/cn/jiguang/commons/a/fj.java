package cn.jiguang.commons.a;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fj {
    public static void a(u uVar, u uVar2) {
        if (uVar == null || uVar2 == null) {
            return;
        }
        if (uVar2.b() > 0) {
            uVar.a(uVar2.b());
        }
        if (uVar2.c() > 0) {
            uVar.b(uVar2.c());
        }
        if (uVar2.d() != null && !uVar2.d().isEmpty()) {
            uVar.b(uVar2.d());
        }
        if (uVar2.e() != 0) {
            uVar.c(uVar2.e());
        }
        if (uVar2.f() != 0 && (uVar.f() == 0 || Math.abs(uVar2.f()) < Math.abs(uVar.f()))) {
            uVar.d(uVar2.f());
        }
        if (uVar2.j() > 0) {
            uVar.f(uVar2.j());
        }
        if (uVar2.k() != Integer.MIN_VALUE) {
            uVar.g(uVar2.k());
        }
        if (uVar2.l() != null && !uVar2.l().isEmpty()) {
            uVar.d(uVar2.l());
        }
        if (uVar2.m() != 0) {
            uVar.h(uVar2.m());
        }
        if (uVar2.n() >= 0) {
            uVar.i(uVar2.n());
        }
        if (uVar2.o() >= 0) {
            uVar.j(uVar2.o());
        }
        if (uVar2.p() >= 0) {
            uVar.k(uVar2.p());
        }
        if (uVar2.q() != null && !uVar2.q().isEmpty()) {
            uVar.e(uVar2.q());
        }
        if (uVar2.r() != null && !uVar2.r().isEmpty()) {
            uVar.f(uVar2.r());
        }
        if (uVar2.s() >= 0) {
            uVar.l(uVar2.s());
        }
        if (uVar2.t() != null && !uVar2.t().isEmpty()) {
            for (Integer num : uVar2.t()) {
                if (!uVar.t().contains(num)) {
                    uVar.t().add(num);
                }
            }
        }
        if (uVar2.g() != null && !uVar2.g().isEmpty()) {
            for (String str : uVar2.g()) {
                if (!uVar.g().contains(str)) {
                    uVar.c(str);
                }
            }
        }
        if (uVar2.h() != null) {
            j jVarH = uVar.h();
            j jVarH2 = uVar2.h();
            if (jVarH == null) {
                uVar.a(jVarH2);
            } else {
                if (jVarH2.b() != -1) {
                    jVarH.a(jVarH2.b());
                }
                if (!TextUtils.isEmpty(jVarH2.c())) {
                    jVarH.a(jVarH2.c());
                }
                if (!jVarH2.d().isEmpty()) {
                    for (Integer num2 : jVarH2.d()) {
                        if (!jVarH.d().contains(num2)) {
                            jVarH.d().add(num2);
                        }
                    }
                }
                if (!TextUtils.isEmpty(jVarH2.e())) {
                    jVarH.b(jVarH2.e());
                }
                if (!jVarH2.f().isEmpty()) {
                    for (String str2 : jVarH2.f()) {
                        if (!jVarH.f().contains(str2)) {
                            jVarH.f().add(str2);
                        }
                    }
                }
                if (jVarH2.g() != Integer.MIN_VALUE) {
                    jVarH.b(jVarH2.g());
                }
                if (jVarH2.h() != 0) {
                    jVarH.c(jVarH2.h());
                }
                if (jVarH2.i() != 0) {
                    jVarH.d(jVarH2.i());
                }
                jVarH.e(jVarH2.j());
                List<String> listK = jVarH2.k();
                if (listK != null && !listK.isEmpty()) {
                    for (String str3 : listK) {
                        if (!jVarH.k().contains(str3)) {
                            jVarH.k().add(str3);
                        }
                    }
                }
                List<String> listL = jVarH2.l();
                if (listL != null && !listL.isEmpty()) {
                    for (String str4 : listL) {
                        if (!jVarH.l().contains(str4)) {
                            jVarH.l().add(str4);
                        }
                    }
                }
            }
        }
        if (uVar2.i() != null) {
            l lVarI = uVar.i();
            l lVarI2 = uVar2.i();
            if (lVarI == null) {
                uVar.a(lVarI2);
                return;
            }
            if (!TextUtils.isEmpty(lVarI2.b())) {
                lVarI.a(lVarI2.b());
            }
            if (lVarI2.c() != 0) {
                lVarI.a(lVarI2.c());
            }
            if (lVarI2.d() != 0) {
                lVarI.b(lVarI2.d());
            }
            if (lVarI2.e() != 0) {
                lVarI.c(lVarI2.e());
            }
        }
    }
}
