package reactor.util.concurrent;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class SpscArrayQueueConsumer<T> extends SpscArrayQueueP2<T> {
    public static final AtomicLongFieldUpdater<SpscArrayQueueConsumer> b = AtomicLongFieldUpdater.newUpdater(SpscArrayQueueConsumer.class, "consumerIndex");
    private static final long serialVersionUID = 4075549732218321659L;
    volatile long consumerIndex;

    public SpscArrayQueueConsumer(int i) {
        super(i);
    }
}
