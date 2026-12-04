package com.mathsolvenow.panda.ui.welcome.onboarding;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.time.LocalDate;
import java.time.YearMonth;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OnboardingCalendarViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u000f0\u000f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedState", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "Ljava/time/LocalDate;", OnboardingCalendarSheet.DATE_KEY, "", "select", "(Ljava/time/LocalDate;)V", "", "offset", "moveMonth", "(J)V", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;)V", "a", "()Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "mutableState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "getState", "()Landroidx/lifecycle/LiveData;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingCalendarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingCalendarViewModel.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
public final class OnboardingCalendarViewModel extends ViewModel {

    @NotNull
    private final MutableLiveData<OnboardingCalendarState> mutableState;

    @NotNull
    private final SavedStateHandle savedState;

    @NotNull
    private final LiveData<OnboardingCalendarState> state;

    public OnboardingCalendarViewModel(@NotNull SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedState");
        this.savedState = savedStateHandle;
        MutableLiveData<OnboardingCalendarState> mutableLiveData = new MutableLiveData<>(a());
        this.mutableState = mutableLiveData;
        this.state = mutableLiveData;
    }

    public final OnboardingCalendarState a() {
        Object obj;
        Object obj2;
        String str = (String) this.savedState.get("selectedDate");
        if (str == null) {
            str = (String) this.savedState.get("initialDate");
        }
        OnboardingCalendarState.Companion companion = OnboardingCalendarState.INSTANCE;
        try {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(LocalDate.parse(str));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        OnboardingCalendarState onboardingCalendarStateCreate$default = OnboardingCalendarState.Companion.create$default(companion, (LocalDate) obj, null, 2, null);
        try {
            obj2 = Result.constructor-impl(YearMonth.parse((CharSequence) this.savedState.get("displayedMonth")));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        YearMonth yearMonth = (YearMonth) (Result.isFailure-impl(obj2) ? null : obj2);
        return (yearMonth == null || yearMonth.compareTo(YearMonth.from(onboardingCalendarStateCreate$default.getMinimumDate())) < 0) ? onboardingCalendarStateCreate$default : OnboardingCalendarState.copy$default(onboardingCalendarStateCreate$default, null, null, yearMonth, 3, null);
    }

    public final void b(OnboardingCalendarState state) {
        this.savedState.set("selectedDate", state.getSelectedDate().toString());
        this.savedState.set("displayedMonth", state.getDisplayedMonth().toString());
        this.mutableState.setValue(state);
    }

    @NotNull
    public final LiveData<OnboardingCalendarState> getState() {
        return this.state;
    }

    public final void moveMonth(long offset) {
        Object value = this.mutableState.getValue();
        if (value == null) {
            throw new IllegalStateException("Required value was null.");
        }
        b(((OnboardingCalendarState) value).moveMonth(offset));
    }

    public final void select(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, OnboardingCalendarSheet.DATE_KEY);
        Object value = this.mutableState.getValue();
        if (value == null) {
            throw new IllegalStateException("Required value was null.");
        }
        b(((OnboardingCalendarState) value).select(date));
    }
}
