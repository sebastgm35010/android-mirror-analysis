package com.google.android.libraries.navigation.internal.pb;

import com.google.android.libraries.geo.mapcore.api.model.bl;
import com.google.android.libraries.geo.mapcore.api.model.i;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f31043a = new i(0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f31044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f31047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f31048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final bl f31049g;

    public c(i iVar, er erVar, String str, String str2, int i7, int i8, bl blVar) {
        this.f31044b = erVar;
        this.f31045c = str;
        this.f31046d = str2;
        this.f31048f = i7;
        this.f31047e = new d(iVar, i8);
        this.f31049g = blVar;
    }

    public final i a() {
        return this.f31047e.f31051b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        c cVar = (c) obj;
        return ht.i(this.f31044b, cVar.f31044b) && this.f31045c.equals(cVar.f31045c) && this.f31046d.equals(cVar.f31046d) && this.f31048f == cVar.f31048f && this.f31047e.equals(cVar.f31047e) && am.a(this.f31049g, cVar.f31049g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31044b, this.f31045c, this.f31046d, Integer.valueOf(this.f31048f), this.f31047e, this.f31049g});
    }

    public final String toString() {
        return "[Level: " + this.f31047e.toString() + "]";
    }
}
