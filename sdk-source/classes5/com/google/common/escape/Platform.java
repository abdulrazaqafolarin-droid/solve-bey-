package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
final class Platform {
    public static final ThreadLocal<char[]> a = new ThreadLocal<char[]>() { // from class: com.google.common.escape.Platform.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[UserMetadata.MAX_ATTRIBUTE_SIZE];
        }
    };

    public static char[] a() {
        char[] cArr = a.get();
        Objects.requireNonNull(cArr);
        return cArr;
    }
}
