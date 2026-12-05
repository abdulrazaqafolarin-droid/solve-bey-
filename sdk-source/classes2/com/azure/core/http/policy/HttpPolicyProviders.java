package com.azure.core.http.policy;

import com.azure.core.implementation.http.policy.InstrumentationPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpPolicyProviders {
    public static final List<BeforeRetryPolicyProvider> a;
    public static final List<AfterRetryPolicyProvider> b;

    static {
        final ArrayList arrayList = new ArrayList();
        a = arrayList;
        final ArrayList arrayList2 = new ArrayList();
        b = arrayList2;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(BeforeRetryPolicyProvider.class, HttpPolicyProviders.class.getClassLoader());
        Objects.requireNonNull(arrayList);
        serviceLoaderLoad.forEach(new Consumer() { // from class: com.azure.core.http.policy.e0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                arrayList.add((BeforeRetryPolicyProvider) obj);
            }
        });
        ServiceLoader serviceLoaderLoad2 = ServiceLoader.load(AfterRetryPolicyProvider.class, HttpPolicyProviders.class.getClassLoader());
        Objects.requireNonNull(arrayList2);
        serviceLoaderLoad2.forEach(new Consumer() { // from class: com.azure.core.http.policy.f0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                arrayList2.add((AfterRetryPolicyProvider) obj);
            }
        });
    }

    public static void a(List<HttpPipelinePolicy> list, List<? extends HttpPolicyProvider> list2) {
        for (HttpPolicyProvider httpPolicyProvider : list2) {
            HttpPipelinePolicy httpPipelinePolicyCreate = httpPolicyProvider.create();
            if (httpPipelinePolicyCreate == null) {
                throw new NullPointerException(String.format("HttpPipelinePolicy created with %s resulted in a null policy.", httpPolicyProvider.getClass()));
            }
            list.add(httpPipelinePolicyCreate);
        }
    }

    public static void addAfterRetryPolicies(List<HttpPipelinePolicy> list) {
        list.add(new InstrumentationPolicy());
        a(list, b);
    }

    public static void addBeforeRetryPolicies(List<HttpPipelinePolicy> list) {
        a(list, a);
    }
}
