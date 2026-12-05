package reactor.core.publisher;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnAssembly<T> extends InternalFluxOperator<T, T> implements Fuseable, AssemblyOp {
    public final AssemblySnapshot h;

    public static class AssemblySnapshot {
        public final boolean a;

        @Nullable
        public final String b;

        @Nullable
        public final Supplier<String> c;
        public String d;

        @Nullable
        public String a() {
            return this.b;
        }

        public boolean b() {
            return this.a;
        }

        public boolean c() {
            return false;
        }

        public String d() {
            return "";
        }

        public String e() {
            return Traces.d(f());
        }

        public String f() {
            if (this.d == null) {
                Supplier<String> supplier = this.c;
                if (supplier == null) {
                    throw new IllegalStateException("assemblyInformation must either be supplied or resolvable");
                }
                this.d = supplier.get();
            }
            return this.d;
        }

        public AssemblySnapshot(@Nullable String str, Supplier<String> supplier) {
            this(str != null, str, supplier);
        }

        public AssemblySnapshot(String str) {
            this.a = false;
            this.b = null;
            this.c = null;
            this.d = str;
        }

        public AssemblySnapshot(boolean z, @Nullable String str, @Nullable Supplier<String> supplier) {
            this.a = z;
            this.b = str;
            this.c = supplier;
        }
    }

    public static final class CheckpointHeavySnapshot extends AssemblySnapshot {
        public CheckpointHeavySnapshot(@Nullable String str, Supplier<String> supplier) {
            super(true, str, supplier);
        }

        @Override // reactor.core.publisher.FluxOnAssembly.AssemblySnapshot
        public String d() {
            StringBuilder sb = new StringBuilder();
            sb.append("checkpoint(");
            String str = this.b;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }
    }

    public static final class CheckpointLightSnapshot extends AssemblySnapshot {
        /* JADX WARN: Multi-variable type inference failed */
        public CheckpointLightSnapshot(@Nullable String str) {
            super(true, str, null);
            StringBuilder sb = new StringBuilder();
            sb.append("checkpoint(\"");
            sb.append(str == null ? "" : str);
            sb.append("\")");
            this.d = sb.toString();
        }

        @Override // reactor.core.publisher.FluxOnAssembly.AssemblySnapshot
        public boolean c() {
            return true;
        }

        @Override // reactor.core.publisher.FluxOnAssembly.AssemblySnapshot
        public String d() {
            return "checkpoint";
        }

        @Override // reactor.core.publisher.FluxOnAssembly.AssemblySnapshot
        public String e() {
            return this.d;
        }
    }

    public static final class MethodReturnSnapshot extends AssemblySnapshot {
        /* JADX WARN: Multi-variable type inference failed */
        public MethodReturnSnapshot(String str) {
            super(false, str, null);
            this.d = str;
        }

        @Override // reactor.core.publisher.FluxOnAssembly.AssemblySnapshot
        public boolean c() {
            return true;
        }

        @Override // reactor.core.publisher.FluxOnAssembly.AssemblySnapshot
        public String e() {
            return this.d;
        }
    }

    public static final class ObservedAtInformationNode implements Serializable {
        private static final long serialVersionUID = 1;
        final int id;
        final String message;
        final String operator;

        @Nullable
        ObservedAtInformationNode parent;
        int occurrenceCounter = 0;
        Set<ObservedAtInformationNode> children = new LinkedHashSet();

        public ObservedAtInformationNode(int i, String str, String str2) {
            this.id = i;
            this.operator = str;
            this.message = str2;
        }

        public void a(ObservedAtInformationNode observedAtInformationNode) {
            if (this != observedAtInformationNode && this.children.add(observedAtInformationNode)) {
                observedAtInformationNode.parent = this;
            }
        }

        public void d() {
            this.occurrenceCounter++;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ObservedAtInformationNode.class != obj.getClass()) {
                return false;
            }
            ObservedAtInformationNode observedAtInformationNode = (ObservedAtInformationNode) obj;
            return this.id == observedAtInformationNode.id && this.operator.equals(observedAtInformationNode.operator) && this.message.equals(observedAtInformationNode.message);
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.id), this.operator, this.message);
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(this.operator);
            sb.append("{@");
            sb.append(this.id);
            if (this.children.isEmpty()) {
                str = "";
            } else {
                str = ", " + this.children.size() + " children";
            }
            sb.append(str);
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return sb.toString();
        }
    }

    public static final class OnAssemblyConditionalSubscriber<T> extends OnAssemblySubscriber<T> implements Fuseable.ConditionalSubscriber<T> {
        public final Fuseable.ConditionalSubscriber<? super T> h;

        public OnAssemblyConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, AssemblySnapshot assemblySnapshot, Publisher<?> publisher, Publisher<?> publisher2) {
            super(conditionalSubscriber, assemblySnapshot, publisher, publisher2);
            this.h = conditionalSubscriber;
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            return this.h.tryOnNext(t);
        }
    }

    public static class OnAssemblySubscriber<T> implements InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public final AssemblySnapshot a;
        public final Publisher<?> b;
        public final Publisher<?> c;
        public final CoreSubscriber<? super T> d;
        public Fuseable.QueueSubscription<T> e;
        public Subscription f;
        public int g;

        public OnAssemblySubscriber(CoreSubscriber<? super T> coreSubscriber, AssemblySnapshot assemblySnapshot, Publisher<?> publisher, Publisher<?> publisher2) {
            this.d = coreSubscriber;
            this.a = assemblySnapshot;
            this.b = publisher;
            this.c = publisher2;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.d;
        }

        public final Throwable b(Throwable th) {
            OnAssemblyException onAssemblyException;
            boolean zC = this.a.c();
            Throwable[] suppressed = th.getSuppressed();
            int length = suppressed.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    onAssemblyException = null;
                    break;
                }
                Throwable th2 = suppressed[i];
                if (th2 instanceof OnAssemblyException) {
                    onAssemblyException = (OnAssemblyException) th2;
                    break;
                }
                i++;
            }
            if (onAssemblyException == null) {
                if (zC) {
                    onAssemblyException = new OnAssemblyException("");
                } else {
                    StringBuilder sb = new StringBuilder();
                    FluxOnAssembly.O1(sb, this.b.getClass(), this.a.a());
                    sb.append(this.a.f().replaceFirst("\\n$", ""));
                    onAssemblyException = new OnAssemblyException(sb.toString());
                }
                th = Exceptions.addSuppressed(th, onAssemblyException);
                StackTraceElement[] stackTrace = th.getStackTrace();
                if (stackTrace.length > 0) {
                    StackTraceElement[] stackTraceElementArr = new StackTraceElement[stackTrace.length];
                    int i2 = 0;
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        String className = stackTraceElement.getClassName();
                        if (!className.startsWith("reactor.core.publisher.") || !className.contains("OnAssembly")) {
                            stackTraceElementArr[i2] = stackTraceElement;
                            i2++;
                        }
                    }
                    onAssemblyException.setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTraceElementArr, i2));
                    th.setStackTrace(new StackTraceElement[]{stackTrace[0]});
                }
            }
            onAssemblyException.h(this.b, this.c, this.a);
            return th;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f.cancel();
        }

        @Override // java.util.Collection
        public final void clear() {
            this.e.clear();
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            try {
                return this.e.isEmpty();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                throw Exceptions.propagate(b(th));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.d.onError(b(th));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.d.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                this.e = Operators.as(subscription);
                this.d.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public final T poll() {
            try {
                return this.e.poll();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                throw Exceptions.propagate(b(th));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.f.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public final int requestFusion(int i) {
            Fuseable.QueueSubscription<T> queueSubscription = this.e;
            if (queueSubscription == null) {
                return 0;
            }
            int iRequestFusion = queueSubscription.requestFusion(i);
            if (iRequestFusion != 0) {
                this.g = iRequestFusion;
            }
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.ACTUAL_METADATA) {
                return Boolean.valueOf(!this.a.a);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public final int size() {
            return this.e.size();
        }

        @Override // reactor.core.Scannable
        public String stepName() {
            return toString();
        }

        public String toString() {
            return this.a.e();
        }
    }

    public FluxOnAssembly(Flux<? extends T> flux, AssemblySnapshot assemblySnapshot) {
        super(flux);
        this.h = assemblySnapshot;
    }

    public static void O1(StringBuilder sb, Class<?> cls, @Nullable String str) {
        sb.append("\nAssembly trace from producer [");
        sb.append(cls.getName());
        sb.append("]");
        if (str != null) {
            sb.append(", described as [");
            sb.append(str);
            sb.append("]");
        }
        sb.append(" :\n");
    }

    public static <T> CoreSubscriber<? super T> P1(CoreSubscriber<? super T> coreSubscriber, Flux<? extends T> flux, Publisher<?> publisher, @Nullable AssemblySnapshot assemblySnapshot) {
        if (assemblySnapshot != null) {
            return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new OnAssemblyConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, assemblySnapshot, flux, publisher) : new OnAssemblySubscriber(coreSubscriber, assemblySnapshot, flux, publisher);
        }
        return coreSubscriber;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.ACTUAL_METADATA) {
            return Boolean.valueOf(!this.h.a);
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        return this.h.e();
    }

    @Override // reactor.core.publisher.Flux
    public String toString() {
        return this.h.e();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return P1(coreSubscriber, this.source, this, this.h);
    }

    public static final class OnAssemblyException extends RuntimeException {
        private static final long serialVersionUID = -6342981676020433721L;
        int maxOperatorSize;
        final Map<Integer, ObservedAtInformationNode> nodesPerId;
        final ObservedAtInformationNode root;

        public OnAssemblyException(String str) {
            super(str);
            this.nodesPerId = new HashMap();
            this.root = new ObservedAtInformationNode(-1, Logger.ROOT_LOGGER_NAME, Logger.ROOT_LOGGER_NAME);
            this.maxOperatorSize = 0;
        }

        public static /* synthetic */ boolean j(Scannable scannable) {
            return scannable instanceof AssemblyOp;
        }

        public final void g(Publisher<?> publisher, Publisher<?> publisher2, String str, String str2) {
            ObservedAtInformationNode observedAtInformationNode;
            Scannable scannableOrElse = Scannable.from(publisher2).parents().filter(new Predicate() { // from class: reactor.core.publisher.w1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return FluxOnAssembly.OnAssemblyException.j((Scannable) obj);
                }
            }).findFirst().orElse(null);
            int iIdentityHashCode = System.identityHashCode(publisher2);
            int iIdentityHashCode2 = System.identityHashCode(scannableOrElse);
            synchronized (this.nodesPerId) {
                try {
                    ObservedAtInformationNode observedAtInformationNode2 = this.nodesPerId.get(Integer.valueOf(iIdentityHashCode));
                    if (observedAtInformationNode2 != null) {
                        observedAtInformationNode2.d();
                    } else {
                        observedAtInformationNode2 = new ObservedAtInformationNode(iIdentityHashCode, str, str2);
                        this.nodesPerId.put(Integer.valueOf(iIdentityHashCode), observedAtInformationNode2);
                    }
                    if (scannableOrElse == null || (observedAtInformationNode = this.nodesPerId.get(Integer.valueOf(iIdentityHashCode2))) == null) {
                        this.root.a(observedAtInformationNode2);
                    } else {
                        observedAtInformationNode.a(observedAtInformationNode2);
                    }
                    int length = observedAtInformationNode2.operator.length();
                    if (length > this.maxOperatorSize) {
                        this.maxOperatorSize = length;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            synchronized (this.nodesPerId) {
                try {
                    if (this.root.children.isEmpty()) {
                        return super.getMessage();
                    }
                    final StringBuilder sb = new StringBuilder(super.getMessage());
                    sb.append(System.lineSeparator());
                    sb.append("Error has been observed at the following site(s):");
                    sb.append(System.lineSeparator());
                    final ArrayList arrayList = new ArrayList();
                    this.root.children.forEach(new Consumer() { // from class: reactor.core.publisher.x1
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            this.a.l(arrayList, (FluxOnAssembly.ObservedAtInformationNode) obj);
                        }
                    });
                    arrayList.forEach(new Consumer() { // from class: reactor.core.publisher.y1
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            this.a.m(sb, (List) obj);
                        }
                    });
                    sb.append("Original Stack Trace:");
                    return sb.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void h(Publisher<?> publisher, Publisher<?> publisher2, AssemblySnapshot assemblySnapshot) {
            if (!assemblySnapshot.b()) {
                String[] strArrE = Traces.e(assemblySnapshot.f());
                if (strArrE.length > 0) {
                    g(publisher, publisher2, strArrE.length > 1 ? strArrE[0] : "", strArrE[strArrE.length - 1]);
                    return;
                }
                return;
            }
            if (assemblySnapshot.c()) {
                String strD = assemblySnapshot.d();
                String strA = assemblySnapshot.a();
                Objects.requireNonNull(strA);
                g(publisher, publisher2, strD, strA);
                return;
            }
            String[] strArrE2 = Traces.e(assemblySnapshot.f());
            if (strArrE2.length > 0) {
                g(publisher, publisher2, assemblySnapshot.d(), strArrE2[strArrE2.length - 1]);
                return;
            }
            String strD2 = assemblySnapshot.d();
            String strA2 = assemblySnapshot.a();
            Objects.requireNonNull(strA2);
            g(publisher, publisher2, strD2, strA2);
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public void l(ObservedAtInformationNode observedAtInformationNode, final List<List<ObservedAtInformationNode>> list) {
            if (!observedAtInformationNode.children.isEmpty()) {
                observedAtInformationNode.children.forEach(new Consumer() { // from class: reactor.core.publisher.a2
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.a.k(list, (FluxOnAssembly.ObservedAtInformationNode) obj);
                    }
                });
                return;
            }
            LinkedList linkedList = new LinkedList();
            while (observedAtInformationNode != null && observedAtInformationNode != this.root) {
                linkedList.add(0, observedAtInformationNode);
                observedAtInformationNode = observedAtInformationNode.parent;
            }
            list.add(linkedList);
        }

        public final /* synthetic */ void m(final StringBuilder sb, List list) {
            list.forEach(new Consumer() { // from class: reactor.core.publisher.z1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.n(sb, (FluxOnAssembly.ObservedAtInformationNode) obj);
                }
            });
        }

        public final /* synthetic */ void n(StringBuilder sb, ObservedAtInformationNode observedAtInformationNode) {
            ObservedAtInformationNode observedAtInformationNode2 = observedAtInformationNode.parent;
            boolean z = observedAtInformationNode2 == null || observedAtInformationNode2 == this.root;
            sb.append("\t");
            sb.append(z ? "*_" : "|_");
            char c = z ? '_' : ' ';
            for (int length = observedAtInformationNode.operator.length(); length < this.maxOperatorSize; length++) {
                sb.append(c);
            }
            sb.append(c);
            sb.append(observedAtInformationNode.operator);
            sb.append(" ⇢ ");
            sb.append(observedAtInformationNode.message);
            if (observedAtInformationNode.occurrenceCounter > 0) {
                sb.append(" (observed ");
                sb.append(observedAtInformationNode.occurrenceCounter + 1);
                sb.append(" times)");
            }
            sb.append(System.lineSeparator());
        }

        @Override // java.lang.Throwable
        public String toString() {
            String localizedMessage = getLocalizedMessage();
            if (localizedMessage == null) {
                return "The stacktrace should have been enhanced by Reactor, but there was no message in OnAssemblyException";
            }
            return "The stacktrace has been enhanced by Reactor, refer to additional information below: " + localizedMessage;
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
