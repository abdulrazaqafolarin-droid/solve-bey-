package com.bykv.vk.openvk.kq.kq.kq.bob;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements Serializable {
    public int bob;
    private boolean dgq;
    private boolean fax;
    private boolean gm;
    private int ibd;
    private int jhe;
    private int mq;
    private int mxq;
    private boolean nn;
    private int nze;
    public String oq;
    private oq rhi;
    private oq rjo;
    private String sns;
    private String suf;
    private String syt;
    private long wcx;
    private int ubx = 204800;
    private int vvw = 0;
    private int wki = 0;
    protected float kq = -1.0f;
    public final HashMap<String, Object> fou = new HashMap<>();
    private int uml = 10000;
    private int nb = 10000;
    private int ou = 10000;
    private int ebt = 0;
    public int csi = 1;
    private JSONObject rs = new JSONObject();

    public bob(String str, oq oqVar, oq oqVar2, int i, int i2) {
        this.mq = 0;
        this.jhe = 0;
        this.syt = str;
        this.rhi = oqVar;
        this.rjo = oqVar2;
        this.mq = i;
        this.jhe = i2;
    }

    public JSONObject bob() {
        return this.rs;
    }

    public String csi() {
        return this.syt;
    }

    public int dgq() {
        return this.mxq;
    }

    public boolean ebt() {
        return this.nn;
    }

    public int fax() {
        return this.nb;
    }

    public int fou() {
        return this.rs.optInt("pitaya_cache_size", 0);
    }

    public int gm() {
        return this.uml;
    }

    public int jhe() {
        return this.ebt;
    }

    public void kq(int i) {
        this.ibd = i;
    }

    public int mq() {
        return this.ou;
    }

    public String mxq() {
        if (suf()) {
            return this.rjo.ubx();
        }
        oq oqVar = this.rhi;
        if (oqVar != null) {
            return oqVar.ubx();
        }
        return null;
    }

    public oq nb() {
        return this.rjo;
    }

    public long nn() {
        return this.wcx;
    }

    public float nze() {
        float f = this.kq;
        if (f != -1.0f) {
            return f;
        }
        if (suf()) {
            return this.rjo.syt();
        }
        oq oqVar = this.rhi;
        if (oqVar != null) {
            return oqVar.syt();
        }
        return -1.0f;
    }

    public boolean oq() {
        return this.ibd == 2;
    }

    public boolean ou() {
        return this.dgq;
    }

    public int rhi() {
        if (suf()) {
            return this.rjo.nze();
        }
        oq oqVar = this.rhi;
        if (oqVar != null) {
            return oqVar.nze();
        }
        return 0;
    }

    public boolean rjo() {
        return this.fax;
    }

    public String sns() {
        if (suf()) {
            return this.rjo.suf();
        }
        oq oqVar = this.rhi;
        if (oqVar != null) {
            return oqVar.suf();
        }
        return null;
    }

    public boolean suf() {
        oq oqVar;
        return this.jhe == 1 && (oqVar = this.rjo) != null && !TextUtils.isEmpty(oqVar.ubx()) && (com.bykv.vk.openvk.kq.kq.kq.bob.rhi() == 2 || this.mq == 1);
    }

    public int syt() {
        return this.nze;
    }

    public boolean ubx() {
        return this.gm;
    }

    public oq uml() {
        return this.rhi;
    }

    public long vvw() {
        if (suf()) {
            return this.rjo.csi();
        }
        oq oqVar = this.rhi;
        if (oqVar != null) {
            return oqVar.csi();
        }
        return 0L;
    }

    public int wcx() {
        return this.mq;
    }

    public boolean wki() {
        if (suf()) {
            return this.rjo.mq();
        }
        oq oqVar = this.rhi;
        if (oqVar != null) {
            return oqVar.mq();
        }
        return true;
    }

    public void bob(int i) {
        this.mxq = i;
    }

    public synchronized Object csi(String str) {
        return this.fou.get(str);
    }

    public void fou(String str) {
        this.oq = str;
    }

    public boolean kq() {
        int i = this.ibd;
        return i == 1 || i == 2;
    }

    public void oq(String str) {
        this.suf = str;
    }

    public void rjo(int i) {
        this.ou = i;
    }

    public void syt(int i) {
        this.ebt = i;
    }

    public void bob(String str) {
        this.sns = str;
    }

    public void csi(int i) {
        this.uml = i;
    }

    public void fou(int i) {
        this.bob = i;
    }

    public void kq(String str) {
        this.syt = str;
    }

    public void oq(int i) {
        this.nze = i;
    }

    public void bob(boolean z2) {
        this.nn = z2;
    }

    public void kq(long j) {
        this.wcx = j;
    }

    public void oq(boolean z2) {
        this.dgq = z2;
    }

    public void kq(boolean z2) {
        this.gm = z2;
    }

    public void rhi(int i) {
        this.nb = i;
    }

    public synchronized void kq(String str, Object obj) {
        this.fou.put(str, obj);
    }
}
