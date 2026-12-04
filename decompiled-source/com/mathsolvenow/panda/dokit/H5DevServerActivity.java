package com.mathsolvenow.panda.dokit;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import com.blankj.utilcode.util.ToastUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: H5DevServerActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/dokit/H5DevServerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "m", TtmlNode.TAG_P, "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/appcompat/widget/SwitchCompat;", "a", "Landroidx/appcompat/widget/SwitchCompat;", "swEnabled", "Landroid/widget/EditText;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/EditText;", "etIp", "c", "etPort", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nH5DevServerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H5DevServerActivity.kt\ncom/mathsolvenow/panda/dokit/H5DevServerActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
public final class H5DevServerActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public SwitchCompat swEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public EditText etIp;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public EditText etPort;

    private final void m() {
        SwitchCompat switchCompat = this.swEnabled;
        EditText editText = null;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swEnabled");
            switchCompat = null;
        }
        H5DevServerConfig h5DevServerConfig = H5DevServerConfig.INSTANCE;
        switchCompat.setChecked(h5DevServerConfig.getEnabled());
        EditText editText2 = this.etIp;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etIp");
            editText2 = null;
        }
        editText2.setText(h5DevServerConfig.getIp());
        EditText editText3 = this.etPort;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPort");
        } else {
            editText = editText3;
        }
        editText.setText(String.valueOf(h5DevServerConfig.getPort()));
    }

    public static final void n(H5DevServerActivity h5DevServerActivity, View view) {
        h5DevServerActivity.p();
    }

    public static final void o(H5DevServerActivity h5DevServerActivity, View view) {
        H5DevServerConfig h5DevServerConfig = H5DevServerConfig.INSTANCE;
        h5DevServerConfig.setEnabled(false);
        h5DevServerConfig.setIp("");
        h5DevServerActivity.m();
        ToastUtils.showShort("已清除，回落本地产物", new Object[0]);
    }

    private final void p() {
        String string;
        String string2;
        Integer intOrNull;
        String string3;
        H5DevServerConfig h5DevServerConfig = H5DevServerConfig.INSTANCE;
        EditText editText = this.etIp;
        CompoundButton compoundButton = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etIp");
            editText = null;
        }
        Editable text = editText.getText();
        if (text == null || (string3 = text.toString()) == null || (string = StringsKt.trim(string3).toString()) == null) {
            string = "";
        }
        h5DevServerConfig.setIp(string);
        EditText editText2 = this.etPort;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPort");
            editText2 = null;
        }
        Editable text2 = editText2.getText();
        h5DevServerConfig.setPort((text2 == null || (string2 = text2.toString()) == null || (intOrNull = StringsKt.toIntOrNull(string2)) == null) ? H5DevServerConfig.DEFAULT_PORT : intOrNull.intValue());
        CompoundButton compoundButton2 = this.swEnabled;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swEnabled");
        } else {
            compoundButton = compoundButton2;
        }
        h5DevServerConfig.setEnabled(compoundButton.isChecked());
        ToastUtils.showShort("已保存，重新进入解题页生效", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setTitle("H5 远端调试");
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(48, 48, 48, 48);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setPadding(0, 48, 0, 0);
        TextView textView = new TextView(this);
        textView.setText("启用远端连接");
        textView.setTextSize(16.0f);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.swEnabled = new SwitchCompat(this);
        linearLayout2.addView(textView);
        View view = this.swEnabled;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swEnabled");
            view = null;
        }
        linearLayout2.addView(view);
        TextView textView2 = new TextView(this);
        textView2.setText("开发机 IP（如 192.168.1.10），留空则用本地产物");
        textView2.setTextSize(13.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 32, 0, 0);
        textView2.setLayoutParams(layoutParams);
        EditText editText = new EditText(this);
        editText.setHint("192.168.x.x");
        editText.setInputType(1);
        editText.setSingleLine(true);
        editText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.etIp = editText;
        TextView textView3 = new TextView(this);
        textView3.setText("端口（默认 5713）");
        textView3.setTextSize(13.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 24, 0, 0);
        textView3.setLayoutParams(layoutParams2);
        EditText editText2 = new EditText(this);
        editText2.setHint("5713");
        editText2.setInputType(2);
        editText2.setSingleLine(true);
        editText2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.etPort = editText2;
        Button button = new Button(this);
        button.setText("保存");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, 48, 0, 0);
        button.setLayoutParams(layoutParams3);
        Button button2 = new Button(this);
        button2.setText("清除并关闭");
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(0, 16, 0, 0);
        button2.setLayoutParams(layoutParams4);
        TextView textView4 = new TextView(this);
        textView4.setText("提示：修改后需重新进入解题页 / 重新加载才生效。仅 debug 包可用。");
        textView4.setTextSize(12.0f);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(0, 32, 0, 0);
        textView4.setLayoutParams(layoutParams5);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(textView2);
        View view3 = this.etIp;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etIp");
            view3 = null;
        }
        linearLayout.addView(view3);
        linearLayout.addView(textView3);
        View view4 = this.etPort;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPort");
        } else {
            view2 = view4;
        }
        linearLayout.addView(view2);
        linearLayout.addView(button);
        linearLayout.addView(button2);
        linearLayout.addView(textView4);
        setContentView(linearLayout);
        m();
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                H5DevServerActivity.n(this.a, view5);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                H5DevServerActivity.o(this.a, view5);
            }
        });
    }
}
