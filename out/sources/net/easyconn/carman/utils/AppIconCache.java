package net.easyconn.carman.utils;

import android.graphics.Bitmap;
import android.util.LruCache;
import androidx.core.graphics.BitmapCompat;

/* JADX INFO: loaded from: classes8.dex */
public class AppIconCache extends LruCache<String, Bitmap> {
    public AppIconCache(int i7) {
        super(i7);
    }

    public void clearMemory() {
        trimToSize(0);
    }

    public void trimMemory(int i7) {
        if (i7 >= 40) {
            clearMemory();
        } else if (i7 >= 20 || i7 == 15) {
            trimToSize(maxSize() / 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.util.LruCache
    public int sizeOf(String str, Bitmap bitmap) {
        return BitmapCompat.getAllocationByteCount(bitmap);
    }
}
