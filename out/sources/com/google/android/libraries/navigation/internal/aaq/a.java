package com.google.android.libraries.navigation.internal.aaq;

import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.aad.aj;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f8032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8035d;

    public a(@NonNull String str, int i7, int i8, int i9) {
        this.f8032a = str;
        this.f8033b = i7;
        com.google.android.libraries.navigation.internal.aad.s.a(i7 != 0, "glHandle");
        this.f8034c = i8;
        this.f8035d = i9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f8032a, aVar.f8032a) && com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f8033b), Integer.valueOf(aVar.f8033b)) && com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f8034c), Integer.valueOf(aVar.f8034c)) && com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f8035d), Integer.valueOf(aVar.f8035d));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8032a, Integer.valueOf(this.f8033b), Integer.valueOf(this.f8034c), Integer.valueOf(this.f8035d)});
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("glShaderVariableName", this.f8032a);
        return ajVarF.c("glHandle", this.f8033b).c("glType", this.f8034c).c("glSize", this.f8035d).toString();
    }
}
