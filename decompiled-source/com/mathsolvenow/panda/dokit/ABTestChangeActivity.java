package com.mathsolvenow.panda.dokit;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.abtest.ABTestConfig;
import com.mathsolvenow.panda.app.util.abtest.TestGroup;
import com.mathsolvenow.panda.preference.Preferences;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ABTestChangeActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/dokit/ABTestChangeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;", "config", "Landroid/widget/Button;", "o", "(Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;)Landroid/widget/Button;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nABTestChangeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ABTestChangeActivity.kt\ncom/mathsolvenow/panda/dokit/ABTestChangeActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1869#2,2:92\n1869#2,2:95\n1#3:94\n*S KotlinDebug\n*F\n+ 1 ABTestChangeActivity.kt\ncom/mathsolvenow/panda/dokit/ABTestChangeActivity\n*L\n40#1:92,2\n64#1:95,2\n*E\n"})
public final class ABTestChangeActivity extends AppCompatActivity {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(ABTestChangeActivity aBTestChangeActivity, final ABTestConfig aBTestConfig, final int i, View view) {
        PopupMenu popupMenu = new PopupMenu(aBTestChangeActivity, view);
        for (TestGroup testGroup : aBTestConfig.getGroups()) {
            popupMenu.getMenu().add(0, testGroup.getId(), 0, "占比：" + testGroup.getProportion() + "," + testGroup.getDescription());
        }
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.mathsolvenow.panda.dokit.c
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return ABTestChangeActivity.q(i, aBTestConfig, menuItem);
            }
        });
        popupMenu.show();
    }

    public static final boolean q(int i, ABTestConfig aBTestConfig, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == i) {
            ToastUtils.showShort("与当前值一样", new Object[0]);
            return false;
        }
        ABTest.INSTANCE.getConfigManager().updateTestValue(aBTestConfig.getTestKey(), itemId);
        if (!aBTestConfig.getRequireRestart()) {
            return true;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.dokit.d
            @Override // java.lang.Runnable
            public final void run() {
                ABTestChangeActivity.r();
            }
        }, 500L);
        return true;
    }

    public static final void r() {
        AppUtils.exitApp();
    }

    public static final WindowInsetsCompat s(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetTextI18n"})
    public final Button o(final ABTestConfig config) {
        Object next;
        String description;
        Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 16);
        button.setLayoutParams(layoutParams);
        final int i = Preferences.INSTANCE.getGlobal().getInt(config.getTestKey(), 0);
        Iterator<T> it = config.getGroups().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((TestGroup) next).getId() != i);
        TestGroup testGroup = (TestGroup) next;
        String testName = config.getTestName();
        if (testGroup == null || (description = testGroup.getDescription()) == null) {
            description = "未知";
        }
        button.setText(testName + "：" + description);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ABTestChangeActivity.p(this.a, config, i, view);
            }
        });
        return button;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abtest_change);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.dokit.a
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ABTestChangeActivity.s(view, windowInsetsCompat);
            }
        });
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.buttonContainer);
        Iterator<T> it = ABTest.INSTANCE.getConfigManager().getAllTestConfigs().iterator();
        while (it.hasNext()) {
            linearLayout.addView(o((ABTestConfig) it.next()));
        }
    }
}
