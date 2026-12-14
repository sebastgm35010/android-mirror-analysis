package com.google.android.libraries.navigation.internal.xn;

import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.cy;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cy f39296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ar f39297b;

    public a(cy cyVar, ar arVar) {
        this.f39296a = cyVar;
        if (arVar == null) {
            throw new NullPointerException("Null extensionRegistryLite");
        }
        this.f39297b = arVar;
    }

    @Override // com.google.android.libraries.navigation.internal.xn.b
    public final ar a() {
        return this.f39297b;
    }

    @Override // com.google.android.libraries.navigation.internal.xn.b
    public final cy b() {
        return this.f39296a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f39296a.equals(bVar.b()) && this.f39297b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f39296a.hashCode() ^ 1000003) * 1000003) ^ this.f39297b.hashCode();
    }

    public final String toString() {
        ar arVar = this.f39297b;
        return "ProtoSerializer{defaultValue=" + this.f39296a.toString() + ", extensionRegistryLite=" + arVar.toString() + "}";
    }
}
