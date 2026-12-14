package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.kb.j;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.kd.ag;

/* JADX INFO: loaded from: classes4.dex */
final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ am f23000a;

    public al(am amVar) {
        this.f23000a = amVar;
    }

    public final void a(int i7, int i8, float f7, float f8, boolean z6) {
        this.f23000a.f23002b.a(new ai(i7, i8, Math.max(0.0f, f7), Math.max(0.0f, f8), z6));
        long jD = this.f23000a.f23004d.d();
        am amVar = this.f23000a;
        a aVar = amVar.f23003c;
        if (aVar != null && jD - amVar.f23008h < 1300000000) {
            ((j) aVar.a(ag.f27341k)).b(24);
        }
        this.f23000a.b();
    }
}
