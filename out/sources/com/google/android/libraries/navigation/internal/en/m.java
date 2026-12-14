package com.google.android.libraries.navigation.internal.en;

import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m {
    static {
        b().c();
    }

    public static l b() {
        a aVar = new a();
        aVar.b(new p[0]);
        return aVar;
    }

    public abstract er a();

    /* JADX WARN: Multi-variable type inference failed */
    public final String c(int i7) {
        er erVarA = a();
        if (erVarA == null || erVarA.isEmpty()) {
            return null;
        }
        int i8 = i7 != 1 ? 3 : 4;
        int size = erVarA.size();
        int i9 = 0;
        while (i9 < size) {
            p pVar = (p) erVarA.get(i9);
            i9++;
            if (pVar.a() == i8) {
                return pVar.e();
            }
        }
        return ((p) erVarA.get(0)).e();
    }
}
