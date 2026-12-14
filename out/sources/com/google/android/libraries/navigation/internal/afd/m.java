package com.google.android.libraries.navigation.internal.afd;

/* JADX INFO: loaded from: classes4.dex */
final class m extends bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f20151a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(nVar.f20140b);
        this.f20151a = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.bb
    protected final int a() {
        return this.f20151a.f20141c;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az
    protected final /* bridge */ /* synthetic */ ay b(int i7, int i8) {
        return new m(this.f20151a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az
    protected final short c(int i7) {
        return this.f20151a.f20152d.f20153a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az
    /* JADX INFO: renamed from: e */
    public final void forEachRemaining(ag agVar) {
        int iG = g();
        while (true) {
            int i7 = this.f20124b;
            if (i7 >= iG) {
                return;
            }
            short[] sArr = this.f20151a.f20152d.f20153a;
            this.f20124b = i7 + 1;
            agVar.d(sArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az
    /* JADX INFO: renamed from: f */
    public final boolean tryAdvance(ag agVar) {
        if (this.f20124b >= g()) {
            return false;
        }
        short[] sArr = this.f20151a.f20152d.f20153a;
        int i7 = this.f20124b;
        this.f20124b = i7 + 1;
        agVar.d(sArr[i7]);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        forEachRemaining((ag) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        return tryAdvance((ag) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(n nVar, int i7, int i8) {
        super(i7, i8);
        this.f20151a = nVar;
    }
}
