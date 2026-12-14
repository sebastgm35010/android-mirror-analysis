package com.google.android.libraries.navigation.internal.aa;

import com.google.android.libraries.navigation.internal.cp.b;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yu.h;
import com.google.android.libraries.navigation.internal.zw.g;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Serializable {
    private static final long serialVersionUID = 0;

    static {
        b.a(h.P);
        b.a(h.I);
        fu.p(g.RELATION_OCCUPIES, g.RELATION_CONTAINED_BY);
        fu.l(5, "gcid:compound_building", "gcid:transit_station_building", "gcid:airport_terminal", "gcid:commercial_building", "gcid:office_building");
    }

    public final String toString() {
        throw null;
    }
}
