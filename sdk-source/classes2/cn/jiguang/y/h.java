package cn.jiguang.y;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h implements Serializable {
    private List a;
    private short b;
    private short c;

    public h() {
        this.a = new ArrayList(1);
        this.b = (short) 0;
        this.c = (short) 0;
    }

    private String a(Iterator it) {
        StringBuffer stringBuffer = new StringBuffer();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            stringBuffer.append("[");
            stringBuffer.append(iVar.c());
            stringBuffer.append("]");
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    public g b() {
        return f().d();
    }

    public int c() {
        return f().f();
    }

    public int d() {
        return f().g();
    }

    public synchronized long e() {
        return f().h();
    }

    public synchronized i f() {
        if (this.a.size() == 0) {
            throw new IllegalStateException("rrset is empty");
        }
        return (i) this.a.get(0);
    }

    public String toString() {
        if (this.a.size() == 0) {
            return "{empty}";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{ ");
        stringBuffer.append(b() + " ");
        stringBuffer.append(e() + " ");
        stringBuffer.append(a(a(true, false)));
        if (this.b > 0) {
            stringBuffer.append(" sigs: ");
            stringBuffer.append(a(a(false, false)));
        }
        stringBuffer.append(" }");
        return stringBuffer.toString();
    }

    public h(i iVar) {
        this();
        b(iVar);
    }

    private void b(i iVar) {
        if (this.b == 0) {
            this.a.add(iVar);
        } else {
            List list = this.a;
            list.add(list.size() - this.b, iVar);
        }
    }

    public synchronized Iterator a() {
        return a(true, true);
    }

    private synchronized Iterator a(boolean z, boolean z2) {
        int i2;
        List listSubList;
        try {
            int size = this.a.size();
            int i3 = z ? size - this.b : this.b;
            if (i3 == 0) {
                return Collections.EMPTY_LIST.iterator();
            }
            if (!z) {
                i2 = size - this.b;
            } else if (z2) {
                if (this.c >= i3) {
                    this.c = (short) 0;
                }
                i2 = this.c;
                this.c = (short) (i2 + 1);
            } else {
                i2 = 0;
            }
            ArrayList arrayList = new ArrayList(i3);
            if (z) {
                arrayList.addAll(this.a.subList(i2, i3));
                if (i2 != 0) {
                    listSubList = this.a.subList(0, i2);
                }
                return arrayList.iterator();
            }
            listSubList = this.a.subList(i2, size);
            arrayList.addAll(listSubList);
            return arrayList.iterator();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(i iVar) {
        if (this.a.size() == 0) {
            b(iVar);
            return;
        }
        i iVarF = f();
        if (!iVar.a(iVarF)) {
            throw new IllegalArgumentException("record does not match rrset");
        }
        if (iVar.h() != iVarF.h()) {
            if (iVar.h() > iVarF.h()) {
                iVar = iVar.i();
                iVar.a(iVarF.h());
            } else {
                for (int i2 = 0; i2 < this.a.size(); i2++) {
                    i iVarI = ((i) this.a.get(i2)).i();
                    iVarI.a(iVar.h());
                    this.a.set(i2, iVarI);
                }
            }
        }
        if (!this.a.contains(iVar)) {
            b(iVar);
        }
    }
}
