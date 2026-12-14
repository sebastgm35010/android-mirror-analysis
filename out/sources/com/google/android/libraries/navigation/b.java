package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
final class b extends CustomRoutesOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5739b;

    public b(String str, int i7) {
        this.f5738a = str;
        this.f5739b = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CustomRoutesOptions) {
            CustomRoutesOptions customRoutesOptions = (CustomRoutesOptions) obj;
            if (this.f5738a.equals(customRoutesOptions.routeToken()) && this.f5739b == customRoutesOptions.travelMode()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5738a.hashCode() ^ 1000003) * 1000003) ^ this.f5739b;
    }

    @Override // com.google.android.libraries.navigation.CustomRoutesOptions
    public final String routeToken() {
        return this.f5738a;
    }

    public final String toString() {
        return "CustomRoutesOptions{routeToken=" + this.f5738a + ", travelMode=" + this.f5739b + "}";
    }

    @Override // com.google.android.libraries.navigation.CustomRoutesOptions
    @CustomRoutesOptions.TravelMode
    public final int travelMode() {
        return this.f5739b;
    }
}
