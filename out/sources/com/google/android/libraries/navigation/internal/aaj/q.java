package com.google.android.libraries.navigation.internal.aaj;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class q implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        n nVar = (n) obj;
        n nVar2 = (n) obj2;
        if (com.google.android.libraries.navigation.internal.aeo.d.d()) {
            if (nVar == null && nVar2 == null) {
                return 0;
            }
            if (nVar == null) {
                return -1;
            }
            if (nVar2 == null) {
                return 1;
            }
        }
        return Float.compare(nVar.a(), nVar2.a());
    }
}
