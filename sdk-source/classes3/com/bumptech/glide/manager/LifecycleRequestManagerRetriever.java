package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.util.Util;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class LifecycleRequestManagerRetriever {
    public final Map<androidx.lifecycle.Lifecycle, RequestManager> a = new HashMap();

    @NonNull
    public final RequestManagerRetriever.RequestManagerFactory b;

    public final class SupportRequestManagerTreeNode implements RequestManagerTreeNode {
        public final FragmentManager a;

        public SupportRequestManagerTreeNode(FragmentManager fragmentManager) {
            this.a = fragmentManager;
        }

        public final void a(FragmentManager fragmentManager, Set<RequestManager> set) {
            List fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = (Fragment) fragments.get(i);
                a(fragment.getChildFragmentManager(), set);
                RequestManager requestManagerA = LifecycleRequestManagerRetriever.this.a(fragment.getLifecycle());
                if (requestManagerA != null) {
                    set.add(requestManagerA);
                }
            }
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        @NonNull
        public Set<RequestManager> getDescendants() {
            HashSet hashSet = new HashSet();
            a(this.a, hashSet);
            return hashSet;
        }
    }

    public LifecycleRequestManagerRetriever(@NonNull RequestManagerRetriever.RequestManagerFactory requestManagerFactory) {
        this.b = requestManagerFactory;
    }

    public RequestManager a(androidx.lifecycle.Lifecycle lifecycle) {
        Util.assertMainThread();
        return this.a.get(lifecycle);
    }

    public RequestManager b(Context context, Glide glide, final androidx.lifecycle.Lifecycle lifecycle, FragmentManager fragmentManager, boolean z2) {
        Util.assertMainThread();
        RequestManager requestManagerA = a(lifecycle);
        if (requestManagerA != null) {
            return requestManagerA;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        RequestManager requestManagerBuild = this.b.build(glide, lifecycleLifecycle, new SupportRequestManagerTreeNode(fragmentManager), context);
        this.a.put(lifecycle, requestManagerBuild);
        lifecycleLifecycle.addListener(new LifecycleListener() { // from class: com.bumptech.glide.manager.LifecycleRequestManagerRetriever.1
            @Override // com.bumptech.glide.manager.LifecycleListener
            public void onDestroy() {
                LifecycleRequestManagerRetriever.this.a.remove(lifecycle);
            }

            @Override // com.bumptech.glide.manager.LifecycleListener
            public void onStart() {
            }

            @Override // com.bumptech.glide.manager.LifecycleListener
            public void onStop() {
            }
        });
        if (z2) {
            requestManagerBuild.onStart();
        }
        return requestManagerBuild;
    }
}
