package com.google.android.libraries.navigation.internal.aer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ae f18323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final al f18325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final al f18326e;

    public af(String str, ae aeVar, long j7, al alVar) {
        this.f18322a = str;
        com.google.android.libraries.navigation.internal.ya.ar.r(aeVar, "severity");
        this.f18323b = aeVar;
        this.f18324c = j7;
        this.f18325d = null;
        this.f18326e = alVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof af) {
            af afVar = (af) obj;
            if (com.google.android.libraries.navigation.internal.ya.am.a(this.f18322a, afVar.f18322a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18323b, afVar.f18323b) && this.f18324c == afVar.f18324c && com.google.android.libraries.navigation.internal.ya.am.a(null, null) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18326e, afVar.f18326e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18322a, this.f18323b, Long.valueOf(this.f18324c), null, this.f18326e});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("description", this.f18322a);
        akVarB.g("severity", this.f18323b);
        com.google.android.libraries.navigation.internal.ya.ak akVarD = akVarB.d("timestampNanos", this.f18324c);
        akVarD.g("channelRef", null);
        akVarD.g("subchannelRef", this.f18326e);
        return akVarD.toString();
    }
}
