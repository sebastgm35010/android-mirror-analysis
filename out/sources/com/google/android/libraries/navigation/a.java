package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
final class a extends CustomRoutesOptions.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f5721c;

    @Override // com.google.android.libraries.navigation.CustomRoutesOptions.Builder
    public final CustomRoutesOptions a() {
        String str;
        if (this.f5721c == 1 && (str = this.f5719a) != null) {
            return new b(str, this.f5720b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f5719a == null) {
            sb.append(" routeToken");
        }
        if (this.f5721c == 0) {
            sb.append(" travelMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.CustomRoutesOptions.Builder
    public final String b() {
        String str = this.f5719a;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Property \"routeToken\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.CustomRoutesOptions.Builder
    public final CustomRoutesOptions.Builder setRouteToken(String str) {
        if (str == null) {
            throw new NullPointerException("Null routeToken");
        }
        this.f5719a = str;
        return this;
    }

    @Override // com.google.android.libraries.navigation.CustomRoutesOptions.Builder
    public final CustomRoutesOptions.Builder setTravelMode(int i7) {
        this.f5720b = i7;
        this.f5721c = (byte) 1;
        return this;
    }
}
