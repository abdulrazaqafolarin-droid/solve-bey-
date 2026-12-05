package cn.jiguang.commons.a;

import android.os.Process;
import android.text.TextUtils;
import androidx.profileinstaller.ProfileVerifier;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class he {
    private static volatile String a;
    private static final Object b = new Object();

    public static String a(int i2) {
        return e.a + (i2 + 4567) + ".cache";
    }

    public static String b(String str) {
        return d(f(str));
    }

    public static JSONObject c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strD = d(f(str));
            if (TextUtils.isEmpty(strD)) {
                return null;
            }
            return new JSONObject(strD.trim());
        } catch (Throwable th) {
            di.a("FileUtils", "Cannot build " + str + " into JSONObject, give up read: " + th.getMessage());
            return null;
        }
    }

    private static String d(File file) {
        RandomAccessFile randomAccessFile;
        if (file == null || !file.exists() || file.isDirectory()) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length();
                if (length == 0) {
                    hj.a(randomAccessFile);
                    return "";
                }
                if (length > 655360) {
                    StringBuilder sb = new StringBuilder();
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i2 = randomAccessFile.read(bArr);
                        if (i2 == -1) {
                            String strG = g(sb.toString());
                            hj.a(randomAccessFile);
                            return strG;
                        }
                        sb.append(new String(bArr, 0, i2, "UTF-8"));
                    }
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int iMin = (int) Math.min(Math.max(4096L, randomAccessFile.length() / 4), 65536L);
                    byte[] bArr2 = new byte[iMin];
                    while (true) {
                        int i3 = randomAccessFile.read(bArr2, 0, iMin);
                        if (i3 == -1) {
                            String strG2 = g(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                            hj.a(randomAccessFile);
                            return strG2;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                th = th;
                try {
                    di.d("FileUtils", "Read failed: " + th.getMessage());
                    return null;
                } finally {
                    hj.a(randomAccessFile);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    public static String e(String str) {
        FileInputStream fileInputStream;
        if (!d(str)) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[8192];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        String strA = ha.a(byteArrayOutputStream.toByteArray());
                        hj.a(fileInputStream);
                        return strA;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
            } catch (Throwable unused) {
                hj.a(fileInputStream);
                return null;
            }
        } catch (Throwable unused2) {
            fileInputStream = null;
        }
    }

    private static File f(String str) {
        File filesDir = gy.a().getFilesDir();
        if (filesDir != null) {
            return new File(filesDir, str);
        }
        return null;
    }

    private static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            charArray[i2] = (char) (charArray[i2] ^ 2000);
        }
        return new String(charArray);
    }

    private static void a(File file) {
        if (file == null || file.exists()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
    }

    public static void b(String str, String str2) {
        FileInputStream fileInputStream;
        try {
            File fileF = f(str);
            if (fileF.exists()) {
                File fileF2 = f(str2);
                a(fileF2);
                FileOutputStream fileOutputStream = null;
                try {
                    fileInputStream = new FileInputStream(fileF);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(fileF2);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                } else {
                                    fileOutputStream2.write(bArr, 0, i2);
                                }
                            }
                            hj.a(fileOutputStream2);
                        } catch (Throwable unused) {
                            fileOutputStream = fileOutputStream2;
                            hj.a(fileOutputStream);
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    fileInputStream = null;
                }
                hj.a(fileInputStream);
            }
        } catch (Throwable unused4) {
        }
    }

    public static void c(String str, String str2) {
        FileOutputStream fileOutputStreamOpenFileOutput;
        try {
            fileOutputStreamOpenFileOutput = gy.a().openFileOutput(str + ".l", 0);
            try {
                fileOutputStreamOpenFileOutput.write(str2.getBytes());
                hj.a(fileOutputStreamOpenFileOutput);
            } catch (Throwable unused) {
                hj.a(fileOutputStreamOpenFileOutput);
            }
        } catch (Throwable unused2) {
            fileOutputStreamOpenFileOutput = null;
        }
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.length() > 0;
    }

    public static void a(String str) {
        b(f(str));
    }

    private static boolean b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory() && !c(file) && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!b(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    private static boolean c(File file) {
        if (file != null && file.exists()) {
            try {
                return ((Boolean) Class.forName("java.nio.file.Files").getMethod("isSymbolicLink", Path.class).invoke(null, file.getClass().getMethod("toPath", null).invoke(file, null))).booleanValue();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.Closeable, java.nio.channels.FileChannel] */
    private static boolean a(File file, File file2) {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        ?? channel;
        try {
            if (!file.exists()) {
                di.d("FileUtils", "copy failed: source file not exists: " + file.getAbsolutePath());
                return false;
            }
            File parentFile = file2.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                di.d("FileUtils", "copy failed: cannot create dest directory: " + parentFile.getAbsolutePath());
                return false;
            }
            FileChannel channel2 = null;
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        channel = fileInputStream.getChannel();
                        try {
                            channel2 = fileOutputStream.getChannel();
                            channel.transferTo(0L, channel.size(), channel2);
                            hj.a(channel2);
                            hj.a((Closeable) channel);
                            hj.a(fileOutputStream);
                            hj.a(fileInputStream);
                            return true;
                        } catch (Throwable unused) {
                            hj.a(channel2);
                            hj.a((Closeable) channel);
                            hj.a(fileOutputStream);
                            hj.a(fileInputStream);
                            return false;
                        }
                    } catch (Throwable unused2) {
                        channel = 0;
                    }
                } catch (Throwable unused3) {
                    fileOutputStream = null;
                    channel = fileOutputStream;
                    hj.a(channel2);
                    hj.a((Closeable) channel);
                    hj.a(fileOutputStream);
                    hj.a(fileInputStream);
                    return false;
                }
            } catch (Throwable unused4) {
                fileInputStream = null;
                fileOutputStream = null;
            }
        } catch (Throwable th) {
            di.d("FileUtils", "copy failed: " + file.getAbsolutePath() + " -> " + file2.getAbsolutePath() + ", error: " + th.getMessage());
            return false;
        }
    }

    private static boolean a(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return b(file);
        }
        a(file);
        File file2 = new File(file.getParent(), file.getName() + ".tmp." + Thread.currentThread().getId() + "." + System.currentTimeMillis());
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
            try {
                String strG = g(str);
                int i2 = 0;
                while (i2 < strG.length()) {
                    int length = strG.length();
                    int i3 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST + i2;
                    bufferedOutputStream2.write(strG.substring(i2, Math.min(length, i3)).getBytes("UTF-8"));
                    bufferedOutputStream2.flush();
                    i2 = i3;
                }
                bufferedOutputStream2.flush();
                boolean zRenameTo = file2.renameTo(file);
                if (!zRenameTo) {
                    di.a("FileUtils", "rename failed, trying safe copy: " + file2.getAbsolutePath() + " -> " + file.getAbsolutePath());
                    zRenameTo = a(file2, file);
                }
                hj.a(bufferedOutputStream2);
                if (file2.exists() && !file2.delete()) {
                    di.a("FileUtils", "failed to delete temp file: " + file2.getAbsolutePath());
                }
                return zRenameTo;
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                try {
                    di.d("FileUtils", "save failed: " + file.getAbsolutePath() + ", error: " + th.getMessage());
                    return false;
                } finally {
                    hj.a(bufferedOutputStream);
                    if (file2.exists() && !file2.delete()) {
                        di.a("FileUtils", "failed to delete temp file: " + file2.getAbsolutePath());
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean a(File file, byte[] bArr) {
        File file2;
        if (bArr == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            FileOutputStream fileOutputStream = null;
            try {
                file2 = new File(parentFile, ".tmp." + Process.myPid() + "." + Thread.currentThread().getId());
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    try {
                        fileOutputStream2.write(bArr);
                        fileOutputStream2.flush();
                        fileOutputStream2.getFD().sync();
                        hj.a(fileOutputStream2);
                        boolean zRenameTo = file2.renameTo(file);
                        hj.a((Closeable) null);
                        if (file2.exists()) {
                            file2.delete();
                        }
                        return zRenameTo;
                    } catch (Throwable unused) {
                        fileOutputStream = fileOutputStream2;
                        hj.a(fileOutputStream);
                        if (file2 != null && file2.exists()) {
                            file2.delete();
                        }
                        return false;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                file2 = null;
            }
        } else {
            return false;
        }
    }

    public static boolean a(String str, String str2) {
        return a(f(str), str2);
    }

    public static boolean a(String str, JSONObject jSONObject) {
        return a(str, jSONObject != null ? jSONObject.toString() : null);
    }
}
