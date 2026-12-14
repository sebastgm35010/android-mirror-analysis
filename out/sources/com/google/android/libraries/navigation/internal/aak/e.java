package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final double[] f7528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final List f7529b;

    public e(@NonNull double[] dArr, @NonNull List list) {
        this.f7528a = dArr;
        this.f7529b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Arrays.equals(this.f7528a, eVar.f7528a) && com.google.android.libraries.navigation.internal.aad.r.a(this.f7529b, eVar.f7529b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f7528a)), this.f7529b});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("coords", Arrays.toString(this.f7528a));
        ajVarF.g("lineEndIndices", this.f7529b);
        return ajVarF.toString();
    }
}
