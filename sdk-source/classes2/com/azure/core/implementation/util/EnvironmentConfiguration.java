package com.azure.core.implementation.util;

import com.azure.core.util.Configuration;
import com.azure.core.util.ConfigurationSource;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class EnvironmentConfiguration {
    public static final List<String> d = Arrays.asList(Configuration.PROPERTY_HTTP_PROXY, Configuration.PROPERTY_HTTPS_PROXY, Configuration.PROPERTY_IDENTITY_ENDPOINT, Configuration.PROPERTY_IDENTITY_HEADER, Configuration.PROPERTY_NO_PROXY, Configuration.PROPERTY_MSI_ENDPOINT, Configuration.PROPERTY_MSI_SECRET, Configuration.PROPERTY_AZURE_SUBSCRIPTION_ID, Configuration.PROPERTY_AZURE_USERNAME, Configuration.PROPERTY_AZURE_PASSWORD, Configuration.PROPERTY_AZURE_CLIENT_ID, Configuration.PROPERTY_AZURE_CLIENT_SECRET, Configuration.PROPERTY_AZURE_TENANT_ID, Configuration.PROPERTY_AZURE_CLIENT_CERTIFICATE_PATH, Configuration.PROPERTY_AZURE_CLIENT_CERTIFICATE_PASSWORD, Configuration.PROPERTY_AZURE_IDENTITY_DISABLE_CP1, Configuration.PROPERTY_AZURE_RESOURCE_GROUP, Configuration.PROPERTY_AZURE_CLOUD, Configuration.PROPERTY_AZURE_AUTHORITY_HOST, Configuration.PROPERTY_AZURE_TELEMETRY_DISABLED, Configuration.PROPERTY_AZURE_LOG_LEVEL, Configuration.PROPERTY_AZURE_HTTP_LOG_DETAIL_LEVEL, Configuration.PROPERTY_AZURE_TRACING_DISABLED, Configuration.PROPERTY_AZURE_POD_IDENTITY_TOKEN_URL, Configuration.PROPERTY_AZURE_REGIONAL_AUTHORITY_NAME, Configuration.PROPERTY_AZURE_REQUEST_RETRY_COUNT, Configuration.PROPERTY_AZURE_REQUEST_CONNECT_TIMEOUT, Configuration.PROPERTY_AZURE_REQUEST_WRITE_TIMEOUT, Configuration.PROPERTY_AZURE_REQUEST_RESPONSE_TIMEOUT, Configuration.PROPERTY_AZURE_REQUEST_READ_TIMEOUT);
    public static final EnvironmentConfiguration e = new EnvironmentConfiguration();
    public final ConcurrentMap<String, String> a;
    public final ConcurrentMap<String, Optional<String>> b;
    public final ConcurrentMap<String, Optional<String>> c;

    public static final class EnvironmentVariablesConfigurationSource implements ConfigurationSource {
        public static final ConfigurationSource GLOBAL_SOURCE = new EnvironmentVariablesConfigurationSource();
        public final Map<String, String> a = new HashMap();

        public EnvironmentVariablesConfigurationSource() {
            for (String str : EnvironmentConfiguration.d) {
                String str2 = System.getenv(str);
                if (str2 != null) {
                    this.a.put(str, str2);
                }
            }
        }

        @Override // com.azure.core.util.ConfigurationSource
        public Map<String, String> getProperties(String str) {
            return this.a;
        }
    }

    public EnvironmentConfiguration() {
        this(EnvironmentVariablesConfigurationSource.GLOBAL_SOURCE, new ConfigurationSource() { // from class: com.azure.core.implementation.util.d
            @Override // com.azure.core.util.ConfigurationSource
            public final Map getProperties(String str) {
                return EnvironmentConfiguration.d(str);
            }
        });
    }

    public static /* synthetic */ Map d(String str) {
        return Collections.emptyMap();
    }

    public static EnvironmentConfiguration getGlobalConfiguration() {
        return e;
    }

    public final String c(String str, ConcurrentMap<String, Optional<String>> concurrentMap, boolean z) {
        Optional<String> optional = concurrentMap.get(str);
        if (optional != null) {
            return optional.orElse(null);
        }
        String strF = z ? f(str) : e(str);
        concurrentMap.put(str, Optional.ofNullable(strF));
        return strF;
    }

    public final String e(String str) {
        return System.getenv(str);
    }

    public final String f(String str) {
        return System.getProperty(str);
    }

    public String get(String str) {
        String str2 = this.a.get(str);
        if (str2 != null) {
            return str2;
        }
        String systemProperty = getSystemProperty(str);
        return systemProperty != null ? systemProperty : getEnvironmentVariable(str);
    }

    public String getEnvironmentVariable(String str) {
        return c(str, this.b, false);
    }

    public String getSystemProperty(String str) {
        return c(str, this.c, true);
    }

    public EnvironmentConfiguration put(String str, String str2) {
        this.a.put(str, str2);
        return this;
    }

    public String remove(String str) {
        return this.a.remove(str);
    }

    public EnvironmentConfiguration(EnvironmentConfiguration environmentConfiguration) {
        this.a = new ConcurrentHashMap(environmentConfiguration.a);
        this.b = new ConcurrentHashMap(environmentConfiguration.b);
        this.c = new ConcurrentHashMap(environmentConfiguration.c);
    }

    public EnvironmentConfiguration(ConfigurationSource configurationSource, ConfigurationSource configurationSource2) {
        this.a = new ConcurrentHashMap();
        Map<String, String> properties = (configurationSource2 == null ? EnvironmentVariablesConfigurationSource.GLOBAL_SOURCE : configurationSource2).getProperties(null);
        Objects.requireNonNull(properties, "'environmentConfigurationSource.getProperties(null)' can't be null");
        this.b = new ConcurrentHashMap(properties.size());
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            this.b.put(entry.getKey(), Optional.ofNullable(entry.getValue()));
        }
        if (configurationSource == null) {
            this.c = new ConcurrentHashMap();
            return;
        }
        Map<String, String> properties2 = configurationSource.getProperties(null);
        Objects.requireNonNull(properties2, "'systemPropertiesConfigurationSource.getProperties(null)' can't be null");
        this.c = new ConcurrentHashMap(properties2.size());
        for (Map.Entry<String, String> entry2 : properties2.entrySet()) {
            this.c.put(entry2.getKey(), Optional.ofNullable(entry2.getValue()));
        }
    }
}
