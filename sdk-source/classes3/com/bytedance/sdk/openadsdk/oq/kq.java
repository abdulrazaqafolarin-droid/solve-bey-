package com.bytedance.sdk.openadsdk.oq;

import com.bytedance.sdk.component.utils.rjo;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq {
    protected boolean kq = false;
    private final ExecutorService oq = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.oq.kq$kq, reason: collision with other inner class name */
    public class CallableC0105kq implements Callable<Void> {
        private final File oq;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            kq.this.oq(this.oq);
            return null;
        }

        private CallableC0105kq(File file) {
            this.oq = file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(File file) throws IOException {
        if (!this.kq) {
            try {
                rjo.oq(file);
            } catch (Throwable unused) {
            }
            kq(rjo.kq(file.getParentFile()));
        } else {
            List<File> listKq = rjo.kq(file);
            listKq.toString();
            kq(listKq);
        }
    }

    public abstract void kq(List<File> list);

    public abstract boolean kq(long j, int i);

    public abstract boolean kq(File file, long j, int i);

    public void kq(File file) throws IOException {
        this.oq.submit(new CallableC0105kq(file));
    }

    public long oq(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
