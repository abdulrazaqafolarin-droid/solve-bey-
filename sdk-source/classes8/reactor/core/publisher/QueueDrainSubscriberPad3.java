package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: QueueDrainSubscriber.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class QueueDrainSubscriberPad3 extends QueueDrainSubscriberPad2 {
    public static final AtomicLongFieldUpdater<QueueDrainSubscriberPad3> c = AtomicLongFieldUpdater.newUpdater(QueueDrainSubscriberPad3.class, "b");
    public volatile long b;
}
