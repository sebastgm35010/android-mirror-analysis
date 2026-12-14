package com.google.android.libraries.navigation.internal.sy;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class g extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f36274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f36275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36278e;

    public g(r rVar, Locale locale, int i7, int i8, String str) {
        this.f36274a = rVar;
        this.f36275b = locale;
        this.f36276c = i7;
        this.f36278e = i8;
        this.f36277d = str;
    }

    @Override // com.google.android.libraries.navigation.internal.sy.v
    public final int a() {
        return this.f36276c;
    }

    @Override // com.google.android.libraries.navigation.internal.sy.v
    public final r b() {
        return this.f36274a;
    }

    @Override // com.google.android.libraries.navigation.internal.sy.v
    public final String c() {
        return this.f36277d;
    }

    @Override // com.google.android.libraries.navigation.internal.sy.v
    public final Locale d() {
        return this.f36275b;
    }

    @Override // com.google.android.libraries.navigation.internal.sy.v
    public final int e() {
        return this.f36278e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            r rVar = this.f36274a;
            if (rVar != null ? rVar.equals(vVar.b()) : vVar.b() == null) {
                Locale locale = this.f36275b;
                if (locale != null ? locale.equals(vVar.d()) : vVar.d() == null) {
                    if (this.f36276c == vVar.a() && (this.f36278e != 0 ? vVar.e() == 1 : vVar.e() == 0) && this.f36277d.equals(vVar.c())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        r rVar = this.f36274a;
        int iHashCode = rVar == null ? 0 : rVar.hashCode();
        Locale locale = this.f36275b;
        int iHashCode2 = locale == null ? 0 : locale.hashCode();
        int i7 = iHashCode ^ 1000003;
        return (((((((i7 * 1000003) ^ iHashCode2) * 1000003) ^ this.f36276c) * 1000003) ^ (this.f36278e != 0 ? 1 : 0)) * 1000003) ^ this.f36277d.hashCode();
    }

    public final String toString() {
        Locale locale = this.f36275b;
        return "TtsAlertParameters{structuredSpokenText=" + String.valueOf(this.f36274a) + ", locale=" + String.valueOf(locale) + ", epoch=" + this.f36276c + ", synthesisMode=" + u.a(this.f36278e) + ", voiceName=" + this.f36277d + "}";
    }
}
