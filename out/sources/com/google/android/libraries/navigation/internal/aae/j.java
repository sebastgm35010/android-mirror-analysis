package com.google.android.libraries.navigation.internal.aae;

import android.graphics.Bitmap;
import androidx.collection.LruCache;
import com.google.android.libraries.navigation.internal.b.z;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends LruCache {
    public j(int i7) {
        super(i7);
    }

    @Override // androidx.collection.LruCache
    protected final /* bridge */ /* synthetic */ int sizeOf(Object obj, Object obj2) {
        Object obj3 = ((z) obj2).f20444a;
        if (obj3 instanceof Bitmap) {
            Bitmap bitmap = (Bitmap) obj3;
            return bitmap.getRowBytes() * bitmap.getHeight();
        }
        if (obj3 instanceof String) {
            return ((String) obj3).getBytes().length;
        }
        if (obj3 instanceof byte[]) {
            return ((byte[]) obj3).length;
        }
        throw new IllegalStateException("LruCache does not have a sizeOf implementation for: ".concat(String.valueOf(obj3)));
    }
}
