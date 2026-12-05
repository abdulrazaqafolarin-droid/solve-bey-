package com.bytedance.sdk.openadsdk.sns;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fax;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements Comparable<kq> {
    private int bob;
    private int csi;
    private final String oq;
    private int rjo;
    private long suf;
    private final ArrayList<Long> kq = new ArrayList<>();
    private final ArrayList<Long> fou = new ArrayList<>();
    private final ArrayList<Long> rhi = new ArrayList<>();
    private final ArrayList<Long> syt = new ArrayList<>();
    private final HashMap<String, oq> dgq = new HashMap<>();
    private int nn = 0;
    private int ubx = 0;
    private final HashMap<String, oq> vvw = new HashMap<>();
    private int wki = 0;
    private final ArrayList<String> nze = new ArrayList<>();

    public kq(String str) {
        this.oq = str;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0107 A[PHI: r10 r14
  0x0107: PHI (r10v3 int) = (r10v2 int), (r10v5 int), (r10v5 int) binds: [B:34:0x00e6, B:39:0x00fa, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r14v2 long) = (r14v1 long), (r14v4 long), (r14v4 long) binds: [B:34:0x00e6, B:39:0x00fa, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    private void oq(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long j;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        int[] iArrVvw = com.bytedance.sdk.openadsdk.rhi.kq.kq().vvw();
        long j2 = 60000;
        if (iArrVvw != null) {
            int i4 = 0;
            while (i4 < iArrVvw.length) {
                int i5 = iArrVvw[i4];
                long j3 = jElapsedRealtime - (((long) i5) * j2);
                Iterator<String> it = this.vvw.keySet().iterator();
                long j4 = 0;
                while (it.hasNext()) {
                    String next = it.next();
                    Iterator<String> it2 = it;
                    oq oqVar = this.vvw.get(next);
                    if (oqVar != null) {
                        long jKq = oqVar.kq(j3, jElapsedRealtime);
                        j4 += jKq;
                        if (jKq <= 0 && i4 == iArrVvw.length - 1) {
                            hashSet4.add(next);
                        }
                    }
                    it = it2;
                }
                if (j4 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i5)), j4);
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                    long jOptInt = ((long) jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i5)))) + j4;
                    if (jOptInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i5)), jOptInt);
                    }
                } else {
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                }
                i4++;
                hashSet4 = hashSet2;
                hashSet5 = hashSet3;
                j2 = 60000;
            }
        }
        HashSet hashSet6 = hashSet4;
        HashSet hashSet7 = hashSet5;
        int[] iArrWki = com.bytedance.sdk.openadsdk.rhi.kq.kq().wki();
        if (iArrWki != null) {
            int i6 = 0;
            while (i6 < iArrWki.length) {
                int i7 = iArrWki[i6];
                long j5 = jElapsedRealtime - (((long) i7) * 60000);
                Iterator<String> it3 = this.dgq.keySet().iterator();
                int i8 = 0;
                long j6 = 0;
                while (it3.hasNext()) {
                    String next2 = it3.next();
                    Iterator<String> it4 = it3;
                    oq oqVar2 = this.dgq.get(next2);
                    if (oqVar2 != null) {
                        long jKq2 = oqVar2.kq(j5, jElapsedRealtime);
                        j6 += jKq2;
                        if (jKq2 > 20000) {
                            i8++;
                        }
                        if (jKq2 > 0 || i6 != iArrWki.length - 1) {
                            hashSet = hashSet7;
                        } else {
                            hashSet = hashSet7;
                            hashSet.add(next2);
                        }
                    } else {
                        hashSet = hashSet7;
                    }
                    hashSet7 = hashSet;
                    it3 = it4;
                }
                HashSet hashSet8 = hashSet7;
                if (j6 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i7)), j6);
                    j = jElapsedRealtime;
                    long jOptInt2 = ((long) jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i7)))) + j6;
                    if (jOptInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i7)), jOptInt2);
                    }
                } else {
                    j = jElapsedRealtime;
                }
                if (i8 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i7)), i8);
                    int iOptInt = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i7))) + i8;
                    if (iOptInt != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i7)), iOptInt);
                    }
                }
                i6++;
                hashSet7 = hashSet8;
                jElapsedRealtime = j;
            }
        }
        HashSet hashSet9 = hashSet7;
        if (!hashSet6.isEmpty()) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                this.vvw.remove((String) it5.next());
            }
        }
        if (!hashSet9.isEmpty()) {
            Iterator it6 = hashSet9.iterator();
            while (it6.hasNext()) {
                this.dgq.remove((String) it6.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.rhi.kq.kq().nze() && (i3 = this.nn) != 0) {
            jSONObject.put("v_stay_t_s", i3);
            int iOptInt2 = jSONObject2.optInt("v_stay_t_s") + this.nn;
            if (iOptInt2 != 0) {
                jSONObject2.put("v_stay_t_s", iOptInt2);
            }
        }
        if (com.bytedance.sdk.openadsdk.rhi.kq.kq().suf() && (i2 = this.wki) != 0) {
            jSONObject.put("lp_stay_t_s", i2);
            int iOptInt3 = jSONObject2.optInt("lp_stay_t_s") + this.wki;
            if (iOptInt3 != 0) {
                jSONObject2.put("lp_stay_t_s", iOptInt3);
            }
        }
        if (!com.bytedance.sdk.openadsdk.rhi.kq.kq().sns() || (i = this.ubx) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i);
        int iOptInt4 = jSONObject2.optInt("v_30p_play_c_s") + this.ubx;
        if (iOptInt4 != 0) {
            jSONObject2.put("v_30p_play_c_s", iOptInt4);
        }
    }

    public void kq(@NonNull String str, @Nullable String str2) {
        oq oqVar;
        oq oqVar2;
        oq oqVar3;
        oq oqVar4;
        oq oqVar5;
        oq oqVar6;
        str.hashCode();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (oqVar = this.vvw.get(str2)) != null) {
                    oqVar.fou(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (oqVar2 = this.vvw.get(str2)) != null) {
                    oqVar2.bob(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2) && this.vvw.get(str2) == null) {
                    oq oqVar7 = new oq();
                    this.vvw.put(str2, oqVar7);
                    oqVar7.kq(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
            case "videoForceBreak":
            case "play_error":
                if (!TextUtils.isEmpty(str2) && (oqVar3 = this.dgq.get(str2)) != null && oqVar3.kq() != oq.csi) {
                    oqVar3.oq(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.rhi.kq.kq().nze()) {
                        this.nn = (int) (((long) this.nn) + oqVar3.kq(this.suf, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "feed_play":
                this.rhi.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.rhi.kq.kq().syt()) {
                    this.rjo++;
                }
                if (!TextUtils.isEmpty(str2) && this.dgq.get(str2) == null) {
                    oq oqVar8 = new oq();
                    this.dgq.put(str2, oqVar8);
                    oqVar8.kq(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "show":
                this.kq.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.rhi.kq.kq().rhi()) {
                    this.bob++;
                    break;
                }
                break;
            case "click":
                if (!this.nze.contains(str2)) {
                    if (this.nze.size() > 50) {
                        this.nze.subList(0, 25).clear();
                    }
                    this.nze.add(str2);
                    this.fou.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.rhi.kq.kq().rjo()) {
                        this.csi++;
                    }
                    break;
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (oqVar4 = this.dgq.get(str2)) != null) {
                    oqVar4.fou(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (oqVar5 = this.dgq.get(str2)) != null) {
                    oqVar5.bob(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (oqVar6 = this.vvw.get(str2)) != null && oqVar6.kq() != oq.csi) {
                    oqVar6.oq(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.rhi.kq.kq().suf()) {
                        this.wki = (int) (((long) this.wki) + oqVar6.kq(this.suf, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "videoPercent30":
                if (com.bytedance.sdk.openadsdk.rhi.kq.kq().sns()) {
                    this.ubx++;
                    break;
                }
                break;
            case "dislike":
                this.syt.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }

    public JSONObject kq(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            kq(jSONObject2, jSONObject);
            oq(jSONObject2, jSONObject);
        } catch (Throwable th) {
            fax.bob(th.getMessage(), new Object[0]);
        }
        return jSONObject2;
    }

    public String oq() {
        return this.oq;
    }

    private void kq(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i = 0;
        for (int i2 : iArr) {
            long j2 = j - (((long) i2) * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                jSONObject.put(str + i2, i);
                int iOptInt = jSONObject2.optInt(str + i2) + i;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i2, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void kq(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kq("show_c_", jSONObject, this.kq, com.bytedance.sdk.openadsdk.rhi.kq.kq().dgq(), jElapsedRealtime, jSONObject2);
        kq("click_c_", jSONObject, this.fou, com.bytedance.sdk.openadsdk.rhi.kq.kq().nn(), jElapsedRealtime, jSONObject2);
        kq("v_play_c_", jSONObject, this.rhi, com.bytedance.sdk.openadsdk.rhi.kq.kq().ubx(), jElapsedRealtime, jSONObject2);
        kq("dislike_c_", jSONObject, this.syt, com.bytedance.sdk.openadsdk.rhi.kq.kq().mxq(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.rhi.kq.kq().rhi() && (i3 = this.bob) != 0) {
            jSONObject.put("show_c_s", i3);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.bob;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.rhi.kq.kq().rjo() && (i2 = this.csi) != 0) {
            jSONObject.put("click_c_s", i2);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.csi;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.rhi.kq.kq().syt() || (i = this.rjo) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.rjo;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    public void kq() {
        this.suf = SystemClock.elapsedRealtime();
        this.ubx = 0;
        this.csi = 0;
        this.bob = 0;
        this.wki = 0;
        this.nn = 0;
        this.rjo = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public int compareTo(kq kqVar) {
        return kqVar.bob - this.bob;
    }
}
