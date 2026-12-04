package com.mathsolvenow.panda.ui.main.aitutor;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.StringUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mathsolvenow.panda.ui.view.DotProgressBar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AITutorAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/aitutor/MessageReceivedViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "message", "", "bind", "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;)V", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "messageBody", "Lcom/mathsolvenow/panda/ui/view/DotProgressBar;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/view/DotProgressBar;", "loading", "Landroid/widget/LinearLayout;", "e", "Landroid/widget/LinearLayout;", "lyTry", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageReceivedViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TextView messageBody;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DotProgressBar loading;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout lyTry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageReceivedViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        View viewFindViewById = view.findViewById(R.id.text_received);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.messageBody = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.pb_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.loading = (DotProgressBar) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.ly_try_again);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.lyTry = (LinearLayout) viewFindViewById3;
    }

    public static final void b(MessageReceivedViewHolder messageReceivedViewHolder, AiTutor aiTutor, View view) {
        messageReceivedViewHolder.lyTry.setVisibility(8);
        messageReceivedViewHolder.loading.setVisibility(0);
        aiTutor.setNativeStatus(0);
        LiveEventBus.get(AITutorFragmentKt.AITUTOR_TRY_AGAIN_KEY, Long.TYPE).post(Long.valueOf(aiTutor.getAskTime()));
    }

    public final void bind(@NotNull final AiTutor message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.messageBody.setVisibility(8);
        this.loading.setVisibility(8);
        this.lyTry.setVisibility(8);
        if (message.getNativeStatus() == 0) {
            this.loading.setVisibility(0);
            return;
        }
        if (message.getRequestStatus() != 0 || StringUtils.isEmpty(message.getAnswer())) {
            this.lyTry.setVisibility(0);
            this.lyTry.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.aitutor.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MessageReceivedViewHolder.b(this.a, message, view);
                }
            });
        } else {
            this.messageBody.setText(message.getAnswer());
            this.messageBody.setVisibility(0);
        }
    }
}
