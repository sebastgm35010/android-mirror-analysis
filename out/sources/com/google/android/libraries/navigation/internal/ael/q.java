package com.google.android.libraries.navigation.internal.ael;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f18192a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile k f18193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Object f18194c = f18192a;

    private q(k kVar) {
        this.f18193b = kVar;
    }

    public static k b(k kVar) {
        return ((kVar instanceof q) || (kVar instanceof e)) ? kVar : new q(kVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final Object a() {
        Object obj = this.f18194c;
        if (obj != f18192a) {
            return obj;
        }
        k kVar = this.f18193b;
        if (kVar == null) {
            return this.f18194c;
        }
        Object objA = kVar.a();
        this.f18194c = objA;
        this.f18193b = null;
        return objA;
    }
}
