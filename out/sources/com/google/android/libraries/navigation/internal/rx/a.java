package com.google.android.libraries.navigation.internal.rx;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f34832a;

    public a(er erVar) {
        if (erVar == null) {
            throw new NullPointerException("Null dynamicClosures");
        }
        this.f34832a = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rx.d
    public final er c() {
        return this.f34832a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return ht.i(this.f34832a, ((d) obj).c());
        }
        return false;
    }

    public final int hashCode() {
        return this.f34832a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "DynamicClosureConfirmationEvent{dynamicClosures=" + this.f34832a.toString() + "}";
    }
}
