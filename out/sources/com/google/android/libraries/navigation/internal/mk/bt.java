package com.google.android.libraries.navigation.internal.mk;

import androidx.collection.ArrayMap;
import com.google.android.libraries.navigation.SubclassesAreGetClassed;
import com.google.android.libraries.navigation.internal.mk.cs;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
@SubclassesAreGetClassed
public abstract class bt<T extends cs> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[] f28801a = new Object[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final bd f28802e;

    static {
        Collections.synchronizedMap(new ArrayMap());
    }

    public bt(Object... objArr) {
        this.f28802e = new bd(getClass(), objArr);
    }

    protected abstract com.google.android.libraries.navigation.internal.mp.g a();

    @Deprecated
    protected final by e() {
        return new br(this, 0);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bt) && this.f28802e.equals(((bt) obj).f28802e);
    }

    public final String f() {
        bd bdVar = this.f28802e;
        String name = bdVar.f28771a.getName();
        Object[] objArr = bdVar.f28772b;
        if (objArr.length == 0) {
            return name;
        }
        String strDeepToString = Arrays.deepToString(objArr);
        return name + "(" + strDeepToString.substring(1, strDeepToString.length() - 1) + ")";
    }

    public final boolean g() {
        return !bp.class.isAssignableFrom(this.f28802e.f28771a);
    }

    public final int hashCode() {
        return this.f28802e.hashCode();
    }

    protected void m(int i7, cs csVar, bs bsVar) {
        throw new com.google.android.libraries.navigation.internal.ya.cb("If layoutViewBinderListAdapter() is called, one of the createLayoutListAdapter methods needs to be overridden.");
    }

    public final String toString() {
        return f();
    }

    public bt() {
        this(f28801a);
    }
}
