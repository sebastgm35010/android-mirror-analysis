package com.google.android.libraries.navigation.internal.wu;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ls.l f39091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39092b;

    public h(com.google.android.libraries.navigation.internal.ls.l experimentToken, String configPackageName) {
        Intrinsics.j(experimentToken, "experimentToken");
        Intrinsics.j(configPackageName, "configPackageName");
        this.f39091a = experimentToken;
        this.f39092b = configPackageName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f39091a, hVar.f39091a) && Intrinsics.e(this.f39092b, hVar.f39092b);
    }

    public final int hashCode() {
        return (this.f39091a.hashCode() * 31) + this.f39092b.hashCode();
    }

    public final String toString() {
        return "ExperimentTokenData(experimentToken=" + this.f39091a + ", configPackageName=" + this.f39092b + ")";
    }
}
