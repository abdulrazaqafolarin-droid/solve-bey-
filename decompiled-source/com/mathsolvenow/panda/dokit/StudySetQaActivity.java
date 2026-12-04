package com.mathsolvenow.panda.dokit;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.BuildType;
import com.mathsolvenow.panda.app.util.NetEnvironment;
import com.mathsolvenow.panda.databinding.ActivityStudySetQaBinding;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mathsolvenow.panda.ui.studyset.StudySetQaFaults;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetQaActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001d\u001a\u00060\u0019j\u0002`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/dokit/StudySetQaActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", CampaignEx.JSON_KEY_AD_Q, "()Ljava/lang/String;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;", "mode", TtmlNode.TAG_P, "(Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;)V", "line", CampaignEx.JSON_KEY_AD_R, "(Ljava/lang/String;)V", "x", "Lcom/mathsolvenow/panda/databinding/ActivityStudySetQaBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ActivityStudySetQaBinding;", "binding", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/StringBuilder;", "log", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudySetQaActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityStudySetQaBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final StringBuilder log = new StringBuilder();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit s(StudySetQaActivity studySetQaActivity, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        studySetQaActivity.p(StudySetQaFaults.Mode.REJECTED_LOCALLY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit t(StudySetQaActivity studySetQaActivity, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        studySetQaActivity.p(StudySetQaFaults.Mode.RESPONSE_LOST);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit u(StudySetQaActivity studySetQaActivity, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        studySetQaActivity.p(StudySetQaFaults.Mode.CANCEL_AFTER_SEND);
        return Unit.INSTANCE;
    }

    public static final Unit v(StudySetQaActivity studySetQaActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        StudySetQaFaults.INSTANCE.disarm();
        studySetQaActivity.r("R2 disarmed");
        return Unit.INSTANCE;
    }

    public static final Unit w(StudySetQaActivity studySetQaActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        StudySetQaFaults studySetQaFaults = StudySetQaFaults.INSTANCE;
        studySetQaActivity.r("R2 counts: armed=" + studySetQaFaults.armedMode() + " attempts=" + studySetQaFaults.attempts() + " reachedServer=" + studySetQaFaults.reachedServer());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        ActivityStudySetQaBinding activityStudySetQaBindingInflate = ActivityStudySetQaBinding.inflate(getLayoutInflater());
        this.binding = activityStudySetQaBindingInflate;
        ActivityStudySetQaBinding activityStudySetQaBinding = null;
        if (activityStudySetQaBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudySetQaBindingInflate = null;
        }
        setContentView(activityStudySetQaBindingInflate.getRoot());
        ActivityStudySetQaBinding activityStudySetQaBinding2 = this.binding;
        if (activityStudySetQaBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudySetQaBinding2 = null;
        }
        ScrollView scrollView = activityStudySetQaBinding2.layoutRoot;
        Intrinsics.checkNotNullExpressionValue(scrollView, "layoutRoot");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(scrollView, false, false, false, false, false, false, false, 127, null);
        setTitle("Study Set QA faults (SOL-736)");
        ActivityStudySetQaBinding activityStudySetQaBinding3 = this.binding;
        if (activityStudySetQaBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudySetQaBinding3 = null;
        }
        AppCompatButton appCompatButton = activityStudySetQaBinding3.btnArmRejected;
        Intrinsics.checkNotNullExpressionValue(appCompatButton, "btnArmRejected");
        ViewExtKt.clickNoRepeat$default(appCompatButton, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.j0
            public final Object invoke(Object obj) {
                return StudySetQaActivity.s(this.a, (View) obj);
            }
        }, 1, null);
        ActivityStudySetQaBinding activityStudySetQaBinding4 = this.binding;
        if (activityStudySetQaBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudySetQaBinding4 = null;
        }
        AppCompatButton appCompatButton2 = activityStudySetQaBinding4.btnArmLost;
        Intrinsics.checkNotNullExpressionValue(appCompatButton2, "btnArmLost");
        ViewExtKt.clickNoRepeat$default(appCompatButton2, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.k0
            public final Object invoke(Object obj) {
                return StudySetQaActivity.t(this.a, (View) obj);
            }
        }, 1, null);
        ActivityStudySetQaBinding activityStudySetQaBinding5 = this.binding;
        if (activityStudySetQaBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudySetQaBinding5 = null;
        }
        AppCompatButton appCompatButton3 = activityStudySetQaBinding5.btnArmCancel;
        Intrinsics.checkNotNullExpressionValue(appCompatButton3, "btnArmCancel");
        ViewExtKt.clickNoRepeat$default(appCompatButton3, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.l0
            public final Object invoke(Object obj) {
                return StudySetQaActivity.u(this.a, (View) obj);
            }
        }, 1, null);
        ActivityStudySetQaBinding activityStudySetQaBinding6 = this.binding;
        if (activityStudySetQaBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudySetQaBinding6 = null;
        }
        AppCompatButton appCompatButton4 = activityStudySetQaBinding6.btnDisarm;
        Intrinsics.checkNotNullExpressionValue(appCompatButton4, "btnDisarm");
        ViewExtKt.clickNoRepeat$default(appCompatButton4, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.m0
            public final Object invoke(Object obj) {
                return StudySetQaActivity.v(this.a, (View) obj);
            }
        }, 1, null);
        ActivityStudySetQaBinding activityStudySetQaBinding7 = this.binding;
        if (activityStudySetQaBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStudySetQaBinding = activityStudySetQaBinding7;
        }
        AppCompatButton appCompatButton5 = activityStudySetQaBinding.btnReadCounts;
        Intrinsics.checkNotNullExpressionValue(appCompatButton5, "btnReadCounts");
        ViewExtKt.clickNoRepeat$default(appCompatButton5, 0L, new Function1() { // from class: com.mathsolvenow.panda.dokit.n0
            public final Object invoke(Object obj) {
                return StudySetQaActivity.w(this.a, (View) obj);
            }
        }, 1, null);
        x();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        x();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void p(StudySetQaFaults.Mode mode) throws NoWhenBranchMatchedException {
        String str;
        String strQ = q();
        if (strQ == null) {
            return;
        }
        if (StudySetQaFaults.INSTANCE.arm(mode, strQ)) {
            str = "R2 armed " + mode + " for the next create request";
        } else {
            str = "R2 arm refused";
        }
        r(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String q() throws NoWhenBranchMatchedException {
        String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        NetEnvironment netEnvironment = appConstantInfo.getNetEnvironment();
        if (appConstantInfo.getBuildType() == BuildType.DEBUG && netEnvironment == NetEnvironment.LOCAL && strCurrentUid != null && !StringsKt.isBlank(strCurrentUid)) {
            return strCurrentUid;
        }
        BuildType buildType = appConstantInfo.getBuildType();
        boolean z = strCurrentUid == null || StringsKt.isBlank(strCurrentUid);
        StringBuilder sb = new StringBuilder();
        sb.append("refused: requires debug build + test environment + signed-in account (build=");
        sb.append(buildType);
        sb.append(" env=");
        sb.append(netEnvironment);
        sb.append(" signedIn=");
        sb.append(!z);
        sb.append(")");
        r(sb.toString());
        return null;
    }

    public final void r(String line) {
        LogUtils.INSTANCE.debugInfo("StudySetQa", line);
        StringBuilder sb = this.log;
        sb.append(line);
        sb.append('\n');
        x();
    }

    public final void x() {
        ActivityStudySetQaBinding activityStudySetQaBinding = this.binding;
        if (activityStudySetQaBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudySetQaBinding = null;
        }
        AppCompatTextView appCompatTextView = activityStudySetQaBinding.tvStatus;
        StringBuilder sb = new StringBuilder();
        sb.append("build=");
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        sb.append(appConstantInfo.getBuildType());
        sb.append(" env=");
        sb.append(appConstantInfo.getNetEnvironment());
        sb.append(" signedIn=");
        String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        sb.append(!(strCurrentUid == null || StringsKt.isBlank(strCurrentUid)));
        sb.append('\n');
        sb.append("R2 armed: ");
        sb.append(StudySetQaFaults.INSTANCE.armedMode());
        sb.append('\n');
        sb.append('\n');
        sb.append((CharSequence) this.log);
        appCompatTextView.setText(sb.toString());
    }
}
