package com.mapbox.search.utils.bitmap;

import androidx.annotation.IntRange;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/utils/bitmap/BitmapEncodeOptions;", "", "minSideSize", "", "compressQuality", "(II)V", "getCompressQuality", "()I", "getMinSideSize", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BitmapEncodeOptions {
    private final int compressQuality;
    private final int minSideSize;

    public BitmapEncodeOptions(@IntRange(from = 1) int i7, @IntRange(from = 0, to = 100) int i8) {
        this.minSideSize = i7;
        this.compressQuality = i8;
        if (!(i7 > 0)) {
            throw new IllegalStateException("minSideSize should be greater than 0!".toString());
        }
        if (!(i8 >= 0 && i8 <= 100)) {
            throw new IllegalStateException("Compress quality should be in [0..100] range!".toString());
        }
    }

    public static /* synthetic */ BitmapEncodeOptions copy$default(BitmapEncodeOptions bitmapEncodeOptions, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = bitmapEncodeOptions.minSideSize;
        }
        if ((i9 & 2) != 0) {
            i8 = bitmapEncodeOptions.compressQuality;
        }
        return bitmapEncodeOptions.copy(i7, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinSideSize() {
        return this.minSideSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCompressQuality() {
        return this.compressQuality;
    }

    @NotNull
    public final BitmapEncodeOptions copy(@IntRange(from = 1) int minSideSize, @IntRange(from = 0, to = 100) int compressQuality) {
        return new BitmapEncodeOptions(minSideSize, compressQuality);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapEncodeOptions)) {
            return false;
        }
        BitmapEncodeOptions bitmapEncodeOptions = (BitmapEncodeOptions) other;
        return this.minSideSize == bitmapEncodeOptions.minSideSize && this.compressQuality == bitmapEncodeOptions.compressQuality;
    }

    public final int getCompressQuality() {
        return this.compressQuality;
    }

    public final int getMinSideSize() {
        return this.minSideSize;
    }

    public int hashCode() {
        return (Integer.hashCode(this.minSideSize) * 31) + Integer.hashCode(this.compressQuality);
    }

    @NotNull
    public String toString() {
        return "BitmapEncodeOptions(minSideSize=" + this.minSideSize + ", compressQuality=" + this.compressQuality + ')';
    }
}
