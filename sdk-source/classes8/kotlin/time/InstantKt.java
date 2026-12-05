package kotlin.time;

import java.io.IOException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0010\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\t*\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0011\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017\"\u001f\u0010\u001f\u001a\u00020\u000b*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 \"\u001f\u0010#\u001a\u00020\u000b*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010 ¨\u0006%"}, d2 = {"", "isoString", "Lkotlin/time/Instant;", "j", "(Ljava/lang/CharSequence;)Lkotlin/time/Instant;", "instant", "", "g", "(Lkotlin/time/Instant;)Ljava/lang/String;", "", "year", "", "isLeapYear", "(I)Z", "i", "(IZ)I", "maxLength", "t", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "NANOS_PER_SECOND", "I", "", "a", "[I", "POWERS_OF_TEN", "b", "asciiDigitPositionsInIsoStringAfterYear", "c", "colonsInIsoOffsetString", "d", "asciiDigitsInIsoOffsetString", "isDistantPast", "(Lkotlin/time/Instant;)Z", "isDistantPast$annotations", "(Lkotlin/time/Instant;)V", "isDistantFuture", "isDistantFuture$annotations", "kotlin-stdlib"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/InstantKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,799:1\n1#2:800\n*E\n"})
public final class InstantKt {
    public static final int NANOS_PER_SECOND = 1000000000;

    @NotNull
    public static final int[] a = {1, 10, 100, 1000, 10000, 100000, DurationKt.NANOS_IN_MILLIS, 10000000, 100000000, 1000000000};

    @NotNull
    public static final int[] b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    @NotNull
    public static final int[] c = {3, 6};

    @NotNull
    public static final int[] d = {1, 2, 4, 5, 7, 8};

    @ExperimentalTime
    public static final String g(Instant instant) throws IOException {
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        UnboundLocalDateTime unboundLocalDateTimeFromInstant = UnboundLocalDateTime.INSTANCE.fromInstant(instant);
        int iG = unboundLocalDateTimeFromInstant.getYear();
        int i = 0;
        if (Math.abs(iG) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (iG >= 0) {
                sb2.append(iG + 10000);
                Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb2.append(iG - 10000);
                Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb.append((CharSequence) sb2);
        } else {
            if (iG >= 10000) {
                sb.append('+');
            }
            sb.append(iG);
        }
        sb.append('-');
        h(sb, sb, unboundLocalDateTimeFromInstant.getMonth());
        sb.append('-');
        h(sb, sb, unboundLocalDateTimeFromInstant.getDay());
        sb.append('T');
        h(sb, sb, unboundLocalDateTimeFromInstant.getHour());
        sb.append(AbstractJsonLexerKt.COLON);
        h(sb, sb, unboundLocalDateTimeFromInstant.getMinute());
        sb.append(AbstractJsonLexerKt.COLON);
        h(sb, sb, unboundLocalDateTimeFromInstant.getSecond());
        if (unboundLocalDateTimeFromInstant.getNanosecond() != 0) {
            sb.append('.');
            while (true) {
                int iE = unboundLocalDateTimeFromInstant.getNanosecond();
                iArr = a;
                int i2 = i + 1;
                if (iE % iArr[i2] != 0) {
                    break;
                }
                i = i2;
            }
            int i3 = i - (i % 3);
            String strValueOf = String.valueOf((unboundLocalDateTimeFromInstant.getNanosecond() / iArr[i3]) + iArr[9 - i3]);
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
        }
        sb.append('Z');
        return sb.toString();
    }

    public static final void h(Appendable appendable, StringBuilder sb, int i) throws IOException {
        if (i < 10) {
            appendable.append('0');
        }
        sb.append(i);
    }

    public static final int i(int i, boolean z) {
        if (i != 2) {
            return (i == 4 || i == 6 || i == 9 || i == 11) ? 30 : 31;
        }
        return z ? 29 : 28;
    }

    public static final boolean isLeapYear(int i) {
        return (i & 3) == 0 && (i % 100 != 0 || i % 400 == 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @ExperimentalTime
    public static final Instant j(CharSequence charSequence) throws KotlinNothingValueException {
        int i;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("An empty string is not a valid Instant");
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i = 1;
        } else {
            i = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i5 = i;
        while (i5 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i5)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i5) - '0');
            i5++;
        }
        int i6 = i5 - i;
        if (i6 > 10) {
            r(charSequence, "Expected at most 10 digits for the year number, got " + i6 + " digits");
            throw new KotlinNothingValueException();
        }
        if (i6 == 10 && Intrinsics.compare(charSequence.charAt(i), 50) >= 0) {
            r(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
            throw new KotlinNothingValueException();
        }
        if (i6 < 4) {
            r(charSequence, "The year number must be padded to 4 digits, got " + i6 + " digits");
            throw new KotlinNothingValueException();
        }
        if (cCharAt3 == '+' && i6 == 4) {
            r(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            throw new KotlinNothingValueException();
        }
        if (cCharAt3 == ' ' && i6 != 4) {
            r(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            throw new KotlinNothingValueException();
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i7 = i5 + 16;
        if (charSequence.length() < i7) {
            r(charSequence, "The input string is too short");
            throw new KotlinNothingValueException();
        }
        k(charSequence, "'-'", i5, new Function1() { // from class: kotlin.time.b
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.l(((Character) obj).charValue()));
            }
        });
        k(charSequence, "'-'", i5 + 3, new Function1() { // from class: kotlin.time.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.m(((Character) obj).charValue()));
            }
        });
        k(charSequence, "'T' or 't'", i5 + 6, new Function1() { // from class: kotlin.time.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.n(((Character) obj).charValue()));
            }
        });
        k(charSequence, "':'", i5 + 9, new Function1() { // from class: kotlin.time.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.o(((Character) obj).charValue()));
            }
        });
        k(charSequence, "':'", i5 + 12, new Function1() { // from class: kotlin.time.f
            public final Object invoke(Object obj) {
                return Boolean.valueOf(InstantKt.p(((Character) obj).charValue()));
            }
        });
        for (int i8 : b) {
            k(charSequence, "an ASCII digit", i8 + i5, new Function1() { // from class: kotlin.time.g
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(InstantKt.q(((Character) obj).charValue()));
                }
            });
        }
        int iS = s(charSequence, i5 + 1);
        int iS2 = s(charSequence, i5 + 4);
        int iS3 = s(charSequence, i5 + 7);
        int iS4 = s(charSequence, i5 + 10);
        int iS5 = s(charSequence, i5 + 13);
        int i9 = i5 + 15;
        if (charSequence.charAt(i9) == '.') {
            i9 = i7;
            int iCharAt2 = 0;
            while (i9 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i9)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i9) - '0');
                i9++;
            }
            int i10 = i9 - i7;
            if (1 > i10 || i10 >= 10) {
                r(charSequence, "1..9 digits are supported for the fraction of the second, got " + i10 + " digits");
                throw new KotlinNothingValueException();
            }
            i2 = iCharAt2 * a[9 - i10];
        } else {
            i2 = 0;
        }
        if (i9 >= charSequence.length()) {
            r(charSequence, "The UTC offset at the end of the string is missing");
            throw new KotlinNothingValueException();
        }
        char cCharAt4 = charSequence.charAt(i9);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i9;
            if (length > 9) {
                r(charSequence, "The UTC offset string \"" + t(charSequence.subSequence(i9, charSequence.length()).toString(), 16) + "\" is too long");
                throw new KotlinNothingValueException();
            }
            if (length % 3 != 0) {
                r(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i9, charSequence.length()).toString() + '\"');
                throw new KotlinNothingValueException();
            }
            int[] iArr = c;
            int length2 = iArr.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i9 + iArr[i11];
                if (i12 >= charSequence.length()) {
                    break;
                }
                int i13 = length2;
                if (charSequence.charAt(i12) != ':') {
                    r(charSequence, "Expected ':' at index " + i12 + ", got '" + charSequence.charAt(i12) + '\'');
                    throw new KotlinNothingValueException();
                }
                i11++;
                length2 = i13;
            }
            int[] iArr2 = d;
            int length3 = iArr2.length;
            int i14 = 0;
            while (i14 < length3) {
                int i15 = iArr2[i14] + i9;
                if (i15 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i15);
                int[] iArr3 = iArr2;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    r(charSequence, "Expected an ASCII digit at index " + i15 + ", got '" + charSequence.charAt(i15) + '\'');
                    throw new KotlinNothingValueException();
                }
                i14++;
                iArr2 = iArr3;
            }
            int iS6 = s(charSequence, i9 + 1);
            int iS7 = length > 3 ? s(charSequence, i9 + 4) : 0;
            int iS8 = length > 6 ? s(charSequence, i9 + 7) : 0;
            if (iS7 > 59) {
                r(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iS7);
                throw new KotlinNothingValueException();
            }
            if (iS8 > 59) {
                r(charSequence, "Expected offset-second-of-minute in 0..59, got " + iS8);
                throw new KotlinNothingValueException();
            }
            if (iS6 > 17 && (iS6 != 18 || iS7 != 0 || iS8 != 0)) {
                r(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i9, charSequence.length()).toString());
                throw new KotlinNothingValueException();
            }
            i3 = (cCharAt4 == '-' ? -1 : 1) * ((iS6 * 3600) + (iS7 * 60) + iS8);
            i4 = 1;
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                r(charSequence, "Expected the UTC offset at position " + i9 + ", got '" + cCharAt4 + '\'');
                throw new KotlinNothingValueException();
            }
            int i16 = i9 + 1;
            if (charSequence.length() != i16) {
                r(charSequence, "Extra text after the instant at position " + i16);
                throw new KotlinNothingValueException();
            }
            i4 = 1;
            i3 = 0;
        }
        if (i4 > iS || iS >= 13) {
            r(charSequence, "Expected a month number in 1..12, got " + iS);
            throw new KotlinNothingValueException();
        }
        if (i4 > iS2 || iS2 > i(iS, isLeapYear(iCharAt))) {
            r(charSequence, "Expected a valid day-of-month for month " + iS + " of year " + iCharAt + ", got " + iS2);
            throw new KotlinNothingValueException();
        }
        if (iS3 > 23) {
            r(charSequence, "Expected hour in 0..23, got " + iS3);
            throw new KotlinNothingValueException();
        }
        if (iS4 > 59) {
            r(charSequence, "Expected minute-of-hour in 0..59, got " + iS4);
            throw new KotlinNothingValueException();
        }
        if (iS5 <= 59) {
            return new UnboundLocalDateTime(iCharAt, iS, iS2, iS3, iS4, iS5, i2).h(i3);
        }
        r(charSequence, "Expected second-of-minute in 0..59, got " + iS5);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final void k(CharSequence charSequence, String str, int i, Function1<? super Character, Boolean> function1) throws KotlinNothingValueException {
        char cCharAt = charSequence.charAt(i);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return;
        }
        r(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i);
        throw new KotlinNothingValueException();
    }

    public static final boolean l(char c2) {
        return c2 == '-';
    }

    public static final boolean m(char c2) {
        return c2 == '-';
    }

    public static final boolean n(char c2) {
        return c2 == 'T' || c2 == 't';
    }

    public static final boolean o(char c2) {
        return c2 == ':';
    }

    public static final boolean p(char c2) {
        return c2 == ':';
    }

    public static final boolean q(char c2) {
        return '0' <= c2 && c2 < ':';
    }

    public static final Void r(CharSequence charSequence, String str) {
        throw new InstantFormatException(str + " when parsing an Instant from \"" + t(charSequence, 64) + '\"');
    }

    public static final int s(CharSequence charSequence, int i) {
        return ((charSequence.charAt(i) - '0') * 10) + (charSequence.charAt(i + 1) - '0');
    }

    public static final String t(CharSequence charSequence, int i) {
        if (charSequence.length() <= i) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i).toString() + "...";
    }

    @SinceKotlin(version = "2.1")
    @InlineOnly
    @ExperimentalTime
    public static /* synthetic */ void isDistantFuture$annotations(Instant instant) {
    }

    @SinceKotlin(version = "2.1")
    @InlineOnly
    @ExperimentalTime
    public static /* synthetic */ void isDistantPast$annotations(Instant instant) {
    }
}
