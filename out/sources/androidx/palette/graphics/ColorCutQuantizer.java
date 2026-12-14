package androidx.palette.graphics;

import android.graphics.Color;
import android.util.TimingLogger;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
final class ColorCutQuantizer {
    static final int COMPONENT_BLUE = -1;
    static final int COMPONENT_GREEN = -2;
    static final int COMPONENT_RED = -3;
    private static final String LOG_TAG = "ColorCutQuantizer";
    private static final boolean LOG_TIMINGS = false;
    private static final int QUANTIZE_WORD_MASK = 31;
    private static final int QUANTIZE_WORD_WIDTH = 5;
    private static final Comparator<Vbox> VBOX_COMPARATOR_VOLUME = new Comparator<Vbox>() { // from class: androidx.palette.graphics.ColorCutQuantizer.1
        @Override // java.util.Comparator
        public int compare(Vbox vbox, Vbox vbox2) {
            return vbox2.getVolume() - vbox.getVolume();
        }
    };
    final int[] mColors;
    final Palette.Filter[] mFilters;
    final int[] mHistogram;
    final List<Palette.Swatch> mQuantizedColors;
    private final float[] mTempHsl = new float[3];

    @Nullable
    final TimingLogger mTimingLogger = null;

    private class Vbox {
        private int mLowerIndex;
        private int mMaxBlue;
        private int mMaxGreen;
        private int mMaxRed;
        private int mMinBlue;
        private int mMinGreen;
        private int mMinRed;
        private int mPopulation;
        private int mUpperIndex;

        Vbox(int i7, int i8) {
            this.mLowerIndex = i7;
            this.mUpperIndex = i8;
            fitBox();
        }

        final boolean canSplit() {
            return getColorCount() > 1;
        }

        final int findSplitPoint() {
            int longestColorDimension = getLongestColorDimension();
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            ColorCutQuantizer.modifySignificantOctet(iArr, longestColorDimension, this.mLowerIndex, this.mUpperIndex);
            Arrays.sort(iArr, this.mLowerIndex, this.mUpperIndex + 1);
            ColorCutQuantizer.modifySignificantOctet(iArr, longestColorDimension, this.mLowerIndex, this.mUpperIndex);
            int i7 = this.mPopulation / 2;
            int i8 = this.mLowerIndex;
            int i9 = 0;
            while (true) {
                int i10 = this.mUpperIndex;
                if (i8 > i10) {
                    return this.mLowerIndex;
                }
                i9 += iArr2[iArr[i8]];
                if (i9 >= i7) {
                    return Math.min(i10 - 1, i8);
                }
                i8++;
            }
        }

        final void fitBox() {
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            int i7 = Integer.MAX_VALUE;
            int i8 = Integer.MIN_VALUE;
            int i9 = Integer.MIN_VALUE;
            int i10 = Integer.MIN_VALUE;
            int i11 = 0;
            int i12 = Integer.MAX_VALUE;
            int i13 = Integer.MAX_VALUE;
            for (int i14 = this.mLowerIndex; i14 <= this.mUpperIndex; i14++) {
                int i15 = iArr[i14];
                i11 += iArr2[i15];
                int iQuantizedRed = ColorCutQuantizer.quantizedRed(i15);
                int iQuantizedGreen = ColorCutQuantizer.quantizedGreen(i15);
                int iQuantizedBlue = ColorCutQuantizer.quantizedBlue(i15);
                if (iQuantizedRed > i8) {
                    i8 = iQuantizedRed;
                }
                if (iQuantizedRed < i7) {
                    i7 = iQuantizedRed;
                }
                if (iQuantizedGreen > i9) {
                    i9 = iQuantizedGreen;
                }
                if (iQuantizedGreen < i12) {
                    i12 = iQuantizedGreen;
                }
                if (iQuantizedBlue > i10) {
                    i10 = iQuantizedBlue;
                }
                if (iQuantizedBlue < i13) {
                    i13 = iQuantizedBlue;
                }
            }
            this.mMinRed = i7;
            this.mMaxRed = i8;
            this.mMinGreen = i12;
            this.mMaxGreen = i9;
            this.mMinBlue = i13;
            this.mMaxBlue = i10;
            this.mPopulation = i11;
        }

        final Palette.Swatch getAverageColor() {
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            int iQuantizedRed = 0;
            int i7 = 0;
            int iQuantizedGreen = 0;
            int iQuantizedBlue = 0;
            for (int i8 = this.mLowerIndex; i8 <= this.mUpperIndex; i8++) {
                int i9 = iArr[i8];
                int i10 = iArr2[i9];
                i7 += i10;
                iQuantizedRed += ColorCutQuantizer.quantizedRed(i9) * i10;
                iQuantizedGreen += ColorCutQuantizer.quantizedGreen(i9) * i10;
                iQuantizedBlue += i10 * ColorCutQuantizer.quantizedBlue(i9);
            }
            float f7 = i7;
            return new Palette.Swatch(ColorCutQuantizer.approximateToRgb888(Math.round(iQuantizedRed / f7), Math.round(iQuantizedGreen / f7), Math.round(iQuantizedBlue / f7)), i7);
        }

        final int getColorCount() {
            return (this.mUpperIndex + 1) - this.mLowerIndex;
        }

        final int getLongestColorDimension() {
            int i7 = this.mMaxRed - this.mMinRed;
            int i8 = this.mMaxGreen - this.mMinGreen;
            int i9 = this.mMaxBlue - this.mMinBlue;
            if (i7 < i8 || i7 < i9) {
                return (i8 < i7 || i8 < i9) ? -1 : -2;
            }
            return -3;
        }

        final int getVolume() {
            return ((this.mMaxRed - this.mMinRed) + 1) * ((this.mMaxGreen - this.mMinGreen) + 1) * ((this.mMaxBlue - this.mMinBlue) + 1);
        }

        final Vbox splitBox() {
            if (!canSplit()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iFindSplitPoint = findSplitPoint();
            Vbox vbox = ColorCutQuantizer.this.new Vbox(iFindSplitPoint + 1, this.mUpperIndex);
            this.mUpperIndex = iFindSplitPoint;
            fitBox();
            return vbox;
        }
    }

    ColorCutQuantizer(int[] iArr, int i7, Palette.Filter[] filterArr) {
        this.mFilters = filterArr;
        int[] iArr2 = new int[32768];
        this.mHistogram = iArr2;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            int iQuantizeFromRgb888 = quantizeFromRgb888(iArr[i8]);
            iArr[i8] = iQuantizeFromRgb888;
            iArr2[iQuantizeFromRgb888] = iArr2[iQuantizeFromRgb888] + 1;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < 32768; i10++) {
            if (iArr2[i10] > 0 && shouldIgnoreColor(i10)) {
                iArr2[i10] = 0;
            }
            if (iArr2[i10] > 0) {
                i9++;
            }
        }
        int[] iArr3 = new int[i9];
        this.mColors = iArr3;
        int i11 = 0;
        for (int i12 = 0; i12 < 32768; i12++) {
            if (iArr2[i12] > 0) {
                iArr3[i11] = i12;
                i11++;
            }
        }
        if (i9 > i7) {
            this.mQuantizedColors = quantizePixels(i7);
            return;
        }
        this.mQuantizedColors = new ArrayList();
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = iArr3[i13];
            this.mQuantizedColors.add(new Palette.Swatch(approximateToRgb888(i14), iArr2[i14]));
        }
    }

    static int approximateToRgb888(int i7, int i8, int i9) {
        return Color.rgb(modifyWordWidth(i7, 5, 8), modifyWordWidth(i8, 5, 8), modifyWordWidth(i9, 5, 8));
    }

    private List<Palette.Swatch> generateAverageColors(Collection<Vbox> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<Vbox> it = collection.iterator();
        while (it.hasNext()) {
            Palette.Swatch averageColor = it.next().getAverageColor();
            if (!shouldIgnoreColor(averageColor)) {
                arrayList.add(averageColor);
            }
        }
        return arrayList;
    }

    static void modifySignificantOctet(int[] iArr, int i7, int i8, int i9) {
        if (i7 == -2) {
            while (i8 <= i9) {
                int i10 = iArr[i8];
                iArr[i8] = quantizedBlue(i10) | (quantizedGreen(i10) << 10) | (quantizedRed(i10) << 5);
                i8++;
            }
            return;
        }
        if (i7 != -1) {
            return;
        }
        while (i8 <= i9) {
            int i11 = iArr[i8];
            iArr[i8] = quantizedRed(i11) | (quantizedBlue(i11) << 10) | (quantizedGreen(i11) << 5);
            i8++;
        }
    }

    private static int modifyWordWidth(int i7, int i8, int i9) {
        return (i9 > i8 ? i7 << (i9 - i8) : i7 >> (i8 - i9)) & ((1 << i9) - 1);
    }

    private static int quantizeFromRgb888(int i7) {
        return modifyWordWidth(Color.blue(i7), 8, 5) | (modifyWordWidth(Color.red(i7), 8, 5) << 10) | (modifyWordWidth(Color.green(i7), 8, 5) << 5);
    }

    private List<Palette.Swatch> quantizePixels(int i7) {
        PriorityQueue<Vbox> priorityQueue = new PriorityQueue<>(i7, VBOX_COMPARATOR_VOLUME);
        priorityQueue.offer(new Vbox(0, this.mColors.length - 1));
        splitBoxes(priorityQueue, i7);
        return generateAverageColors(priorityQueue);
    }

    static int quantizedBlue(int i7) {
        return i7 & 31;
    }

    static int quantizedGreen(int i7) {
        return (i7 >> 5) & 31;
    }

    static int quantizedRed(int i7) {
        return (i7 >> 10) & 31;
    }

    private boolean shouldIgnoreColor(int i7) {
        int iApproximateToRgb888 = approximateToRgb888(i7);
        ColorUtils.colorToHSL(iApproximateToRgb888, this.mTempHsl);
        return shouldIgnoreColor(iApproximateToRgb888, this.mTempHsl);
    }

    private void splitBoxes(PriorityQueue<Vbox> priorityQueue, int i7) {
        Vbox vboxPoll;
        while (priorityQueue.size() < i7 && (vboxPoll = priorityQueue.poll()) != null && vboxPoll.canSplit()) {
            priorityQueue.offer(vboxPoll.splitBox());
            priorityQueue.offer(vboxPoll);
        }
    }

    List<Palette.Swatch> getQuantizedColors() {
        return this.mQuantizedColors;
    }

    private boolean shouldIgnoreColor(Palette.Swatch swatch) {
        return shouldIgnoreColor(swatch.getRgb(), swatch.getHsl());
    }

    private static int approximateToRgb888(int i7) {
        return approximateToRgb888(quantizedRed(i7), quantizedGreen(i7), quantizedBlue(i7));
    }

    private boolean shouldIgnoreColor(int i7, float[] fArr) {
        Palette.Filter[] filterArr = this.mFilters;
        if (filterArr != null && filterArr.length > 0) {
            int length = filterArr.length;
            for (int i8 = 0; i8 < length; i8++) {
                if (!this.mFilters[i8].isAllowed(i7, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }
}
