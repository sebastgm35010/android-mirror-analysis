package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ca {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ca f32604g = x().a();

    public static bz x() {
        a aVar = new a();
        lx lxVar = lx.f40159a;
        if (lxVar == null) {
            throw new NullPointerException("Null featuresForRestrictedZoneHighlighting");
        }
        aVar.f32325e = lxVar;
        return aVar;
    }

    public abstract bz a();

    public abstract er b();

    public abstract fu c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract String g();

    public abstract void h();

    public abstract int hashCode();

    public abstract void i();

    public abstract void j();

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n();

    public abstract void o();

    public abstract void p();

    public abstract void q();

    public abstract void r();

    public abstract void s();

    public abstract void t();

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.h();
        akVarB.g("highlightIdForRAP", null);
        akVarB.g("mapsEngineInfo", null);
        akVarB.g("entityForSpotlightHighlighting", null);
        akVarB.g("contextForSpotlightHighlighting", null);
        akVarB.g("spotlightClientType", null);
        akVarB.g("spotlightExperiments", b());
        akVarB.g("customRestyleDescription", d());
        akVarB.g("searchPipeMetadata", null);
        akVarB.g("buildingSelectionPipeMetadata", null);
        akVarB.g("selectedPoisForLoreRecBoosting", null);
        akVarB.g("placeViewsForLoreRecBoosting", null);
        akVarB.g("majorEventPaintRequest", null);
        akVarB.g("paintTemplateFingerprint", f());
        akVarB.g("mapviewStyleTableId", e());
        akVarB.g("travelHighlightInfo", null);
        akVarB.g("featuresForRestrictedZoneHighlighting", c());
        akVarB.g("currentUserLocation", null);
        akVarB.g("evcsVisualizationOptions", null);
        return akVarB.toString();
    }

    public abstract void u();

    public abstract void v();

    public abstract void w();

    public final ca y(ca caVar) {
        bz bzVarA = a();
        b bVar = (b) caVar;
        String str = bVar.f32487b;
        a aVar = (a) bzVarA;
        aVar.f32321a = null;
        aVar.f32322b = bVar.f32488c;
        return bzVarA.a();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public final ca z(String str, String str2, int i7) {
        bz bzVarA = a();
        boolean z6 = i7 == 2;
        if (!z6 || com.google.android.libraries.navigation.internal.ya.aq.c(str)) {
            ((a) bzVarA).f32323c = null;
            if (!z6) {
                str2 = null;
            }
            ((a) bzVarA).f32324d = str2;
            return bzVarA.a();
        }
        ((a) bzVarA).f32323c = str;
        if (com.google.android.libraries.navigation.internal.ya.aq.c(str2)) {
            str2 = null;
        }
        ((a) bzVarA).f32324d = str2;
        return bzVarA.a();
    }
}
