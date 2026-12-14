package com.google.android.libraries.navigation.internal.aaj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aaf.au;
import com.google.android.libraries.navigation.internal.aaf.cp;
import com.google.android.libraries.navigation.internal.aaf.cq;
import com.google.android.libraries.navigation.internal.aaf.ev;
import com.google.android.libraries.navigation.internal.aaf.ew;
import com.google.android.libraries.navigation.internal.aaf.fb;
import com.google.android.libraries.navigation.internal.aaf.fq;
import com.google.android.libraries.navigation.internal.aaf.fr;
import com.google.android.libraries.navigation.internal.aaf.ga;
import com.google.android.libraries.navigation.internal.aaf.gb;
import com.google.android.libraries.navigation.internal.aaf.gc;
import com.google.android.libraries.navigation.internal.aaf.hq;
import com.google.android.libraries.navigation.internal.aaf.hr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements fr, fb {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ew f7206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7210i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final l f7213l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f7202a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f7203b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f7204c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f7205d = new m();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f7211j = new r();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f7212k = new q();

    public s(l lVar) {
        this.f7213l = lVar;
    }

    @Nullable
    public final ew a() {
        if (this.f7204c.size() == 1) {
            return ((n) this.f7204c.get(0)).f7184a;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fb
    public final ev b(@NonNull ew ewVar) {
        return new n(ewVar, this);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fb
    public final List c() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7204c) {
            try {
                Iterator it = this.f7204c.iterator();
                while (it.hasNext()) {
                    arrayList.add(((n) it.next()).f7184a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fb
    public final List d() {
        return c();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final cp e(@NonNull cq cqVar) {
        com.google.android.libraries.navigation.internal.aad.p.b("Ground Overlays");
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final fq f(@NonNull au auVar) {
        return new x(auVar, this);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final fq g(@NonNull ga gaVar) {
        return new x(gaVar, this);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final gb h(@NonNull gc gcVar) {
        return new y(gcVar, this);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final hq i(@NonNull hr hrVar) {
        com.google.android.libraries.navigation.internal.aad.p.b("Tile Overlays");
        return null;
    }

    final void j(ab abVar) {
        this.f7202a.add(abVar);
        m();
    }

    public final void k() {
        ew ewVar = this.f7206e;
        if (ewVar != null) {
            ewVar.k();
        }
    }

    final void l(n nVar) {
        ew ewVar = this.f7206e;
        ew ewVar2 = nVar.f7184a;
        if (ewVar == ewVar2) {
            this.f7206e = null;
            ewVar2.f6631b.g(ewVar2);
        }
        m();
    }

    public final void m() {
        this.f7213l.invalidate();
    }

    final void n(ab abVar) {
        this.f7202a.remove(abVar);
        m();
    }

    public final boolean o(float f7, float f8) {
        int size = this.f7202a.size();
        while (true) {
            size--;
            if (size < 0) {
                return false;
            }
            try {
                ab abVar = (ab) this.f7202a.get(size);
                if (abVar != null && abVar.e(f7, f8)) {
                    return true;
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
    }

    public final boolean p() {
        return this.f7204c.size() > 1;
    }

    public final boolean q(float f7, float f8) {
        if (this.f7206e == null) {
            return false;
        }
        float f9 = this.f7207f;
        if (f7 < f9 || f7 > f9 + this.f7209h) {
            return false;
        }
        float f10 = this.f7208g;
        return f8 >= f10 && f8 <= f10 + this.f7210i;
    }
}
