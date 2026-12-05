package com.tiktok.appevents.edp.proxy;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class ProxyOnTouchListener implements View.OnTouchListener {
    public ITouchListener a;
    public View.OnTouchListener b;

    public ProxyOnTouchListener(ITouchListener iTouchListener, View.OnTouchListener onTouchListener) {
        this.a = iTouchListener;
        this.b = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.b;
        boolean zOnTouch = onTouchListener != null ? onTouchListener.onTouch(view, motionEvent) : false;
        ITouchListener iTouchListener = this.a;
        if (iTouchListener != null) {
            iTouchListener.onTouch(view, motionEvent);
        }
        return zOnTouch;
    }
}
