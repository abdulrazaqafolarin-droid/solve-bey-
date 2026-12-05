package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@UsedByReflection("PlatformActivityProxy")
@zzr
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final zzdk f649g = zzdi.a;

    @Nullable
    public ResultReceiver a;
    public boolean b;
    public boolean c;
    public int d;
    public long e;
    public boolean f;

    public final zzic a(int i2, @Nullable Intent intent) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return zzic.zzv;
            }
            return i2 == 5 ? zzic.zzbI : zzic.zza;
        }
        if (i2 == -1) {
            return zzic.zzbi;
        }
        if (i2 == 0) {
            return zzic.zzbj;
        }
        if (i2 != 3) {
            return i2 != 4 ? zzic.zzbm : zzic.zzbl;
        }
        return zzic.zzbk;
    }

    public final boolean b(int i2, @Nullable Intent intent) {
        return !a(i2, intent).equals(zzic.zza);
    }

    public final Intent c(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    public final Intent d(zzic zzicVar, long j2, boolean z) {
        Intent intentE = e();
        intentE.putExtra("RESPONSE_CODE", 6);
        intentE.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(6);
        builderNewBuilder.setDebugMessage("An internal error occurred.");
        BillingResult billingResultBuild = builderNewBuilder.build();
        int i2 = zzcj.zza;
        intentE.putExtra("FAILURE_LOGGING_PAYLOAD", zzcj.zzb(zzicVar, 2, billingResultBuild, null, zzij.zza).zzQ());
        intentE.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentE.putExtra("billingClientTransactionId", j2);
        intentE.putExtra("wasServiceAutoReconnected", this.f);
        return intentE;
    }

    public final Intent e() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a A[PHI: r10
  0x005a: PHI (r10v1 int) = (r10v0 int), (r10v15 int) binds: [B:20:0x0055, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x005a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0079, please report this as an issue */
    @Override // android.app.Activity
    @zzr
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        boolean z;
        int responseCode;
        int i4;
        String string;
        Intent intentE;
        boolean z2;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 100) {
            if (intent == null) {
                z = false;
            } else {
                z = true;
            }
            responseCode = com.google.android.gms.internal.play_billing.zzc.zzi(intent, "ProxyBillingActivity").getResponseCode();
            i4 = -1;
            if (i3 != -1) {
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Activity finished with resultCode " + i3 + " and billing's responseCode: " + responseCode);
                i4 = i3;
            } else if (responseCode != 0) {
                i3 = -1;
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Activity finished with resultCode " + i3 + " and billing's responseCode: " + responseCode);
                i4 = i3;
            }
            if (true != z) {
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Got null data with resultCode " + i4 + "!");
            } else if (intent.getExtras() == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Got null bundle!");
            }
            if (b(i4, intent)) {
                zzic zzicVarA = a(i4, intent);
                long j2 = this.e;
                if (intent == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                intentE = d(zzicVarA, j2, z2);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentE = c(string);
                    intentE.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentE = e();
                    intentE.putExtras(intent.getExtras());
                    intentE.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentE.putExtra("billingClientTransactionId", this.e);
                intentE.putExtra("wasServiceAutoReconnected", this.f);
            }
            if (i2 == 110) {
                intentE.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentE);
        } else if (i2 == 110) {
            if (intent == null) {
                z = false;
            } else {
                z = true;
            }
            responseCode = com.google.android.gms.internal.play_billing.zzc.zzi(intent, "ProxyBillingActivity").getResponseCode();
            i4 = -1;
            if (i3 != -1) {
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Activity finished with resultCode " + i3 + " and billing's responseCode: " + responseCode);
                i4 = i3;
            } else if (responseCode != 0) {
                i3 = -1;
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Activity finished with resultCode " + i3 + " and billing's responseCode: " + responseCode);
                i4 = i3;
            }
            if (true != z) {
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Got null data with resultCode " + i4 + "!");
            } else if (intent.getExtras() == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Got null bundle!");
            }
            if (b(i4, intent)) {
                zzic zzicVarA2 = a(i4, intent);
                long j3 = this.e;
                if (intent == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                intentE = d(zzicVarA2, j3, z2);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentE = c(string);
                    intentE.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentE = e();
                    intentE.putExtras(intent.getExtras());
                    intentE.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentE.putExtra("billingClientTransactionId", this.e);
                intentE.putExtra("wasServiceAutoReconnected", this.f);
            }
            if (i2 == 110) {
                intentE.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentE);
        } else if (i2 == 101) {
            int iZza = com.google.android.gms.internal.play_billing.zzc.zza(intent, "ProxyBillingActivity");
            ResultReceiver resultReceiver = this.a;
            if (resultReceiver != null) {
                resultReceiver.send(iZza, intent == null ? null : intent.getExtras());
            }
        } else {
            com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i2 + "; skipping...");
        }
        this.b = false;
        finish();
    }

    @Override // android.app.Activity
    @zzr
    public void onCreate(@Nullable Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingActivity", "Launching Play Store billing flow");
        this.d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.c = true;
                this.d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.d = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.b = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.d, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e);
            ResultReceiver resultReceiver = this.a;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentD = d(zzic.zzbG, this.e, false);
                if (this.c) {
                    intentD.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentD);
            }
            this.b = false;
            finish();
        }
    }

    @Override // android.app.Activity
    @zzr
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.b) {
            Intent intentE = e();
            intentE.putExtra("RESPONSE_CODE", 1);
            intentE.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.c) {
                intentE.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i2 = this.d;
            if (i2 == 110 || i2 == 100) {
                intentE.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentE.putExtra("billingClientTransactionId", this.e);
            }
            sendBroadcast(intentE);
        }
    }

    @Override // android.app.Activity
    @zzr
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.c);
        bundle.putInt("activity_code", this.d);
        bundle.putLong("billingClientTransactionId", this.e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f);
    }
}
