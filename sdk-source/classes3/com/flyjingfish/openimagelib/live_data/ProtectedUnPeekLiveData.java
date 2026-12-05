package com.flyjingfish.openimagelib.live_data;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ProtectedUnPeekLiveData<T> extends LiveData<T> {
    public final AtomicInteger a;
    protected boolean isAllowNullValue;

    public class ObserverWrapper implements Observer<T> {
        public final Observer<? super T> a;
        public int b;

        public ObserverWrapper(Observer<? super T> observer, int i) {
            this.a = observer;
            this.b = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return Objects.equals(this.a, ((ObserverWrapper) obj).a);
        }

        public int hashCode() {
            return Objects.hash(this.a);
        }

        public void onChanged(T t2) {
            if (ProtectedUnPeekLiveData.this.a.get() > this.b) {
                if (t2 != null || ProtectedUnPeekLiveData.this.isAllowNullValue) {
                    this.a.onChanged(t2);
                }
            }
        }
    }

    public ProtectedUnPeekLiveData(T t2) {
        super(t2);
        this.a = new AtomicInteger(-1);
    }

    public final ProtectedUnPeekLiveData<T>.ObserverWrapper b(@NonNull Observer<? super T> observer, int i) {
        return new ObserverWrapper(observer, i);
    }

    public void clean() {
        super.setValue((Object) null);
    }

    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        super.observe(lifecycleOwner, b(observer, this.a.get()));
    }

    public void observeForever(@NonNull Observer<? super T> observer) {
        super.observeForever(b(observer, this.a.get()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void observeSticky(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer) {
        super.observe(lifecycleOwner, b(observer, -1));
    }

    public void observeStickyForever(@NonNull Observer<? super T> observer) {
        super.observeForever(b(observer, -1));
    }

    public void removeObserver(@NonNull Observer<? super T> observer) {
        if (observer.getClass().isAssignableFrom(ObserverWrapper.class)) {
            super.removeObserver(observer);
        } else {
            super.removeObserver(b(observer, -1));
        }
    }

    public void setValue(T t2) {
        this.a.getAndIncrement();
        super.setValue(t2);
    }

    public ProtectedUnPeekLiveData() {
        this.a = new AtomicInteger(-1);
    }
}
