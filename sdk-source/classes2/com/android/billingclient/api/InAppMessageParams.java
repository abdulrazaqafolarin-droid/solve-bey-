package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class InAppMessageParams {
    public final ArrayList a;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static final class Builder {
        public final Set a = new HashSet();

        @NonNull
        public Builder addAllInAppMessageCategoriesToShow() {
            this.a.add(2);
            return this;
        }

        @NonNull
        public Builder addInAppMessageCategoryToShow(int i2) {
            this.a.add(Integer.valueOf(i2));
            return this;
        }

        @NonNull
        public InAppMessageParams build() {
            return new InAppMessageParams(this.a, null);
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageCategoryId {
        public static final int TRANSACTIONAL = 2;
        public static final int UNKNOWN_IN_APP_MESSAGE_CATEGORY_ID = 0;
    }

    public /* synthetic */ InAppMessageParams(Set set, zzct zzctVar) {
        this.a = new ArrayList(Collections.unmodifiableList(new ArrayList(set)));
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public final ArrayList a() {
        return this.a;
    }
}
