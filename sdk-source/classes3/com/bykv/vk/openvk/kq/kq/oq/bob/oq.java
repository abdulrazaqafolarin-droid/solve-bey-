package com.bykv.vk.openvk.kq.kq.oq.bob;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.RequiresApi;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bykv.vk.openvk.kq.kq.oq.bob.kq {
    public final MediaPlayer h;
    public final kq i;
    public com.bykv.vk.openvk.kq.kq.oq.kq.kq j;
    public Surface k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f165m;

    public static class kq implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        public final WeakReference<oq> a;

        public kq(oq oqVar) {
            this.a = new WeakReference<>(oqVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            try {
                oq oqVar = this.a.get();
                if (oqVar != null) {
                    oqVar.kq(i);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                oq oqVar = this.a.get();
                if (oqVar != null) {
                    oqVar.bob();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                oq oqVar = this.a.get();
                return oqVar != null && oqVar.kq(i, i2);
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                oq oqVar = this.a.get();
                return oqVar != null && oqVar.oq(i, i2);
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                oq oqVar = this.a.get();
                if (oqVar != null) {
                    oqVar.oq();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                oq oqVar = this.a.get();
                if (oqVar != null) {
                    oqVar.fou();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                oq oqVar = this.a.get();
                if (oqVar != null) {
                    oqVar.kq(i, i2, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public oq() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.f164l = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.h = mediaPlayer;
        }
        a(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.i = new kq(this);
        c();
    }

    public final void a(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(com.bykv.vk.openvk.kq.kq.kq.bob.kq(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable unused) {
                declaredField.setAccessible(false);
            }
        } catch (Throwable unused2) {
        }
    }

    public final void b() {
        com.bykv.vk.openvk.kq.kq.oq.kq.kq kqVar = this.j;
        if (kqVar != null) {
            try {
                kqVar.close();
            } catch (Throwable unused) {
            }
            this.j = null;
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void bob(boolean z2) throws Throwable {
        this.h.setLooping(z2);
    }

    public final void c() {
        this.h.setOnPreparedListener(this.i);
        this.h.setOnBufferingUpdateListener(this.i);
        this.h.setOnCompletionListener(this.i);
        this.h.setOnSeekCompleteListener(this.i);
        this.h.setOnVideoSizeChangedListener(this.i);
        this.h.setOnErrorListener(this.i);
        this.h.setOnInfoListener(this.i);
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public PlaybackParams csi() throws IllegalStateException {
        return this.h.getPlaybackParams();
    }

    public final void d() {
        try {
            Surface surface = this.k;
            if (surface != null) {
                surface.release();
                this.k = null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void dgq() {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        d();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void fou(boolean z2) throws Throwable {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer == null) {
            return;
        }
        if (z2) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void kq(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.f164l) {
            try {
                if (!this.f165m && surfaceHolder != null && surfaceHolder.getSurface() != null && this.kq) {
                    this.h.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public long nn() {
        try {
            return this.h.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public int nze() {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void oq(boolean z2) throws Throwable {
        this.h.setScreenOnWhilePlaying(z2);
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void rhi() throws Throwable {
        this.h.start();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void rjo() throws Throwable {
        this.h.stop();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public int suf() {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void syt() throws Throwable {
        this.h.pause();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public long ubx() {
        try {
            return this.h.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void vvw() throws Throwable {
        synchronized (this.f164l) {
            try {
                if (!this.f165m) {
                    this.h.release();
                    this.f165m = true;
                    d();
                    b();
                    kq();
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void wki() throws Throwable {
        try {
            this.h.reset();
        } catch (Throwable unused) {
        }
        b();
        kq();
        c();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    @TargetApi(14)
    public void kq(Surface surface) {
        d();
        this.k = surface;
        this.h.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    @RequiresApi(api = 23)
    public void kq(com.bykv.vk.openvk.kq.kq.kq.oq oqVar) throws Throwable {
        this.h.setPlaybackParams(this.h.getPlaybackParams().setSpeed(oqVar.kq()));
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void kq(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase(ShareInternalUtility.STAGING_PARAM)) {
            this.h.setDataSource(uri.getPath());
        } else {
            this.h.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void kq(FileDescriptor fileDescriptor) throws Throwable {
        this.h.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    @RequiresApi(api = 23)
    public synchronized void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        this.j = com.bykv.vk.openvk.kq.kq.oq.kq.kq.kq(com.bykv.vk.openvk.kq.kq.kq.bob.kq(), bobVar);
        com.bykv.vk.openvk.kq.kq.oq.kq.oq.bob.kq(bobVar);
        this.h.setDataSource(this.j);
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void kq(long j, int i) throws Throwable {
        if (i == 0) {
            this.h.seekTo((int) j, 0);
            return;
        }
        if (i == 1) {
            this.h.seekTo((int) j, 1);
            return;
        }
        if (i == 2) {
            this.h.seekTo((int) j, 2);
        } else if (i != 3) {
            this.h.seekTo((int) j);
        } else {
            this.h.seekTo((int) j, 3);
        }
    }
}
