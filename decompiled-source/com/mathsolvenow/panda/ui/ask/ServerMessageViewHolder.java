package com.mathsolvenow.panda.ui.ask;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.data.model.bean.AskMsgStatus;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SolveAskActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\f\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001f\u0010\u0012\u001a\n \n*\u0004\u0018\u00010\r0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0014\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001f\u0010\u001a\u001a\n \n*\u0004\u0018\u00010\u00150\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001b\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u000e\u0010\tR\u001f\u0010\u001d\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001f\u0010 \u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010\tR\u001f\u0010\"\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b!\u0010\tR\u001f\u0010$\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b\u001c\u0010\tR\u001f\u0010%\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b\u001e\u0010\tR\u001f\u0010&\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b#\u0010\tR\"\u0010,\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u0016\u0010*\"\u0004\b(\u0010+¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/ui/ask/ServerMessageViewHolder;", "", "Landroid/view/View;", "serverView", "<init>", "(Landroid/view/View;)V", "a", "Landroid/view/View;", "getServerView", "()Landroid/view/View;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "groupFeedBack", "Lcom/mathsolvenow/panda/app/util/TeXView;", "c", "Lcom/mathsolvenow/panda/app/util/TeXView;", "l", "()Lcom/mathsolvenow/panda/app/util/TeXView;", "webAskServerMsg", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "layoutServer", "Lcom/airbnb/lottie/LottieAnimationView;", "e", "Lcom/airbnb/lottie/LottieAnimationView;", "f", "()Lcom/airbnb/lottie/LottieAnimationView;", "serverLoading", "layoutRetry", "g", "layoutError", "h", CampaignEx.JSON_KEY_AD_K, "viewRetry", "i", "viewGood", "j", "viewBad", "viewCopy", "viewReload", "", "m", "I", "()I", "(I)V", "localStatus", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ServerMessageViewHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View serverView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final View groupFeedBack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final TeXView webAskServerMsg;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final View layoutServer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final LottieAnimationView serverLoading;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final View layoutRetry;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final View layoutError;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final View viewRetry;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final View viewGood;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final View viewBad;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final View viewCopy;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final View viewReload;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int localStatus;

    public ServerMessageViewHolder(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "serverView");
        this.serverView = view;
        this.groupFeedBack = view.findViewById(R.id.groupFeedBack);
        this.webAskServerMsg = (TeXView) view.findViewById(R.id.webAskServerMsg);
        this.layoutServer = view.findViewById(R.id.layoutServer);
        this.serverLoading = view.findViewById(R.id.serverLoading);
        this.layoutRetry = view.findViewById(R.id.layoutRetry);
        this.layoutError = view.findViewById(R.id.layoutError);
        this.viewRetry = view.findViewById(R.id.viewRetry);
        this.viewGood = view.findViewById(R.id.viewGood);
        this.viewBad = view.findViewById(R.id.viewBad);
        this.viewCopy = view.findViewById(R.id.viewCopy);
        this.viewReload = view.findViewById(R.id.viewReload);
        this.localStatus = AskMsgStatus.Pending.getStatus();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final View getGroupFeedBack() {
        return this.groupFeedBack;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final View getLayoutError() {
        return this.layoutError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final View getLayoutRetry() {
        return this.layoutRetry;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final View getLayoutServer() {
        return this.layoutServer;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getLocalStatus() {
        return this.localStatus;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final LottieAnimationView getServerLoading() {
        return this.serverLoading;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final View getViewBad() {
        return this.viewBad;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final View getViewCopy() {
        return this.viewCopy;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final View getViewGood() {
        return this.viewGood;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final View getViewReload() {
        return this.viewReload;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final View getViewRetry() {
        return this.viewRetry;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TeXView getWebAskServerMsg() {
        return this.webAskServerMsg;
    }

    public final void m(int i) {
        this.localStatus = i;
    }
}
