package com.mathsolvenow.panda.ui.welcome.onboarding;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.DialogOnboardingCalendarBinding;
import com.mathsolvenow.panda.databinding.ItemOnboardingCalendarDayBinding;
import com.mathsolvenow.panda.ui.main.home.HomeBottomSheet;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.text.DateFormatSymbols;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingCalendarSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00178\u0014X\u0094D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010+\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet;", "Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Lcom/mathsolvenow/panda/databinding/DialogOnboardingCalendarBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogOnboardingCalendarBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "state", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "j", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", TtmlNode.TAG_P, "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "getHeightFraction", "()F", "heightFraction", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarViewModel;", "e", "Lkotlin/Lazy;", CampaignEx.JSON_KEY_AD_K, "()Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarViewModel;", "model", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$DaysAdapter;", "f", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$DaysAdapter;", "adapter", "Ljava/time/DayOfWeek;", "kotlin.jvm.PlatformType", "g", "Ljava/time/DayOfWeek;", "firstWeekday", "Companion", "DaysAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingCalendarSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingCalendarSheet.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,151:1\n106#2,15:152\n*S KotlinDebug\n*F\n+ 1 OnboardingCalendarSheet.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet\n*L\n43#1:152,15\n*E\n"})
public final class OnboardingCalendarSheet extends HomeBottomSheet<DialogOnboardingCalendarBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DATE_KEY = "date";

    @NotNull
    public static final String RESULT_KEY = "onboardingCalendarResult";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float heightFraction = 1.0f;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy model;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DaysAdapter adapter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final DayOfWeek firstWeekday;

    /* JADX INFO: compiled from: OnboardingCalendarSheet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$Companion;", "", "<init>", "()V", "RESULT_KEY", "", "DATE_KEY", "TAG", "show", "", "manager", "Landroidx/fragment/app/FragmentManager;", "initialDate", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOnboardingCalendarSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingCalendarSheet.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @Nullable String initialDate) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            if (manager.isStateSaved() || manager.findFragmentByTag("onboardingCalendar") != null) {
                return;
            }
            OnboardingCalendarSheet onboardingCalendarSheet = new OnboardingCalendarSheet();
            onboardingCalendarSheet.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("initialDate", initialDate)}));
            onboardingCalendarSheet.showNow(manager, "onboardingCalendar");
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: OnboardingCalendarSheet.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$DaysAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$DaysAdapter$Holder;", "Lkotlin/Function1;", "Ljava/time/LocalDate;", "", "onSelect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "state", "", "days", "e", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$DaysAdapter$Holder;", "holder", "position", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$DaysAdapter$Holder;I)V", "i", "Lkotlin/jvm/functions/Function1;", "j", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/List;", "Holder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DaysAdapter extends RecyclerView.Adapter<Holder> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Function1<LocalDate, Unit> onSelect;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        public OnboardingCalendarState state;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        public List<LocalDate> days;

        /* JADX INFO: compiled from: OnboardingCalendarSheet.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarSheet$DaysAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemOnboardingCalendarDayBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemOnboardingCalendarDayBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemOnboardingCalendarDayBinding;", "getBinding", "()Lcom/mathsolvenow/panda/databinding/ItemOnboardingCalendarDayBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Holder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final ItemOnboardingCalendarDayBinding binding;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Holder(@NotNull ItemOnboardingCalendarDayBinding itemOnboardingCalendarDayBinding) {
                super(itemOnboardingCalendarDayBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemOnboardingCalendarDayBinding, "binding");
                this.binding = itemOnboardingCalendarDayBinding;
            }

            @NotNull
            public final ItemOnboardingCalendarDayBinding getBinding() {
                return this.binding;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DaysAdapter(@NotNull Function1<? super LocalDate, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "onSelect");
            this.onSelect = function1;
            this.days = CollectionsKt.emptyList();
        }

        public static final void c(DaysAdapter daysAdapter, LocalDate localDate, View view) {
            daysAdapter.onSelect.invoke(localDate);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull Holder holder, int position) {
            int i;
            Intrinsics.checkNotNullParameter(holder, "holder");
            OnboardingCalendarState onboardingCalendarState = this.state;
            if (onboardingCalendarState == null) {
                return;
            }
            final LocalDate localDate = this.days.get(position);
            ItemOnboardingCalendarDayBinding binding = holder.getBinding();
            int i2 = 0;
            binding.getRoot().setVisibility(localDate == null ? 4 : 0);
            if (localDate == null) {
                binding.getRoot().setOnClickListener(null);
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(localDate, onboardingCalendarState.getSelectedDate());
            boolean zAreEqual2 = Intrinsics.areEqual(localDate, onboardingCalendarState.getToday());
            binding.getRoot().setEnabled(localDate.compareTo((ChronoLocalDate) onboardingCalendarState.getMinimumDate()) >= 0);
            binding.getRoot().setContentDescription(localDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(binding.getRoot().getResources().getConfiguration().getLocales().get(0))));
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OnboardingCalendarSheet.DaysAdapter.c(this.a, localDate, view);
                }
            });
            binding.dayNumber.setText(String.valueOf(localDate.getDayOfMonth()));
            ShapeTextView shapeTextView = binding.dayNumber;
            Context context = binding.getRoot().getContext();
            int i3 = R.color.ob_brand;
            if (zAreEqual) {
                i = android.R.color.white;
            } else {
                i = zAreEqual2 ? 2131100598 : 2131099844;
            }
            shapeTextView.setTextColor(ContextCompat.getColor(context, i));
            ShapeDrawableBuilder shapeDrawableBuilder = binding.dayNumber.getShapeDrawableBuilder();
            Context context2 = binding.getRoot().getContext();
            if (!zAreEqual) {
                i3 = android.R.color.transparent;
            }
            ShapeDrawableBuilder solidColor = shapeDrawableBuilder.setSolidColor(ContextCompat.getColor(context2, i3));
            if (zAreEqual2 && !zAreEqual) {
                i2 = (int) binding.getRoot().getResources().getDisplayMetrics().density;
            }
            solidColor.setStrokeSize(i2).intoBackground();
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Holder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ItemOnboardingCalendarDayBinding itemOnboardingCalendarDayBindingInflate = ItemOnboardingCalendarDayBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemOnboardingCalendarDayBindingInflate, "inflate(...)");
            return new Holder(itemOnboardingCalendarDayBindingInflate);
        }

        public final void e(@NotNull OnboardingCalendarState state, @NotNull List<LocalDate> days) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(days, "days");
            this.state = state;
            this.days = days;
            notifyDataSetChanged();
        }

        public int getItemCount() {
            return this.days.size();
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet$onViewCreated$4, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingCalendarSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<LocalDate, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, OnboardingCalendarViewModel.class, "select", "select(Ljava/time/LocalDate;)V", 0);
        }

        public final void a(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "p0");
            ((OnboardingCalendarViewModel) ((CallableReference) this).receiver).select(localDate);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((LocalDate) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet$onViewCreated$5, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingCalendarSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<OnboardingCalendarState, Unit> {
        public AnonymousClass5(Object obj) {
            super(1, obj, OnboardingCalendarSheet.class, "render", "render(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;)V", 0);
        }

        public final void a(OnboardingCalendarState onboardingCalendarState) {
            Intrinsics.checkNotNullParameter(onboardingCalendarState, "p0");
            ((OnboardingCalendarSheet) ((CallableReference) this).receiver).p(onboardingCalendarState);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((OnboardingCalendarState) obj);
            return Unit.INSTANCE;
        }
    }

    public OnboardingCalendarSheet() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m220invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStoreOwner m221invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.model = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(OnboardingCalendarViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m222invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m223invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m224invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return (hasDefaultViewModelProviderFactory2 == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.firstWeekday = WeekFields.of(Resources.getSystem().getConfiguration().getLocales().get(0)).getFirstDayOfWeek();
    }

    public static final void l(OnboardingCalendarSheet onboardingCalendarSheet, View view) {
        onboardingCalendarSheet.dismiss();
    }

    public static final void m(OnboardingCalendarSheet onboardingCalendarSheet, View view) {
        onboardingCalendarSheet.k().moveMonth(-1L);
    }

    public static final void n(OnboardingCalendarSheet onboardingCalendarSheet, View view) {
        onboardingCalendarSheet.k().moveMonth(1L);
    }

    public static final void o(OnboardingCalendarSheet onboardingCalendarSheet, View view) {
        LocalDate selectedDate;
        OnboardingCalendarState onboardingCalendarState = (OnboardingCalendarState) onboardingCalendarSheet.k().getState().getValue();
        if (onboardingCalendarState == null || (selectedDate = onboardingCalendarState.getSelectedDate()) == null) {
            return;
        }
        onboardingCalendarSheet.getParentFragmentManager().setFragmentResult(RESULT_KEY, BundleKt.bundleOf(new Pair[]{TuplesKt.to(DATE_KEY, selectedDate.toString())}));
        onboardingCalendarSheet.dismiss();
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    public float getHeightFraction() {
        return this.heightFraction;
    }

    public final void j() {
        String[] shortWeekdays = new DateFormatSymbols(getResources().getConfiguration().getLocales().get(0)).getShortWeekdays();
        for (int i = 0; i < 7; i++) {
            int value = (this.firstWeekday.plus(i).getValue() % 7) + 1;
            ShapeTextView shapeTextView = new ShapeTextView(requireContext());
            shapeTextView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
            shapeTextView.setGravity(17);
            shapeTextView.setText(shortWeekdays[value]);
            shapeTextView.setTextSize(10.0f);
            shapeTextView.setTypeface(ResourcesCompat.getFont(shapeTextView.getContext(), R.font.inter_semibold));
            shapeTextView.setTextColor(ContextCompat.getColor(shapeTextView.getContext(), 2131099847));
            shapeTextView.setIncludeFontPadding(false);
            getBinding().weekdays.addView(shapeTextView);
        }
    }

    public final OnboardingCalendarViewModel k() {
        return (OnboardingCalendarViewModel) this.model.getValue();
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    public void onStart() {
        BottomSheetBehavior behavior;
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.5f);
        }
        BottomSheetDialog dialog2 = getDialog();
        BottomSheetDialog bottomSheetDialog = dialog2 instanceof BottomSheetDialog ? dialog2 : null;
        if (bottomSheetDialog == null || (behavior = bottomSheetDialog.getBehavior()) == null) {
            return;
        }
        behavior.setDraggable(false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle state) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        getBinding().close.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnboardingCalendarSheet.l(this.a, view2);
            }
        });
        getBinding().previous.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnboardingCalendarSheet.m(this.a, view2);
            }
        });
        getBinding().next.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnboardingCalendarSheet.n(this.a, view2);
            }
        });
        this.adapter = new DaysAdapter(new AnonymousClass4(k()));
        getBinding().days.setLayoutManager(new GridLayoutManager(requireContext(), 7));
        RecyclerView recyclerView = getBinding().days;
        DaysAdapter daysAdapter = this.adapter;
        if (daysAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            daysAdapter = null;
        }
        recyclerView.setAdapter(daysAdapter);
        j();
        k().getState().observe(getViewLifecycleOwner(), new OnboardingCalendarSheet$sam$androidx_lifecycle_Observer$0(new AnonymousClass5(this)));
        getBinding().confirm.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnboardingCalendarSheet.o(this.a, view2);
            }
        });
    }

    public final void p(OnboardingCalendarState state) {
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        getBinding().month.setText(state.getDisplayedMonth().atDay(1).format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "MMMMyyyy"), locale)));
        getBinding().previous.setContentDescription(state.getDisplayedMonth().minusMonths(1L).atDay(1).format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "MMMMyyyy"), locale)));
        getBinding().next.setContentDescription(state.getDisplayedMonth().plusMonths(1L).atDay(1).format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "MMMMyyyy"), locale)));
        getBinding().previous.setEnabled(state.getCanMoveBack());
        getBinding().previous.setAlpha(state.getCanMoveBack() ? 1.0f : 0.35f);
        getBinding().confirm.setText(getString(R.string.ob_onboarding_exam_date_calendar_confirm, new Object[]{state.getSelectedDate().format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "MMMd"), locale))}));
        DaysAdapter daysAdapter = this.adapter;
        if (daysAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            daysAdapter = null;
        }
        DayOfWeek dayOfWeek = this.firstWeekday;
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "firstWeekday");
        daysAdapter.e(state, state.days(dayOfWeek));
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    @NotNull
    public DialogOnboardingCalendarBinding inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogOnboardingCalendarBinding dialogOnboardingCalendarBindingInflate = DialogOnboardingCalendarBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogOnboardingCalendarBindingInflate, "inflate(...)");
        return dialogOnboardingCalendarBindingInflate;
    }
}
