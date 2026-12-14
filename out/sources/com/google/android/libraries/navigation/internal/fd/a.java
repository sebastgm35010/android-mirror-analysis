package com.google.android.libraries.navigation.internal.fd;

import com.google.android.libraries.navigation.internal.kb.j;
import com.google.android.libraries.navigation.internal.kd.aj;
import com.google.android.libraries.navigation.internal.qh.e;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f24367a;

    public a(com.google.android.libraries.navigation.internal.kc.a aVar) {
        this.f24367a = aVar;
    }

    public final void a(int i7, int i8) {
        int i9 = i7 - 1;
        if (i9 == 3) {
            ((j) this.f24367a.a(aj.f27372d)).b(i8);
            return;
        }
        if (i9 == 4) {
            ((j) this.f24367a.a(aj.f27373e)).b(i8);
            return;
        }
        if (i9 == 5) {
            ((j) this.f24367a.a(aj.f27374f)).b(i8);
        } else if (i9 != 6) {
            ((j) this.f24367a.a(aj.f27376h)).b(i8);
        } else {
            ((j) this.f24367a.a(aj.f27375g)).b(i8);
        }
    }
}
