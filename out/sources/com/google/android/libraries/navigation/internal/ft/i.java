package com.google.android.libraries.navigation.internal.ft;

import com.google.android.libraries.navigation.internal.afc.fb;
import com.google.android.libraries.navigation.internal.afc.fo;
import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f24463a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f24464b = new fo();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f24466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24467e;

    public i(int i7, int i8, int i9) {
        this.f24465c = i7;
        this.f24466d = ((long) i8) * 60000;
        this.f24467e = ((long) i9) * 60000;
    }

    private final void h(com.google.android.libraries.navigation.internal.kh.a aVar, long j7) {
        String strD;
        if (aVar.ai()) {
            strD = null;
        } else {
            long j8 = this.f24467e;
            if (j8 == this.f24466d || !(aVar instanceof com.google.android.libraries.navigation.internal.kh.d)) {
                return;
            }
            if (j8 != 0 && aVar.b() <= j7) {
                return;
            } else {
                strD = ((com.google.android.libraries.navigation.internal.kh.d) aVar).d();
            }
        }
        String strE = aVar.e();
        if (strE != null) {
            if (strD != null) {
                strE = strE.concat(strD);
            }
            this.f24464b.put(strE, aVar);
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.libraries.navigation.internal.afc.ey, java.util.Map] */
    private final void i(int i7, long j7) {
        if (this.f24465c != 0) {
            while (this.f24463a.size() > i7) {
                com.google.android.libraries.navigation.internal.kh.a aVar = (com.google.android.libraries.navigation.internal.kh.a) this.f24463a.removeFirst();
                if (aVar.ai()) {
                    h(aVar, 0L);
                }
                if (aVar.b() + j.f24470c > j7) {
                    break;
                }
            }
            this.f24464b.b().removeIf(new Predicate() { // from class: com.google.android.libraries.navigation.internal.ft.h
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return !((com.google.android.libraries.navigation.internal.kh.a) ((Map.Entry) obj).getValue()).ai();
                }
            });
        }
    }

    public final int a() {
        return this.f24463a.size() + ((fo) this.f24464b).f19863h;
    }

    public final void b(com.google.android.libraries.navigation.internal.kh.a aVar) {
        this.f24463a.addLast(aVar);
        long jB = aVar.b();
        i(this.f24465c, jB);
        f(jB);
    }

    public final void c(List list, long j7) {
        long j8 = j7 - this.f24466d;
        gi giVarListIterator = ((fb) ((com.google.android.libraries.navigation.internal.afc.k) this.f24464b).values()).listIterator();
        while (giVarListIterator.hasNext()) {
            com.google.android.libraries.navigation.internal.kh.a aVar = (com.google.android.libraries.navigation.internal.kh.a) giVarListIterator.next();
            if (aVar.ai() || this.f24467e == 0 || aVar.b() > j8) {
                list.add(aVar);
            }
        }
        list.addAll(this.f24463a);
    }

    public final void d() {
        this.f24463a.clear();
        this.f24464b.clear();
    }

    public final void e(int i7, int i8, int i9) {
        this.f24465c = i7;
        this.f24466d = ((long) i8) * 60000;
        this.f24467e = ((long) i9) * 60000;
    }

    public final void f(long j7) {
        long j8 = this.f24466d;
        if (j8 == 0) {
            return;
        }
        long j9 = j7 - j8;
        long j10 = j7 - this.f24467e;
        while (!this.f24463a.isEmpty() && ((com.google.android.libraries.navigation.internal.kh.a) this.f24463a.peekFirst()).b() <= j9) {
            h((com.google.android.libraries.navigation.internal.kh.a) this.f24463a.removeFirst(), j10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(float f7, long j7, com.google.android.libraries.navigation.internal.kh.e eVar) {
        i((int) (a() * f7), j7);
        if (eVar != 0) {
            com.google.android.libraries.navigation.internal.kh.a aVar = (com.google.android.libraries.navigation.internal.kh.a) this.f24463a.peekFirst();
            if (aVar != null) {
                j7 = Math.max(aVar.b() - 1, 0L);
            }
            ((com.google.android.libraries.navigation.internal.kh.c) eVar).f27659q = j7;
            this.f24463a.addFirst(eVar);
            long jB = eVar.b();
            i(this.f24465c, jB);
            f(jB);
        }
    }
}
