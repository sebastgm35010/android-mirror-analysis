package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.ps.ca;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ae implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca f32972a;

    public ae(ca caVar) {
        this.f32972a = caVar;
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        for (int i7 = 0; i7 < ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12584d.size(); i7++) {
            int iA = com.google.android.libraries.navigation.internal.acg.w.a(agVar.c(i7).f12886c);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.acg.w.f12873a;
            }
            if (iA == com.google.android.libraries.navigation.internal.acg.w.f12879g) {
                String str = agVar.c(i7).f12887d;
                if (str.equals("categorical-search") || str.equals("categorical-search-results-injection") || str.equals("hotel-categorical-search") || str.equals("hotel-categorical-search-injection") || str.equals("spotlit")) {
                    return;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
