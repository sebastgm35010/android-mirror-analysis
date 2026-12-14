package com.google.android.libraries.navigation.internal.fv;

import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24524a = "cache-trimmed";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24525b;

    public a(String str, String str2) {
        if (str2 != null && str2.length() > 80) {
            str2 = String.valueOf(str2.substring(0, 80)).concat("...");
        }
        this.f24525b = str2;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e, com.google.android.libraries.navigation.internal.it.a
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        f fVar = new f("tombstone");
        fVar.n("deletedEvent", this.f24524a);
        return fVar.k("extra", this.f24525b);
    }

    public final String toString() {
        String strConcat = this.f24525b != null ? "" : " : ".concat(BuildConfig.TRAVIS);
        return "Tombstone[" + this.f24524a + strConcat + "]";
    }
}
