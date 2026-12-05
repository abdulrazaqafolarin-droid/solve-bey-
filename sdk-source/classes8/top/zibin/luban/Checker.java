package top.zibin.luban;

import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.internal.Buffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
enum Checker {
    SINGLE;

    public static List<String> b;
    private final byte[] JPEG_SIGNATURE = {-1, -40, -1};

    static {
        ArrayList arrayList = new ArrayList();
        b = arrayList;
        arrayList.add(".jpg");
        b.add(".jpeg");
        b.add(".png");
        b.add(".webp");
        b.add(".gif");
    }

    Checker() {
    }

    public String a(InputStreamProvider inputStreamProvider) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStreamProvider.open(), null, options);
            return options.outMimeType.replace("image/", ".");
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    public int c(InputStream inputStream) {
        return d(i(inputStream));
    }

    public final int d(byte[] bArr) {
        int i;
        if (bArr == null) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            if (i2 + 3 >= bArr.length) {
                i = 0;
                break;
            }
            int i3 = i2 + 1;
            if ((bArr[i2] & 255) == 255) {
                int i4 = bArr[i3] & 255;
                if (i4 != 255) {
                    i3 = i2 + 2;
                    if (i4 != 216 && i4 != 1) {
                        if (i4 != 217 && i4 != 218) {
                            int iH = h(bArr, i3, 2, false);
                            if (iH >= 2 && (i3 = i3 + iH) <= bArr.length) {
                                if (i4 == 225 && iH >= 8 && h(bArr, i2 + 4, 4, false) == 1165519206 && h(bArr, i2 + 8, 2, false) == 0) {
                                    i2 += 10;
                                    i = iH - 8;
                                    break;
                                }
                            } else {
                                Log.e("Luban", "Invalid length");
                                return 0;
                            }
                        }
                    }
                }
                i2 = i3;
            }
            i = 0;
            i2 = i3;
            break;
        }
        if (i > 8) {
            int iH2 = h(bArr, i2, 4, false);
            if (iH2 != 1229531648 && iH2 != 1296891946) {
                Log.e("Luban", "Invalid byte order");
                return 0;
            }
            boolean z = iH2 == 1229531648;
            int iH3 = h(bArr, i2 + 4, 4, z) + 2;
            if (iH3 < 10 || iH3 > i) {
                Log.e("Luban", "Invalid offset");
                return 0;
            }
            int i5 = i2 + iH3;
            int i6 = i - iH3;
            int iH4 = h(bArr, i5 - 2, 2, z);
            while (true) {
                int i7 = iH4 - 1;
                if (iH4 <= 0 || i6 < 12) {
                    break;
                }
                if (h(bArr, i5, 2, z) == 274) {
                    int iH5 = h(bArr, i5 + 8, 2, z);
                    if (iH5 == 1) {
                        return 0;
                    }
                    if (iH5 == 3) {
                        return 180;
                    }
                    if (iH5 == 6) {
                        return 90;
                    }
                    if (iH5 == 8) {
                        return 270;
                    }
                    Log.e("Luban", "Unsupported orientation");
                    return 0;
                }
                i5 += 12;
                i6 -= 12;
                iH4 = i7;
            }
        }
        Log.e("Luban", "Orientation not found");
        return 0;
    }

    public boolean e(InputStream inputStream) {
        return f(i(inputStream));
    }

    public final boolean f(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    public boolean g(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i << 10));
    }

    public final int h(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        } else {
            i3 = 1;
        }
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & 255) | (i4 << 8);
            i += i3;
            i2 = i5;
        }
    }

    public final byte[] i(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Buffer.SEGMENTING_THRESHOLD];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr, 0, Buffer.SEGMENTING_THRESHOLD);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                byte[] bArr2 = new byte[0];
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
                return bArr2;
            }
        }
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }
}
