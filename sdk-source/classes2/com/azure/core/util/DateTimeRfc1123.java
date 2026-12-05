package com.azure.core.util;

import com.azure.core.util.logging.ClientLogger;
import java.nio.charset.StandardCharsets;
import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class DateTimeRfc1123 {
    public static final ClientLogger b = new ClientLogger((Class<?>) DateTimeRfc1123.class);
    public final OffsetDateTime a;

    /* JADX INFO: renamed from: com.azure.core.util.DateTimeRfc1123$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Month.values().length];
            b = iArr;
            try {
                iArr[Month.JANUARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Month.FEBRUARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Month.MARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Month.APRIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Month.MAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[Month.JUNE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[Month.JULY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[Month.AUGUST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[Month.SEPTEMBER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[Month.OCTOBER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[Month.NOVEMBER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[Month.DECEMBER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr2 = new int[DayOfWeek.values().length];
            a = iArr2;
            try {
                iArr2[DayOfWeek.MONDAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[DayOfWeek.TUESDAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[DayOfWeek.WEDNESDAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[DayOfWeek.THURSDAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[DayOfWeek.FRIDAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[DayOfWeek.SATURDAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[DayOfWeek.SUNDAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    public DateTimeRfc1123(OffsetDateTime offsetDateTime) {
        this.a = offsetDateTime;
    }

    public static OffsetDateTime a(String str) {
        try {
            return OffsetDateTime.of(LocalDateTime.of(b(str, 12, 16), c(str), b(str, 5, 7), b(str, 17, 19), b(str, 20, 22), b(str, 23, 25), 0), ZoneOffset.UTC);
        } catch (IllegalArgumentException | IndexOutOfBoundsException | DateTimeException unused) {
            return OffsetDateTime.parse(str, DateTimeFormatter.RFC_1123_DATE_TIME);
        }
    }

    public static int b(String str, int i2, int i3) {
        int i4 = 0;
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < '0' || cCharAt > '9') {
                throw b.logExceptionAsError(new DateTimeException("Invalid date time: " + str));
            }
            i4 = (i4 * 10) + (cCharAt - '0');
            i2++;
        }
        return i4;
    }

    public static Month c(CharSequence charSequence) {
        char cCharAt = charSequence.charAt(8);
        if (cCharAt == 'A') {
            char cCharAt2 = charSequence.charAt(10);
            if (cCharAt2 == 'g') {
                return Month.AUGUST;
            }
            if (cCharAt2 == 'r') {
                return Month.APRIL;
            }
            throw b.logExceptionAsError(new IllegalArgumentException("Unknown month " + ((Object) charSequence)));
        }
        if (cCharAt == 'D') {
            return Month.DECEMBER;
        }
        if (cCharAt == 'F') {
            return Month.FEBRUARY;
        }
        if (cCharAt == 'J') {
            char cCharAt3 = charSequence.charAt(9);
            if (cCharAt3 == 'a') {
                return Month.JANUARY;
            }
            if (cCharAt3 != 'u') {
                throw b.logExceptionAsError(new IllegalArgumentException("Unknown month " + ((Object) charSequence)));
            }
            char cCharAt4 = charSequence.charAt(10);
            if (cCharAt4 == 'l') {
                return Month.JULY;
            }
            if (cCharAt4 == 'n') {
                return Month.JUNE;
            }
            throw b.logExceptionAsError(new IllegalArgumentException("Unknown month " + ((Object) charSequence)));
        }
        if (cCharAt == 'S') {
            return Month.SEPTEMBER;
        }
        switch (cCharAt) {
            case 'M':
                char cCharAt5 = charSequence.charAt(10);
                if (cCharAt5 == 'r') {
                    return Month.MARCH;
                }
                if (cCharAt5 == 'y') {
                    return Month.MAY;
                }
                throw b.logExceptionAsError(new IllegalArgumentException("Unknown month " + ((Object) charSequence)));
            case 'N':
                return Month.NOVEMBER;
            case 'O':
                return Month.OCTOBER;
            default:
                throw b.logExceptionAsError(new IllegalArgumentException("Unknown month " + ((Object) charSequence)));
        }
    }

    public static void d(int i2, byte[] bArr, int i3) {
        if (i2 < 10) {
            bArr[i3] = 48;
            bArr[i3 + 1] = (byte) (i2 + 48);
        } else {
            int i4 = i2 / 10;
            bArr[i3] = (byte) (i4 + 48);
            bArr[i3 + 1] = (byte) ((i2 - (i4 * 10)) + 48);
        }
    }

    public static String toRfc1123String(OffsetDateTime offsetDateTime) {
        OffsetDateTime offsetDateTimeWithOffsetSameInstant = offsetDateTime.withOffsetSameInstant(ZoneOffset.UTC);
        byte[] bArr = new byte[29];
        DayOfWeek dayOfWeek = offsetDateTimeWithOffsetSameInstant.getDayOfWeek();
        switch (AnonymousClass1.a[dayOfWeek.ordinal()]) {
            case 1:
                bArr[0] = 77;
                bArr[1] = 111;
                bArr[2] = 110;
                break;
            case 2:
                bArr[0] = 84;
                bArr[1] = 117;
                bArr[2] = 101;
                break;
            case 3:
                bArr[0] = 87;
                bArr[1] = 101;
                bArr[2] = 100;
                break;
            case 4:
                bArr[0] = 84;
                bArr[1] = 104;
                bArr[2] = 117;
                break;
            case 5:
                bArr[0] = 70;
                bArr[1] = 114;
                bArr[2] = 105;
                break;
            case 6:
                bArr[0] = 83;
                bArr[1] = 97;
                bArr[2] = 116;
                break;
            case 7:
                bArr[0] = 83;
                bArr[1] = 117;
                bArr[2] = 110;
                break;
            default:
                throw b.logExceptionAsError(new IllegalArgumentException("Unknown day of week " + dayOfWeek));
        }
        bArr[3] = 44;
        bArr[4] = 32;
        d(offsetDateTimeWithOffsetSameInstant.getDayOfMonth(), bArr, 5);
        bArr[7] = 32;
        Month month = offsetDateTimeWithOffsetSameInstant.getMonth();
        switch (AnonymousClass1.b[month.ordinal()]) {
            case 1:
                bArr[8] = 74;
                bArr[9] = 97;
                bArr[10] = 110;
                break;
            case 2:
                bArr[8] = 70;
                bArr[9] = 101;
                bArr[10] = 98;
                break;
            case 3:
                bArr[8] = 77;
                bArr[9] = 97;
                bArr[10] = 114;
                break;
            case 4:
                bArr[8] = 65;
                bArr[9] = 112;
                bArr[10] = 114;
                break;
            case 5:
                bArr[8] = 77;
                bArr[9] = 97;
                bArr[10] = 121;
                break;
            case 6:
                bArr[8] = 74;
                bArr[9] = 117;
                bArr[10] = 110;
                break;
            case 7:
                bArr[8] = 74;
                bArr[9] = 117;
                bArr[10] = 108;
                break;
            case 8:
                bArr[8] = 65;
                bArr[9] = 117;
                bArr[10] = 103;
                break;
            case 9:
                bArr[8] = 83;
                bArr[9] = 101;
                bArr[10] = 112;
                break;
            case 10:
                bArr[8] = 79;
                bArr[9] = 99;
                bArr[10] = 116;
                break;
            case 11:
                bArr[8] = 78;
                bArr[9] = 111;
                bArr[10] = 118;
                break;
            case 12:
                bArr[8] = 68;
                bArr[9] = 101;
                bArr[10] = 99;
                break;
            default:
                throw b.logExceptionAsError(new IllegalArgumentException("Unknown month " + month));
        }
        bArr[11] = 32;
        int year = offsetDateTimeWithOffsetSameInstant.getYear();
        int i2 = year / 1000;
        bArr[12] = (byte) (i2 + 48);
        int i3 = year - (i2 * 1000);
        int i4 = i3 / 100;
        bArr[13] = (byte) (i4 + 48);
        int i5 = i3 - (i4 * 100);
        int i6 = i5 / 10;
        bArr[14] = (byte) (i6 + 48);
        bArr[15] = (byte) ((i5 - (i6 * 10)) + 48);
        bArr[16] = 32;
        d(offsetDateTimeWithOffsetSameInstant.getHour(), bArr, 17);
        bArr[19] = 58;
        d(offsetDateTimeWithOffsetSameInstant.getMinute(), bArr, 20);
        bArr[22] = 58;
        d(offsetDateTimeWithOffsetSameInstant.getSecond(), bArr, 23);
        bArr[25] = 32;
        bArr[26] = 71;
        bArr[27] = 77;
        bArr[28] = 84;
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof DateTimeRfc1123)) {
            return this.a.equals(((DateTimeRfc1123) obj).getDateTime());
        }
        return false;
    }

    public OffsetDateTime getDateTime() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return toRfc1123String(this.a);
    }

    public DateTimeRfc1123(String str) {
        this.a = a(str);
    }
}
