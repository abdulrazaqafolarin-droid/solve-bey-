package cn.jiguang.api;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface JAction {
    long dispatchMessage(Context context, long j2, int i2, Object obj, ByteBuffer byteBuffer);

    void dispatchTimeOutMessage(Context context, long j2, long j3, int i2);

    IBinder getBinderByType(String str);

    String getSdkVersion();

    void handleMessage(Context context, long j2, Object obj);

    boolean isSupportedCMD(int i2);

    void onActionRun(Context context, long j2, Bundle bundle, Object obj);

    void onEvent(Context context, long j2, int i2);
}
