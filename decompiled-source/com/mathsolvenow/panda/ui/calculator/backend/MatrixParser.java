package com.mathsolvenow.panda.ui.calculator.backend;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MatrixParser.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0013\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0005\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010!R\"\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010!¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/MatrixParser;", "Lcom/mathsolvenow/panda/ui/calculator/backend/Parser;", "", "inputString", "", "isRadMode", "", "precision", "<init>", "(Ljava/lang/String;ZI)V", "", "tokenize", "()V", "matrixParse", "shuntingyard", "Lcom/mathsolvenow/panda/ui/calculator/backend/Matrix;", "parse", "()Lcom/mathsolvenow/panda/ui/calculator/backend/Matrix;", "", "expression", "", "a", "(Ljava/lang/Object;I)D", "f", "Z", "()Z", "g", "I", "getPrecision", "()I", "h", "getSquare", "setSquare", "(Z)V", "square", "i", "getSingle", "setSingle", "single", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMatrixParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MatrixParser.kt\ncom/mathsolvenow/panda/ui/calculator/backend/MatrixParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n1#2:336\n*E\n"})
public final class MatrixParser extends Parser {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isRadMode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int precision;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean square;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean single;

    public /* synthetic */ MatrixParser(String str, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? 10 : i);
    }

    public final double a(Object expression, int precision) {
        Double doubleOrNull;
        if (expression instanceof Number) {
            return ((Number) expression).doubleValue();
        }
        if (!(expression instanceof String) || (doubleOrNull = StringsKt.toDoubleOrNull((String) expression)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    public final int getPrecision() {
        return this.precision;
    }

    public final boolean getSingle() {
        return this.single;
    }

    public final boolean getSquare() {
        return this.square;
    }

    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    /* JADX INFO: renamed from: isRadMode, reason: from getter */
    public boolean getIsRadMode() {
        return this.isRadMode;
    }

    public final void matrixParse() {
        int size = getStream().size();
        for (int i = 0; i < size; i++) {
            Object obj = getStream().get(i);
            if (obj instanceof List) {
                List list = (List) obj;
                if (Intrinsics.areEqual(list.get(1), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B) && (list.get(0) instanceof String)) {
                    Object obj2 = list.get(0);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj2;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = StringsKt.split$default(str, new String[]{"\\\\"}, false, 0, 6, (Object) null).iterator();
                    while (it.hasNext()) {
                        List<String> listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"&"}, false, 0, 6, (Object) null);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str2 : listSplit$default) {
                            try {
                                arrayList2.add(Double.valueOf(a(new LaTexParser(StringsKt.trim(str2).toString(), false, 2, null).parse(), this.precision)));
                            } catch (Exception e) {
                                throw new IllegalArgumentException("Failed to parse matrix element '" + str2 + "': " + e.getMessage());
                            }
                        }
                        arrayList.add(arrayList2);
                    }
                    Matrix matrix = new Matrix(arrayList);
                    getStream().set(i, CollectionsKt.listOf(new Object[]{matrix, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                    if (this.single && matrix.getRows() == matrix.getCols()) {
                        this.square = true;
                    } else {
                        this.square = false;
                    }
                }
            }
        }
    }

    public final void setSingle(boolean z) {
        this.single = z;
    }

    public final void setSquare(boolean z) {
        this.square = z;
    }

    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    public void shuntingyard() {
        for (Object obj : getStream()) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            if (Intrinsics.areEqual(list.get(1), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                Object obj2 = list.get(0);
                if (obj2 != null) {
                    getOutputStack().add(obj2);
                }
            } else {
                while (!getOperStack().isEmpty()) {
                    Object objLast = CollectionsKt.last(getOperStack());
                    Intrinsics.checkNotNull(objLast, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list2 = (List) objLast;
                    if (!(list2.get(1) instanceof List)) {
                        break;
                    }
                    Object obj3 = list2.get(1);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    Object obj4 = ((List) obj3).get(1);
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj4).intValue();
                    Object obj5 = list.get(1);
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    Object obj6 = ((List) obj5).get(1);
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
                    if (iIntValue <= ((Integer) obj6).intValue()) {
                        break;
                    }
                    Object obj7 = list2.get(0);
                    if (obj7 != null) {
                        getOutputStack().add(obj7);
                    }
                    getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
                }
                getOperStack().add(obj);
            }
        }
        while (!getOperStack().isEmpty()) {
            Object objLast2 = CollectionsKt.last(getOperStack());
            Intrinsics.checkNotNull(objLast2, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Object obj8 = ((List) objLast2).get(0);
            if (obj8 != null) {
                getOutputStack().add(obj8);
            }
            getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
        }
    }

    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    public void tokenize() {
        Regex regex = new Regex("\\\\begin\\{bmatrix\\}(.*?)\\\\end\\{bmatrix\\}", RegexOption.DOT_MATCHES_ALL);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        int length = 0;
        while (length < getInputString().length()) {
            String strSubstring = getInputString().substring(length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (StringsKt.startsWith$default(strSubstring, "\\begin{bmatrix}", false, 2, (Object) null)) {
                MatchResult matchResultFind$default = Regex.find$default(regex, strSubstring, 0, 2, (Object) null);
                if (matchResultFind$default != null) {
                    arrayList.add(CollectionsKt.listOf(new Object[]{(String) matchResultFind$default.getGroupValues().get(1), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                    length += matchResultFind$default.getValue().length();
                }
            } else if (StringsKt.startsWith$default(strSubstring, "\\times", false, 2, (Object) null)) {
                arrayList.add(CollectionsKt.listOf(new Object[]{"\\times", CollectionsKt.listOf(new Object[]{"o", 3})}));
                length += 6;
            } else if (StringsKt.startsWith$default(strSubstring, "\\div", false, 2, (Object) null)) {
                arrayList.add(CollectionsKt.listOf(new Object[]{"\\div", CollectionsKt.listOf(new Object[]{"o", 3})}));
                length += 4;
            } else {
                if (StringsKt.startsWith$default(strSubstring, "+", false, 2, (Object) null)) {
                    arrayList.add(CollectionsKt.listOf(new Object[]{"+", CollectionsKt.listOf(new Object[]{"o", 2})}));
                } else if (StringsKt.startsWith$default(strSubstring, "-", false, 2, (Object) null)) {
                    arrayList.add(CollectionsKt.listOf(new Object[]{"-", CollectionsKt.listOf(new Object[]{"o", 2})}));
                } else {
                    CharsKt.isWhitespace(strSubstring.charAt(0));
                }
                length++;
            }
        }
        setStream(CollectionsKt.toMutableList(arrayList));
        int i = 0;
        while (i < getStream().size() - 1) {
            Object obj = getStream().get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            int i2 = i + 1;
            Object obj2 = getStream().get(i2);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj2;
            if (Intrinsics.areEqual(((List) obj).get(1), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B) && Intrinsics.areEqual(list.get(1), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                getStream().add(i2, CollectionsKt.listOf(new Object[]{"\\times", CollectionsKt.listOf(new Object[]{"o", 3})}));
                i = i2;
            }
            i++;
        }
        if (getStream().size() == 1 && (getStream().get(0) instanceof List)) {
            Object obj3 = getStream().get(0);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<*>");
            if (Intrinsics.areEqual(((List) obj3).get(1), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                z = true;
            }
        }
        this.single = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatrixParser(@NotNull String str, boolean z, int i) {
        super(str, z);
        Intrinsics.checkNotNullParameter(str, "inputString");
        this.isRadMode = z;
        this.precision = i;
    }

    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    @NotNull
    public Matrix parse() {
        tokenize();
        matrixParse();
        shuntingyard();
        ArrayList arrayList = new ArrayList();
        for (Object obj : getOutputStack()) {
            if (Intrinsics.areEqual(obj, "+")) {
                arrayList.add(((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))).plus((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))));
            } else if (Intrinsics.areEqual(obj, "-")) {
                arrayList.add(((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))).minus((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))));
            } else if (Intrinsics.areEqual(obj, "\\times")) {
                arrayList.add(((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))).times((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))));
            } else if (Intrinsics.areEqual(obj, "\\div")) {
                arrayList.add(((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))).times(((Matrix) arrayList.remove(CollectionsKt.getLastIndex(arrayList))).inverse()));
            } else {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.calculator.backend.Matrix");
                arrayList.add((Matrix) obj);
            }
        }
        if (arrayList.size() == 1) {
            return (Matrix) arrayList.get(0);
        }
        throw new IllegalArgumentException("Parse Error");
    }
}
