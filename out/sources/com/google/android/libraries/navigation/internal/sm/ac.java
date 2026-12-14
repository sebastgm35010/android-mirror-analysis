package com.google.android.libraries.navigation.internal.sm;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35711b;

    public ac() {
        this.f35710a = 0;
        this.f35711b = -1;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ac clone() {
        return new ac(this.f35710a, this.f35711b);
    }

    final ac b(boolean z6) {
        return z6 ? new ac(this.f35710a + 1, 0) : new ac(this.f35710a, this.f35711b + 1);
    }

    final void c(ac acVar) {
        this.f35710a = acVar.f35710a;
        this.f35711b = acVar.f35711b;
    }

    public final String toString() {
        return "(" + this.f35710a + SearchAddress.SEPARATOR + this.f35711b + ")";
    }

    private ac(int i7, int i8) {
        this.f35710a = i7;
        this.f35711b = i8;
    }
}
