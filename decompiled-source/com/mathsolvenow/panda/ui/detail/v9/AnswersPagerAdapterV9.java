package com.mathsolvenow.panda.ui.detail.v9;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswersPagerAdapterV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswersPagerAdapterV9;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "activity", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;", "attemptList", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/util/List;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "", "getItemId", "(I)J", "itemId", "", "containsItem", "(J)Z", "attemptData", "", "appendAttempt", "(Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;)V", "newData", "", "modelOrder", "appendAttemptForModel", "(Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;Ljava/util/List;)I", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9;", "getFragmentAt", "(I)Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9;", "getAllData", "()Ljava/util/List;", "updateAnswerAtPosition", "(ILcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;)V", "a", "()V", "i", "Landroidx/fragment/app/FragmentActivity;", "j", "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/List;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnswersPagerAdapterV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswersPagerAdapterV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswersPagerAdapterV9\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,147:1\n1761#2,3:148\n*S KotlinDebug\n*F\n+ 1 AnswersPagerAdapterV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswersPagerAdapterV9\n*L\n38#1:148,3\n*E\n"})
public final class AnswersPagerAdapterV9 extends FragmentStateAdapter {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final FragmentActivity activity;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String questionId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<AnswerFragmentDataV9> attemptList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswersPagerAdapterV9(@NotNull FragmentActivity fragmentActivity, @NotNull String str, @NotNull List<AnswerFragmentDataV9> list) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(list, "attemptList");
        this.activity = fragmentActivity;
        this.questionId = str;
        this.attemptList = list;
    }

    public final void a() {
        CollectionsKt.getLastIndex(this.attemptList);
        int size = this.attemptList.size();
        for (int i = 0; i < size; i++) {
            getFragmentAt(i);
        }
    }

    public final void appendAttempt(@NotNull AnswerFragmentDataV9 attemptData) {
        Intrinsics.checkNotNullParameter(attemptData, "attemptData");
        this.attemptList.add(attemptData);
        notifyItemInserted(CollectionsKt.getLastIndex(this.attemptList));
    }

    public final int appendAttemptForModel(@NotNull AnswerFragmentDataV9 newData, @NotNull List<String> modelOrder) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(newData, "newData");
        Intrinsics.checkNotNullParameter(modelOrder, "modelOrder");
        String answerDisplayModel = newData.getAnswerDisplayModel();
        if (answerDisplayModel == null || (iIndexOf = modelOrder.indexOf(answerDisplayModel)) == -1) {
            return -1;
        }
        int size = this.attemptList.size();
        int size2 = this.attemptList.size();
        for (int i = 0; i < size2; i++) {
            String answerDisplayModel2 = this.attemptList.get(i).getAnswerDisplayModel();
            if (answerDisplayModel2 != null && modelOrder.indexOf(answerDisplayModel2) > iIndexOf) {
                size = i;
                break;
            }
        }
        this.attemptList.add(size, newData);
        notifyItemInserted(size);
        a();
        return size;
    }

    public boolean containsItem(long itemId) {
        List<AnswerFragmentDataV9> list = this.attemptList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((AnswerFragmentDataV9) it.next()).getAnswerId().hashCode() == itemId) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public Fragment createFragment(int position) {
        AnswerFragmentDataV9 answerFragmentDataV9 = this.attemptList.get(position);
        return AnswerAttemptFragmentV9.INSTANCE.newInstance(this.questionId, answerFragmentDataV9.getAnswerId(), answerFragmentDataV9.getAnswerDisplayModel(), answerFragmentDataV9.getAttemptNo(), position == CollectionsKt.getLastIndex(this.attemptList));
    }

    @NotNull
    public final List<AnswerFragmentDataV9> getAllData() {
        return this.attemptList;
    }

    @Nullable
    public final AnswerAttemptFragmentV9 getFragmentAt(int position) {
        if (position < 0 || position >= this.attemptList.size()) {
            return null;
        }
        Fragment fragmentFindFragmentByTag = this.activity.getSupportFragmentManager().findFragmentByTag("f" + getItemId(position));
        if (fragmentFindFragmentByTag instanceof AnswerAttemptFragmentV9) {
            return (AnswerAttemptFragmentV9) fragmentFindFragmentByTag;
        }
        return null;
    }

    public int getItemCount() {
        return this.attemptList.size();
    }

    public long getItemId(int position) {
        return this.attemptList.get(position).getAnswerId().hashCode();
    }

    public final void updateAnswerAtPosition(int position, @NotNull AnswerFragmentDataV9 newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (position < 0 || position >= this.attemptList.size()) {
            return;
        }
        this.attemptList.set(position, newData);
        notifyItemChanged(position);
    }
}
