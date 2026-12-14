package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class aw extends d.i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private bh f42318a;

    public aw(bh bhVar) {
        this.f42318a = bhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        bh bhVar = this.f42318a;
        if (bhVar != null) {
            return com.google.android.libraries.navigation.internal.b.b.n(bhVar, "delegate=[", "]");
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        this.f42318a = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bh bhVar = this.f42318a;
        if (bhVar != null) {
            aC(bhVar);
        }
    }
}
