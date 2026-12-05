package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class UiMessageUtils implements Handler.Callback {
    public static final boolean f = UtilsBridge.p0();
    public final Handler a;
    public final UiMessage b;
    public final SparseArray<List<UiMessageCallback>> c;
    public final List<UiMessageCallback> d;
    public final List<UiMessageCallback> e;

    public static final class LazyHolder {
        public static final UiMessageUtils a = new UiMessageUtils();
    }

    public static final class UiMessage {
        public Message a;

        public final void b(Message message) {
            this.a = message;
        }

        public int getId() {
            return this.a.what;
        }

        public Object getObject() {
            return this.a.obj;
        }

        public String toString() {
            return "{ id=" + getId() + ", obj=" + getObject() + " }";
        }

        public UiMessage(Message message) {
            this.a = message;
        }
    }

    public interface UiMessageCallback {
        void handleMessage(@NonNull UiMessage uiMessage);
    }

    public static UiMessageUtils getInstance() {
        return LazyHolder.a;
    }

    public final void a(@NonNull UiMessage uiMessage) {
        List<UiMessageCallback> list = this.c.get(uiMessage.getId());
        if ((list == null || list.size() == 0) && this.d.size() == 0) {
            Log.w("UiMessageUtils", "Delivering FAILED for message ID " + uiMessage.getId() + ". No listeners. " + uiMessage.toString());
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Delivering message ID ");
        sb.append(uiMessage.getId());
        sb.append(", Specific listeners: ");
        if (list == null || list.size() == 0) {
            sb.append(0);
        } else {
            sb.append(list.size());
            sb.append(" [");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).getClass().getSimpleName());
                if (i < list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
        }
        sb.append(", Universal listeners: ");
        synchronized (this.d) {
            try {
                if (this.d.size() == 0) {
                    sb.append(0);
                } else {
                    sb.append(this.d.size());
                    sb.append(" [");
                    for (int i2 = 0; i2 < this.d.size(); i2++) {
                        sb.append(this.d.get(i2).getClass().getSimpleName());
                        if (i2 < this.d.size() - 1) {
                            sb.append(",");
                        }
                    }
                    sb.append("], Message: ");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append(uiMessage.toString());
        Log.v("UiMessageUtils", sb.toString());
    }

    public void addListener(int i, @NonNull UiMessageCallback uiMessageCallback) {
        synchronized (this.c) {
            try {
                List<UiMessageCallback> arrayList = this.c.get(i);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.c.put(i, arrayList);
                }
                if (!arrayList.contains(uiMessageCallback)) {
                    arrayList.add(uiMessageCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        this.b.b(message);
        if (f) {
            a(this.b);
        }
        synchronized (this.c) {
            try {
                List<UiMessageCallback> list = this.c.get(message.what);
                if (list != null) {
                    if (list.size() == 0) {
                        this.c.remove(message.what);
                    } else {
                        this.e.addAll(list);
                        Iterator<UiMessageCallback> it = this.e.iterator();
                        while (it.hasNext()) {
                            it.next().handleMessage(this.b);
                        }
                        this.e.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            try {
                if (this.d.size() > 0) {
                    this.e.addAll(this.d);
                    Iterator<UiMessageCallback> it2 = this.e.iterator();
                    while (it2.hasNext()) {
                        it2.next().handleMessage(this.b);
                    }
                    this.e.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.b.b(null);
        return true;
    }

    public void removeListener(@NonNull UiMessageCallback uiMessageCallback) {
        synchronized (this.d) {
            try {
                if (f && !this.d.contains(uiMessageCallback)) {
                    Log.w("UiMessageUtils", "Trying to remove a listener that is not registered. " + uiMessageCallback.toString());
                }
                this.d.remove(uiMessageCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeListeners(int i) {
        List<UiMessageCallback> list;
        if (f && ((list = this.c.get(i)) == null || list.size() == 0)) {
            Log.w("UiMessageUtils", "Trying to remove specific listeners that are not registered. ID " + i);
        }
        synchronized (this.c) {
            this.c.delete(i);
        }
    }

    public final void send(int i) {
        this.a.sendEmptyMessage(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiMessageUtils() {
        this.a = new Handler(Looper.getMainLooper(), this);
        this.b = new UiMessage(null);
        this.c = new SparseArray<>();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final void send(int i, @NonNull Object obj) {
        Handler handler = this.a;
        handler.sendMessage(handler.obtainMessage(i, obj));
    }

    public void removeListener(int i, @NonNull UiMessageCallback uiMessageCallback) {
        synchronized (this.c) {
            try {
                List<UiMessageCallback> list = this.c.get(i);
                if (list != null && !list.isEmpty()) {
                    if (f && !list.contains(uiMessageCallback)) {
                        Log.w("UiMessageUtils", "Trying to remove specific listener that is not registered. ID " + i + ", " + uiMessageCallback);
                        return;
                    }
                    list.remove(uiMessageCallback);
                } else if (f) {
                    Log.w("UiMessageUtils", "Trying to remove specific listener that is not registered. ID " + i + ", " + uiMessageCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addListener(@NonNull UiMessageCallback uiMessageCallback) {
        synchronized (this.d) {
            try {
                if (!this.d.contains(uiMessageCallback)) {
                    this.d.add(uiMessageCallback);
                } else if (f) {
                    Log.w("UiMessageUtils", "Listener is already added. " + uiMessageCallback.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
