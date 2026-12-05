package androidx.databinding;

import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public abstract class OnRebindCallback<T extends ViewDataBinding> {
    public boolean onPreBind(T t) {
        return true;
    }

    public void onBound(T t) {
    }

    public void onCanceled(T t) {
    }
}
