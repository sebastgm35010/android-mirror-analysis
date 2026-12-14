package com.google.android.libraries.geo.navcore.ui.header.views;

import com.google.android.libraries.navigation.internal.ya.am;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.tt.d f5472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tt.c f5473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5474d = 8;

    public d(List list, com.google.android.libraries.navigation.internal.tt.d dVar, com.google.android.libraries.navigation.internal.tt.c cVar) {
        this.f5471a = list;
        this.f5472b = dVar;
        this.f5473c = cVar;
    }

    public final void a(MultiIconView multiIconView) {
        h.a(multiIconView, this.f5471a, this.f5472b, this.f5473c, 8);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (am.a(this.f5471a, dVar.f5471a) && am.a(this.f5472b, dVar.f5472b) && am.a(this.f5473c, dVar.f5473c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5471a, this.f5472b, this.f5473c, 8});
    }
}
