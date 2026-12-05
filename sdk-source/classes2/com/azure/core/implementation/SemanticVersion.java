package com.azure.core.implementation;

import com.azure.core.util.CoreUtils;
import java.io.IOException;
import java.util.Objects;
import java.util.jar.JarFile;
import java.util.jar.Manifest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SemanticVersion implements Comparable<SemanticVersion> {
    public static final String UNKNOWN_VERSION = "unknown";
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public SemanticVersion(int i2, int i3, int i4, String str, String str2) {
        Objects.requireNonNull(str2, "'versionString' cannot be null.");
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = str;
        this.e = str2;
    }

    public static SemanticVersion a(String str) {
        return new SemanticVersion(-1, -1, -1, null, str);
    }

    public static SemanticVersion b(Class<?> cls) {
        Objects.requireNonNull(cls, "'clazz' cannot be null.");
        if (cls.getPackage() == null) {
            return createInvalid();
        }
        String implementationVersion = cls.getPackage().getImplementationVersion();
        if (implementationVersion != null) {
            return parse(implementationVersion);
        }
        try {
            JarFile jarFile = new JarFile(cls.getProtectionDomain().getCodeSource().getLocation().getFile());
            try {
                Manifest manifest = jarFile.getManifest();
                String value = manifest.getMainAttributes().getValue("Implementation-Version");
                if (value == null) {
                    value = manifest.getMainAttributes().getValue("Bundle-Version");
                }
                SemanticVersion semanticVersion = parse(value);
                jarFile.close();
                return semanticVersion;
            } catch (Throwable th) {
                try {
                    jarFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | SecurityException unused) {
            return createInvalid();
        }
    }

    public static SemanticVersion createInvalid() {
        return a("unknown");
    }

    public static SemanticVersion getPackageVersionForClass(String str) {
        try {
            return b(Class.forName(str));
        } catch (Exception unused) {
            return createInvalid();
        }
    }

    public static SemanticVersion parse(String str) {
        char cCharAt;
        Objects.requireNonNull(str, "'version' cannot be null.");
        int iIndexOf = str.indexOf(46);
        if (iIndexOf < 0) {
            return a(str);
        }
        int i2 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(46, i2);
        if (iIndexOf2 < 0) {
            return a(str);
        }
        int i3 = iIndexOf2 + 1;
        int i4 = i3;
        while (i4 < str.length() && (cCharAt = str.charAt(i4)) != '.' && cCharAt != '-' && cCharAt != '+') {
            i4++;
        }
        int iIndexOf3 = str.indexOf(43, i4);
        if (iIndexOf3 < 0) {
            iIndexOf3 = str.length();
        }
        try {
            return new SemanticVersion(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(i2, iIndexOf2)), Integer.parseInt(str.substring(i3, i4)), i4 == iIndexOf3 ? "" : str.substring(i4 + 1, iIndexOf3), str);
        } catch (NumberFormatException unused) {
            return a(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SemanticVersion) {
            return this.e.equals(((SemanticVersion) obj).e);
        }
        return false;
    }

    public int getMajorVersion() {
        return this.a;
    }

    public String getVersionString() {
        return this.e;
    }

    public int hashCode() {
        return this.e.hashCode();
    }

    public boolean isValid() {
        return this.a >= 0;
    }

    public String toString() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public int compareTo(SemanticVersion semanticVersion) {
        if (this == semanticVersion) {
            return 0;
        }
        if (semanticVersion == null) {
            return -1;
        }
        int i2 = this.a;
        int i3 = semanticVersion.a;
        if (i2 != i3) {
            return i2 > i3 ? 1 : -1;
        }
        int i4 = this.b;
        int i5 = semanticVersion.b;
        if (i4 != i5) {
            return i4 > i5 ? 1 : -1;
        }
        int i6 = this.c;
        int i7 = semanticVersion.c;
        if (i6 != i7) {
            return i6 > i7 ? 1 : -1;
        }
        if (CoreUtils.isNullOrEmpty(this.d)) {
            return !CoreUtils.isNullOrEmpty(semanticVersion.d) ? 1 : 0;
        }
        if (CoreUtils.isNullOrEmpty(semanticVersion.d)) {
            return -1;
        }
        return this.d.compareTo(semanticVersion.d);
    }
}
