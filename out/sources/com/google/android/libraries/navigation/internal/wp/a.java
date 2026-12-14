package com.google.android.libraries.navigation.internal.wp;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final br f38796b;

    public a(Context context, br brVar) {
        this.f38795a = context;
        this.f38796b = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wp.af
    public final Context a() {
        return this.f38795a;
    }

    @Override // com.google.android.libraries.navigation.internal.wp.af
    public final br b() {
        return this.f38796b;
    }

    public final boolean equals(Object obj) {
        br brVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof af) {
            af afVar = (af) obj;
            if (this.f38795a.equals(afVar.a()) && ((brVar = this.f38796b) != null ? brVar.equals(afVar.b()) : afVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f38795a.hashCode() ^ 1000003;
        br brVar = this.f38796b;
        return (iHashCode * 1000003) ^ (brVar == null ? 0 : brVar.hashCode());
    }

    public final String toString() {
        br brVar = this.f38796b;
        return "FlagsContext{context=" + this.f38795a.toString() + ", hermeticFileOverrides=" + String.valueOf(brVar) + "}";
    }
}
