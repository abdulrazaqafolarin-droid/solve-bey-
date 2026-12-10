package com.mathsolvenow.panda.ui.main.aitutor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AITutorAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0004\b\u0019\u0010\u0007J\u001b\u0010\u001b\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0004\b\u001b\u0010\u0007R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/aitutor/AITutorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "aiTutors", "<init>", "(Ljava/util/List;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "", "messages", "setData", "newAiTutors", "updateData", "i", "Ljava/util/List;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AITutorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @NotNull
    public static final String CHAT_TAG = "AITutorAdapter";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<AiTutor> aiTutors;

    public AITutorAdapter(@NotNull List<AiTutor> list) {
        Intrinsics.checkNotNullParameter(list, "aiTutors");
        this.aiTutors = list;
    }

    public int getItemCount() {
        return this.aiTutors.size();
    }

    public int getItemViewType(int position) {
        return this.aiTutors.get(position).getMessageType();
    }

    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AiTutor aiTutor = this.aiTutors.get(position);
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 1) {
            ((MessageSentViewHolder) holder).bind(aiTutor);
        } else if (itemViewType == 2) {
            ((MessageReceivedViewHolder) holder).bind(aiTutor);
        } else {
            if (itemViewType != 3) {
                return;
            }
            ((DateViewHolder) holder).bind(aiTutor);
        }
    }

    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message_sent, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new MessageSentViewHolder(viewInflate);
        }
        if (viewType == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message_received, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new MessageReceivedViewHolder(viewInflate2);
        }
        if (viewType != 3) {
            throw new IllegalArgumentException("Invalid view type");
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_date, parent, false);
        Intrinsics.checkNotNull(viewInflate3);
        return new DateViewHolder(viewInflate3);
    }

    public final void setData(@NotNull List<AiTutor> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.aiTutors.clear();
        this.aiTutors.addAll(messages);
        notifyDataSetChanged();
    }

    public final void updateData(@NotNull List<AiTutor> newAiTutors) {
        Intrinsics.checkNotNullParameter(newAiTutors, "newAiTutors");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new AiTutorDiffCallback(this.aiTutors, newAiTutors));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.aiTutors.clear();
        this.aiTutors.addAll(newAiTutors);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }
}
