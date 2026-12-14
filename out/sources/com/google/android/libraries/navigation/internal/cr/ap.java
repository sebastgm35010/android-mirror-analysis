package com.google.android.libraries.navigation.internal.cr;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.fh;
import com.google.android.libraries.navigation.internal.ace.fi;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.hx;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.afa.fa;
import com.google.android.libraries.navigation.internal.afa.fc;
import java.io.IOException;
import java.io.StringWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ap {
    public static com.google.android.libraries.navigation.internal.nu.an a(Resources resources, int i7, com.google.android.libraries.navigation.internal.nu.au auVar, com.google.android.libraries.geo.mapcore.renderer.cj cjVar, int i8) {
        String string;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i7);
        StringWriter stringWriter = new StringWriter();
        stringWriter.write("data:image/png;base64,");
        com.google.android.libraries.navigation.internal.yq.e eVar = new com.google.android.libraries.navigation.internal.yq.e((com.google.android.libraries.navigation.internal.yq.f) com.google.android.libraries.navigation.internal.yq.g.f40601d, stringWriter);
        if (bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 100, eVar)) {
            try {
                eVar.close();
            } catch (IOException unused) {
            }
            string = stringWriter.toString();
        } else {
            string = "";
        }
        List<com.google.android.libraries.navigation.internal.bu.e> listB = com.google.android.libraries.navigation.internal.bu.f.b(com.google.android.libraries.navigation.internal.bu.f.f21245b, 1.0f, com.google.android.libraries.navigation.internal.bu.f.f21244a);
        fv fvVar = (fv) fy.f12099a.q();
        for (com.google.android.libraries.navigation.internal.bu.e eVar2 : listB) {
            fh fhVar = (fh) fi.f12037a.q();
            int i9 = hx.f12258a;
            if (i9 == 0) {
                throw null;
            }
            if (!fhVar.f15117b.G()) {
                fhVar.x();
            }
            fi fiVar = (fi) fhVar.f15117b;
            fiVar.f12039b |= 1024;
            fiVar.f12050m = i9;
            hy hyVar = (hy) hz.f12260a.q();
            int iA = (eVar2.a() * 8) / i8;
            if (!hyVar.f15117b.G()) {
                hyVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar = hyVar.f15117b;
            hz hzVar = (hz) biVar;
            hzVar.f12262b |= 8;
            hzVar.f12265e = iA;
            int i10 = 16 / i8;
            if (!biVar.G()) {
                hyVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar2 = hyVar.f15117b;
            hz hzVar2 = (hz) biVar2;
            hzVar2.f12262b |= 256;
            hzVar2.f12269i = i10;
            if (!biVar2.G()) {
                hyVar.x();
            }
            hz hzVar3 = (hz) hyVar.f15117b;
            string.getClass();
            hzVar3.f12262b |= 64;
            hzVar3.f12268h = string;
            fhVar.c(hyVar);
            int i11 = cjVar.f4784k;
            if (!fhVar.f15117b.G()) {
                fhVar.x();
            }
            fi fiVar2 = (fi) fhVar.f15117b;
            fiVar2.f12039b |= 4;
            fiVar2.f12044g = i11;
            fi fiVar3 = (fi) fhVar.v();
            da daVar = (da) db.f11764a.q();
            int iB = eVar2.b();
            if (!daVar.f15117b.G()) {
                daVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar3 = daVar.f15117b;
            db dbVar = (db) biVar3;
            dbVar.f11766b |= 1;
            dbVar.f11767c = iB;
            if (!biVar3.G()) {
                daVar.x();
            }
            db dbVar2 = (db) daVar.f15117b;
            fiVar3.getClass();
            dbVar2.f11770f = fiVar3;
            dbVar2.f11766b |= 8;
            fvVar.c(daVar);
        }
        return auVar.a((fy) fvVar.v());
    }

    public static com.google.android.libraries.navigation.internal.ze.bh b(final com.google.android.libraries.navigation.internal.nu.an anVar) {
        final com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
        anVar.f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.cr.an
            @Override // java.lang.Runnable
            public final void run() {
                byVar.d(anVar);
            }
        });
        return byVar;
    }

    public static Set c(List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((com.google.android.libraries.navigation.internal.nu.p) it.next()).a());
        }
        return hashSet;
    }

    public static ey d(int i7) {
        return i7 == 2 ? new fa(61) : fc.f19260a;
    }
}
