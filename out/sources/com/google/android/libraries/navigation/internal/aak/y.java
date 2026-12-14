package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements com.google.android.libraries.navigation.internal.nu.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f7649a = {0, 10, 30};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    List f7650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final da f7651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final Executor f7652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f7654f;

    public y(@NonNull da daVar) {
        com.google.android.libraries.navigation.internal.aad.ah.a();
        this.f7653e = false;
        this.f7654f = new HashSet();
        this.f7650b = new ArrayList();
        this.f7651c = daVar;
        this.f7652d = com.google.android.libraries.navigation.internal.aad.ah.a();
    }

    @VisibleForTesting
    static boolean d(com.google.android.libraries.navigation.internal.nu.aq aqVar) {
        if (!(aqVar.b() instanceof com.google.android.libraries.navigation.internal.nu.o)) {
            return false;
        }
        int i7 = ((ed) aqVar.b().r()).f11880n;
        return i7 == 2147483645 || i7 == 2147483646;
    }

    private final synchronized com.google.android.libraries.navigation.internal.nu.aq f(List list, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        u uVar;
        try {
            ArrayList<u> arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.libraries.navigation.internal.nu.aq aqVar = (com.google.android.libraries.navigation.internal.nu.aq) it.next();
                if (d(aqVar)) {
                    arrayList.add(new u(aqVar));
                }
            }
            com.google.android.libraries.navigation.internal.aad.s.c(!arrayList.isEmpty());
            Comparator comparator = u.f7628a;
            Collections.sort(arrayList, comparator);
            Collections.sort(this.f7650b, comparator);
            if (this.f7650b.size() == arrayList.size()) {
                int i7 = 0;
                while (true) {
                    if (i7 >= this.f7650b.size()) {
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ((u) arrayList.get(i8)).f7633e = ((u) this.f7650b.get(i8)).f7633e;
                        }
                        break;
                    }
                    if (!((u) this.f7650b.get(i7)).f7632d.equals(((u) arrayList.get(i7)).f7632d)) {
                        break;
                    }
                    i7++;
                }
            }
            this.f7650b = arrayList;
            for (u uVar2 : arrayList) {
                uVar2.f7636h = zVar.i(uVar2.f7635g);
            }
            Collections.sort(this.f7650b, u.f7629b);
            int i9 = 0;
            while (true) {
                if (i9 >= this.f7650b.size()) {
                    uVar = null;
                    break;
                }
                uVar = (u) this.f7650b.get(i9);
                if (!uVar.f7633e) {
                    break;
                }
                i9++;
            }
            if (uVar == null) {
                Iterator it2 = this.f7650b.iterator();
                while (it2.hasNext()) {
                    ((u) it2.next()).f7633e = false;
                }
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    com.google.android.libraries.navigation.internal.nu.aq aqVar2 = (com.google.android.libraries.navigation.internal.nu.aq) it3.next();
                    if (!d(aqVar2)) {
                        return aqVar2;
                    }
                }
                uVar = (u) this.f7650b.get(0);
            }
            uVar.f7633e = true;
            return uVar.f7631c;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.w
    @Nullable
    public final com.google.android.libraries.navigation.internal.nu.aq a(List list, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        boolean z6;
        int iA;
        ArrayList arrayList = new ArrayList(list);
        new HashSet();
        synchronized (this) {
            z6 = this.f7653e;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            com.google.android.libraries.navigation.internal.nu.aq aqVar = (com.google.android.libraries.navigation.internal.nu.aq) arrayList.get(i7);
            com.google.android.libraries.navigation.internal.nu.ar arVarB = aqVar.b();
            if ((!z6 && !(arVarB instanceof com.google.android.libraries.navigation.internal.nu.u)) || (!d(aqVar) && (iA = aqVar.a()) >= 0 && f7649a[iA] > 10)) {
                arrayList.remove(i7);
                i7--;
            }
            i7++;
        }
        com.google.android.libraries.navigation.internal.nu.aq aqVar2 = arrayList.isEmpty() ? null : (com.google.android.libraries.navigation.internal.nu.aq) arrayList.get(0);
        if (aqVar2 != null && ((!(aqVar2.b() instanceof com.google.android.libraries.navigation.internal.nu.o) || ((ed) aqVar2.b().r()).f11880n != Integer.MAX_VALUE) && aqVar2.a() != -1)) {
            Executor executor = this.f7652d;
            final da daVar = this.f7651c;
            Objects.requireNonNull(daVar);
            executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.x
                @Override // java.lang.Runnable
                public final void run() {
                    daVar.k();
                }
            });
        }
        if (aqVar2 != null && d(aqVar2)) {
            return f(arrayList, zVar);
        }
        b();
        return aqVar2;
    }

    final synchronized void b() {
        this.f7650b.clear();
    }

    public final synchronized void c(boolean z6) {
        this.f7653e = z6;
    }

    final synchronized void e() {
        fu.n(this.f7654f);
    }
}
