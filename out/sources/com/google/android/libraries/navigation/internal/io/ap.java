package com.google.android.libraries.navigation.internal.io;

import android.os.Looper;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public enum ap implements com.google.android.libraries.navigation.internal.vu.c {
    UI_THREAD("main", 0, 2),
    LIGHTWEIGHT_THREADPOOL("Lite", 0, 0, 0),
    GMM_PICKER("Picker", 0, 0, 3),
    SCHEDULER("Scheduler", 0, 0, 1),
    LABELING_THREAD("Labeling", 1),
    TILE_PREP_THREADPOOL("TilePrep", 1, 0, 0),
    LOCATION_FRESHNESS_WAITING_THREADPOOL("LocFresh", 2, 0, 2),
    NETWORK_THREADPOOL("Network", 2, 0, 5),
    LOCATION_SENSORS("Sensors", 2, 2),
    LOCATION_DISPATCHER(HttpHeaders.LOCATION, 4),
    MID_PRIORITY_THREADPOOL("MidPri", 4, 0, 0),
    SUGGEST_CALLBACK_THREAD("SuggestCallback", 4),
    ALERT_CONTROLLER("AlertController", 10),
    BACKGROUND_THREADPOOL("Background", 10, 0, 0),
    BLOCKING_THREADPOOL("Blocking", 10, 0, Integer.MAX_VALUE),
    DOWNLOADER_THREADPOOL("Download", 10, 0, 3),
    NAVIGATION_INTERNAL("NavInternal", 10),
    NAV_STATE_THREAD("NavState", 10),
    LOCATION_TILE_PREP("LocTilePrep", 4, MID_PRIORITY_THREADPOOL),
    NETWORK_TTS_SYNTHESIS("NetworkTTS", 10, 8),
    OFFLINE_DYNAMIC_THREAD("OfflineDynamic", 10),
    OFFLINE_REGION_MANAGEMENT("OfflineManage", 10),
    OFFLINE_REGION_PROCESSING_THREADPOOL("OfflinePr", 10, 0, 2),
    PREWARM_GMM_ACTIVITY("PrewarmActivity", 10),
    ROAD_GRAPH_TILE_PREP_THREADPOOL("RoadGraph", 10),
    GMM_STORAGE("Storage", 10),
    PROTO_DATA_STORE("ProtoDataStore", 10, 0, 16, BACKGROUND_THREADPOOL),
    WEARABLE_DATA("WearableData", 10, BACKGROUND_THREADPOOL),
    MEMORY_MONITOR("MemoryMon", 13, BACKGROUND_THREADPOOL),
    NETWORK_MONITOR("NetworkMon", 16, BACKGROUND_THREADPOOL),
    BATTERY_MONITOR("BatteryMon", 16, BACKGROUND_THREADPOOL),
    LOW_PRIORITY_BACKGROUND_THREADPOOL("LowPri", 15, 0, 0),
    NATIVE_LIBRARY_LOADER("NativeLibLoader", 19),
    CURRENT("Current", -1),
    DANGEROUS_PUBLISHER_THREAD("Unspecified", -1);

    public static volatile am J;
    public static final ThreadLocal K = new ThreadLocal() { // from class: com.google.android.libraries.navigation.internal.io.al
        @Override // java.lang.ThreadLocal
        protected final /* synthetic */ Object initialValue() {
            return new ArrayList();
        }
    };
    public final int L;
    public final String M;
    public final com.google.android.libraries.navigation.internal.wo.b N;
    private final int P;
    private final int Q;
    private final ap R;

    ap(String str, int i7) {
        this(str, i7, 0, 1);
    }

    public static ap c() {
        Object objCurrentThread = Thread.currentThread();
        if (objCurrentThread == Looper.getMainLooper().getThread()) {
            return UI_THREAD;
        }
        if (objCurrentThread instanceof ao) {
            return ((ao) objCurrentThread).a();
        }
        return null;
    }

    static void h(an anVar) {
        List list = (List) K.get();
        int size = list.size() - 1;
        ar.a(anVar == list.get(size));
        list.remove(size);
    }

    public static boolean i(ap apVar) {
        if (apVar == CURRENT || apVar == c()) {
            return true;
        }
        ap apVarD = apVar.d();
        if (apVarD == null || !i(apVarD)) {
            return false;
        }
        Iterator it = ((List) K.get()).iterator();
        while (it.hasNext()) {
            if (apVar == ((an) it.next()).q()) {
                return true;
            }
        }
        return false;
    }

    public final int a() {
        am amVar = J;
        if (amVar == null) {
            return this.Q;
        }
        int i7 = this.Q;
        if (i7 != 0) {
            return i7;
        }
        int iOrdinal = ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 5) {
                return ak.f26575a <= 4 ? 1 : 3;
            }
            if (iOrdinal != 10) {
                if (iOrdinal == 13) {
                    return ak.f26576b;
                }
                if (iOrdinal == 31) {
                    return Math.min(ak.f26575a, true != ((ak) amVar).f26580e ? 3 : 1);
                }
                throw new IllegalArgumentException("CALCULATED not implemented for ".concat(toString()));
            }
        }
        return Math.max(2, ak.f26575a - 2);
    }

    public final int b() {
        if (J == null) {
            return this.P;
        }
        int i7 = this.P;
        if (this != LOCATION_DISPATCHER) {
            return i7;
        }
        com.google.android.libraries.navigation.internal.kk.a aVar = com.google.android.libraries.navigation.internal.kk.a.f27664a;
        return i7;
    }

    public final ap d() {
        if (J == null) {
            return this.R;
        }
        ap apVar = this.R;
        if (this == GMM_STORAGE) {
            com.google.android.libraries.navigation.internal.kk.a aVar = com.google.android.libraries.navigation.internal.kk.a.f27664a;
        }
        if (this == NETWORK_THREADPOOL) {
            com.google.android.libraries.navigation.internal.kk.a aVar2 = com.google.android.libraries.navigation.internal.kk.a.f27664a;
        }
        if (this == PROTO_DATA_STORE) {
            com.google.android.libraries.navigation.internal.kk.a aVar3 = com.google.android.libraries.navigation.internal.kk.a.f27664a;
        }
        if (this == BACKGROUND_THREADPOOL) {
            return apVar;
        }
        b();
        return apVar;
    }

    @Deprecated
    public final void e() {
        g(false);
    }

    @Override // com.google.android.libraries.navigation.internal.vu.c
    @Deprecated
    public final void f() {
        g(true);
    }

    final void g(boolean z6) {
        if (i(this) != z6) {
            String string = toString();
            String strValueOf = String.valueOf(c());
            String strValueOf2 = String.valueOf(Thread.currentThread());
            StringBuilder sb = new StringBuilder();
            sb.append(true != z6 ? "Should not" : "Should");
            sb.append(" be running on ");
            sb.append(string);
            sb.append(", but we're on ");
            sb.append(strValueOf);
            sb.append(" (Java Thread ");
            sb.append(strValueOf2);
            sb.append(")");
            throw new IllegalStateException(sb.toString());
        }
    }

    public final boolean j() {
        int i7 = this.Q;
        return i7 > 1 || i7 == 0;
    }

    ap(String str, int i7, int i8) {
        this(str, i7, i8, 1);
    }

    ap(String str, int i7, int i8, int i9) {
        this(str, i7, i8, i9, null);
    }

    ap(String str, int i7, int i8, int i9, ap apVar) {
        boolean z6;
        this.L = i8;
        ah.a(str, null);
        this.M = str;
        this.N = com.google.android.libraries.navigation.internal.wo.b.d(str);
        this.P = i7;
        this.Q = i9;
        this.R = apVar;
        int i10 = i8 & 2;
        if (i10 == 0) {
            z6 = true;
        } else if (i9 == 1) {
            z6 = true;
            i9 = 1;
        } else {
            z6 = false;
        }
        ar.a(z6);
        ar.a(apVar == null || i9 != 0);
        ar.a(apVar == null || i10 == 0);
    }

    ap(String str, int i7, ap apVar) {
        this(str, i7, 0, 1, apVar);
    }
}
