package com.mapbox.bindgen;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class Size {

    @IntRange(from = 0)
    private final int height;

    @IntRange(from = 0)
    private final int width;

    public Size(@IntRange(from = 0) int i7, @IntRange(from = 0) int i8) {
        this.width = i7;
        this.height = i8;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.width == size.width && this.height == size.height;
    }

    @IntRange(from = 0)
    public int getHeight() {
        return this.height;
    }

    @IntRange(from = 0)
    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i7 = this.height;
        int i8 = this.width;
        return i7 ^ ((i8 >>> 16) | (i8 << 16));
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
