package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
final class ah extends gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f19621a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(ai aiVar, int i7) {
        super(i7);
        this.f19621a = aiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final int a() {
        ai aiVar = this.f19621a;
        return aiVar.f19624c - aiVar.f19623b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final Object b(int i7) {
        ai aiVar = this.f19621a;
        return aiVar.f19622a.get(aiVar.f19623b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void c(int i7, Object obj) {
        this.f19621a.add(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final void d(int i7) {
        this.f19621a.remove(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void e(int i7, Object obj) {
        this.f19621a.set(i7, obj);
    }
}
