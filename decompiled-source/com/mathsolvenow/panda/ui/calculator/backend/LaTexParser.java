package com.mathsolvenow.panda.ui.calculator.backend;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: latex.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001aJ\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0013J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u001aJ\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u001aJ\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b\u0005\u0010(¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/LaTexParser;", "Lcom/mathsolvenow/panda/ui/calculator/backend/Parser;", "", "inputString", "", "isRadMode", "<init>", "(Ljava/lang/String;Z)V", "", "tokenize", "()V", "shuntingyard", "", "parse", "()Ljava/lang/Object;", TtmlNode.LEFT, TtmlNode.RIGHT, "", "c", "(Ljava/lang/Object;Ljava/lang/Object;)D", "n", "j", "g", CampaignEx.JSON_KEY_AD_K, "operand", "l", "(Ljava/lang/Object;)D", "f", "o", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "h", "base", "i", "m", "a", "value", TtmlNode.TAG_P, "Z", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nlatex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 latex.kt\ncom/mathsolvenow/panda/ui/calculator/backend/LaTexParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,792:1\n1761#2,3:793\n1761#2,3:796\n1761#2,3:799\n1#3:802\n*S KotlinDebug\n*F\n+ 1 latex.kt\ncom/mathsolvenow/panda/ui/calculator/backend/LaTexParser\n*L\n326#1:793,3\n347#1:796,3\n368#1:799,3\n*E\n"})
public final class LaTexParser extends Parser {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isRadMode;

    public /* synthetic */ LaTexParser(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z);
    }

    public final double a(Object operand) {
        return Math.abs(p(operand));
    }

    public final double b(Object operand) {
        double dP = p(operand);
        if (dP < -1.0d || dP > 1.0d || Double.isNaN(dP)) {
            throw new IllegalArgumentException("Domain error: acos input out of [-1,1]");
        }
        return Math.acos(dP);
    }

    public final double c(Object left, Object right) {
        return p(left) + p(right);
    }

    public final double d(Object operand) {
        double dP = p(operand);
        if (dP < -1.0d || dP > 1.0d || Double.isNaN(dP)) {
            throw new IllegalArgumentException("Domain error: asin input out of [-1,1]");
        }
        return Math.asin(dP);
    }

    public final double e(Object operand) {
        return Math.atan(p(operand));
    }

    public final double f(Object operand) {
        return Math.cos(p(operand));
    }

    public final double g(Object left, Object right) {
        double dP = p(right);
        if (dP == 0.0d) {
            throw new IllegalArgumentException("Division by zero");
        }
        double dP2 = p(left) / dP;
        if (Double.isNaN(dP2) || Double.isInfinite(dP2)) {
            throw new IllegalArgumentException("Invalid division result");
        }
        return dP2;
    }

    public final double h(Object operand) {
        double dP = p(operand);
        if (dP <= 0.0d || Double.isNaN(dP)) {
            throw new IllegalArgumentException("Domain error: ln input must be > 0");
        }
        double dLog = Math.log(dP);
        if (Double.isNaN(dLog) || Double.isInfinite(dLog)) {
            throw new IllegalArgumentException("Invalid ln result");
        }
        return dLog;
    }

    public final double i(Object base, Object operand) {
        return Math.log(p(operand)) / Math.log(p(base));
    }

    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    /* JADX INFO: renamed from: isRadMode, reason: from getter */
    public boolean getIsRadMode() {
        return this.isRadMode;
    }

    public final double j(Object left, Object right) {
        return p(left) * p(right);
    }

    public final double k(Object left, Object right) {
        return Math.pow(p(left), p(right));
    }

    public final double l(Object operand) {
        return Math.sin(p(operand));
    }

    public final double m(Object operand) {
        double dP = p(operand);
        if (dP < 0.0d || Double.isNaN(dP)) {
            throw new IllegalArgumentException("Domain error: sqrt input must be >= 0");
        }
        double dSqrt = Math.sqrt(dP);
        if (Double.isNaN(dSqrt) || Double.isInfinite(dSqrt)) {
            throw new IllegalArgumentException("Invalid sqrt result");
        }
        return dSqrt;
    }

    public final double n(Object left, Object right) {
        return p(left) - p(right);
    }

    public final double o(Object operand) {
        return Math.tan(p(operand));
    }

    public final double p(Object value) {
        Double doubleOrNull;
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        if (!(value instanceof String) || (doubleOrNull = StringsKt.toDoubleOrNull((String) value)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    @NotNull
    public Object parse() {
        tokenize();
        shuntingyard();
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it = getOutputStack().iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                if (arrayList.size() == 1) {
                    return arrayList.get(0);
                }
                throw new IllegalArgumentException("Parse Error: Expected 1 result, got " + arrayList.size());
            }
            Object next = it.next();
            if (Intrinsics.areEqual(next, "+")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for addition");
                }
                arrayList.add(Double.valueOf(c(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "-")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for subtraction");
                }
                arrayList.add(Double.valueOf(n(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\times")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for multiplication");
                }
                arrayList.add(Double.valueOf(j(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\div")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for division");
                }
                arrayList.add(Double.valueOf(g(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\frac")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for fraction");
                }
                arrayList.add(Double.valueOf(g(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "^")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for power");
                }
                arrayList.add(Double.valueOf(k(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\sin")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for sine");
                }
                Object objRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                arrayList.add(Double.valueOf(getIsRadMode() ? l(objRemove) : l(Double.valueOf(j(objRemove, Double.valueOf(0.017453292519943295d))))));
            } else if (Intrinsics.areEqual(next, "\\cos")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for cosine");
                }
                Object objRemove2 = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                arrayList.add(Double.valueOf(getIsRadMode() ? f(objRemove2) : f(Double.valueOf(j(objRemove2, Double.valueOf(0.017453292519943295d))))));
            } else if (Intrinsics.areEqual(next, "\\tan")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for tangent");
                }
                Object objRemove3 = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                arrayList.add(Double.valueOf(getIsRadMode() ? o(objRemove3) : o(Double.valueOf(j(objRemove3, Double.valueOf(0.017453292519943295d))))));
            } else if (Intrinsics.areEqual(next, "\\arcsin")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for arcsine");
                }
                Object objRemove4 = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                arrayList.add(Double.valueOf(getIsRadMode() ? d(objRemove4) : j(Double.valueOf(d(objRemove4)), Double.valueOf(57.29577951308232d))));
            } else if (Intrinsics.areEqual(next, "\\arccos")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for arccosine");
                }
                Object objRemove5 = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                arrayList.add(Double.valueOf(getIsRadMode() ? b(objRemove5) : j(Double.valueOf(b(objRemove5)), Double.valueOf(57.29577951308232d))));
            } else if (Intrinsics.areEqual(next, "\\arctan")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for arctangent");
                }
                Object objRemove6 = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                arrayList.add(Double.valueOf(getIsRadMode() ? e(objRemove6) : j(Double.valueOf(e(objRemove6)), Double.valueOf(57.29577951308232d))));
            } else if (Intrinsics.areEqual(next, "\\ln")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for natural logarithm");
                }
                arrayList.add(Double.valueOf(h(arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\log")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for logarithm");
                }
                arrayList.add(Double.valueOf(i(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\lg")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for base-10 logarithm");
                }
                arrayList.add(Double.valueOf(i(Double.valueOf(10.0d), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\sqrt")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for square root");
                }
                arrayList.add(Double.valueOf(m(arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "\\nrt")) {
                if (arrayList.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for nth root");
                }
                arrayList.add(Double.valueOf(k(arrayList.remove(CollectionsKt.getLastIndex(arrayList)), Double.valueOf(g(Double.valueOf(1.0d), arrayList.remove(CollectionsKt.getLastIndex(arrayList)))))));
            } else if (Intrinsics.areEqual(next, "\\abs")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for absolute value");
                }
                arrayList.add(Double.valueOf(a(arrayList.remove(CollectionsKt.getLastIndex(arrayList)))));
            } else if (Intrinsics.areEqual(next, "!")) {
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Insufficient operands for factorial");
                }
                Object objRemove7 = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                try {
                    double dP = p(objRemove7);
                    if (dP >= 0.0d && dP < 20.0d) {
                        int i2 = (int) dP;
                        if (dP != i2) {
                            break;
                        }
                        if (1 <= i2) {
                            int i3 = 1;
                            while (true) {
                                i *= i3;
                                if (i3 == i2) {
                                    break;
                                }
                                i3++;
                            }
                        }
                        arrayList.add(Double.valueOf(i));
                    } else {
                        break;
                    }
                } catch (Exception unused) {
                    throw new IllegalArgumentException("Invalid operand for factorial: " + objRemove7);
                }
            } else if (next instanceof String) {
                arrayList.add(next);
            } else if (next instanceof Number) {
                arrayList.add(next);
            } else {
                arrayList.add(next);
            }
        }
        throw new IllegalArgumentException("Unable to do factorial");
    }

    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    public void shuntingyard() {
        Object obj;
        int size = getStream().size();
        for (int i = 0; i < size; i++) {
            Object obj2 = getStream().get(i);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj2;
            Object obj3 = list.get(1);
            if (Intrinsics.areEqual(obj3, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                Object obj4 = list.get(0);
                if (obj4 != null) {
                    getOutputStack().add(obj4);
                }
            } else if (Intrinsics.areEqual(obj3, "f")) {
                getOperStack().add(obj2);
            } else if (Intrinsics.areEqual(obj3, "l")) {
                if (Intrinsics.areEqual(list.get(0), "\\left|")) {
                    getOperStack().add(CollectionsKt.listOf(new String[]{"\\abs", "f"}));
                }
                getOperStack().add(obj2);
            } else if (Intrinsics.areEqual(obj3, CampaignEx.JSON_KEY_AD_R)) {
                while (!getOperStack().isEmpty()) {
                    Object objLast = CollectionsKt.last(getOperStack());
                    Intrinsics.checkNotNull(objLast, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list2 = (List) objLast;
                    if (Intrinsics.areEqual(list2.get(1), "l")) {
                        getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
                        break;
                    }
                    Object obj5 = list2.get(0);
                    if (obj5 != null) {
                        getOutputStack().add(obj5);
                    }
                    getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
                }
            } else if (!Intrinsics.areEqual(obj3, "u")) {
                while (!getOperStack().isEmpty()) {
                    Object objLast2 = CollectionsKt.last(getOperStack());
                    Intrinsics.checkNotNull(objLast2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list3 = (List) objLast2;
                    if (!Intrinsics.areEqual(list3.get(1), "f")) {
                        if (!(list3.get(1) instanceof List)) {
                            break;
                        }
                        Object obj6 = list3.get(1);
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.collections.List<*>");
                        List list4 = (List) obj6;
                        Object obj7 = list.get(1);
                        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.collections.List<*>");
                        List list5 = (List) obj7;
                        Object obj8 = list4.get(1);
                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) obj8).intValue();
                        Object obj9 = list5.get(1);
                        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Int");
                        if (iIntValue > ((Integer) obj9).intValue()) {
                            Object obj10 = list3.get(0);
                            if (obj10 != null) {
                                getOutputStack().add(obj10);
                            }
                            getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
                        } else {
                            Object obj11 = list4.get(1);
                            Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue2 = ((Integer) obj11).intValue();
                            Object obj12 = list5.get(1);
                            Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Int");
                            if (iIntValue2 != ((Integer) obj12).intValue() || !Intrinsics.areEqual(list4.get(2), "l")) {
                                break;
                            }
                            Object obj13 = list3.get(0);
                            if (obj13 != null) {
                                getOutputStack().add(obj13);
                            }
                            getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
                        }
                    } else {
                        Object obj14 = list3.get(0);
                        if (obj14 != null) {
                            getOutputStack().add(obj14);
                        }
                        getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
                    }
                }
                getOperStack().add(obj2);
            } else if ((list.get(0) instanceof Number) && (obj = list.get(0)) != null) {
                getOutputStack().add(obj);
            }
        }
        while (!getOperStack().isEmpty()) {
            Object objLast3 = CollectionsKt.last(getOperStack());
            Intrinsics.checkNotNull(objLast3, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Object obj15 = ((List) objLast3).get(0);
            if (obj15 != null) {
                getOutputStack().add(obj15);
            }
            getOperStack().remove(CollectionsKt.getLastIndex(getOperStack()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:200:0x0626  */
    /* JADX WARN: Code duplicated, block: B:229:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:231:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:255:0x0751  */
    /* JADX WARN: Code duplicated, block: B:257:0x075d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0779  */
    /* JADX WARN: Code duplicated, block: B:282:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:287:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:304:0x084b  */
    /* JADX WARN: Code duplicated, block: B:306:0x0854  */
    /* JADX WARN: Code duplicated, block: B:308:0x0868  */
    /* JADX WARN: Code duplicated, block: B:310:0x0882  */
    /* JADX WARN: Code duplicated, block: B:316:0x0893  */
    /* JADX WARN: Code duplicated, block: B:317:0x0896  */
    /* JADX WARN: Code duplicated, block: B:388:0x088a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // com.mathsolvenow.panda.ui.calculator.backend.Parser
    public void tokenize() {
        String str;
        String str2;
        Object obj;
        Object obj2;
        Iterator it;
        Iterator it2;
        if (new Regex("(?:\\D|^)\\\\degree").containsMatchIn(getInputString())) {
            throw new IllegalArgumentException("Unable to parse: a number must precede the \\degree symbol.");
        }
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (true) {
            str = "-";
            int i = 1;
            if (length >= getInputString().length()) {
                break;
            }
            String strSubstring = getInputString().substring(length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (Character.isDigit(strSubstring.charAt(0))) {
                while (i < strSubstring.length() && (Character.isDigit(strSubstring.charAt(i)) || strSubstring.charAt(i) == '.')) {
                    i++;
                }
                if (i < strSubstring.length() && (strSubstring.charAt(i) == 'e' || strSubstring.charAt(i) == 'E')) {
                    int i2 = i + 1;
                    i = (i2 >= strSubstring.length() || !(strSubstring.charAt(i2) == '+' || strSubstring.charAt(i2) == '-')) ? i2 : i + 2;
                    while (i < strSubstring.length() && Character.isDigit(strSubstring.charAt(i))) {
                        i++;
                    }
                }
                String strSubstring2 = strSubstring.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                Double doubleOrNull = StringsKt.toDoubleOrNull(strSubstring2);
                arrayList.add(CollectionsKt.listOf(new Object[]{Double.valueOf(doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                length += i;
            } else {
                if (StringsKt.startsWith$default(strSubstring, "\\pi", false, 2, (Object) null)) {
                    arrayList.add(CollectionsKt.listOf(new Object[]{Double.valueOf(3.141592653589793d), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                } else if (!StringsKt.startsWith$default(strSubstring, "e", false, 2, (Object) null) || (strSubstring.length() != 1 && Character.isLetterOrDigit(strSubstring.charAt(1)))) {
                    if (StringsKt.startsWith$default(strSubstring, " e", false, 2, (Object) null)) {
                        arrayList.add(CollectionsKt.listOf(new Object[]{Double.valueOf(2.718281828459045d), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                    } else if (strSubstring.charAt(0) == 'x' || strSubstring.charAt(0) == 'y') {
                        arrayList.add(CollectionsKt.listOf(new String[]{String.valueOf(strSubstring.charAt(0)), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                        length++;
                    } else {
                        if (StringsKt.startsWith$default(strSubstring, "\\degree", false, 2, (Object) null)) {
                            arrayList.add(CollectionsKt.listOf(new Object[]{Double.valueOf(0.017453292519943295d), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                        } else {
                            if (StringsKt.startsWith$default(strSubstring, "\\sqrt[", false, 2, (Object) null)) {
                                arrayList.add(CollectionsKt.listOf(new String[]{"\\nrt", "f"}));
                            } else if (StringsKt.startsWith$default(strSubstring, "\\sqrt", false, 2, (Object) null)) {
                                arrayList.add(CollectionsKt.listOf(new String[]{"\\sqrt", "f"}));
                            } else {
                                if (StringsKt.startsWith$default(strSubstring, "\\sin", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\sin", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\cos", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\cos", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\tan", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\tan", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\arcsin", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\arcsin", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\arccos", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\arccos", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\arctan", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\arctan", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\ln", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\ln", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\lg", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\lg", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\frac", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\frac", "f"}));
                                } else if (StringsKt.startsWith$default(strSubstring, "\\log", false, 2, (Object) null)) {
                                    arrayList.add(CollectionsKt.listOf(new String[]{"\\log", "f"}));
                                } else {
                                    if (StringsKt.startsWith$default(strSubstring, "\\left(", false, 2, (Object) null)) {
                                        arrayList.add(CollectionsKt.listOf(new String[]{"\\left(", "l"}));
                                    } else if (StringsKt.startsWith$default(strSubstring, "\\left|", false, 2, (Object) null)) {
                                        arrayList.add(CollectionsKt.listOf(new String[]{"\\left|", "l"}));
                                    } else if (StringsKt.startsWith$default(strSubstring, "\\left[", false, 2, (Object) null)) {
                                        arrayList.add(CollectionsKt.listOf(new String[]{"\\left[", "l"}));
                                    } else {
                                        if (StringsKt.startsWith$default(strSubstring, "{", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"{", "l"}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "[", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"[", "l"}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "\\right)", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"\\right)", CampaignEx.JSON_KEY_AD_R}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "\\right|", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"\\right|", CampaignEx.JSON_KEY_AD_R}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "\\right]", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"\\right]", CampaignEx.JSON_KEY_AD_R}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "}", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"}", CampaignEx.JSON_KEY_AD_R}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "]", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"]", CampaignEx.JSON_KEY_AD_R}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "+", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new Object[]{"+", CollectionsKt.listOf(new Object[]{"o", 2, "l"})}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "-", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new Object[]{"-", CollectionsKt.listOf(new Object[]{"o", 2, "l"})}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "\\times", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new Object[]{"\\times", CollectionsKt.listOf(new Object[]{"o", 3, "l"})}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "\\div", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new Object[]{"\\div", CollectionsKt.listOf(new Object[]{"o", 3, "l"})}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "^", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new Object[]{"^", CollectionsKt.listOf(new Object[]{"o", 4, CampaignEx.JSON_KEY_AD_R})}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "!", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new Object[]{"!", CollectionsKt.listOf(new Object[]{"o", 5, "l"})}));
                                        } else if (StringsKt.startsWith$default(strSubstring, "\\%", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new Object[]{"\\%", CollectionsKt.listOf(new Object[]{"o", 5, "l"})}));
                                        } else if (Regex.find$default(new Regex("^_(\\d+)"), strSubstring, 0, 2, (Object) null) != null) {
                                            MatchResult matchResultFind$default = Regex.find$default(new Regex("^_(\\d+)"), strSubstring, 0, 2, (Object) null);
                                            Intrinsics.checkNotNull(matchResultFind$default);
                                            arrayList.add(CollectionsKt.listOf(new Object[]{Double.valueOf(Double.parseDouble((String) matchResultFind$default.getGroupValues().get(1))), "u"}));
                                            length += matchResultFind$default.getValue().length();
                                        } else if (StringsKt.startsWith$default(strSubstring, "_", false, 2, (Object) null)) {
                                            arrayList.add(CollectionsKt.listOf(new String[]{"_", "u"}));
                                        } else {
                                            CharsKt.isWhitespace(strSubstring.charAt(0));
                                        }
                                        length++;
                                    }
                                    length += 6;
                                }
                                length += 4;
                            }
                            length += 5;
                        }
                        length += 7;
                    }
                    length += 2;
                } else {
                    arrayList.add(CollectionsKt.listOf(new Object[]{Double.valueOf(2.718281828459045d), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                    length++;
                }
                length += 3;
            }
        }
        setStream(CollectionsKt.toMutableList(arrayList));
        if (!getStream().isEmpty() && (getStream().get(0) instanceof List)) {
            Object obj3 = getStream().get(0);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<*>");
            if (Intrinsics.areEqual(((List) obj3).get(0), "-") && getStream().size() > 1) {
                List listListOf = CollectionsKt.listOf(new String[]{DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "l"});
                Object obj4 = getStream().get(1);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.List<*>");
                if (CollectionsKt.contains(listListOf, ((List) obj4).get(1))) {
                    getStream().add(0, CollectionsKt.listOf(new Object[]{Double.valueOf(0.0d), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                }
            }
        }
        if (!getStream().isEmpty() && (getStream().get(0) instanceof List)) {
            Object obj5 = getStream().get(0);
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.collections.List<*>");
            if (Intrinsics.areEqual(((List) obj5).get(0), "!")) {
                throw new IllegalArgumentException("Unable to parse");
            }
        }
        int i3 = 0;
        while (i3 < getStream().size() - 1) {
            Object obj6 = getStream().get(i3);
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj6;
            int i4 = i3 + 1;
            Object obj7 = getStream().get(i4);
            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list2 = (List) obj7;
            if (i3 <= 0 || i3 >= getStream().size() - 1) {
                str2 = str;
                if (i3 >= getStream().size() - 1 && Intrinsics.areEqual(list.get(1), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                    Object obj8 = list2.get(1);
                    if (Intrinsics.areEqual(obj8, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B) || Intrinsics.areEqual(obj8, "f") || Intrinsics.areEqual(obj8, "l")) {
                        List<Object> stream = getStream();
                        if (!(stream instanceof Collection) || !stream.isEmpty()) {
                            Iterator it3 = stream.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object next = it3.next();
                                    if (next instanceof List) {
                                        List list3 = (List) next;
                                        it2 = it3;
                                        if (list3.get(1) instanceof List) {
                                            Object obj9 = list3.get(1);
                                            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                            if (Intrinsics.areEqual(((List) obj9).get(0), "o")) {
                                                if (i3 >= getStream().size() - 1) {
                                                    if (i3 < getStream().size() - 1) {
                                                        if (i3 <= 0) {
                                                        }
                                                        if (i3 > 0) {
                                                            if (list.get(1) instanceof List) {
                                                                obj = list.get(1);
                                                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                                                    Object obj10 = getStream().get(i3 - 1);
                                                                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                    obj2 = ((List) obj10).get(1);
                                                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                                                    }
                                                                    throw new IllegalArgumentException("Unable to parse");
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (i3 <= 0) {
                                                        }
                                                        if (i3 > 0) {
                                                            if (list.get(1) instanceof List) {
                                                                obj = list.get(1);
                                                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                                                    Object obj11 = getStream().get(i3 - 1);
                                                                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                    obj2 = ((List) obj11).get(1);
                                                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                                                    }
                                                                    throw new IllegalArgumentException("Unable to parse");
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (i3 < getStream().size() - 1) {
                                                    if (i3 <= 0) {
                                                    }
                                                    if (i3 > 0) {
                                                        if (list.get(1) instanceof List) {
                                                            obj = list.get(1);
                                                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                            if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                                                Object obj12 = getStream().get(i3 - 1);
                                                                Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                obj2 = ((List) obj12).get(1);
                                                                if (!Intrinsics.areEqual(obj2, "l")) {
                                                                }
                                                                throw new IllegalArgumentException("Unable to parse");
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (i3 <= 0) {
                                                    }
                                                    if (i3 > 0) {
                                                        if (list.get(1) instanceof List) {
                                                            obj = list.get(1);
                                                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                            if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                                                Object obj13 = getStream().get(i3 - 1);
                                                                Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                obj2 = ((List) obj13).get(1);
                                                                if (!Intrinsics.areEqual(obj2, "l")) {
                                                                }
                                                                throw new IllegalArgumentException("Unable to parse");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        it2 = it3;
                                    }
                                    it3 = it2;
                                }
                            }
                        }
                        getStream().add(i4, CollectionsKt.listOf(new Object[]{"\\times", CollectionsKt.listOf(new Object[]{"o", 3, "l"})}));
                    } else if (i3 >= getStream().size() - 1) {
                        if (i3 < getStream().size() - 1) {
                            if (i3 <= 0) {
                            }
                            if (i3 > 0) {
                                if (list.get(1) instanceof List) {
                                    obj = list.get(1);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                        Object obj14 = getStream().get(i3 - 1);
                                        Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                        obj2 = ((List) obj14).get(1);
                                        if (!Intrinsics.areEqual(obj2, "l")) {
                                        }
                                        throw new IllegalArgumentException("Unable to parse");
                                    }
                                }
                            }
                        } else {
                            if (i3 <= 0) {
                            }
                            if (i3 > 0) {
                                if (list.get(1) instanceof List) {
                                    obj = list.get(1);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                        Object obj15 = getStream().get(i3 - 1);
                                        Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                        obj2 = ((List) obj15).get(1);
                                        if (!Intrinsics.areEqual(obj2, "l")) {
                                        }
                                        throw new IllegalArgumentException("Unable to parse");
                                    }
                                }
                            }
                        }
                    } else if (i3 < getStream().size() - 1) {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj16 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj16).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    } else {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj17 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj17).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    }
                } else if (i3 >= getStream().size() - 1 && Intrinsics.areEqual(list.get(1), CampaignEx.JSON_KEY_AD_R)) {
                    Object obj18 = list2.get(1);
                    if (Intrinsics.areEqual(obj18, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B) || Intrinsics.areEqual(obj18, "f")) {
                        List<Object> stream2 = getStream();
                        if (!(stream2 instanceof Collection) || !stream2.isEmpty()) {
                            Iterator it4 = stream2.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    Object next2 = it4.next();
                                    if (next2 instanceof List) {
                                        List list4 = (List) next2;
                                        it = it4;
                                        if (list4.get(1) instanceof List) {
                                            Object obj19 = list4.get(1);
                                            Intrinsics.checkNotNull(obj19, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                            if (Intrinsics.areEqual(((List) obj19).get(0), "o")) {
                                                if (i3 < getStream().size() - 1) {
                                                    if (i3 <= 0) {
                                                    }
                                                    if (i3 > 0) {
                                                        if (list.get(1) instanceof List) {
                                                            obj = list.get(1);
                                                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                            if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                                                Object obj110 = getStream().get(i3 - 1);
                                                                Intrinsics.checkNotNull(obj110, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                obj2 = ((List) obj110).get(1);
                                                                if (!Intrinsics.areEqual(obj2, "l")) {
                                                                }
                                                                throw new IllegalArgumentException("Unable to parse");
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (i3 <= 0) {
                                                    }
                                                    if (i3 > 0) {
                                                        if (list.get(1) instanceof List) {
                                                            obj = list.get(1);
                                                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                            if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                                                Object obj111 = getStream().get(i3 - 1);
                                                                Intrinsics.checkNotNull(obj111, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                                obj2 = ((List) obj111).get(1);
                                                                if (!Intrinsics.areEqual(obj2, "l")) {
                                                                }
                                                                throw new IllegalArgumentException("Unable to parse");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        it = it4;
                                    }
                                    it4 = it;
                                }
                            }
                        }
                        getStream().add(i4, CollectionsKt.listOf(new Object[]{"\\times", CollectionsKt.listOf(new Object[]{"o", 3, "l"})}));
                    } else if (i3 < getStream().size() - 1) {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj112 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj112, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj112).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    } else {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj113 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj113, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj113).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    }
                } else if (i3 < getStream().size() - 1 || !Intrinsics.areEqual(list.get(0), "!")) {
                    if (i3 <= 0 && (Intrinsics.areEqual(list.get(1), CampaignEx.JSON_KEY_AD_R) || (list.get(1) instanceof List))) {
                        Object obj20 = getStream().get(i3 - 1);
                        Intrinsics.checkNotNull(obj20, "null cannot be cast to non-null type kotlin.collections.List<*>");
                        List list5 = (List) obj20;
                        if (list5.get(1) instanceof List) {
                            Object obj21 = list5.get(1);
                            Intrinsics.checkNotNull(obj21, "null cannot be cast to non-null type kotlin.collections.List<*>");
                            if (!Intrinsics.areEqual(((List) obj21).get(1), 5)) {
                                throw new IllegalArgumentException("Unable to parse");
                            }
                        }
                        Object obj22 = list5.get(1);
                        if (Intrinsics.areEqual(obj22, "l") || Intrinsics.areEqual(obj22, "f")) {
                            throw new IllegalArgumentException("Unable to parse");
                        }
                    }
                    if (i3 > 0) {
                        if (list.get(1) instanceof List) {
                            obj = list.get(1);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                            if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                Object obj114 = getStream().get(i3 - 1);
                                Intrinsics.checkNotNull(obj114, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                obj2 = ((List) obj114).get(1);
                                if (!Intrinsics.areEqual(obj2, "l") || Intrinsics.areEqual(obj2, "f")) {
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    }
                } else {
                    Object obj23 = list2.get(1);
                    if (Intrinsics.areEqual(obj23, "l") || Intrinsics.areEqual(obj23, "f")) {
                        List<Object> stream3 = getStream();
                        if (!(stream3 instanceof Collection) || !stream3.isEmpty()) {
                            Iterator<T> it5 = stream3.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    Object next3 = it5.next();
                                    if (next3 instanceof List) {
                                        List list6 = (List) next3;
                                        if (list6.get(1) instanceof List) {
                                            Object obj24 = list6.get(1);
                                            Intrinsics.checkNotNull(obj24, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                            if (Intrinsics.areEqual(((List) obj24).get(0), "o")) {
                                                if (i3 <= 0) {
                                                }
                                                if (i3 > 0) {
                                                    if (list.get(1) instanceof List) {
                                                        obj = list.get(1);
                                                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                        if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                                            Object obj115 = getStream().get(i3 - 1);
                                                            Intrinsics.checkNotNull(obj115, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                            obj2 = ((List) obj115).get(1);
                                                            if (!Intrinsics.areEqual(obj2, "l")) {
                                                            }
                                                            throw new IllegalArgumentException("Unable to parse");
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                        getStream().add(i4, CollectionsKt.listOf(new Object[]{"\\times", CollectionsKt.listOf(new Object[]{"o", 3, "l"})}));
                    } else {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj116 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj116, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj116).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    }
                }
                i3 = i4;
                str = str2;
            } else {
                Object obj25 = getStream().get(i3 - 1);
                Intrinsics.checkNotNull(obj25, "null cannot be cast to non-null type kotlin.collections.List<*>");
                if (Intrinsics.areEqual(((List) obj25).get(1), "l") && Intrinsics.areEqual(list.get(0), str)) {
                    str2 = str;
                    if (CollectionsKt.contains(CollectionsKt.listOf(new String[]{DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "l"}), list2.get(1))) {
                        getStream().add(i3, CollectionsKt.listOf(new Object[]{Double.valueOf(0.0d), DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B}));
                    }
                } else {
                    str2 = str;
                }
                if (i3 >= getStream().size() - 1) {
                    if (i3 >= getStream().size() - 1) {
                        if (i3 < getStream().size() - 1) {
                            if (i3 <= 0) {
                            }
                            if (i3 > 0) {
                                if (list.get(1) instanceof List) {
                                    obj = list.get(1);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                        Object obj117 = getStream().get(i3 - 1);
                                        Intrinsics.checkNotNull(obj117, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                        obj2 = ((List) obj117).get(1);
                                        if (!Intrinsics.areEqual(obj2, "l")) {
                                        }
                                        throw new IllegalArgumentException("Unable to parse");
                                    }
                                }
                            }
                        } else {
                            if (i3 <= 0) {
                            }
                            if (i3 > 0) {
                                if (list.get(1) instanceof List) {
                                    obj = list.get(1);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                        Object obj118 = getStream().get(i3 - 1);
                                        Intrinsics.checkNotNull(obj118, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                        obj2 = ((List) obj118).get(1);
                                        if (!Intrinsics.areEqual(obj2, "l")) {
                                        }
                                        throw new IllegalArgumentException("Unable to parse");
                                    }
                                }
                            }
                        }
                    } else if (i3 < getStream().size() - 1) {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj119 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj119, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj119).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    } else {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj1110 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj1110, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj1110).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    }
                } else if (i3 >= getStream().size() - 1) {
                    if (i3 < getStream().size() - 1) {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj1111 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj1111, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj1111).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    } else {
                        if (i3 <= 0) {
                        }
                        if (i3 > 0) {
                            if (list.get(1) instanceof List) {
                                obj = list.get(1);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                    Object obj1112 = getStream().get(i3 - 1);
                                    Intrinsics.checkNotNull(obj1112, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    obj2 = ((List) obj1112).get(1);
                                    if (!Intrinsics.areEqual(obj2, "l")) {
                                    }
                                    throw new IllegalArgumentException("Unable to parse");
                                }
                            }
                        }
                    }
                } else if (i3 < getStream().size() - 1) {
                    if (i3 <= 0) {
                    }
                    if (i3 > 0) {
                        if (list.get(1) instanceof List) {
                            obj = list.get(1);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                            if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                Object obj1113 = getStream().get(i3 - 1);
                                Intrinsics.checkNotNull(obj1113, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                obj2 = ((List) obj1113).get(1);
                                if (!Intrinsics.areEqual(obj2, "l")) {
                                }
                                throw new IllegalArgumentException("Unable to parse");
                            }
                        }
                    }
                } else {
                    if (i3 <= 0) {
                    }
                    if (i3 > 0) {
                        if (list.get(1) instanceof List) {
                            obj = list.get(1);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                            if (Intrinsics.areEqual(((List) obj).get(0), "o")) {
                                Object obj1114 = getStream().get(i3 - 1);
                                Intrinsics.checkNotNull(obj1114, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                obj2 = ((List) obj1114).get(1);
                                if (!Intrinsics.areEqual(obj2, "l")) {
                                }
                                throw new IllegalArgumentException("Unable to parse");
                            }
                        }
                    }
                }
                i3 = i4;
                str = str2;
            }
            i3 = i4;
            str = str2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaTexParser(@NotNull String str, boolean z) {
        super(str, z);
        Intrinsics.checkNotNullParameter(str, "inputString");
        this.isRadMode = z;
    }
}
