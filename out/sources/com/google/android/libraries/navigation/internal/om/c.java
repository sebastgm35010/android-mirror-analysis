package com.google.android.libraries.navigation.internal.om;

import com.google.android.libraries.navigation.internal.hi.d;
import com.google.android.libraries.navigation.internal.hi.n;
import com.google.android.libraries.navigation.internal.hi.q;
import com.google.android.libraries.navigation.internal.hi.s;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.iy.e;
import com.umeng.analytics.pro.f;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f30101a = d(f.C);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f30102b = d(f.D);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f30103c = d("zoom");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f30104d = d("tilt");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f30105e = d("bearing");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f30106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s f30107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f30108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30109i;

    static {
        e eVar = y.f25880b;
        f30106f = new n("Camera_tracking", eVar);
        f30107g = new s("Camera_timestamp", eVar);
    }

    public c(d dVar) {
        this.f30108h = dVar;
    }

    public static final Object c(y yVar, Class cls, Map map) {
        String string = yVar.toString();
        if (!map.containsKey(string)) {
            throw new IllegalArgumentException("Missing key: ".concat(String.valueOf(yVar)));
        }
        Object obj = map.get(string);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        throw new ClassCastException("Incompatible value: " + String.valueOf(obj) + "[" + String.valueOf(obj.getClass()) + "]  for " + String.valueOf(yVar) + "  " + cls.toString());
    }

    private static q d(String str) {
        return new q("Camera_".concat(str), y.f25880b);
    }

    public final synchronized void a() {
        if (this.f30109i) {
            return;
        }
        this.f30108h.y();
        this.f30109i = true;
    }

    public final boolean b() {
        return this.f30108h.v(f30101a) || this.f30108h.v(f30102b) || this.f30108h.v(f30103c) || this.f30108h.v(f30104d) || this.f30108h.v(f30105e) || this.f30108h.v(f30106f) || this.f30108h.v(f30107g);
    }
}
