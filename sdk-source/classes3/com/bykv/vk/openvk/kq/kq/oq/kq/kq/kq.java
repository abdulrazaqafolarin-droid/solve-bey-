package com.bykv.vk.openvk.kq.kq.oq.kq.kq;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements com.bykv.vk.openvk.kq.kq.kq.kq.oq {
    public String a = "video_reward_full";
    public String b = "video_brand";
    public String c = "video_splash";
    public String d = "video_default";
    public String e = null;
    public String f = null;
    public String g = null;
    public String h = null;
    public String i = null;

    public static void a(File[] fileArr, int i, Set<String> set) {
        if (i >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.bykv.vk.openvk.kq.kq.oq.kq.kq.kq.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i < listAsList.size()) {
                        File file = (File) listAsList.get(i);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i)).delete();
                        }
                        i++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final List<com.bykv.vk.openvk.kq.kq.kq.kq.kq> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.vk.openvk.kq.kq.kq.kq.kq(new File(kq()).listFiles(), com.bykv.vk.openvk.kq.kq.oq.kq.bob()));
        arrayList.add(new com.bykv.vk.openvk.kq.kq.kq.kq.kq(new File(oq()).listFiles(), com.bykv.vk.openvk.kq.kq.oq.kq.oq()));
        arrayList.add(new com.bykv.vk.openvk.kq.kq.kq.kq.kq(new File(csi()).listFiles(), com.bykv.vk.openvk.kq.kq.oq.kq.fou()));
        arrayList.add(new com.bykv.vk.openvk.kq.kq.kq.kq.kq(new File(bob()).listFiles(), com.bykv.vk.openvk.kq.kq.oq.kq.csi()));
        return arrayList;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq.oq
    public String bob() {
        if (this.i == null) {
            this.i = this.e + File.separator + this.d;
            File file = new File(this.i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.i;
    }

    public final Set<String> c() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.kq.kq.oq.kq.kq kqVar : com.bykv.vk.openvk.kq.kq.oq.kq.kq.kq.values()) {
            if (kqVar != null && kqVar.kq() != null) {
                com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVarKq = kqVar.kq();
                hashSet.add(com.bykv.vk.openvk.kq.kq.oq.fou.oq.oq(bobVarKq.csi(), bobVarKq.sns()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.kq.kq.oq.fou.oq.bob(bobVarKq.csi(), bobVarKq.sns()).getAbsolutePath());
            }
        }
        for (com.bykv.vk.openvk.kq.kq.oq.kq.oq.oq oqVar : com.bykv.vk.openvk.kq.kq.oq.kq.oq.bob.kq.values()) {
            if (oqVar != null && oqVar.kq() != null) {
                com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVarKq2 = oqVar.kq();
                hashSet.add(com.bykv.vk.openvk.kq.kq.oq.fou.oq.oq(bobVarKq2.csi(), bobVarKq2.sns()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.kq.kq.oq.fou.oq.bob(bobVarKq2.csi(), bobVarKq2.sns()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    public String csi() {
        if (this.g == null) {
            this.g = this.e + File.separator + this.b;
            File file = new File(this.g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.g;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq.oq
    public synchronized void fou() {
        try {
            Set<String> setC = null;
            for (com.bykv.vk.openvk.kq.kq.kq.kq.kq kqVar : b()) {
                File[] fileArrKq = kqVar.kq();
                if (fileArrKq != null && fileArrKq.length >= kqVar.oq()) {
                    if (setC == null) {
                        setC = c();
                    }
                    int iOq = kqVar.oq() - 2;
                    if (iOq < 0) {
                        iOq = 0;
                    }
                    a(kqVar.kq(), iOq, setC);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq.oq
    public void kq(String str) {
        this.e = str;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq.oq
    public String oq() {
        if (this.h == null) {
            this.h = this.e + File.separator + this.c;
            File file = new File(this.h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.h;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq.oq
    public String kq() {
        if (this.f == null) {
            this.f = this.e + File.separator + this.a;
            File file = new File(this.f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq.oq
    public long oq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        if (TextUtils.isEmpty(bobVar.csi()) || TextUtils.isEmpty(bobVar.sns())) {
            return 0L;
        }
        return com.bykv.vk.openvk.kq.kq.oq.fou.oq.kq(bobVar.csi(), bobVar.sns());
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq.oq
    public boolean kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        if (TextUtils.isEmpty(bobVar.csi()) || TextUtils.isEmpty(bobVar.sns())) {
            return false;
        }
        return new File(bobVar.csi(), bobVar.sns()).exists();
    }
}
