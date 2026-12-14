package com.google.android.libraries.navigation.internal.yc;

import java.util.Collections;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes4.dex */
public final class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collector f39750a = Collector.of(new Supplier() { // from class: com.google.android.libraries.navigation.internal.yc.bb
        @Override // java.util.function.Supplier
        public final Object get() {
            return new em();
        }
    }, new BiConsumer() { // from class: com.google.android.libraries.navigation.internal.yc.be
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((em) obj).h(obj2);
        }
    }, new BinaryOperator() { // from class: com.google.android.libraries.navigation.internal.yc.bf
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            em emVar = (em) obj;
            em emVar2 = (em) obj2;
            emVar.a(emVar2.f39851a, emVar2.f39852b);
            return emVar;
        }
    }, new Function() { // from class: com.google.android.libraries.navigation.internal.yc.bg
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((em) obj).g();
        }
    }, new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Collector f39751b = Collector.of(new Supplier() { // from class: com.google.android.libraries.navigation.internal.yc.bh
        @Override // java.util.function.Supplier
        public final Object get() {
            return new fs();
        }
    }, new BiConsumer() { // from class: com.google.android.libraries.navigation.internal.yc.bi
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((fs) obj).g(obj2);
        }
    }, new BinaryOperator() { // from class: com.google.android.libraries.navigation.internal.yc.bj
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((fs) obj).h((fs) obj2);
        }
    }, new Function() { // from class: com.google.android.libraries.navigation.internal.yc.bk
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((fs) obj).i();
        }
    }, new Collector.Characteristics[0]);

    static {
        Collector.of(new Supplier() { // from class: com.google.android.libraries.navigation.internal.yc.bl
            @Override // java.util.function.Supplier
            public final Object get() {
                return new fp();
            }
        }, new BiConsumer() { // from class: com.google.android.libraries.navigation.internal.yc.bm
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((fp) obj).a((ln) obj2);
            }
        }, new BinaryOperator() { // from class: com.google.android.libraries.navigation.internal.yc.bc
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                fp fpVar = (fp) obj;
                Iterator it = ((fp) obj2).f39904a.iterator();
                while (it.hasNext()) {
                    fpVar.a((ln) it.next());
                }
                return fpVar;
            }
        }, new Function() { // from class: com.google.android.libraries.navigation.internal.yc.bd
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ln lnVar;
                fp fpVar = (fp) obj;
                em emVar = new em(fpVar.f39904a.size());
                Collections.sort(fpVar.f39904a, lm.f40138a);
                gv gvVarI = gx.i(fpVar.f39904a.iterator());
                while (gvVarI.hasNext()) {
                    ln lnVarD = (ln) gvVarI.next();
                    while (gvVarI.hasNext()) {
                        ln lnVar2 = (ln) gvVarI.a();
                        if (!lnVarD.h(lnVar2)) {
                            break;
                        }
                        int iA = lnVarD.f40140b.a(lnVar2.f40140b);
                        int iA2 = lnVarD.f40141c.a(lnVar2.f40141c);
                        if (iA >= 0 && iA2 <= 0) {
                            lnVar = lnVarD;
                        } else if (iA > 0 || iA2 < 0) {
                            cr crVar = iA >= 0 ? lnVarD.f40140b : lnVar2.f40140b;
                            cr crVar2 = iA2 <= 0 ? lnVarD.f40141c : lnVar2.f40141c;
                            com.google.android.libraries.navigation.internal.ya.ar.i(crVar.a(crVar2) <= 0, "intersection is undefined for disconnected ranges %s and %s", lnVarD, lnVar2);
                            lnVar = new ln(crVar, crVar2);
                        } else {
                            lnVar = lnVar2;
                        }
                        com.google.android.libraries.navigation.internal.ya.ar.i(lnVar.i(), "Overlapping ranges not permitted but found %s overlapping %s", lnVarD, lnVar2);
                        lnVarD = lnVarD.d((ln) gvVarI.next());
                    }
                    emVar.h(lnVarD);
                }
                er erVarG = emVar.g();
                if (erVarG.isEmpty()) {
                    return fr.f39906a;
                }
                return (((lr) erVarG).f40144c == 1 && ((ln) go.e(erVarG)).equals(ln.f40139a)) ? fr.f39907b : new fr(erVarG);
            }
        }, new Collector.Characteristics[0]);
    }
}
