package com.google.android.libraries.geo.mapcore.internal.vector.gl;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4342a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f4343c;

    public a(String str, o oVar) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f4342a = str;
        if (oVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f4343c = oVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.n
    public final o a() {
        return this.f4343c;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.n
    public final String b() {
        return this.f4342a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f4342a.equals(nVar.b()) && this.f4343c.equals(nVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4342a.hashCode() ^ 1000003) * 1000003) ^ this.f4343c.hashCode();
    }

    public final String toString() {
        return "TextureKey{name=" + this.f4342a + ", type=" + this.f4343c.toString() + "}";
    }
}
