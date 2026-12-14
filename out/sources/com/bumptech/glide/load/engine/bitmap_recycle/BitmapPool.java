package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface BitmapPool {
    void clearMemory();

    @NonNull
    Bitmap get(int i7, int i8, Bitmap.Config config);

    @NonNull
    Bitmap getDirty(int i7, int i8, Bitmap.Config config);

    long getMaxSize();

    void put(Bitmap bitmap);

    void setSizeMultiplier(float f7);

    void trimMemory(int i7);
}
