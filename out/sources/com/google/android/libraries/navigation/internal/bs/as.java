package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.da;
import com.google.android.libraries.navigation.internal.aco.gh;
import com.google.android.libraries.navigation.internal.aco.gp;
import com.google.android.libraries.navigation.internal.aco.hz;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gh f20928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f20929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile gp f20930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.aco.z f20931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bp[] f20932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile List f20933f;

    public as(gh ghVar) {
        this.f20928a = ghVar;
        if ((ghVar.f13940b & 16) != 0) {
            gp gpVar = ghVar.f13945g;
            this.f20930c = gpVar == null ? gp.f13987a : gpVar;
        }
        com.google.android.libraries.navigation.internal.aco.ar arVar = ghVar.f13944f;
        if (((arVar == null ? com.google.android.libraries.navigation.internal.aco.ar.f13380a : arVar).f13382b & 32) != 0) {
            com.google.android.libraries.navigation.internal.aco.z zVar = (arVar == null ? com.google.android.libraries.navigation.internal.aco.ar.f13380a : arVar).f13385e;
            this.f20931d = zVar == null ? com.google.android.libraries.navigation.internal.aco.z.f14544a : zVar;
        }
        f fVar = null;
        if ((ghVar.f13940b & 128) != 0) {
            em emVar = new em();
            com.google.android.libraries.navigation.internal.aco.j jVar = ghVar.f13947i;
            com.google.android.libraries.navigation.internal.adh.bz bzVar = (jVar == null ? com.google.android.libraries.navigation.internal.aco.j.f14218a : jVar).f14220b;
            com.google.android.libraries.navigation.internal.aco.i iVar = null;
            for (int i7 = 0; i7 < bzVar.size(); i7++) {
                com.google.android.libraries.navigation.internal.aco.i iVar2 = (com.google.android.libraries.navigation.internal.aco.i) bzVar.get(i7);
                int iA = com.google.android.libraries.navigation.internal.aco.g.a(iVar2.f14129b);
                iA = iA == 0 ? com.google.android.libraries.navigation.internal.aco.g.f13916a : iA;
                if (iA == com.google.android.libraries.navigation.internal.aco.g.f13917b) {
                    if (iVar != null) {
                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) a.f20878a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalArgumentException("Encountered an ASSISTED_DRIVING_ON without first matching the previous ASSISTED_DRIVING_ON with an ASSISTED_DRIVING_OFF"))).F('8')).o();
                    }
                    iVar = iVar2;
                } else if (iA == com.google.android.libraries.navigation.internal.aco.g.f13918c) {
                    if (iVar != null) {
                        a.b(emVar, iVar, iVar2.f14130c, iVar2.f14131d);
                    } else if (i7 != 0) {
                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) a.f20878a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalArgumentException("Encountered an ASSISTED_DRIVING_OFF without first finding a matched ASSISTED_DRIVING_ON"))).F('7')).o();
                    }
                    iVar = null;
                }
            }
            if (iVar != null) {
                id idVar = ghVar.f13941c;
                com.google.android.libraries.navigation.internal.aco.bm bmVar = (idVar == null ? id.f14135a : idVar).f14140e;
                int i8 = (bmVar == null ? com.google.android.libraries.navigation.internal.aco.bm.f13465a : bmVar).f13468c;
                com.google.android.libraries.navigation.internal.zp.d dVar = (idVar == null ? id.f14135a : idVar).f14141f;
                a.b(emVar, iVar, i8, (dVar == null ? com.google.android.libraries.navigation.internal.zp.d.f42550a : dVar).f42553c);
            }
            fVar = new f(emVar.g());
        }
        this.f20929b = fVar;
        if ((ghVar.f13940b & 32) != 0 && ghVar.f13946h == null) {
            da daVar = da.f13610a;
        }
        this.f20933f = ghVar.f13948j;
    }

    public final int a() {
        return this.f20928a.f13943e.size();
    }

    public final bp b(int i7) {
        return g()[i7];
    }

    public final com.google.android.libraries.navigation.internal.aco.ar c() {
        com.google.android.libraries.navigation.internal.aco.ar arVar = this.f20928a.f13944f;
        return arVar == null ? com.google.android.libraries.navigation.internal.aco.ar.f13380a : arVar;
    }

    public final id d() {
        id idVar = this.f20928a.f13941c;
        return idVar == null ? id.f14135a : idVar;
    }

    public final boolean e() {
        return (this.f20928a.f13940b & 8) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof as) {
            return com.google.android.libraries.navigation.internal.ya.am.a(this.f20928a, ((as) obj).f20928a);
        }
        return false;
    }

    public final boolean f() {
        return (this.f20928a.f13940b & 1) != 0;
    }

    public final synchronized bp[] g() {
        try {
            if (this.f20932e == null) {
                this.f20932e = new bp[a()];
                for (int i7 = 0; i7 < this.f20928a.f13943e.size(); i7++) {
                    this.f20932e[i7] = new bp((hz) this.f20928a.f13943e.get(i7), i7);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f20932e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20928a});
    }
}
