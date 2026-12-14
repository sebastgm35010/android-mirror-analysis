package com.google.android.libraries.navigation.internal.aar;

import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8259b;

    public j(@NonNull String str, float f7) {
        s.k(str, "text");
        this.f8258a = str;
        this.f8259b = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return r.a(this.f8258a, jVar.f8258a) && r.a(Float.valueOf(this.f8259b), Float.valueOf(jVar.f8259b));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8258a, Float.valueOf(this.f8259b)});
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("text", this.f8258a);
        return ajVarF.b("bearingDeg", this.f8259b).toString();
    }
}
