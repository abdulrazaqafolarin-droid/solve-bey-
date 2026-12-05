package com.azure.core.http;

import androidx.webkit.ProxyConfig;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.Configuration;
import com.azure.core.util.ConfigurationProperty;
import com.azure.core.util.ConfigurationPropertyBuilder;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ProxyOptions {
    public static final ClientLogger f = new ClientLogger((Class<?>) ProxyOptions.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f1182g = Pattern.compile("(?<!\\\\)\\|");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f1183h = Pattern.compile("(?<!\\\\),");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f1184i = Pattern.compile("(?<!\\\\)\\.");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f1185j = Pattern.compile("\\*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ConfigurationProperty<String> f1186k = ConfigurationPropertyBuilder.ofString("http.proxy.non-proxy-hosts").shared(true).logValue(true).build();
    public static final ConfigurationProperty<String> l = ConfigurationPropertyBuilder.ofString("http.proxy.hostname").shared(true).logValue(true).build();
    public static final ConfigurationProperty<Integer> m = ConfigurationPropertyBuilder.ofInteger("http.proxy.port").shared(true).defaultValue(443).build();
    public static final ConfigurationProperty<String> n = ConfigurationPropertyBuilder.ofString("http.proxy.username").shared(true).logValue(true).build();
    public static final ConfigurationProperty<String> o = ConfigurationPropertyBuilder.ofString("http.proxy.password").shared(true).build();
    public final InetSocketAddress a;
    public final Type b;
    public String c;
    public String d;
    public String e;

    public static class ConfigurationProperties {
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SOCKS4' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Type {
        public static final Type HTTP = new Type("HTTP", 0, Proxy.Type.HTTP);
        public static final Type SOCKS4;
        public static final Type SOCKS5;
        public static final /* synthetic */ Type[] a;
        private final Proxy.Type proxyType;

        static {
            Proxy.Type type = Proxy.Type.SOCKS;
            SOCKS4 = new Type("SOCKS4", 1, type);
            SOCKS5 = new Type("SOCKS5", 2, type);
            a = d();
        }

        public Type(String str, int i2, Proxy.Type type) {
            super(str, i2);
            this.proxyType = type;
        }

        public static /* synthetic */ Type[] d() {
            return new Type[]{HTTP, SOCKS4, SOCKS5};
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) a.clone();
        }

        public Proxy.Type toProxyType() {
            return this.proxyType;
        }
    }

    public ProxyOptions(Type type, InetSocketAddress inetSocketAddress) {
        this.b = type;
        this.a = inetSocketAddress;
    }

    public static ProxyOptions a(Configuration configuration, boolean z) {
        String str = (String) configuration.get(l);
        if (CoreUtils.isNullOrEmpty(str)) {
            return null;
        }
        return e(str, ((Integer) configuration.get(m)).intValue(), (String) configuration.get(f1186k), (String) configuration.get(n), (String) configuration.get(o), z);
    }

    public static ProxyOptions b(Configuration configuration, boolean z, String str) {
        int i2;
        String str2 = configuration.get(str + ".proxyHost");
        if (CoreUtils.isNullOrEmpty(str2)) {
            return null;
        }
        try {
            i2 = Integer.parseInt(configuration.get(str + ".proxyPort"));
        } catch (NumberFormatException unused) {
            i2 = "https".equals(str) ? 443 : 80;
        }
        return e(str2, i2, configuration.get("http.nonProxyHosts"), configuration.get(str + ".proxyUser"), configuration.get(str + ".proxyPassword"), z);
    }

    public static ProxyOptions c(Configuration configuration, boolean z) {
        if (configuration == Configuration.NONE) {
            return null;
        }
        if (Boolean.parseBoolean(configuration.get("java.net.useSystemProxies"))) {
            ProxyOptions proxyOptionsD = d(configuration, z, Configuration.PROPERTY_HTTPS_PROXY);
            if (proxyOptionsD != null) {
                f.verbose("Using proxy created from HTTPS_PROXY environment variable.");
                return proxyOptionsD;
            }
            ProxyOptions proxyOptionsD2 = d(configuration, z, Configuration.PROPERTY_HTTP_PROXY);
            if (proxyOptionsD2 != null) {
                f.verbose("Using proxy created from HTTP_PROXY environment variable.");
                return proxyOptionsD2;
            }
        }
        ProxyOptions proxyOptionsA = a(configuration, z);
        if (proxyOptionsA != null) {
            return proxyOptionsA;
        }
        ProxyOptions proxyOptionsB = b(configuration, z, "https");
        if (proxyOptionsB != null) {
            f.verbose("Using proxy created from JVM HTTPS system properties.");
            return proxyOptionsB;
        }
        ProxyOptions proxyOptionsB2 = b(configuration, z, ProxyConfig.MATCH_HTTP);
        if (proxyOptionsB2 == null) {
            return null;
        }
        f.verbose("Using proxy created from JVM HTTP system properties.");
        return proxyOptionsB2;
    }

    public static ProxyOptions d(Configuration configuration, boolean z, String str) {
        String str2 = configuration.get(str);
        if (CoreUtils.isNullOrEmpty(str2)) {
            return null;
        }
        try {
            URL urlCreateUrl = ImplUtils.createUrl(str2);
            int defaultPort = urlCreateUrl.getPort() == -1 ? urlCreateUrl.getDefaultPort() : urlCreateUrl.getPort();
            ProxyOptions proxyOptions = new ProxyOptions(Type.HTTP, z ? InetSocketAddress.createUnresolved(urlCreateUrl.getHost(), defaultPort) : new InetSocketAddress(urlCreateUrl.getHost(), defaultPort));
            String str3 = configuration.get(Configuration.PROPERTY_NO_PROXY);
            if (!CoreUtils.isNullOrEmpty(str3)) {
                proxyOptions.e = g(str3);
                f.atVerbose().addKeyValue("regex", proxyOptions.e).log("Using non-proxy hosts");
            }
            String userInfo = urlCreateUrl.getUserInfo();
            if (userInfo != null) {
                String[] strArrSplit = userInfo.split(":", 2);
                if (strArrSplit.length == 2) {
                    try {
                        String str4 = strArrSplit[0];
                        Charset charset = StandardCharsets.UTF_8;
                        proxyOptions.setCredentials(URLDecoder.decode(str4, charset.toString()), URLDecoder.decode(strArrSplit[1], charset.toString()));
                    } catch (UnsupportedEncodingException unused) {
                        return null;
                    }
                }
            }
            return proxyOptions;
        } catch (MalformedURLException unused2) {
            f.atWarning().addKeyValue(LoggingKeys.URL_KEY, str).log("URL is invalid and is being ignored.");
            return null;
        }
    }

    public static ProxyOptions e(String str, int i2, String str2, String str3, String str4, boolean z) {
        ProxyOptions proxyOptions = new ProxyOptions(Type.HTTP, z ? InetSocketAddress.createUnresolved(str, i2) : new InetSocketAddress(str, i2));
        if (!CoreUtils.isNullOrEmpty(str2)) {
            proxyOptions.e = f(str2);
            f.atVerbose().addKeyValue("regex", proxyOptions.e).log("Using non-proxy host regex");
        }
        if (str3 != null && str4 != null) {
            proxyOptions.setCredentials(str3, str4);
        }
        return proxyOptions;
    }

    public static String f(String str) {
        return h(f1182g.split(str));
    }

    public static ProxyOptions fromConfiguration(Configuration configuration) {
        return fromConfiguration(configuration, false);
    }

    public static String g(String str) {
        return h(f1183h.split(str));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    public static String h(String[] strArr) {
        String str;
        String strQuote;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (i2 > 0) {
                sb.append("|");
            }
            String strSubstring = strArr[i2];
            String str2 = "";
            try {
                if (strSubstring.startsWith(".")) {
                    strSubstring = strSubstring.substring(1);
                } else if (strSubstring.startsWith(".?") || strSubstring.startsWith("*?")) {
                    strSubstring = strSubstring.substring(2);
                } else if (strSubstring.startsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    strSubstring = strSubstring.substring(1);
                } else if (strSubstring.startsWith(".*?")) {
                    strSubstring = strSubstring.substring(3);
                } else {
                    if (strSubstring.startsWith(".*")) {
                        strSubstring = strSubstring.substring(2);
                    } else {
                        str = "";
                    }
                    if (strSubstring.endsWith(".")) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    } else if (!strSubstring.endsWith(".?") || strSubstring.endsWith("*?")) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 3);
                    } else if (strSubstring.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    } else if (strSubstring.endsWith(".*?")) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
                    } else {
                        if (strSubstring.endsWith(".*")) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 3);
                        }
                        strQuote = Pattern.compile(f1185j.matcher(f1184i.matcher(strSubstring).replaceAll("\\\\.")).replaceAll("\\.*?")).pattern();
                        sb.append("(");
                        sb.append(str);
                        sb.append(strQuote);
                        sb.append(str2);
                        sb.append(")");
                    }
                    str2 = ".*?";
                    strQuote = Pattern.compile(f1185j.matcher(f1184i.matcher(strSubstring).replaceAll("\\\\.")).replaceAll("\\.*?")).pattern();
                    sb.append("(");
                    sb.append(str);
                    sb.append(strQuote);
                    sb.append(str2);
                    sb.append(")");
                }
                if (strSubstring.endsWith(".")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                } else if (!strSubstring.endsWith(".?")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 3);
                } else if (strSubstring.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                } else if (strSubstring.endsWith(".*?")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
                } else {
                    if (strSubstring.endsWith(".*")) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 3);
                    }
                    strQuote = Pattern.compile(f1185j.matcher(f1184i.matcher(strSubstring).replaceAll("\\\\.")).replaceAll("\\.*?")).pattern();
                    sb.append("(");
                    sb.append(str);
                    sb.append(strQuote);
                    sb.append(str2);
                    sb.append(")");
                }
                strQuote = Pattern.compile(f1185j.matcher(f1184i.matcher(strSubstring).replaceAll("\\\\.")).replaceAll("\\.*?")).pattern();
            } catch (PatternSyntaxException unused) {
                strQuote = Pattern.quote(strSubstring);
            }
            str = ".*?";
            str2 = ".*?";
            sb.append("(");
            sb.append(str);
            sb.append(strQuote);
            sb.append(str2);
            sb.append(")");
        }
        return sb.toString();
    }

    public InetSocketAddress getAddress() {
        return this.a;
    }

    public String getNonProxyHosts() {
        return this.e;
    }

    public String getPassword() {
        return this.d;
    }

    public Type getType() {
        return this.b;
    }

    public String getUsername() {
        return this.c;
    }

    public ProxyOptions setCredentials(String str, String str2) {
        Objects.requireNonNull(str, "'username' cannot be null.");
        this.c = str;
        Objects.requireNonNull(str2, "'password' cannot be null.");
        this.d = str2;
        return this;
    }

    public ProxyOptions setNonProxyHosts(String str) {
        this.e = f(str);
        return this;
    }

    public static ProxyOptions fromConfiguration(Configuration configuration, boolean z) {
        if (configuration == null) {
            configuration = Configuration.getGlobalConfiguration();
        }
        return c(configuration, z);
    }
}
