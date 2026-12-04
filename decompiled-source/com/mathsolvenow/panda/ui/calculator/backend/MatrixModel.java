package com.mathsolvenow.panda.ui.calculator.backend;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: mathmodel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u0015J\u0006\u0010\u001b\u001a\u00020\u0006J\u0010\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\tJ\u0017\u0010\u001e\u001a\u00020\u00152\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010 R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/MatrixModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_matrixExpHistory", "", "", "_matrixExpression", "_matrix", "", "_precision", "", "_single", "", "_square", "single", "getSingle", "()Z", "square", "getSquare", "updateExpression", "", "expression", "calc", "norm", "transpose", "invert", "display", "matrix2String", "matrix", "changeSetting", "precision", "(Ljava/lang/Integer;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nmathmodel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 mathmodel.kt\ncom/mathsolvenow/panda/ui/calculator/backend/MatrixModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
public final class MatrixModel extends ViewModel {

    @Nullable
    private Object _matrix;
    private int _precision;

    @NotNull
    private List<String> _matrixExpHistory = new ArrayList();

    @NotNull
    private String _matrixExpression = "";
    private boolean _single = true;
    private boolean _square = true;

    public static /* synthetic */ void changeSetting$default(MatrixModel matrixModel, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        matrixModel.changeSetting(num);
    }

    public final void calc() {
        this._matrixExpHistory.add(this._matrixExpression);
        updateExpression(matrix2String(this._matrix));
    }

    public final void changeSetting(@Nullable Integer precision) {
        if (precision != null) {
            this._precision = precision.intValue();
        }
    }

    @NotNull
    public final String display() {
        char[] charArray = this._matrixExpression.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        List list = ArraysKt.toList(charArray);
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Character) list.get(i)).charValue() == '\\') {
                arrayList.add('\\');
                arrayList.add('\\');
            } else {
                arrayList.add(list.get(i));
            }
        }
        return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: renamed from: getSingle, reason: from getter */
    public final boolean get_single() {
        return this._single;
    }

    /* JADX INFO: renamed from: getSquare, reason: from getter */
    public final boolean get_square() {
        return this._square;
    }

    public final void invert() {
        this._matrixExpHistory.add(this._matrixExpression);
    }

    @NotNull
    public final String matrix2String(@Nullable Object matrix) {
        return "";
    }

    public final void norm() {
        this._matrixExpHistory.add(this._matrixExpression);
        this._single = false;
        this._square = false;
    }

    public final void transpose() {
        this._matrixExpHistory.add(this._matrixExpression);
    }

    public final void updateExpression(@NotNull String expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        this._matrixExpression = expression;
        MatrixParser matrixParser = new MatrixParser(expression, false, this._precision, 2, null);
        this._matrix = matrixParser.parse();
        this._single = matrixParser.getSingle();
        this._square = matrixParser.getSquare();
    }
}
