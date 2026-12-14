package com.google.android.libraries.geo.mapcore.api.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3764c;

    public q(int i7, int i8) {
        this.f3762a = i7;
        this.f3763b = i8;
        this.f3764c = 0;
    }

    public final z a() {
        return new z(this.f3762a, this.f3763b, this.f3764c);
    }

    public final z b() {
        return new z(this.f3762a, this.f3763b, 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f3762a == qVar.f3762a && this.f3763b == qVar.f3763b && this.f3764c == qVar.f3764c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f3762a * 31) + this.f3763b) * 31) + this.f3764c;
    }

    public final String toString() {
        return "ImmutablePoint{(" + this.f3762a + "," + this.f3763b + "," + this.f3764c + ")}";
    }

    public q(int i7, int i8, int i9) {
        this.f3762a = i7;
        this.f3763b = i8;
        this.f3764c = i9;
    }

    public q(z zVar) {
        this.f3762a = zVar.f3783a;
        this.f3763b = zVar.f3784b;
        this.f3764c = zVar.f3785c;
    }
}
