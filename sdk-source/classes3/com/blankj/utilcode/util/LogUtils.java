package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import androidx.collection.SimpleArrayMap;
import com.facebook.internal.security.CertificateUtil;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class LogUtils {
    public static final int A = 7;
    public static final int D = 3;
    public static final int E = 6;
    public static final int I = 4;
    public static final int V = 2;
    public static final int W = 5;
    public static SimpleDateFormat e;
    public static final char[] a = {'V', 'D', 'I', 'W', 'E', 'A'};
    public static final String b = System.getProperty("file.separator");
    public static final String c = System.getProperty("line.separator");
    public static final Config d = new Config();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final SimpleArrayMap<Class, IFormatter> g = new SimpleArrayMap<>();

    public static final class Config {
        public String a;
        public String b;
        public String c;
        public String d;
        public boolean e;
        public boolean f;
        public String g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f1l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f4o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f5p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f6q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f7r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public IFileWriter f8s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public OnConsoleOutputListener f9t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public OnFileOutputListener f10u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public UtilsBridge.FileHead f11v;

        public final Config addFileExtraHead(Map<String, String> map) {
            this.f11v.c(map);
            return this;
        }

        public final <T> Config addFormatter(IFormatter<T> iFormatter) {
            if (iFormatter != null) {
                LogUtils.g.put(LogUtils.s(iFormatter), iFormatter);
            }
            return this;
        }

        public final char getConsoleFilter() {
            return LogUtils.a[this.f2m - 2];
        }

        public final String getDefaultDir() {
            return this.a;
        }

        public final String getDir() {
            String str = this.b;
            return str == null ? this.a : str;
        }

        public final String getFileExtension() {
            return this.d;
        }

        public final char getFileFilter() {
            return LogUtils.a[this.f3n - 2];
        }

        public final String getFilePrefix() {
            return this.c;
        }

        public final String getGlobalTag() {
            return UtilsBridge.C0(this.g) ? "" : this.g;
        }

        public final String getProcessName() {
            String str = this.f7r;
            return str == null ? "" : str.replace(CertificateUtil.DELIMITER, "_");
        }

        public final int getSaveDays() {
            return this.f6q;
        }

        public final int getStackDeep() {
            return this.f4o;
        }

        public final int getStackOffset() {
            return this.f5p;
        }

        public final boolean haveSetOnConsoleOutputListener() {
            return this.f9t != null;
        }

        public final boolean haveSetOnFileOutputListener() {
            return this.f10u != null;
        }

        public final boolean isLog2ConsoleSwitch() {
            return this.f;
        }

        public final boolean isLog2FileSwitch() {
            return this.j;
        }

        public final boolean isLogBorderSwitch() {
            return this.k;
        }

        public final boolean isLogHeadSwitch() {
            return this.i;
        }

        public final boolean isLogSwitch() {
            return this.e;
        }

        public final boolean isSingleTagSwitch() {
            return this.f1l;
        }

        public final Config setBorderSwitch(boolean z2) {
            this.k = z2;
            return this;
        }

        public final Config setConsoleFilter(int i) {
            this.f2m = i;
            return this;
        }

        public final Config setConsoleSwitch(boolean z2) {
            this.f = z2;
            return this;
        }

        public final Config setDir(String str) {
            if (UtilsBridge.C0(str)) {
                this.b = null;
            } else {
                if (!str.endsWith(LogUtils.b)) {
                    str = str + LogUtils.b;
                }
                this.b = str;
            }
            return this;
        }

        public final Config setFileExtension(String str) {
            if (UtilsBridge.C0(str)) {
                this.d = ".txt";
            } else if (str.startsWith(".")) {
                this.d = str;
            } else {
                this.d = "." + str;
            }
            return this;
        }

        public final Config setFileFilter(int i) {
            this.f3n = i;
            return this;
        }

        public final Config setFilePrefix(String str) {
            if (UtilsBridge.C0(str)) {
                this.c = "util";
            } else {
                this.c = str;
            }
            return this;
        }

        public final Config setFileWriter(IFileWriter iFileWriter) {
            this.f8s = iFileWriter;
            return this;
        }

        public final Config setGlobalTag(String str) {
            if (UtilsBridge.C0(str)) {
                this.g = "";
                this.h = true;
            } else {
                this.g = str;
                this.h = false;
            }
            return this;
        }

        public final Config setLog2FileSwitch(boolean z2) {
            this.j = z2;
            return this;
        }

        public final Config setLogHeadSwitch(boolean z2) {
            this.i = z2;
            return this;
        }

        public final Config setLogSwitch(boolean z2) {
            this.e = z2;
            return this;
        }

        public final Config setOnConsoleOutputListener(OnConsoleOutputListener onConsoleOutputListener) {
            this.f9t = onConsoleOutputListener;
            return this;
        }

        public final Config setOnFileOutputListener(OnFileOutputListener onFileOutputListener) {
            this.f10u = onFileOutputListener;
            return this;
        }

        public final Config setSaveDays(@IntRange(from = 1) int i) {
            this.f6q = i;
            return this;
        }

        public final Config setSingleTagSwitch(boolean z2) {
            this.f1l = z2;
            return this;
        }

        public final Config setStackDeep(@IntRange(from = 1) int i) {
            this.f4o = i;
            return this;
        }

        public final Config setStackOffset(@IntRange(from = 0) int i) {
            this.f5p = i;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("process: ");
            sb.append(getProcessName());
            sb.append(LogUtils.c);
            sb.append("logSwitch: ");
            sb.append(isLogSwitch());
            sb.append(LogUtils.c);
            sb.append("consoleSwitch: ");
            sb.append(isLog2ConsoleSwitch());
            sb.append(LogUtils.c);
            sb.append("tag: ");
            sb.append(getGlobalTag().equals("") ? "null" : getGlobalTag());
            sb.append(LogUtils.c);
            sb.append("headSwitch: ");
            sb.append(isLogHeadSwitch());
            sb.append(LogUtils.c);
            sb.append("fileSwitch: ");
            sb.append(isLog2FileSwitch());
            sb.append(LogUtils.c);
            sb.append("dir: ");
            sb.append(getDir());
            sb.append(LogUtils.c);
            sb.append("filePrefix: ");
            sb.append(getFilePrefix());
            sb.append(LogUtils.c);
            sb.append("borderSwitch: ");
            sb.append(isLogBorderSwitch());
            sb.append(LogUtils.c);
            sb.append("singleTagSwitch: ");
            sb.append(isSingleTagSwitch());
            sb.append(LogUtils.c);
            sb.append("consoleFilter: ");
            sb.append(getConsoleFilter());
            sb.append(LogUtils.c);
            sb.append("fileFilter: ");
            sb.append(getFileFilter());
            sb.append(LogUtils.c);
            sb.append("stackDeep: ");
            sb.append(getStackDeep());
            sb.append(LogUtils.c);
            sb.append("stackOffset: ");
            sb.append(getStackOffset());
            sb.append(LogUtils.c);
            sb.append("saveDays: ");
            sb.append(getSaveDays());
            sb.append(LogUtils.c);
            sb.append("formatter: ");
            sb.append(LogUtils.g);
            sb.append(LogUtils.c);
            sb.append("fileWriter: ");
            sb.append(this.f8s);
            sb.append(LogUtils.c);
            sb.append("onConsoleOutputListener: ");
            sb.append(this.f9t);
            sb.append(LogUtils.c);
            sb.append("onFileOutputListener: ");
            sb.append(this.f10u);
            sb.append(LogUtils.c);
            sb.append("fileExtraHeader: ");
            sb.append(this.f11v.f());
            return sb.toString();
        }

        public Config() {
            this.c = "util";
            this.d = ".txt";
            this.e = true;
            this.f = true;
            this.g = "";
            this.h = true;
            this.i = true;
            this.j = false;
            this.k = true;
            this.f1l = true;
            this.f2m = 2;
            this.f3n = 2;
            this.f4o = 1;
            this.f5p = 0;
            this.f6q = -1;
            this.f7r = UtilsBridge.N();
            this.f11v = new UtilsBridge.FileHead("Log");
            if (!UtilsBridge.z0() || Utils.getApp().getExternalFilesDir(null) == null) {
                this.a = Utils.getApp().getFilesDir() + LogUtils.b + "log" + LogUtils.b;
                return;
            }
            this.a = Utils.getApp().getExternalFilesDir(null) + LogUtils.b + "log" + LogUtils.b;
        }

        public final Config addFileExtraHead(String str, String str2) {
            this.f11v.b(str, str2);
            return this;
        }

        public final Config setDir(File file) {
            String str;
            if (file == null) {
                str = null;
            } else {
                str = file.getAbsolutePath() + LogUtils.b;
            }
            this.b = str;
            return this;
        }
    }

    public interface IFileWriter {
        void write(String str, String str2);
    }

    public static abstract class IFormatter<T> {
        public abstract String format(T t2);
    }

    public static final class LogFormatter {
        public static String a(Object obj) {
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
        }

        public static String b(Bundle bundle) {
            Iterator<String> it = bundle.keySet().iterator();
            if (!it.hasNext()) {
                return "Bundle {}";
            }
            StringBuilder sb = new StringBuilder(128);
            sb.append("Bundle { ");
            while (true) {
                String next = it.next();
                Object obj = bundle.get(next);
                sb.append(next);
                sb.append('=');
                if (obj instanceof Bundle) {
                    sb.append(obj == bundle ? "(this Bundle)" : b((Bundle) obj));
                } else {
                    sb.append(LogUtils.n(obj));
                }
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(',');
                sb.append(' ');
            }
        }

        @RequiresApi(api = 16)
        public static void c(ClipData clipData, StringBuilder sb) {
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                sb.append("ClipData.Item {}");
                return;
            }
            sb.append("ClipData.Item { ");
            String htmlText = itemAt.getHtmlText();
            if (htmlText != null) {
                sb.append("H:");
                sb.append(htmlText);
                sb.append("}");
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb.append("T:");
                sb.append(text);
                sb.append("}");
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb.append("U:");
                sb.append(uri);
                sb.append("}");
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent == null) {
                sb.append("NULL");
                sb.append("}");
            } else {
                sb.append("I:");
                sb.append(e(intent));
                sb.append("}");
            }
        }

        public static String d(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                transformerNewTransformer.transform(streamSource, streamResult);
                return streamResult.getWriter().toString().replaceFirst(">", ">" + LogUtils.c);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        public static String e(Intent intent) {
            boolean z2;
            StringBuilder sb = new StringBuilder(128);
            sb.append("Intent { ");
            String action = intent.getAction();
            boolean z3 = false;
            boolean z4 = true;
            if (action != null) {
                sb.append("act=");
                sb.append(action);
                z2 = false;
            } else {
                z2 = true;
            }
            Set<String> categories = intent.getCategories();
            if (categories != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("cat=[");
                for (String str : categories) {
                    if (!z4) {
                        sb.append(',');
                    }
                    sb.append(str);
                    z4 = false;
                }
                sb.append("]");
                z2 = false;
            }
            Uri data = intent.getData();
            if (data != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("dat=");
                sb.append(data);
                z2 = false;
            }
            String type = intent.getType();
            if (type != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("typ=");
                sb.append(type);
                z2 = false;
            }
            int flags = intent.getFlags();
            if (flags != 0) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("flg=0x");
                sb.append(Integer.toHexString(flags));
                z2 = false;
            }
            String str2 = intent.getPackage();
            if (str2 != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("pkg=");
                sb.append(str2);
                z2 = false;
            }
            ComponentName component = intent.getComponent();
            if (component != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("cmp=");
                sb.append(component.flattenToShortString());
                z2 = false;
            }
            Rect sourceBounds = intent.getSourceBounds();
            if (sourceBounds != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("bnds=");
                sb.append(sourceBounds.toShortString());
                z2 = false;
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                if (!z2) {
                    sb.append(' ');
                }
                c(clipData, sb);
                z2 = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(b(extras));
                sb.append('}');
            } else {
                z3 = z2;
            }
            Intent selector = intent.getSelector();
            if (selector != null) {
                if (!z3) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : e(selector));
                sb.append("}");
            }
            sb.append(" }");
            return sb.toString();
        }

        public static String f(Object obj) {
            if (obj instanceof CharSequence) {
                return UtilsBridge.G(obj.toString());
            }
            try {
                return UtilsBridge.U().toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        public static String g(Object obj) {
            return h(obj, -1);
        }

        public static String h(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return a(obj);
            }
            if (obj instanceof Throwable) {
                return UtilsBridge.T((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return b((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return e((Intent) obj);
            }
            if (i == 32) {
                return f(obj);
            }
            return i == 48 ? d(obj.toString()) : obj.toString();
        }
    }

    public interface OnConsoleOutputListener {
        void onConsoleOutput(int i, String str, String str2);
    }

    public interface OnFileOutputListener {
        void onFileOutput(String str, String str2);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TYPE {
    }

    public static final class TagHead {
        public String a;
        public String[] b;
        public String c;

        public TagHead(String str, String[] strArr, String str2) {
            this.a = str;
            this.b = strArr;
            this.c = str2;
        }
    }

    public LogUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void A(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (d.isLogBorderSwitch()) {
                    str2 = "│ " + str2;
                }
                v(i, str, str2);
            }
            if (d.isLogBorderSwitch()) {
                v(i, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            }
        }
    }

    public static void B(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 1100;
        if (i2 <= 0) {
            D(i, str, str2);
            return;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i4 + 1100;
            D(i, str, str2.substring(i4, i5));
            i3++;
            i4 = i5;
        }
        if (i4 != length) {
            D(i, str, str2.substring(i4, length));
        }
    }

    public static void C(int i, String str, String str2) {
        int length = str2.length();
        Config config = d;
        int i2 = 1100;
        int i3 = config.isLogBorderSwitch() ? (length - 113) / 1100 : length / 1100;
        if (i3 <= 0) {
            v(i, str, str2);
            return;
        }
        int i4 = 1;
        if (!config.isLogBorderSwitch()) {
            v(i, str, str2.substring(0, 1100));
            while (i4 < i3) {
                StringBuilder sb = new StringBuilder();
                sb.append(" ");
                sb.append(c);
                int i5 = i2 + 1100;
                sb.append(str2.substring(i2, i5));
                v(i, str, sb.toString());
                i4++;
                i2 = i5;
            }
            if (i2 != length) {
                v(i, str, " " + c + str2.substring(i2, length));
                return;
            }
            return;
        }
        v(i, str, str2.substring(0, 1100) + c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        while (i4 < i3) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" ");
            String str3 = c;
            sb2.append(str3);
            sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb2.append(str3);
            sb2.append("│ ");
            int i6 = i2 + 1100;
            sb2.append(str2.substring(i2, i6));
            sb2.append(str3);
            sb2.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            v(i, str, sb2.toString());
            i4++;
            i2 = i6;
        }
        if (i2 != length - 113) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" ");
            String str4 = c;
            sb3.append(str4);
            sb3.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb3.append(str4);
            sb3.append("│ ");
            sb3.append(str2.substring(i2, length));
            v(i, str, sb3.toString());
        }
    }

    public static void D(int i, String str, String str2) {
        if (!d.isLogBorderSwitch()) {
            v(i, str, str2);
            return;
        }
        for (String str3 : str2.split(c)) {
            v(i, str, "│ " + str3);
        }
    }

    public static String E(int i, Object... objArr) {
        String string;
        if (objArr != null) {
            if (objArr.length == 1) {
                string = m(i, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    sb.append("args");
                    sb.append("[");
                    sb.append(i2);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(n(obj));
                    sb.append(c);
                }
                string = sb.toString();
            }
        } else {
            string = "null";
        }
        return string.length() == 0 ? "log nothing" : string;
    }

    public static String F(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (d.isLogBorderSwitch()) {
            sb.append(" ");
            String str3 = c;
            sb.append(str3);
            sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb.append("│ ");
                    sb.append(str4);
                    sb.append(c);
                }
                sb.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb.append(c);
            }
            String[] strArrSplit = str2.split(c);
            int length = strArrSplit.length;
            while (i2 < length) {
                String str5 = strArrSplit[i2];
                sb.append("│ ");
                sb.append(str5);
                sb.append(c);
                i2++;
            }
            sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb.append(" ");
                sb.append(c);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(c);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    public static TagHead G(String str) {
        Config config = d;
        if (config.h || config.isLogHeadSwitch()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int stackOffset = config.getStackOffset() + 3;
            if (stackOffset >= stackTrace.length) {
                String strQ = q(stackTrace[3]);
                if (config.h && UtilsBridge.C0(str)) {
                    int iIndexOf = strQ.indexOf(46);
                    str = iIndexOf == -1 ? strQ : strQ.substring(0, iIndexOf);
                }
                return new TagHead(str, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[stackOffset];
            String strQ2 = q(stackTraceElement);
            if (config.h && UtilsBridge.C0(str)) {
                int iIndexOf2 = strQ2.indexOf(46);
                str = iIndexOf2 == -1 ? strQ2 : strQ2.substring(0, iIndexOf2);
            }
            if (config.isLogHeadSwitch()) {
                String name = Thread.currentThread().getName();
                String string = new Formatter().format("%s, %s.%s(%s:%d)", name, stackTraceElement.getClassName(), stackTraceElement.getMethodName(), strQ2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str2 = " [" + string + "]: ";
                if (config.getStackDeep() <= 1) {
                    return new TagHead(str, new String[]{string}, str2);
                }
                int iMin = Math.min(config.getStackDeep(), stackTrace.length - stackOffset);
                String[] strArr = new String[iMin];
                strArr[0] = string;
                int length = name.length() + 2;
                String string2 = new Formatter().format("%" + length + "s", "").toString();
                for (int i = 1; i < iMin; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + stackOffset];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", string2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), q(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new TagHead(str, strArr, str2);
            }
        } else {
            str = config.getGlobalTag();
        }
        return new TagHead(str, null, ": ");
    }

    public static void a(Object... objArr) {
        log(7, d.getGlobalTag(), objArr);
    }

    public static void aTag(String str, Object... objArr) {
        log(7, str, objArr);
    }

    public static void dTag(String str, Object... objArr) {
        log(3, str, objArr);
    }

    public static void eTag(String str, Object... objArr) {
        log(6, str, objArr);
    }

    public static void file(Object obj) {
        log(19, d.getGlobalTag(), obj);
    }

    public static Config getConfig() {
        return d;
    }

    public static String getCurrentLogFilePath() {
        return p(new Date());
    }

    public static List<File> getLogFiles() {
        File file = new File(d.getDir());
        if (!file.exists()) {
            return new ArrayList();
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.LogUtils.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                return LogUtils.u(str);
            }
        });
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fileArrListFiles);
        return arrayList;
    }

    public static void iTag(String str, Object... objArr) {
        log(4, str, objArr);
    }

    public static boolean j(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!UtilsBridge.s(file.getParentFile())) {
            return false;
        }
        try {
            k(str, str2);
            boolean zCreateNewFile = file.createNewFile();
            if (zCreateNewFile) {
                z(str, str2);
            }
            return zCreateNewFile;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void json(Object obj) {
        log(35, d.getGlobalTag(), obj);
    }

    public static void k(String str, String str2) {
        File[] fileArrListFiles;
        Config config = d;
        if (config.getSaveDays() > 0 && (fileArrListFiles = new File(str).getParentFile().listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.LogUtils.3
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str3) {
                return LogUtils.u(str3);
            }
        })) != null && fileArrListFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (((long) config.getSaveDays()) * 86400000);
                for (final File file : fileArrListFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(l(name)).getTime() <= time) {
                        f.execute(new Runnable() { // from class: com.blankj.utilcode.util.LogUtils.4
                            @Override // java.lang.Runnable
                            public void run() {
                                if (file.delete()) {
                                    return;
                                }
                                Log.e("LogUtils", "delete " + file + " failed!");
                            }
                        });
                    }
                }
            } catch (ParseException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static String l(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    public static void log(int i, String str, Object... objArr) {
        Config config = d;
        if (config.isLogSwitch()) {
            final int i2 = i & 15;
            int i3 = i & 240;
            if (config.isLog2ConsoleSwitch() || config.isLog2FileSwitch() || i3 == 16) {
                if (i2 >= config.f2m || i2 >= config.f3n) {
                    final TagHead tagHeadG = G(str);
                    final String strE = E(i3, objArr);
                    if (config.isLog2ConsoleSwitch() && i3 != 16 && i2 >= config.f2m) {
                        w(i2, tagHeadG.a, tagHeadG.b, strE);
                    }
                    if ((config.isLog2FileSwitch() || i3 == 16) && i2 >= config.f3n) {
                        f.execute(new Runnable() { // from class: com.blankj.utilcode.util.LogUtils.1
                            @Override // java.lang.Runnable
                            public void run() {
                                LogUtils.x(i2, tagHeadG.a, tagHeadG.c + strE);
                            }
                        });
                    }
                }
            }
        }
    }

    public static String m(int i, Object obj) {
        if (obj == null) {
            return "null";
        }
        if (i == 32) {
            return LogFormatter.h(obj, 32);
        }
        return i == 48 ? LogFormatter.h(obj, 48) : n(obj);
    }

    public static String n(Object obj) {
        IFormatter iFormatter;
        if (obj == null) {
            return "null";
        }
        SimpleArrayMap<Class, IFormatter> simpleArrayMap = g;
        return (simpleArrayMap.isEmpty() || (iFormatter = (IFormatter) simpleArrayMap.get(o(obj))) == null) ? LogFormatter.g(obj) : iFormatter.format(obj);
    }

    public static Class o(Object obj) {
        String string;
        Class<?> cls = obj.getClass();
        if (cls.isAnonymousClass() || cls.isSynthetic()) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces.length == 1) {
                Type rawType = genericInterfaces[0];
                while (rawType instanceof ParameterizedType) {
                    rawType = ((ParameterizedType) rawType).getRawType();
                }
                string = rawType.toString();
            } else {
                Type genericSuperclass = cls.getGenericSuperclass();
                while (genericSuperclass instanceof ParameterizedType) {
                    genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                }
                string = genericSuperclass.toString();
            }
            if (string.startsWith("class ")) {
                string = string.substring(6);
            } else if (string.startsWith("interface ")) {
                string = string.substring(10);
            }
            try {
                return Class.forName(string);
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
            }
        }
        return cls;
    }

    public static String p(Date date) {
        String strSubstring = r().format(date).substring(0, 10);
        StringBuilder sb = new StringBuilder();
        Config config = d;
        sb.append(config.getDir());
        sb.append(config.getFilePrefix());
        sb.append("_");
        sb.append(strSubstring);
        sb.append("_");
        sb.append(config.getProcessName());
        sb.append(config.getFileExtension());
        return sb.toString();
    }

    public static String q(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] strArrSplit = className.split("\\.");
        if (strArrSplit.length > 0) {
            className = strArrSplit[strArrSplit.length - 1];
        }
        int iIndexOf = className.indexOf(36);
        if (iIndexOf != -1) {
            className = className.substring(0, iIndexOf);
        }
        return className + ".java";
    }

    public static SimpleDateFormat r() {
        if (e == null) {
            e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return e;
    }

    public static <T> Class s(IFormatter<T> iFormatter) {
        Type[] genericInterfaces = iFormatter.getClass().getGenericInterfaces();
        Type rawType = ((ParameterizedType) (genericInterfaces.length == 1 ? genericInterfaces[0] : iFormatter.getClass().getGenericSuperclass())).getActualTypeArguments()[0];
        while (rawType instanceof ParameterizedType) {
            rawType = ((ParameterizedType) rawType).getRawType();
        }
        String string = rawType.toString();
        if (string.startsWith("class ")) {
            string = string.substring(6);
        } else if (string.startsWith("interface ")) {
            string = string.substring(10);
        }
        try {
            return Class.forName(string);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void t(String str, String str2) {
        Config config = d;
        if (config.f8s == null) {
            UtilsBridge.i1(str, str2, true);
        } else {
            config.f8s.write(str, str2);
        }
        if (config.f10u != null) {
            config.f10u.onFileOutput(str, str2);
        }
    }

    public static boolean u(String str) {
        return str.matches("^" + d.getFilePrefix() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    public static void v(Object... objArr) {
        log(2, d.getGlobalTag(), objArr);
    }

    public static void vTag(String str, Object... objArr) {
        log(2, str, objArr);
    }

    public static void w(Object... objArr) {
        log(5, d.getGlobalTag(), objArr);
    }

    public static void wTag(String str, Object... objArr) {
        log(5, str, objArr);
    }

    public static void x(int i, String str, String str2) {
        Date date = new Date();
        String str3 = r().format(date);
        String strSubstring = str3.substring(0, 10);
        String strP = p(date);
        if (!j(strP, strSubstring)) {
            Log.e("LogUtils", "create " + strP + " failed!");
            return;
        }
        t(strP, str3.substring(11) + a[i - 2] + "/" + str + str2 + c);
    }

    public static void xml(String str) {
        log(51, d.getGlobalTag(), str);
    }

    public static void y(int i, String str, boolean z2) {
        if (d.isLogBorderSwitch()) {
            v(i, str, z2 ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    public static void z(String str, String str2) {
        Config config = d;
        config.f11v.a("Date of Log", str2);
        t(str, config.f11v.toString());
    }

    public static void d(Object... objArr) {
        log(3, d.getGlobalTag(), objArr);
    }

    public static void e(Object... objArr) {
        log(6, d.getGlobalTag(), objArr);
    }

    public static void file(int i, Object obj) {
        log(i | 16, d.getGlobalTag(), obj);
    }

    public static void i(Object... objArr) {
        log(4, d.getGlobalTag(), objArr);
    }

    public static void json(int i, Object obj) {
        log(i | 32, d.getGlobalTag(), obj);
    }

    public static void v(int i, String str, String str2) {
        Log.println(i, str, str2);
        Config config = d;
        if (config.f9t != null) {
            config.f9t.onConsoleOutput(i, str, str2);
        }
    }

    public static void w(int i, String str, String[] strArr, String str2) {
        if (d.isSingleTagSwitch()) {
            C(i, str, F(i, str, strArr, str2));
            return;
        }
        y(i, str, true);
        A(i, str, strArr);
        B(i, str, str2);
        y(i, str, false);
    }

    public static void xml(int i, String str) {
        log(i | 48, d.getGlobalTag(), str);
    }

    public static void file(String str, Object obj) {
        log(19, str, obj);
    }

    public static void json(String str, Object obj) {
        log(35, str, obj);
    }

    public static void xml(String str, String str2) {
        log(51, str, str2);
    }

    public static void file(int i, String str, Object obj) {
        log(i | 16, str, obj);
    }

    public static void json(int i, String str, Object obj) {
        log(i | 32, str, obj);
    }

    public static void xml(int i, String str, String str2) {
        log(i | 48, str, str2);
    }
}
