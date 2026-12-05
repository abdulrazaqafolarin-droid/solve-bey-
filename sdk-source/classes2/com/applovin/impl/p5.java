package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class p5 extends i5 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static JSONObject f982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f983k = new Object();
    private static final Map l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a3 f984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f986i;

    public interface b {
        void a(JSONArray jSONArray);
    }

    public static class c implements c5.a, Runnable {
        private final b a;
        private final Object b;
        private int c;
        private final AtomicBoolean d;
        private final Collection e;
        private final com.applovin.impl.sdk.k f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final com.applovin.impl.sdk.o f987g;

        @Override // java.lang.Runnable
        public void run() {
            if (this.d.compareAndSet(false, true)) {
                a();
            }
        }

        private c(int i2, b bVar, com.applovin.impl.sdk.k kVar) {
            this.c = i2;
            this.a = bVar;
            this.f = kVar;
            this.f987g = kVar.O();
            this.b = new Object();
            this.e = new ArrayList(i2);
            this.d = new AtomicBoolean();
        }

        @Override // com.applovin.impl.c5.a
        public void a(c5 c5Var) {
            boolean z;
            synchronized (this.b) {
                this.e.add(c5Var);
                int i2 = this.c - 1;
                this.c = i2;
                z = i2 < 1;
            }
            if (z && this.d.compareAndSet(false, true)) {
                if (n7.i() && ((Boolean) this.f.a(x4.P)).booleanValue()) {
                    this.f.q0().a((i5) new r6(this.f, "handleSignalCollectionCompleted", new Runnable() { // from class: com.applovin.impl.ld
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a();
                        }
                    }), d6.b.MEDIATION);
                } else {
                    a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            ArrayList<c5> arrayList;
            synchronized (this.b) {
                arrayList = new ArrayList(this.e);
            }
            JSONArray jSONArray = new JSONArray();
            for (c5 c5Var : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    d5 d5VarF = c5Var.f();
                    jSONObject.put("name", d5VarF.c());
                    jSONObject.put("class", d5VarF.b());
                    jSONObject.put("adapter_version", c5Var.a());
                    jSONObject.put("sdk_version", c5Var.d());
                    JSONObject jSONObject2 = new JSONObject();
                    MaxError maxErrorC = c5Var.c();
                    if (maxErrorC != null) {
                        jSONObject2.put("error_message", maxErrorC.getMessage());
                    } else {
                        jSONObject2.put("signal", c5Var.e());
                    }
                    jSONObject2.put("signal_collection_time_ms", c5Var.b());
                    jSONObject2.put("is_cached", c5Var.g());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f987g.a("TaskCollectSignals", "Collected signal from " + d5VarF);
                    }
                } catch (JSONException e) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f987g.a("TaskCollectSignals", "Failed to create signal data", e);
                    }
                    this.f.D().a("TaskCollectSignals", "createSignalsData", e);
                }
            }
            a(jSONArray);
        }

        private void a(JSONArray jSONArray) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(jSONArray);
            }
        }
    }

    public p5(a3 a3Var, Context context, com.applovin.impl.sdk.k kVar, b bVar) {
        super("TaskCollectSignals", kVar);
        this.f984g = a3Var;
        this.f985h = context;
        this.f986i = bVar;
    }

    private void a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        c cVar = new c(jSONArray.length(), this.f986i, this.a);
        this.a.q0().a(new r6(this.a, "timeoutCollectSignal", cVar), d6.b.TIMEOUT, ((Long) this.a.a(r3.w7)).longValue());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            a(new d5(this.f984g, jSONArray.getJSONObject(i2), jSONObject, this.a), cVar);
        }
    }

    private void b(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        Set set = (Set) l.get(this.f984g.b());
        if (set == null || set.isEmpty()) {
            a("No signal providers found for ad unit: " + this.f984g.b(), (Throwable) null);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                jSONArray2.put(jSONObject2);
            }
        }
        a(jSONArray2, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        try {
            synchronized (f983k) {
                jSONArray = JsonUtils.getJSONArray(f982j, "signal_providers", null);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (l.size() > 0) {
                    b(jSONArray, f982j);
                    return;
                } else {
                    a(jSONArray, f982j);
                    return;
                }
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.c.k(this.b, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.a.a(z4.F, JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (l.size() > 0) {
                    b(jSONArray2, jSONObject);
                    return;
                } else {
                    a(jSONArray2, jSONObject);
                    return;
                }
            }
            a("No signal providers found", (Throwable) null);
        } catch (InterruptedException e) {
            a("Failed to wait for signals", e);
            this.a.D().a("TaskCollectSignals", "waitForSignals", e);
        } catch (JSONException e2) {
            a("Failed to parse signals JSON", e2);
            this.a.D().a("TaskCollectSignals", "parseSignalsJSON", e2);
        } catch (Throwable th) {
            a("Failed to collect signals", th);
            this.a.D().a("TaskCollectSignals", "collectSignals", th);
        }
    }

    private void a(final d5 d5Var, final c5.a aVar) {
        if (d5Var.r()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.kd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(d5Var, aVar);
                }
            });
        } else {
            this.a.X().collectSignal(d5Var, this.f985h, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d5 d5Var, c5.a aVar) {
        this.a.X().collectSignal(d5Var, this.f985h, aVar);
    }

    private void a(String str, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "No signals collected: " + str, th);
        }
        b bVar = this.f986i;
        if (bVar != null) {
            bVar.a(new JSONArray());
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (f983k) {
            f982j = jSONObject;
        }
    }

    public static void a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    l.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e) {
            com.applovin.impl.sdk.o.c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e);
            kVar.D().a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e);
        }
    }
}
