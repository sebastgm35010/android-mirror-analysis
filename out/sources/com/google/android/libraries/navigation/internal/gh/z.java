package com.google.android.libraries.navigation.internal.gh;

import com.google.android.libraries.navigation.internal.ya.al;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f24961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f24963e;

    private final Object[] b() {
        return new Object[]{Long.valueOf(this.f24959a), Long.valueOf(this.f24960b), Long.valueOf(this.f24961c), Long.valueOf(this.f24962d), Long.valueOf(this.f24963e)};
    }

    final void a(z zVar) {
        this.f24959a += zVar.f24959a;
        this.f24960b += zVar.f24960b;
        this.f24961c += zVar.f24961c;
        this.f24962d += zVar.f24962d;
        this.f24963e += zVar.f24963e;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && Arrays.deepEquals(b(), ((z) obj).b());
    }

    public final int hashCode() {
        return Arrays.hashCode(b());
    }

    public final String toString() {
        return al.b(this).d("receivedBytes", this.f24959a).d("sentBytes", this.f24960b).d("sentCompressedBytes", this.f24961c).d("sentGmmMessages", this.f24962d).d("sentCompressedGmmMessages", this.f24963e).toString();
    }
}
