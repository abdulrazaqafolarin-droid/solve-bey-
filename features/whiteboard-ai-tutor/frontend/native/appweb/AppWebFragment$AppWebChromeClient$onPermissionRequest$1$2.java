package com.mathsolvenow.panda.ui.appweb;

import android.webkit.PermissionRequest;
import androidx.fragment.app.FragmentActivity;
import com.hjq.permissions.OnPermissionCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebChromeClient$onPermissionRequest$1$2", "Lcom/hjq/permissions/OnPermissionCallback;", "onGranted", "", "permissions", "", "", "allGranted", "", "onDenied", "doNotAskAgain", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppWebFragment$AppWebChromeClient$onPermissionRequest$1$2 implements OnPermissionCallback {
    public final /* synthetic */ AppWebFragment a;
    public final /* synthetic */ PermissionRequest b;

    public AppWebFragment$AppWebChromeClient$onPermissionRequest$1$2(AppWebFragment appWebFragment, PermissionRequest permissionRequest) {
        this.a = appWebFragment;
        this.b = permissionRequest;
    }

    public static final void c(AppWebFragment appWebFragment, PermissionRequest permissionRequest) {
        if (appWebFragment.microphoneRequest != permissionRequest) {
            return;
        }
        appWebFragment.microphoneRequest = null;
        AppWebDocumentResult appWebDocumentResult = appWebFragment.microphoneResult;
        if (appWebDocumentResult != null) {
            appWebDocumentResult.complete(appWebFragment.X(), appWebFragment.b0().isSessionValid(), Boolean.FALSE);
        }
        appWebFragment.microphoneResult = null;
    }

    public static final void d(AppWebFragment appWebFragment, PermissionRequest permissionRequest, boolean z) {
        if (appWebFragment.microphoneRequest != permissionRequest) {
            return;
        }
        appWebFragment.microphoneRequest = null;
        AppWebDocumentResult appWebDocumentResult = appWebFragment.microphoneResult;
        if (appWebDocumentResult != null) {
            appWebDocumentResult.complete(appWebFragment.X(), appWebFragment.b0().isSessionValid(), Boolean.valueOf(z));
        }
        appWebFragment.microphoneResult = null;
    }

    public void onDenied(List<String> permissions, boolean doNotAskAgain) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            final AppWebFragment appWebFragment = this.a;
            final PermissionRequest permissionRequest = this.b;
            activity.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.h1
                @Override // java.lang.Runnable
                public final void run() {
                    AppWebFragment$AppWebChromeClient$onPermissionRequest$1$2.c(appWebFragment, permissionRequest);
                }
            });
        }
    }

    public void onGranted(List<String> permissions, final boolean allGranted) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            final AppWebFragment appWebFragment = this.a;
            final PermissionRequest permissionRequest = this.b;
            activity.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.g1
                @Override // java.lang.Runnable
                public final void run() {
                    AppWebFragment$AppWebChromeClient$onPermissionRequest$1$2.d(appWebFragment, permissionRequest, allGranted);
                }
            });
        }
    }
}
