package com.azure.core.util;

import com.azure.core.implementation.util.EnvironmentConfiguration;
import com.azure.core.util.logging.ClientLogger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ConfigurationBuilder {
    public static final ClientLogger e = new ClientLogger((Class<?>) ConfigurationBuilder.class);
    public final MutableConfigurationSource a;
    public final EnvironmentConfiguration b;
    public String c;
    public Configuration d;

    public ConfigurationBuilder() {
        this.a = new MutableConfigurationSource();
        this.b = EnvironmentConfiguration.getGlobalConfiguration();
    }

    public static String b(String str, String str2) {
        if (CoreUtils.isNullOrEmpty(str)) {
            return str2;
        }
        return str + "." + str2;
    }

    public Configuration build() {
        if (this.d == null) {
            this.d = new Configuration(this.a, this.b, this.c, (Configuration) null);
        }
        return this.d;
    }

    public Configuration buildSection(String str) {
        Objects.requireNonNull(str, "'path' cannot be null");
        if (this.d == null) {
            this.d = new Configuration(this.a, this.b, this.c, (Configuration) null);
        }
        return new Configuration(this.a, this.b, b(this.c, str), this.d);
    }

    public ConfigurationBuilder putProperty(String str, String str2) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        Objects.requireNonNull(str2, "'value' cannot be null.");
        this.a.b(str, str2);
        this.d = null;
        return this;
    }

    public ConfigurationBuilder root(String str) {
        this.c = str;
        this.d = null;
        return this;
    }

    public static final class MutableConfigurationSource implements ConfigurationSource {
        public final ConfigurationSource a;
        public Map<String, String> b;

        public static boolean a(String str, String str2) {
            return str2 == null || (str.startsWith(str2) && str.length() > str2.length() && str.charAt(str2.length()) == '.');
        }

        public MutableConfigurationSource b(String str, String str2) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            if (this.b.containsKey(str)) {
                ConfigurationBuilder.e.atWarning().addKeyValue("name", str).log("Property with the same name already exists, value will be overwritten.");
            }
            this.b.put(str, str2);
            return this;
        }

        @Override // com.azure.core.util.ConfigurationSource
        public Map<String, String> getProperties(String str) {
            ConfigurationSource configurationSource = this.a;
            Map<String, String> mapEmptyMap = configurationSource == null ? Collections.emptyMap() : configurationSource.getProperties(str);
            if (this.b == null) {
                return mapEmptyMap;
            }
            HashMap map = new HashMap(mapEmptyMap);
            for (Map.Entry<String, String> entry : this.b.entrySet()) {
                if (map.containsKey(entry.getKey())) {
                    ConfigurationBuilder.e.atWarning().addKeyValue("name", entry.getKey()).log("Property with the same name already exists, value will be overwritten.");
                }
                if (a(entry.getKey(), str)) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            return map;
        }

        public MutableConfigurationSource() {
            this((ConfigurationSource) null);
        }

        public MutableConfigurationSource(ConfigurationSource configurationSource) {
            this.a = configurationSource;
            this.b = null;
        }
    }

    public ConfigurationBuilder(ConfigurationSource configurationSource) {
        Objects.requireNonNull(configurationSource, "'source' cannot be null");
        this.a = new MutableConfigurationSource(configurationSource);
        this.b = EnvironmentConfiguration.getGlobalConfiguration();
    }

    public ConfigurationBuilder(ConfigurationSource configurationSource, ConfigurationSource configurationSource2, ConfigurationSource configurationSource3) {
        Objects.requireNonNull(configurationSource, "'source' cannot be null");
        Objects.requireNonNull(configurationSource2, "'systemPropertiesConfigurationSource' cannot be null");
        Objects.requireNonNull(configurationSource3, "'environmentConfigurationSource' cannot be null");
        this.a = new MutableConfigurationSource(configurationSource);
        this.b = new EnvironmentConfiguration(configurationSource2, configurationSource3);
    }
}
