package com.google.android.libraries.navigation.internal.gk;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.db;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class o implements br {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* synthetic */ Object a() {
        int i7 = q.f25034b;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationParameters.getDefaultCameraParameters");
        try {
            ArrayList arrayList = new ArrayList();
            nk it = er.r(db.CAMERA_2D_NORTH_UP, db.CAMERA_2D_HEADING_UP).iterator();
            while (it.hasNext()) {
                db dbVar = (db) it.next();
                q.E(arrayList, dbVar, false, false, 14.5f, 15.0f, 15.75f, 18.5f, 15.75f, 15.75f);
                q.E(arrayList, dbVar, true, false, 15.5f, 16.0f, 16.75f, 16.75f, 15.75f, 16.75f);
                q.E(arrayList, dbVar, false, true, 14.75f, 16.0f, 16.0f, 16.0f, 17.75f, 16.0f);
                q.E(arrayList, dbVar, true, true, 15.5f, 16.25f, 17.5f, 17.5f, 17.75f, 17.5f);
            }
            db dbVar2 = db.CAMERA_3D;
            q.E(arrayList, dbVar2, false, false, 15.0f, 16.25f, 17.25f, 18.5f, 17.25f, 17.25f);
            q.E(arrayList, dbVar2, true, false, 15.0f, 16.5f, 17.75f, 17.75f, 17.25f, 17.75f);
            q.E(arrayList, dbVar2, false, true, 15.0f, 17.75f, 17.75f, 17.75f, 17.75f, 17.75f);
            q.E(arrayList, dbVar2, true, true, 15.0f, 18.0f, 18.0f, 18.0f, 17.75f, 18.0f);
            if (dVarB != null) {
                Trace.endSection();
            }
            return arrayList;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
