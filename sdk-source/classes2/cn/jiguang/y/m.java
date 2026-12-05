package cn.jiguang.y;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class m extends i {
    private int e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f304h;

    @Override // cn.jiguang.y.i
    public void a(b bVar) {
        this.e = bVar.g();
        this.f = bVar.g();
        this.f303g = bVar.g();
        this.f304h = new g(bVar);
    }

    @Override // cn.jiguang.y.i
    public String b() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.e + " ");
        stringBuffer.append(this.f + " ");
        stringBuffer.append(this.f303g + " ");
        stringBuffer.append(this.f304h);
        return stringBuffer.toString();
    }

    public int j() {
        return this.f303g;
    }

    public g k() {
        return this.f304h;
    }

    @Override // cn.jiguang.y.i
    public void a(c cVar, a aVar, boolean z) {
        cVar.c(this.e);
        cVar.c(this.f);
        cVar.c(this.f303g);
        this.f304h.a(cVar, (a) null, z);
    }
}
