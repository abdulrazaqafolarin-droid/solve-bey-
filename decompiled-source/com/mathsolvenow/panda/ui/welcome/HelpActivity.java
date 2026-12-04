package com.mathsolvenow.panda.ui.welcome;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.ui.view.TitleView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HelpActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0015¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/HelpActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelpActivity extends AppCompatActivity {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(HelpActivity helpActivity, View view) {
        helpActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        EdgeToEdgeExtKt.setupEdgeToEdge$default(this, false, 1, null);
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);
        View viewFindViewById = findViewById(R.id.layoutScroll);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(viewFindViewById, false, false, false, true, false, false, false, 112, null);
        ((TextView) findViewById(R.id.tvStep2Title)).setText("2." + StringUtils.getString(R.string.step_by_step_solution));
        ((TextView) findViewById(R.id.tvStep3Title)).setText("3." + StringUtils.getString(R.string.history));
        ((TitleView) findViewById(R.id.titleView)).getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpActivity.l(this.a, view);
            }
        });
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.scan_help_page);
    }
}
