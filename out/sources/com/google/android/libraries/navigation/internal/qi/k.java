package com.google.android.libraries.navigation.internal.qi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.aeg.ai;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.ya.am;
import com.mapbox.navigation.copilot.MapboxCopilotImpl;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f33734a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qi.k");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f33737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f33738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f33739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f33740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList f33741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f33743j;

    public k() {
        this(new Object());
    }

    public final synchronized int a() {
        return this.f33735b;
    }

    public final synchronized long b() {
        return this.f33743j;
    }

    public final Bitmap c() {
        f fVar;
        if (this.f33735b != 3 || (fVar = this.f33738e) == null) {
            return null;
        }
        Bitmap bitmap = (Bitmap) fVar.c();
        if (bitmap == null) {
            l();
        }
        return bitmap;
    }

    public final Drawable d(Context context) {
        ah ahVarE = e();
        if (ahVarE == null) {
            return null;
        }
        return ahVarE.a(context);
    }

    public final ah e() {
        return f(x.f26013c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return am.a(this.f33740g, ((k) obj).f33740g);
        }
        return false;
    }

    public final ah f(x xVar) {
        f fVar = this.f33738e;
        if (fVar == null) {
            return null;
        }
        return fVar.d(xVar);
    }

    public final synchronized void g(g gVar) {
        if (gVar != null) {
            this.f33741h.add(gVar);
        }
    }

    public final synchronized void h() {
        for (int i7 = 0; i7 < this.f33741h.size(); i7++) {
            try {
                ((g) this.f33741h.get(i7)).a(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f33741h.clear();
    }

    public final int hashCode() {
        return this.f33740g.hashCode();
    }

    public final synchronized void i(boolean z6) {
        this.f33742i = z6;
    }

    public final synchronized void j(Rect rect) {
        new Rect(rect);
    }

    public final synchronized void k(Bitmap bitmap) {
        this.f33742i = false;
        this.f33735b = 3;
        this.f33738e = new e(this, bitmap);
    }

    public final synchronized void l() {
        this.f33735b = 1;
        this.f33737d = null;
        this.f33738e = null;
    }

    public final synchronized void m(long j7) {
        this.f33743j = j7;
    }

    public final synchronized void n(int i7) {
        this.f33735b = i7;
    }

    public final synchronized boolean o() {
        int i7 = this.f33735b;
        return (i7 == 0 || i7 == 1 || i7 == 2) ? false : true;
    }

    public final synchronized boolean p() {
        return this.f33742i;
    }

    public final synchronized boolean q(ai aiVar) {
        try {
            this.f33742i = false;
            int i7 = aiVar.f17708d;
            if (i7 != 200) {
                if (i7 != 304) {
                }
                return false;
            }
            if ((aiVar.f17706b & 16) != 0) {
                String lowerCase = aiVar.f17711g.toLowerCase(Locale.US);
                this.f33739f = aiVar.f17709e;
                if (lowerCase.startsWith("image/svg")) {
                    byte[] bArrB = aiVar.f17710f.B();
                    this.f33737d = bArrB;
                    this.f33735b = 6;
                    this.f33738e = new j(this, bArrB);
                } else if (lowerCase.startsWith("image/")) {
                    byte[] bArrB2 = aiVar.f17710f.B();
                    this.f33737d = bArrB2;
                    this.f33735b = 3;
                    this.f33738e = new d(this, bArrB2);
                } else if (lowerCase.equals("application/binary") || lowerCase.equals("application/octet-stream") || lowerCase.equals(MapboxCopilotImpl.MEDIA_TYPE_ZIP) || lowerCase.equals("application/vnd.google.octet-stream-compressible")) {
                    this.f33737d = aiVar.f17710f.B();
                    this.f33735b = 4;
                } else {
                    if (!lowerCase.equals(fi.iki.elonen.a.MIME_HTML)) {
                        this.f33735b = 1;
                        return false;
                    }
                    this.f33737d = aiVar.f17710f.B();
                    this.f33735b = 5;
                }
                return true;
            }
            this.f33735b = 1;
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public k(Object obj) {
        this.f33740g = obj;
        this.f33735b = 0;
        this.f33741h = new ArrayList();
        this.f33743j = -1L;
    }
}
