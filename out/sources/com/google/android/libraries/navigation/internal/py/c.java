package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ps.bx;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bx f32977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hb.b f32978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final an f32980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f32981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f32982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f32983g;

    public c(an anVar, bx bxVar, String str, boolean z6, o oVar, com.google.android.libraries.navigation.internal.hb.b bVar, int i7) {
        this.f32980d = anVar;
        this.f32977a = bxVar;
        this.f32981e = str;
        this.f32982f = z6;
        this.f32983g = oVar;
        this.f32978b = bVar;
        if (i7 == 0) {
            throw new NullPointerException("Null requestPriority");
        }
        this.f32979c = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.py.z
    public final com.google.android.libraries.navigation.internal.hb.b a() {
        return this.f32978b;
    }

    @Override // com.google.android.libraries.navigation.internal.py.z
    public final bx b() {
        return this.f32977a;
    }

    @Override // com.google.android.libraries.navigation.internal.py.z
    public final o c() {
        return this.f32983g;
    }

    @Override // com.google.android.libraries.navigation.internal.py.z
    public final an d() {
        return this.f32980d;
    }

    @Override // com.google.android.libraries.navigation.internal.py.z
    public final String e() {
        return this.f32981e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f32980d.equals(zVar.d()) && this.f32977a.equals(zVar.b()) && this.f32981e.equals(zVar.e()) && this.f32982f == zVar.f() && this.f32983g.equals(zVar.c()) && this.f32978b.equals(zVar.a()) && this.f32979c == zVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.py.z
    public final boolean f() {
        return this.f32982f;
    }

    @Override // com.google.android.libraries.navigation.internal.py.z
    public final int g() {
        return this.f32979c;
    }

    public final int hashCode() {
        return ((((((((((((this.f32980d.hashCode() ^ 1000003) * 1000003) ^ this.f32977a.hashCode()) * 1000003) ^ this.f32981e.hashCode()) * 1000003) ^ (true != this.f32982f ? 1237 : 1231)) * 1000003) ^ this.f32983g.hashCode()) * 1000003) ^ this.f32978b.hashCode()) * 1000003) ^ com.google.android.libraries.navigation.internal.go.h.b(this.f32979c);
    }
}
