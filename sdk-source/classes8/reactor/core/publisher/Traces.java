package reactor.core.publisher;

import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import sun.misc.JavaLangAccess;
import sun.misc.SharedSecrets;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class Traces {
    public static final boolean a = Boolean.parseBoolean(System.getProperty("reactor.trace.assembly.fullstacktrace", "false"));
    public static Supplier<Supplier<String>> b = (Supplier) Stream.of((Object[]) new String[]{Traces.class.getName() + "$StackWalkerCallSiteSupplierFactory", Traces.class.getName() + "$SharedSecretsCallSiteSupplierFactory", Traces.class.getName() + "$ExceptionCallSiteSupplierFactory"}).flatMap(new Function() { // from class: reactor.core.publisher.x5
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Traces.h((String) obj);
        }
    }).findFirst().orElseThrow(new Supplier() { // from class: reactor.core.publisher.y5
        @Override // java.util.function.Supplier
        public final Object get() {
            return Traces.i();
        }
    });

    public static class ExceptionCallSiteSupplierFactory implements Supplier<Supplier<String>> {

        public static class TracingException extends Throwable implements Supplier<String> {
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public String get() {
                StackTraceElement[] stackTrace = getStackTrace();
                StackTraceElement stackTraceElement = null;
                for (int i = 2; i < stackTrace.length; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i];
                    String className = stackTraceElement2.getClassName();
                    if (Traces.f(className)) {
                        StringBuilder sb = new StringBuilder();
                        if (stackTraceElement != null) {
                            sb.append("\t");
                            sb.append(stackTraceElement.toString());
                            sb.append("\n");
                        }
                        sb.append("\t");
                        sb.append(stackTraceElement2.toString());
                        sb.append("\n");
                        return sb.toString();
                    }
                    boolean z = Traces.a;
                    if (z || stackTraceElement2.getLineNumber() > 1) {
                        String str = className + "." + stackTraceElement2.getMethodName();
                        if (z || !Traces.j(str)) {
                            stackTraceElement = stackTraceElement2;
                        }
                    }
                }
                return "";
            }
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Supplier<String> get() {
            return new TracingException();
        }
    }

    public static class SharedSecretsCallSiteSupplierFactory implements Supplier<Supplier<String>> {

        public static class TracingException extends Throwable implements Supplier<String> {
            public static final JavaLangAccess a = SharedSecrets.getJavaLangAccess();

            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public String get() {
                int stackTraceDepth = a.getStackTraceDepth(this);
                StackTraceElement stackTraceElement = null;
                for (int i = 2; i < stackTraceDepth; i++) {
                    StackTraceElement stackTraceElement2 = a.getStackTraceElement(this, i);
                    String className = stackTraceElement2.getClassName();
                    if (Traces.f(className)) {
                        StringBuilder sb = new StringBuilder();
                        if (stackTraceElement != null) {
                            sb.append("\t");
                            sb.append(stackTraceElement.toString());
                            sb.append("\n");
                        }
                        sb.append("\t");
                        sb.append(stackTraceElement2.toString());
                        sb.append("\n");
                        return sb.toString();
                    }
                    boolean z = Traces.a;
                    if (z || stackTraceElement2.getLineNumber() > 1) {
                        String str = className + "." + stackTraceElement2.getMethodName();
                        if (z || !Traces.j(str)) {
                            stackTraceElement = stackTraceElement2;
                        }
                    }
                }
                return "";
            }
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Supplier<String> get() {
            return new TracingException();
        }
    }

    public static final class StackWalkerCallSiteSupplierFactory implements Supplier<Supplier<String>> {
        static {
            StackWalker.getInstance();
        }

        public static /* synthetic */ StackWalker.StackFrame[] f(Stream stream) {
            StackWalker.StackFrame[] stackFrameArr = new StackWalker.StackFrame[10];
            Iterator it = stream.iterator();
            it.next();
            int i = 0;
            while (it.hasNext()) {
                StackWalker.StackFrame stackFrameA = c6.a(it.next());
                if (i >= 10) {
                    return new StackWalker.StackFrame[0];
                }
                int i2 = i + 1;
                stackFrameArr[i] = stackFrameA;
                if (Traces.f(stackFrameA.getClassName())) {
                    i = i2;
                    break;
                }
                i = i2;
            }
            StackWalker.StackFrame[] stackFrameArr2 = new StackWalker.StackFrame[i];
            System.arraycopy(stackFrameArr, 0, stackFrameArr2, 0, i);
            return stackFrameArr2;
        }

        public static /* synthetic */ String g() {
            return "";
        }

        public static /* synthetic */ String h(StackWalker.StackFrame[] stackFrameArr) {
            return "\t" + stackFrameArr[0].toString() + "\n";
        }

        public static /* synthetic */ String i(StackWalker.StackFrame[] stackFrameArr) {
            StringBuilder sb = new StringBuilder();
            for (int length = stackFrameArr.length - 2; length > 0; length--) {
                StackWalker.StackFrame stackFrame = stackFrameArr[length];
                if (!Traces.a) {
                    if (!stackFrame.isNativeMethod()) {
                        if (Traces.j(stackFrame.getClassName() + "." + stackFrame.getMethodName())) {
                        }
                    }
                }
                sb.append("\t");
                sb.append(stackFrame.toString());
                sb.append("\n");
            }
            sb.append("\t");
            sb.append(stackFrameArr[stackFrameArr.length - 1].toString());
            sb.append("\n");
            return sb.toString();
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Supplier<String> get() {
            final StackWalker.StackFrame[] stackFrameArr = (StackWalker.StackFrame[]) StackWalker.getInstance().walk(new Function() { // from class: reactor.core.publisher.g6
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Traces.StackWalkerCallSiteSupplierFactory.f((Stream) obj);
                }
            });
            if (stackFrameArr.length == 0) {
                return new Supplier() { // from class: reactor.core.publisher.h6
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return Traces.StackWalkerCallSiteSupplierFactory.g();
                    }
                };
            }
            return stackFrameArr.length == 1 ? new Supplier() { // from class: reactor.core.publisher.i6
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Traces.StackWalkerCallSiteSupplierFactory.h(stackFrameArr);
                }
            } : new Supplier() { // from class: reactor.core.publisher.j6
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Traces.StackWalkerCallSiteSupplierFactory.i(stackFrameArr);
                }
            };
        }
    }

    public static String d(String str) {
        String[] strArrE = e(str);
        return strArrE.length != 0 ? String.join(" ⇢ ", strArrE) : "[no operator assembly information]";
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    public static String[] e(String str) {
        String strSubstring;
        String strReplaceFirst;
        int iIndexOf;
        List list = (List) Stream.of((Object[]) str.split("\n")).map(new com.azure.core.util.e()).filter(new Predicate() { // from class: reactor.core.publisher.z5
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Traces.g((String) obj);
            }
        }).collect(Collectors.toList());
        if (list.isEmpty()) {
            return new String[0];
        }
        int i = 0;
        while (i < list.size() && !f((String) list.get(i))) {
            i++;
        }
        if (i != 0) {
            if (i == list.size()) {
                strReplaceFirst = ((String) list.get(i - 1)).replaceFirst("reactor.core.publisher.", "");
            } else {
                strSubstring = (String) list.get(i - 1);
                strReplaceFirst = (String) list.get(i);
            }
            if (strSubstring.isEmpty()) {
                return new String[]{strReplaceFirst};
            }
            iIndexOf = strSubstring.indexOf(40);
            if (iIndexOf > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            return new String[]{strSubstring.replaceFirst("reactor.core.publisher.", ""), "at " + strReplaceFirst};
        }
        strReplaceFirst = (String) list.get(0);
        strSubstring = "";
        if (strSubstring.isEmpty()) {
            return new String[]{strReplaceFirst};
        }
        iIndexOf = strSubstring.indexOf(40);
        if (iIndexOf > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        return new String[]{strSubstring.replaceFirst("reactor.core.publisher.", ""), "at " + strReplaceFirst};
    }

    public static boolean f(String str) {
        return !str.startsWith("reactor.core.publisher") || str.contains("Test");
    }

    public static /* synthetic */ boolean g(String str) {
        return !str.isEmpty();
    }

    public static /* synthetic */ Stream h(String str) {
        try {
            return Stream.of((Supplier) Class.forName(str).getDeclaredConstructor(null).newInstance(null));
        } catch (LinkageError unused) {
            return Stream.empty();
        } catch (Throwable unused2) {
            return Stream.empty();
        }
    }

    public static /* synthetic */ IllegalStateException i() {
        return new IllegalStateException("Valid strategy not found");
    }

    public static boolean j(String str) {
        return str.startsWith("java.util.function") || str.startsWith("reactor.core.publisher.Mono.onAssembly") || str.equals("reactor.core.publisher.Mono.onAssembly") || str.equals("reactor.core.publisher.Flux.onAssembly") || str.equals("reactor.core.publisher.ParallelFlux.onAssembly") || str.startsWith("reactor.core.publisher.SignalLogger") || str.startsWith("reactor.core.publisher.FluxOnAssembly") || str.startsWith("reactor.core.publisher.MonoOnAssembly.") || str.startsWith("reactor.core.publisher.MonoCallableOnAssembly.") || str.startsWith("reactor.core.publisher.FluxCallableOnAssembly.") || str.startsWith("reactor.core.publisher.Hooks") || str.startsWith("sun.reflect") || str.startsWith("java.util.concurrent.ThreadPoolExecutor") || str.startsWith("java.lang.reflect");
    }
}
