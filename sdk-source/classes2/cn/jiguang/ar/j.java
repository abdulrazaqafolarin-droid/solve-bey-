package cn.jiguang.ar;

import android.content.Context;
import android.text.TextUtils;
import androidx.profileinstaller.ProfileVerifier;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class j {
    private static final byte[] a = h("j-c-o-r-e-").getBytes(StandardCharsets.UTF_8);
    private static final HashMap<String, b> b = new HashMap<>();

    public static class a implements FileFilter {
        public static final a a = new a(true, false);
        public static final a b = new a(false, true);
        private final boolean c;
        private final boolean d;
        private final String e;
        private final int f;

        public a(boolean z, boolean z2) {
            this.c = z;
            this.d = z2;
            this.e = null;
            this.f = 0;
        }

        public static a a(String str) {
            return new a(false, true, str, 3);
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (this.c && !file.isFile()) {
                return false;
            }
            if (this.d && !file.isDirectory()) {
                return false;
            }
            if (TextUtils.isEmpty(this.e)) {
                return true;
            }
            int i2 = this.f;
            if (i2 == 1) {
                return file.getName().startsWith(this.e);
            }
            if (i2 == 2) {
                return file.getName().endsWith(this.e);
            }
            if (i2 == 3) {
                return file.getName().equals(this.e);
            }
            if (i2 != 4) {
                return false;
            }
            return file.getName().contains(this.e);
        }

        public a(boolean z, boolean z2, String str, int i2) {
            this.e = str;
            this.f = i2;
            this.c = z;
            this.d = z2;
        }
    }

    public static final class b {
        final ReentrantLock a;
        int b;

        private b() {
            this.a = new ReentrantLock();
        }
    }

    public static File a(File[] fileArr) {
        File file = null;
        if (fileArr != null && fileArr.length != 0) {
            for (File file2 : fileArr) {
                if (file2.lastModified() > (file != null ? file.lastModified() : 0L)) {
                    file = file2;
                }
            }
        }
        return file;
    }

    public static JSONArray b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                cn.jiguang.r.f.c("FileUtils", "file_name is null , give up read ");
                return null;
            }
            String strE = e(str);
            if (u.a(strE)) {
                return null;
            }
            return new JSONArray(strE.trim());
        } catch (Throwable th) {
            cn.jiguang.r.f.i("FileUtils", "can't build " + str + " into JSONArray, give up read :" + th);
            return null;
        }
    }

    public static File c(String str) {
        Context contextA = d.a();
        if (contextA == null) {
            cn.jiguang.r.f.i("FileUtils", "can't get file :" + str + ", context is null");
            return null;
        }
        File filesDir = contextA.getFilesDir();
        if (filesDir != null) {
            return new File(filesDir, str);
        }
        cn.jiguang.r.f.i("FileUtils", "can't get file :" + str);
        return null;
    }

    private static boolean d(File file) {
        if (file != null && file.exists()) {
            try {
                return Files.isSymbolicLink(file.toPath());
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static String e(String str) {
        return c(c(str));
    }

    private static ReentrantLock f(String str) {
        ReentrantLock reentrantLock;
        HashMap<String, b> map = b;
        synchronized (map) {
            try {
                b bVar = map.get(str);
                if (bVar == null) {
                    bVar = new b();
                    map.put(str, bVar);
                }
                bVar.b++;
                reentrantLock = bVar.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return reentrantLock;
    }

    private static void g(String str) {
        b bVar;
        HashMap<String, b> map = b;
        synchronized (map) {
            bVar = map.get(str);
        }
        if (bVar == null) {
            cn.jiguang.r.f.i("FileUtils", "releaseFileLock without getFileLock: " + str);
            return;
        }
        ReentrantLock reentrantLock = bVar.a;
        if (reentrantLock.isHeldByCurrentThread()) {
            while (reentrantLock.getHoldCount() > 0) {
                reentrantLock.unlock();
            }
        }
        HashMap<String, b> map2 = b;
        synchronized (map2) {
            try {
                int i2 = bVar.b - 1;
                bVar.b = i2;
                if (i2 <= 0) {
                    map2.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            charArray[i2] = (char) (charArray[i2] ^ 2000);
        }
        return new String(charArray);
    }

    public static JSONObject a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                cn.jiguang.r.f.c("FileUtils", "file_name is null , give up read ");
                return null;
            }
            String strE = e(str);
            if (u.a(strE)) {
                return null;
            }
            return new JSONObject(strE.trim());
        } catch (Throwable th) {
            cn.jiguang.r.f.i("FileUtils", "can't build " + str + " into JsonObject, give up read :" + th);
            return null;
        }
    }

    public static boolean b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory() && !d(file) && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!b(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3 A[Catch: all -> 0x0095, OutOfMemoryError -> 0x0198, TRY_LEAVE, TryCatch #18 {OutOfMemoryError -> 0x0198, all -> 0x0095, blocks: (B:19:0x006d, B:21:0x007e, B:23:0x0092, B:28:0x009f, B:41:0x00d4, B:43:0x00f3), top: B:127:0x006d }] */
    public static String c(File file) throws Throwable {
        FileChannel fileChannel;
        FileChannel channel;
        boolean zEquals;
        long length;
        long j2;
        String str;
        if (e(file)) {
            return null;
        }
        if (file.length() > 10485760) {
            cn.jiguang.r.f.i("FileUtils", "File too large to read: " + file.getAbsolutePath() + ", size: " + file.length());
            return null;
        }
        try {
            if (!f(file.getAbsolutePath()).tryLock(10L, TimeUnit.SECONDS)) {
                cn.jiguang.r.f.i("FileUtils", "read2String Failed to acquire file lock within timeout");
                g(file.getAbsolutePath());
                return null;
            }
            channel = new FileInputStream(file).getChannel();
            try {
                long size = channel.size();
                byte[] bArr = a;
                byte[] bArr2 = new byte[bArr.length];
                if (size >= bArr.length) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                    channel.read(byteBufferAllocate);
                    byteBufferAllocate.flip();
                    byteBufferAllocate.get(bArr2);
                    zEquals = Arrays.equals(bArr2, bArr);
                    if (zEquals) {
                        length = bArr.length;
                    }
                    j2 = size - length;
                    if (j2 <= 0) {
                        try {
                            channel.close();
                        } catch (Throwable th) {
                            try {
                                cn.jiguang.r.f.i("FileUtils", "read fail: " + th.getMessage());
                            } finally {
                                g(file.getAbsolutePath());
                            }
                        }
                        return "";
                    }
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) j2);
                    channel.position(length);
                    channel.read(byteBufferAllocateDirect);
                    byteBufferAllocateDirect.flip();
                    byte[] bArr3 = new byte[byteBufferAllocateDirect.remaining()];
                    byteBufferAllocateDirect.get(bArr3);
                    str = new String(bArr3, StandardCharsets.UTF_8);
                    if (zEquals) {
                        try {
                            channel.close();
                        } catch (Throwable th2) {
                            try {
                                cn.jiguang.r.f.i("FileUtils", "read fail: " + th2.getMessage());
                            } finally {
                                g(file.getAbsolutePath());
                            }
                        }
                        return str;
                    }
                    String strH = h(str);
                    try {
                        channel.close();
                    } catch (Throwable th3) {
                        try {
                            cn.jiguang.r.f.i("FileUtils", "read fail: " + th3.getMessage());
                        } finally {
                            g(file.getAbsolutePath());
                        }
                    }
                    return strH;
                }
                zEquals = false;
                length = 0;
                j2 = size - length;
                if (j2 <= 0) {
                    channel.close();
                    return "";
                }
                ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect((int) j2);
                channel.position(length);
                channel.read(byteBufferAllocateDirect2);
                byteBufferAllocateDirect2.flip();
                byte[] bArr4 = new byte[byteBufferAllocateDirect2.remaining()];
                byteBufferAllocateDirect2.get(bArr4);
                str = new String(bArr4, StandardCharsets.UTF_8);
                if (zEquals) {
                    channel.close();
                    return str;
                }
                String strH2 = h(str);
                channel.close();
                return strH2;
            } catch (OutOfMemoryError unused) {
                try {
                    cn.jiguang.r.f.i("FileUtils", "Out of memory reading file: " + file.getAbsolutePath());
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th4) {
                            try {
                                cn.jiguang.r.f.i("FileUtils", "read fail: " + th4.getMessage());
                            } finally {
                                g(file.getAbsolutePath());
                            }
                        }
                    }
                    return null;
                } catch (Throwable th5) {
                    fileChannel = channel;
                    th = th5;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (Throwable th6) {
                            try {
                                cn.jiguang.r.f.i("FileUtils", "read fail: " + th6.getMessage());
                            } finally {
                                g(file.getAbsolutePath());
                            }
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                fileChannel = channel;
                th = th7;
                try {
                    cn.jiguang.r.f.i("FileUtils", "read fail: " + th.getMessage());
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (Throwable th8) {
                            try {
                                cn.jiguang.r.f.i("FileUtils", "read fail: " + th8.getMessage());
                            } finally {
                                g(file.getAbsolutePath());
                            }
                        }
                    }
                    return null;
                } catch (Throwable th9) {
                    th = th9;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    throw th;
                }
            }
        } catch (OutOfMemoryError unused2) {
            channel = null;
        } catch (Throwable th10) {
            th = th10;
            fileChannel = null;
        }
    }

    private static boolean d(File file, String str) {
        File file2 = new File(file.getParent(), file.getName() + ".tmp");
        try {
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    bufferedOutputStream.write(a);
                    if (file.exists() && file.length() > 0) {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[Math.min(ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST, (int) file.length())];
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                Charset charset = StandardCharsets.UTF_8;
                                bufferedOutputStream.write(h(new String(bArr, 0, i2, charset)).getBytes(charset));
                                try {
                                    bufferedOutputStream.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                                throw th;
                            }
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    bufferedOutputStream.write(h(str).getBytes(StandardCharsets.UTF_8));
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    boolean z = file2.renameTo(file) || a(file2, file);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    return z;
                } catch (Throwable th4) {
                    bufferedOutputStream.close();
                    throw th4;
                }
            } catch (Exception e) {
                cn.jiguang.r.f.i("FileUtils", "Rebuild file failed: " + e.getMessage());
                if (file2.exists()) {
                    file2.delete();
                }
                return false;
            }
        } catch (Throwable th5) {
            if (file2.exists()) {
                file2.delete();
            }
            throw th5;
        }
    }

    private static boolean e(File file) {
        return file == null || file.isDirectory() || !file.exists();
    }

    private static void a(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        if (str.length() <= 65536) {
            bufferedOutputStream.write(h(str).getBytes(StandardCharsets.UTF_8));
        } else {
            int i2 = 0;
            while (i2 < str.length()) {
                int length = str.length();
                int i3 = i2 + ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST;
                bufferedOutputStream.write(h(str.substring(i2, Math.min(length, i3))).getBytes(StandardCharsets.UTF_8));
                i2 = i3;
            }
        }
        bufferedOutputStream.flush();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bb A[PHI: r3
  0x00bb: PHI (r3v4 java.io.File) = (r3v2 java.io.File), (r3v5 java.io.File) binds: [B:42:0x00b9, B:49:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean b(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return b(file);
        }
        a(file);
        File file2 = null;
        try {
            try {
                if (!f(file.getAbsolutePath()).tryLock(10L, TimeUnit.SECONDS)) {
                    cn.jiguang.r.f.i("FileUtils", "save Failed to acquire file lock within timeout");
                    g(file.getAbsolutePath());
                    return false;
                }
                File file3 = new File(file.getParent(), file.getName() + ".tmp");
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3), 8192);
                    try {
                        bufferedOutputStream.write(a);
                        a(bufferedOutputStream, str);
                        boolean z = file3.renameTo(file) || a(file3, file);
                        bufferedOutputStream.close();
                        if (file3.exists()) {
                            file3.delete();
                        }
                        g(file.getAbsolutePath());
                        return z;
                    } catch (Throwable th) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (InterruptedException unused) {
                    file2 = file3;
                    cn.jiguang.r.f.i("FileUtils", "save Thread interrupted while waiting for file lock");
                    if (file2 != null && file2.exists()) {
                        file2.delete();
                    }
                    g(file.getAbsolutePath());
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    file2 = file3;
                    cn.jiguang.r.f.i("FileUtils", "save fail: " + th.getMessage());
                    if (file2 != null && file2.exists()) {
                        file2.delete();
                    }
                    g(file.getAbsolutePath());
                    return false;
                }
            } catch (Throwable th4) {
                if (file2 != null && file2.exists()) {
                    file2.delete();
                }
                g(file.getAbsolutePath());
                throw th4;
            }
        } catch (InterruptedException unused2) {
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static void c(String str, String str2) {
        try {
            File fileC = c(str);
            if (fileC != null && fileC.exists()) {
                File fileC2 = c(str2);
                if (fileC2 == null) {
                    cn.jiguang.r.f.i("FileUtils", "Cannot create temp file: " + str2);
                    return;
                }
                a(fileC2);
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileC);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileC2);
                        try {
                            byte[] bArr = new byte[Math.min(ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST, (int) fileC.length())];
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 == -1) {
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    return;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        fileInputStream.close();
                        throw th4;
                    }
                } catch (IOException e) {
                    cn.jiguang.r.f.i("FileUtils", "Copy file failed: " + e.getMessage());
                    if (fileC2.exists()) {
                        fileC2.delete();
                        return;
                    }
                    return;
                }
            }
            cn.jiguang.r.f.i("FileUtils", "Source file does not exist: " + str);
        } catch (Throwable th5) {
            cn.jiguang.r.f.i("FileUtils", "copyFileToTemp error: " + th5.getMessage());
        }
    }

    public static boolean d(String str) {
        return b(c(str));
    }

    public static void a(File file) {
        if (file == null || file.exists()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
    }

    public static boolean b(String str, String str2) {
        return c(c(str), str2);
    }

    public static boolean c(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        a(file);
        String absolutePath = file.getAbsolutePath();
        try {
            if (!f(absolutePath).tryLock(10L, TimeUnit.SECONDS)) {
                cn.jiguang.r.f.i("FileUtils", "append Failed to acquire file lock within timeout");
                g(absolutePath);
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                if (a(randomAccessFile)) {
                    boolean zA = a(randomAccessFile, str);
                    randomAccessFile.close();
                    g(absolutePath);
                    return zA;
                }
                boolean zD = d(file, str);
                randomAccessFile.close();
                g(absolutePath);
                return zD;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                cn.jiguang.r.f.i("FileUtils", "append fail: " + th3.getMessage());
                return false;
            } finally {
                g(absolutePath);
            }
        }
    }

    private static boolean a(File file, File file2) {
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(file2).getChannel();
                try {
                    channel.transferTo(0L, channel.size(), channel2);
                    if (channel2 != null) {
                        channel2.close();
                    }
                    channel.close();
                    return true;
                } catch (Throwable th) {
                    if (channel2 != null) {
                        try {
                            channel2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (IOException e) {
            cn.jiguang.r.f.i("FileUtils", "Copy failed: " + e.toString());
            return false;
        }
    }

    public static boolean a(File file, String str) {
        String str2;
        if (file == null || file.isDirectory()) {
            str2 = "File should not be null or a directory";
        } else if (TextUtils.isEmpty(str)) {
            str2 = "Append data should not be empty";
        } else {
            try {
                a(file);
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true));
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    return true;
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                str2 = "Failed to append to file: " + file.getAbsolutePath() + ". Exception: " + e.getMessage();
            }
        }
        cn.jiguang.r.f.i("FileUtils", str2);
        return false;
    }

    private static boolean a(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        byte[] bArr = a;
        if (length < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        randomAccessFile.seek(0L);
        randomAccessFile.readFully(bArr2);
        return Arrays.equals(bArr2, bArr);
    }

    private static boolean a(RandomAccessFile randomAccessFile, String str) {
        try {
            randomAccessFile.seek(randomAccessFile.length());
            int i2 = 0;
            while (i2 < str.length()) {
                int length = str.length();
                int i3 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST + i2;
                randomAccessFile.write(h(str.substring(i2, Math.min(length, i3))).getBytes(StandardCharsets.UTF_8));
                i2 = i3;
            }
            return true;
        } catch (Exception e) {
            cn.jiguang.r.f.i("FileUtils", "Append encrypted failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean a(String str, String str2) {
        return b(c(str), str2);
    }

    public static boolean a(String str, JSONArray jSONArray) {
        return a(str, jSONArray != null ? jSONArray.toString() : null);
    }

    public static boolean a(String str, JSONObject jSONObject) {
        return a(str, jSONObject != null ? jSONObject.toString() : null);
    }

    public static File[] a(File file, FileFilter... fileFilterArr) {
        if (file == null || !file.exists() || !file.isDirectory()) {
            return null;
        }
        if (fileFilterArr == null || fileFilterArr.length == 0 || (fileFilterArr.length == 1 && fileFilterArr[0] == null)) {
            return file.listFiles();
        }
        if (fileFilterArr.length == 1) {
            return file.listFiles(fileFilterArr[0]);
        }
        LinkedList<File> linkedList = new LinkedList();
        linkedList.add(file);
        int length = fileFilterArr.length;
        int i2 = 0;
        while (i2 < length) {
            FileFilter fileFilter = fileFilterArr[i2];
            LinkedList linkedList2 = new LinkedList();
            for (File file2 : linkedList) {
                File[] fileArrListFiles = fileFilter != null ? file2.listFiles(fileFilter) : file2.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    Collections.addAll(linkedList2, fileArrListFiles);
                }
            }
            if (linkedList2.isEmpty()) {
                return null;
            }
            i2++;
            linkedList = linkedList2;
        }
        return (File[]) linkedList.toArray(new File[0]);
    }

    public static File[] a(String str, FileFilter... fileFilterArr) {
        try {
            return a(new File(str), fileFilterArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
