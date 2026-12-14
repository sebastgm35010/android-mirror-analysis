package com.google.android.libraries.navigation.internal.aex;

/* JADX INFO: loaded from: classes4.dex */
final class n extends bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f18951a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(oVar.f18939b);
        this.f18951a = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be
    protected final byte a(int i7) {
        return this.f18951a.f18952d.f18953a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aex.bg
    protected final int b() {
        return this.f18951a.f18940c;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be
    protected final /* bridge */ /* synthetic */ bd c(int i7, int i8) {
        return new n(this.f18951a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be
    /* JADX INFO: renamed from: e */
    public final void forEachRemaining(ah ahVar) {
        int iG = g();
        while (true) {
            int i7 = this.f18924b;
            if (i7 >= iG) {
                return;
            }
            byte[] bArr = this.f18951a.f18952d.f18953a;
            this.f18924b = i7 + 1;
            ahVar.c(bArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be
    /* JADX INFO: renamed from: f */
    public final boolean tryAdvance(ah ahVar) {
        if (this.f18924b >= g()) {
            return false;
        }
        byte[] bArr = this.f18951a.f18952d.f18953a;
        int i7 = this.f18924b;
        this.f18924b = i7 + 1;
        ahVar.c(bArr[i7]);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        forEachRemaining((ah) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        return tryAdvance((ah) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private n(o oVar, int i7, int i8) {
        super(i7, i8);
        this.f18951a = oVar;
    }
}
