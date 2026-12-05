package com.tiktok.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TimeUtil {
    public static DateFormat a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM-dd");

    public static String dateStr(int i) {
        Calendar calendar = Calendar.getInstance();
        if (i != 0) {
            calendar.add(5, i);
        }
        return b.format(calendar.getTime());
    }

    public static String getISO8601Timestamp(Date date) {
        a.setTimeZone(TimeZone.getTimeZone("UTC"));
        return a.format(date);
    }

    public static boolean isNowAfter(String str, int i) {
        return dateStr(-i).equals(str);
    }
}
