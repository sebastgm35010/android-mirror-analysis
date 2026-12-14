package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class aa implements ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f29044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f29045b;

    protected aa(Object obj, Object obj2) {
        this.f29044a = obj;
        this.f29045b = obj2;
    }

    protected final Object c(Context context) {
        return (com.google.android.libraries.navigation.internal.mk.aq.c(context) || com.google.android.libraries.navigation.internal.ni.a.a(context)) ? this.f29044a : this.f29045b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa) {
            aa aaVar = (aa) obj;
            if (com.google.android.libraries.navigation.internal.ya.am.a(this.f29044a, aaVar.f29044a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f29045b, aaVar.f29045b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29044a, this.f29045b});
    }
}
