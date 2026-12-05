package cn.jiguang.ar;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class i {
    private static final String a = k.b(new byte[]{77, 85});
    private static final String b = k.b(new byte[]{84, 115, 100, 81});
    private static final String c = k.b(new byte[]{101, 116, 83, 80, 43, 61, 32, 99, 1});
    private static final String d = s.d;
    private static final String e = s.e;

    public static class a {
        public final byte[] a;
        public final byte[] b;
        public final String c;

        public a(byte[] bArr, String str, byte[] bArr2) {
            this.a = bArr;
            this.c = str;
            this.b = bArr2;
        }
    }

    public static KeyPair a() {
        return a(c);
    }

    public static PublicKey b(String str) {
        if (str == null || str.isEmpty()) {
            cn.jiguang.r.f.i("ECCUtils", "Public key string cannot be null or empty");
            return null;
        }
        try {
            return KeyFactory.getInstance(a).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
        } catch (Throwable th) {
            cn.jiguang.r.f.b("ECCUtils", "Failed to restore public key from Base64: " + th.getMessage(), th);
            return null;
        }
    }

    public static a c(String str) {
        try {
            KeyPair keyPairA = a();
            if (keyPairA == null) {
                cn.jiguang.r.f.i("ECCUtils", "Failed to generate temporary key pair");
                return null;
            }
            PrivateKey privateKey = keyPairA.getPrivate();
            byte[] encoded = keyPairA.getPublic().getEncoded();
            String strEncodeToString = Base64.encodeToString(encoded, 2);
            PublicKey publicKeyB = b(str);
            if (publicKeyB == null) {
                cn.jiguang.r.f.i("ECCUtils", "Failed to restore public key from Base64");
                return null;
            }
            byte[] bArrA = a(privateKey, publicKeyB);
            if (bArrA == null) {
                return null;
            }
            return new a(bArrA, strEncodeToString, encoded);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static KeyPair a(String str) {
        if (str == null || str.isEmpty()) {
            cn.jiguang.r.f.i("ECCUtils", "Curve name cannot be null or empty");
            return null;
        }
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(a);
            keyPairGenerator.initialize(new ECGenParameterSpec(str), new SecureRandom());
            return keyPairGenerator.generateKeyPair();
        } catch (Throwable th) {
            cn.jiguang.r.f.b("ECCUtils", "Failed to generate ECC key pair: " + th.getMessage(), th);
            return null;
        }
    }

    public static byte[] a(PrivateKey privateKey, PublicKey publicKey) {
        if (privateKey == null || publicKey == null) {
            cn.jiguang.r.f.i("ECCUtils", "Private key and public key cannot be null");
            return null;
        }
        try {
            KeyAgreement keyAgreement = KeyAgreement.getInstance(b);
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(publicKey, true);
            return keyAgreement.generateSecret();
        } catch (Throwable th) {
            cn.jiguang.r.f.b("ECCUtils", "Failed to generate shared secret: " + th.getMessage(), th);
            return null;
        }
    }
}
