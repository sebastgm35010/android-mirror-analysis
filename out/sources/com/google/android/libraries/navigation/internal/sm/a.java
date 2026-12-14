package com.google.android.libraries.navigation.internal.sm;

/* JADX INFO: loaded from: classes4.dex */
final class a extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35688c;

    public a(int i7, int i8) {
        this.f35687b = i7;
        this.f35688c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.sm.y
    public final int a() {
        return this.f35687b;
    }

    @Override // com.google.android.libraries.navigation.internal.sm.y
    public final int b() {
        return this.f35688c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.f35687b == yVar.a() && this.f35688c == yVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f35687b ^ 1000003) * 1000003) ^ this.f35688c;
    }

    public final String toString() {
        return "ByteCount{numBytes=" + this.f35687b + ", numEvents=" + this.f35688c + "}";
    }
}
