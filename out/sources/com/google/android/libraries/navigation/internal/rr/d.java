package com.google.android.libraries.navigation.internal.rr;

/* JADX INFO: loaded from: classes4.dex */
final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f34735a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f34736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34737d;

    public d(e eVar, int i7) {
        this(eVar, 2092, i7, 1609.344f);
    }

    @Override // com.google.android.libraries.navigation.internal.rr.b
    protected final String a(int i7) {
        int iRound = Math.round(i7 / this.f34736c);
        return this.f34735a.f34739b.getResources().getQuantityString(this.f34737d, iRound, Integer.valueOf(iRound));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, int i7, int i8, float f7) {
        super(i7);
        this.f34735a = eVar;
        this.f34736c = f7;
        this.f34737d = i8;
    }
}
