package com.mathsolvenow.panda.ui.calculator.backend;

import android.animation.ValueAnimator;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: mathmodel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000eJ#\u0010$\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0006J\u0006\u0010*\u001a\u00020\"J\u000e\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_expressionHistory", "", "", "_resultHistory", "_expression", "_result", "Landroidx/lifecycle/MutableLiveData;", "_precision", "", "_isRadMode", "", "isClearable", "()Landroidx/lifecycle/MutableLiveData;", "setClearable", "(Landroidx/lifecycle/MutableLiveData;)V", "_resultIndex", "equalAnimation", "Landroid/animation/ValueAnimator;", "getEqualAnimation", "()Landroid/animation/ValueAnimator;", "setEqualAnimation", "(Landroid/animation/ValueAnimator;)V", "result", "Landroidx/lifecycle/LiveData;", "getResult", "()Landroidx/lifecycle/LiveData;", "hasHistory", "getHasHistory", "()Z", "changeClearable", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "changeSetting", "precision", "isRadMode", "(Ljava/lang/Integer;Ljava/lang/Boolean;)V", "updateExpression", "expression", "calcNumber", "checkHistory", "toPrevious", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nmathmodel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 mathmodel.kt\ncom/mathsolvenow/panda/ui/calculator/backend/MathModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
public final class MathModel extends ViewModel {
    private int _resultIndex;

    @Nullable
    private ValueAnimator equalAnimation;

    @NotNull
    private List<String> _expressionHistory = new ArrayList();

    @NotNull
    private List<String> _resultHistory = new ArrayList();

    @NotNull
    private String _expression = "";

    @NotNull
    private MutableLiveData<String> _result = new MutableLiveData<>("");
    private int _precision = 8;
    private boolean _isRadMode = true;

    @NotNull
    private MutableLiveData<Boolean> isClearable = new MutableLiveData<>(Boolean.FALSE);

    public static /* synthetic */ void changeSetting$default(MathModel mathModel, Integer num, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        mathModel.changeSetting(num, bool);
    }

    public final void calcNumber() {
        String strB;
        LaTexParser laTexParser;
        if (this._expression.length() == 0) {
            strB = "";
        } else {
            try {
                if (this._resultHistory.size() < 1) {
                    laTexParser = new LaTexParser(this._expression, this._isRadMode);
                } else {
                    String str = this._expression;
                    List<String> list = this._resultHistory;
                    laTexParser = new LaTexParser(StringsKt.replace$default(str, "Ans", "{" + ((Object) list.get(list.size() - 1)) + "}", false, 4, (Object) null), this._isRadMode);
                }
                strB = MathmodelKt.b(MathmodelKt.calc(laTexParser.parse(), this._precision), this._precision);
            } catch (Exception unused) {
                strB = "Error";
            }
        }
        this._result.postValue(strB);
    }

    public final void changeClearable(boolean b) {
        this.isClearable.postValue(Boolean.valueOf(b));
        if (!b || this._expression.length() <= 0) {
            ValueAnimator valueAnimator = this.equalAnimation;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                return;
            }
            return;
        }
        this._expressionHistory.add(this._expression);
        List<String> list = this._resultHistory;
        String str = (String) this._result.getValue();
        if (str == null) {
            str = "";
        }
        list.add(str);
        this._resultIndex = this._expressionHistory.size();
        ValueAnimator valueAnimator2 = this.equalAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    public final void changeSetting(@Nullable Integer precision, @Nullable Boolean isRadMode) {
        if (precision != null) {
            this._precision = precision.intValue();
        }
        if (isRadMode != null) {
            this._isRadMode = isRadMode.booleanValue();
        }
    }

    @NotNull
    public final String checkHistory(boolean toPrevious) throws Exception {
        int i;
        int i2;
        if (toPrevious && (i2 = this._resultIndex) > 0) {
            i = i2 - 1;
        } else {
            if (toPrevious || this._resultIndex + 1 >= this._resultHistory.size()) {
                throw new Exception("Out of Range");
            }
            i = this._resultIndex + 1;
        }
        this._resultIndex = i;
        char[] charArray = this._expressionHistory.get(i).toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        List list = ArraysKt.toList(charArray);
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((Character) list.get(i3)).charValue() == '\\') {
                arrayList.add('\\');
                arrayList.add('\\');
            } else {
                arrayList.add(list.get(i3));
            }
        }
        this._expression = CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        this._result.setValue(this._resultHistory.get(this._resultIndex));
        return this._expression;
    }

    @Nullable
    public final ValueAnimator getEqualAnimation() {
        return this.equalAnimation;
    }

    public final boolean getHasHistory() {
        return this._resultHistory.size() > 1 && this._resultIndex == this._resultHistory.size();
    }

    @NotNull
    public final LiveData<String> getResult() {
        return this._result;
    }

    @NotNull
    public final MutableLiveData<Boolean> isClearable() {
        return this.isClearable;
    }

    public final void setClearable(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isClearable = mutableLiveData;
    }

    public final void setEqualAnimation(@Nullable ValueAnimator valueAnimator) {
        this.equalAnimation = valueAnimator;
    }

    public final void updateExpression(@NotNull String expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        this._expression = expression;
    }
}
