package com.google.android.libraries.navigation.internal.p002do;

import android.location.GnssStatus;
import androidx.annotation.RequiresApi;
import com.google.android.libraries.navigation.internal.kb.j;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.kd.ag;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(24)
final class ao extends GnssStatus.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f23009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23010b = 0;

    public ao(ap apVar) {
        this.f23009a = apVar;
    }

    @Override // android.location.GnssStatus.Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        int satelliteCount = gnssStatus.getSatelliteCount();
        float[] fArrCopyOf = new float[satelliteCount];
        float[] fArrCopyOf2 = new float[satelliteCount];
        float f7 = -1.0f;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < satelliteCount; i9++) {
            float cn0DbHz = gnssStatus.getCn0DbHz(i9);
            if (gnssStatus.usedInFix(i9)) {
                fArrCopyOf[i7] = cn0DbHz;
                i7++;
            }
            if (cn0DbHz > 22.0f) {
                fArrCopyOf2[i9] = cn0DbHz;
                i8++;
            }
            if (f7 < cn0DbHz) {
                f7 = cn0DbHz;
            }
        }
        if (i7 < satelliteCount) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i7);
        }
        Arrays.sort(fArrCopyOf);
        if (i8 < satelliteCount) {
            fArrCopyOf2 = Arrays.copyOf(fArrCopyOf2, i8);
        }
        Arrays.sort(fArrCopyOf2);
        if (i8 < 5 || i7 != 0) {
            this.f23010b = 0;
        } else {
            int i10 = this.f23010b + 1;
            this.f23010b = i10;
            if (i10 > 100) {
                int i11 = ap.f23011f;
                a aVar = this.f23009a.f23015c;
                if (aVar != null) {
                    ((j) aVar.a(ag.f27341k)).b(20);
                }
                this.f23010b = 0;
            }
        }
        if (i7 == 0) {
            fArrCopyOf = fArrCopyOf2;
        }
        int i12 = i7 != 0 ? i7 : i8;
        ap apVar = this.f23009a;
        float fA = ap.a(fArrCopyOf);
        if (!apVar.f23016d.a(fArrCopyOf)) {
            ap apVar2 = this.f23009a;
            apVar2.f23017e.a(i12, satelliteCount, f7, fA, apVar2.f23013a.c() + 2000 < 2000);
        } else {
            a aVar2 = this.f23009a.f23015c;
            if (aVar2 != null) {
                ((j) aVar2.a(ag.f27341k)).b(19);
            }
        }
    }
}
