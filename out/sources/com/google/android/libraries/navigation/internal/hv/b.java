package com.google.android.libraries.navigation.internal.hv;

import android.content.Intent;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f26058b;

    public b(int i7, Intent intent) {
        this.f26057a = i7;
        this.f26058b = intent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f26057a == bVar.f26057a && this.f26058b.filterEquals(bVar.f26058b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f26058b.filterHashCode() * 37) + this.f26057a;
    }

    public final String toString() {
        ak akVarC = al.b(this).c("capabilityId", this.f26057a);
        akVarC.g("intent", this.f26058b);
        return akVarC.toString();
    }
}
