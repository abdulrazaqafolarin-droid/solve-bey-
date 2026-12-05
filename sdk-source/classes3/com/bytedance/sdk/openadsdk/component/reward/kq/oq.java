package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static void kq(kq kqVar, Intent intent, Bundle bundle) {
        kq(intent, kqVar);
        kq(bundle, kqVar);
    }

    public static uml kq(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        uml umlVarUbx = null;
        if (!com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            com.bytedance.sdk.openadsdk.core.model.kq kqVarOq = rs.kq().oq(rs.kq(intent));
            umlVarUbx = kqVarOq != null ? kqVarOq.ubx() : null;
            if (oqVar != null) {
                oqVar.kq(bundle);
            }
            rs.kq().csi();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    umlVarUbx = com.bytedance.sdk.openadsdk.core.model.kq.oq(new JSONObject(stringExtra)).ubx();
                }
            } catch (Exception e) {
                fax.kq("TTAD.RFDM", "", e);
            }
        }
        if (bundle != null) {
            try {
                umlVarUbx = rs.kq().kq(bundle.getInt("meta_index", -1));
                Objects.toString(umlVarUbx);
            } catch (Throwable th) {
                fax.kq("TTAD.RFDM", "", th);
            }
        }
        if (umlVarUbx != null) {
            umlVarUbx.kq(umlVarUbx.uaj(), 7);
        }
        return umlVarUbx;
    }

    public static void kq(Intent intent, kq kqVar) {
        if (intent == null) {
            return;
        }
        kqVar.mq.bob(intent.getBooleanExtra("video_is_cached", false));
        kqVar.wbn = intent.getStringExtra("multi_process_listener_key");
        kqVar.xp = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void kq(Bundle bundle, kq kqVar) {
        if (bundle == null) {
            return;
        }
        kqVar.wbn = bundle.getString("multi_process_listener_key");
        kqVar.mq.bob(bundle.getBoolean("video_is_cached", false));
        kqVar.syw = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            kqVar.mq.oq(bundle.getLong("video_current", 0L));
        }
        kqVar.kq(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void kq(kq kqVar, Bundle bundle, int i) {
        if (bundle == null) {
            return;
        }
        try {
            bundle.putInt("meta_index", i);
            bundle.putString("multi_process_listener_key", kqVar.wbn);
            bundle.putBoolean("video_is_cached", kqVar.mq.zfx());
            bundle.putLong("video_current", kqVar.mq.vvw());
            bundle.putBoolean("is_mute", kqVar.syw);
            bundle.putBoolean("has_show_skip_btn", kqVar.ea);
        } catch (Throwable th) {
            fax.kq("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    public static void kq(uml umlVar, Intent intent, Bundle bundle, int i) {
        if (bundle == null || umlVar == null) {
            return;
        }
        try {
            bundle.putInt("meta_index", i);
            if (intent != null) {
                bundle.putString("multi_process_listener_key", intent.getStringExtra("multi_process_listener_key"));
                bundle.putBoolean("video_is_cached", intent.getBooleanExtra("video_is_cached", false));
            }
        } catch (Throwable th) {
            fax.kq("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    public static void kq(Intent intent, Activity activity, boolean z2, com.bytedance.sdk.openadsdk.core.model.kq kqVar, String str) {
        int rotation;
        JSONObject jSONObjectWki;
        if (activity == null) {
            intent.addFlags(268435456);
        } else {
            try {
                rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            } catch (Exception e) {
                fax.kq("TTAD.RFDM", "", e);
                rotation = 0;
            }
            intent.putExtra("orientation_angle", rotation);
            intent.putExtra("video_is_cached", z2);
            if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                jSONObjectWki = kqVar.wki();
                if (jSONObjectWki == null) {
                    return;
                }
                intent.putExtra(TTAdConstant.MULTI_PROCESS_AD_INFO, jSONObjectWki.toString());
                intent.putExtra("multi_process_listener_key", str);
                return;
            }
            rs.kq().csi();
            intent.putExtra("meta_index", rs.kq().kq(kqVar));
            intent.putExtra("single_process_listener_key", str);
        }
        rotation = 0;
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("video_is_cached", z2);
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            jSONObjectWki = kqVar.wki();
            if (jSONObjectWki == null) {
                return;
            }
            intent.putExtra(TTAdConstant.MULTI_PROCESS_AD_INFO, jSONObjectWki.toString());
            intent.putExtra("multi_process_listener_key", str);
            return;
        }
        rs.kq().csi();
        intent.putExtra("meta_index", rs.kq().kq(kqVar));
        intent.putExtra("single_process_listener_key", str);
    }
}
