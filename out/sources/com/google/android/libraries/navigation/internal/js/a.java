package com.google.android.libraries.navigation.internal.js;

import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.adh.ac;
import com.google.android.libraries.navigation.internal.adh.ah;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.y;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.yq.g;
import com.google.android.libraries.navigation.internal.yw.d;
import com.google.android.libraries.navigation.internal.yw.e;
import com.google.android.libraries.navigation.internal.yw.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f26935a = j.e("com.google.android.libraries.navigation.internal.js.a");

    public static d a(String str) {
        String[] strArrSplit;
        int length;
        if (aq.c(str) || (length = (strArrSplit = str.split(":")).length) > 2) {
            return null;
        }
        com.google.android.libraries.navigation.internal.yw.c cVar = (com.google.android.libraries.navigation.internal.yw.c) d.f42059a.q();
        String str2 = strArrSplit[0];
        if (!aq.c(str2)) {
            f fVarB = b(str2);
            if (fVarB == null) {
                return null;
            }
            if (!cVar.f15117b.G()) {
                cVar.x();
            }
            d dVar = (d) cVar.f15117b;
            dVar.f42062c = fVarB;
            dVar.f42061b |= 1;
        }
        if (length == 2) {
            String str3 = strArrSplit[1];
            if (!str3.isEmpty()) {
                try {
                    long j7 = Integer.parseInt(str3);
                    if (!cVar.f15117b.G()) {
                        cVar.x();
                    }
                    d dVar2 = (d) cVar.f15117b;
                    dVar2.f42061b |= 2;
                    dVar2.f42063d = j7;
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
        }
        return (d) cVar.v();
    }

    public static f b(String str) {
        if (aq.c(str)) {
            return null;
        }
        e eVar = (e) f.f42065a.q();
        try {
            ac acVarK = ac.K(g.f40602e.j(str));
            long jI = ((long) ((y) acVarK).i()) & 4294967295L;
            long j7 = ((y) acVarK).j();
            int iJ = ((y) acVarK).j();
            int i7 = iJ >> 24;
            int i8 = iJ & ViewCompat.MEASURED_SIZE_MASK;
            int i9 = (i7 + 10) & 255;
            int iJ2 = ((y) acVarK).j();
            if (!eVar.f15117b.G()) {
                eVar.x();
            }
            bi biVar = eVar.f15117b;
            f fVar = (f) biVar;
            fVar.f42067b |= 1;
            fVar.f42068c = (jI * 1000000) + j7;
            if (!biVar.G()) {
                eVar.x();
            }
            bi biVar2 = eVar.f15117b;
            f fVar2 = (f) biVar2;
            fVar2.f42067b |= 2;
            fVar2.f42069d = (i9 << 24) | i8;
            if (!biVar2.G()) {
                eVar.x();
            }
            f fVar3 = (f) eVar.f15117b;
            fVar3.f42067b |= 4;
            fVar3.f42070e = iJ2;
            return (f) eVar.v();
        } catch (IOException | IllegalArgumentException unused) {
            return null;
        }
    }

    public static String c(String str, int i7) {
        return str + ":" + String.valueOf(i7);
    }

    public static String d(f fVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ah ahVar = new ah(byteArrayOutputStream, 4096);
        try {
            long j7 = fVar.f42068c;
            ahVar.j((int) (j7 / 1000000));
            ahVar.n((int) (j7 % 1000000));
            ahVar.w(fVar.f42069d - 167772160);
            ahVar.w(fVar.f42070e);
            ahVar.aw();
        } catch (IOException e7) {
            ((h) ((h) f26935a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 717)).p("EventIdMessage couldn't be encoded");
        }
        return g.f40602e.f().i(byteArrayOutputStream.toByteArray());
    }
}
