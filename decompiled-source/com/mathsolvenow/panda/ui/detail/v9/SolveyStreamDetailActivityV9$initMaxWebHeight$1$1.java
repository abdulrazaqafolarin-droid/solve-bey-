package com.mathsolvenow.panda.ui.detail.v9;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2Kt;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"com/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$initMaxWebHeight$1$1", "Landroid/opengl/GLSurfaceView$Renderer;", "onSurfaceCreated", "", "p0", "Ljavax/microedition/khronos/opengles/GL10;", "p1", "Ljavax/microedition/khronos/egl/EGLConfig;", "onSurfaceChanged", "", "p2", "onDrawFrame", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SolveyStreamDetailActivityV9$initMaxWebHeight$1$1 implements GLSurfaceView.Renderer {
    public final /* synthetic */ SolveyStreamDetailActivityV9 a;
    public final /* synthetic */ int b;

    public SolveyStreamDetailActivityV9$initMaxWebHeight$1$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, int i) {
        this.a = solveyStreamDetailActivityV9;
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(Ref.IntRef intRef, int i, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        if (intRef.element <= 0) {
            intRef.element = i;
        }
        Preferences.INSTANCE.getGlobal().putInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, intRef.element);
        LogUtils.INSTANCE.debugInfo(TeXView.TAG, "maxHeight:" + intRef.element);
        GLSurfaceView gLSurfaceView = solveyStreamDetailActivityV9.glSurfaceView;
        if (gLSurfaceView != null) {
            ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solveRootView.removeView(gLSurfaceView);
            gLSurfaceView.onPause();
            gLSurfaceView.destroyDrawingCache();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(int i, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        Preferences.INSTANCE.getGlobal().putInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, i);
        ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).solveRootView.removeView(solveyStreamDetailActivityV9.glSurfaceView);
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [android.app.Activity, com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Activity, com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9] */
    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 p2, EGLConfig p3) {
        try {
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(3379, iArr, 0);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = iArr[0];
            final ?? r3 = this.a;
            final int i = this.b;
            r3.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.c4
                @Override // java.lang.Runnable
                public final void run() {
                    SolveyStreamDetailActivityV9$initMaxWebHeight$1$1.c(intRef, i, r3);
                }
            });
        } catch (Exception e) {
            final ?? r4 = this.a;
            final int i2 = this.b;
            r4.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.d4
                @Override // java.lang.Runnable
                public final void run() {
                    SolveyStreamDetailActivityV9$initMaxWebHeight$1$1.d(i2, r4);
                }
            });
            FirebaseLogger.INSTANCE.logEvent("solve_get_gl_max_size_error", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 p2) {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 p2, int p3, int p4) {
    }
}
