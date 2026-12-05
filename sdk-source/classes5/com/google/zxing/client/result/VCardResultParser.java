package com.google.zxing.client.result;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.Result;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class VCardResultParser extends ResultParser {
    public static final Pattern f = Pattern.compile("BEGIN:VCARD", 2);
    public static final Pattern g = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");
    public static final Pattern h = Pattern.compile("\r\n[ \t]");
    public static final Pattern i = Pattern.compile("\\\\[nN]");
    public static final Pattern j = Pattern.compile("\\\\([,;\\\\])");
    public static final Pattern k = Pattern.compile("=");
    public static final Pattern l = Pattern.compile(";");
    public static final Pattern m = Pattern.compile("(?<!\\\\);+");
    public static final Pattern n = Pattern.compile(",");
    public static final Pattern o = Pattern.compile("[;,]");

    public static String g(CharSequence charSequence, String str) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt2 = charSequence.charAt(i2);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    m(byteArrayOutputStream, str, sb);
                    sb.append(cCharAt2);
                } else if (i2 < length - 2 && (cCharAt = charSequence.charAt(i2 + 1)) != '\r' && cCharAt != '\n') {
                    i2 += 2;
                    char cCharAt3 = charSequence.charAt(i2);
                    int hexDigit = ResultParser.parseHexDigit(cCharAt);
                    int hexDigit2 = ResultParser.parseHexDigit(cCharAt3);
                    if (hexDigit >= 0 && hexDigit2 >= 0) {
                        byteArrayOutputStream.write((hexDigit << 4) + hexDigit2);
                    }
                }
            }
            i2++;
        }
        m(byteArrayOutputStream, str, sb);
        return sb.toString();
    }

    public static void h(Iterable<List<String>> iterable) {
        int iIndexOf;
        if (iterable != null) {
            for (List<String> list : iterable) {
                String str = list.get(0);
                String[] strArr = new String[5];
                int i2 = 0;
                int i3 = 0;
                while (i2 < 4 && (iIndexOf = str.indexOf(59, i3)) >= 0) {
                    strArr[i2] = str.substring(i3, iIndexOf);
                    i2++;
                    i3 = iIndexOf + 1;
                }
                strArr[i2] = str.substring(i3);
                StringBuilder sb = new StringBuilder(100);
                l(strArr, 3, sb);
                l(strArr, 1, sb);
                l(strArr, 2, sb);
                l(strArr, 0, sb);
                l(strArr, 4, sb);
                list.set(0, sb.toString().trim());
            }
        }
    }

    public static boolean i(CharSequence charSequence) {
        return charSequence == null || g.matcher(charSequence).matches();
    }

    public static List<String> j(CharSequence charSequence, String str, boolean z, boolean z2) {
        List<List<String>> listK = k(charSequence, str, z, z2);
        if (listK == null || listK.isEmpty()) {
            return null;
        }
        return listK.get(0);
    }

    public static List<List<String>> k(CharSequence charSequence, String str, boolean z, boolean z2) {
        ArrayList arrayList;
        int i2;
        String str2;
        String str3;
        int iIndexOf;
        int i3;
        int i4;
        String strReplaceAll;
        int length = str.length();
        int i5 = 0;
        int i6 = 0;
        ArrayList arrayList2 = null;
        while (i6 < length) {
            int i7 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:]*))?:", 2).matcher(str);
            if (i6 > 0) {
                i6--;
            }
            if (!matcher.find(i6)) {
                break;
            }
            int iEnd = matcher.end(i5);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                String[] strArrSplit = l.split(strGroup);
                int length2 = strArrSplit.length;
                int i8 = i5;
                i2 = i8;
                arrayList = null;
                str2 = null;
                str3 = null;
                while (i8 < length2) {
                    String str4 = strArrSplit[i8];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str4);
                    String[] strArrSplit2 = k.split(str4, i7);
                    if (strArrSplit2.length > 1) {
                        String str5 = strArrSplit2[0];
                        String str6 = strArrSplit2[1];
                        if ("ENCODING".equalsIgnoreCase(str5) && "QUOTED-PRINTABLE".equalsIgnoreCase(str6)) {
                            i2 = 1;
                        } else if ("CHARSET".equalsIgnoreCase(str5)) {
                            str2 = str6;
                        } else if ("VALUE".equalsIgnoreCase(str5)) {
                            str3 = str6;
                        }
                    }
                    i8++;
                    i7 = 2;
                }
            } else {
                arrayList = null;
                i2 = 0;
                str2 = null;
                str3 = null;
            }
            int i9 = iEnd;
            while (true) {
                iIndexOf = str.indexOf(10, i9);
                if (iIndexOf < 0) {
                    break;
                }
                if (iIndexOf < str.length() - 1) {
                    int i10 = iIndexOf + 1;
                    if (str.charAt(i10) == ' ' || str.charAt(i10) == '\t') {
                        i9 = iIndexOf + 2;
                    }
                }
                if (i2 == 0 || ((iIndexOf < 1 || str.charAt(iIndexOf - 1) != '=') && (iIndexOf < 2 || str.charAt(iIndexOf - 2) != '='))) {
                    break;
                }
                i9 = iIndexOf + 1;
            }
            if (iIndexOf < 0) {
                i4 = length;
                i3 = 0;
            } else {
                if (iIndexOf <= iEnd) {
                    i3 = 0;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                    }
                    if (iIndexOf >= 1 && str.charAt(iIndexOf - 1) == '\r') {
                        iIndexOf--;
                    }
                    String strSubstring = str.substring(iEnd, iIndexOf);
                    if (z) {
                        strSubstring = strSubstring.trim();
                    }
                    if (i2 != 0) {
                        strReplaceAll = g(strSubstring, str2);
                        if (z2) {
                            strReplaceAll = m.matcher(strReplaceAll).replaceAll("\n").trim();
                        }
                    } else {
                        if (z2) {
                            strSubstring = m.matcher(strSubstring).replaceAll("\n").trim();
                        }
                        strReplaceAll = j.matcher(i.matcher(h.matcher(strSubstring).replaceAll(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING)).replaceAll("\n")).replaceAll("$1");
                    }
                    if ("uri".equals(str3)) {
                        try {
                            strReplaceAll = URI.create(strReplaceAll).getSchemeSpecificPart();
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    if (arrayList == null) {
                        ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(strReplaceAll);
                        arrayList2.add(arrayList3);
                        i3 = 0;
                    } else {
                        i3 = 0;
                        arrayList.add(0, strReplaceAll);
                        arrayList2.add(arrayList);
                    }
                }
                i4 = iIndexOf + 1;
            }
            i5 = i3;
            i6 = i4;
        }
        return arrayList2;
    }

    public static void l(String[] strArr, int i2, StringBuilder sb) {
        String str = strArr[i2];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(strArr[i2]);
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb.append(str2);
        }
    }

    public static String n(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static String[] o(Collection<List<String>> collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<List<String>> it = collection.iterator();
        while (it.hasNext()) {
            String str = it.next().get(0);
            if (str != null && !str.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(ResultParser.e);
    }

    public static String[] p(Collection<List<String>> collection) {
        String strSubstring;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (List<String> list : collection) {
            String str = list.get(0);
            if (str != null && !str.isEmpty()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= list.size()) {
                        strSubstring = null;
                        break;
                    }
                    strSubstring = list.get(i2);
                    int iIndexOf = strSubstring.indexOf(61);
                    if (iIndexOf < 0) {
                        break;
                    }
                    if ("TYPE".equalsIgnoreCase(strSubstring.substring(0, iIndexOf))) {
                        strSubstring = strSubstring.substring(iIndexOf + 1);
                        break;
                    }
                    i2++;
                }
                arrayList.add(strSubstring);
            }
        }
        return (String[]) arrayList.toArray(ResultParser.e);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public AddressBookParsedResult parse(Result result) {
        String massagedText = ResultParser.getMassagedText(result);
        Matcher matcher = f.matcher(massagedText);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        List<List<String>> listK = k("FN", massagedText, true, false);
        if (listK == null) {
            listK = k("N", massagedText, true, false);
            h(listK);
        }
        List<String> listJ = j("NICKNAME", massagedText, true, false);
        String[] strArrSplit = listJ == null ? null : n.split(listJ.get(0));
        List<List<String>> listK2 = k("TEL", massagedText, true, false);
        List<List<String>> listK3 = k("EMAIL", massagedText, true, false);
        List<String> listJ2 = j("NOTE", massagedText, false, false);
        List<List<String>> listK4 = k("ADR", massagedText, true, true);
        List<String> listJ3 = j("ORG", massagedText, true, true);
        List<String> listJ4 = j("BDAY", massagedText, true, false);
        List<String> list = (listJ4 == null || i(listJ4.get(0))) ? listJ4 : null;
        List<String> listJ5 = j("TITLE", massagedText, true, false);
        List<List<String>> listK5 = k("URL", massagedText, true, false);
        List<String> listJ6 = j("IMPP", massagedText, true, false);
        List<String> listJ7 = j("GEO", massagedText, true, false);
        String[] strArrSplit2 = listJ7 == null ? null : o.split(listJ7.get(0));
        return new AddressBookParsedResult(o(listK), strArrSplit, null, o(listK2), p(listK2), o(listK3), p(listK3), n(listJ6), n(listJ2), o(listK4), p(listK4), n(listJ3), n(list), n(listJ5), o(listK5), (strArrSplit2 == null || strArrSplit2.length == 2) ? strArrSplit2 : null);
    }
}
