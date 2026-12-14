package com.google.android.libraries.navigation.internal.xi;

import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class ap implements com.google.android.libraries.navigation.internal.ze.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f39227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ as f39228b;

    public ap(as asVar) {
        this.f39228b = asVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.s
    public final bh a() throws Exception {
        as asVar = this.f39228b;
        com.google.android.libraries.navigation.internal.xt.w wVarA = asVar.f39237e.a("Initialize ".concat(String.valueOf(asVar.f39233a)), com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            synchronized (this.f39228b.f39236d) {
                try {
                    if (this.f39227a == null) {
                        as asVar2 = this.f39228b;
                        this.f39227a = asVar2.f39238f;
                        asVar2.f39238f = Collections.emptyList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(this.f39227a.size());
            ar arVar = new ar(this.f39228b);
            Iterator it = this.f39227a.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(((com.google.android.libraries.navigation.internal.ze.t) it.next()).a(arVar));
                } catch (Exception e7) {
                    arrayList.add(ax.f(e7));
                }
            }
            bh bhVarA = ax.a(arrayList).a(new Callable() { // from class: com.google.android.libraries.navigation.internal.xi.ao
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ap apVar = this.f39226a;
                    synchronized (apVar.f39228b.f39236d) {
                        apVar.f39227a = null;
                    }
                    return null;
                }
            }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
            wVarA.a(bhVarA);
            wVarA.close();
            return bhVarA;
        } catch (Throwable th2) {
            try {
                wVarA.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
