package cn.jiguang.commons.a;

import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ba {
    private static final Set<Integer> a;
    private final ConcurrentHashMap<Integer, FutureTask<Object>> b;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        hashSet.add(1100);
        hashSet.add(1110);
        hashSet.add(1502);
        hashSet.add(1501);
        hashSet.add(1505);
        hashSet.add(2801);
        hashSet.add(2800);
        hashSet.add(1601);
        hashSet.add(1608);
        hashSet.add(1602);
        hashSet.add(1615);
        hashSet.add(1900);
        hashSet.add(1901);
    }

    private ba() {
        this.b = new ConcurrentHashMap<>();
    }

    public static ba a() {
        return bd.a;
    }

    private Object b(int i2, boolean z, Object... objArr) {
        FutureTask futureTask = new FutureTask(new bb(this, i2, z, objArr));
        FutureTask futureTask2 = (FutureTask) hs.a((ConcurrentHashMap<Integer, V>) this.b, Integer.valueOf(i2), (Callable) new bc(this, i2, futureTask));
        if (futureTask2 == futureTask) {
            futureTask2.run();
        }
        try {
            Object obj = futureTask2.get(15L, TimeUnit.SECONDS);
            di.a("DeviceDataCollector", "cc:ok:" + i2);
            return obj;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            di.d("DeviceDataCollector", "cc:interrupted:" + i2);
            return null;
        } catch (ExecutionException e) {
            di.d("DeviceDataCollector", "cc:err:" + i2 + ":" + e.getCause().getMessage());
            return null;
        } catch (TimeoutException unused2) {
            di.d("DeviceDataCollector", "cc:timeout:" + i2);
            futureTask2.cancel(true);
            return null;
        } finally {
            if (futureTask2.isDone()) {
                this.b.remove(Integer.valueOf(i2));
                di.a("DeviceDataCollector", "cc:removed:" + i2);
            }
        }
    }

    public /* synthetic */ ba(byte b) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0048 A[FALL_THROUGH, RETURN] */
    public Object a(int i2, boolean z) {
        if (i2 == 1026) {
            return gz.i();
        }
        if (i2 == 1027 || i2 == 1113 || i2 == 1114) {
            return null;
        }
        if (i2 == 1900) {
            return bw.a(z);
        }
        if (i2 == 1901) {
            return bw.a();
        }
        switch (i2) {
            case 1001:
                return null;
            case AnalyticsListener.EVENT_LOAD_CANCELED /* 1002 */:
                return gz.d();
            case AnalyticsListener.EVENT_LOAD_ERROR /* 1003 */:
            case AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED /* 1004 */:
                return "";
            case 1005:
                return gz.g();
            case AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE /* 1006 */:
                return "";
            case AnalyticsListener.EVENT_AUDIO_ENABLED /* 1007 */:
                return gz.f();
            default:
                switch (i2) {
                    case AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED /* 1009 */:
                        return gz.m();
                    case 1010:
                        return null;
                    case AnalyticsListener.EVENT_AUDIO_UNDERRUN /* 1011 */:
                        return gz.b();
                    case 1012:
                        return null;
                    case 1013:
                        return gz.a();
                    case AnalyticsListener.EVENT_AUDIO_SINK_ERROR /* 1014 */:
                        return gz.e();
                    case AnalyticsListener.EVENT_VIDEO_ENABLED /* 1015 */:
                        return gz.c();
                    case AnalyticsListener.EVENT_VIDEO_DECODER_INITIALIZED /* 1016 */:
                        return "";
                    case AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED /* 1017 */:
                        return gz.h();
                    case AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES /* 1018 */:
                        return "";
                    case AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED /* 1019 */:
                        return gz.n();
                    case AnalyticsListener.EVENT_VIDEO_DISABLED /* 1020 */:
                        return gz.k();
                    case AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED /* 1022 */:
                        return null;
                    case 1036:
                        return gz.l();
                    case 1040:
                    case 1100:
                    case 1102:
                    case 1110:
                        return null;
                    case 1200:
                        return gt.a();
                    case 1800:
                        return ht.a(gy.a()) ? "1" : "0";
                    case 2001:
                        return gz.j();
                    default:
                        switch (i2) {
                            case AnalyticsListener.EVENT_AUDIO_CODEC_ERROR /* 1029 */:
                            case AnalyticsListener.EVENT_VIDEO_CODEC_ERROR /* 1030 */:
                            case AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED /* 1031 */:
                            case AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED /* 1032 */:
                                break;
                            default:
                                switch (i2) {
                                    case 1501:
                                        return ie.d();
                                    case 1502:
                                        return hk.a().b();
                                    case 1503:
                                        return null;
                                    case 1504:
                                        String strB = gx.b();
                                        return !TextUtils.isEmpty(strB) ? strB.toLowerCase() : strB;
                                    case 1505:
                                        return Cif.a();
                                    case 1506:
                                        return ie.b();
                                    case 1507:
                                        return ie.a();
                                    default:
                                        switch (i2) {
                                            default:
                                                switch (i2) {
                                                    default:
                                                        switch (i2) {
                                                            default:
                                                                di.a("DeviceDataCollector", "dc:" + i2 + ",not_impl");
                                                            case 1613:
                                                            case 1614:
                                                            case 1615:
                                                                return null;
                                                        }
                                                    case 1607:
                                                    case 1608:
                                                    case 1609:
                                                    case 1610:
                                                    case 1611:
                                                        return null;
                                                }
                                            case 1601:
                                            case 1602:
                                            case 1603:
                                            case 1604:
                                            case 1605:
                                                return null;
                                        }
                                    case 1508:
                                        return null;
                                }
                                break;
                        }
                    case 2004:
                    case 2005:
                    case DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS /* 2500 */:
                    case 2800:
                    case 2801:
                        return null;
                }
                break;
        }
    }

    public final Object a(int i2, boolean z, Object... objArr) {
        try {
            if (!aw.a.a(i2, z)) {
                di.a("DeviceDataCollector", "dc:" + i2 + ",skip=scd");
                return null;
            }
            if (a.contains(Integer.valueOf(i2))) {
                return b(i2, z, objArr);
            }
            Object objA = a(i2, z);
            di.a("DeviceDataCollector", "dc:" + i2 + ",v=" + id.a(objA));
            x.a().a(i2, objA);
            return objA;
        } catch (Throwable th) {
            di.e("DeviceDataCollector", "dc:" + i2 + ",err=" + th.getMessage());
            return null;
        }
    }
}
