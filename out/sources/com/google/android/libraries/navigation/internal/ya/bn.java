package com.google.android.libraries.navigation.internal.ya;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f39504a = new HashSet();

    final bo a() {
        return new bo(this.f39504a);
    }

    final void b(int i7) {
        this.f39504a.add(Integer.valueOf(i7));
    }

    final void c(int i7, int i8) {
        while (i7 <= i8) {
            this.f39504a.add(Integer.valueOf(i7));
            i7++;
        }
    }

    final void d(bo boVar) {
        for (Integer num : boVar.f39506b) {
            num.intValue();
            this.f39504a.add(num);
        }
    }
}
