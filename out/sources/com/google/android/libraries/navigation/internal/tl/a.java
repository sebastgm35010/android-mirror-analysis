package com.google.android.libraries.navigation.internal.tl;

import com.google.android.libraries.navigation.internal.hi.y;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a {
    public static c a(com.google.android.libraries.navigation.internal.hi.d dVar) {
        boolean zX = dVar.x(y.ab, false);
        boolean zX2 = dVar.x(y.aa, false);
        if (zX) {
            return c.OVERVIEW;
        }
        return zX2 ? c.NORTH_UP : c.HEADING_UP;
    }
}
