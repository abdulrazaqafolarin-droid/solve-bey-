package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class FieldParser {
    public static final Map<String, DataLength> a;
    public static final Map<String, DataLength> b;
    public static final Map<String, DataLength> c;
    public static final Map<String, DataLength> d;

    public static final class DataLength {
        public final boolean a;
        public final int b;

        public DataLength(boolean z, int i) {
            this.a = z;
            this.b = i;
        }

        public static DataLength a(int i) {
            return new DataLength(false, i);
        }

        public static DataLength b(int i) {
            return new DataLength(true, i);
        }
    }

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("00", DataLength.a(18));
        map.put("01", DataLength.a(14));
        map.put("02", DataLength.a(14));
        map.put("10", DataLength.b(20));
        map.put("11", DataLength.a(6));
        map.put("12", DataLength.a(6));
        map.put("13", DataLength.a(6));
        map.put("15", DataLength.a(6));
        map.put("16", DataLength.a(6));
        map.put("17", DataLength.a(6));
        map.put("20", DataLength.a(2));
        map.put("21", DataLength.b(20));
        map.put("22", DataLength.b(29));
        map.put("30", DataLength.b(8));
        map.put("37", DataLength.b(8));
        for (int i = 90; i <= 99; i++) {
            a.put(String.valueOf(i), DataLength.b(30));
        }
        HashMap map2 = new HashMap();
        b = map2;
        map2.put("235", DataLength.b(28));
        map2.put("240", DataLength.b(30));
        map2.put("241", DataLength.b(30));
        map2.put("242", DataLength.b(6));
        map2.put("243", DataLength.b(20));
        map2.put("250", DataLength.b(30));
        map2.put("251", DataLength.b(30));
        map2.put("253", DataLength.b(30));
        map2.put("254", DataLength.b(20));
        map2.put("255", DataLength.b(25));
        map2.put("400", DataLength.b(30));
        map2.put("401", DataLength.b(30));
        map2.put("402", DataLength.a(17));
        map2.put("403", DataLength.b(30));
        map2.put("410", DataLength.a(13));
        map2.put("411", DataLength.a(13));
        map2.put("412", DataLength.a(13));
        map2.put("413", DataLength.a(13));
        map2.put("414", DataLength.a(13));
        map2.put("415", DataLength.a(13));
        map2.put("416", DataLength.a(13));
        map2.put("417", DataLength.a(13));
        map2.put("420", DataLength.b(20));
        map2.put("421", DataLength.b(15));
        map2.put("422", DataLength.a(3));
        map2.put("423", DataLength.b(15));
        map2.put("424", DataLength.a(3));
        map2.put("425", DataLength.b(15));
        map2.put("426", DataLength.a(3));
        map2.put("427", DataLength.b(3));
        map2.put("710", DataLength.b(20));
        map2.put("711", DataLength.b(20));
        map2.put("712", DataLength.b(20));
        map2.put("713", DataLength.b(20));
        map2.put("714", DataLength.b(20));
        map2.put("715", DataLength.b(20));
        c = new HashMap();
        for (int i2 = 310; i2 <= 316; i2++) {
            c.put(String.valueOf(i2), DataLength.a(6));
        }
        for (int i3 = 320; i3 <= 337; i3++) {
            c.put(String.valueOf(i3), DataLength.a(6));
        }
        for (int i4 = 340; i4 <= 357; i4++) {
            c.put(String.valueOf(i4), DataLength.a(6));
        }
        for (int i5 = 360; i5 <= 369; i5++) {
            c.put(String.valueOf(i5), DataLength.a(6));
        }
        Map<String, DataLength> map3 = c;
        map3.put("390", DataLength.b(15));
        map3.put("391", DataLength.b(18));
        map3.put("392", DataLength.b(15));
        map3.put("393", DataLength.b(18));
        map3.put("394", DataLength.a(4));
        map3.put("395", DataLength.a(6));
        map3.put("703", DataLength.b(30));
        map3.put("723", DataLength.b(30));
        HashMap map4 = new HashMap();
        d = map4;
        map4.put("4300", DataLength.b(35));
        map4.put("4301", DataLength.b(35));
        map4.put("4302", DataLength.b(70));
        map4.put("4303", DataLength.b(70));
        map4.put("4304", DataLength.b(70));
        map4.put("4305", DataLength.b(70));
        map4.put("4306", DataLength.b(70));
        map4.put("4307", DataLength.a(2));
        map4.put("4308", DataLength.b(30));
        map4.put("4309", DataLength.a(20));
        map4.put("4310", DataLength.b(35));
        map4.put("4311", DataLength.b(35));
        map4.put("4312", DataLength.b(70));
        map4.put("4313", DataLength.b(70));
        map4.put("4314", DataLength.b(70));
        map4.put("4315", DataLength.b(70));
        map4.put("4316", DataLength.b(70));
        map4.put("4317", DataLength.a(2));
        map4.put("4318", DataLength.b(20));
        map4.put("4319", DataLength.b(30));
        map4.put("4320", DataLength.b(35));
        map4.put("4321", DataLength.a(1));
        map4.put("4322", DataLength.a(1));
        map4.put("4323", DataLength.a(1));
        map4.put("4324", DataLength.a(10));
        map4.put("4325", DataLength.a(10));
        map4.put("4326", DataLength.a(6));
        map4.put("7001", DataLength.a(13));
        map4.put("7002", DataLength.b(30));
        map4.put("7003", DataLength.a(10));
        map4.put("7004", DataLength.b(4));
        map4.put("7005", DataLength.b(12));
        map4.put("7006", DataLength.a(6));
        map4.put("7007", DataLength.b(12));
        map4.put("7008", DataLength.b(3));
        map4.put("7009", DataLength.b(10));
        map4.put("7010", DataLength.b(2));
        map4.put("7011", DataLength.b(10));
        map4.put("7020", DataLength.b(20));
        map4.put("7021", DataLength.b(20));
        map4.put("7022", DataLength.b(20));
        map4.put("7023", DataLength.b(30));
        map4.put("7040", DataLength.a(4));
        map4.put("7240", DataLength.b(20));
        map4.put("8001", DataLength.a(14));
        map4.put("8002", DataLength.b(20));
        map4.put("8003", DataLength.b(30));
        map4.put("8004", DataLength.b(30));
        map4.put("8005", DataLength.a(6));
        map4.put("8006", DataLength.a(18));
        map4.put("8007", DataLength.b(34));
        map4.put("8008", DataLength.b(12));
        map4.put("8009", DataLength.b(50));
        map4.put("8010", DataLength.b(30));
        map4.put("8011", DataLength.b(12));
        map4.put("8012", DataLength.b(20));
        map4.put("8013", DataLength.b(25));
        map4.put("8017", DataLength.a(18));
        map4.put("8018", DataLength.a(18));
        map4.put("8019", DataLength.b(10));
        map4.put("8020", DataLength.b(25));
        map4.put("8026", DataLength.a(18));
        map4.put("8100", DataLength.a(6));
        map4.put("8101", DataLength.a(10));
        map4.put("8102", DataLength.a(2));
        map4.put("8110", DataLength.b(70));
        map4.put("8111", DataLength.a(4));
        map4.put("8112", DataLength.b(70));
        map4.put("8200", DataLength.b(70));
    }

    public static String a(String str) throws NotFoundException {
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() < 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        DataLength dataLength = a.get(str.substring(0, 2));
        if (dataLength != null) {
            return dataLength.a ? c(2, dataLength.b, str) : b(2, dataLength.b, str);
        }
        if (str.length() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, 3);
        DataLength dataLength2 = b.get(strSubstring);
        if (dataLength2 != null) {
            return dataLength2.a ? c(3, dataLength2.b, str) : b(3, dataLength2.b, str);
        }
        if (str.length() < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        DataLength dataLength3 = c.get(strSubstring);
        if (dataLength3 != null) {
            return dataLength3.a ? c(4, dataLength3.b, str) : b(4, dataLength3.b, str);
        }
        DataLength dataLength4 = d.get(str.substring(0, 4));
        if (dataLength4 != null) {
            return dataLength4.a ? c(4, dataLength4.b, str) : b(4, dataLength4.b, str);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static String b(int i, int i2, String str) throws NotFoundException {
        if (str.length() < i) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, i);
        int i3 = i2 + i;
        if (str.length() < i3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring2 = str.substring(i, i3);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String strA = a(str.substring(i3));
        if (strA == null) {
            return str2;
        }
        return str2 + strA;
    }

    public static String c(int i, int i2, String str) throws NotFoundException {
        String strSubstring = str.substring(0, i);
        int iMin = Math.min(str.length(), i2 + i);
        String strSubstring2 = str.substring(i, iMin);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String strA = a(str.substring(iMin));
        if (strA == null) {
            return str2;
        }
        return str2 + strA;
    }
}
