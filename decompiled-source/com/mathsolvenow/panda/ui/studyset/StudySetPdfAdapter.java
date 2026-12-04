package com.mathsolvenow.panda.ui.studyset;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ItemStudySetPdfBinding;
import com.mathsolvenow.panda.ui.vip.VipBuySheet;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetPdfAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\b\u0006*\u00011\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u00015B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u00072\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001b\u001a\u00020\u00072\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001b\u0010 J\u001b\u0010!\u001a\u00020\u00072\n\u0010\u0019\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function1;", "", "", "select", "preview", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;", "pdf", "", "pages", "submit", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder;I)V", "", "", "payloads", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder;ILjava/util/List;)V", "onViewRecycled", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder;)V", "clear", "()V", "i", "Lkotlinx/coroutines/CoroutineScope;", "j", "Lkotlin/jvm/functions/Function1;", CampaignEx.JSON_KEY_AD_K, "l", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;", VipBuySheet.DOCUMENT_KEY, "", "m", "Ljava/util/Set;", "selected", "com/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$cache$1", "n", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$cache$1;", "cache", "Holder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetPdfAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetPdfAdapter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n774#2:97\n865#2,2:98\n1869#2,2:100\n*S KotlinDebug\n*F\n+ 1 StudySetPdfAdapter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter\n*L\n32#1:97\n32#1:98,2\n32#1:100,2\n*E\n"})
public final class StudySetPdfAdapter extends RecyclerView.Adapter<Holder> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> select;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> preview;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public StudySetPdfDocument document;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Set<Integer> selected;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StudySetPdfAdapter$cache$1 cache;

    /* JADX INFO: compiled from: StudySetPdfAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemStudySetPdfBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter;Lcom/mathsolvenow/panda/databinding/ItemStudySetPdfBinding;)V", "", "index", "", "selection", "(I)V", "bind", "release", "()V", "c", "Lcom/mathsolvenow/panda/databinding/ItemStudySetPdfBinding;", "Lkotlinx/coroutines/Job;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/Job;", "job", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStudySetPdfAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetPdfAdapter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n256#2,2:97\n256#2,2:99\n1#3:101\n*S KotlinDebug\n*F\n+ 1 StudySetPdfAdapter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder\n*L\n62#1:97,2\n75#1:99,2\n*E\n"})
    public final class Holder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemStudySetPdfBinding binding;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public Job job;
        public final /* synthetic */ StudySetPdfAdapter e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(@NotNull StudySetPdfAdapter studySetPdfAdapter, ItemStudySetPdfBinding itemStudySetPdfBinding) {
            super(itemStudySetPdfBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemStudySetPdfBinding, "binding");
            this.e = studySetPdfAdapter;
            this.binding = itemStudySetPdfBinding;
        }

        public static final void c(StudySetPdfAdapter studySetPdfAdapter, int i, View view) {
            studySetPdfAdapter.select.invoke(Integer.valueOf(i));
        }

        public static final boolean d(StudySetPdfAdapter studySetPdfAdapter, int i, View view) {
            studySetPdfAdapter.preview.invoke(Integer.valueOf(i));
            return true;
        }

        public final void bind(final int index) {
            release();
            selection(index);
            this.binding.number.setText(String.valueOf(index + 1));
            LinearLayout root = this.binding.getRoot();
            final StudySetPdfAdapter studySetPdfAdapter = this.e;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.u1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudySetPdfAdapter.Holder.c(studySetPdfAdapter, index, view);
                }
            });
            LinearLayout root2 = this.binding.getRoot();
            final StudySetPdfAdapter studySetPdfAdapter2 = this.e;
            root2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.v1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return StudySetPdfAdapter.Holder.d(studySetPdfAdapter2, index, view);
                }
            });
            ProgressBar progressBar = this.binding.loading;
            Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
            progressBar.setVisibility(get(Integer.valueOf(index)) == null ? 0 : 8);
            StudySetPdfDocument studySetPdfDocument = this.e.document;
            if (studySetPdfDocument == null) {
                return;
            }
            Bitmap bitmap = get(Integer.valueOf(index));
            if (bitmap != null) {
                this.binding.image.setImageBitmap(bitmap);
            } else {
                this.job = BuildersKt.launch$default(this.e.scope, (CoroutineContext) null, (CoroutineStart) null, new StudySetPdfAdapter$Holder$bind$4(studySetPdfDocument, index, this, this.e, null), 3, (Object) null);
            }
        }

        public final void release() {
            Job job = this.job;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.job = null;
            this.binding.image.setImageDrawable((Drawable) null);
        }

        public final void selection(int index) {
            AppCompatImageView appCompatImageView = this.binding.selected;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "selected");
            appCompatImageView.setVisibility(this.e.selected.contains(Integer.valueOf(index)) ? 0 : 8);
            this.binding.selectionCircle.getShapeDrawableBuilder().setSolidColor(this.e.selected.contains(Integer.valueOf(index)) ? this.binding.getRoot().getContext().getColor(R.color.blue_primary) : -1).intoBackground();
            this.binding.getRoot().setSelected(this.e.selected.contains(Integer.valueOf(index)));
            this.binding.getRoot().setContentDescription(this.binding.getRoot().getContext().getString(R.string.ss_create_pages) + " " + (index + 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.mathsolvenow.panda.ui.studyset.StudySetPdfAdapter$cache$1] */
    public StudySetPdfAdapter(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Integer, Unit> function1, @NotNull Function1<? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(function1, "select");
        Intrinsics.checkNotNullParameter(function2, "preview");
        this.scope = coroutineScope;
        this.select = function1;
        this.preview = function2;
        this.selected = SetsKt.emptySet();
        this.cache = new LruCache<Integer, Bitmap>() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetPdfAdapter$cache$1
            @Override // android.util.LruCache
            public /* bridge */ /* synthetic */ int sizeOf(Integer num, Bitmap bitmap) {
                return sizeOf(num.intValue(), bitmap);
            }

            public int sizeOf(int key, Bitmap value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return value.getByteCount();
            }
        };
    }

    public final void clear() {
        this.document = null;
        evictAll();
    }

    public int getItemCount() {
        StudySetPdfDocument studySetPdfDocument = this.document;
        if (studySetPdfDocument != null) {
            return studySetPdfDocument.getPageCount();
        }
        return 0;
    }

    public final void submit(@Nullable StudySetPdfDocument pdf, @NotNull List<Integer> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        if (this.document != pdf) {
            this.document = pdf;
            evictAll();
            this.selected = CollectionsKt.toSet(pages);
            notifyDataSetChanged();
            return;
        }
        List<Integer> list = pages;
        Set setUnion = CollectionsKt.union(this.selected, CollectionsKt.toSet(list));
        Set<Integer> set = this.selected;
        this.selected = CollectionsKt.toSet(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setUnion) {
            int iIntValue = ((Number) obj).intValue();
            if (set.contains(Integer.valueOf(iIntValue)) != this.selected.contains(Integer.valueOf(iIntValue))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            notifyItemChanged(((Number) it.next()).intValue(), "selection");
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((Holder) viewHolder, i, (List<Object>) list);
    }

    @NotNull
    public Holder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemStudySetPdfBinding itemStudySetPdfBindingInflate = ItemStudySetPdfBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemStudySetPdfBindingInflate, "inflate(...)");
        return new Holder(this, itemStudySetPdfBindingInflate);
    }

    public void onViewRecycled(@NotNull Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.release();
    }

    public void onBindViewHolder(@NotNull Holder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position);
    }

    public void onBindViewHolder(@NotNull Holder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            holder.bind(position);
        } else {
            holder.selection(position);
        }
    }
}
