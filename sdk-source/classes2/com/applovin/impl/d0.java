package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d0 extends c0 {
    private final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.b f754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f756i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private StringBuffer f757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f758k;
    private final ExecutorService l;
    private final String m;
    private List n;
    private List o;

    public class a implements e0.a {
        final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                if (((Boolean) d0.this.a.a(x4.T0)).booleanValue()) {
                    synchronized (d0.this.f758k) {
                        StringUtils.replaceAll(d0.this.f757j, this.a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(d0.this.f757j, this.a, uri.toString());
                }
                d0.this.f754g.a(uri.toString(), this.a);
                return;
            }
            com.applovin.impl.sdk.o oVar = d0.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                d0 d0Var = d0.this;
                d0Var.c.a(d0Var.b, "Failed to cache JavaScript resource " + this.a);
            }
            if (d0.this.f756i != null) {
                d0.this.f756i.a(d0.this.f, true);
            }
        }
    }

    public class b implements e0.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        public b(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                if (((Boolean) d0.this.a.a(x4.T0)).booleanValue()) {
                    synchronized (d0.this.f758k) {
                        StringUtils.replaceAll(d0.this.f757j, this.a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(d0.this.f757j, this.a, uri.toString());
                }
                d0.this.f754g.a(uri.toString(), this.a);
                return;
            }
            if (!d0.this.f754g.Q().contains(this.b + this.c) || d0.this.f756i == null) {
                return;
            }
            d0.this.f756i.a(d0.this.f, true);
        }
    }

    public interface c {
        void a(String str, boolean z);
    }

    public d0(String str, com.applovin.impl.sdk.ad.b bVar, List list, ExecutorService executorService, String str2, com.applovin.impl.sdk.k kVar, c cVar) {
        super("AsyncTaskCacheHTMLResources", kVar);
        this.f = str;
        this.f754g = bVar;
        this.f755h = list;
        this.l = executorService;
        this.m = str2;
        this.f756i = cVar;
        this.f757j = new StringBuffer(str);
        this.f758k = new Object();
    }

    private Collection f() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.a.a(x4.D0)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }

    private void a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.l.submit((e0) it.next()));
        }
        this.o = arrayList;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                ((Future) it2.next()).get();
            } catch (Throwable unused) {
            }
        }
    }

    private HashSet d() {
        HashSet hashSet = new HashSet();
        List listH = this.f754g.H();
        Collection collectionF = f();
        for (String str : this.f755h) {
            int iIndexOf = 0;
            int i2 = 0;
            while (iIndexOf < this.f.length()) {
                if (this.e.get()) {
                    return null;
                }
                iIndexOf = this.f.indexOf(str, i2);
                if (iIndexOf == -1) {
                    break;
                }
                int length = this.f.length();
                int i3 = iIndexOf;
                while (!collectionF.contains(Character.valueOf(this.f.charAt(i3))) && i3 < length) {
                    i3++;
                }
                if (i3 <= iIndexOf || i3 == length) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.b(this.b, "Unable to cache resource; ad HTML is invalid.");
                    }
                    return null;
                }
                String strSubstring = this.f.substring(str.length() + iIndexOf, i3);
                String str2 = str + strSubstring;
                if (StringUtils.isValidString(strSubstring) && !listH.contains(str2)) {
                    hashSet.add(new e0(str2, this.f754g, Arrays.asList(str), true, this.m, this.a, new b(str2, str, strSubstring)));
                } else if (com.applovin.impl.sdk.o.a()) {
                    this.c.a(this.b, "Skip caching of optional or non-resource " + strSubstring);
                }
                i2 = i3;
            }
        }
        return hashSet;
    }

    private HashSet e() {
        HashSet hashSet = new HashSet();
        for (String str : StringUtils.getRegexMatches(StringUtils.match(this.f, (String) this.a.a(x4.h5)), 1)) {
            if (this.e.get()) {
                return null;
            }
            if (StringUtils.isValidString(str)) {
                hashSet.add(new e0(str, this.f754g, Collections.emptyList(), false, this.m, this.a, new a(str)));
            } else if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Skip caching of non-resource " + str);
            }
        }
        return hashSet;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws InterruptedException {
        HashSet hashSetE;
        if (this.e.get()) {
            return Boolean.FALSE;
        }
        if (TextUtils.isEmpty(this.f)) {
            a(this.f);
            return Boolean.FALSE;
        }
        if (!((Boolean) this.a.a(x4.E0)).booleanValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Resource caching is disabled, skipping cache...");
            }
            a(this.f);
            return Boolean.FALSE;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSetD = d();
        if (hashSetD != null) {
            hashSet.addAll(hashSetD);
        }
        if (((Boolean) this.a.a(x4.g5)).booleanValue() && (hashSetE = e()) != null) {
            hashSet.addAll(hashSetE);
        }
        this.n = new ArrayList(hashSet);
        if (this.e.get()) {
            return Boolean.FALSE;
        }
        List list = this.n;
        if (list == null || list.isEmpty()) {
            a(this.f);
            return Boolean.FALSE;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Executing " + this.n.size() + " caching operations...");
        }
        if (this.a.q0().e()) {
            a(this.n);
        } else {
            this.l.invokeAll(this.n);
        }
        if (((Boolean) this.a.a(x4.T0)).booleanValue()) {
            synchronized (this.f758k) {
                a(this.f757j.toString());
            }
        } else {
            a(this.f757j.toString());
        }
        return Boolean.TRUE;
    }

    public void c() {
        List list = this.n;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((e0) it.next()).a(true);
            }
        }
        List<Future> list2 = this.o;
        if (list2 != null) {
            for (Future future : list2) {
                if (!future.isDone()) {
                    future.cancel(true);
                }
            }
        }
    }

    private void a(String str) {
        c cVar;
        if (this.e.get() || (cVar = this.f756i) == null) {
            return;
        }
        cVar.a(str, false);
    }
}
