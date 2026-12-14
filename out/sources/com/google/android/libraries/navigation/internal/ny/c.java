package com.google.android.libraries.navigation.internal.ny;

import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f29689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ez f29690b;

    public c(f fVar, ez ezVar) {
        if (fVar == null) {
            throw new NullPointerException("Null id");
        }
        this.f29689a = fVar;
        if (ezVar == null) {
            throw new NullPointerException("Null screenBounds");
        }
        this.f29690b = ezVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.i
    public final f a() {
        return this.f29689a;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.i
    public final ez b() {
        return this.f29690b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f29689a.equals(iVar.a()) && this.f29690b.equals(iVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f29689a.hashCode() ^ 1000003) * 1000003) ^ this.f29690b.hashCode();
    }

    public final String toString() {
        ez ezVar = this.f29690b;
        return "MeasuredCallout{id=" + this.f29689a.toString() + ", screenBounds=" + ezVar.toString() + "}";
    }
}
