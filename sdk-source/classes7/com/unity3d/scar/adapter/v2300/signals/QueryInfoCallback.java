package com.unity3d.scar.adapter.v2300.signals;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.unity3d.scar.adapter.common.signals.ISignalCallbackListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class QueryInfoCallback extends QueryInfoGenerationCallback {
    public String a;
    public ISignalCallbackListener b;

    public QueryInfoCallback(String str, ISignalCallbackListener iSignalCallbackListener) {
        this.a = str;
        this.b = iSignalCallbackListener;
    }

    public void onFailure(String str) {
        this.b.onFailure(str);
    }

    public void onSuccess(QueryInfo queryInfo) {
        this.b.onSuccess(this.a, queryInfo.getQuery(), queryInfo);
    }
}
