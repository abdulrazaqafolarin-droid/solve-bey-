package cn.jpush.android.api;

import android.annotation.TargetApi;
import android.app.ActivityOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.JNotifyActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MultiActionsNotificationBuilder extends DefaultPushNotificationBuilder {
    private static final String INTENT_NOTIFICATION_CLICK_ACTION_PROXY = "cn.jpush.android.intent.NOTIFICATION_CLICK_ACTION_PROXY";
    private static final String NOTI_ACT_EXTRA_STR = "notification_action_extra_string";
    private static final String NOTI_ACT_RES_ID = "notification_action_res_id";
    private static final String NOTI_ACT_TEXT = "notification_action_text";
    private static final String TAG = "MultiActionsNotificationBuilder";
    private JSONArray actionJSONArray = new JSONArray();
    protected Context mContext;

    public MultiActionsNotificationBuilder(Context context) {
        this.mContext = context;
    }

    public static PushNotificationBuilder parseFromPreference(Context context, String str) {
        MultiActionsNotificationBuilder multiActionsNotificationBuilder = new MultiActionsNotificationBuilder(context);
        try {
            multiActionsNotificationBuilder.actionJSONArray = new JSONArray(str);
        } catch (JSONException e) {
            Logger.ww(TAG, "Parse builder from preference failed!" + e);
        }
        return multiActionsNotificationBuilder;
    }

    public void addJPushAction(int i2, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NOTI_ACT_RES_ID, i2);
            jSONObject.put(NOTI_ACT_TEXT, str);
            jSONObject.put(NOTI_ACT_EXTRA_STR, str2);
            this.actionJSONArray.put(jSONObject);
            Logger.i(TAG, this.actionJSONArray.toString());
        } catch (JSONException e) {
            Logger.ww(TAG, "Construct action failed!" + e);
        }
    }

    @Override // cn.jpush.android.api.DefaultPushNotificationBuilder
    @TargetApi(11)
    public Notification getNotification(Notification.Builder builder) {
        ActivityOptions activityOptionsMakeBasic;
        for (int i2 = 0; i2 < this.actionJSONArray.length(); i2++) {
            try {
                JSONObject jSONObject = this.actionJSONArray.getJSONObject(i2);
                Bundle bundle = null;
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        activityOptionsMakeBasic = ActivityOptions.makeBasic();
                        try {
                            int i3 = ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_ALLOWED").getInt(null);
                            ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_DENIED").getInt(null);
                            ActivityOptions.class.getMethod("setPendingIntentCreatorBackgroundActivityStartMode", Integer.TYPE).invoke(activityOptionsMakeBasic, Integer.valueOf(i3));
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        activityOptionsMakeBasic = null;
                    }
                } else {
                    activityOptionsMakeBasic = null;
                }
                Intent intent = new Intent("cn.jpush.android.intent.NOTIFICATION_CLICK_ACTION_PROXY");
                intent.putExtra(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA, jSONObject.getString(NOTI_ACT_EXTRA_STR));
                intent.setClass(this.mContext, JNotifyActivity.class);
                intent.setFlags(8388608);
                intent.putExtra("isNotification", true);
                intent.putExtra("multi_notification_msg", this.notificationMessage);
                Context context = this.mContext;
                if (activityOptionsMakeBasic != null) {
                    bundle = activityOptionsMakeBasic.toBundle();
                }
                PendingIntent activity = PendingIntent.getActivity(context, i2, intent, 201326592, bundle);
                Logger.i(TAG, "Add notification action: res - " + jSONObject.getInt(NOTI_ACT_RES_ID) + ", string - " + jSONObject.getString(NOTI_ACT_TEXT) + ", extra - " + jSONObject.getString(NOTI_ACT_EXTRA_STR));
                builder.addAction(jSONObject.getInt(NOTI_ACT_RES_ID), jSONObject.getString(NOTI_ACT_TEXT), activity).setAutoCancel(true);
            } catch (JSONException e) {
                Logger.ww(TAG, "Parse Action from preference preference failed!" + e);
            }
        }
        return builder.build();
    }

    @Override // cn.jpush.android.api.DefaultPushNotificationBuilder
    public String toString() {
        return this.actionJSONArray.toString();
    }
}
