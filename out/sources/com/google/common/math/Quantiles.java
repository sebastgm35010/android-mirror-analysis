package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class Quantiles {

    public static final class Scale {
        private final int scale;

        public ScaleAndIndex index(int i7) {
            return new ScaleAndIndex(this.scale, i7);
        }

        public ScaleAndIndexes indexes(int... iArr) {
            return new ScaleAndIndexes(this.scale, (int[]) iArr.clone());
        }

        private Scale(int i7) {
            Preconditions.checkArgument(i7 > 0, "Quantile scale must be positive");
            this.scale = i7;
        }

        public ScaleAndIndexes indexes(Collection<Integer> collection) {
            return new ScaleAndIndexes(this.scale, Ints.toArray(collection));
        }
    }

    public static final class ScaleAndIndex {
        private final int index;
        private final int scale;

        public double compute(Collection<? extends Number> collection) {
            return computeInPlace(Doubles.toArray(collection));
        }

        public double computeInPlace(double... dArr) {
            Preconditions.checkArgument(dArr.length > 0, "Cannot calculate quantiles of an empty dataset");
            if (Quantiles.containsNaN(dArr)) {
                return Double.NaN;
            }
            long length = ((long) this.index) * ((long) (dArr.length - 1));
            int iDivide = (int) LongMath.divide(length, this.scale, RoundingMode.DOWN);
            int i7 = (int) (length - (((long) iDivide) * ((long) this.scale)));
            Quantiles.selectInPlace(iDivide, dArr, 0, dArr.length - 1);
            if (i7 == 0) {
                return dArr[iDivide];
            }
            int i8 = iDivide + 1;
            Quantiles.selectInPlace(i8, dArr, i8, dArr.length - 1);
            return Quantiles.interpolate(dArr[iDivide], dArr[i8], i7, this.scale);
        }

        private ScaleAndIndex(int i7, int i8) {
            Quantiles.checkIndex(i8, i7);
            this.scale = i7;
            this.index = i8;
        }

        public double compute(double... dArr) {
            return computeInPlace((double[]) dArr.clone());
        }

        public double compute(long... jArr) {
            return computeInPlace(Quantiles.longsToDoubles(jArr));
        }

        public double compute(int... iArr) {
            return computeInPlace(Quantiles.intsToDoubles(iArr));
        }
    }

    public static final class ScaleAndIndexes {
        private final int[] indexes;
        private final int scale;

        public Map<Integer, Double> compute(Collection<? extends Number> collection) {
            return computeInPlace(Doubles.toArray(collection));
        }

        public Map<Integer, Double> computeInPlace(double... dArr) {
            int i7 = 0;
            Preconditions.checkArgument(dArr.length > 0, "Cannot calculate quantiles of an empty dataset");
            if (Quantiles.containsNaN(dArr)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int[] iArr = this.indexes;
                int length = iArr.length;
                while (i7 < length) {
                    linkedHashMap.put(Integer.valueOf(iArr[i7]), Double.valueOf(Double.NaN));
                    i7++;
                }
                return Collections.unmodifiableMap(linkedHashMap);
            }
            int[] iArr2 = this.indexes;
            int[] iArr3 = new int[iArr2.length];
            int[] iArr4 = new int[iArr2.length];
            int[] iArr5 = new int[iArr2.length * 2];
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int[] iArr6 = this.indexes;
                if (i8 >= iArr6.length) {
                    break;
                }
                long length2 = ((long) iArr6[i8]) * ((long) (dArr.length - 1));
                int iDivide = (int) LongMath.divide(length2, this.scale, RoundingMode.DOWN);
                int i10 = (int) (length2 - (((long) iDivide) * ((long) this.scale)));
                iArr3[i8] = iDivide;
                iArr4[i8] = i10;
                iArr5[i9] = iDivide;
                int i11 = i9 + 1;
                if (i10 != 0) {
                    iArr5[i11] = iDivide + 1;
                    i9 += 2;
                } else {
                    i9 = i11;
                }
                i8++;
            }
            Arrays.sort(iArr5, 0, i9);
            Quantiles.selectAllInPlace(iArr5, 0, i9 - 1, dArr, 0, dArr.length - 1);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (true) {
                int[] iArr7 = this.indexes;
                if (i7 >= iArr7.length) {
                    return Collections.unmodifiableMap(linkedHashMap2);
                }
                int i12 = iArr3[i7];
                int i13 = iArr4[i7];
                if (i13 == 0) {
                    linkedHashMap2.put(Integer.valueOf(iArr7[i7]), Double.valueOf(dArr[i12]));
                } else {
                    linkedHashMap2.put(Integer.valueOf(iArr7[i7]), Double.valueOf(Quantiles.interpolate(dArr[i12], dArr[i12 + 1], i13, this.scale)));
                }
                i7++;
            }
        }

        private ScaleAndIndexes(int i7, int[] iArr) {
            for (int i8 : iArr) {
                Quantiles.checkIndex(i8, i7);
            }
            Preconditions.checkArgument(iArr.length > 0, "Indexes must be a non empty array");
            this.scale = i7;
            this.indexes = iArr;
        }

        public Map<Integer, Double> compute(double... dArr) {
            return computeInPlace((double[]) dArr.clone());
        }

        public Map<Integer, Double> compute(long... jArr) {
            return computeInPlace(Quantiles.longsToDoubles(jArr));
        }

        public Map<Integer, Double> compute(int... iArr) {
            return computeInPlace(Quantiles.intsToDoubles(iArr));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkIndex(int i7, int i8) {
        if (i7 < 0 || i7 > i8) {
            StringBuilder sb = new StringBuilder(70);
            sb.append("Quantile indexes must be between 0 and the scale, which is ");
            sb.append(i8);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    private static int chooseNextSelection(int[] iArr, int i7, int i8, int i9, int i10) {
        if (i7 == i8) {
            return i7;
        }
        int i11 = i9 + i10;
        int i12 = i11 >>> 1;
        while (i8 > i7 + 1) {
            int i13 = (i7 + i8) >>> 1;
            int i14 = iArr[i13];
            if (i14 > i12) {
                i8 = i13;
            } else {
                if (i14 >= i12) {
                    return i13;
                }
                i7 = i13;
            }
        }
        return (i11 - iArr[i7]) - iArr[i8] > 0 ? i8 : i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean containsNaN(double... dArr) {
        for (double d7 : dArr) {
            if (Double.isNaN(d7)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double interpolate(double d7, double d8, double d9, double d10) {
        if (d7 == Double.NEGATIVE_INFINITY) {
            return d8 == Double.POSITIVE_INFINITY ? Double.NaN : Double.NEGATIVE_INFINITY;
        }
        if (d8 == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        }
        return d7 + (((d8 - d7) * d9) / d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double[] intsToDoubles(int[] iArr) {
        int length = iArr.length;
        double[] dArr = new double[length];
        for (int i7 = 0; i7 < length; i7++) {
            dArr[i7] = iArr[i7];
        }
        return dArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double[] longsToDoubles(long[] jArr) {
        int length = jArr.length;
        double[] dArr = new double[length];
        for (int i7 = 0; i7 < length; i7++) {
            dArr[i7] = jArr[i7];
        }
        return dArr;
    }

    public static ScaleAndIndex median() {
        return scale(2).index(1);
    }

    private static void movePivotToStartOfSlice(double[] dArr, int i7, int i8) {
        int i9 = (i7 + i8) >>> 1;
        double d7 = dArr[i8];
        double d8 = dArr[i9];
        boolean z6 = d7 < d8;
        double d9 = dArr[i7];
        boolean z7 = d8 < d9;
        boolean z8 = d7 < d9;
        if (z6 == z7) {
            swap(dArr, i9, i7);
        } else if (z6 != z8) {
            swap(dArr, i7, i8);
        }
    }

    private static int partition(double[] dArr, int i7, int i8) {
        movePivotToStartOfSlice(dArr, i7, i8);
        double d7 = dArr[i7];
        int i9 = i8;
        while (i8 > i7) {
            if (dArr[i8] > d7) {
                swap(dArr, i9, i8);
                i9--;
            }
            i8--;
        }
        swap(dArr, i7, i9);
        return i9;
    }

    public static Scale percentiles() {
        return scale(100);
    }

    public static Scale quartiles() {
        return scale(4);
    }

    public static Scale scale(int i7) {
        return new Scale(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void selectAllInPlace(int[] iArr, int i7, int i8, double[] dArr, int i9, int i10) {
        int iChooseNextSelection = chooseNextSelection(iArr, i7, i8, i9, i10);
        int i11 = iArr[iChooseNextSelection];
        selectInPlace(i11, dArr, i9, i10);
        int i12 = iChooseNextSelection - 1;
        while (i12 >= i7 && iArr[i12] == i11) {
            i12--;
        }
        if (i12 >= i7) {
            selectAllInPlace(iArr, i7, i12, dArr, i9, i11 - 1);
        }
        int i13 = iChooseNextSelection + 1;
        while (i13 <= i8 && iArr[i13] == i11) {
            i13++;
        }
        if (i13 <= i8) {
            selectAllInPlace(iArr, i13, i8, dArr, i11 + 1, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void selectInPlace(int i7, double[] dArr, int i8, int i9) {
        if (i7 != i8) {
            while (i9 > i8) {
                int iPartition = partition(dArr, i8, i9);
                if (iPartition >= i7) {
                    i9 = iPartition - 1;
                }
                if (iPartition <= i7) {
                    i8 = iPartition + 1;
                }
            }
            return;
        }
        int i10 = i8;
        for (int i11 = i8 + 1; i11 <= i9; i11++) {
            if (dArr[i10] > dArr[i11]) {
                i10 = i11;
            }
        }
        if (i10 != i8) {
            swap(dArr, i10, i8);
        }
    }

    private static void swap(double[] dArr, int i7, int i8) {
        double d7 = dArr[i7];
        dArr[i7] = dArr[i8];
        dArr[i8] = d7;
    }
}
