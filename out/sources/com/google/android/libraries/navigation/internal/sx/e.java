package com.google.android.libraries.navigation.internal.sx;

import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.acr.y;
import com.google.android.libraries.navigation.internal.adz.f;
import com.google.android.libraries.navigation.internal.adz.o;
import com.google.android.libraries.navigation.internal.aef.kn;
import com.google.android.libraries.navigation.internal.yc.cu;
import com.google.android.libraries.navigation.internal.yc.jy;
import com.google.android.libraries.navigation.internal.ys.cf;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumMap f36242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumMap f36243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cu f36244c;

    static {
        EnumMap enumMapH = jy.h(dm.class);
        f36242a = enumMapH;
        EnumMap enumMapH2 = jy.h(dm.class);
        f36243b = enumMapH2;
        cu cuVar = new cu(dm.class, kn.class);
        f36244c = cuVar;
        dm dmVar = dm.INCIDENT_CRASH;
        enumMapH.put(dmVar, o.f16009x);
        dm dmVar2 = dm.INCIDENT_CONSTRUCTION;
        enumMapH.put(dmVar2, o.f16010y);
        dm dmVar3 = dm.INCIDENT_OTHER;
        cf cfVar = o.C;
        enumMapH.put(dmVar3, cfVar);
        dm dmVar4 = dm.INCIDENT_ROAD_CLOSED;
        enumMapH.put(dmVar4, o.F);
        dm dmVar5 = dm.INCIDENT_JAM;
        enumMapH.put(dmVar5, cfVar);
        dm dmVar6 = dm.INCIDENT_SPEED_CAMERA;
        enumMapH.put(dmVar6, o.H);
        dm dmVar7 = dm.INCIDENT_SPEED_TRAP;
        enumMapH.put(dmVar7, o.I);
        dm dmVar8 = dm.INCIDENT_SUSPECTED_JAM;
        enumMapH.put(dmVar8, cfVar);
        dm dmVar9 = dm.INCIDENT_SUSPECTED_CLOSURE;
        enumMapH.put(dmVar9, o.K);
        dm dmVar10 = dm.INCIDENT_LANE_CLOSURE;
        enumMapH.put(dmVar10, o.D);
        dm dmVar11 = dm.INCIDENT_STALLED_VEHICLE;
        enumMapH.put(dmVar11, o.J);
        dm dmVar12 = dm.INCIDENT_OBJECT_ON_ROAD;
        enumMapH.put(dmVar12, o.E);
        dm dmVar13 = dm.INCIDENT_ICE;
        enumMapH.put(dmVar13, o.B);
        dm dmVar14 = dm.INCIDENT_SNOW;
        enumMapH.put(dmVar14, o.G);
        dm dmVar15 = dm.INCIDENT_FOG;
        enumMapH.put(dmVar15, o.A);
        dm dmVar16 = dm.INCIDENT_FLOOD;
        enumMapH.put(dmVar16, o.f16011z);
        enumMapH2.put(dmVar, o.f15986a);
        enumMapH2.put(dmVar2, o.f15988c);
        enumMapH2.put(dmVar3, o.f15992g);
        enumMapH2.put(dmVar4, o.f15995j);
        cf cfVar2 = f.f15825a;
        enumMapH2.put(dmVar5, cfVar2);
        enumMapH2.put(dmVar6, o.f15997l);
        enumMapH2.put(dmVar7, o.f15998m);
        enumMapH2.put(dmVar8, cfVar2);
        enumMapH2.put(dmVar9, o.f16000o);
        enumMapH2.put(dmVar10, o.f15993h);
        enumMapH2.put(dmVar11, o.f15999n);
        enumMapH2.put(dmVar12, o.f15994i);
        enumMapH2.put(dmVar13, o.f15991f);
        enumMapH2.put(dmVar14, o.f15996k);
        enumMapH2.put(dmVar15, o.f15990e);
        enumMapH2.put(dmVar16, o.f15989d);
        dm dmVar17 = dm.INCIDENT_CHECKPOINT;
        enumMapH2.put(dmVar17, o.f15987b);
        enumMapH2.put(dm.INCIDENT_RAILROAD_CROSSING, com.google.android.libraries.navigation.internal.adz.a.f15798d);
        dm dmVar18 = dm.INCIDENT_POLICE_PRESENCE;
        enumMapH2.put(dmVar18, com.google.android.libraries.navigation.internal.adz.a.f15797c);
        dm dmVar19 = dm.INCIDENT_MOBILE_SPEED_CAMERA;
        enumMapH2.put(dmVar19, com.google.android.libraries.navigation.internal.adz.a.f15796b);
        cuVar.put(dmVar, kn.INCIDENT_CRASH);
        cuVar.put(dmVar2, kn.INCIDENT_CONSTRUCTION);
        cuVar.put(dmVar3, kn.INCIDENT_OTHER);
        cuVar.put(dmVar4, kn.INCIDENT_ROAD_CLOSED);
        cuVar.put(dmVar5, kn.INCIDENT_JAM);
        cuVar.put(dmVar7, kn.INCIDENT_SPEED_TRAP);
        cuVar.put(dmVar6, kn.INCIDENT_SPEED_CAMERA);
        cuVar.put(dmVar8, kn.INCIDENT_SUSPECTED_JAM);
        cuVar.put(dmVar9, kn.INCIDENT_SUSPECTED_CLOSURE);
        cuVar.put(dmVar10, kn.INCIDENT_LANE_CLOSURE);
        cuVar.put(dmVar11, kn.INCIDENT_STALLED_VEHICLE);
        cuVar.put(dmVar12, kn.INCIDENT_OBJECT_ON_ROAD);
        cuVar.put(dmVar13, kn.INCIDENT_ICE);
        cuVar.put(dmVar14, kn.INCIDENT_SNOW);
        cuVar.put(dmVar15, kn.INCIDENT_FOG);
        cuVar.put(dmVar16, kn.INCIDENT_FLOOD);
        cuVar.put(dmVar17, kn.INCIDENT_CHECKPOINT);
        cuVar.put(dmVar18, kn.INCIDENT_POLICE_PRESENCE);
        cuVar.put(dmVar19, kn.INCIDENT_MOBILE_SPEED_CAMERA);
    }

    public static y a(dm dmVar) {
        switch (dmVar) {
            case INCIDENT_ROAD_CLOSED:
                return y.INCIDENT_ROAD_CLOSED;
            case INCIDENT_CRASH:
                return y.INCIDENT_CRASH;
            case INCIDENT_CONSTRUCTION:
                return y.INCIDENT_CONSTRUCTION;
            case INCIDENT_JAM:
            default:
                return y.UNKNOWN_INCIDENT_TYPE;
            case INCIDENT_SPEED_TRAP:
                return y.INCIDENT_MOBILE_CAMERA;
            case INCIDENT_SPEED_CAMERA:
                return y.INCIDENT_FIXED_CAMERA;
            case INCIDENT_SUSPECTED_JAM:
                return y.INCIDENT_SUSPECTED_JAM;
            case INCIDENT_SPEED_LIMIT:
                return y.INCIDENT_SPEED_LIMIT;
            case INCIDENT_SUSPECTED_CLOSURE:
                return y.INCIDENT_SUSPECTED_CLOSURE;
            case INCIDENT_LANE_CLOSURE:
                return y.INCIDENT_LANE_CLOSURE;
            case INCIDENT_STALLED_VEHICLE:
                return y.INCIDENT_STALLED_VEHICLE;
            case INCIDENT_OBJECT_ON_ROAD:
                return y.INCIDENT_OBJECT_ON_ROAD;
            case INCIDENT_POLICE_PRESENCE:
                return y.INCIDENT_POLICE_PRESENCE;
            case INCIDENT_MOBILE_SPEED_CAMERA:
                return y.INCIDENT_MOBILE_SPEED_CAMERA;
            case INCIDENT_HAZARD:
                return y.INCIDENT_HAZARD;
            case INCIDENT_BROKEN_TRAFFIC_LIGHT:
                return y.INCIDENT_BROKEN_TRAFFIC_LIGHT;
            case INCIDENT_POTHOLE:
                return y.INCIDENT_POTHOLE;
            case INCIDENT_WEATHER:
                return y.INCIDENT_WEATHER;
            case INCIDENT_ICE:
                return y.INCIDENT_ICE;
            case INCIDENT_SNOW:
                return y.INCIDENT_SNOW;
            case INCIDENT_FOG:
                return y.INCIDENT_FOG;
            case INCIDENT_FLOOD:
                return y.INCIDENT_FLOOD;
            case INCIDENT_SLIPPERY_ROAD:
                return y.INCIDENT_SLIPPERY_ROAD;
        }
    }
}
