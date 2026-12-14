package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.az;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PatternItem extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<PatternItem> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Float f3533b;

    public PatternItem(int i7, @Nullable Float f7) {
        boolean z6 = true;
        if (i7 != 1 && (f7 == null || f7.floatValue() < 0.0f)) {
            z6 = false;
        }
        ba.b(z6, "Invalid PatternItem: type=" + i7 + " length=" + f7);
        this.f3532a = i7;
        this.f3533b = f7;
    }

    @Nullable
    static List a(@Nullable List list) {
        PatternItem dash;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PatternItem dot = (PatternItem) it.next();
            if (dot == null) {
                dot = null;
            } else {
                int i7 = dot.f3532a;
                if (i7 == 0) {
                    dash = new Dash(dot.f3533b.floatValue());
                } else if (i7 == 1) {
                    dot = new Dot();
                } else if (i7 == 2) {
                    dash = new Gap(dot.f3533b.floatValue());
                }
                dot = dash;
            }
            arrayList.add(dot);
        }
        return arrayList;
    }

    @Nullable
    public static PatternItem[] b(@Nullable List list) {
        if (list == null) {
            return null;
        }
        PatternItem[] patternItemArr = (PatternItem[]) list.toArray(new PatternItem[list.size()]);
        for (PatternItem patternItem : patternItemArr) {
        }
        return patternItemArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        return this.f3532a == patternItem.f3532a && az.a(this.f3533b, patternItem.f3533b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3532a), this.f3533b});
    }

    public String toString() {
        return "[PatternItem: type=" + this.f3532a + " length=" + this.f3533b + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f3532a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, i8);
        com.google.android.libraries.navigation.internal.la.d.m(parcel, 3, this.f3533b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
