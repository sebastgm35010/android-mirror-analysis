package com.google.android.libraries.navigation.internal.aaq;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8078a = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final er f8080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final int[] f8082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final d f8083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final b f8084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f8085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f8086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f8087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f8088k;

    @VisibleForTesting
    public h(int i7, @NonNull er erVar, @NonNull d dVar, @NonNull b bVar) {
        com.google.android.libraries.navigation.internal.aad.s.b(i7 >= 0, "illegal zoomLevel: %s", Integer.valueOf(i7));
        this.f8079b = i7;
        com.google.android.libraries.navigation.internal.aad.s.k(erVar, "keys");
        this.f8080c = erVar;
        com.google.android.libraries.navigation.internal.aad.s.a(!erVar.isEmpty(), "keys.isEmpty()");
        com.google.android.libraries.navigation.internal.aad.s.i(200.0f, "defaultRadiusM != NaN");
        this.f8081d = 200.0f;
        com.google.android.libraries.navigation.internal.aad.s.a(true, "defaultRadiusM > 0");
        com.google.android.libraries.navigation.internal.aad.s.b(true, "Illegal mesh size %s", 32);
        this.f8082e = new int[erVar.size()];
        com.google.android.libraries.navigation.internal.aad.s.k(dVar, "glTileFactory");
        this.f8083f = dVar;
        this.f8084g = bVar;
        synchronized (this) {
            this.f8085h = null;
            this.f8086i = null;
            this.f8087j = null;
            this.f8088k = null;
        }
    }

    public final g a(@NonNull com.google.android.libraries.navigation.internal.aar.e eVar) {
        if (b()) {
            return (g) this.f8085h.get(eVar);
        }
        return null;
    }

    public final boolean b() {
        return this.f8085h != null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f8080c, ((h) obj).f8080c);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8080c});
    }

    public final String toString() {
        return aj.f(this).c("zoomLevel", this.f8079b).e("meshes", this.f8085h != null).toString();
    }
}
