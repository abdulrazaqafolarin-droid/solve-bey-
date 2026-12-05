package cn.jpush.android.api;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class JPushMessage implements Serializable {
    private static final long serialVersionUID = 1;
    public int a = 0;
    public int b = 0;
    private String c;
    private Set<String> d;
    private Map<String, Object> e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f344k;

    public int getAction() {
        return this.b;
    }

    public String getAlias() {
        return this.c;
    }

    public String getCheckTag() {
        return this.f;
    }

    public int getErrorCode() {
        return this.f340g;
    }

    public String getMobileNumber() {
        return this.f344k;
    }

    public Map<String, Object> getPros() {
        return this.e;
    }

    public int getProtoType() {
        return this.a;
    }

    public int getSequence() {
        return this.f343j;
    }

    public boolean getTagCheckStateResult() {
        return this.f341h;
    }

    public Set<String> getTags() {
        return this.d;
    }

    public boolean isTagCheckOperator() {
        return this.f342i;
    }

    public void setAction(int i2) {
        this.b = i2;
    }

    public void setAlias(String str) {
        this.c = str;
    }

    public void setCheckTag(String str) {
        this.f = str;
    }

    public void setErrorCode(int i2) {
        this.f340g = i2;
    }

    public void setMobileNumber(String str) {
        this.f344k = str;
    }

    public void setPros(Map<String, Object> map) {
        this.e = map;
    }

    public void setProtoType(int i2) {
        this.a = i2;
    }

    public void setSequence(int i2) {
        this.f343j = i2;
    }

    public void setTagCheckOperator(boolean z) {
        this.f342i = z;
    }

    public void setTagCheckStateResult(boolean z) {
        this.f341h = z;
    }

    public void setTags(Set<String> set) {
        this.d = set;
    }

    public String toString() {
        return "JPushMessage{alias='" + this.c + "', tags=" + this.d + ", pros=" + this.e + ", checkTag='" + this.f + "', errorCode=" + this.f340g + ", tagCheckStateResult=" + this.f341h + ", isTagCheckOperator=" + this.f342i + ", sequence=" + this.f343j + ", mobileNumber=" + this.f344k + '}';
    }
}
