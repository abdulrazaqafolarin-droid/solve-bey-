package com.stephentuso.welcome;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class WelcomeItemList extends ArrayList<OnWelcomeScreenPageChangeListener> implements OnWelcomeScreenPageChangeListener {
    public WelcomeItemList(OnWelcomeScreenPageChangeListener... onWelcomeScreenPageChangeListenerArr) {
        super(Arrays.asList(onWelcomeScreenPageChangeListenerArr));
    }

    public void a(OnWelcomeScreenPageChangeListener... onWelcomeScreenPageChangeListenerArr) {
        super.addAll(Arrays.asList(onWelcomeScreenPageChangeListenerArr));
    }

    public void onPageScrollStateChanged(int i) {
        Iterator<OnWelcomeScreenPageChangeListener> it = iterator();
        while (it.hasNext()) {
            it.next().onPageScrollStateChanged(i);
        }
    }

    public void onPageScrolled(int i, float f, int i2) {
        Iterator<OnWelcomeScreenPageChangeListener> it = iterator();
        while (it.hasNext()) {
            it.next().onPageScrolled(i, f, i2);
        }
    }

    public void onPageSelected(int i) {
        Iterator<OnWelcomeScreenPageChangeListener> it = iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(i);
        }
    }

    @Override // com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        Iterator<OnWelcomeScreenPageChangeListener> it = iterator();
        while (it.hasNext()) {
            it.next().setup(welcomeConfiguration);
        }
    }
}
