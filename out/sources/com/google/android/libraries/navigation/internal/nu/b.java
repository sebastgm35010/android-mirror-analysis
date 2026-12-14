package com.google.android.libraries.navigation.internal.nu;

import android.graphics.Bitmap;
import com.google.android.libraries.navigation.internal.ace.hz;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hz f29478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bitmap f29479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap f29480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bitmap f29481d;

    public b(hz hzVar, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        if (hzVar == null) {
            throw new NullPointerException("Null strokeStyle");
        }
        this.f29478a = hzVar;
        this.f29479b = bitmap;
        this.f29480c = bitmap2;
        this.f29481d = bitmap3;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.f
    public final Bitmap a() {
        return this.f29481d;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.f
    public final Bitmap b() {
        return this.f29479b;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.f
    public final Bitmap c() {
        return this.f29480c;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.f
    public final hz d() {
        return this.f29478a;
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f29478a.equals(fVar.d()) && ((bitmap = this.f29479b) != null ? bitmap.equals(fVar.b()) : fVar.b() == null) && ((bitmap2 = this.f29480c) != null ? bitmap2.equals(fVar.c()) : fVar.c() == null) && ((bitmap3 = this.f29481d) != null ? bitmap3.equals(fVar.a()) : fVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        hz hzVar = this.f29478a;
        if (hzVar.G()) {
            iN = hzVar.n();
        } else {
            int iN2 = hzVar.ak;
            if (iN2 == 0) {
                iN2 = hzVar.n();
                hzVar.ak = iN2;
            }
            iN = iN2;
        }
        Bitmap bitmap = this.f29479b;
        int iHashCode = bitmap == null ? 0 : bitmap.hashCode();
        int i7 = iN ^ 1000003;
        Bitmap bitmap2 = this.f29480c;
        int iHashCode2 = ((((i7 * 1000003) ^ iHashCode) * 1000003) ^ (bitmap2 == null ? 0 : bitmap2.hashCode())) * 1000003;
        Bitmap bitmap3 = this.f29481d;
        return iHashCode2 ^ (bitmap3 != null ? bitmap3.hashCode() : 0);
    }

    public final String toString() {
        Bitmap bitmap = this.f29481d;
        Bitmap bitmap2 = this.f29480c;
        Bitmap bitmap3 = this.f29479b;
        return "BitmapLineDefinition{strokeStyle=" + this.f29478a.toString() + ", lineBitmap=" + String.valueOf(bitmap3) + ", startCapBitmap=" + String.valueOf(bitmap2) + ", endCapBitmap=" + String.valueOf(bitmap) + "}";
    }
}
