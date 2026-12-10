package com.mathsolvenow.panda.ui.main.aitutor;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mbridge.msdk.MBridgeConstans;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AITutorAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/aitutor/DateViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "message", "", "bind", "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;)V", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "dateTextView", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DateViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TextView dateTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        View viewFindViewById = view.findViewById(R.id.date_text_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.dateTextView = (TextView) viewFindViewById;
    }

    public final void bind(@NotNull AiTutor message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.dateTextView.setText(new SimpleDateFormat("MMM/dd HH:mm", Locale.getDefault()).format(Long.valueOf(message.getAskTime())));
    }
}
