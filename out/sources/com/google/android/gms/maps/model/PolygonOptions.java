package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class PolygonOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private List f3555k;

    public PolygonOptions(List list, List list2, float f7, int i7, int i8, float f8, boolean z6, boolean z7, boolean z8, int i9, @Nullable List list3) {
        this.f3546b = list;
        this.f3545a = list2;
        this.f3547c = f7;
        this.f3548d = i7;
        this.f3549e = i8;
        this.f3550f = f8;
        this.f3551g = z6;
        this.f3552h = z7;
        this.f3553i = z8;
        this.f3554j = i9;
        this.f3555k = list3;
    }

    public PolygonOptions add(LatLng latLng) {
        this.f3546b.add(latLng);
        return this;
    }

    public PolygonOptions addAll(Iterable<LatLng> iterable) {
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.f3546b.add(it.next());
        }
        return this;
    }

    public PolygonOptions addHole(Iterable<LatLng> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.f3545a.add(arrayList);
        return this;
    }

    public PolygonOptions clickable(boolean z6) {
        this.f3553i = z6;
        return this;
    }

    public PolygonOptions fillColor(int i7) {
        this.f3549e = i7;
        return this;
    }

    public PolygonOptions geodesic(boolean z6) {
        this.f3552h = z6;
        return this;
    }

    public int getFillColor() {
        return this.f3549e;
    }

    public List<List<LatLng>> getHoles() {
        return new ArrayList(this.f3545a);
    }

    public List<LatLng> getPoints() {
        return new ArrayList(this.f3546b);
    }

    public int getStrokeColor() {
        return this.f3548d;
    }

    public int getStrokeJointType() {
        return this.f3554j;
    }

    @Nullable
    public List<PatternItem> getStrokePattern() {
        List list = this.f3555k;
        if (list != null) {
            return new ArrayList(list);
        }
        return null;
    }

    public float getStrokeWidth() {
        return this.f3547c;
    }

    public float getZIndex() {
        return this.f3550f;
    }

    public boolean isClickable() {
        return this.f3553i;
    }

    public boolean isGeodesic() {
        return this.f3552h;
    }

    public boolean isVisible() {
        return this.f3551g;
    }

    public PolygonOptions strokeColor(int i7) {
        this.f3548d = i7;
        return this;
    }

    public PolygonOptions strokeJointType(int i7) {
        this.f3554j = i7;
        return this;
    }

    public PolygonOptions strokePattern(@Nullable List<PatternItem> list) {
        this.f3555k = list;
        return this;
    }

    public PolygonOptions strokeWidth(float f7) {
        this.f3547c = f7;
        return this;
    }

    public PolygonOptions visible(boolean z6) {
        this.f3551g = z6;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 2, getPoints());
        int iB = com.google.android.libraries.navigation.internal.la.d.b(parcel, 3);
        parcel.writeList(this.f3545a);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iB);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 4, getStrokeWidth());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 5, getStrokeColor());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 6, getFillColor());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 7, getZIndex());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 8, isVisible());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 9, isGeodesic());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 10, isClickable());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 11, getStrokeJointType());
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 12, getStrokePattern());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public PolygonOptions zIndex(float f7) {
        this.f3550f = f7;
        return this;
    }

    public PolygonOptions() {
        this.f3547c = 10.0f;
        this.f3548d = ViewCompat.MEASURED_STATE_MASK;
        this.f3549e = 0;
        this.f3550f = 0.0f;
        this.f3551g = true;
        this.f3552h = false;
        this.f3553i = false;
        this.f3554j = 0;
        this.f3555k = null;
        this.f3546b = new ArrayList();
        this.f3545a = new ArrayList();
    }

    public PolygonOptions add(LatLng... latLngArr) {
        Collections.addAll(this.f3546b, latLngArr);
        return this;
    }
}
