package reactor.util.concurrent;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class SpscArrayQueueProducer<T> extends SpscArrayQueueP1<T> {
    public static final AtomicLongFieldUpdater<SpscArrayQueueProducer> a = AtomicLongFieldUpdater.newUpdater(SpscArrayQueueProducer.class, "producerIndex");
    private static final long serialVersionUID = 1657408315616277653L;
    volatile long producerIndex;

    public SpscArrayQueueProducer(int i) {
        super(i);
    }
}
