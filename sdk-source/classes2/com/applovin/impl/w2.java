package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class w2 {
    private final m4 a = new m4();
    private final TreeSet b = new TreeSet();
    private final Map c = new HashMap();
    private int d;
    private int e;

    public w2(MaxAdPlacerSettings maxAdPlacerSettings) {
        a(maxAdPlacerSettings);
    }

    private void a(MaxAdPlacerSettings maxAdPlacerSettings) {
        if (!maxAdPlacerSettings.hasValidPositioning()) {
            com.applovin.impl.sdk.o.h("MaxAdPlacerData", "No positioning info was provided with ad placer settings. You must set at least (1) one or more fixed positions or (2) a repeating interval greater than or equal to 2 for the ad placer to determine where to position ads.");
            return;
        }
        this.a.addAll(maxAdPlacerSettings.getFixedPositions());
        if (!maxAdPlacerSettings.isRepeatingEnabled()) {
            return;
        }
        int repeatingInterval = maxAdPlacerSettings.getRepeatingInterval();
        if (this.a.isEmpty()) {
            this.a.add(Integer.valueOf(repeatingInterval - 1));
        }
        int iIntValue = ((Integer) this.a.a()).intValue();
        while (true) {
            iIntValue += repeatingInterval;
            if (this.a.size() >= maxAdPlacerSettings.getMaxAdCount()) {
                return;
            } else {
                this.a.add(Integer.valueOf(iIntValue));
            }
        }
    }

    public Collection b() {
        return new TreeSet((SortedSet) this.b);
    }

    public int c() {
        int i2 = this.d;
        if (i2 != -1 && this.e != -1) {
            while (i2 <= this.e) {
                if (g(i2) && !h(i2)) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }

    public int d(int i2) {
        if (g(i2)) {
            return -1;
        }
        return i2 - a(i2, true);
    }

    public Collection e(int i2) {
        return new TreeSet((SortedSet) this.b.tailSet(Integer.valueOf(i2), false));
    }

    public void f(int i2) {
        int iB = this.a.b(Integer.valueOf(i2));
        for (int size = this.a.size() - 1; size >= iB; size--) {
            Integer num = (Integer) this.a.a(size);
            int iIntValue = num.intValue() + 1;
            a(num.intValue(), iIntValue);
            this.a.a(size, Integer.valueOf(iIntValue));
        }
    }

    public boolean g(int i2) {
        return this.a.contains(Integer.valueOf(i2));
    }

    public boolean h(int i2) {
        return this.b.contains(Integer.valueOf(i2));
    }

    public void i(int i2) {
        int iB = this.a.b(Integer.valueOf(i2));
        if (g(i2)) {
            this.c.remove(Integer.valueOf(i2));
            this.b.remove(Integer.valueOf(i2));
            this.a.b(iB);
        }
        while (iB < this.a.size()) {
            Integer num = (Integer) this.a.a(iB);
            int iIntValue = num.intValue() - 1;
            a(num.intValue(), iIntValue);
            this.a.a(iB, Integer.valueOf(iIntValue));
            iB++;
        }
    }

    public int b(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return i2 + a(i2 - 1, false);
    }

    public void b(int i2, int i3) {
        i(i2);
        f(i3);
    }

    public void c(int i2, int i3) {
        this.d = i2;
        this.e = i3;
    }

    public int c(int i2) {
        return i2 + a(i2, false);
    }

    public MaxAd a(int i2) {
        return (MaxAd) this.c.get(Integer.valueOf(i2));
    }

    public void a(MaxAd maxAd, int i2) {
        this.c.put(Integer.valueOf(i2), maxAd);
        this.b.add(Integer.valueOf(i2));
    }

    public void a() {
        this.c.clear();
        this.b.clear();
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            this.c.remove(num);
            this.b.remove(num);
        }
    }

    private void a(int i2, int i3) {
        if (this.c.containsKey(Integer.valueOf(i2))) {
            this.c.put(Integer.valueOf(i3), (MaxAd) this.c.get(Integer.valueOf(i2)));
            this.b.add(Integer.valueOf(i3));
            this.c.remove(Integer.valueOf(i2));
            this.b.remove(Integer.valueOf(i2));
        }
    }

    private int a(int i2, boolean z) {
        int iC = this.a.c(Integer.valueOf(i2));
        if (!z) {
            int i3 = i2 + iC;
            while (iC < this.a.size() && i3 >= ((Integer) this.a.a(iC)).intValue()) {
                i3++;
                iC++;
            }
        }
        return iC;
    }
}
