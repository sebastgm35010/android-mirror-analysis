package com.google.android.libraries.navigation.internal.ry;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ir.l;
import com.google.android.libraries.navigation.internal.rw.i;
import com.google.android.libraries.navigation.internal.rw.p;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f34849e;

    public d(int i7, Class cls, b bVar, ap apVar) {
        super(cls, bVar, apVar);
        this.f34849e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f34849e;
        if (i7 == 0) {
            b bVar = (b) this.f26733b;
            bVar.f34836a.f35852d = ((com.google.android.libraries.navigation.internal.dd.d) aVar).f22431a;
            bVar.f();
            return;
        }
        if (i7 != 1) {
            ((b) this.f26733b).f34837b.c(((i) aVar).f34822a);
            return;
        }
        b bVar2 = (b) this.f26733b;
        p pVar = (p) aVar;
        if (bVar2.f34838c.a().a()) {
            return;
        }
        bVar2.f34839d.a(bVar2.f34837b, pVar.f34828a).f();
    }
}
