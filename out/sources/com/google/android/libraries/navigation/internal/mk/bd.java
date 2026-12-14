package com.google.android.libraries.navigation.internal.mk;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class f28771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f28772b;

    public bd(Class cls, Object... objArr) {
        this.f28771a = cls;
        this.f28772b = objArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) obj;
        return this.f28771a.equals(bdVar.f28771a) && Arrays.deepEquals(this.f28772b, bdVar.f28772b);
    }

    public final int hashCode() {
        return this.f28771a.hashCode() + (Arrays.deepHashCode(this.f28772b) * 31);
    }

    public final String toString() {
        Object[] objArr = this.f28772b;
        Class cls = this.f28771a;
        return bd.class.getSimpleName() + "{class: " + String.valueOf(cls) + ", args: " + Arrays.deepToString(objArr) + "}";
    }
}
