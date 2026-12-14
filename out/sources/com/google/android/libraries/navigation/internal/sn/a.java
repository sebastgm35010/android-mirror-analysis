package com.google.android.libraries.navigation.internal.sn;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35843a;

    protected a() {
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public long a() {
        return Long.MAX_VALUE;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final void b() {
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean c() {
        return this.f35843a;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public boolean d() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final void e() {
        this.f35843a = true;
    }
}
