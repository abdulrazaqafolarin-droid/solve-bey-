package com.bykv.vk.openvk.kq.kq.kq.rjo;

import android.text.TextUtils;
import com.blankj.utilcode.constant.MemoryConstants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b >>> 4) & 15];
            i += 2;
            cArr2[i2] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    public static String kq(File file) {
        return kq(file, null);
    }

    public static String kq(File file, String str) {
        if (!file.isFile()) {
            return "";
        }
        byte[] bArr = new byte[MemoryConstants.KB];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            while (true) {
                int i = bufferedInputStream.read(bArr, 0, MemoryConstants.KB);
                if (i == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            if (!TextUtils.isEmpty(str)) {
                messageDigest.update(str.getBytes());
            }
            bufferedInputStream.close();
            return a(messageDigest.digest());
        } catch (Exception unused) {
            return "";
        }
    }
}
