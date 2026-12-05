package cn.jiguang.x;

import android.content.Context;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private static final Comparator<d> a = new Comparator<d>() { // from class: cn.jiguang.x.e.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            if (dVar.equals(dVar2)) {
                return 0;
            }
            int i2 = dVar.b;
            int i3 = dVar2.b;
            if (i2 > i3) {
                return -1;
            }
            if (i2 < i3) {
                return 1;
            }
            int i4 = dVar.e;
            int i5 = dVar2.e;
            if (i4 > i5) {
                return -1;
            }
            if (i4 < i5) {
                return 1;
            }
            long j2 = dVar.d;
            if (j2 != 0) {
                long j3 = dVar2.d;
                if (j3 != 0) {
                    if (j2 < j3) {
                        return -1;
                    }
                    if (j2 > j3) {
                        return 1;
                    }
                }
            }
            long j4 = dVar.c;
            if (j4 != 0) {
                long j5 = dVar2.c;
                if (j5 != 0) {
                    if (j4 > j5 + 180000) {
                        return -1;
                    }
                    if (j4 < j5 - 180000) {
                        return 1;
                    }
                }
            }
            return 0;
        }
    };

    public static LinkedHashSet<g> a(Context context, LinkedHashSet<g> linkedHashSet, long j2) {
        if ((linkedHashSet != null ? linkedHashSet.size() : 0) == 0) {
            return new LinkedHashSet<>();
        }
        LinkedList linkedList = new LinkedList();
        boolean z = true;
        for (g gVar : linkedHashSet) {
            if (gVar.a()) {
                cn.jiguang.e.g<String> gVarF = cn.jiguang.e.g.f(gVar.toString());
                cn.jiguang.e.g<String> gVarG = cn.jiguang.e.g.g(gVar.toString());
                String str = (String) cn.jiguang.e.l.a(context, gVarG);
                if (TextUtils.isEmpty(str)) {
                    str = (String) cn.jiguang.e.l.a(context, gVarF);
                }
                d dVarA = d.a(str);
                if (dVarA == null) {
                    dVarA = new d(gVar);
                }
                if (z) {
                    dVarA.e = 1;
                    z = false;
                }
                if (j2 > 0) {
                    dVarA.c = j2;
                    cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{gVarG.a(dVarA.a())});
                }
                linkedList.add(dVarA);
            }
        }
        return a(context, (LinkedList<LinkedList<d>>) a(linkedList, a));
    }

    public static LinkedHashSet<g> a(Context context, LinkedList<LinkedList<d>> linkedList) {
        boolean zD = cn.jiguang.ar.b.d(context);
        LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<LinkedList<d>> it = linkedList.iterator();
        while (it.hasNext()) {
            Iterator<d> it2 = it.next().iterator();
            while (it2.hasNext()) {
                g gVar = it2.next().a;
                if (gVar.a.contains(":")) {
                    arrayList.add(gVar);
                } else {
                    arrayList2.add(gVar);
                }
            }
        }
        linkedHashSet.clear();
        if (zD) {
            linkedHashSet.addAll(arrayList);
            linkedHashSet.addAll(arrayList2);
        } else {
            linkedHashSet.addAll(arrayList2);
            linkedHashSet.addAll(arrayList);
        }
        return linkedHashSet;
    }

    private static <T> LinkedList<LinkedList<T>> a(Collection<T> collection, Comparator<T> comparator) {
        int size = collection != null ? collection.size() : 0;
        if (size == 0) {
            return new LinkedList<>();
        }
        LinkedList<LinkedList<T>> linkedList = new LinkedList<>();
        if (size == 1) {
            linkedList.add(new LinkedList<>(collection));
            return linkedList;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (T t : collection) {
            int i2 = 0;
            while (true) {
                if (i2 >= linkedList.size()) {
                    LinkedList<T> linkedList2 = new LinkedList<>();
                    linkedList2.add(t);
                    linkedList.add(linkedList2);
                    break;
                }
                LinkedList<T> linkedList3 = linkedList.get(i2);
                int iCompare = comparator.compare(t, linkedList3.get(0));
                if (iCompare == 0) {
                    linkedList3.add(secureRandom.nextInt(linkedList3.size() + 1), t);
                    break;
                }
                if (iCompare < 0) {
                    LinkedList<T> linkedList4 = new LinkedList<>();
                    linkedList4.add(t);
                    linkedList.add(i2, linkedList4);
                    break;
                }
                i2++;
            }
        }
        return linkedList;
    }

    public static void a(Context context, g gVar, int i2, long j2) {
        if (gVar != null) {
            cn.jiguang.e.g<String> gVarF = cn.jiguang.e.g.f(gVar.toString());
            cn.jiguang.e.g<String> gVarG = cn.jiguang.e.g.g(gVar.toString());
            String str = (String) cn.jiguang.e.l.a(context, gVarG);
            if (TextUtils.isEmpty(str)) {
                str = (String) cn.jiguang.e.l.a(context, gVarF);
            }
            d dVarA = d.a(str);
            if (dVarA == null) {
                dVarA = new d(gVar);
            }
            dVarA.d = j2;
            dVarA.b = i2;
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{gVarG.a(dVarA.a())});
        }
    }
}
