package com.mathsolvenow.panda.app;

import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.event.AppViewModel;
import com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0005\u001a\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\n\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t\"\u001b\u0010\u000f\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/app/event/AppViewModel;", "a", "Lkotlin/Lazy;", "getAppViewModel", "()Lcom/mathsolvenow/panda/app/event/AppViewModel;", "appViewModel", "Lcom/mathsolvenow/panda/viewmodel/FlutterMethodViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getFlutterMethodViewModel", "()Lcom/mathsolvenow/panda/viewmodel/FlutterMethodViewModel;", "flutterMethodViewModel", "Lcom/mathsolvenow/panda/viewmodel/QSViewModel;", "c", "getQsViewModel", "()Lcom/mathsolvenow/panda/viewmodel/QSViewModel;", "qsViewModel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppKt {

    @NotNull
    public static final Lazy a = LazyKt.lazy(new Function0() { // from class: u0.h
        public final Object invoke() {
            return AppKt.d();
        }
    });

    @NotNull
    public static final Lazy b = LazyKt.lazy(new Function0() { // from class: u0.i
        public final Object invoke() {
            return AppKt.e();
        }
    });

    @NotNull
    public static final Lazy c = LazyKt.lazy(new Function0() { // from class: u0.j
        public final Object invoke() {
            return AppKt.f();
        }
    });

    public static final AppViewModel d() {
        return App.INSTANCE.getAppViewModelInstance();
    }

    public static final FlutterMethodViewModel e() {
        return App.INSTANCE.getFlutterMethodViewModel();
    }

    public static final QSViewModel f() {
        return App.INSTANCE.getQsViewModel();
    }

    @NotNull
    public static final AppViewModel getAppViewModel() {
        return (AppViewModel) a.getValue();
    }

    @NotNull
    public static final FlutterMethodViewModel getFlutterMethodViewModel() {
        return (FlutterMethodViewModel) b.getValue();
    }

    @NotNull
    public static final QSViewModel getQsViewModel() {
        return (QSViewModel) c.getValue();
    }
}
