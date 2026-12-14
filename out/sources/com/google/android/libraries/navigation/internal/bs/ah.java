package com.google.android.libraries.navigation.internal.bs;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20914c;

    public ah(int i7, int i8, boolean z6) {
        this.f20912a = i7;
        this.f20913b = i8;
        this.f20914c = z6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ah) {
            ah ahVar = (ah) obj;
            if (this.f20912a == ahVar.f20912a && this.f20913b == ahVar.f20913b && this.f20914c == ahVar.f20914c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20912a), Integer.valueOf(this.f20913b), Boolean.valueOf(this.f20914c)});
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.ya.al.b(this).c("distanceFromStartMeters", this.f20912a).c("etaSeconds", this.f20913b).e("generatedFromTrafficData", this.f20914c).toString();
    }
}
