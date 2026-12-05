package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GlideExperiments {
    public final Map<Class<?>, Experiment> a;

    public static final class Builder {
        public final Map<Class<?>, Experiment> a = new HashMap();

        public Builder b(Experiment experiment) {
            this.a.put(experiment.getClass(), experiment);
            return this;
        }

        public GlideExperiments c() {
            return new GlideExperiments(this);
        }

        public Builder d(Experiment experiment, boolean z2) {
            if (z2) {
                b(experiment);
            } else {
                this.a.remove(experiment.getClass());
            }
            return this;
        }
    }

    public interface Experiment {
    }

    public GlideExperiments(Builder builder) {
        this.a = Collections.unmodifiableMap(new HashMap(builder.a));
    }

    public boolean isEnabled(Class<? extends Experiment> cls) {
        return this.a.containsKey(cls);
    }
}
