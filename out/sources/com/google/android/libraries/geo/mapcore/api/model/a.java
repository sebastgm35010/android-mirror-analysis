package com.google.android.libraries.geo.mapcore.api.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f3614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f3615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f3616c;

    public a(z zVar, z zVar2, List list) {
        this.f3614a = zVar;
        this.f3615b = zVar2;
        this.f3616c = list;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.al
    public final z a() {
        return this.f3615b;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.al
    public final z b() {
        return this.f3614a;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.al
    public final List c() {
        return this.f3616c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof al) {
            al alVar = (al) obj;
            if (this.f3614a.equals(alVar.b()) && this.f3615b.equals(alVar.a()) && this.f3616c.equals(alVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3614a.hashCode() ^ 1000003) * 1000003) ^ this.f3615b.hashCode()) * 1000003) ^ this.f3616c.hashCode();
    }

    public final String toString() {
        List list = this.f3616c;
        z zVar = this.f3615b;
        return "DaisyChain{start=" + this.f3614a.toString() + ", end=" + zVar.toString() + ", polylineIndices=" + list.toString() + "}";
    }
}
