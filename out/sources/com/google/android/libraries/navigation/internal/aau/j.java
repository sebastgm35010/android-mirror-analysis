package com.google.android.libraries.navigation.internal.aau;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final HashMap f8357a = new HashMap();

    @Nullable
    public final Object a(int i7, int i8, int i9) {
        HashMap map;
        HashMap map2 = (HashMap) this.f8357a.get(Integer.valueOf(i7));
        if (map2 == null || (map = (HashMap) map2.get(Integer.valueOf(i8))) == null) {
            return null;
        }
        return map.get(Integer.valueOf(i9));
    }

    public final void b(int i7, int i8, int i9, @NonNull Object obj) {
        Integer numValueOf = Integer.valueOf(i7);
        Integer numValueOf2 = Integer.valueOf(i8);
        Integer numValueOf3 = Integer.valueOf(i9);
        s.b(obj != null, "value for [%s,%s,%s] cannot be <null>", numValueOf, numValueOf2, numValueOf3);
        HashMap map = (HashMap) this.f8357a.get(numValueOf);
        if (map == null) {
            map = new HashMap();
            this.f8357a.put(numValueOf, map);
        }
        HashMap map2 = (HashMap) map.get(numValueOf2);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(numValueOf2, map2);
        }
        map2.put(numValueOf3, obj);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return r.a(this.f8357a, ((j) obj).f8357a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8357a});
    }

    public final String toString() {
        return this.f8357a.toString();
    }
}
