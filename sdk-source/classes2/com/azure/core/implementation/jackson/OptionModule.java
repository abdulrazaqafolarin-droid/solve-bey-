package com.azure.core.implementation.jackson;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.Module;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class OptionModule extends Module {
    public String getModuleName() {
        return "OptionModule";
    }

    public void setupModule(Module.SetupContext setupContext) {
        setupContext.addSerializers(new OptionSerializerProvider());
        setupContext.addTypeModifier(new OptionTypeModifier());
        setupContext.addBeanSerializerModifier(new OptionPropertiesModifier());
    }

    public Version version() {
        return Version.unknownVersion();
    }
}
