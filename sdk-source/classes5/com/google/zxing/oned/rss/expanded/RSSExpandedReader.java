package com.google.zxing.oned.rss.expanded;

import com.google.logging.type.LogSeverity;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.oned.OneDReader;
import com.google.zxing.oned.rss.AbstractRSSReader;
import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;
import com.google.zxing.oned.rss.RSSUtils;
import com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class RSSExpandedReader extends AbstractRSSReader {
    public static final int[] k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, 104, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, LogSeverity.INFO_VALUE, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    public final List<ExpandedPair> g = new ArrayList(11);
    public final List<ExpandedRow> h = new ArrayList();
    public final int[] i = new int[2];
    public boolean j;

    public static Result f(List<ExpandedPair> list) throws NotFoundException, FormatException {
        String information = AbstractExpandedDecoder.createDecoder(BitArrayBuilder.a(list)).parseInformation();
        ResultPoint[] resultPoints = list.get(0).a().getResultPoints();
        ResultPoint[] resultPoints2 = list.get(list.size() - 1).a().getResultPoints();
        Result result = new Result(information, null, new ResultPoint[]{resultPoints[0], resultPoints[1], resultPoints2[0], resultPoints2[1]}, BarcodeFormat.RSS_EXPANDED);
        result.putMetadata(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return result;
    }

    public static int j(BitArray bitArray, int i) {
        return bitArray.get(i) ? bitArray.getNextSet(bitArray.getNextUnset(i)) : bitArray.getNextUnset(bitArray.getNextSet(i));
    }

    public static boolean k(FinderPattern finderPattern, boolean z, boolean z2) {
        return (finderPattern.getValue() == 0 && z && z2) ? false : true;
    }

    public static boolean l(Iterable<ExpandedPair> iterable, Iterable<ExpandedRow> iterable2) {
        for (ExpandedRow expandedRow : iterable2) {
            for (ExpandedPair expandedPair : iterable) {
                Iterator<ExpandedPair> it = expandedRow.a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (expandedPair.equals(it.next())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[LOOP:1: B:10:0x0016->B:15:0x002f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public static boolean m(List<ExpandedPair> list, boolean z) {
        int i;
        for (int[] iArr : p) {
            int size = list.size();
            int length = iArr.length;
            if (z) {
                if (size == length) {
                    for (i = 0; i < list.size(); i++) {
                        if (list.get(i).a().getValue() != iArr[i]) {
                        }
                    }
                    return true;
                }
                continue;
            } else {
                if (size <= length) {
                    while (i < list.size()) {
                        if (list.get(i).a().getValue() != iArr[i]) {
                        }
                    }
                    return true;
                }
                continue;
            }
        }
        return false;
    }

    public static boolean n(List<ExpandedPair> list, int i) {
        if (list.isEmpty()) {
            return true;
        }
        for (int[] iArr : p) {
            if (list.size() + 1 <= iArr.length) {
                for (int size = list.size(); size < iArr.length; size++) {
                    if (iArr[size] == i) {
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            if (iArr[(size - i2) - 1] == list.get((list.size() - i2) - 1).a().getValue()) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void p(Collection<ExpandedPair> collection, Collection<ExpandedRow> collection2) {
        Iterator<ExpandedRow> it = collection2.iterator();
        while (it.hasNext()) {
            ExpandedRow next = it.next();
            if (next.a().size() != collection.size()) {
                Iterator<ExpandedPair> it2 = next.a().iterator();
                do {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    }
                } while (collection.contains(it2.next()));
            }
        }
    }

    public static void r(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    public final void b(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iSum = MathUtils.sum(getOddCounts());
        int iSum2 = MathUtils.sum(getEvenCounts());
        boolean z5 = true;
        if (iSum > 13) {
            z2 = true;
            z = false;
        } else if (iSum < 4) {
            z = true;
            z2 = false;
        } else {
            z = false;
            z2 = false;
        }
        if (iSum2 > 13) {
            z4 = true;
            z3 = false;
        } else if (iSum2 < 4) {
            z3 = true;
            z4 = false;
        } else {
            z3 = false;
            z4 = false;
        }
        int i2 = (iSum + iSum2) - i;
        boolean z6 = (iSum & 1) == 1;
        boolean z7 = (iSum2 & 1) == 0;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (z6) {
                    if (z7) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z2 = true;
                } else {
                    if (!z7) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z4 = true;
                }
            } else if (z6) {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iSum < iSum2) {
                    z4 = true;
                } else {
                    z3 = true;
                    z2 = true;
                }
            } else if (z7) {
                throw NotFoundException.getNotFoundInstance();
            }
            z5 = z;
        } else if (z6) {
            if (z7) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            if (!z7) {
                throw NotFoundException.getNotFoundInstance();
            }
            z3 = true;
            z5 = z;
        }
        if (z5) {
            if (z2) {
                throw NotFoundException.getNotFoundInstance();
            }
            AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
        }
        if (z2) {
            AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
        }
        if (z3) {
            if (z4) {
                throw NotFoundException.getNotFoundInstance();
            }
            AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
        }
        if (z4) {
            AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
        }
    }

    public final boolean c() {
        ExpandedPair expandedPair = this.g.get(0);
        DataCharacter dataCharacterB = expandedPair.b();
        DataCharacter dataCharacterC = expandedPair.c();
        if (dataCharacterC == null) {
            return false;
        }
        int checksumPortion = dataCharacterC.getChecksumPortion();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            ExpandedPair expandedPair2 = this.g.get(i2);
            checksumPortion += expandedPair2.b().getChecksumPortion();
            int i3 = i + 1;
            DataCharacter dataCharacterC2 = expandedPair2.c();
            if (dataCharacterC2 != null) {
                checksumPortion += dataCharacterC2.getChecksumPortion();
                i += 2;
            } else {
                i = i3;
            }
        }
        return ((i + (-4)) * 211) + (checksumPortion % 211) == dataCharacterB.getValue();
    }

    public final List<ExpandedPair> d(List<ExpandedRow> list, int i) throws NotFoundException {
        while (i < this.h.size()) {
            ExpandedRow expandedRow = this.h.get(i);
            this.g.clear();
            Iterator<ExpandedRow> it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(it.next().a());
            }
            this.g.addAll(expandedRow.a());
            if (m(this.g, false)) {
                if (c()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(expandedRow);
                try {
                    return d(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.OneDReader
    public Result decodeRow(int i, BitArray bitArray, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.j = false;
        try {
            return f(h(i, bitArray));
        } catch (NotFoundException unused) {
            this.j = true;
            return f(h(i, bitArray));
        }
    }

    public final List<ExpandedPair> e(boolean z) {
        List<ExpandedPair> listD = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listD = d(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listD;
    }

    public DataCharacter g(BitArray bitArray, FinderPattern finderPattern, boolean z, boolean z2) throws NotFoundException {
        int[] dataCharacterCounters = getDataCharacterCounters();
        Arrays.fill(dataCharacterCounters, 0);
        if (z2) {
            OneDReader.recordPatternInReverse(bitArray, finderPattern.getStartEnd()[0], dataCharacterCounters);
        } else {
            OneDReader.recordPattern(bitArray, finderPattern.getStartEnd()[1], dataCharacterCounters);
            int i = 0;
            for (int length = dataCharacterCounters.length - 1; i < length; length--) {
                int i2 = dataCharacterCounters[i];
                dataCharacterCounters[i] = dataCharacterCounters[length];
                dataCharacterCounters[length] = i2;
                i++;
            }
        }
        float fSum = MathUtils.sum(dataCharacterCounters) / 17;
        float f = (finderPattern.getStartEnd()[1] - finderPattern.getStartEnd()[0]) / 15.0f;
        if (Math.abs(fSum - f) / f > 0.3f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] oddCounts = getOddCounts();
        int[] evenCounts = getEvenCounts();
        float[] oddRoundingErrors = getOddRoundingErrors();
        float[] evenRoundingErrors = getEvenRoundingErrors();
        for (int i3 = 0; i3 < dataCharacterCounters.length; i3++) {
            float f2 = (dataCharacterCounters[i3] * 1.0f) / fSum;
            int i4 = (int) (0.5f + f2);
            if (i4 < 1) {
                if (f2 < 0.3f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f2 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                oddCounts[i5] = i4;
                oddRoundingErrors[i5] = f2 - i4;
            } else {
                evenCounts[i5] = i4;
                evenRoundingErrors[i5] = f2 - i4;
            }
        }
        b(17);
        int value = (((finderPattern.getValue() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = oddCounts.length - 1; length2 >= 0; length2--) {
            if (k(finderPattern, z, z2)) {
                i6 += oddCounts[length2] * o[value][length2 * 2];
            }
            i7 += oddCounts[length2];
        }
        int i8 = 0;
        for (int length3 = evenCounts.length - 1; length3 >= 0; length3--) {
            if (k(finderPattern, z, z2)) {
                i8 += evenCounts[length3] * o[value][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i10 = (13 - i7) / 2;
        int i11 = k[i10];
        return new DataCharacter((RSSUtils.getRSSvalue(oddCounts, i11, true) * l[i10]) + RSSUtils.getRSSvalue(evenCounts, 9 - i11, false) + m[i10], i9);
    }

    public List<ExpandedPair> h(int i, BitArray bitArray) throws NotFoundException {
        this.g.clear();
        boolean z = false;
        while (!z) {
            try {
                List<ExpandedPair> list = this.g;
                list.add(q(bitArray, list, i));
            } catch (NotFoundException e) {
                if (this.g.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (c() && m(this.g, true)) {
            return this.g;
        }
        boolean zIsEmpty = this.h.isEmpty();
        s(i);
        if (!zIsEmpty) {
            List<ExpandedPair> listE = e(false);
            if (listE != null) {
                return listE;
            }
            List<ExpandedPair> listE2 = e(true);
            if (listE2 != null) {
                return listE2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void i(BitArray bitArray, List<ExpandedPair> list, int i) throws NotFoundException {
        int[] decodeFinderCounters = getDecodeFinderCounters();
        decodeFinderCounters[0] = 0;
        decodeFinderCounters[1] = 0;
        decodeFinderCounters[2] = 0;
        decodeFinderCounters[3] = 0;
        int size = bitArray.getSize();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).a().getStartEnd()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < size) {
            boolean z3 = bitArray.get(i);
            boolean z4 = !z3;
            if (z3) {
                z2 = z4;
                break;
            } else {
                i++;
                z2 = z4;
            }
        }
        int i2 = 0;
        boolean z5 = z2;
        int i3 = i;
        while (i < size) {
            if (bitArray.get(i) != z5) {
                decodeFinderCounters[i2] = decodeFinderCounters[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        r(decodeFinderCounters);
                    }
                    if (AbstractRSSReader.isFinderPattern(decodeFinderCounters)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        r(decodeFinderCounters);
                    }
                    i3 += decodeFinderCounters[0] + decodeFinderCounters[1];
                    decodeFinderCounters[0] = decodeFinderCounters[2];
                    decodeFinderCounters[1] = decodeFinderCounters[3];
                    decodeFinderCounters[2] = 0;
                    decodeFinderCounters[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                decodeFinderCounters[i2] = 1;
                z5 = !z5;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final FinderPattern o(BitArray bitArray, int i, boolean z, List<ExpandedPair> list) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.i[0] - 1;
            while (i5 >= 0 && !bitArray.get(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.i;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.i;
            int i7 = iArr2[0];
            int nextUnset = bitArray.getNextUnset(iArr2[1] + 1);
            i2 = nextUnset;
            i3 = i7;
            i4 = nextUnset - this.i[1];
        }
        int[] decodeFinderCounters = getDecodeFinderCounters();
        System.arraycopy(decodeFinderCounters, 0, decodeFinderCounters, 1, decodeFinderCounters.length - 1);
        decodeFinderCounters[0] = i4;
        try {
            int finderValue = AbstractRSSReader.parseFinderValue(decodeFinderCounters, n);
            if (!n(list, finderValue)) {
                return null;
            }
            if (!list.isEmpty()) {
                ExpandedPair expandedPair = list.get(list.size() - 1);
                int i8 = expandedPair.a().getStartEnd()[0];
                int i9 = expandedPair.a().getStartEnd()[1];
                float f = ((i9 - i8) / 15.0f) * 17.0f;
                float f2 = i9;
                float f3 = f * 2.0f;
                float f4 = (0.9f * f3) + f2;
                float f5 = f2 + (f3 * 1.1f);
                float f6 = i3;
                if (f6 < f4 || f6 > f5) {
                    return null;
                }
            }
            return new FinderPattern(finderValue, new int[]{i3, i2}, i3, i2, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public ExpandedPair q(BitArray bitArray, List<ExpandedPair> list, int i) throws NotFoundException {
        FinderPattern finderPatternO;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        DataCharacter dataCharacterG = null;
        int iJ = -1;
        boolean z2 = true;
        DataCharacter dataCharacterG2 = null;
        do {
            i(bitArray, list, iJ);
            finderPatternO = o(bitArray, i, z, list);
            if (finderPatternO == null) {
                iJ = j(bitArray, this.i[0]);
            } else {
                try {
                    dataCharacterG2 = g(bitArray, finderPatternO, z, true);
                    z2 = false;
                } catch (NotFoundException unused) {
                    iJ = j(bitArray, this.i[0]);
                }
            }
        } while (z2);
        if (!list.isEmpty() && list.get(list.size() - 1).d()) {
            throw NotFoundException.getNotFoundInstance();
        }
        try {
            dataCharacterG = g(bitArray, finderPatternO, z, false);
        } catch (NotFoundException unused2) {
        }
        return new ExpandedPair(dataCharacterG2, dataCharacterG, finderPatternO);
    }

    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public final void s(int i) {
        boolean zC = false;
        int i2 = 0;
        boolean zC2 = false;
        while (i2 < this.h.size()) {
            ExpandedRow expandedRow = this.h.get(i2);
            if (expandedRow.b() > i) {
                zC = expandedRow.c(this.g);
                break;
            } else {
                zC2 = expandedRow.c(this.g);
                i2++;
            }
        }
        if (zC || zC2 || l(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new ExpandedRow(this.g, i));
        p(this.g, this.h);
    }
}
