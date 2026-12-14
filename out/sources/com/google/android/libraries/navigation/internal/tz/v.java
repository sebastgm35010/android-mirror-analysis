package com.google.android.libraries.navigation.internal.tz;

/* JADX INFO: loaded from: classes4.dex */
final class v implements com.google.android.libraries.navigation.internal.rp.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f37195a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y f37196b;

    public v(y yVar) {
        this.f37196b = yVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.c
    public final void a(long j7) {
        y yVar = this.f37196b;
        if (yVar.f37211l) {
            return;
        }
        long jH = yVar.h(yVar.f37219u);
        if (j7 != -1) {
            jH = Math.max(j7, jH);
            this.f37196b.d();
            this.f37195a = true;
        }
        this.f37196b.f37218s.f(jH);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.c
    public final void b(int i7) {
        com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d interfaceC0118d;
        y yVar = this.f37196b;
        if (yVar.f37211l) {
            return;
        }
        yVar.f37218s.h();
        if (((i7 == com.google.android.libraries.navigation.internal.rp.b.f34662b && !this.f37195a) || i7 == com.google.android.libraries.navigation.internal.rp.b.f34661a) && !this.f37196b.f37218s.i()) {
            y yVar2 = this.f37196b;
            yVar2.f37218s.f(yVar2.h(yVar2.f37219u));
        }
        if (this.f37195a) {
            int[] iArr = x.f37198a;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            int i9 = iArr[i8];
        }
        y yVar3 = this.f37196b;
        yVar3.f37220v = true;
        if (!yVar3.f37218s.h() || (interfaceC0118d = this.f37196b.f37215p) == null) {
            return;
        }
        interfaceC0118d.a();
    }
}
