package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class bf extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3711a = 4;

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        bg[] bgVarArr = new bg[this.f3711a];
        for (int i7 = 0; i7 < this.f3711a; i7++) {
            bgVarArr[i7] = new bg();
        }
        return bgVarArr;
    }
}
