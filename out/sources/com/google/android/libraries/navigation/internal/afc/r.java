package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
final class r extends gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s f20104a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, int i7) {
        super(i7);
        this.f20104a = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final int a() {
        s sVar = this.f20104a;
        return sVar.f20107c - sVar.f20106b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final Object b(int i7) {
        s sVar = this.f20104a;
        return sVar.f20105a.get(sVar.f20106b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void c(int i7, Object obj) {
        this.f20104a.add(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final void d(int i7) {
        this.f20104a.remove(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void e(int i7, Object obj) {
        this.f20104a.set(i7, obj);
    }
}
