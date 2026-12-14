package com.google.android.libraries.navigation.internal.pf;

import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;

/* JADX INFO: loaded from: classes4.dex */
final class q extends dw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f31824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f31825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f31829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f31830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f31831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f31832i;

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final dx a() {
        if (this.f31825b == -1) {
            return new r(this.f31826c, this.f31827d, this.f31828e, this.f31829f, this.f31830g, this.f31831h, this.f31832i, this.f31824a);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f31825b & 1) == 0) {
            sb.append(" totalLabelCount");
        }
        if ((this.f31825b & 2) == 0) {
            sb.append(" totalCalloutCount");
        }
        if ((this.f31825b & 4) == 0) {
            sb.append(" addedLabelCount");
        }
        if ((this.f31825b & 8) == 0) {
            sb.append(" updatedLabelCount");
        }
        if ((this.f31825b & 16) == 0) {
            sb.append(" removedLabelCount");
        }
        if ((this.f31825b & 32) == 0) {
            sb.append(" placeableLabelsCount");
        }
        if ((this.f31825b & SignedBytes.MAX_POWER_OF_TWO) == 0) {
            sb.append(" passStartTimeMillis");
        }
        if ((this.f31825b & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
            sb.append(" passEndTimeMillis");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final void b(int i7) {
        this.f31828e = i7;
        this.f31825b = (byte) (this.f31825b | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final void c(long j7) {
        this.f31832i = j7;
        this.f31825b = (byte) (this.f31825b | SignedBytes.MAX_POWER_OF_TWO);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final void d(int i7) {
        this.f31831h = i7;
        this.f31825b = (byte) (this.f31825b | 32);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final void e(int i7) {
        this.f31830g = i7;
        this.f31825b = (byte) (this.f31825b | 16);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final void f(int i7) {
        this.f31827d = i7;
        this.f31825b = (byte) (this.f31825b | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final void g(int i7) {
        this.f31826c = i7;
        this.f31825b = (byte) (this.f31825b | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dw
    public final void h(int i7) {
        this.f31829f = i7;
        this.f31825b = (byte) (this.f31825b | 8);
    }
}
