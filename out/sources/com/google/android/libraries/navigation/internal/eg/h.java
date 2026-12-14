package com.google.android.libraries.navigation.internal.eg;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.abd.ex;
import com.google.android.libraries.navigation.internal.abd.ez;
import com.google.android.libraries.navigation.internal.abd.fa;
import com.google.android.libraries.navigation.internal.acr.y;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.mu.x;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bq.d f23891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f23892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f23893c;

    public h(a aVar, k kVar, com.google.android.libraries.navigation.internal.bq.d dVar) {
        this.f23892b = aVar;
        this.f23893c = kVar;
        this.f23891a = dVar;
    }

    public static y g(ez ezVar) {
        switch (ezVar.ordinal()) {
            case 1:
                return y.INCIDENT_CRASH;
            case 2:
                return y.INCIDENT_FIXED_CAMERA;
            case 3:
                return y.INCIDENT_MOBILE_CAMERA;
            case 4:
                return y.INCIDENT_SUSPECTED_JAM;
            case 5:
                return y.INCIDENT_CONSTRUCTION;
            case 6:
                return y.INCIDENT_LANE_CLOSURE;
            case 7:
                return y.INCIDENT_STALLED_VEHICLE;
            case 8:
                return y.INCIDENT_OBJECT_ON_ROAD;
            case 9:
            default:
                return null;
            case 10:
                return y.INCIDENT_SUSPECTED_CLOSURE;
            case 11:
                return y.INCIDENT_POLICE_PRESENCE;
            case 12:
                return y.INCIDENT_MOBILE_SPEED_CAMERA;
        }
    }

    public abstract x a(ex exVar);

    public abstract x b(ex exVar);

    public final ah c(ah ahVar, x xVar, x xVar2) {
        if (ahVar == null) {
            ahVar = ai.c();
        }
        return this.f23893c.a() ? com.google.android.libraries.navigation.internal.ai.c.a(com.google.android.libraries.navigation.internal.mu.j.j(ahVar, xVar2), 1.0f, xVar) : ahVar;
    }

    public final com.google.android.libraries.navigation.internal.un.b d(fa faVar) {
        if (!this.f23893c.a()) {
            return new com.google.android.libraries.navigation.internal.un.a(faVar.f10331d, faVar.f10332e);
        }
        String str = faVar.f10333f;
        return new com.google.android.libraries.navigation.internal.un.a(str, str);
    }

    public final er e(List list) {
        final HashSet hashSet = new HashSet();
        return da.c(list).b(new as() { // from class: com.google.android.libraries.navigation.internal.eg.d
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                ez ezVarB = ez.b(((fa) obj).f10330c);
                if (ezVarB == null) {
                    ezVarB = ez.UNKNOWN_USER_INCIDENT_TYPE;
                }
                return ezVarB != ez.INCIDENT_SUSPECTED_CLOSURE;
            }
        }).b(new as() { // from class: com.google.android.libraries.navigation.internal.eg.e
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                fa faVar = (fa) obj;
                ez ezVarB = ez.b(faVar.f10330c);
                if (ezVarB == null) {
                    ezVarB = ez.UNKNOWN_USER_INCIDENT_TYPE;
                }
                if (ezVarB == ez.INCIDENT_POLICE_PRESENCE) {
                    return false;
                }
                ez ezVarB2 = ez.b(faVar.f10330c);
                if (ezVarB2 == null) {
                    ezVarB2 = ez.UNKNOWN_USER_INCIDENT_TYPE;
                }
                return ezVarB2 != ez.INCIDENT_MOBILE_SPEED_CAMERA;
            }
        }).b(new as() { // from class: com.google.android.libraries.navigation.internal.eg.f
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                fa faVar = (fa) obj;
                ez ezVarB = ez.b(faVar.f10330c);
                if (ezVarB == null) {
                    ezVarB = ez.UNKNOWN_USER_INCIDENT_TYPE;
                }
                Set set = hashSet;
                if (set.contains(ezVarB)) {
                    return false;
                }
                ez ezVarB2 = ez.b(faVar.f10330c);
                if (ezVarB2 == null) {
                    ezVarB2 = ez.UNKNOWN_USER_INCIDENT_TYPE;
                }
                set.add(ezVarB2);
                return true;
            }
        }).e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fa f(List list, y yVar) {
        er erVarE = e(list);
        int size = erVarE.size();
        int i7 = 0;
        while (i7 < size) {
            fa faVar = (fa) erVarE.get(i7);
            ez ezVarB = ez.b(faVar.f10330c);
            if (ezVarB == null) {
                ezVarB = ez.UNKNOWN_USER_INCIDENT_TYPE;
            }
            i7++;
            if (yVar == g(ezVarB)) {
                return faVar;
            }
        }
        return null;
    }

    public abstract CharSequence h(Resources resources);

    public abstract CharSequence i(Resources resources);

    public abstract CharSequence j(Resources resources);

    public abstract CharSequence k(Resources resources, com.google.android.libraries.navigation.internal.sx.d dVar);

    public abstract CharSequence l(Resources resources);

    public final Integer m(int i7) {
        if (i7 == 0) {
            throw null;
        }
        switch (i7 - 1) {
            case 1:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.at);
            case 2:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aw);
            case 3:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aV);
            case 4:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aF);
            case 5:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.az);
            case 6:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aI);
            case 7:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aC);
            case 8:
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aO);
            default:
                return null;
        }
    }
}
