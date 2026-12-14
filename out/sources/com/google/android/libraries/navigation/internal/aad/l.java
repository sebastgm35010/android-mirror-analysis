package com.google.android.libraries.navigation.internal.aad;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6110a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6111b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6112c = "";

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6110a);
        if (!this.f6111b.isEmpty()) {
            sb.append("-");
            sb.append(this.f6111b);
        }
        if (!this.f6112c.isEmpty()) {
            sb.append("-");
            sb.append(this.f6112c);
        }
        return sb.toString();
    }
}
