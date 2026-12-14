package com.google.android.libraries.navigation.internal.ye;

/* JADX INFO: loaded from: classes4.dex */
final class al implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f40259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f40260b;

    public al(u uVar, Object obj) {
        com.google.android.libraries.navigation.internal.ym.b.c(uVar, "log site key");
        this.f40259a = uVar;
        com.google.android.libraries.navigation.internal.ym.b.c(obj, "log site qualifier");
        this.f40260b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof al)) {
            return false;
        }
        al alVar = (al) obj;
        return this.f40259a.equals(alVar.f40259a) && this.f40260b.equals(alVar.f40260b);
    }

    public final int hashCode() {
        Object obj = this.f40260b;
        return obj.hashCode() ^ this.f40259a.hashCode();
    }

    public final String toString() {
        Object obj = this.f40260b;
        return "SpecializedLogSiteKey{ delegate='" + String.valueOf(this.f40259a) + "', qualifier='" + obj.toString() + "' }";
    }
}
