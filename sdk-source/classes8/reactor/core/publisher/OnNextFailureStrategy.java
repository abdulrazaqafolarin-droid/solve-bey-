package reactor.core.publisher;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import reactor.core.Exceptions;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
interface OnNextFailureStrategy extends BiFunction<Throwable, Object, Throwable>, BiPredicate<Throwable, Object> {
    public static final OnNextFailureStrategy D8 = new OnNextFailureStrategy() { // from class: reactor.core.publisher.OnNextFailureStrategy.1
        @Override // reactor.core.publisher.OnNextFailureStrategy
        public Throwable process(Throwable th, @Nullable Object obj, Context context) {
            Exceptions.throwIfFatal(th);
            IllegalStateException illegalStateException = new IllegalStateException("STOP strategy cannot process errors");
            illegalStateException.addSuppressed(th);
            return illegalStateException;
        }

        @Override // java.util.function.BiPredicate
        public boolean test(Throwable th, @Nullable Object obj) {
            return false;
        }
    };
    public static final OnNextFailureStrategy E8 = new ResumeDropStrategy(null);

    public static final class LambdaOnNextErrorStrategy implements OnNextFailureStrategy {
        public final BiFunction<? super Throwable, Object, ? extends Throwable> a;
        public final BiPredicate<? super Throwable, Object> b;

        public LambdaOnNextErrorStrategy(BiFunction<? super Throwable, Object, ? extends Throwable> biFunction) {
            this.a = biFunction;
            if (biFunction instanceof BiPredicate) {
                this.b = (BiPredicate) biFunction;
            } else {
                this.b = new BiPredicate() { // from class: reactor.core.publisher.m4
                    @Override // java.util.function.BiPredicate
                    public final boolean test(Object obj, Object obj2) {
                        return OnNextFailureStrategy.LambdaOnNextErrorStrategy.d((Throwable) obj, obj2);
                    }
                };
            }
        }

        public static /* synthetic */ boolean d(Throwable th, Object obj) {
            return true;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Throwable] */
        @Override // reactor.core.publisher.OnNextFailureStrategy, java.util.function.BiFunction
        @Nullable
        public /* bridge */ /* synthetic */ Throwable apply(Throwable th, @Nullable Object obj) {
            return super.apply(th, obj);
        }

        @Override // reactor.core.publisher.OnNextFailureStrategy
        @Nullable
        public Throwable process(Throwable th, @Nullable Object obj, Context context) {
            return this.a.apply(th, obj);
        }

        @Override // reactor.core.publisher.OnNextFailureStrategy
        @Nullable
        public /* bridge */ /* synthetic */ Throwable apply(Throwable th, @Nullable Object obj) {
            return super.apply(th, obj);
        }

        @Override // java.util.function.BiPredicate
        public boolean test(Throwable th, @Nullable Object obj) {
            return this.b.test(th, obj);
        }
    }

    public static final class ResumeDropStrategy implements OnNextFailureStrategy {
        public final Predicate<Throwable> a;

        public ResumeDropStrategy(@Nullable Predicate<Throwable> predicate) {
            this.a = predicate;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Throwable] */
        @Override // reactor.core.publisher.OnNextFailureStrategy, java.util.function.BiFunction
        @Nullable
        public /* bridge */ /* synthetic */ Throwable apply(Throwable th, @Nullable Object obj) {
            return super.apply(th, obj);
        }

        @Override // reactor.core.publisher.OnNextFailureStrategy
        @Nullable
        public Throwable process(Throwable th, @Nullable Object obj, Context context) {
            Predicate<Throwable> predicate = this.a;
            if (predicate == null) {
                Exceptions.throwIfFatal(th);
            } else if (!predicate.test(th)) {
                Exceptions.throwIfFatal(th);
                return th;
            }
            if (obj != null) {
                try {
                    Operators.onNextDropped(obj, context);
                } catch (Throwable th2) {
                    return Exceptions.addSuppressed(th2, th);
                }
            }
            Operators.onErrorDropped(th, context);
            return null;
        }

        @Override // reactor.core.publisher.OnNextFailureStrategy
        @Nullable
        public /* bridge */ /* synthetic */ Throwable apply(Throwable th, @Nullable Object obj) {
            return super.apply(th, obj);
        }

        @Override // java.util.function.BiPredicate
        public boolean test(Throwable th, @Nullable Object obj) {
            Predicate<Throwable> predicate = this.a;
            return predicate == null || predicate.test(th);
        }
    }

    public static final class ResumeStrategy implements OnNextFailureStrategy {
        public final Predicate<Throwable> a;
        public final BiConsumer<Throwable, Object> b;

        public ResumeStrategy(@Nullable Predicate<Throwable> predicate, BiConsumer<Throwable, Object> biConsumer) {
            this.a = predicate;
            this.b = biConsumer;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Throwable] */
        @Override // reactor.core.publisher.OnNextFailureStrategy, java.util.function.BiFunction
        @Nullable
        public /* bridge */ /* synthetic */ Throwable apply(Throwable th, @Nullable Object obj) {
            return super.apply(th, obj);
        }

        @Override // reactor.core.publisher.OnNextFailureStrategy
        @Nullable
        public Throwable process(Throwable th, @Nullable Object obj, Context context) {
            Predicate<Throwable> predicate = this.a;
            if (predicate == null) {
                Exceptions.throwIfFatal(th);
            } else if (!predicate.test(th)) {
                Exceptions.throwIfFatal(th);
                return th;
            }
            try {
                this.b.accept(th, obj);
                return null;
            } catch (Throwable th2) {
                return Exceptions.addSuppressed(th2, th);
            }
        }

        @Override // reactor.core.publisher.OnNextFailureStrategy
        @Nullable
        public /* bridge */ /* synthetic */ Throwable apply(Throwable th, @Nullable Object obj) {
            return super.apply(th, obj);
        }

        @Override // java.util.function.BiPredicate
        public boolean test(Throwable th, @Nullable Object obj) {
            Predicate<Throwable> predicate = this.a;
            return predicate == null || predicate.test(th);
        }
    }

    static OnNextFailureStrategy a(BiConsumer<Throwable, Object> biConsumer) {
        return new ResumeStrategy(null, biConsumer);
    }

    static OnNextFailureStrategy b(Predicate<Throwable> predicate, BiConsumer<Throwable, Object> biConsumer) {
        return new ResumeStrategy(predicate, biConsumer);
    }

    static OnNextFailureStrategy stop() {
        return D8;
    }

    @Nullable
    Throwable process(Throwable th, @Nullable Object obj, Context context);

    boolean test(Throwable th, @Nullable Object obj);

    @Override // java.util.function.BiFunction
    @Nullable
    default Throwable apply(Throwable th, @Nullable Object obj) {
        return process(th, obj, Context.empty());
    }
}
