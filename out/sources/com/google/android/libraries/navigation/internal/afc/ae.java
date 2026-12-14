package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
final class ae extends ho {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final la f19618a;

    public ae(la laVar) {
        super(0);
        this.f19618a = laVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new ae(this.f19618a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final Object c(int i7) {
        return this.f19618a.get(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ho
    protected final int d() {
        return this.f19618a.size();
    }

    public ae(la laVar, int i7, int i8) {
        super(i7, i8);
        this.f19618a = laVar;
    }
}
