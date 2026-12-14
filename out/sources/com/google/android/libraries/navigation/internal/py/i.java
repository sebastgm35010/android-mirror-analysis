package com.google.android.libraries.navigation.internal.py;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.ps.ca;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f32990a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.py.i");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca f32991b;

    public i(ca caVar) {
        this.f32991b = caVar;
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(@Nullable com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        for (int i7 = 0; i7 < ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12584d.size(); i7++) {
            int iA = com.google.android.libraries.navigation.internal.acg.w.a(agVar.c(i7).f12886c);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.acg.w.f12873a;
            }
            if (iA == com.google.android.libraries.navigation.internal.acg.w.f12879g && agVar.c(i7).f12887d.equals("evcs")) {
                if (i7 == -1) {
                    break;
                } else {
                    return;
                }
            }
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f32990a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1062)).p("Paint request template does not have evcs Layer.");
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
