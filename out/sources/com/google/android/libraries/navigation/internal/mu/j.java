package com.google.android.libraries.navigation.internal.mu;

import android.graphics.PorterDuff;
import android.util.LruCache;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LruCache f29074a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LruCache f29075b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LruCache f29076c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LruCache f29077d = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LruCache f29078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LruCache f29079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object[] f29081h;

    static {
        new f();
        f29078e = new g();
        f29079f = new h();
    }

    protected j(@AnyRes int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.b(i7 != 0, "Attempted to create AndroidResource with id == 0, which is an invalid ID. If it happened to you, it means that you should fix the code which caused that. Try falling back to null, transparent color, empty drawable, empty string, or anything which is appropriate in your context.");
        this.f29080g = i7;
        this.f29081h = new Object[0];
    }

    public static t c(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        return new q(charSequence);
    }

    public static x f(@ColorRes int i7) {
        return (x) f29075b.get(Integer.valueOf(i7));
    }

    public static ah g(@DrawableRes int i7) {
        return (ah) f29078e.get(Integer.valueOf(i7));
    }

    public static ah h(int i7, x xVar) {
        return new v(g(i7), xVar, PorterDuff.Mode.SRC_ATOP);
    }

    public static ah i(@DrawableRes int i7, x xVar) {
        return j(g(i7), xVar);
    }

    public static ah j(ah ahVar, x xVar) {
        return new v(ahVar, xVar, PorterDuff.Mode.SRC_IN);
    }

    public static ap k(@DimenRes int i7) {
        return (ap) f29077d.get(Integer.valueOf(i7));
    }

    public static t m(@StringRes int i7) {
        return (t) f29079f.get(Integer.valueOf(i7));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.f29080g == this.f29080g && Arrays.equals(jVar.f29081h, this.f29081h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f29080g), Integer.valueOf(Arrays.hashCode(this.f29081h))});
    }

    public final String toString() {
        return String.format(Locale.US, "%s(id=%d)", getClass().getSimpleName(), Integer.valueOf(this.f29080g));
    }
}
