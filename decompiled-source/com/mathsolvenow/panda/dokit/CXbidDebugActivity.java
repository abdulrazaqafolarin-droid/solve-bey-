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
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.ad.cloudx.bid.CXbidDebugOverride;
import com.mathsolvenow.panda.app.ad.cloudx.bid.OcrCXbidHelper;
import com.mathsolvenow.panda.app.ad.cloudx.bid.OcrFloorPriceConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXbidDebugActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010%¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/dokit/CXbidDebugActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "logicalKey", "realId", "Landroid/widget/LinearLayout;", "n", "(Ljava/lang/String;Ljava/lang/String;)Landroid/widget/LinearLayout;", TtmlNode.TAG_P, "", "v", "o", "(D)Ljava/lang/String;", "u", "s", "t", "(Ljava/lang/String;)D", "", "Lcom/mathsolvenow/panda/dokit/CXbidDebugActivity$AdmobRow;", "a", "Ljava/util/List;", "admobRows", "Landroidx/appcompat/widget/SwitchCompat;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/appcompat/widget/SwitchCompat;", "swMaster", "c", "swCloudx", "Landroid/widget/EditText;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/EditText;", "etCloudx", "e", "swFallback", "f", "etFallback", "AdmobRow", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCXbidDebugActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXbidDebugActivity.kt\ncom/mathsolvenow/panda/dokit/CXbidDebugActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1869#2,2:163\n1869#2,2:166\n1869#2,2:168\n1#3:165\n*S KotlinDebug\n*F\n+ 1 CXbidDebugActivity.kt\ncom/mathsolvenow/panda/dokit/CXbidDebugActivity\n*L\n68#1:163,2\n129#1:166,2\n143#1:168,2\n*E\n"})
public final class CXbidDebugActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<AdmobRow> admobRows = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SwitchCompat swMaster;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public SwitchCompat swCloudx;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public EditText etCloudx;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public SwitchCompat swFallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public EditText etFallback;

    /* JADX INFO: compiled from: CXbidDebugActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/dokit/CXbidDebugActivity$AdmobRow;", "", "", "realId", "Landroidx/appcompat/widget/SwitchCompat;", "switch", "Landroid/widget/EditText;", "input", "<init>", "(Ljava/lang/String;Landroidx/appcompat/widget/SwitchCompat;Landroid/widget/EditText;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/appcompat/widget/SwitchCompat;", "c", "()Landroidx/appcompat/widget/SwitchCompat;", "Landroid/widget/EditText;", "()Landroid/widget/EditText;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AdmobRow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String realId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final SwitchCompat switch;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EditText input;

        public AdmobRow(@NotNull String str, @NotNull SwitchCompat switchCompat, @NotNull EditText editText) {
            Intrinsics.checkNotNullParameter(str, "realId");
            Intrinsics.checkNotNullParameter(switchCompat, "switch");
            Intrinsics.checkNotNullParameter(editText, "input");
            this.realId = str;
            this.switch = switchCompat;
            this.input = editText;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final EditText getInput() {
            return this.input;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRealId() {
            return this.realId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final SwitchCompat getSwitch() {
            return this.switch;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdmobRow)) {
                return false;
            }
            AdmobRow admobRow = (AdmobRow) other;
            return Intrinsics.areEqual(this.realId, admobRow.realId) && Intrinsics.areEqual(this.switch, admobRow.switch) && Intrinsics.areEqual(this.input, admobRow.input);
        }

        public int hashCode() {
            return (((this.realId.hashCode() * 31) + this.switch.hashCode()) * 31) + this.input.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdmobRow(realId=" + this.realId + ", switch=" + this.switch + ", input=" + this.input + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat q(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    public static final void r(CXbidDebugActivity cXbidDebugActivity, View view) {
        cXbidDebugActivity.u();
    }

    public static final void s(CXbidDebugActivity cXbidDebugActivity, View view) {
        CXbidDebugOverride.INSTANCE.clearAll();
        OcrCXbidHelper.INSTANCE.invalidateAdmobHelperCache();
        cXbidDebugActivity.p();
        ToastUtils.showShort("已清除全部 override", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinearLayout n(String logicalKey, String realId) {
        double dEstimateAdmobEcpm = OcrFloorPriceConfig.INSTANCE.estimateAdmobEcpm(realId);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 16, 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(this);
        textView.setText(logicalKey + "  (底价 $" + dEstimateAdmobEcpm + ")");
        textView.setTextSize(14.0f);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        View switchCompat = new SwitchCompat(this);
        linearLayout2.addView(textView);
        linearLayout2.addView(switchCompat);
        EditText editText = new EditText(this);
        editText.setHint(logicalKey + " override eCPM (USD)");
        editText.setInputType(8194);
        editText.setSingleLine(true);
        editText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(linearLayout2);
        linearLayout.addView(editText);
        this.admobRows.add(new AdmobRow(realId, switchCompat, editText));
        return linearLayout;
    }

    public final String o(double v) {
        return v > 0.0d ? String.valueOf(v) : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cxbid_debug);
        setTitle("CXbid 比价后门");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.dokit.h
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return CXbidDebugActivity.q(view, windowInsetsCompat);
            }
        });
        this.swMaster = findViewById(R.id.swMaster);
        this.swCloudx = findViewById(R.id.swCloudx);
        this.etCloudx = (EditText) findViewById(R.id.etCloudx);
        this.swFallback = findViewById(R.id.swFallback);
        this.etFallback = (EditText) findViewById(R.id.etFallback);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.admobContainer);
        Iterator<T> it = CXbidDebugOverride.INSTANCE.getADMOB_AD_UNITS().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linearLayout.addView(n((String) pair.component1(), (String) pair.component2()));
        }
        p();
        ((Button) findViewById(R.id.btnSave)).setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CXbidDebugActivity.r(this.a, view);
            }
        });
        ((Button) findViewById(R.id.btnReset)).setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CXbidDebugActivity.s(this.a, view);
            }
        });
    }

    public final void p() {
        SwitchCompat switchCompat = this.swMaster;
        EditText editText = null;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swMaster");
            switchCompat = null;
        }
        switchCompat.setChecked(CXbidDebugOverride.INSTANCE.isMasterEnabled());
        for (AdmobRow admobRow : this.admobRows) {
            SwitchCompat switchCompat2 = admobRow.getSwitch();
            CXbidDebugOverride cXbidDebugOverride = CXbidDebugOverride.INSTANCE;
            switchCompat2.setChecked(cXbidDebugOverride.isAdmobOverrideEnabled(admobRow.getRealId()));
            admobRow.getInput().setText(o(cXbidDebugOverride.getAdmobEcpmInput(admobRow.getRealId())));
        }
        SwitchCompat switchCompat3 = this.swCloudx;
        if (switchCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swCloudx");
            switchCompat3 = null;
        }
        CXbidDebugOverride cXbidDebugOverride2 = CXbidDebugOverride.INSTANCE;
        switchCompat3.setChecked(cXbidDebugOverride2.isCloudxOverrideEnabled());
        EditText editText2 = this.etCloudx;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudx");
            editText2 = null;
        }
        editText2.setText(o(cXbidDebugOverride2.getCloudxEcpmInput()));
        SwitchCompat switchCompat4 = this.swFallback;
        if (switchCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swFallback");
            switchCompat4 = null;
        }
        switchCompat4.setChecked(cXbidDebugOverride2.isFallbackOverrideEnabled());
        EditText editText3 = this.etFallback;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFallback");
        } else {
            editText = editText3;
        }
        editText.setText(o(cXbidDebugOverride2.getFallbackEcpmInput()));
    }

    public final double t(String s) {
        Double doubleOrNull;
        if (s == null || StringsKt.isBlank(s) || (doubleOrNull = StringsKt.toDoubleOrNull(s)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    public final void u() {
        CXbidDebugOverride cXbidDebugOverride = CXbidDebugOverride.INSTANCE;
        CompoundButton compoundButton = this.swMaster;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swMaster");
            compoundButton = null;
        }
        cXbidDebugOverride.setMasterEnabled(compoundButton.isChecked());
        for (AdmobRow admobRow : this.admobRows) {
            CXbidDebugOverride cXbidDebugOverride2 = CXbidDebugOverride.INSTANCE;
            cXbidDebugOverride2.setAdmobOverrideEnabled(admobRow.getRealId(), admobRow.getSwitch().isChecked());
            String realId = admobRow.getRealId();
            Editable text = admobRow.getInput().getText();
            cXbidDebugOverride2.setAdmobEcpmInput(realId, t(text != null ? text.toString() : null));
        }
        CXbidDebugOverride cXbidDebugOverride3 = CXbidDebugOverride.INSTANCE;
        CompoundButton compoundButton2 = this.swCloudx;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swCloudx");
            compoundButton2 = null;
        }
        cXbidDebugOverride3.setCloudxOverrideEnabled(compoundButton2.isChecked());
        EditText editText = this.etCloudx;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudx");
            editText = null;
        }
        Editable text2 = editText.getText();
        cXbidDebugOverride3.setCloudxEcpmInput(t(text2 != null ? text2.toString() : null));
        CompoundButton compoundButton3 = this.swFallback;
        if (compoundButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swFallback");
            compoundButton3 = null;
        }
        cXbidDebugOverride3.setFallbackOverrideEnabled(compoundButton3.isChecked());
        EditText editText2 = this.etFallback;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFallback");
            editText2 = null;
        }
        Editable text3 = editText2.getText();
        cXbidDebugOverride3.setFallbackEcpmInput(t(text3 != null ? text3.toString() : null));
        OcrCXbidHelper.INSTANCE.invalidateAdmobHelperCache();
        ToastUtils.showShort("已保存。下一次比价生效", new Object[0]);
    }
}
