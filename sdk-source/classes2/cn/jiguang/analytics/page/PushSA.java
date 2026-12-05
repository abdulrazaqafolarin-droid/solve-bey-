package cn.jiguang.analytics.page;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.aq.d;
import cn.jiguang.ar.j;
import cn.jiguang.ar.u;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.r.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class PushSA {
    public static final String CACHE_PATH = "push_stat_cache.json";
    private static final String KEY_SESSION_ID = "session_id";
    public static final String REPORT_ACTIVE_LAUNCH = "active_launch";
    public static final String REPORT_ACTIVE_TERMINATE = "active_terminate";
    private static final String TAG = "PushSA";
    public static boolean isOnPauseInvoke = false;
    public static boolean isOnResumeInvoke = false;
    private boolean activitySwitch;
    private String cur_activity;
    private final Object cur_session_file_lock;
    private String cur_session_id;
    private boolean firstResume;
    private JSONObject flow_cache;
    private long interval;
    private long latestPauseTime;
    private long latestResumeTime;
    private boolean stat_enable;
    private long tempTimelong;

    public static final class a {
        private static final PushSA a = new PushSA();
    }

    public static class b extends cn.jiguang.aq.b {
        boolean a;
        Context b;
        PushSA c;

        public b(boolean z, Context context, PushSA pushSA) {
            this.a = z;
            this.b = context;
            this.c = pushSA;
            this.f60h = PushSA.TAG;
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            try {
                if (this.a) {
                    this.c.sendLogRoutine(this.b);
                } else {
                    this.c.saveLogRoutine(this.b);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private PushSA() {
        this.cur_activity = null;
        this.cur_session_id = null;
        this.interval = 30L;
        this.latestResumeTime = 0L;
        this.latestPauseTime = 0L;
        this.firstResume = true;
        this.activitySwitch = false;
        this.stat_enable = true;
        this.tempTimelong = 0L;
        this.flow_cache = null;
        this.cur_session_file_lock = new Object();
    }

    private void clearCurrentLogFile(Context context) {
        j.d(CACHE_PATH);
    }

    private JSONObject createNewSession(Context context, long j2) {
        this.cur_session_id = generateSessionID(context, j2);
        l.a(context, (g<?>[]) new g[]{g.ad().a(Long.valueOf(this.latestResumeTime)), g.ag().a(this.cur_session_id)});
        JSONObject jSONObject = new JSONObject();
        try {
            wrapDate(jSONObject);
            cn.jiguang.d.a.a(context, jSONObject, REPORT_ACTIVE_LAUNCH);
            jSONObject.put(KEY_SESSION_ID, this.cur_session_id);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private String generateSessionID(Context context, long j2) {
        StringBuilder sb = new StringBuilder();
        String strE = cn.jiguang.d.a.e(context);
        if (!TextUtils.isEmpty(strE)) {
            sb.append(strE);
        }
        sb.append(j2);
        return u.d(sb.toString());
    }

    private JSONObject getFlowCache(Context context) {
        if (this.flow_cache == null) {
            this.flow_cache = j.a(CACHE_PATH);
        }
        return this.flow_cache;
    }

    public static PushSA getInstance() {
        return a.a;
    }

    private boolean invokeCheck(Context context, String str) {
        if (!this.stat_enable) {
            f.f(TAG, "stat function has been disabled");
            return false;
        }
        if (context == null) {
            f.f(TAG, "context is null");
            return false;
        }
        if (!(context instanceof Application)) {
            return true;
        }
        f.m(TAG, "Context should be an Activity on this method : " + str);
        return false;
    }

    private boolean isNewSession(Context context) {
        if (this.firstResume) {
            this.firstResume = false;
            f.c(TAG, "statistics start");
            long jLongValue = ((Long) l.a(context, g.af())).longValue();
            f.c(TAG, "lastPause:" + jLongValue + ",latestResumeTime:" + this.latestResumeTime + ",interval:" + (this.interval * 1000) + ",a:" + (this.latestResumeTime - jLongValue));
            if (jLongValue > 0 && this.latestResumeTime - jLongValue <= this.interval * 1000) {
                return false;
            }
        } else if (this.latestResumeTime - this.latestPauseTime <= this.interval * 1000) {
            return false;
        }
        return true;
    }

    private static boolean isTabActivity(Context context) {
        try {
            for (Class<?> superclass = context.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                if ("android.app.TabActivity".equals(superclass.getName())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private void saveCurrentLog(Context context, JSONObject jSONObject) {
        j.a(CACHE_PATH, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveLogRoutine(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.cur_session_file_lock) {
            l.a(context, (g<?>[]) new g[]{g.af().a(Long.valueOf(this.latestPauseTime)), g.ae().a(Long.valueOf(this.latestPauseTime))});
            if (cn.jiguang.ar.b.c(context)) {
                JSONObject flowCache = getFlowCache(context);
                if (flowCache == null) {
                    flowCache = new JSONObject();
                }
                try {
                    updateFlowInfo(flowCache, context);
                } catch (Exception unused) {
                }
                updateFlowCache(flowCache);
                saveCurrentLog(context, flowCache);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLogRoutine(Context context) {
        JSONObject flowCache;
        if (!isNewSession(context)) {
            this.cur_session_id = (String) l.b(context, g.ag());
            return;
        }
        f.f(TAG, "new statistics session");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectCreateNewSession = createNewSession(context, this.latestResumeTime);
        if (jSONObjectCreateNewSession != null) {
            jSONArray.put(jSONObjectCreateNewSession);
        }
        synchronized (this.cur_session_file_lock) {
            flowCache = getFlowCache(context);
            if (flowCache != null && flowCache.length() > 0) {
                try {
                    cn.jiguang.d.a.a(context, flowCache, REPORT_ACTIVE_TERMINATE);
                } catch (Exception unused) {
                }
                clearCurrentLogFile(context);
                this.flow_cache = null;
            }
        }
        if (flowCache != null && flowCache.length() > 0 && cn.jiguang.ar.b.c(context)) {
            jSONArray.put(flowCache);
        }
        cn.jiguang.d.a.a(context, jSONArray);
    }

    private void updateFlowCache(JSONObject jSONObject) {
        this.flow_cache = jSONObject;
    }

    private void updateFlowInfo(JSONObject jSONObject, Context context) throws JSONException {
        long j2;
        long jLongValue = ((Long) l.a(context, g.ad())).longValue();
        if (jLongValue <= 0) {
            long j3 = this.latestPauseTime - this.tempTimelong;
            j2 = j3 > 0 ? j3 / 1000 : 10L;
            l.a(context, (g<?>[]) new g[]{g.ad().a(Long.valueOf(this.tempTimelong))});
        } else {
            j2 = (this.latestPauseTime - jLongValue) / 1000;
        }
        jSONObject.put("duration", j2);
        jSONObject.put("itime", System.currentTimeMillis() / 1000);
        jSONObject.put(KEY_SESSION_ID, this.cur_session_id);
        wrapDate(jSONObject);
    }

    private void wrapDate(JSONObject jSONObject) throws JSONException {
        String strB = cn.jiguang.ar.f.b();
        String str = strB.split("_")[0];
        String str2 = strB.split("_")[1];
        jSONObject.put("date", str);
        jSONObject.put("time", str2);
    }

    public long getInterval() {
        return this.interval;
    }

    public boolean isStatEnable() {
        return this.stat_enable;
    }

    public void onFragmentPause(Context context, String str) {
        if (!this.activitySwitch) {
            f.c(TAG, "JCoreInterface.onPause() must be called after called JCoreInterface.onResume() in this Activity or Fragment");
            return;
        }
        this.activitySwitch = false;
        String str2 = this.cur_activity;
        if (str2 == null || !str2.equals(str)) {
            f.m(TAG, "page name didn't match the last one passed by onResume");
            return;
        }
        this.latestPauseTime = System.currentTimeMillis();
        final Context applicationContext = context.getApplicationContext();
        try {
            d.a("SCHEDULE_TASK", new cn.jiguang.aq.b("PushSA#onFragmentPause") { // from class: cn.jiguang.analytics.page.PushSA.2
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        PushSA.this.saveLogRoutine(applicationContext);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void onFragmentResume(Context context, String str) {
        if (this.activitySwitch) {
            f.c(TAG, "JCoreInterface.onResume() must be called after called JCoreInterface.onPause() in last Activity or Fragment");
            return;
        }
        this.activitySwitch = true;
        this.cur_activity = str;
        this.latestResumeTime = System.currentTimeMillis();
        final Context applicationContext = context.getApplicationContext();
        try {
            d.a("SCHEDULE_TASK", new cn.jiguang.aq.b("PushSA#onFragmentResume") { // from class: cn.jiguang.analytics.page.PushSA.1
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        PushSA.this.sendLogRoutine(applicationContext);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void onKillProcess(Context context) {
        try {
            if (this.cur_activity == null || !this.activitySwitch) {
                return;
            }
            this.latestPauseTime = System.currentTimeMillis();
            final Context applicationContext = context.getApplicationContext();
            d.a("SCHEDULE_TASK", new cn.jiguang.aq.b("PushSA#onKillProcess") { // from class: cn.jiguang.analytics.page.PushSA.3
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        PushSA.this.saveLogRoutine(applicationContext);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void onPause(Context context) {
        if (invokeCheck(context, "onPause")) {
            isOnPauseInvoke = true;
            if (isTabActivity(context)) {
                this.activitySwitch = true;
            }
            if (this.activitySwitch) {
                this.activitySwitch = false;
                String str = this.cur_activity;
                if (str == null || !str.equals(context.getClass().getName())) {
                    f.f(TAG, "the activity pass by onPause didn't match last one passed by onResume");
                    return;
                }
                this.latestPauseTime = System.currentTimeMillis();
                this.tempTimelong = this.latestResumeTime;
                try {
                    d.a("SCHEDULE_TASK", new b(false, context.getApplicationContext(), this));
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void onResume(Context context) {
        if (invokeCheck(context, "onResume")) {
            isOnResumeInvoke = true;
            if (isTabActivity(context)) {
                this.activitySwitch = false;
            }
            if (this.activitySwitch) {
                return;
            }
            this.activitySwitch = true;
            this.latestResumeTime = System.currentTimeMillis();
            this.cur_activity = context.getClass().getName();
            try {
                d.a("SCHEDULE_TASK", new b(true, context.getApplicationContext(), this));
            } catch (Throwable unused) {
            }
        }
    }

    public void setInterval(long j2) {
        this.interval = j2;
    }

    public void setStatEnable(boolean z) {
        this.stat_enable = z;
    }
}
