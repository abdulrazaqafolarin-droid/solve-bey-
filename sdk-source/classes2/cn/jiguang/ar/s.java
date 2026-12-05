package cn.jiguang.ar;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class s {
    public static final String a = k.b(new byte[]{91, 85, 5});
    public static final String b = k.b(new byte[]{99, 104, 88, 37, 39});
    public static final String c = k.b(new byte[]{74, 64, 87, 60, 2, 21, 47});
    public static final String d = k.b(new byte[]{87, 84, 99});
    public static final String e = k.b(new byte[]{73, 83, 66, 31, 99, 91, 75, 57, 65, 123, 99, 74, 61, 70, 112, 84, 68, 112, 102, 113});
    public static final String f = k.b(new byte[]{90, 69, 80, 31, 101, 90, 74, 57, 65, 123, 99, 74, 57, 70, 112, 84, 68, 112, 102, 113});

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal<Map<String, Cipher>> f66g = new ThreadLocal<Map<String, Cipher>>() { // from class: cn.jiguang.ar.s.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, Cipher> initialValue() {
            return new HashMap();
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, RSAPublicKey> f67h = new ConcurrentHashMap();

    public static class a {
        private static boolean e = true;
        private static boolean f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static volatile boolean f68g = false;
        private int a;
        private byte[] b;
        private byte[] c;
        private String d;

        private static SharedPreferences a(Context context) {
            if (context == null) {
                return null;
            }
            return context.getApplicationContext().getSharedPreferences("cn.jiguang.securekey_e_r", 0);
        }

        private static a b(Context context, String str, String str2, String str3) {
            if (str3 == null) {
                return null;
            }
            try {
                if (!e) {
                    return null;
                }
                i.a aVarC = i.c(str3);
                if (aVarC == null) {
                    cn.jiguang.r.f.c("SecureKey", "Failed to generate ECC shared secret, fallback to next encryption method");
                    return null;
                }
                byte[] bArr = aVarC.a;
                byte[] bytes = (str + str2).getBytes();
                byte[] bArr2 = new byte[bArr.length + bytes.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                System.arraycopy(bytes, 0, bArr2, bArr.length, bytes.length);
                byte[] bArrA = a(u.a(bArr2));
                a aVar = new a();
                aVar.a = 2;
                aVar.d = aVarC.c;
                aVar.c = bArrA;
                aVar.b = aVarC.b;
                return aVar;
            } catch (Throwable th) {
                e = false;
                c(context);
                cn.jiguang.r.f.b("SecureKey", "Exception in eccBody", th);
                return null;
            }
        }

        public String c() {
            return this.d;
        }

        public int d() {
            return this.a;
        }

        public String toString() {
            return "SecureKey{type=" + this.a + ", keyBody=" + Arrays.toString(this.b) + ", sha256Key=" + Arrays.toString(this.c) + ", randomKey='" + this.d + "'}";
        }

        private static a a(Context context, String str, String str2, String str3) {
            if (str3 == null) {
                return null;
            }
            try {
                if (!f) {
                    return null;
                }
                String strB = u.b(t.b(16));
                byte[] bArrA = a(u.e(strB + str + str2));
                a aVar = new a();
                byte[] bArrC = s.c(strB, str3, s.f);
                aVar.c = bArrA;
                aVar.d = strB;
                aVar.b = bArrC;
                aVar.a = 3;
                return aVar;
            } catch (Throwable th) {
                f = false;
                c(context);
                cn.jiguang.r.f.b("SecureKey", "Exception in rsaBody", th);
                return null;
            }
        }

        private static void b(Context context) {
            SharedPreferences sharedPreferencesA;
            if (f68g || (sharedPreferencesA = a(context)) == null) {
                return;
            }
            e = sharedPreferencesA.getBoolean("sk_is_ecc", true);
            f = sharedPreferencesA.getBoolean("sk_is_rsa", true);
            f68g = true;
        }

        private static void c(Context context) {
            SharedPreferences sharedPreferencesA = a(context);
            if (sharedPreferencesA == null) {
                return;
            }
            sharedPreferencesA.edit().putBoolean("sk_is_ecc", e).putBoolean("sk_is_rsa", f).apply();
        }

        public static a a(Context context, String str, String str2, String str3, String str4, boolean z) {
            if (str2 == null) {
                str2 = "";
            }
            try {
                b(context);
                if (!z) {
                    return a(str, str2);
                }
                if (cn.jiguang.t.g.a()) {
                    a aVarB = b(context, str, str2, str3);
                    if (aVarB != null) {
                        return aVarB;
                    }
                } else {
                    cn.jiguang.r.f.c("SecureKey", "ECC encryption is not forced");
                }
                a aVarA = a(context, str, str2, str4);
                return aVarA != null ? aVarA : a(str, str2);
            } catch (Throwable th) {
                cn.jiguang.r.f.b("SecureKey", "Exception in encryptReportData", th);
                return null;
            }
        }

        public byte[] b() {
            return this.c;
        }

        private static a a(String str, String str2) {
            try {
                String strB = u.b(t.b(16));
                byte[] bArrA = a(u.e(strB + str + str2));
                a aVar = new a();
                aVar.a = 1;
                aVar.d = strB;
                aVar.c = bArrA;
                aVar.b = strB.getBytes();
                return aVar;
            } catch (Throwable th) {
                cn.jiguang.r.f.b("SecureKey", "Exception in aesBody", th);
                return null;
            }
        }

        public static void a(Context context, int i2) {
            if (i2 == 2) {
                e = false;
            } else if (i2 == 3) {
                f = false;
            }
            c(context);
        }

        public byte[] a() {
            return this.b;
        }

        private static byte[] a(byte[] bArr) {
            return u.b(bArr).toLowerCase().substring(0, 32).getBytes();
        }
    }

    public static int a() {
        return Math.abs(new SecureRandom().nextInt()) & 16777215;
    }

    public static String b(String str, String str2) {
        try {
            return new String(a(str, str2, str2));
        } catch (Exception unused) {
            cn.jiguang.r.f.i("", "Unexpected - failed to AES decrypt.");
            return "";
        }
    }

    private static byte[] c(String str, String str2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[str.length()];
        byte[] bytes = str.substring(0, str.length() / 2).getBytes(str2);
        byte[] bytes2 = str.substring(str.length() / 2).getBytes(str2);
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
        return bArr;
    }

    private static <T> T a(Class<T> cls, Object[] objArr, Class<?>[] clsArr) {
        return cls.getConstructor(clsArr).newInstance(objArr);
    }

    public static String b(String str, String str2, String str3) {
        return new String(Base64.encode(a(str, b(str2), str3), 2), "UTF-8");
    }

    public static byte[] c(String str, String str2, String str3) {
        return a(str, b(str2), str3);
    }

    public static String a(long j2) {
        long j3;
        long j4;
        switch ((int) (j2 % 10)) {
            case 1:
                j3 = 5 * j2;
                j4 = 88;
                break;
            case 2:
                j3 = 23 * j2;
                j4 = 15;
                break;
            case 3:
                j3 = 3 * j2;
                j4 = 73;
                break;
            case 4:
                j3 = 13 * j2;
                j4 = 96;
                break;
            case 5:
                j3 = 17 * j2;
                j4 = 49;
                break;
            case 6:
                j3 = 7 * j2;
                j4 = 68;
                break;
            case 7:
                j3 = 31 * j2;
                j4 = 39;
                break;
            case 8:
                j3 = 29 * j2;
                j4 = 41;
                break;
            case 9:
                j3 = 37 * j2;
                j4 = 91;
                break;
            default:
                j3 = 8 * j2;
                j4 = 74;
                break;
        }
        return u.d("JCKP" + (j3 + (j2 % j4)));
    }

    private static RSAPublicKey b(String str) {
        Map<String, RSAPublicKey> map = f67h;
        RSAPublicKey rSAPublicKey = map.get(str);
        if (rSAPublicKey != null) {
            return rSAPublicKey;
        }
        try {
            RSAPublicKey rSAPublicKey2 = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
            map.put(str, rSAPublicKey2);
            return rSAPublicKey2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(String str, String str2) {
        try {
            return a(str.getBytes(), str2, str2);
        } catch (Exception unused) {
            cn.jiguang.r.f.i("", "Unexpected - failed to AES encrypt.");
            return "";
        }
    }

    public static String a(byte[] bArr, String str, String str2) {
        return Base64.encodeToString(a(bArr, str, str2, true), 2);
    }

    private static Cipher a(String str) {
        Map<String, Cipher> map = f66g.get();
        Cipher cipher = map != null ? map.get(str) : null;
        if (cipher != null) {
            return cipher;
        }
        try {
            cipher = Cipher.getInstance(str);
            map.put(str, cipher);
            return cipher;
        } catch (Exception e2) {
            cn.jiguang.r.f.i("Secure", "Failed to create Cipher: " + e2.getMessage());
            return cipher;
        }
    }

    private static IvParameterSpec a(byte[] bArr) {
        try {
            return (IvParameterSpec) a(IvParameterSpec.class, new Object[]{bArr}, (Class<?>[]) new Class[]{byte[].class});
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] a(String str, String str2, String str3) {
        return a(Base64.decode(str, 2), str2, str3, false);
    }

    private static synchronized byte[] a(String str, RSAPublicKey rSAPublicKey, String str2) {
        Cipher cipherA;
        try {
            cipherA = a(str2);
            if (cipherA == null) {
                cipherA = Cipher.getInstance(str2);
            }
            cipherA.init(1, rSAPublicKey);
        } catch (Throwable th) {
            throw th;
        }
        return cipherA.doFinal(str.getBytes());
    }

    public static synchronized byte[] a(byte[] bArr, String str, String str2, boolean z) {
        if (str == null) {
            return null;
        }
        return a(bArr, c(str, "UTF-8"), str2, z);
    }

    public static synchronized byte[] a(byte[] bArr, byte[] bArr2, String str, boolean z) {
        Cipher cipherA;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, d);
            IvParameterSpec ivParameterSpecA = a(str.getBytes("UTF-8"));
            String str2 = e;
            cipherA = a(str2);
            if (cipherA == null) {
                cipherA = Cipher.getInstance(str2);
            }
            cipherA.init(z ? 1 : 2, secretKeySpec, ivParameterSpecA);
        } catch (Throwable th) {
            throw th;
        }
        return cipherA.doFinal(bArr);
    }
}
