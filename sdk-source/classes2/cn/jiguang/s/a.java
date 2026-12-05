package cn.jiguang.s;

import cn.jiguang.ar.s;
import cn.jiguang.r.f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static final String a;
    public static final String b;
    private static final String c;
    private static final ThreadLocal<Cipher> d;

    static {
        String str = s.d;
        a = str;
        b = s.e;
        c = str;
        d = new ThreadLocal<Cipher>() { // from class: cn.jiguang.s.a.1
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Cipher initialValue() {
                try {
                    return Cipher.getInstance(a.b);
                } catch (Exception e) {
                    f.i("CryptoUtils", "Failed to create Cipher: " + e.getMessage());
                    return null;
                }
            }
        };
    }

    private static Cipher a() {
        ThreadLocal<Cipher> threadLocal = d;
        Cipher cipher = threadLocal.get();
        if (cipher != null) {
            return cipher;
        }
        try {
            cipher = Cipher.getInstance(b);
            threadLocal.set(cipher);
            return cipher;
        } catch (Exception e) {
            f.i("CryptoUtils", "Failed to recreate Cipher: " + e.getMessage());
            return cipher;
        }
    }

    private static void a(int i2, String str, File file, File file2) {
        String strSubstring = str.substring(0, 16);
        f.c("CryptoUtils", "doCrypto cipherMode is " + i2 + ", key length is " + str.length() + ", IvParameterSpec length is " + strSubstring.length() + ", inputFile is " + file.getAbsolutePath() + ", outputFile is " + file2.getAbsolutePath());
        try {
            Charset charset = StandardCharsets.UTF_8;
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(charset), c);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(strSubstring.getBytes(charset));
            Cipher cipherA = a();
            if (cipherA == null) {
                cipherA = Cipher.getInstance(b);
            }
            cipherA.init(i2, secretKeySpec, ivParameterSpec);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 == -1) {
                            break;
                        }
                        byte[] bArrUpdate = cipherA.update(bArr, 0, i3);
                        if (bArrUpdate != null) {
                            byteArrayOutputStream.write(bArrUpdate);
                        }
                        try {
                            fileInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                    byte[] bArrDoFinal = cipherA.doFinal();
                    if (bArrDoFinal != null) {
                        byteArrayOutputStream.write(bArrDoFinal);
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byteArrayOutputStream.writeTo(fileOutputStream);
                        fileOutputStream.close();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                fileInputStream.close();
                throw th6;
            }
        } catch (Exception e) {
            f.b("CryptoUtils", "Error encrypting/decrypting file, error message is " + e.getMessage(), e);
        }
    }

    public static void a(String str, File file, File file2) {
        a(1, str, file, file2);
    }
}
