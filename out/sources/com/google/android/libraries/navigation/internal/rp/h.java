package com.google.android.libraries.navigation.internal.rp;

/* JADX INFO: loaded from: classes4.dex */
final class h extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f34680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f34683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f34684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f34686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f34687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f34688i;

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final f a() {
        int i7;
        l lVar;
        int i8;
        if (this.f34686g == 31 && (i7 = this.f34687h) != 0 && (lVar = this.f34683d) != null && (i8 = this.f34688i) != 0) {
            return new i(i7, this.f34680a, this.f34681b, this.f34682c, lVar, this.f34684e, this.f34685f, i8);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f34687h == 0) {
            sb.append(" audioStateWhenPlaying");
        }
        if ((this.f34686g & 1) == 0) {
            sb.append(" alwaysUseTts");
        }
        if ((this.f34686g & 2) == 0) {
            sb.append(" allowRepetition");
        }
        if ((this.f34686g & 4) == 0) {
            sb.append(" allowDucking");
        }
        if (this.f34683d == null) {
            sb.append(" minMuteLevel");
        }
        if ((this.f34686g & 8) == 0) {
            sb.append(" synthesisTimeoutMs");
        }
        if ((this.f34686g & 16) == 0) {
            sb.append(" keepPlayingOnStopNavigation");
        }
        if (this.f34688i == 0) {
            sb.append(" focusContext");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void b(boolean z6) {
        this.f34682c = z6;
        this.f34686g = (byte) (this.f34686g | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void c(boolean z6) {
        this.f34681b = z6;
        this.f34686g = (byte) (this.f34686g | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void d(boolean z6) {
        this.f34680a = z6;
        this.f34686g = (byte) (this.f34686g | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void e(int i7) {
        this.f34687h = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void f(int i7) {
        this.f34688i = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void g(boolean z6) {
        this.f34685f = z6;
        this.f34686g = (byte) (this.f34686g | 16);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void h(l lVar) {
        if (lVar == null) {
            throw new NullPointerException("Null minMuteLevel");
        }
        this.f34683d = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.e
    public final void i(int i7) {
        this.f34684e = i7;
        this.f34686g = (byte) (this.f34686g | 8);
    }
}
