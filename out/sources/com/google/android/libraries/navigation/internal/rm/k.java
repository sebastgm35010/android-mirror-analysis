package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.wf.fe;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f34182e;

    public k(int i7, Class cls, i iVar, ap apVar) {
        super(cls, iVar, apVar);
        this.f34182e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (this.f34182e == 0) {
            ((i) this.f26733b).a();
            return;
        }
        fe feVar = ((i) this.f26733b).f34155a.f34178w;
        if (feVar != null) {
            feVar.a();
        }
    }
}
