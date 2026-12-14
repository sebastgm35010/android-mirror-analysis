package com.google.android.libraries.navigation.internal.ln;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.az;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class ak extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<ak> CREATOR = new al();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.lm.z f28425a;

    public ak(com.google.android.libraries.navigation.internal.lm.z zVar, @Nullable List list, boolean z6, boolean z7, boolean z8, boolean z9, long j7) {
        long jMin;
        WorkSource workSource;
        com.google.android.libraries.navigation.internal.lm.y yVar = new com.google.android.libraries.navigation.internal.lm.y(zVar);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    com.google.android.libraries.navigation.internal.kz.l lVar = (com.google.android.libraries.navigation.internal.kz.l) it.next();
                    int i7 = lVar.f28204a;
                    String str = lVar.f28205b;
                    Method method = com.google.android.libraries.navigation.internal.ld.k.f28270b;
                    if (method != null) {
                        try {
                            method.invoke(workSource, Integer.valueOf(i7), str == null ? "" : str);
                        } catch (Exception unused) {
                        }
                    } else {
                        Method method2 = com.google.android.libraries.navigation.internal.ld.k.f28269a;
                        if (method2 != null) {
                            method2.invoke(workSource, Integer.valueOf(i7));
                        }
                    }
                }
            }
            yVar.f28393m = workSource;
        }
        if (z6) {
            yVar.a(1);
        }
        if (z7) {
            yVar.c(2);
        }
        if (z8) {
            yVar.f28392l = true;
        }
        if (z9) {
            yVar.f28388h = true;
        }
        if (j7 != Long.MAX_VALUE) {
            yVar.b(j7);
        }
        int i8 = yVar.f28381a;
        long j8 = yVar.f28382b;
        long j9 = yVar.f28383c;
        if (j9 == -1) {
            jMin = j8;
        } else {
            jMin = i8 != 105 ? Math.min(j9, j8) : j9;
        }
        long jMax = Math.max(yVar.f28384d, j8);
        long j10 = yVar.f28385e;
        int i9 = yVar.f28386f;
        float f7 = yVar.f28387g;
        boolean z10 = yVar.f28388h;
        long j11 = yVar.f28389i;
        this.f28425a = new com.google.android.libraries.navigation.internal.lm.z(i8, j8, jMin, jMax, Long.MAX_VALUE, j10, i9, f7, z10, j11 == -1 ? j8 : j11, yVar.f28390j, yVar.f28391k, yVar.f28392l, new WorkSource(yVar.f28393m), yVar.f28394n);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof ak) {
            return az.a(this.f28425a, ((ak) obj).f28425a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28425a.hashCode();
    }

    public final String toString() {
        return this.f28425a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 1, this.f28425a, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
