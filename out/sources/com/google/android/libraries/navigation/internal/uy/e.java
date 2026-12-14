package com.google.android.libraries.navigation.internal.uy;

import android.location.Location;
import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.di.p;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ir.l;
import com.google.android.libraries.navigation.internal.wf.fu;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f37817e;

    public e(int i7, Class cls, c cVar, ap apVar) {
        super(cls, cVar, apVar);
        this.f37817e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f37817e;
        if (i7 == 0) {
            c cVar = (c) this.f26733b;
            p pVar = (p) aVar;
            synchronized (cVar.f37810c) {
                try {
                    o oVarD = pVar.d();
                    if (oVarD != null) {
                        Iterator it = cVar.f37810c.f37812a.iterator();
                        while (it.hasNext()) {
                            ((fu) it.next()).b(oVarD);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (i7 == 1) {
            c cVar2 = (c) this.f26733b;
            com.google.android.libraries.navigation.internal.p002do.a aVar2 = (com.google.android.libraries.navigation.internal.p002do.a) aVar;
            synchronized (cVar2.f37810c) {
                try {
                    int i8 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    Location location = aVar2.f23122a;
                    if (location != null) {
                        Iterator it2 = cVar2.f37810c.f37812a.iterator();
                        while (it2.hasNext()) {
                            ((fu) it2.next()).c(location);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        c cVar3 = (c) this.f26733b;
        com.google.android.libraries.navigation.internal.dd.d dVar = (com.google.android.libraries.navigation.internal.dd.d) aVar;
        synchronized (cVar3.f37810c) {
            try {
                boolean z6 = dVar.f22431a;
                if (!cVar3.f37808a) {
                    if (z6) {
                        cVar3.f37808a = true;
                        cVar3.f37809b = true;
                    }
                } else {
                    if (z6 != cVar3.f37809b) {
                        cVar3.f37809b = z6;
                        Iterator it3 = cVar3.f37810c.f37812a.iterator();
                        while (it3.hasNext()) {
                            ((fu) it3.next()).a(dVar.f22431a);
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
