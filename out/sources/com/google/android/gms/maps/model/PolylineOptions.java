package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class PolylineOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f3557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private Cap f3564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private Cap f3565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private List f3567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f3568l;

    public PolylineOptions() {
        this.f3558b = 10.0f;
        this.f3559c = ViewCompat.MEASURED_STATE_MASK;
        this.f3560d = 0.0f;
        this.f3561e = true;
        this.f3562f = false;
        this.f3563g = false;
        this.f3564h = new ButtCap();
        this.f3565i = new ButtCap();
        this.f3566j = 0;
        this.f3567k = null;
        this.f3568l = new ArrayList();
        this.f3557a = new ArrayList();
    }

    public final List a() {
        ArrayList arrayList = new ArrayList(this.f3568l.size());
        for (StyleSpan styleSpan : this.f3568l) {
            StrokeStyle.Builder builder = new StrokeStyle.Builder(styleSpan.getStyle());
            builder.f3578a = this.f3558b;
            builder.f3581d = this.f3561e;
            arrayList.add(new StyleSpan(builder.build(), styleSpan.getSegments()));
        }
        return arrayList;
    }

    public PolylineOptions add(LatLng latLng) {
        this.f3557a.add(latLng);
        return this;
    }

    public PolylineOptions addAll(Iterable<LatLng> iterable) {
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.f3557a.add(it.next());
        }
        return this;
    }

    public PolylineOptions addAllSpans(Iterable<StyleSpan> iterable) {
        Iterator<StyleSpan> it = iterable.iterator();
        while (it.hasNext()) {
            addSpan(it.next());
        }
        return this;
    }

    public PolylineOptions addSpan(StyleSpan styleSpan) {
        this.f3568l.add(styleSpan);
        return this;
    }

    public PolylineOptions clickable(boolean z6) {
        this.f3563g = z6;
        return this;
    }

    public PolylineOptions color(int i7) {
        this.f3559c = i7;
        return this;
    }

    public PolylineOptions endCap(@NonNull Cap cap) {
        ba.k(cap, "endCap must not be null");
        this.f3565i = cap;
        return this;
    }

    public PolylineOptions geodesic(boolean z6) {
        this.f3562f = z6;
        return this;
    }

    public int getColor() {
        return this.f3559c;
    }

    @NonNull
    public Cap getEndCap() {
        return this.f3565i.a();
    }

    public int getJointType() {
        return this.f3566j;
    }

    @Nullable
    public List<PatternItem> getPattern() {
        List list = this.f3567k;
        if (list != null) {
            return new ArrayList(list);
        }
        return null;
    }

    public List<LatLng> getPoints() {
        return new ArrayList(this.f3557a);
    }

    @NonNull
    public Cap getStartCap() {
        return this.f3564h.a();
    }

    public float getWidth() {
        return this.f3558b;
    }

    public float getZIndex() {
        return this.f3560d;
    }

    public boolean isClickable() {
        return this.f3563g;
    }

    public boolean isGeodesic() {
        return this.f3562f;
    }

    public boolean isVisible() {
        return this.f3561e;
    }

    public PolylineOptions jointType(int i7) {
        this.f3566j = i7;
        return this;
    }

    public PolylineOptions pattern(@Nullable List<PatternItem> list) {
        this.f3567k = list;
        return this;
    }

    public PolylineOptions startCap(@NonNull Cap cap) {
        ba.k(cap, "startCap must not be null");
        this.f3564h = cap;
        return this;
    }

    public PolylineOptions visible(boolean z6) {
        this.f3561e = z6;
        return this;
    }

    public PolylineOptions width(float f7) {
        this.f3558b = f7;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 2, getPoints());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 3, getWidth());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, getColor());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 5, getZIndex());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 6, isVisible());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 7, isGeodesic());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 8, isClickable());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 9, getStartCap(), i7);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 10, getEndCap(), i7);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 11, getJointType());
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 12, getPattern());
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 13, a());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public PolylineOptions zIndex(float f7) {
        this.f3560d = f7;
        return this;
    }

    public PolylineOptions add(LatLng... latLngArr) {
        Collections.addAll(this.f3557a, latLngArr);
        return this;
    }

    public PolylineOptions addSpan(StyleSpan... styleSpanArr) {
        for (StyleSpan styleSpan : styleSpanArr) {
            addSpan(styleSpan);
        }
        return this;
    }

    public PolylineOptions(List list, float f7, int i7, float f8, boolean z6, boolean z7, boolean z8, @Nullable Cap cap, @Nullable Cap cap2, int i8, @Nullable List list2, @Nullable List list3) {
        this.f3558b = 10.0f;
        this.f3559c = ViewCompat.MEASURED_STATE_MASK;
        this.f3560d = 0.0f;
        this.f3561e = true;
        this.f3562f = false;
        this.f3563g = false;
        this.f3564h = new ButtCap();
        this.f3565i = new ButtCap();
        this.f3566j = 0;
        this.f3567k = null;
        this.f3568l = new ArrayList();
        this.f3557a = list;
        this.f3558b = f7;
        this.f3559c = i7;
        this.f3560d = f8;
        this.f3561e = z6;
        this.f3562f = z7;
        this.f3563g = z8;
        if (cap != null) {
            this.f3564h = cap;
        }
        if (cap2 != null) {
            this.f3565i = cap2;
        }
        this.f3566j = i8;
        this.f3567k = list2;
        if (list3 != null) {
            this.f3568l = list3;
        }
    }
}
