package com.google.android.libraries.navigation.internal.bs;

import androidx.annotation.ColorInt;
import com.google.android.libraries.navigation.internal.aco.ji;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.an f21089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f21090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ji f21092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColorInt
    public final int f21093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f21094g;

    public bz(int i7, com.google.android.libraries.geo.mapcore.api.model.an anVar, double d7, int i8, ji jiVar, @ColorInt int i9, float f7) {
        this.f21088a = i7;
        this.f21089b = anVar;
        this.f21090c = d7;
        this.f21091d = i8;
        this.f21092e = jiVar;
        this.f21093f = i9;
        this.f21094g = f7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StopMetadata{");
        sb.append("stopIndex=");
        sb.append(this.f21088a);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.f21089b);
        sb.append(", distanceFromPolylineStartMeters=");
        sb.append(this.f21090c);
        sb.append(", stopCount=");
        sb.append(this.f21091d);
        sb.append(", name=");
        sb.append(this.f21092e.f14262c);
        sb.append(", metersOnPolylineFromPrevStop=");
        sb.append(this.f21094g);
        sb.append('}');
        return sb.toString();
    }
}
