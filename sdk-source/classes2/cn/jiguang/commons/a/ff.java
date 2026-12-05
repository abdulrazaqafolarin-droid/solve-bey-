package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ff extends a {
    private ff() {
    }

    public static ff b() {
        return fh.a;
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JBluetooth";
    }

    public /* synthetic */ ff(byte b) {
        this();
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        try {
            be beVarA = be.a();
            if (au.a().a(2400, z)) {
                gu.a().a(new fg(this, beVarA), z);
            }
        } catch (Throwable th) {
            di.d("JBluetooth", "ble err:" + th.getMessage());
        }
    }
}
