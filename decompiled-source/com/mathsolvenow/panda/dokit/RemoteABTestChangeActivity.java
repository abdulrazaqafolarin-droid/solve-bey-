package com.mathsolvenow.panda.dokit;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.abtest.RemoteABTestManager;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestConfig;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestGroup;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestItem;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTestChangeActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/dokit/RemoteABTestChangeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "s", "u", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "testItem", "Landroid/widget/Button;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;)Landroid/widget/Button;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "w", "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;Landroid/view/View;)V", "", "groupId", "y", "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;I)V", TtmlNode.TAG_P, "(Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;)V", "Landroid/widget/LinearLayout;", "a", "Landroid/widget/LinearLayout;", "container", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", "manager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteABTestChangeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteABTestChangeActivity.kt\ncom/mathsolvenow/panda/dokit/RemoteABTestChangeActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,249:1\n1869#2,2:250\n1869#2,2:252\n1869#2,2:255\n1#3:254\n*S KotlinDebug\n*F\n+ 1 RemoteABTestChangeActivity.kt\ncom/mathsolvenow/panda/dokit/RemoteABTestChangeActivity\n*L\n92#1:250,2\n111#1:252,2\n169#1:255,2\n*E\n"})
public final class RemoteABTestChangeActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public LinearLayout container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RemoteABTestManager manager = RemoteABTestManager.INSTANCE.getInstance();

    public static final void r(RemoteABTestChangeActivity remoteABTestChangeActivity, RemoteTestItem remoteTestItem, View view) {
        Intrinsics.checkNotNull(view);
        remoteABTestChangeActivity.w(remoteTestItem, view);
    }

    public static final void t(RemoteABTestChangeActivity remoteABTestChangeActivity, View view) {
        remoteABTestChangeActivity.manager.clearAllTests();
        ToastUtils.showShort("已清除所有测试数据", new Object[0]);
        remoteABTestChangeActivity.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat v(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    public static final boolean x(RemoteABTestChangeActivity remoteABTestChangeActivity, RemoteTestItem remoteTestItem, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == -3) {
            remoteABTestChangeActivity.p(remoteTestItem);
            return true;
        }
        if (itemId == -2 || itemId == -1) {
            return false;
        }
        int itemId2 = menuItem.getItemId();
        if (itemId2 == remoteABTestChangeActivity.manager.getCurrentGroup(remoteTestItem.getTestKey())) {
            ToastUtils.showShort("与当前分组相同", new Object[0]);
            return false;
        }
        remoteABTestChangeActivity.y(remoteTestItem, itemId2);
        return true;
    }

    public static final void z() {
        AppUtils.exitApp();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remote_abtest_change);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.dokit.p
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return RemoteABTestChangeActivity.v(view, windowInsetsCompat);
            }
        });
        s();
        u();
    }

    public final void p(RemoteTestItem testItem) {
        try {
            MMKVGlobalPreferences aBTestPreferences = this.manager.getABTestPreferences();
            aBTestPreferences.remove("remote_ab_test_" + testItem.getTestKey());
            aBTestPreferences.remove("remote_ab_test_version_" + testItem.getTestKey());
            aBTestPreferences.remove("debug_override_" + testItem.getTestKey());
            aBTestPreferences.remove("pending_force_group_" + testItem.getTestKey());
            aBTestPreferences.remove("pending_force_group_version_" + testItem.getTestKey());
            ToastUtils.showShort("已清除测试: " + testItem.getTestName(), new Object[0]);
            u();
        } catch (Exception e) {
            ToastUtils.showShort("清除失败: " + e.getMessage(), new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetTextI18n"})
    public final Button q(final RemoteTestItem testItem) {
        Object next;
        String str;
        String description;
        Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 16);
        button.setLayoutParams(layoutParams);
        int currentGroup = this.manager.getCurrentGroup(testItem.getTestKey());
        Iterator<T> it = testItem.getGroups().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((RemoteTestGroup) next).getId() != currentGroup);
        RemoteTestGroup remoteTestGroup = (RemoteTestGroup) next;
        this.manager.getTestStatus(testItem.getTestKey());
        int i = this.manager.getABTestPreferences().getInt("remote_ab_test_version_" + testItem.getTestKey(), -1);
        if (i == 0) {
            str = "本地XML";
        } else {
            str = i > 0 ? "远端配置" : "未初始化";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(testItem.getTestName() + "\n");
        if (remoteTestGroup == null || (description = remoteTestGroup.getDescription()) == null) {
            description = "未知";
        }
        sb.append("当前分组: " + description + " (ID: " + currentGroup + ")\n");
        sb.append("版本: " + testItem.getVersion() + " | 来源: " + str);
        if (testItem.getEnableForceGroup()) {
            sb.append(" | 推全模式");
        }
        button.setText(sb.toString());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RemoteABTestChangeActivity.r(this.a, testItem, view);
            }
        });
        return button;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        this.container = (LinearLayout) findViewById(R.id.buttonContainer);
        TextView textView = new TextView(this);
        textView.setText("远程AB测试切换工具");
        textView.setTextSize(18.0f);
        textView.setPadding(16, 16, 16, 24);
        LinearLayout linearLayout = this.container;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        linearLayout.addView(textView);
        Button button = new Button(this);
        button.setText("🗑️ 清除所有测试数据");
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RemoteABTestChangeActivity.t(this.a, view);
            }
        });
        LinearLayout linearLayout3 = this.container;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout3 = null;
        }
        linearLayout3.addView(button);
        TextView textView2 = new TextView(this);
        textView2.setText("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        textView2.setTextSize(12.0f);
        textView2.setPadding(16, 8, 16, 8);
        LinearLayout linearLayout4 = this.container;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            linearLayout2 = linearLayout4;
        }
        linearLayout2.addView(textView2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        LinearLayout linearLayout = this.container;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 3; i < childCount; i++) {
            LinearLayout linearLayout3 = this.container;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout3 = null;
            }
            linearLayout3.removeViewAt(3);
        }
        List<String> allTestKeys = this.manager.getAllTestKeys();
        if (!allTestKeys.isEmpty()) {
            Iterator<T> it = allTestKeys.iterator();
            while (it.hasNext()) {
                RemoteTestItem testConfig = this.manager.getTestConfig((String) it.next());
                if (testConfig != null) {
                    LinearLayout linearLayout4 = this.container;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        linearLayout4 = null;
                    }
                    linearLayout4.addView(q(testConfig));
                }
            }
            return;
        }
        String string = FirebaseConfigManager.INSTANCE.getString("android_ab_test_local");
        if (!StringsKt.isBlank(string)) {
            try {
                for (RemoteTestItem remoteTestItem : ((RemoteTestConfig) GsonUtils.fromJson(string, RemoteTestConfig.class)).getGlobal()) {
                    LinearLayout linearLayout5 = this.container;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        linearLayout5 = null;
                    }
                    linearLayout5.addView(q(remoteTestItem));
                }
                return;
            } catch (Exception unused) {
            }
        }
        TextView textView = new TextView(this);
        textView.setText("暂无AB测试配置");
        textView.setTextSize(14.0f);
        textView.setPadding(16, 16, 16, 16);
        LinearLayout linearLayout6 = this.container;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            linearLayout2 = linearLayout6;
        }
        linearLayout2.addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(final RemoteTestItem testItem, View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenu().add(0, -1, 0, "📊 当前状态: " + this.manager.getTestStatus(testItem.getTestKey())).setEnabled(false);
        popupMenu.getMenu().add(0, -2, 0, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        popupMenu.getMenu().getItem(popupMenu.getMenu().size() - 1).setEnabled(false);
        for (RemoteTestGroup remoteTestGroup : testItem.getGroups()) {
            boolean z = remoteTestGroup.getId() == this.manager.getCurrentGroup(testItem.getTestKey());
            String str = z ? "✅ " : "   ";
            String str2 = z ? " (当前)" : "";
            popupMenu.getMenu().add(0, remoteTestGroup.getId(), 0, str + remoteTestGroup.getDescription() + " (ID: " + remoteTestGroup.getId() + ", 占比: " + remoteTestGroup.getProportion() + "%)" + str2);
        }
        popupMenu.getMenu().add(0, -3, 0, "🗑️ 清除当前测试");
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.mathsolvenow.panda.dokit.s
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return RemoteABTestChangeActivity.x(this.a, testItem, menuItem);
            }
        });
        popupMenu.show();
    }

    public final void y(RemoteTestItem testItem, int groupId) {
        Object next;
        String description;
        try {
            this.manager.updateTestValue(testItem.getTestKey(), groupId);
            Iterator<T> it = testItem.getGroups().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((RemoteTestGroup) next).getId() != groupId);
            RemoteTestGroup remoteTestGroup = (RemoteTestGroup) next;
            if (remoteTestGroup == null || (description = remoteTestGroup.getDescription()) == null) {
                description = "未知分组";
            }
            ToastUtils.showShort("已切换到: " + description, new Object[0]);
            if (!testItem.getRequireRestart()) {
                u();
            } else {
                ToastUtils.showShort("需要重启应用生效，即将退出...", new Object[0]);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.dokit.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        RemoteABTestChangeActivity.z();
                    }
                }, 1000L);
            }
        } catch (Exception e) {
            ToastUtils.showShort("切换失败: " + e.getMessage(), new Object[0]);
        }
    }
}
