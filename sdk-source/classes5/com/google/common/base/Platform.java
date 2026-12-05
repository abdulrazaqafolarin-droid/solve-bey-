package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
final class Platform {
    public static final PatternCompiler a = e();

    public static final class JdkPatternCompiler implements PatternCompiler {
        public JdkPatternCompiler() {
        }

        @Override // com.google.common.base.PatternCompiler
        public CommonPattern a(String str) {
            return new JdkPattern(Pattern.compile(str));
        }
    }

    public static CommonPattern a(String str) {
        Preconditions.checkNotNull(str);
        return a.a(str);
    }

    @CheckForNull
    public static String b(@CheckForNull String str) {
        if (h(str)) {
            return null;
        }
        return str;
    }

    public static String c(double d) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d));
    }

    public static <T extends Enum<T>> Optional<T> d(Class<T> cls, String str) {
        WeakReference<? extends Enum<?>> weakReference = Enums.a(cls).get(str);
        return weakReference == null ? Optional.absent() : Optional.of(cls.cast(weakReference.get()));
    }

    public static PatternCompiler e() {
        return new JdkPatternCompiler();
    }

    public static String f(@CheckForNull String str) {
        return str == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : str;
    }

    public static CharMatcher g(CharMatcher charMatcher) {
        return charMatcher.e();
    }

    public static boolean h(@CheckForNull String str) {
        return str == null || str.isEmpty();
    }
}
