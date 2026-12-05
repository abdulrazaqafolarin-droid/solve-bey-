package cn.jiguang.af;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class l {
    private final k a;

    public l(k kVar) {
        this.a = kVar;
    }

    private cn.jiguang.ag.h a(boolean z, StackTraceElement[] stackTraceElementArr, Thread thread) {
        cn.jiguang.ag.h hVar = new cn.jiguang.ag.h();
        hVar.a(thread.getName());
        hVar.a(Integer.valueOf(thread.getPriority()));
        hVar.a(Long.valueOf(thread.getId()));
        hVar.c(Boolean.valueOf(thread.isDaemon()));
        hVar.b(thread.getState().name());
        hVar.a(Boolean.valueOf(z));
        hVar.b(Boolean.valueOf(cn.jiguang.an.a.a(thread)));
        cn.jiguang.ag.g gVar = new cn.jiguang.ag.g(this.a.a(stackTraceElementArr));
        gVar.a(Boolean.TRUE);
        hVar.a(gVar);
        return hVar;
    }

    public List<cn.jiguang.ag.h> a(List<Long> list) {
        return a(Thread.getAllStackTraces(), list);
    }

    public List<cn.jiguang.ag.h> a(Map<Thread, StackTraceElement[]> map, List<Long> list) {
        Thread threadCurrentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!map.containsKey(threadCurrentThread)) {
            map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        }
        for (Map.Entry<Thread, StackTraceElement[]> entry : map.entrySet()) {
            Thread key = entry.getKey();
            arrayList.add(a(key == threadCurrentThread || (list != null && list.contains(Long.valueOf(key.getId()))), entry.getValue(), entry.getKey()));
        }
        return arrayList;
    }
}
