package com.google.android.libraries.navigation.internal.un;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37647b;

    public a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null lightSvgUrl");
        }
        this.f37646a = str;
        if (str2 == null) {
            throw new NullPointerException("Null darkSvgUrl");
        }
        this.f37647b = str2;
    }

    @Override // com.google.android.libraries.navigation.internal.un.b
    public final String a() {
        return this.f37647b;
    }

    @Override // com.google.android.libraries.navigation.internal.un.b
    public final String b() {
        return this.f37646a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f37646a.equals(bVar.b()) && this.f37647b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f37646a.hashCode() ^ 1000003) * 1000003) ^ this.f37647b.hashCode();
    }

    public final String toString() {
        return "IconUrl{lightSvgUrl=" + this.f37646a + ", darkSvgUrl=" + this.f37647b + "}";
    }
}
