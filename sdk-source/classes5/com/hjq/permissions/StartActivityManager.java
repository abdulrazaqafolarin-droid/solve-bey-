package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class StartActivityManager {

    public interface IStartActivityDelegate {
        void a(@NonNull Intent intent);

        void startActivityForResult(@NonNull Intent intent, int i);
    }

    public static class StartActivityDelegateActivityImpl implements IStartActivityDelegate {
        public final Activity a;

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void a(@NonNull Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void startActivityForResult(@NonNull Intent intent, int i) {
            this.a.startActivityForResult(intent, i);
        }

        public StartActivityDelegateActivityImpl(@NonNull Activity activity) {
            this.a = activity;
        }
    }

    public static class StartActivityDelegateContextImpl implements IStartActivityDelegate {
        public final Context a;

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void a(@NonNull Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void startActivityForResult(@NonNull Intent intent, int i) {
            Activity activityI = PermissionUtils.i(this.a);
            if (activityI != null) {
                activityI.startActivityForResult(intent, i);
            } else {
                a(intent);
            }
        }

        public StartActivityDelegateContextImpl(@NonNull Context context) {
            this.a = context;
        }
    }

    public static class StartActivityDelegateFragmentImpl implements IStartActivityDelegate {
        public final Fragment a;

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void a(@NonNull Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void startActivityForResult(@NonNull Intent intent, int i) {
            this.a.startActivityForResult(intent, i);
        }

        public StartActivityDelegateFragmentImpl(@NonNull Fragment fragment) {
            this.a = fragment;
        }
    }

    public static class StartActivityDelegateSupportFragmentImpl implements IStartActivityDelegate {
        public final androidx.fragment.app.Fragment a;

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void a(@NonNull Intent intent) {
            this.a.startActivity(intent);
        }

        @Override // com.hjq.permissions.StartActivityManager.IStartActivityDelegate
        public void startActivityForResult(@NonNull Intent intent, int i) {
            this.a.startActivityForResult(intent, i);
        }

        public StartActivityDelegateSupportFragmentImpl(@NonNull androidx.fragment.app.Fragment fragment) {
            this.a = fragment;
        }
    }

    public static Intent a(@Nullable Intent intent, @Nullable Intent intent2) {
        if (intent == null && intent2 != null) {
            return intent2;
        }
        if (intent2 == null) {
            return intent;
        }
        b(intent).putExtra("sub_intent_key", intent2);
        return intent;
    }

    public static Intent b(@NonNull Intent intent) {
        Intent intentC = c(intent);
        return intentC != null ? b(intentC) : intent;
    }

    public static Intent c(@NonNull Intent intent) {
        return AndroidVersion.f() ? (Intent) intent.getParcelableExtra("sub_intent_key", Intent.class) : (Intent) intent.getParcelableExtra("sub_intent_key");
    }

    public static boolean d(@NonNull Activity activity, Intent intent) {
        return h(new StartActivityDelegateActivityImpl(activity), intent);
    }

    public static boolean e(@NonNull Fragment fragment, Intent intent) {
        return h(new StartActivityDelegateFragmentImpl(fragment), intent);
    }

    public static boolean f(@NonNull Context context, Intent intent) {
        return h(new StartActivityDelegateContextImpl(context), intent);
    }

    public static boolean g(@NonNull androidx.fragment.app.Fragment fragment, Intent intent) {
        return h(new StartActivityDelegateSupportFragmentImpl(fragment), intent);
    }

    public static boolean h(@NonNull IStartActivityDelegate iStartActivityDelegate, @NonNull Intent intent) {
        try {
            iStartActivityDelegate.a(intent);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Intent intentC = c(intent);
            if (intentC == null) {
                return false;
            }
            return h(iStartActivityDelegate, intentC);
        }
    }

    public static boolean i(@NonNull Activity activity, @NonNull Intent intent, int i) {
        return l(new StartActivityDelegateActivityImpl(activity), intent, i);
    }

    public static boolean j(@NonNull Fragment fragment, @NonNull Intent intent, int i) {
        return l(new StartActivityDelegateFragmentImpl(fragment), intent, i);
    }

    public static boolean k(@NonNull androidx.fragment.app.Fragment fragment, @NonNull Intent intent, int i) {
        return l(new StartActivityDelegateSupportFragmentImpl(fragment), intent, i);
    }

    public static boolean l(@NonNull IStartActivityDelegate iStartActivityDelegate, @NonNull Intent intent, int i) {
        try {
            iStartActivityDelegate.startActivityForResult(intent, i);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Intent intentC = c(intent);
            if (intentC == null) {
                return false;
            }
            return l(iStartActivityDelegate, intentC, i);
        }
    }
}
