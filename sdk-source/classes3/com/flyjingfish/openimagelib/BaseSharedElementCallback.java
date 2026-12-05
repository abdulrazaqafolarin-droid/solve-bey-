package com.flyjingfish.openimagelib;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import com.flyjingfish.openimagelib.listener.OnExitListener;
import com.flyjingfish.openimagelib.utils.ActivityCompatHelper;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class BaseSharedElementCallback extends SharedElementCallback {
    public Context a;
    public OpenImage4Params b;

    public BaseSharedElementCallback(Context context, OpenImage4Params openImage4Params) {
        this.a = context;
        this.b = openImage4Params;
    }

    public final void a() {
        if (Build.VERSION.SDK_INT <= 30 || !OpenImageConfig.getInstance().isFixAndroid12OnBackPressed()) {
            return;
        }
        this.a.startActivity(new Intent(this.a, (Class<?>) FixAndroid12BugActivity.class), ActivityOptions.makeSceneTransitionAnimation((Activity) this.a, new Pair[0]).toBundle());
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
        super.onSharedElementEnd(list, list2, list3);
        Activity activity = ActivityCompatHelper.getActivity(this.a);
        if (activity != null) {
            activity.setExitSharedElementCallback(null);
            a();
        }
        OnExitListener onExitListener = this.b.onExitListener;
        if (onExitListener != null) {
            onExitListener.onExit();
        }
        this.b.b();
        this.a = null;
    }
}
