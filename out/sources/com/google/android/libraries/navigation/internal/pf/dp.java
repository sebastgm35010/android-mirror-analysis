package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dp implements com.google.android.libraries.navigation.internal.pj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f31720a;

    public /* synthetic */ dp(boolean z6) {
        this.f31720a = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.pj.f
    public final com.google.android.libraries.navigation.internal.pj.e a(Object obj, Object obj2) {
        int i7 = ec.f31746g;
        if (this.f31720a) {
            return com.google.android.libraries.navigation.internal.pj.e.IGNORE;
        }
        com.google.android.libraries.navigation.internal.pj.d dVar = (com.google.android.libraries.navigation.internal.pj.d) obj;
        com.google.android.libraries.navigation.internal.pj.d dVar2 = (com.google.android.libraries.navigation.internal.pj.d) obj2;
        return dVar.f31925a.equals(dVar2.f31925a) ? com.google.android.libraries.navigation.internal.pj.e.IGNORE : ec.d(dVar, dVar2);
    }
}
