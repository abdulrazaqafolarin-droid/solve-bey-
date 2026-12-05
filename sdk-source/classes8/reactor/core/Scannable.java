package reactor.core;

import com.azure.core.implementation.http.rest.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Spliterators;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import reactor.util.annotation.Nullable;
import reactor.util.function.Tuple2;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@FunctionalInterface
public interface Scannable {
    public static final Pattern OPERATOR_NAME_UNRELATED_WORDS_PATTERN = Pattern.compile("Parallel|Flux|Mono|Publisher|Subscriber|Fuseable|Operator|Conditional");

    public static class Attr<T> {
        public static final Attr<Scannable> ACTUAL = new Attr<>(null, new e());
        public static final Attr<Boolean> ACTUAL_METADATA;
        public static final Attr<Integer> BUFFERED;
        public static final Attr<Boolean> CANCELLED;
        public static final Attr<Integer> CAPACITY;
        public static final Attr<Boolean> DELAY_ERROR;
        public static final Attr<Throwable> ERROR;
        public static final Attr<Long> LARGE_BUFFERED;
        public static final Attr<String> LIFTER;
        public static final Attr<String> NAME;
        public static final Attr<Scannable> PARENT;
        public static final Attr<Integer> PREFETCH;
        public static final Attr<Long> REQUESTED_FROM_DOWNSTREAM;
        public static final Attr<Scannable> RUN_ON;
        public static final Attr<RunStyle> RUN_STYLE;
        public static final Attr<Stream<Tuple2<String, String>>> TAGS;
        public static final Attr<Boolean> TERMINATED;
        public static final Scannable c;
        public static final Scannable d;
        public final T a;
        public final Function<Object, ? extends T> b;

        public enum RunStyle {
            UNKNOWN,
            ASYNC,
            SYNC
        }

        static {
            Boolean bool = Boolean.FALSE;
            ACTUAL_METADATA = new Attr<>(bool);
            BUFFERED = new Attr<>(0);
            CAPACITY = new Attr<>(0);
            CANCELLED = new Attr<>(bool);
            DELAY_ERROR = new Attr<>(bool);
            ERROR = new Attr<>(null);
            LARGE_BUFFERED = new Attr<>(null);
            NAME = new Attr<>(null);
            PARENT = new Attr<>(null, new e());
            RUN_ON = new Attr<>(null, new e());
            PREFETCH = new Attr<>(0);
            REQUESTED_FROM_DOWNSTREAM = new Attr<>(0L);
            TERMINATED = new Attr<>(bool);
            TAGS = new Attr<>(null);
            RUN_STYLE = new Attr<>(RunStyle.UNKNOWN);
            LIFTER = new Attr<>(null);
            c = new Scannable() { // from class: reactor.core.Scannable.Attr.1
                @Override // reactor.core.Scannable
                public boolean isScanAvailable() {
                    return false;
                }

                @Override // reactor.core.Scannable
                public Object scanUnsafe(Attr attr) {
                    return null;
                }

                @Override // reactor.core.Scannable
                public String stepName() {
                    return "UNAVAILABLE_SCAN";
                }

                public String toString() {
                    return "UNAVAILABLE_SCAN";
                }
            };
            d = new Scannable() { // from class: reactor.core.Scannable.Attr.2
                @Override // reactor.core.Scannable
                public boolean isScanAvailable() {
                    return false;
                }

                @Override // reactor.core.Scannable
                public Object scanUnsafe(Attr attr) {
                    return null;
                }

                @Override // reactor.core.Scannable
                public String stepName() {
                    return "NULL_SCAN";
                }

                public String toString() {
                    return "NULL_SCAN";
                }
            };
        }

        public Attr(@Nullable T t) {
            this(t, null);
        }

        public static Stream<? extends Scannable> a(Scannable scannable, Attr<Scannable> attr) {
            Scannable scannableFrom = Scannable.from(scannable.scan(attr));
            return !scannableFrom.isScanAvailable() ? Stream.empty() : StreamSupport.stream(Spliterators.spliteratorUnknownSize(new Iterator<Scannable>(attr) { // from class: reactor.core.Scannable.Attr.3
                public Scannable a;
                public final /* synthetic */ Attr c;

                {
                    this.c = attr;
                    this.a = this.b;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Scannable next() {
                    Scannable scannable2 = this.a;
                    this.a = Scannable.from(scannable2.scan(this.c));
                    return scannable2;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    Scannable scannable2 = this.a;
                    return scannable2 != null && scannable2.isScanAvailable();
                }
            }, 0), false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        public T b(@Nullable Object obj) {
            if (obj == 0) {
                return null;
            }
            Function<Object, ? extends T> function = this.b;
            return function == null ? obj : function.apply(obj);
        }

        @Nullable
        public T defaultValue() {
            return this.a;
        }

        public Attr(@Nullable T t, @Nullable Function<Object, ? extends T> function) {
            this.a = t;
            this.b = function;
        }
    }

    static Scannable from(@Nullable Object obj) {
        if (obj == null) {
            return Attr.d;
        }
        return obj instanceof Scannable ? (Scannable) obj : Attr.c;
    }

    static /* synthetic */ String g(Scannable scannable) {
        return (String) scannable.scan(Attr.NAME);
    }

    static /* synthetic */ Stream h(Scannable scannable) {
        return (Stream) scannable.scan(Attr.TAGS);
    }

    default Stream<? extends Scannable> actuals() {
        return Attr.a(this, Attr.ACTUAL);
    }

    default Stream<? extends Scannable> inners() {
        return Stream.empty();
    }

    default boolean isScanAvailable() {
        return true;
    }

    default String name() {
        String str = (String) scan(Attr.NAME);
        return str != null ? str : (String) parents().map(new Function() { // from class: reactor.core.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Scannable.g((Scannable) obj);
            }
        }).filter(new i0()).findFirst().orElse(stepName());
    }

    default Stream<? extends Scannable> parents() {
        return Attr.a(this, Attr.PARENT);
    }

    @Nullable
    default <T> T scan(Attr<T> attr) {
        T tB = attr.b(scanUnsafe(attr));
        return tB == null ? attr.defaultValue() : tB;
    }

    default <T> T scanOrDefault(Attr<T> attr, T t) {
        T tB = attr.b(scanUnsafe(attr));
        if (tB != null) {
            return tB;
        }
        Objects.requireNonNull(t, "defaultValue");
        return t;
    }

    @Nullable
    Object scanUnsafe(Attr attr);

    default String stepName() {
        String name = getClass().getName();
        int iIndexOf = name.indexOf(36);
        if (iIndexOf != -1) {
            name = name.substring(0, iIndexOf);
        }
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            name = name.substring(iLastIndexOf + 1);
        }
        String strReplaceAll = OPERATOR_NAME_UNRELATED_WORDS_PATTERN.matcher(name).replaceAll("");
        if (strReplaceAll.isEmpty()) {
            return strReplaceAll;
        }
        return strReplaceAll.substring(0, 1).toLowerCase() + strReplaceAll.substring(1);
    }

    default Stream<String> steps() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) parents().collect(Collectors.toList()));
        Collections.reverse(arrayList);
        arrayList.add(this);
        arrayList.addAll((Collection) actuals().collect(Collectors.toList()));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i = 0;
        while (i < arrayList.size()) {
            Scannable scannable = (Scannable) arrayList.get(i);
            Scannable scannable2 = i < arrayList.size() + (-1) ? (Scannable) arrayList.get(i + 1) : null;
            if (scannable2 == null || !((Boolean) scannable2.scan(Attr.ACTUAL_METADATA)).booleanValue()) {
                arrayList2.add(scannable.stepName());
            } else {
                arrayList2.add(scannable2.stepName());
                i++;
            }
            i++;
        }
        return arrayList2.stream();
    }

    default Stream<Tuple2<String, String>> tags() {
        Stream streamFlatMap = parents().flatMap(new Function() { // from class: reactor.core.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Scannable.h((Scannable) obj);
            }
        });
        Stream stream = (Stream) scan(Attr.TAGS);
        return stream == null ? streamFlatMap : Stream.concat(stream, streamFlatMap);
    }
}
