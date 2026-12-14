package com.google.android.libraries.navigation.internal.kq;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends aa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27697b;

    public ab(int i7, int i8) {
        super(i7);
        this.f27697b = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.aa, com.google.android.libraries.navigation.internal.kq.x
    public final long a(long j7) {
        return super.a(Math.max(Math.min(j7, this.f27697b), 0L));
    }

    @Override // com.google.android.libraries.navigation.internal.kq.aa
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ab) && this.f27696a == ((ab) obj).f27696a;
    }
}
