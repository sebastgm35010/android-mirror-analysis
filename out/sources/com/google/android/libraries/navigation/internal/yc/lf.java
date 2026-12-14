package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class lf {
    public static Object[] a(Collection collection, Object[] objArr) {
        int size = collection.size();
        if (objArr.length < size) {
            objArr = ll.a(objArr, size);
        }
        Iterator it = collection.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            objArr[i7] = it.next();
            i7++;
        }
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    static void b(Object obj, int i7) {
        if (obj == null) {
            throw new NullPointerException(com.google.android.libraries.navigation.internal.b.b.b(i7, "at index "));
        }
    }

    static void c(Object... objArr) {
        d(objArr, objArr.length);
    }

    static void d(Object[] objArr, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            b(objArr[i8], i8);
        }
    }
}
