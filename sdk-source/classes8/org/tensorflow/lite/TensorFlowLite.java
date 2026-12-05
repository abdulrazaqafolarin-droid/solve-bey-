package org.tensorflow.lite;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final class TensorFlowLite {
    public static final String[][] b;
    public static final Throwable c;
    public static final AtomicBoolean[] e;
    public static final Logger a = Logger.getLogger(TensorFlowLite.class.getName());
    public static volatile boolean d = false;

    /* JADX INFO: renamed from: org.tensorflow.lite.TensorFlowLite$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InterpreterApi.Options.TfLiteRuntime.values().length];
            a = iArr;
            try {
                iArr[InterpreterApi.Options.TfLiteRuntime.FROM_APPLICATION_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[InterpreterApi.Options.TfLiteRuntime.FROM_SYSTEM_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class PossiblyAvailableRuntime {
        public final InterpreterFactoryApi a;
        public final Exception b;

        public PossiblyAvailableRuntime(String str, String str2) {
            InterpreterFactoryApi interpreterFactoryApi;
            Exception e = null;
            try {
                Constructor<?> declaredConstructor = Class.forName(str + ".InterpreterFactoryImpl").getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                interpreterFactoryApi = (InterpreterFactoryApi) declaredConstructor.newInstance(null);
                try {
                    if (interpreterFactoryApi != null) {
                        TensorFlowLite.a.info(String.format("Found %s TF Lite runtime client in %s", str2, str));
                    } else {
                        TensorFlowLite.a.warning(String.format("Failed to construct TF Lite runtime client from %s", str));
                    }
                } catch (ClassNotFoundException e3) {
                    e = e3;
                    TensorFlowLite.a.info(String.format("Didn't find %s TF Lite runtime client in %s", str2, str));
                } catch (IllegalAccessException e4) {
                    e = e4;
                    TensorFlowLite.a.info(String.format("Didn't find %s TF Lite runtime client in %s", str2, str));
                } catch (IllegalArgumentException e5) {
                    e = e5;
                    TensorFlowLite.a.info(String.format("Didn't find %s TF Lite runtime client in %s", str2, str));
                } catch (InstantiationException e6) {
                    e = e6;
                    TensorFlowLite.a.info(String.format("Didn't find %s TF Lite runtime client in %s", str2, str));
                } catch (NoSuchMethodException e7) {
                    e = e7;
                    TensorFlowLite.a.info(String.format("Didn't find %s TF Lite runtime client in %s", str2, str));
                } catch (SecurityException e8) {
                    e = e8;
                    TensorFlowLite.a.info(String.format("Didn't find %s TF Lite runtime client in %s", str2, str));
                } catch (InvocationTargetException e9) {
                    e = e9;
                    TensorFlowLite.a.info(String.format("Didn't find %s TF Lite runtime client in %s", str2, str));
                }
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e10) {
                interpreterFactoryApi = null;
                e = e10;
            }
            this.b = e;
            this.a = interpreterFactoryApi;
        }

        public Exception a() {
            return this.b;
        }

        public InterpreterFactoryApi b() {
            return this.a;
        }
    }

    public static class RuntimeFromApplication {
        public static final PossiblyAvailableRuntime a = new PossiblyAvailableRuntime("org.tensorflow.lite", "application");
    }

    public static class RuntimeFromSystem {
        public static final PossiblyAvailableRuntime a = new PossiblyAvailableRuntime("com.google.android.gms.tflite", "system");
    }

    static {
        String[][] strArr = {new String[]{"tensorflowlite_jni", "tensorflowlite_jni_stable"}, new String[]{"tensorflowlite_jni_gms_client"}};
        b = strArr;
        UnsatisfiedLinkError unsatisfiedLinkError = null;
        for (String[] strArr2 : strArr) {
            for (String str : strArr2) {
                try {
                    System.loadLibrary(str);
                    a.info("Loaded native library: " + str);
                    break;
                } catch (UnsatisfiedLinkError e3) {
                    a.info("Didn't load native library: " + str);
                    if (unsatisfiedLinkError == null) {
                        unsatisfiedLinkError = e3;
                    } else {
                        unsatisfiedLinkError.addSuppressed(e3);
                    }
                }
            }
        }
        c = unsatisfiedLinkError;
        e = new AtomicBoolean[InterpreterApi.Options.TfLiteRuntime.values().length];
        for (int i = 0; i < InterpreterApi.Options.TfLiteRuntime.values().length; i++) {
            e[i] = new AtomicBoolean();
        }
    }

    public static InterpreterFactoryApi b(InterpreterApi.Options.TfLiteRuntime tfLiteRuntime) {
        return c(tfLiteRuntime, "org.tensorflow.lite.InterpreterApi.Options", "setRuntime");
    }

    public static InterpreterFactoryApi c(InterpreterApi.Options.TfLiteRuntime tfLiteRuntime, String str, String str2) {
        Exception excA;
        String str3;
        if (tfLiteRuntime == null) {
            tfLiteRuntime = InterpreterApi.Options.TfLiteRuntime.FROM_APPLICATION_ONLY;
        }
        InterpreterApi.Options.TfLiteRuntime tfLiteRuntime2 = InterpreterApi.Options.TfLiteRuntime.PREFER_SYSTEM_OVER_APPLICATION;
        if (tfLiteRuntime == tfLiteRuntime2 || tfLiteRuntime == InterpreterApi.Options.TfLiteRuntime.FROM_SYSTEM_ONLY) {
            PossiblyAvailableRuntime possiblyAvailableRuntime = RuntimeFromSystem.a;
            if (possiblyAvailableRuntime.b() != null) {
                if (!e[tfLiteRuntime.ordinal()].getAndSet(true)) {
                    a.info(String.format("TfLiteRuntime.%s: Using system TF Lite runtime client from com.google.android.gms", tfLiteRuntime.name()));
                }
                return possiblyAvailableRuntime.b();
            }
            excA = possiblyAvailableRuntime.a();
        } else {
            excA = null;
        }
        if (tfLiteRuntime == tfLiteRuntime2 || tfLiteRuntime == InterpreterApi.Options.TfLiteRuntime.FROM_APPLICATION_ONLY) {
            PossiblyAvailableRuntime possiblyAvailableRuntime2 = RuntimeFromApplication.a;
            if (possiblyAvailableRuntime2.b() != null) {
                if (!e[tfLiteRuntime.ordinal()].getAndSet(true)) {
                    a.info(String.format("TfLiteRuntime.%s: Using application TF Lite runtime client from org.tensorflow.lite", tfLiteRuntime.name()));
                }
                return possiblyAvailableRuntime2.b();
            }
            if (excA == null) {
                excA = possiblyAvailableRuntime2.a();
            } else if (excA.getSuppressed().length == 0) {
                excA.addSuppressed(possiblyAvailableRuntime2.a());
            }
        }
        int i = AnonymousClass1.a[tfLiteRuntime.ordinal()];
        if (i != 1) {
            str3 = i != 2 ? "You should declare a build dependency on org.tensorflow.lite:tensorflow-lite or com.google.android.gms:play-services-tflite-java" : String.format("You should declare a build dependency on com.google.android.gms:play-services-tflite-java, or call .%s with a value other than TfLiteRuntime.FROM_SYSTEM_ONLY  (see docs for %s#%s).", str2, str, str2);
        } else {
            str3 = String.format("You should declare a build dependency on org.tensorflow.lite:tensorflow-lite, or call .%s with a value other than TfLiteRuntime.FROM_APPLICATION_ONLY (see docs for %s#%s(TfLiteRuntime)).", str2, str, str2);
        }
        throw new IllegalStateException("Couldn't find TensorFlow Lite runtime's InterpreterFactoryImpl class -- make sure your app links in the right TensorFlow Lite runtime. " + str3, excA);
    }

    public static void init() {
        if (d) {
            return;
        }
        try {
            nativeDoNothing();
            d = true;
        } catch (UnsatisfiedLinkError e3) {
            Throwable th = c;
            if (th == null) {
                th = e3;
            }
            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("Failed to load native TensorFlow Lite methods. Check that the correct native libraries are present, and, if using a custom native library, have been properly loaded via System.loadLibrary():\n  " + th);
            unsatisfiedLinkError.initCause(e3);
            throw unsatisfiedLinkError;
        }
    }

    private static native void nativeDoNothing();

    public static String runtimeVersion(InterpreterApi.Options.TfLiteRuntime tfLiteRuntime) {
        return c(tfLiteRuntime, "org.tensorflow.lite.TensorFlowLite", "runtimeVersion").runtimeVersion();
    }

    public static String schemaVersion(InterpreterApi.Options.TfLiteRuntime tfLiteRuntime) {
        return c(tfLiteRuntime, "org.tensorflow.lite.TensorFlowLite", "schemaVersion").schemaVersion();
    }

    @Deprecated
    public static String version() {
        return schemaVersion();
    }

    public static String runtimeVersion() {
        return runtimeVersion(null);
    }

    public static String schemaVersion() {
        return schemaVersion(null);
    }
}
