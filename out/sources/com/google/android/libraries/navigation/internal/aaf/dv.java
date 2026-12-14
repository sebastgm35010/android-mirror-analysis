package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.FeatureType;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.yc.lx;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class dv extends com.google.android.libraries.navigation.internal.lr.m implements em {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6542b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private en f6546f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bm f6544d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6545e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    final ArrayList f6543c = new ArrayList();

    public dv(en enVar, bm bmVar) {
        this.f6541a = j(enVar);
        this.f6546f = enVar;
        com.google.android.libraries.navigation.internal.aeo.ab.d();
    }

    private static final boolean j(en enVar) {
        return enVar == en.TIER_PREMIUM;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.n
    public final boolean a() {
        return this.f6541a;
    }

    public final Set b() {
        return lx.f40159a;
    }

    public final Set c() {
        return lx.f40159a;
    }

    final void d(com.google.android.libraries.navigation.internal.lq.at atVar) {
        this.f6543c.add(atVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    final void e() {
        String strConcat;
        String str = "For capability in capabilities, log:\n\"AdvancedMarkers: " + this.f6541a;
        if (this.f6541a) {
            strConcat = "\n";
        } else {
            String str2 = this.f6542b;
            if (com.google.android.libraries.navigation.internal.ya.aq.c(str2)) {
                strConcat = "\n";
            } else {
                strConcat = ": ".concat(String.valueOf(str2));
            }
        }
        com.google.android.libraries.navigation.internal.aad.p.a(3, str.concat(strConcat) + "\"Data-driven styling: false", new Object[0]);
    }

    final void f(String str, String str2, String str3) {
        String strConcat;
        if (this.f6546f != en.TIER_PREMIUM) {
            strConcat = "%s: The map is initialized without a valid Map ID, that will prevent use of data-driven styling.";
        } else if (com.google.android.libraries.navigation.internal.aeo.s.c() && b().isEmpty() && c().isEmpty()) {
            strConcat = "%s: The Map Style does not have any Datasets or FeatureLayers configured for data-driven styling.";
        } else if (com.google.android.libraries.navigation.internal.aeo.s.c() && str2 != null && !g(str2)) {
            strConcat = "%s: The Map Style does not have the following Dataset ID associated with it: ".concat(str2);
        } else if (str.equals(FeatureType.DATASET) || !c().isEmpty()) {
            strConcat = (str.equals(FeatureType.DATASET) || h(str)) ? "" : "%s: The Map Style does not have the following FeatureLayer configured for data-driven styling: ".concat(str);
        } else {
            strConcat = "%s: The Map Style does not have any FeatureLayers configured for data-driven styling.";
        }
        if (strConcat.isEmpty()) {
            return;
        }
        com.google.android.libraries.navigation.internal.aad.p.c(String.format(strConcat, "FeatureLayer"));
    }

    final boolean g(String str) {
        return false;
    }

    final boolean h(String str) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.em
    public final void i(en enVar, int i7) {
        this.f6546f = enVar;
        boolean zJ = j(enVar);
        boolean z6 = this.f6541a;
        if (zJ != z6) {
            boolean z7 = !z6;
            this.f6541a = z7;
            if (i7 == 2) {
                this.f6542b = "Capabilities requiring a Map ID will no longer be available due to billing quota outage.";
            } else {
                this.f6542b = "";
            }
            com.google.android.libraries.navigation.internal.aad.p.a(4, "Map capabilities changed. Capabilities available for the Map ID: ".concat(true != z7 ? "" : "AdvancedMarkers, ").concat("").concat("See debug log level for details.\n"), new Object[0]);
            e();
            com.google.android.libraries.navigation.internal.aeo.ab.d();
            ArrayList arrayList = this.f6543c;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                try {
                    ((com.google.android.libraries.navigation.internal.lq.at) arrayList.get(i8)).aG(this);
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                }
            }
        }
    }
}
