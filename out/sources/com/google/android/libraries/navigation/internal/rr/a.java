package com.google.android.libraries.navigation.internal.rr;

/* JADX INFO: loaded from: classes4.dex */
final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f34731a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f34733d;

    public a(e eVar, float f7, int i7, Integer num) {
        this(eVar, (int) f7, i7, num);
    }

    @Override // com.google.android.libraries.navigation.internal.rr.b
    protected final String a(int i7) {
        Integer num = this.f34733d;
        if (num != null) {
            return this.f34731a.f34739b.getResources().getQuantityString(this.f34732c, num.intValue(), String.valueOf(num));
        }
        e eVar = this.f34731a;
        return eVar.f34739b.getString(this.f34732c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, int i7, int i8, Integer num) {
        super(i7);
        this.f34731a = eVar;
        this.f34732c = i8;
        this.f34733d = num;
    }
}
