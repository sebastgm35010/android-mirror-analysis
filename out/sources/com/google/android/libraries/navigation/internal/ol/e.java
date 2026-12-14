package com.google.android.libraries.navigation.internal.ol;

import androidx.core.math.MathUtils;
import com.google.android.libraries.navigation.internal.ya.al;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f30068a = new e(0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f30069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f30070c;

    public e(float f7, float f8) {
        this.f30069b = f7;
        this.f30070c = f8;
    }

    public static e c(float f7, float f8, float f9, float f10) {
        return new e(((f7 + f7) / f9) - 1.0f, ((f8 + f8) / f10) - 1.0f);
    }

    public static e e(e eVar) {
        float f7 = eVar.f30069b;
        float fClamp = Float.isNaN(f7) ? 0.0f : MathUtils.clamp(f7, -1.0f, 1.0f);
        float f8 = eVar.f30070c;
        float fClamp2 = Float.isNaN(f8) ? 0.0f : MathUtils.clamp(f8, -1.0f, 1.0f);
        return (Float.floatToIntBits(fClamp) == Float.floatToIntBits(eVar.f30069b) && Float.floatToIntBits(fClamp2) == Float.floatToIntBits(eVar.f30070c)) ? eVar : new e(fClamp, fClamp2);
    }

    public final float a() {
        return (this.f30069b + 1.0f) / 2.0f;
    }

    public final float b() {
        return (this.f30070c + 1.0f) / 2.0f;
    }

    public final e d(e eVar, float f7) {
        float f8 = eVar.f30069b;
        float f9 = this.f30069b;
        float f10 = eVar.f30070c;
        float f11 = this.f30070c;
        return new e(f9 + ((f8 - f9) * f7), f11 + ((f10 - f11) * f7));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (Float.floatToIntBits(this.f30069b) == Float.floatToIntBits(eVar.f30069b) && Float.floatToIntBits(this.f30070c) == Float.floatToIntBits(eVar.f30070c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f30069b), Float.valueOf(this.f30070c)});
    }

    public final String toString() {
        return al.b(this).b("x", this.f30069b).b("y", this.f30070c).toString();
    }
}
