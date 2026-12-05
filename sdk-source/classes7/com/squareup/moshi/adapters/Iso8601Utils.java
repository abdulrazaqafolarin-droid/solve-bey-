package com.squareup.moshi.adapters;

import com.squareup.moshi.JsonDataException;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
final class Iso8601Utils {
    public static final TimeZone a = TimeZone.getTimeZone("GMT");

    public static boolean a(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    public static String b(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(a, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(24);
        d(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        d(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        d(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        d(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        d(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        d(sb, gregorianCalendar.get(13), 2);
        sb.append('.');
        d(sb, gregorianCalendar.get(14), 3);
        sb.append('Z');
        return sb.toString();
    }

    public static int c(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return i;
            }
            i++;
        }
        return str.length();
    }

    public static void d(StringBuilder sb, int i, int i2) {
        String string = Integer.toString(i);
        for (int length = i2 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    public static Date e(String str) {
        int i;
        int iPow;
        int iF;
        int iF2;
        TimeZone timeZone;
        char cCharAt;
        try {
            int iF3 = f(str, 0, 4);
            int i2 = a(str, 4, '-') ? 5 : 4;
            int i3 = i2 + 2;
            int iF4 = f(str, i2, i3);
            if (a(str, i3, '-')) {
                i3 = i2 + 3;
            }
            int i4 = i3 + 2;
            int iF5 = f(str, i3, i4);
            boolean zA = a(str, i4, 'T');
            if (!zA && str.length() <= i4) {
                return new GregorianCalendar(iF3, iF4 - 1, iF5).getTime();
            }
            if (zA) {
                int i5 = i3 + 5;
                int iF6 = f(str, i3 + 3, i5);
                if (a(str, i5, ':')) {
                    i5 = i3 + 6;
                }
                int i6 = i5 + 2;
                iF2 = f(str, i5, i6);
                if (a(str, i6, ':')) {
                    i6 = i5 + 3;
                }
                if (str.length() <= i6 || (cCharAt = str.charAt(i6)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i = iF6;
                    i4 = i6;
                    iPow = 0;
                    iF = 0;
                } else {
                    int i7 = i6 + 2;
                    iF = f(str, i6, i7);
                    if (iF > 59 && iF < 63) {
                        iF = 59;
                    }
                    if (a(str, i7, '.')) {
                        int i8 = i6 + 3;
                        int iC = c(str, i6 + 4);
                        int iMin = Math.min(iC, i6 + 6);
                        iPow = (int) (Math.pow(10.0d, 3 - (iMin - i8)) * ((double) f(str, i8, iMin)));
                        i = iF6;
                        i4 = iC;
                    } else {
                        i = iF6;
                        i4 = i7;
                        iPow = 0;
                    }
                }
            } else {
                i = 0;
                iPow = 0;
                iF = 0;
                iF2 = 0;
            }
            if (str.length() <= i4) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 == 'Z') {
                timeZone = a;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i4);
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = a;
                } else {
                    String str2 = "GMT" + strSubstring;
                    TimeZone timeZone2 = TimeZone.getTimeZone(str2);
                    String id = timeZone2.getID();
                    if (!id.equals(str2) && !id.replace(":", "").equals(str2)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone2.getID());
                    }
                    timeZone = timeZone2;
                }
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, iF3);
            gregorianCalendar.set(2, iF4 - 1);
            gregorianCalendar.set(5, iF5);
            gregorianCalendar.set(11, i);
            gregorianCalendar.set(12, iF2);
            gregorianCalendar.set(13, iF);
            gregorianCalendar.set(14, iPow);
            return gregorianCalendar.getTime();
        } catch (IllegalArgumentException e) {
            e = e;
            throw new JsonDataException("Not an RFC 3339 date: " + str, e);
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
            throw new JsonDataException("Not an RFC 3339 date: " + str, e);
        }
    }

    public static int f(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = (i3 * 10) - iDigit2;
            i4 = i5;
        }
        return -i3;
    }
}
