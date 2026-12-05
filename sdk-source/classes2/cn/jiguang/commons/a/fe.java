package cn.jiguang.commons.a;

import android.bluetooth.le.ScanResult;
import androidx.media3.extractor.ogg.OggPageHeader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fe {
    public static boolean a(ScanResult scanResult, u uVar) {
        String str;
        byte[] manufacturerSpecificData = null;
        try {
            if (scanResult.getScanRecord() == null || (manufacturerSpecificData = scanResult.getScanRecord().getManufacturerSpecificData(76)) == null || manufacturerSpecificData.length < 23 || (((manufacturerSpecificData[0] & 255) << 8) | (manufacturerSpecificData[1] & 255)) != 533) {
                return false;
            }
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 2; i2 < 18; i2++) {
                sb.append(String.format("%02x", Byte.valueOf(manufacturerSpecificData[i2])));
                if (i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11) {
                    sb.append("-");
                }
            }
            String upperCase = sb.toString().toUpperCase();
            if (!upperCase.replace("-", "").matches("^0+$")) {
                lVar.a(upperCase);
                int i3 = ((manufacturerSpecificData[18] & 255) << 8) | (manufacturerSpecificData[19] & 255);
                lVar.a(i3);
                int i4 = ((manufacturerSpecificData[20] & 255) << 8) | (manufacturerSpecificData[21] & 255);
                lVar.b(i4);
                byte b = manufacturerSpecificData[22];
                lVar.c(b);
                uVar.a(lVar);
                di.a("IBeaconParser", String.format("iBeacon data parsed: UUID=%s, major=%d, minor=%d, power=%d", upperCase, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(b)));
                return true;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            str = String.format("parse ibeacon data failed: length=%d; error=%s", Integer.valueOf(manufacturerSpecificData != null ? manufacturerSpecificData.length : 0), e.getMessage());
            di.d("IBeaconParser", str);
        } catch (Throwable th) {
            str = "parse ibeacon data failed: " + th.getMessage();
            di.d("IBeaconParser", str);
        }
        return false;
    }

    public static boolean a(byte[] bArr, u uVar) {
        int i2;
        if (bArr != null && bArr.length >= 27 && uVar != null) {
            int i3 = 0;
            while (i3 < bArr.length - 1 && (i2 = bArr[i3] & 255) != 0 && i3 + i2 < bArr.length) {
                try {
                    if ((bArr[i3 + 1] & 255) == 255 && i2 >= 26 && (((bArr[i3 + 3] & 255) << 8) | (bArr[i3 + 2] & 255)) == 76 && (((bArr[i3 + 4] & 255) << 8) | (bArr[i3 + 5] & 255)) == 533) {
                        byte[] bArr2 = new byte[16];
                        System.arraycopy(bArr, i3 + 6, bArr2, 0, 16);
                        StringBuilder sb = new StringBuilder();
                        for (int i4 = 0; i4 < 16; i4++) {
                            sb.append(String.format("%02x", Byte.valueOf(bArr2[i4])));
                            if (i4 == 3 || i4 == 5 || i4 == 7 || i4 == 9) {
                                sb.append("-");
                            }
                        }
                        String upperCase = sb.toString().toUpperCase();
                        if (!upperCase.replace("-", "").matches("^0+$")) {
                            l lVar = new l();
                            lVar.a(upperCase);
                            lVar.a(((bArr[i3 + 22] & OggPageHeader.MAX_SEGMENT_COUNT) << 8) | (bArr[i3 + 23] & OggPageHeader.MAX_SEGMENT_COUNT));
                            lVar.b((255 & bArr[i3 + 25]) | ((bArr[i3 + 24] & OggPageHeader.MAX_SEGMENT_COUNT) << 8));
                            lVar.c(bArr[i3 + 26]);
                            uVar.a(lVar);
                            return true;
                        }
                    }
                    i3 += i2 + 1;
                } catch (Throwable th) {
                    di.d("IBeaconParser", "parse ibeacon from bytes failed: " + th.getMessage());
                }
            }
        }
        return false;
    }
}
