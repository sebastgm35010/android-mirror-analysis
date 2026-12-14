package com.google.maps.android.heatmaps;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.collection.LongSparseArray;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileProvider;
import com.google.maps.android.geometry.Bounds;
import com.google.maps.android.geometry.Point;
import com.google.maps.android.quadtree.PointQuadTree;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class HeatmapTileProvider implements TileProvider {
    public static final Gradient DEFAULT_GRADIENT;
    private static final int[] DEFAULT_GRADIENT_COLORS;
    private static final float[] DEFAULT_GRADIENT_START_POINTS;
    private static final int DEFAULT_MAX_ZOOM = 11;
    private static final int DEFAULT_MIN_ZOOM = 5;
    public static final double DEFAULT_OPACITY = 0.7d;
    public static final int DEFAULT_RADIUS = 20;
    private static final int MAX_RADIUS = 50;
    private static final int MAX_ZOOM_LEVEL = 22;
    private static final int MIN_RADIUS = 10;
    private static final int SCREEN_SIZE = 1280;
    private static final int TILE_DIM = 512;
    static final double WORLD_WIDTH = 1.0d;
    private Bounds mBounds;
    private int[] mColorMap;
    private double mCustomMaxIntensity;
    private Collection<WeightedLatLng> mData;
    private Gradient mGradient;
    private double[] mKernel;
    private double[] mMaxIntensity;
    private double mOpacity;
    private int mRadius;
    private PointQuadTree<WeightedLatLng> mTree;

    public static class Builder {
        private Collection<WeightedLatLng> data;
        private int radius = 20;
        private Gradient gradient = HeatmapTileProvider.DEFAULT_GRADIENT;
        private double opacity = 0.7d;
        private double intensity = 0.0d;

        public HeatmapTileProvider build() {
            if (this.data != null) {
                return new HeatmapTileProvider(this);
            }
            throw new IllegalStateException("No input data: you must use either .data or .weightedData before building");
        }

        public Builder data(Collection<LatLng> collection) {
            return weightedData(HeatmapTileProvider.wrapData(collection));
        }

        public Builder gradient(Gradient gradient) {
            this.gradient = gradient;
            return this;
        }

        public Builder maxIntensity(double d7) {
            this.intensity = d7;
            return this;
        }

        public Builder opacity(double d7) {
            this.opacity = d7;
            if (d7 < 0.0d || d7 > 1.0d) {
                throw new IllegalArgumentException("Opacity must be in range [0, 1]");
            }
            return this;
        }

        public Builder radius(int i7) {
            this.radius = i7;
            if (i7 < 10 || i7 > 50) {
                throw new IllegalArgumentException("Radius not within bounds.");
            }
            return this;
        }

        public Builder weightedData(Collection<WeightedLatLng> collection) {
            this.data = collection;
            if (collection.isEmpty()) {
                throw new IllegalArgumentException("No input points.");
            }
            return this;
        }
    }

    static {
        int[] iArr = {Color.rgb(102, 225, 0), Color.rgb(255, 0, 0)};
        DEFAULT_GRADIENT_COLORS = iArr;
        float[] fArr = {0.2f, 1.0f};
        DEFAULT_GRADIENT_START_POINTS = fArr;
        DEFAULT_GRADIENT = new Gradient(iArr, fArr);
    }

    static Bitmap colorize(double[][] dArr, int[] iArr, double d7) {
        int i7 = iArr[iArr.length - 1];
        double length = ((double) (iArr.length - 1)) / d7;
        int length2 = dArr.length;
        int[] iArr2 = new int[length2 * length2];
        for (int i8 = 0; i8 < length2; i8++) {
            for (int i9 = 0; i9 < length2; i9++) {
                double d8 = dArr[i9][i8];
                int i10 = (i8 * length2) + i9;
                int i11 = (int) (d8 * length);
                if (d8 == 0.0d) {
                    iArr2[i10] = 0;
                } else if (i11 < iArr.length) {
                    iArr2[i10] = iArr[i11];
                } else {
                    iArr2[i10] = i7;
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(length2, length2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr2, 0, length2, 0, 0, length2, length2);
        return bitmapCreateBitmap;
    }

    private static Tile convertBitmap(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new Tile(512, 512, byteArrayOutputStream.toByteArray());
    }

    static double[][] convolve(double[][] dArr, double[] dArr2) {
        int iFloor = (int) Math.floor(((double) dArr2.length) / 2.0d);
        int length = dArr.length;
        int i7 = length - (iFloor * 2);
        int i8 = iFloor + i7;
        int i9 = i8 - 1;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length);
        int i10 = 0;
        while (true) {
            double d7 = 0.0d;
            if (i10 >= length) {
                break;
            }
            int i11 = 0;
            while (i11 < length) {
                double d8 = dArr[i10][i11];
                if (d8 != d7) {
                    int i12 = i10 + iFloor;
                    if (i9 < i12) {
                        i12 = i9;
                    }
                    int i13 = i12 + 1;
                    int i14 = i10 - iFloor;
                    for (int i15 = iFloor > i14 ? iFloor : i14; i15 < i13; i15++) {
                        double[] dArr4 = dArr3[i15];
                        dArr4[i11] = dArr4[i11] + (dArr2[i15 - i14] * d8);
                    }
                }
                i11++;
                d7 = 0.0d;
            }
            i10++;
        }
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i7, i7);
        for (int i16 = iFloor; i16 < i8; i16++) {
            for (int i17 = 0; i17 < length; i17++) {
                double d9 = dArr3[i16][i17];
                if (d9 != 0.0d) {
                    int i18 = i17 + iFloor;
                    if (i9 < i18) {
                        i18 = i9;
                    }
                    int i19 = i18 + 1;
                    int i20 = i17 - iFloor;
                    for (int i21 = iFloor > i20 ? iFloor : i20; i21 < i19; i21++) {
                        double[] dArr6 = dArr5[i16 - iFloor];
                        int i22 = i21 - iFloor;
                        dArr6[i22] = dArr6[i22] + (dArr2[i21 - i20] * d9);
                    }
                }
            }
        }
        return dArr5;
    }

    static double[] generateKernel(int i7, double d7) {
        double[] dArr = new double[(i7 * 2) + 1];
        for (int i8 = -i7; i8 <= i7; i8++) {
            dArr[i8 + i7] = Math.exp(((double) ((-i8) * i8)) / ((2.0d * d7) * d7));
        }
        return dArr;
    }

    static Bounds getBounds(Collection<WeightedLatLng> collection) {
        Iterator<WeightedLatLng> it = collection.iterator();
        WeightedLatLng next = it.next();
        double d7 = next.getPoint().f42934x;
        double d8 = next.getPoint().f42934x;
        double d9 = d7;
        double d10 = d8;
        double d11 = next.getPoint().f42935y;
        double d12 = next.getPoint().f42935y;
        while (it.hasNext()) {
            WeightedLatLng next2 = it.next();
            double d13 = next2.getPoint().f42934x;
            double d14 = next2.getPoint().f42935y;
            if (d13 < d9) {
                d9 = d13;
            }
            if (d13 > d10) {
                d10 = d13;
            }
            if (d14 < d11) {
                d11 = d14;
            }
            if (d14 > d12) {
                d12 = d14;
            }
        }
        return new Bounds(d9, d10, d11, d12);
    }

    private double[] getMaxIntensities(int i7) {
        int i8;
        double[] dArr = new double[22];
        if (this.mCustomMaxIntensity != 0.0d) {
            for (int i9 = 0; i9 < 22; i9++) {
                dArr[i9] = this.mCustomMaxIntensity;
            }
            return dArr;
        }
        int i10 = 5;
        while (true) {
            if (i10 >= 11) {
                break;
            }
            dArr[i10] = getMaxValue(this.mData, this.mBounds, i7, (int) (Math.pow(2.0d, i10 - 3) * 1280.0d));
            if (i10 == 5) {
                for (int i11 = 0; i11 < i10; i11++) {
                    dArr[i11] = dArr[i10];
                }
            }
            i10++;
        }
        for (i8 = 11; i8 < 22; i8++) {
            dArr[i8] = dArr[10];
        }
        return dArr;
    }

    static double getMaxValue(Collection<WeightedLatLng> collection, Bounds bounds, int i7, int i8) {
        double d7 = bounds.minX;
        double d8 = bounds.maxX;
        double d9 = bounds.minY;
        double d10 = d8 - d7;
        double d11 = bounds.maxY - d9;
        if (d10 <= d11) {
            d10 = d11;
        }
        double d12 = ((double) ((int) (((double) (i8 / (i7 * 2))) + 0.5d))) / d10;
        LongSparseArray longSparseArray = new LongSparseArray();
        double d13 = 0.0d;
        for (WeightedLatLng weightedLatLng : collection) {
            double d14 = weightedLatLng.getPoint().f42934x;
            int i9 = (int) ((weightedLatLng.getPoint().f42935y - d9) * d12);
            long j7 = (int) ((d14 - d7) * d12);
            LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j7);
            if (longSparseArray2 == null) {
                longSparseArray2 = new LongSparseArray();
                longSparseArray.put(j7, longSparseArray2);
            }
            long j8 = i9;
            Double dValueOf = (Double) longSparseArray2.get(j8);
            if (dValueOf == null) {
                dValueOf = Double.valueOf(0.0d);
            }
            double dDoubleValue = dValueOf.doubleValue() + weightedLatLng.getIntensity();
            longSparseArray2.put(j8, Double.valueOf(dDoubleValue));
            if (dDoubleValue > d13) {
                d13 = dDoubleValue;
            }
        }
        return d13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Collection<WeightedLatLng> wrapData(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new WeightedLatLng(it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:14:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:18:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:21:0x00d7 A[LOOP:0: B:19:0x00d1->B:21:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0101 A[LOOP:1: B:23:0x00fb->B:25:0x0101, LOOP_END] */
    @Override // com.google.android.gms.maps.model.TileProvider
    public Tile getTile(int i7, int i8, int i9) {
        double d7;
        double d8;
        Bounds bounds;
        Bounds bounds2;
        Collection<WeightedLatLng> collection;
        Collection<T> collectionSearch;
        double[][] dArr;
        double dPow = 1.0d / Math.pow(2.0d, i9);
        int i10 = this.mRadius;
        double d9 = (((double) i10) * dPow) / 512.0d;
        double d10 = ((2.0d * d9) + dPow) / ((double) ((i10 * 2) + 512));
        double d11 = (((double) i7) * dPow) - d9;
        double d12 = (((double) (i7 + 1)) * dPow) + d9;
        double d13 = (((double) i8) * dPow) - d9;
        double d14 = (((double) (i8 + 1)) * dPow) + d9;
        Collection arrayList = new ArrayList();
        if (d11 >= 0.0d) {
            d7 = 1.0d;
            if (d12 > 1.0d) {
                arrayList = this.mTree.search(new Bounds(0.0d, d12 - 1.0d, d13, d14));
            } else {
                d8 = 0.0d;
            }
            bounds = new Bounds(d11, d12, d13, d14);
            bounds2 = this.mBounds;
            collection = arrayList;
            if (!bounds.intersects(new Bounds(bounds2.minX - d9, bounds2.maxX + d9, bounds2.minY - d9, bounds2.maxY + d9))) {
                return TileProvider.NO_TILE;
            }
            collectionSearch = this.mTree.search(bounds);
            if (collectionSearch.isEmpty()) {
                return TileProvider.NO_TILE;
            }
            int i11 = this.mRadius;
            dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, (i11 * 2) + 512, (i11 * 2) + 512);
            for (T t6 : collectionSearch) {
                Point point = t6.getPoint();
                int i12 = (int) ((point.f42934x - d11) / d10);
                int i13 = (int) ((point.f42935y - d13) / d10);
                double[] dArr2 = dArr[i12];
                dArr2[i13] = dArr2[i13] + t6.getIntensity();
            }
            for (WeightedLatLng weightedLatLng : collection) {
                Point point2 = weightedLatLng.getPoint();
                int i14 = (int) (((point2.f42934x + d8) - d11) / d10);
                int i15 = (int) ((point2.f42935y - d13) / d10);
                double[] dArr3 = dArr[i14];
                dArr3[i15] = dArr3[i15] + weightedLatLng.getIntensity();
            }
            return convertBitmap(colorize(convolve(dArr, this.mKernel), this.mColorMap, this.mMaxIntensity[i9]));
        }
        arrayList = this.mTree.search(new Bounds(d11 + 1.0d, 1.0d, d13, d14));
        d7 = -1.0d;
        d8 = d7;
        bounds = new Bounds(d11, d12, d13, d14);
        bounds2 = this.mBounds;
        collection = arrayList;
        if (!bounds.intersects(new Bounds(bounds2.minX - d9, bounds2.maxX + d9, bounds2.minY - d9, bounds2.maxY + d9))) {
            return TileProvider.NO_TILE;
        }
        collectionSearch = this.mTree.search(bounds);
        if (collectionSearch.isEmpty()) {
            return TileProvider.NO_TILE;
        }
        int i16 = this.mRadius;
        dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, (i16 * 2) + 512, (i16 * 2) + 512);
        while (r1.hasNext()) {
            Point point3 = t6.getPoint();
            int i17 = (int) ((point3.f42934x - d11) / d10);
            int i18 = (int) ((point3.f42935y - d13) / d10);
            double[] dArr4 = dArr[i17];
            dArr4[i18] = dArr4[i18] + t6.getIntensity();
        }
        while (r1.hasNext()) {
            Point point4 = weightedLatLng.getPoint();
            int i19 = (int) (((point4.f42934x + d8) - d11) / d10);
            int i110 = (int) ((point4.f42935y - d13) / d10);
            double[] dArr5 = dArr[i19];
            dArr5[i110] = dArr5[i110] + weightedLatLng.getIntensity();
        }
        return convertBitmap(colorize(convolve(dArr, this.mKernel), this.mColorMap, this.mMaxIntensity[i9]));
    }

    public void setData(Collection<LatLng> collection) {
        setWeightedData(wrapData(collection));
    }

    public void setGradient(Gradient gradient) {
        this.mGradient = gradient;
        this.mColorMap = gradient.generateColorMap(this.mOpacity);
    }

    public void setMaxIntensity(double d7) {
        this.mCustomMaxIntensity = d7;
        setWeightedData(this.mData);
    }

    public void setOpacity(double d7) {
        this.mOpacity = d7;
        setGradient(this.mGradient);
    }

    public void setRadius(int i7) {
        this.mRadius = i7;
        this.mKernel = generateKernel(i7, ((double) i7) / 3.0d);
        this.mMaxIntensity = getMaxIntensities(this.mRadius);
    }

    public void setWeightedData(Collection<WeightedLatLng> collection) {
        this.mData = collection;
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("No input points.");
        }
        Bounds bounds = getBounds(this.mData);
        this.mBounds = bounds;
        this.mTree = new PointQuadTree<>(bounds);
        Iterator<WeightedLatLng> it = this.mData.iterator();
        while (it.hasNext()) {
            this.mTree.add(it.next());
        }
        this.mMaxIntensity = getMaxIntensities(this.mRadius);
    }

    private HeatmapTileProvider(Builder builder) {
        this.mData = builder.data;
        this.mRadius = builder.radius;
        this.mGradient = builder.gradient;
        this.mOpacity = builder.opacity;
        this.mCustomMaxIntensity = builder.intensity;
        int i7 = this.mRadius;
        this.mKernel = generateKernel(i7, ((double) i7) / 3.0d);
        setGradient(this.mGradient);
        setWeightedData(this.mData);
    }
}
