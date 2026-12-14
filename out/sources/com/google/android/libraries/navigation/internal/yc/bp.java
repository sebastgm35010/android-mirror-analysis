package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class bp {
    static StringBuilder a(int i7) {
        bo.d(i7, "size");
        return new StringBuilder((int) Math.min(((long) i7) * 8, TwinSpaceCacheUtils.STORAGE_UNIT_G));
    }

    public static boolean b(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    static boolean c(Collection collection, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static boolean d(Collection collection, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        try {
            return collection.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
