package com.google.android.libraries.navigation.internal.sq;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes4.dex */
final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f36024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ComponentName f36025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f36026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f36027d;

    public a(CharSequence charSequence, ComponentName componentName) {
        if (charSequence == null) {
            throw new NullPointerException("Null titleText");
        }
        this.f36024a = charSequence;
        this.f36026c = "";
        this.f36027d = "";
        this.f36025b = componentName;
    }

    @Override // com.google.android.libraries.navigation.internal.sq.i
    public final ComponentName a() {
        return this.f36025b;
    }

    @Override // com.google.android.libraries.navigation.internal.sq.i
    public final CharSequence b() {
        return this.f36027d;
    }

    @Override // com.google.android.libraries.navigation.internal.sq.i
    public final CharSequence c() {
        return this.f36026c;
    }

    @Override // com.google.android.libraries.navigation.internal.sq.i
    public final CharSequence d() {
        return this.f36024a;
    }

    public final boolean equals(Object obj) {
        ComponentName componentName;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f36024a.equals(iVar.d()) && this.f36026c.equals(iVar.c()) && this.f36027d.equals(iVar.b()) && ((componentName = this.f36025b) != null ? componentName.equals(iVar.a()) : iVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f36024a.hashCode() ^ 1000003) * 1000003) ^ this.f36026c.hashCode()) * 1000003) ^ this.f36027d.hashCode();
        ComponentName componentName = this.f36025b;
        return (iHashCode * 1000003) ^ (componentName == null ? 0 : componentName.hashCode());
    }

    public final String toString() {
        return "FreeNavSummary{titleText=" + this.f36024a.toString() + ", normalContentText=" + ((String) this.f36026c) + ", bigContentText=" + ((String) this.f36027d) + ", resumeIntentComponentName=" + String.valueOf(this.f36025b) + "}";
    }
}
