package com.google.android.libraries.navigation.internal.pt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ah implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f32819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32820b;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.ye.j f32821a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pt.ah$a");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f32822b = new ArrayList();

        public final ah a() {
            ArrayList arrayList = new ArrayList(this.f32822b);
            Collections.sort(arrayList, new Comparator() { // from class: com.google.android.libraries.navigation.internal.pt.ag
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    ai aiVar = (ai) obj;
                    ai aiVar2 = (ai) obj2;
                    if (!aiVar.a() || aiVar2.a()) {
                        return (aiVar.a() || !aiVar2.a()) ? 0 : 1;
                    }
                    return -1;
                }
            });
            return new ah(arrayList);
        }

        public final void b(int i7, o oVar, float f7) {
            if (f7 < 0.0f || f7 >= 1.0f) {
                ((com.google.android.libraries.navigation.internal.ye.h) f32821a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1056)).p("threshold must be in range [0:1). Scorer will not be added.");
            } else {
                this.f32822b.add(new ai(oVar, true, i7, f7));
            }
        }

        public final void c(o oVar) {
            this.f32822b.add(new ai(oVar, true, 0, 0.0f));
        }

        public final void d(int i7, o oVar) {
            this.f32822b.add(new ai(oVar, true, i7, Float.POSITIVE_INFINITY));
        }

        public final void e(int i7, o oVar) {
            this.f32822b.add(new ai(oVar, false, i7, Float.POSITIVE_INFINITY));
        }
    }

    public ah(List list) {
        this.f32819a = list;
        Iterator it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            i7 += ((ai) it.next()).f32825c;
        }
        this.f32820b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        Iterator it = this.f32819a.iterator();
        float f7 = 0.0f;
        while (true) {
            if (!it.hasNext()) {
                int i7 = this.f32820b;
                if (i7 > 0) {
                    return f7 / i7;
                }
                return 0.5f;
            }
            ai aiVar = (ai) it.next();
            o oVar = aiVar.f32823a;
            float fA = oVar.a(fVar, qVar, zVar, bVar);
            if (fA < -1.0E-6f || fA > 1.000001f || Float.isNaN(fA)) {
                new IllegalStateException("Scorer '" + oVar.getClass().getSimpleName() + "' returned a value outside the valid range [0.0, 1.0] -/+ 1.0E-6: " + fA);
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1060)).p("Callout position scoring error");
            }
            float fMax = Float.isNaN(fA) ? 0.5f : Math.max(0.0f, Math.min(1.0f, fA));
            if (fMax > aiVar.f32826d) {
                return aiVar.f32824b ? 0.0f : 1.0f;
            }
            if (aiVar.f32824b) {
                fMax = 1.0f - fMax;
            }
            f7 += fMax * aiVar.f32825c;
        }
    }
}
