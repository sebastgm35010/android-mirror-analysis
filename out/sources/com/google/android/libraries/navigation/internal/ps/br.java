package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f32576a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ps.br");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f32577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acf.a f32578c;

    public br(com.google.android.libraries.navigation.internal.acf.a aVar) {
        this.f32578c = aVar;
        this.f32577b = ht.f(aVar.a());
        for (int i7 = 0; i7 < aVar.a(); i7++) {
            this.f32577b.add(new bq((int) aVar.p(aVar.f12490c.b(i7), aVar.f12490c.a(i7)), i7));
        }
    }

    public final long a(long j7, ey eyVar) {
        if (eyVar.isEmpty()) {
            return j7;
        }
        int size = this.f32577b.size();
        for (int i7 = 0; i7 < size; i7++) {
            bq bqVar = (bq) this.f32577b.get(i7);
            if (eyVar.f(bqVar.f32573a)) {
                if (bqVar.f32575c != -1) {
                    bqVar.a(this.f32578c);
                }
                com.google.android.libraries.navigation.internal.afb.ce ceVar = bqVar.f32574b;
                if (ceVar != null) {
                    long jT = ceVar.t(j7);
                    if (jT != -1) {
                        j7 = jT;
                    }
                }
            }
        }
        return j7;
    }
}
