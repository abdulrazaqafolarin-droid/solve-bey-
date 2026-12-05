package cn.jiguang.commons.a;

import android.os.Build;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gw {
    private static int a(int i2) {
        if (i2 == Integer.MAX_VALUE || i2 == Integer.MIN_VALUE || i2 < -140 || i2 > 0) {
            return 0;
        }
        return i2;
    }

    private static int b(int i2) {
        if (i2 == -1 || i2 == Integer.MAX_VALUE || i2 == Integer.MIN_VALUE || i2 < 0 || i2 > 65535) {
            return 0;
        }
        return i2;
    }

    private static int c(int i2) {
        if (i2 == Integer.MAX_VALUE || i2 == -1 || i2 <= 0 || i2 > 999) {
            return 0;
        }
        return i2;
    }

    private static int d(int i2) {
        if (i2 == Integer.MAX_VALUE || i2 == -1 || i2 < 0 || i2 > 999) {
            return 0;
        }
        return i2;
    }

    private static long a(long j2, boolean z) {
        if (j2 == -1 || j2 == 2147483647L || j2 == Long.MAX_VALUE || j2 == -2147483648L || j2 == Long.MIN_VALUE || j2 < 0) {
            return 0L;
        }
        if (z) {
            if (j2 > 68719476735L) {
                return 0L;
            }
        } else if (j2 > 268435455) {
            return 0L;
        }
        return j2;
    }

    public static p a(CellInfo cellInfo) {
        CharSequence operatorAlphaLong;
        if (cellInfo != null) {
            int i2 = Build.VERSION.SDK_INT;
            p pVar = new p();
            try {
                String str = "";
                int i3 = 0;
                if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
                    CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
                    pVar.f186i = a(cellSignalStrength.getDbm());
                    pVar.a = a(cellIdentity.getCid(), false);
                    pVar.b = b(cellIdentity.getLac());
                    if (i2 >= 28) {
                        a(pVar, cellIdentity.getMccString(), cellIdentity.getMncString());
                    } else {
                        pVar.c = c(cellIdentity.getMcc());
                        pVar.d = d(cellIdentity.getMnc());
                    }
                    pVar.f184g = "2G";
                    pVar.f185h = "gsm";
                    if (i2 >= 28) {
                        operatorAlphaLong = cellIdentity.getOperatorAlphaLong();
                        pVar.f = a(operatorAlphaLong);
                    }
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellSignalStrengthLte cellSignalStrength2 = cellInfoLte.getCellSignalStrength();
                    CellIdentityLte cellIdentity2 = cellInfoLte.getCellIdentity();
                    pVar.f186i = a(cellSignalStrength2.getDbm());
                    pVar.a = a(cellIdentity2.getCi(), false);
                    pVar.b = b(cellIdentity2.getTac());
                    if (i2 >= 28) {
                        a(pVar, cellIdentity2.getMccString(), cellIdentity2.getMncString());
                    } else {
                        pVar.c = c(cellIdentity2.getMcc());
                        pVar.d = d(cellIdentity2.getMnc());
                    }
                    pVar.f184g = "4G";
                    pVar.f185h = "lte";
                    if (i2 >= 28) {
                        operatorAlphaLong = cellIdentity2.getOperatorAlphaLong();
                        pVar.f = a(operatorAlphaLong);
                    }
                } else if (cellInfo instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellSignalStrengthWcdma cellSignalStrength3 = cellInfoWcdma.getCellSignalStrength();
                    CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
                    pVar.f186i = a(cellSignalStrength3.getDbm());
                    pVar.a = a(cellIdentity3.getCid(), false);
                    pVar.b = b(cellIdentity3.getLac());
                    if (i2 >= 28) {
                        a(pVar, cellIdentity3.getMccString(), cellIdentity3.getMncString());
                    } else {
                        pVar.c = c(cellIdentity3.getMcc());
                        pVar.d = d(cellIdentity3.getMnc());
                    }
                    pVar.f184g = "3G";
                    pVar.f185h = "wcdma";
                    if (i2 >= 28) {
                        operatorAlphaLong = cellIdentity3.getOperatorAlphaLong();
                        pVar.f = a(operatorAlphaLong);
                    }
                } else if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellSignalStrengthCdma cellSignalStrength4 = cellInfoCdma.getCellSignalStrength();
                    CellIdentityCdma cellIdentity4 = cellInfoCdma.getCellIdentity();
                    pVar.f186i = a(cellSignalStrength4.getDbm());
                    pVar.a = a(cellIdentity4.getBasestationId(), false);
                    pVar.b = b(cellIdentity4.getNetworkId());
                    pVar.c = 0;
                    pVar.d = 0;
                    pVar.f184g = "3G";
                    pVar.f185h = "cdma2000";
                    if (i2 >= 28) {
                        pVar.f = a(cellIdentity4.getOperatorAlphaLong());
                    }
                    pVar.e = "";
                } else {
                    if (i2 >= 29 && o0.a(cellInfo)) {
                        CellInfoNr cellInfoNrA = y0.a(cellInfo);
                        CellSignalStrength cellSignalStrength5 = cellInfoNrA.getCellSignalStrength();
                        CellIdentityNr cellIdentityNrA = b1.a(cellInfoNrA.getCellIdentity());
                        pVar.f186i = a(cellSignalStrength5.getDbm());
                        pVar.a = a(cellIdentityNrA.getNci(), true);
                        int tac = cellIdentityNrA.getTac();
                        if (tac != Integer.MAX_VALUE && tac >= 0 && tac <= 16777215) {
                            i3 = tac;
                        }
                        pVar.b = i3;
                        a(pVar, cellIdentityNrA.getMccString(), cellIdentityNrA.getMncString());
                        pVar.f184g = "5G";
                        pVar.f185h = "nr";
                        operatorAlphaLong = cellIdentityNrA.getOperatorAlphaLong();
                    } else if (i2 >= 29 && g0.a(cellInfo)) {
                        CellInfoTdscdma cellInfoTdscdmaA = h0.a(cellInfo);
                        CellSignalStrengthTdscdma cellSignalStrength6 = cellInfoTdscdmaA.getCellSignalStrength();
                        CellIdentityTdscdma cellIdentity5 = cellInfoTdscdmaA.getCellIdentity();
                        pVar.f186i = a(cellSignalStrength6.getDbm());
                        pVar.a = a(cellIdentity5.getCid(), false);
                        pVar.b = b(cellIdentity5.getLac());
                        a(pVar, cellIdentity5.getMccString(), cellIdentity5.getMncString());
                        pVar.f184g = "3G";
                        pVar.f185h = "tdscdma";
                        operatorAlphaLong = cellIdentity5.getOperatorAlphaLong();
                    }
                    pVar.f = a(operatorAlphaLong);
                }
                if (pVar.e == null) {
                    pVar.e = "";
                }
                if (TextUtils.isEmpty(pVar.e)) {
                    int i4 = pVar.c;
                    int i5 = pVar.d;
                    if (i4 > 0 && i5 >= 0) {
                        if (i4 == 460) {
                            str = i5 == 11 ? "46011" : String.format(Locale.US, "%03d%02d", Integer.valueOf(i4), Integer.valueOf(i5));
                        } else {
                            str = String.format(Locale.US, "%03d", Integer.valueOf(i4)) + i5;
                        }
                    }
                    pVar.e = str;
                }
                if (pVar.c == 0 && pVar.d == 0 && pVar.b == 0 && pVar.a == 0) {
                    return null;
                }
                return pVar;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static String a(CharSequence charSequence) {
        return (charSequence == null || TextUtils.isEmpty(charSequence.toString())) ? "" : charSequence.toString().trim();
    }

    private static void a(p pVar, String str, String str2) {
        String str3;
        try {
            if (TextUtils.isEmpty(str)) {
                pVar.c = 0;
            } else {
                pVar.c = Integer.parseInt(str);
            }
            if (TextUtils.isEmpty(str2)) {
                pVar.d = 0;
            } else {
                pVar.d = Integer.parseInt(str2);
            }
            if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
                str3 = "";
            } else {
                str3 = str + str2;
            }
            pVar.e = str3;
        } catch (NumberFormatException unused) {
            pVar.c = 0;
            pVar.d = 0;
        }
    }
}
