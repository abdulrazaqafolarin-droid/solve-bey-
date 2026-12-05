package com.azure.core.implementation.jackson;

import com.azure.core.implementation.SemanticVersion;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.fasterxml.jackson.core.json.PackageVersion;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JacksonVersion {
    public static final SemanticVersion a = SemanticVersion.parse("2.10.0");
    public static final String b = CoreUtils.getProperties("azure-core.properties").getOrDefault("version", "unknown");
    public static final ClientLogger c = new ClientLogger((Class<?>) JacksonVersion.class);
    public static final String d;

    static {
        SemanticVersion semanticVersionCreateInvalid;
        SemanticVersion semanticVersion = SemanticVersion.parse(PackageVersion.VERSION.toString());
        SemanticVersion semanticVersion2 = SemanticVersion.parse(com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION.toString());
        SemanticVersion semanticVersion3 = SemanticVersion.parse(com.fasterxml.jackson.datatype.jsr310.PackageVersion.VERSION.toString());
        try {
            semanticVersionCreateInvalid = SemanticVersion.parse(Class.forName("com.fasterxml.jackson.dataformat.xml.PackageVersion").getDeclaredField("VERSION").get(null).toString());
        } catch (ReflectiveOperationException unused) {
            semanticVersionCreateInvalid = SemanticVersion.createInvalid();
        }
        d(semanticVersion, "jackson-core");
        d(semanticVersion2, "jackson-databind");
        d(semanticVersionCreateInvalid, "jackson-dataformat-xml");
        d(semanticVersion3, "jackson-datatype-jsr310");
        String str = "Package versions: jackson-core=" + semanticVersion.getVersionString() + ", jackson-databind=" + semanticVersion2.getVersionString() + ", jackson-dataformat-xml=" + semanticVersionCreateInvalid.getVersionString() + ", jackson-datatype-jsr310=" + semanticVersion3.getVersionString() + ", azure-core=" + b + ", Troubleshooting version conflicts: https://aka.ms/azsdk/java/dependency/troubleshoot";
        d = str;
        c.info(str);
    }

    public static void d(final SemanticVersion semanticVersion, final String str) {
        if (!semanticVersion.isValid()) {
            c.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.jackson.z
                @Override // java.util.function.Supplier
                public final Object get() {
                    return JacksonVersion.f(str);
                }
            });
            return;
        }
        if (semanticVersion.compareTo(a) < 0) {
            c.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.implementation.jackson.a0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return JacksonVersion.g(semanticVersion, str);
                }
            });
        }
        if (semanticVersion.getMajorVersion() > 2) {
            c.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.implementation.jackson.b0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return JacksonVersion.h(semanticVersion, str);
                }
            });
        }
    }

    public static String e() {
        return d;
    }

    public static /* synthetic */ String f(String str) {
        return "Could not find version of '" + str + "'.";
    }

    public static /* synthetic */ String g(SemanticVersion semanticVersion, String str) {
        return "Version '" + semanticVersion + "' of package '" + str + "' is not supported (older than earliest supported version - '" + a + "'). It may result in runtime exceptions during serialization. Please consider updating Jackson to one of the supported versions https://aka.ms/azsdk/java/dependency/troubleshoot";
    }

    public static /* synthetic */ String h(SemanticVersion semanticVersion, String str) {
        return "Major version '" + semanticVersion + "' of package '" + str + "' is newer than latest supported version - '2'. It may result in runtime exceptions during serialization.";
    }
}
