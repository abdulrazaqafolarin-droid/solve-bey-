package cn.jiguang.y;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e implements Cloneable {
    private static i[] d = new i[0];
    private static h[] e = new h[0];
    private d a;
    private List[] b;
    private int c;

    public e() {
        this(new d());
    }

    private int a(c cVar, int i2, a aVar, int i3) {
        int size = this.b[i2].size();
        int iA = cVar.a();
        int i4 = 0;
        i iVar = null;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i iVar2 = (i) this.b[i2].get(i6);
            if (i2 == 3) {
                i5++;
            } else {
                if (iVar != null && !a(iVar2, iVar)) {
                    iA = cVar.a();
                    i4 = i6;
                }
                iVar2.a(cVar, i2, aVar);
                if (cVar.a() > i3) {
                    cVar.a(iA);
                    return (size - i4) + i5;
                }
                iVar = iVar2;
            }
        }
        return i5;
    }

    public h[] b(int i2) {
        if (this.b[i2] == null) {
            return e;
        }
        LinkedList linkedList = new LinkedList();
        i[] iVarArrA = a(i2);
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < iVarArrA.length; i3++) {
            g gVarD = iVarArrA[i3].d();
            if (!hashSet.contains(gVarD)) {
                linkedList.add(new h(iVarArrA[i3]));
                hashSet.add(gVarD);
                break;
                break;
            }
            int size = linkedList.size() - 1;
            while (true) {
                if (size < 0) {
                    linkedList.add(new h(iVarArrA[i3]));
                    hashSet.add(gVarD);
                    break;
                }
                h hVar = (h) linkedList.get(size);
                if (hVar.c() == iVarArrA[i3].f() && hVar.d() == iVarArrA[i3].g() && hVar.b().equals(gVarD)) {
                    hVar.a(iVarArrA[i3]);
                    break;
                }
                size--;
            }
        }
        return (h[]) linkedList.toArray(new h[linkedList.size()]);
    }

    public byte[] c(int i2) {
        c cVar = new c();
        a(cVar, i2);
        this.c = cVar.a();
        return cVar.b();
    }

    public Object clone() {
        e eVar = new e();
        int i2 = 0;
        while (true) {
            List[] listArr = this.b;
            if (i2 >= listArr.length) {
                eVar.a = (d) this.a.clone();
                eVar.c = this.c;
                return eVar;
            }
            if (listArr[i2] != null) {
                eVar.b[i2] = new LinkedList(this.b[i2]);
            }
            i2++;
        }
    }

    public e(b bVar) throws IOException {
        this(new d(bVar));
        for (int i2 = 0; i2 < 4; i2++) {
            int iC = this.a.c(i2);
            if (iC > 0) {
                this.b[i2] = new ArrayList(iC);
            }
            for (int i3 = 0; i3 < iC; i3++) {
                this.b[i2].add(i.a(bVar, i2));
            }
        }
        this.c = bVar.a();
    }

    public static e a(i iVar) {
        e eVar = new e();
        eVar.a(iVar, 0);
        return eVar;
    }

    private e(d dVar) {
        this.b = new List[4];
        this.a = dVar;
    }

    public i a() {
        List list = this.b[0];
        if (list == null || list.size() == 0) {
            return null;
        }
        return (i) list.get(0);
    }

    public e(byte[] bArr) {
        this(new b(bArr));
    }

    public void a(i iVar, int i2) {
        List[] listArr = this.b;
        if (listArr[i2] == null) {
            listArr[i2] = new LinkedList();
        }
        this.a.b(i2);
        this.b[i2].add(iVar);
    }

    private boolean a(c cVar, int i2) {
        if (i2 < 12) {
            return false;
        }
        cVar.a();
        this.a.a(cVar);
        a aVar = new a();
        this.a.c();
        for (int i3 = 0; i3 < 4; i3++) {
            if (this.b[i3] != null) {
                a(cVar, i3, aVar, i2);
            }
        }
        return true;
    }

    private static boolean a(i iVar, i iVar2) {
        return iVar.f() == iVar2.f() && iVar.g() == iVar2.g() && iVar.d().equals(iVar2.d());
    }

    public i[] a(int i2) {
        List list = this.b[i2];
        return list == null ? d : (i[]) list.toArray(new i[list.size()]);
    }
}
