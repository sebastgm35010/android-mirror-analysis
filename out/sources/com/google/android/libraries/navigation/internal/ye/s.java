package com.google.android.libraries.navigation.internal.ye;

import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
final class s extends t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f40296d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40298f = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f40294b = ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f40295c = bc.aB;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f40297e = "PG";

    public s(int i7) {
        this.f40296d = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final int a() {
        return (char) this.f40296d;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final String b() {
        return this.f40294b.replace('/', '.');
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final String c() {
        return this.f40297e;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final String d() {
        return this.f40295c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f40295c.equals(sVar.f40295c) && this.f40296d == sVar.f40296d && b().equals(sVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.f40298f;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = ((this.f40295c.hashCode() + 4867) * 31) + this.f40296d;
        this.f40298f = iHashCode;
        return iHashCode;
    }
}
