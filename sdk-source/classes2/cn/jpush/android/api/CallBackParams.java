package cn.jpush.android.api;

import cn.jpush.android.helper.f;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class CallBackParams implements Serializable {
    public int action;
    public String alias;
    public Map<String, Object> pros;
    public int protoType;
    private long sendTime;
    public int sequence;
    public TagAliasCallback tagAliasCallBack;
    public Set<String> tags;

    public CallBackParams(int i2, long j2, int i3, int i4) {
        this.sequence = i2;
        this.sendTime = j2;
        this.protoType = i3;
        this.action = i4;
    }

    public boolean isTimeOut(long j2) {
        return this.protoType == 0 && System.currentTimeMillis() - this.sendTime > j2 + 10000;
    }

    public String toString() {
        return "CallBackParams{sendTime=" + this.sendTime + ", alias='" + this.alias + "', pros='" + this.pros + "', tags=" + this.tags + ", tagAliasCallBack=" + this.tagAliasCallBack + ", sequence=" + this.sequence + ", protoType=" + this.protoType + ", action=" + this.action + '}';
    }

    public CallBackParams(int i2, String str, long j2, int i3, int i4) {
        this.sequence = i2;
        this.alias = str;
        this.sendTime = j2;
        this.protoType = i3;
        this.action = i4;
    }

    public CallBackParams(int i2, Map<String, Object> map, long j2, int i3, int i4) {
        this.sequence = i2;
        this.pros = map;
        this.sendTime = j2;
        this.protoType = i3;
        this.action = i4;
    }

    public CallBackParams(int i2, Set<String> set, long j2, int i3, int i4) {
        this.sequence = i2;
        this.tags = set;
        this.sendTime = j2;
        this.protoType = i3;
        this.action = i4;
    }

    public CallBackParams(String str, Set<String> set, TagAliasCallback tagAliasCallback, long j2, int i2, int i3) {
        this.alias = str;
        this.tags = set;
        this.tagAliasCallBack = tagAliasCallback;
        this.sendTime = j2;
        this.protoType = i2;
        this.action = i3;
        this.sequence = (int) f.a();
    }
}
