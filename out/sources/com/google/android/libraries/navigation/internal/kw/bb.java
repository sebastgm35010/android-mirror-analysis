package com.google.android.libraries.navigation.internal.kw;

/* JADX INFO: loaded from: classes4.dex */
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bd f28018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bd f28019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public aq f28020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ku.d[] f28021d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f28024g = new Runnable() { // from class: com.google.android.libraries.navigation.internal.kw.ay
        @Override // java.lang.Runnable
        public final void run() {
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28022e = true;

    public final bc a() {
        com.google.android.libraries.navigation.internal.kz.ba.b(this.f28018a != null, "Must set register function");
        com.google.android.libraries.navigation.internal.kz.ba.b(this.f28019b != null, "Must set unregister function");
        com.google.android.libraries.navigation.internal.kz.ba.b(this.f28020c != null, "Must set holder");
        ao aoVar = this.f28020c.f27994b;
        com.google.android.libraries.navigation.internal.kz.ba.k(aoVar, "Key must not be null");
        return new bc(new az(this, this.f28020c, this.f28021d, this.f28022e, this.f28023f), new ba(this, aoVar), this.f28024g);
    }
}
