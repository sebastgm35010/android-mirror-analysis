package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
final class m {
    public static Collection a(Collection collection) {
        ArrayList arrayListB = ht.b(collection);
        int size = arrayListB.size();
        for (int i7 = 0; i7 < size; i7++) {
            ar.r(arrayListB.get(i7), "this list cannot contain null");
        }
        return arrayListB;
    }
}
