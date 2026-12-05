package com.flyjingfish.openimagelib.photoview;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.internal.ServerProtocol;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ScreenOrientationEvent {
    public OnOrientationListener a;
    public DisplayManager b;
    public DisplayManager.DisplayListener c = new DisplayManager.DisplayListener() { // from class: com.flyjingfish.openimagelib.photoview.ScreenOrientationEvent.1
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
            Log.i("mDisplayListener", "Display #" + i + " added.");
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            Log.i("mDisplayListener", "Display #" + i + " changed.");
            if (ScreenOrientationEvent.this.a != null) {
                ScreenOrientationEvent.this.a.onOrientationChanged();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
            Log.i("mDisplayListener", "Display #" + i + " removed.");
        }
    };

    public interface OnOrientationListener {
        void onOrientationChanged();
    }

    public ScreenOrientationEvent(Context context) {
        this.b = (DisplayManager) context.getSystemService(ServerProtocol.DIALOG_PARAM_DISPLAY);
    }

    public void registerDisplayListener(OnOrientationListener onOrientationListener) {
        this.b.registerDisplayListener(this.c, new Handler(Looper.getMainLooper()));
        this.a = onOrientationListener;
    }

    public void unRegisterDisplayListener() {
        this.b.unregisterDisplayListener(this.c);
        this.a = null;
    }
}
