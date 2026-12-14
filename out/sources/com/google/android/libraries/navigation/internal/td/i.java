package com.google.android.libraries.navigation.internal.td;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f36477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f36481e;

    @Override // com.google.android.libraries.navigation.internal.td.s
    public final t a() {
        if (this.f36481e == 15) {
            return new j(this.f36477a, this.f36478b, this.f36479c, this.f36480d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f36481e & 1) == 0) {
            sb.append(" top");
        }
        if ((this.f36481e & 2) == 0) {
            sb.append(" start");
        }
        if ((this.f36481e & 4) == 0) {
            sb.append(" bottom");
        }
        if ((this.f36481e & 8) == 0) {
            sb.append(" end");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.td.s
    public final void b(int i7) {
        this.f36479c = i7;
        this.f36481e = (byte) (this.f36481e | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.td.s
    public final void c(int i7) {
        this.f36480d = i7;
        this.f36481e = (byte) (this.f36481e | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.td.s
    public final void d(int i7) {
        this.f36478b = i7;
        this.f36481e = (byte) (this.f36481e | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.td.s
    public final void e(int i7) {
        this.f36477a = i7;
        this.f36481e = (byte) (this.f36481e | 1);
    }
}
