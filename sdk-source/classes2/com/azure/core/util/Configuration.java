package com.azure.core.util;

import com.azure.core.implementation.util.EnvironmentConfiguration;
import com.azure.core.util.logging.ClientLogger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Configuration implements Cloneable {
    public static final String PROPERTY_AZURE_AUTHORITY_HOST = "AZURE_AUTHORITY_HOST";
    public static final String PROPERTY_AZURE_CLIENT_CERTIFICATE_PASSWORD = "AZURE_CLIENT_CERTIFICATE_PASSWORD";
    public static final String PROPERTY_AZURE_CLIENT_CERTIFICATE_PATH = "AZURE_CLIENT_CERTIFICATE_PATH";
    public static final String PROPERTY_AZURE_CLIENT_ID = "AZURE_CLIENT_ID";
    public static final String PROPERTY_AZURE_CLIENT_SECRET = "AZURE_CLIENT_SECRET";
    public static final String PROPERTY_AZURE_CLIENT_SEND_CERTIFICATE_CHAIN = "AZURE_CLIENT_SEND_CERTIFICATE_CHAIN";
    public static final String PROPERTY_AZURE_CLOUD = "AZURE_CLOUD";
    public static final String PROPERTY_AZURE_HTTP_CLIENT_IMPLEMENTATION = "AZURE_HTTP_CLIENT_IMPLEMENTATION";
    public static final String PROPERTY_AZURE_HTTP_LOG_DETAIL_LEVEL = "AZURE_HTTP_LOG_DETAIL_LEVEL";
    public static final String PROPERTY_AZURE_IDENTITY_DISABLE_CP1 = "AZURE_IDENTITY_DISABLE_CP1";
    public static final String PROPERTY_AZURE_LOG_LEVEL = "AZURE_LOG_LEVEL";
    public static final String PROPERTY_AZURE_METRICS_DISABLED = "AZURE_METRICS_DISABLED";
    public static final String PROPERTY_AZURE_METRICS_IMPLEMENTATION = "AZURE_METRICS_IMPLEMENTATION";
    public static final String PROPERTY_AZURE_PASSWORD = "AZURE_PASSWORD";
    public static final String PROPERTY_AZURE_POD_IDENTITY_TOKEN_URL = "AZURE_POD_IDENTITY_TOKEN_URL";
    public static final String PROPERTY_AZURE_REGIONAL_AUTHORITY_NAME = "AZURE_REGIONAL_AUTHORITY_NAME";
    public static final String PROPERTY_AZURE_REQUEST_CONNECT_TIMEOUT = "AZURE_REQUEST_CONNECT_TIMEOUT";
    public static final String PROPERTY_AZURE_REQUEST_READ_TIMEOUT = "AZURE_REQUEST_READ_TIMEOUT";
    public static final String PROPERTY_AZURE_REQUEST_RESPONSE_TIMEOUT = "AZURE_REQUEST_RESPONSE_TIMEOUT";
    public static final String PROPERTY_AZURE_REQUEST_RETRY_COUNT = "AZURE_REQUEST_RETRY_COUNT";
    public static final String PROPERTY_AZURE_REQUEST_WRITE_TIMEOUT = "AZURE_REQUEST_WRITE_TIMEOUT";
    public static final String PROPERTY_AZURE_RESOURCE_GROUP = "AZURE_RESOURCE_GROUP";
    public static final String PROPERTY_AZURE_SUBSCRIPTION_ID = "AZURE_SUBSCRIPTION_ID";
    public static final String PROPERTY_AZURE_TELEMETRY_DISABLED = "AZURE_TELEMETRY_DISABLED";
    public static final String PROPERTY_AZURE_TENANT_ID = "AZURE_TENANT_ID";
    public static final String PROPERTY_AZURE_TRACING_DISABLED = "AZURE_TRACING_DISABLED";
    public static final String PROPERTY_AZURE_TRACING_IMPLEMENTATION = "AZURE_TRACING_IMPLEMENTATION";
    public static final String PROPERTY_AZURE_USERNAME = "AZURE_USERNAME";
    public static final String PROPERTY_HTTPS_PROXY = "HTTPS_PROXY";
    public static final String PROPERTY_HTTP_PROXY = "HTTP_PROXY";
    public static final String PROPERTY_IDENTITY_ENDPOINT = "IDENTITY_ENDPOINT";
    public static final String PROPERTY_IDENTITY_HEADER = "IDENTITY_HEADER";
    public static final String PROPERTY_MSI_ENDPOINT = "MSI_ENDPOINT";
    public static final String PROPERTY_MSI_SECRET = "MSI_SECRET";
    public static final String PROPERTY_NO_PROXY = "NO_PROXY";
    public final EnvironmentConfiguration a;
    public final Map<String, String> b;
    public final String c;
    public final Configuration d;
    public final boolean e;
    public static final Configuration f = new Configuration();
    public static final Configuration NONE = new NoopConfiguration();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClientLogger f1245g = new ClientLogger((Class<?>) Configuration.class);

    @Deprecated
    public Configuration() {
        this((Map<String, String>) Collections.emptyMap(), EnvironmentConfiguration.getGlobalConfiguration(), (String) null, (Configuration) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T e(String str, T t) {
        if (CoreUtils.isNullOrEmpty(str)) {
            return t;
        }
        if (t instanceof Byte) {
            return (T) Byte.valueOf(Byte.parseByte(str));
        }
        if (t instanceof Short) {
            return (T) Short.valueOf(Short.parseShort(str));
        }
        if (t instanceof Integer) {
            return (T) Integer.valueOf(Integer.parseInt(str));
        }
        if (t instanceof Long) {
            return (T) Long.valueOf(Long.parseLong(str));
        }
        if (t instanceof Float) {
            return (T) Float.valueOf(Float.parseFloat(str));
        }
        if (t instanceof Double) {
            return (T) Double.valueOf(Double.parseDouble(str));
        }
        return t instanceof Boolean ? (T) Boolean.valueOf(Boolean.parseBoolean(str)) : str;
    }

    public static Configuration getGlobalConfiguration() {
        return f;
    }

    public static /* synthetic */ String i(Function function, String str) {
        return (String) function.apply(str);
    }

    public static /* synthetic */ String j(Function function, String str) {
        return (String) function.apply(str);
    }

    public static /* synthetic */ String k(Function function, String str) {
        return (String) function.apply(str);
    }

    public static /* synthetic */ String l(Function function, String str) {
        return (String) function.apply(str);
    }

    public static Map<String, String> m(ConfigurationSource configurationSource, String str) {
        Objects.requireNonNull(configurationSource, "'source' cannot be null");
        Map<String, String> properties = configurationSource.getProperties(str);
        if (properties == null || properties.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            String key = CoreUtils.isNullOrEmpty(str) ? entry.getKey() : entry.getKey().substring(str.length() + 1);
            String value = entry.getValue();
            ClientLogger clientLogger = f1245g;
            clientLogger.atVerbose().addKeyValue("name", entry.getKey()).log("Got property from configuration source.");
            if (key == null || value == null) {
                clientLogger.atWarning().addKeyValue("name", entry.getKey()).log("Key or value is null, property is ignored.");
            } else {
                map.put(key, value);
            }
        }
        return map;
    }

    public boolean contains(String str) {
        return get(str) != null;
    }

    public String f(String str, String str2, final Function<String, String> function) {
        final String environmentVariable;
        final String systemProperty;
        if (str != null && (systemProperty = this.a.getSystemProperty(str)) != null) {
            f1245g.atVerbose().addKeyValue("systemProperty", str).addKeyValue("value", new Supplier() { // from class: com.azure.core.util.q
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Configuration.i(function, systemProperty);
                }
            }).log("Got property from system property.");
            return systemProperty;
        }
        if (str2 == null || (environmentVariable = this.a.getEnvironmentVariable(str2)) == null) {
            return null;
        }
        f1245g.atVerbose().addKeyValue("envVar", str2).addKeyValue("value", new Supplier() { // from class: com.azure.core.util.r
            @Override // java.util.function.Supplier
            public final Object get() {
                return Configuration.j(function, environmentVariable);
            }
        }).log("Got property from environment variable.");
        return environmentVariable;
    }

    public final String g(String str, Iterable<String> iterable, final Function<String, String> function) {
        if (this.e) {
            return null;
        }
        final String str2 = this.b.get(str);
        if (str2 != null) {
            f1245g.atVerbose().addKeyValue("name", str).addKeyValue("path", this.c).addKeyValue("value", new Supplier() { // from class: com.azure.core.util.o
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Configuration.k(function, str2);
                }
            }).log("Got property value by name.");
            return str2;
        }
        for (String str3 : iterable) {
            final String str4 = this.b.get(str3);
            if (str4 != null) {
                f1245g.atVerbose().addKeyValue("name", str).addKeyValue("path", this.c).addKeyValue("alias", str3).addKeyValue("value", new Supplier() { // from class: com.azure.core.util.p
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return Configuration.l(function, str4);
                    }
                }).log("Got property value by alias.");
                return str4;
            }
        }
        return null;
    }

    public String get(String str) {
        return this.a.get(str);
    }

    public final String h(ConfigurationProperty<?> configurationProperty) {
        Configuration configuration;
        String strG;
        String name = configurationProperty.getName();
        if (!CoreUtils.isNullOrEmpty(name)) {
            String strG2 = g(name, configurationProperty.getAliases(), configurationProperty.getValueSanitizer());
            if (strG2 != null) {
                return strG2;
            }
            if (configurationProperty.isShared() && (configuration = this.d) != null && (strG = configuration.g(name, configurationProperty.getAliases(), configurationProperty.getValueSanitizer())) != null) {
                return strG;
            }
        }
        return f(configurationProperty.getSystemPropertyName(), configurationProperty.getEnvironmentVariableName(), configurationProperty.getValueSanitizer());
    }

    @Deprecated
    public Configuration put(String str, String str2) {
        this.a.put(str, str2);
        return this;
    }

    @Deprecated
    public String remove(String str) {
        return this.a.remove(str);
    }

    public Configuration(ConfigurationSource configurationSource, EnvironmentConfiguration environmentConfiguration, String str, Configuration configuration) {
        this(m(configurationSource, str), environmentConfiguration, str, configuration);
    }

    @Override // 
    @Deprecated
    /* JADX INFO: renamed from: clone */
    public Configuration mo339clone() {
        return new Configuration(this.b, new EnvironmentConfiguration(this.a), this.c, this.d);
    }

    public boolean contains(ConfigurationProperty<?> configurationProperty) {
        Objects.requireNonNull(configurationProperty, "'property' can't be null");
        return h(configurationProperty) != null;
    }

    public <T> T get(String str, T t) {
        return (T) e(get(str), t);
    }

    public Configuration(Map<String, String> map, EnvironmentConfiguration environmentConfiguration, String str, Configuration configuration) {
        this.b = map;
        this.e = map.isEmpty();
        Objects.requireNonNull(environmentConfiguration, "'environmentConfiguration' cannot be null");
        this.a = environmentConfiguration;
        this.c = str;
        this.d = configuration;
    }

    public <T> T get(String str, Function<String, T> function) {
        Objects.requireNonNull(function, "'converter' can't be null");
        return function.apply(get(str));
    }

    public <T> T get(ConfigurationProperty<T> configurationProperty) {
        Objects.requireNonNull(configurationProperty, "'property' cannot be null");
        String strH = h(configurationProperty);
        if (strH == null) {
            if (!configurationProperty.isRequired()) {
                return configurationProperty.getDefaultValue();
            }
            throw f1245g.atError().addKeyValue("name", configurationProperty.getName()).addKeyValue("path", this.c).log((RuntimeException) new IllegalArgumentException("Missing required property."));
        }
        try {
            return configurationProperty.getConverter().apply(strH);
        } catch (RuntimeException e) {
            throw f1245g.atError().addKeyValue("name", configurationProperty.getName()).addKeyValue("path", this.c).addKeyValue("value", configurationProperty.getValueSanitizer().apply(strH)).log(e);
        }
    }
}
