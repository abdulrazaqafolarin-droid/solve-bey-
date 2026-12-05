package com.bytedance.sdk.component.oq.kq;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class rjo {
    private static final char[] fou = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    final int bob;
    private final String csi;
    private final String dgq;
    final String kq;
    private final String nn;
    final String oq;
    private final String rhi;
    private final List<String> rjo;
    private final List<String> syt;

    public static final class kq {
        String fou;
        String kq;
        final List<String> rhi;
        List<String> rjo;
        String syt;
        String oq = "";
        String bob = "";
        int csi = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.oq.kq.rjo$kq$kq, reason: collision with other inner class name */
        public enum EnumC0040kq {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public kq() {
            ArrayList arrayList = new ArrayList();
            this.rhi = arrayList;
            arrayList.add("");
        }

        private boolean csi(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean rhi(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public kq bob(String str) {
            if (str != null) {
                return kq(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public kq fou(String str) {
            this.rjo = str != null ? rjo.oq(rjo.kq(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public kq kq(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.kq = "http";
            } else {
                if (!str.equalsIgnoreCase(TournamentShareDialogURIBuilder.scheme)) {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                this.kq = TournamentShareDialogURIBuilder.scheme;
            }
            return this;
        }

        public kq oq(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strCsi = csi(str, 0, str.length());
            if (strCsi == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.fou = strCsi;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.kq);
            sb.append("://");
            if (!this.oq.isEmpty() || !this.bob.isEmpty()) {
                sb.append(this.oq);
                if (!this.bob.isEmpty()) {
                    sb.append(':');
                    sb.append(this.bob);
                }
                sb.append('@');
            }
            if (this.fou.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.fou);
                sb.append(']');
            } else {
                sb.append(this.fou);
            }
            int iKq = kq();
            if (iKq != rjo.kq(this.kq)) {
                sb.append(':');
                sb.append(iKq);
            }
            rjo.kq(sb, this.rhi);
            if (this.rjo != null) {
                sb.append('?');
                rjo.oq(sb, this.rjo);
            }
            if (this.syt != null) {
                sb.append('#');
                sb.append(this.syt);
            }
            return sb.toString();
        }

        private static String csi(String str, int i, int i2) {
            return com.bytedance.sdk.component.oq.kq.oq.dgq.kq(rjo.kq(str, i, i2, false));
        }

        private void bob() {
            List<String> list = this.rhi;
            if (list.remove(list.size() - 1).isEmpty() && !this.rhi.isEmpty()) {
                List<String> list2 = this.rhi;
                list2.set(list2.size() - 1, "");
            } else {
                this.rhi.add("");
            }
        }

        private static int fou(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static int rhi(String str, int i, int i2) {
            try {
                int i3 = Integer.parseInt(rjo.kq(str, i, i2, "", false, false, false, true, null));
                if (i3 <= 0 || i3 > 65535) {
                    return -1;
                }
                return i3;
            } catch (NumberFormatException unused) {
            }
        }

        public rjo oq() {
            if (this.kq != null) {
                if (this.fou != null) {
                    return new rjo(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int bob(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public int kq() {
            int i = this.csi;
            return i != -1 ? i : rjo.kq(this.kq);
        }

        private kq kq(String str, boolean z2) {
            int i = 0;
            do {
                int iKq = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, i, str.length(), "/\\");
                kq(str, i, iKq, iKq < str.length(), z2);
                i = iKq + 1;
            } while (i <= str.length());
            return this;
        }

        private static int oq(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public kq kq(String str, String str2) {
            if (str != null) {
                if (this.rjo == null) {
                    this.rjo = new ArrayList();
                }
                this.rjo.add(rjo.kq(str, " \"'<>#&=", true, false, true, true));
                this.rjo.add(str2 != null ? rjo.kq(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public EnumC0040kq kq(rjo rjoVar, String str) {
            int iKq;
            int i;
            int iKq2 = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, 0, str.length());
            int iOq = com.bytedance.sdk.component.oq.kq.oq.dgq.oq(str, iKq2, str.length());
            if (oq(str, iKq2, iOq) != -1) {
                if (str.regionMatches(true, iKq2, "https:", 0, 6)) {
                    this.kq = TournamentShareDialogURIBuilder.scheme;
                    iKq2 += 6;
                } else if (str.regionMatches(true, iKq2, "http:", 0, 5)) {
                    this.kq = "http";
                    iKq2 += 5;
                } else {
                    return EnumC0040kq.UNSUPPORTED_SCHEME;
                }
            } else if (rjoVar != null) {
                this.kq = rjoVar.kq;
            } else {
                return EnumC0040kq.MISSING_SCHEME;
            }
            int iBob = bob(str, iKq2, iOq);
            char c = '?';
            char c2 = '#';
            if (iBob < 2 && rjoVar != null && rjoVar.kq.equals(this.kq)) {
                this.oq = rjoVar.oq();
                this.bob = rjoVar.bob();
                this.fou = rjoVar.oq;
                this.csi = rjoVar.bob;
                this.rhi.clear();
                this.rhi.addAll(rjoVar.fou());
                if (iKq2 == iOq || str.charAt(iKq2) == '#') {
                    fou(rjoVar.csi());
                }
            } else {
                boolean z2 = false;
                boolean z3 = false;
                int i2 = iKq2 + iBob;
                while (true) {
                    iKq = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, i2, iOq, "@/\\?#");
                    byte bCharAt = iKq != iOq ? str.charAt(iKq) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c2 || bCharAt == 47 || bCharAt == 92 || bCharAt == c) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z2) {
                            int iKq3 = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, i2, iKq, ':');
                            i = iKq;
                            String strKq = rjo.kq(str, i2, iKq3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z3) {
                                strKq = this.oq + "%40" + strKq;
                            }
                            this.oq = strKq;
                            if (iKq3 != i) {
                                this.bob = rjo.kq(str, iKq3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z2 = true;
                            }
                            z3 = true;
                        } else {
                            i = iKq;
                            this.bob += "%40" + rjo.kq(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int iFou = fou(str, i2, iKq);
                int i3 = iFou + 1;
                if (i3 < iKq) {
                    this.fou = csi(str, i2, iFou);
                    int iRhi = rhi(str, i3, iKq);
                    this.csi = iRhi;
                    if (iRhi == -1) {
                        return EnumC0040kq.INVALID_PORT;
                    }
                } else {
                    this.fou = csi(str, i2, iFou);
                    this.csi = rjo.kq(this.kq);
                }
                if (this.fou == null) {
                    return EnumC0040kq.INVALID_HOST;
                }
                iKq2 = iKq;
            }
            int iKq4 = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, iKq2, iOq, "?#");
            kq(str, iKq2, iKq4);
            if (iKq4 < iOq && str.charAt(iKq4) == '?') {
                int iKq5 = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, iKq4, iOq, '#');
                this.rjo = rjo.oq(rjo.kq(str, iKq4 + 1, iKq5, " \"'<>#", true, false, true, true, null));
                iKq4 = iKq5;
            }
            if (iKq4 < iOq && str.charAt(iKq4) == '#') {
                this.syt = rjo.kq(str, 1 + iKq4, iOq, "", true, false, false, false, null);
            }
            return EnumC0040kq.SUCCESS;
        }

        private void kq(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.rhi;
                list.set(list.size() - 1, "");
            } else {
                this.rhi.clear();
                this.rhi.add("");
                i++;
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, i3, i2, "/\\");
                boolean z2 = i < i2;
                kq(str, i3, i, z2, true);
                if (z2) {
                    i++;
                }
            }
        }

        private void kq(String str, int i, int i2, boolean z2, boolean z3) {
            String strKq = rjo.kq(str, i, i2, " \"<>^`{}|/\\?#", z3, false, false, true, null);
            if (csi(strKq)) {
                return;
            }
            if (rhi(strKq)) {
                bob();
                return;
            }
            List<String> list = this.rhi;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.rhi;
                list2.set(list2.size() - 1, strKq);
            } else {
                this.rhi.add(strKq);
            }
            if (z2) {
                this.rhi.add("");
            }
        }
    }

    public rjo(kq kqVar) {
        this.kq = kqVar.kq;
        this.csi = kq(kqVar.oq, false);
        this.rhi = kq(kqVar.bob, false);
        this.oq = kqVar.fou;
        this.bob = kqVar.kq();
        this.rjo = kq(kqVar.rhi, false);
        List<String> list = kqVar.rjo;
        this.syt = list != null ? kq(list, true) : null;
        String str = kqVar.syt;
        this.dgq = str != null ? kq(str, false) : null;
        this.nn = kqVar.toString();
    }

    public String bob() {
        if (this.rhi.isEmpty()) {
            return "";
        }
        return this.nn.substring(this.nn.indexOf(58, this.kq.length() + 3) + 1, this.nn.indexOf(64));
    }

    public String csi() {
        if (this.syt == null) {
            return null;
        }
        int iIndexOf = this.nn.indexOf(63) + 1;
        String str = this.nn;
        return this.nn.substring(iIndexOf, com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, iIndexOf, str.length(), '#'));
    }

    public boolean equals(Object obj) {
        return (obj instanceof rjo) && ((rjo) obj).nn.equals(this.nn);
    }

    public List<String> fou() {
        int iIndexOf = this.nn.indexOf(47, this.kq.length() + 3);
        String str = this.nn;
        int iKq = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iKq) {
            int i = iIndexOf + 1;
            int iKq2 = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(this.nn, i, iKq, '/');
            arrayList.add(this.nn.substring(i, iKq2));
            iIndexOf = iKq2;
        }
        return arrayList;
    }

    public int hashCode() {
        return this.nn.hashCode();
    }

    public URL kq() {
        try {
            return new URL(this.nn);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String oq() {
        if (this.csi.isEmpty()) {
            return "";
        }
        int length = this.kq.length() + 3;
        String str = this.nn;
        return this.nn.substring(length, com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str, length, str.length(), ":@"));
    }

    public String toString() {
        return this.nn;
    }

    public static int kq(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals(TournamentShareDialogURIBuilder.scheme) ? 443 : -1;
    }

    public static rjo bob(String str) {
        kq kqVar = new kq();
        if (kqVar.kq((rjo) null, str) == kq.EnumC0040kq.SUCCESS) {
            return kqVar.oq();
        }
        return null;
    }

    public static void kq(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public static void oq(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static String kq(String str, boolean z2) {
        return kq(str, 0, str.length(), z2);
    }

    private List<String> kq(List<String> list, boolean z2) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? kq(str, z2) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> oq(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static String kq(String str, int i, int i2, boolean z2) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z2)) {
                com.bytedance.sdk.component.oq.kq.oq.kq kqVar = new com.bytedance.sdk.component.oq.kq.oq.kq();
                kqVar.kq(str, i, i3);
                kq(kqVar, str, i3, i2, z2);
                return kqVar.bob();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static void kq(com.bytedance.sdk.component.oq.kq.oq.kq kqVar, String str, int i, int i2, boolean z2) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iKq = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str.charAt(i + 1));
                int iKq2 = com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str.charAt(i3));
                if (iKq != -1 && iKq2 != -1) {
                    kqVar.oq((iKq << 4) + iKq2);
                    i = i3;
                } else {
                    kqVar.kq(iCodePointAt);
                }
            } else if (iCodePointAt == 43 && z2) {
                kqVar.oq(32);
            } else {
                kqVar.kq(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static boolean kq(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.oq.kq.oq.dgq.kq(str.charAt(i3)) != -1;
    }

    public static String kq(String str, int i, int i2, String str2, boolean z2, boolean z3, boolean z4, boolean z5, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z5)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z2 && (!z3 || kq(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z4))) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            com.bytedance.sdk.component.oq.kq.oq.kq kqVar = new com.bytedance.sdk.component.oq.kq.oq.kq();
            kqVar.kq(str, i, iCharCount);
            kq(kqVar, str, iCharCount, i2, str2, z2, z3, z4, z5, charset);
            return kqVar.bob();
        }
        return str.substring(i, i2);
    }

    public static void kq(com.bytedance.sdk.component.oq.kq.oq.kq kqVar, String str, int i, int i2, String str2, boolean z2, boolean z3, boolean z4, boolean z5, Charset charset) {
        com.bytedance.sdk.component.oq.kq.oq.kq kqVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z2 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z4) {
                    kqVar.kq(z2 ? "+" : "%2B");
                } else if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z5) && str2.indexOf(iCodePointAt) == -1 && (iCodePointAt != 37 || (z2 && (!z3 || kq(str, i, i2)))))) {
                    kqVar.kq(iCodePointAt);
                } else {
                    if (kqVar2 == null) {
                        kqVar2 = new com.bytedance.sdk.component.oq.kq.oq.kq();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.oq.kq.oq.dgq.kq)) {
                        kqVar2.kq(str, i, Character.charCount(iCodePointAt) + i, charset);
                    } else {
                        kqVar2.kq(iCodePointAt);
                    }
                    while (!kqVar2.kq()) {
                        byte bOq = kqVar2.oq();
                        kqVar.oq(37);
                        char[] cArr = fou;
                        kqVar.oq((int) cArr[((bOq & 255) >> 4) & 15]);
                        kqVar.oq((int) cArr[bOq & 15]);
                    }
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static String kq(String str, String str2, boolean z2, boolean z3, boolean z4, boolean z5) {
        return kq(str, 0, str.length(), str2, z2, z3, z4, z5, null);
    }
}
