package com.google.android.libraries.navigation.internal.mk;

/* JADX INFO: loaded from: classes4.dex */
public final class bl {
    static final void a(bx bxVar, cx cxVar, int i7) {
        int i8 = 0;
        while (true) {
            bw[] bwVarArr = bxVar.f28805b;
            if (i8 >= bwVarArr.length) {
                return;
            }
            bwVarArr[i8].d(i7 == 4 ? cxVar : null);
            i8++;
        }
    }

    static final void b(bx bxVar, cx cxVar, cs csVar, int i7) {
        int i8 = 0;
        while (true) {
            bw[] bwVarArr = bxVar.f28805b;
            if (i8 >= bwVarArr.length) {
                return;
            }
            bw bwVar = bwVarArr[i8];
            if (i7 != 3 || bwVar.c()) {
                try {
                    bwVar.b(cxVar, csVar, i7 == 1);
                } catch (Exception e7) {
                    for (Throwable cause = e7; cause != null; cause = cause.getCause()) {
                    }
                    com.google.android.libraries.navigation.internal.mn.b bVarA = com.google.android.libraries.navigation.internal.mn.b.a(e7, bwVar, csVar);
                    bVarA.setStackTrace(e7.getStackTrace());
                    throw bVarA;
                }
            }
            i8++;
        }
    }
}
