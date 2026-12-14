package com.google.android.libraries.navigation.internal.aar;

import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8219d;

    public d(@NonNull String str, int i7, int i8, int i9) {
        s.k(str, "panoId");
        this.f8216a = str;
        this.f8217b = i7;
        this.f8218c = i8;
        this.f8219d = i9;
    }

    public final boolean a() {
        return this.f8217b == 0 && this.f8218c == 0 && this.f8219d == 0;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        d dVar = (d) obj;
        int iCompareTo = this.f8216a.compareTo(dVar.f8216a);
        int i7 = this.f8219d - dVar.f8219d;
        int i8 = this.f8217b - dVar.f8217b;
        int i9 = this.f8218c - dVar.f8218c;
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (i7 != 0) {
            return i7;
        }
        return i8 != 0 ? i8 : i9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return r.a(this.f8216a, dVar.f8216a) && this.f8217b == dVar.f8217b && this.f8218c == dVar.f8218c && this.f8219d == dVar.f8219d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8216a, Integer.valueOf(this.f8217b), Integer.valueOf(this.f8218c), Integer.valueOf(this.f8219d)});
    }

    public String toString() {
        return String.format("TileKey[%s@x%s,y%s,z%s]", this.f8216a, Integer.valueOf(this.f8217b), Integer.valueOf(this.f8218c), Integer.valueOf(this.f8219d));
    }
}
