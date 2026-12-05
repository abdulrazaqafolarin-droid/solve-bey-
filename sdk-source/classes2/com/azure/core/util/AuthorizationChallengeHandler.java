package com.azure.core.util;

import com.adjust.sdk.Constants;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AuthorizationChallengeHandler {
    public static final String AUTHENTICATION_INFO = "Authentication-Info";
    public static final String AUTHORIZATION = "Authorization";
    public static final String PROXY_AUTHENTICATE = "Proxy-Authenticate";
    public static final String PROXY_AUTHENTICATION_INFO = "Proxy-Authentication-Info";
    public static final String PROXY_AUTHORIZATION = "Proxy-Authorization";
    public static final String WWW_AUTHENTICATE = "WWW-Authenticate";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f1243g = {"SHA-512-256", "SHA-512-256-SESS", Constants.SHA256, "SHA-256-SESS", "MD5", "MD5-SESS"};
    public final String a;
    public final String b;
    public final Map<String, AtomicInteger> c = new ConcurrentHashMap();
    public final AtomicReference<String> d = new AtomicReference<>();
    public final AtomicReference<ConcurrentHashMap<String, String>> e = new AtomicReference<>();
    public final SecureRandom f = new SecureRandom();

    public AuthorizationChallengeHandler(String str, String str2) {
        Objects.requireNonNull(str, "'username' cannot be null.");
        this.a = str;
        Objects.requireNonNull(str2, "'password' cannot be null.");
        this.b = str2;
    }

    public static String g(String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, String str9, boolean z) {
        StringBuilder sb = new StringBuilder(512);
        sb.append("Digest ");
        sb.append("username=\"");
        sb.append(str);
        sb.append("\", ");
        sb.append("realm=\"");
        sb.append(str2);
        sb.append("\", ");
        sb.append("nonce=\"");
        sb.append(str5);
        sb.append("\", ");
        sb.append("uri=\"");
        sb.append(str3);
        sb.append("\", ");
        sb.append("response=\"");
        sb.append(str8);
        sb.append("\"");
        if (!CoreUtils.isNullOrEmpty(str4)) {
            sb.append(", algorithm=");
            sb.append(str4);
        }
        if (!CoreUtils.isNullOrEmpty(str6)) {
            sb.append(", cnonce=\"");
            sb.append(str6);
            sb.append("\"");
        }
        if (!CoreUtils.isNullOrEmpty(str9)) {
            sb.append(", opaque=\"");
            sb.append(str9);
            sb.append("\"");
        }
        if (!CoreUtils.isNullOrEmpty(str7)) {
            sb.append(", qop=");
            sb.append(str7);
            sb.append(", nc=");
            sb.append(String.format("%08X", Integer.valueOf(i2)));
        }
        if (z) {
            sb.append(", userhash=true");
        }
        return sb.toString();
    }

    public static String h(Function<byte[], byte[]> function, String str, String str2, String str3) {
        return CoreUtils.bytesToHexString(function.apply((str + ":" + str2 + ":" + str3).getBytes(StandardCharsets.UTF_8)));
    }

    public static String i(Function<byte[], byte[]> function, String str, String str2, String str3, String str4, String str5) {
        return CoreUtils.bytesToHexString(function.apply((h(function, str, str2, str3) + ":" + str4 + ":" + str5).getBytes(StandardCharsets.UTF_8)));
    }

    public static String j(Function<byte[], byte[]> function, String str, String str2, byte[] bArr) {
        return CoreUtils.bytesToHexString(function.apply((str + ":" + str2 + ":" + CoreUtils.bytesToHexString(function.apply(bArr))).getBytes(StandardCharsets.UTF_8)));
    }

    public static String k(Function<byte[], byte[]> function, String str, String str2) {
        return CoreUtils.bytesToHexString(function.apply((str + ":" + str2).getBytes(StandardCharsets.UTF_8)));
    }

    public static String l(Function<byte[], byte[]> function, String str, String str2, int i2, String str3, String str4, String str5) {
        return CoreUtils.bytesToHexString(function.apply((str + ":" + str2 + ":" + String.format("%08X", Integer.valueOf(i2)) + ":" + str3 + ":" + str4 + ":" + str5).getBytes(StandardCharsets.UTF_8)));
    }

    public static String m(Function<byte[], byte[]> function, String str, String str2, String str3) {
        return CoreUtils.bytesToHexString(function.apply((str + ":" + str2 + ":" + str3).getBytes(StandardCharsets.UTF_8)));
    }

    public static String n(Function<byte[], byte[]> function, String str, String str2) {
        return CoreUtils.bytesToHexString(function.apply((str + ":" + str2).getBytes(StandardCharsets.UTF_8)));
    }

    public static Map<String, String> parseAuthenticationOrAuthorizationHeader(String str) {
        if (CoreUtils.isNullOrEmpty(str)) {
            return Collections.emptyMap();
        }
        if (str.startsWith("Basic ") || str.startsWith("Digest ")) {
            str = str.split(" ", 2)[1];
        }
        return (Map) Stream.of((Object[]) str.split(",")).map(new Function() { // from class: com.azure.core.util.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((String) obj).trim();
            }
        }).map(new Function() { // from class: com.azure.core.util.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AuthorizationChallengeHandler.v((String) obj);
            }
        }).collect(Collectors.toMap(new Function() { // from class: com.azure.core.util.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AuthorizationChallengeHandler.w((String[]) obj);
            }
        }, new Function() { // from class: com.azure.core.util.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AuthorizationChallengeHandler.x((String[]) obj);
            }
        }));
    }

    public static Function<byte[], byte[]> q(String str) {
        if (str.endsWith("-SESS")) {
            str = str.substring(0, str.length() - 5);
        }
        try {
            if ("SHA-512-256".equals(str)) {
                final MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
                return new Function() { // from class: com.azure.core.util.a
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return AuthorizationChallengeHandler.t(messageDigest, (byte[]) obj);
                    }
                };
            }
            final MessageDigest messageDigest2 = MessageDigest.getInstance(str);
            Objects.requireNonNull(messageDigest2);
            return new Function() { // from class: com.azure.core.util.b
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return messageDigest2.digest((byte[]) obj);
                }
            };
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static /* synthetic */ byte[] t(MessageDigest messageDigest, byte[] bArr) {
        return Arrays.copyOf(messageDigest.digest(bArr), 32);
    }

    public static /* synthetic */ AtomicInteger u(String str, AtomicInteger atomicInteger) {
        if (atomicInteger == null) {
            return new AtomicInteger(1);
        }
        atomicInteger.incrementAndGet();
        return atomicInteger;
    }

    public static /* synthetic */ String[] v(String str) {
        return str.split("=", 2);
    }

    public static /* synthetic */ String w(String[] strArr) {
        return strArr[0].toLowerCase(Locale.ROOT);
    }

    public static /* synthetic */ String x(String[] strArr) {
        return strArr[1].replace("\"", "");
    }

    public static /* synthetic */ String y(Map map) {
        String str = (String) map.get("algorithm");
        return str == null ? "MD5" : str.toUpperCase(Locale.ROOT);
    }

    public static Map<String, List<Map<String, String>>> z(List<Map<String, String>> list) {
        return (Map) list.stream().collect(Collectors.groupingBy(new Function() { // from class: com.azure.core.util.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AuthorizationChallengeHandler.y((Map) obj);
            }
        }));
    }

    public final String attemptToPipelineAuthorization(String str, String str2, Supplier<byte[]> supplier) {
        String str3 = this.d.get();
        if (!"Digest ".equals(str3)) {
            if ("Basic ".equals(str3)) {
                return handleBasic();
            }
            return null;
        }
        HashMap map = new HashMap(this.e.get());
        String str4 = map.get("algorithm");
        if (str4 == null) {
            str4 = "MD5";
        }
        String str5 = str4;
        return o(str, str2, map, str5, supplier, q(str5));
    }

    public final void consumeAuthenticationInfoHeader(Map<String, String> map) {
        if (!CoreUtils.isNullOrEmpty(map) && map.containsKey("nextnonce")) {
            this.e.get().put("nonce", map.get("nextnonce"));
        }
    }

    public final String handleBasic() {
        this.d.set("Basic ");
        return "Basic " + Base64.getEncoder().encodeToString((this.a + ":" + this.b).getBytes(StandardCharsets.UTF_8));
    }

    public final String handleDigest(String str, String str2, List<Map<String, String>> list, Supplier<byte[]> supplier) {
        Function<byte[], byte[]> functionQ;
        this.d.set("Digest ");
        Map<String, List<Map<String, String>>> mapZ = z(list);
        for (String str3 : f1243g) {
            if (mapZ.containsKey(str3) && (functionQ = q(str3)) != null) {
                ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>(mapZ.get(str3).get(0));
                this.e.set(concurrentHashMap);
                return o(str, str2, concurrentHashMap, str3, supplier, functionQ);
            }
        }
        return null;
    }

    public final String o(String str, String str2, Map<String, String> map, String str3, Supplier<byte[]> supplier, Function<byte[], byte[]> function) {
        int iR;
        String strP;
        String str4 = map.get("realm");
        String str5 = map.get("nonce");
        String strS = s(map.get("qop"));
        String str6 = map.get("opaque");
        boolean z = Boolean.parseBoolean(map.get("userhash"));
        if ("auth".equals(strS) || "auth-int".equals(strS)) {
            String strP2 = p();
            iR = r(map);
            strP = strP2;
        } else {
            strP = str3.endsWith("-SESS") ? p() : null;
            iR = 0;
        }
        String strI = str3.endsWith("-SESS") ? i(function, this.a, str4, this.b, str5, strP) : h(function, this.a, str4, this.b);
        String strJ = r10.equals(strS) ? j(function, str, str2, supplier.get()) : k(function, str, str2);
        String strL = ("auth".equals(strS) || "auth-int".equals(strS)) ? l(function, strI, str5, iR, strP, strS, strJ) : m(function, strI, str5, strJ);
        String strN = this.a;
        if (z) {
            strN = n(function, strN, str4);
        }
        return g(strN, str4, str2, str3, str5, iR, strP, strS, strL, str6, z);
    }

    public String p() {
        byte[] bArr = new byte[16];
        this.f.nextBytes(bArr);
        return CoreUtils.bytesToHexString(bArr);
    }

    public final int r(Map<String, String> map) {
        return this.c.compute(map.get("nonce"), new BiFunction() { // from class: com.azure.core.util.d
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return AuthorizationChallengeHandler.u((String) obj, (AtomicInteger) obj2);
            }
        }).get();
    }

    public final String s(String str) {
        if (CoreUtils.isNullOrEmpty(str)) {
            return null;
        }
        if (str.equalsIgnoreCase("auth")) {
            return "auth";
        }
        if (str.equalsIgnoreCase("auth-int")) {
            return "auth-int";
        }
        return null;
    }
}
