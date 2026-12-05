package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.play_billing.zzes;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@VisibleForTesting
final class zzu extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ zzv c;

    public zzu(zzv zzvVar, boolean z) {
        Objects.requireNonNull(zzvVar);
        this.c = zzvVar;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        try {
            if (this.a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(Context context) {
        if (!this.a) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.a = false;
        }
    }

    public final void d(Bundle bundle, BillingResult billingResult, int i2, zzij zzijVar, long j2, boolean z) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.c.e.h(zzhv.zzc(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzes.zza()), j2, z);
            } else {
                this.c.e.h(zzcj.zzb(zzic.zzw, i2, billingResult, null, zzijVar), j2, z);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b;
        zzij zzijVar;
        BillingResult billingResultZzi;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0) {
            zzijVar = zzij.zzb;
        } else if (b != 1) {
            zzijVar = b != 2 ? zzij.zza : zzij.zzd;
        } else {
            zzijVar = zzij.zzc;
        }
        zzij zzijVar2 = zzijVar;
        zzij zzijVar3 = zzij.zzc;
        int i2 = (zzijVar2.equals(zzijVar3) || zzijVar2.equals(zzij.zzd)) ? 2 : zzijVar2.equals(zzij.zzb) ? 32 : 1;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Bundle is null.");
            zzv zzvVar = this.c;
            zzck zzckVar = zzvVar.e;
            zzic zzicVar = zzic.zzk;
            BillingResult billingResult = zzcm.f653h;
            zzckVar.d(zzcj.zzb(zzicVar, i2, billingResult, null, zzijVar2));
            if (zzvVar.b != null) {
                zzvVar.b.onPurchasesUpdated(billingResult, null);
                return;
            }
            return;
        }
        if (i2 == 2) {
            int i3 = com.google.android.gms.internal.play_billing.zzc.zza;
            BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
            builderNewBuilder.setResponseCode(com.google.android.gms.internal.play_billing.zzc.zzb(intent.getExtras(), "BillingBroadcastManager"));
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                    }
                    builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
                    builderNewBuilder.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzk(intent.getExtras(), "BillingBroadcastManager"));
                    billingResultZzi = builderNewBuilder.build();
                }
            }
            iIntValue = 0;
            builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
            builderNewBuilder.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzk(intent.getExtras(), "BillingBroadcastManager"));
            billingResultZzi = builderNewBuilder.build();
        } else {
            billingResultZzi = com.google.android.gms.internal.play_billing.zzc.zzi(intent, "BillingBroadcastManager");
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (zzijVar2.equals(zzij.zzb) || zzijVar2.equals(zzijVar3)) {
            List<Purchase> listZzm = com.google.android.gms.internal.play_billing.zzc.zzm(extras);
            if (billingResultZzi.getResponseCode() == 0) {
                this.c.e.e(zzcj.zzc(i2, zzijVar2), j2, z);
            } else {
                d(extras, billingResultZzi, i2, zzijVar2, j2, z);
            }
            this.c.b.onPurchasesUpdated(billingResultZzi, listZzm);
            return;
        }
        if (zzijVar2.equals(zzij.zzd)) {
            if (billingResultZzi.getResponseCode() != 0) {
                d(extras, billingResultZzi, i2, zzijVar2, j2, z);
                this.c.b.onPurchasesUpdated(billingResultZzi, com.google.android.gms.internal.play_billing.zzbs.zzk());
                return;
            }
            zzv zzvVar2 = this.c;
            if (zzvVar2.c == null && zzvVar2.d == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                zzv zzvVar3 = this.c;
                zzck zzckVar2 = zzvVar3.e;
                zzic zzicVar2 = zzic.zzay;
                BillingResult billingResult2 = zzcm.f653h;
                zzckVar2.h(zzcj.zzb(zzicVar2, i2, billingResult2, null, zzijVar2), j2, z);
                zzvVar3.b.onPurchasesUpdated(billingResult2, com.google.android.gms.internal.play_billing.zzbs.zzk());
                return;
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                zzck zzckVar3 = zzvVar2.e;
                zzic zzicVar3 = zzic.zzp;
                BillingResult billingResult3 = zzcm.f653h;
                zzckVar3.h(zzcj.zzb(zzicVar3, i2, billingResult3, null, zzijVar2), j2, z);
                zzvVar2.b.onPurchasesUpdated(billingResult3, com.google.android.gms.internal.play_billing.zzbs.zzk());
                return;
            }
            try {
                if (zzvVar2.d != null) {
                    zzvVar2.d.userSelectedAlternativeBilling(new UserChoiceDetails(string));
                } else {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(string).optJSONArray("products");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                            if (jSONObjectOptJSONObject != null) {
                                arrayList.add(new zzc(jSONObjectOptJSONObject, null));
                            }
                        }
                    }
                    zzvVar2.c.zza();
                }
                this.c.e.e(zzcj.zzc(i2, zzijVar2), j2, z);
            } catch (JSONException unused) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", String.format("Error when parsing invalid user choice data: [%s]", string));
                zzv zzvVar4 = this.c;
                zzck zzckVar4 = zzvVar4.e;
                zzic zzicVar4 = zzic.zzq;
                BillingResult billingResult4 = zzcm.f653h;
                zzckVar4.h(zzcj.zzb(zzicVar4, i2, billingResult4, null, zzijVar2), j2, z);
                zzvVar4.b.onPurchasesUpdated(billingResult4, com.google.android.gms.internal.play_billing.zzbs.zzk());
            }
        }
    }
}
