package com.bykv.vk.openvk.kq.kq.kq.bob;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public int a;
    public int b;
    public long c;
    public double d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public double k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f156m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f157n = -1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f158o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f159p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f160q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f161r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f162s = 307200;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f163t = 1;

    public int bob() {
        return this.b;
    }

    public long csi() {
        return this.c;
    }

    public String dgq() {
        return this.e;
    }

    public int fax() {
        return this.f159p;
    }

    public int fou() {
        return this.f156m;
    }

    public int gm() {
        return this.f158o;
    }

    public int jhe() {
        return this.f163t;
    }

    public int kq() {
        return this.f155l;
    }

    public boolean mq() {
        return this.f160q == 0;
    }

    public int mxq() {
        return this.f160q;
    }

    public String nn() {
        return this.f;
    }

    public int nze() {
        if (this.f162s < 0) {
            this.f162s = 307200;
        }
        long j = this.f162s;
        long j2 = this.c;
        if (j > j2) {
            this.f162s = (int) j2;
        }
        return this.f162s;
    }

    public int oq() {
        return this.a;
    }

    public double rhi() {
        return this.d;
    }

    public double rjo() {
        return this.k;
    }

    public int sns() {
        return this.f161r;
    }

    public String suf() {
        if (TextUtils.isEmpty(this.j)) {
            this.j = com.bykv.vk.openvk.kq.kq.kq.rjo.oq.kq(this.g);
        }
        return this.j;
    }

    public float syt() {
        return this.f157n;
    }

    public String ubx() {
        return this.g;
    }

    public String vvw() {
        return this.h;
    }

    public JSONObject wcx() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", oq());
            jSONObject.put("cover_url", nn());
            jSONObject.put("cover_width", bob());
            jSONObject.put("endcard", vvw());
            jSONObject.put("file_hash", suf());
            jSONObject.put("resolution", dgq());
            jSONObject.put("size", csi());
            jSONObject.put("video_duration", rhi());
            jSONObject.put("video_url", ubx());
            jSONObject.put("playable_download_url", wki());
            jSONObject.put("if_playable_loading_show", gm());
            jSONObject.put("remove_loading_page_type", fax());
            jSONObject.put("fallback_endcard_judge", kq());
            jSONObject.put("video_preload_size", nze());
            jSONObject.put("reward_video_cached_type", mxq());
            jSONObject.put("execute_cached_type", sns());
            jSONObject.put("endcard_render", fou());
            jSONObject.put("replay_time", jhe());
            jSONObject.put("play_speed_ratio", syt());
            if (rjo() > 0.0d) {
                jSONObject.put("start", rjo());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String wki() {
        return this.i;
    }

    public void bob(int i) {
        this.b = i;
    }

    public void csi(String str) {
        this.i = str;
    }

    public void dgq(int i) {
        this.f159p = i;
    }

    public void fou(int i) {
        this.f156m = i;
    }

    public void kq(int i) {
        this.f155l = i;
    }

    public void nn(int i) {
        this.f163t = Math.min(4, Math.max(1, i));
    }

    public void oq(int i) {
        this.a = i;
    }

    public void rhi(String str) {
        this.j = str;
    }

    public void rjo(int i) {
        this.f161r = i;
    }

    public void syt(int i) {
        this.f158o = i;
    }

    public void bob(String str) {
        this.g = str;
    }

    public void csi(int i) {
        this.f162s = i;
    }

    public void fou(String str) {
        this.h = str;
    }

    public void kq(long j) {
        this.c = j;
    }

    public void oq(String str) {
        this.f = str;
    }

    public void rhi(int i) {
        this.f160q = i;
    }

    public void kq(double d) {
        this.d = d;
    }

    public void kq(String str) {
        this.e = str;
    }
}
