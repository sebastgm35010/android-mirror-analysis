package com.google.android.libraries.geo.navcore.ui.header.views;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements cx {
    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        if (!(cwVar instanceof com.google.android.libraries.navigation.internal.ah.c)) {
            return false;
        }
        View view = ckVar.f28817c;
        int iOrdinal = ((com.google.android.libraries.navigation.internal.ah.c) cwVar).ordinal();
        if (iOrdinal == 31) {
            if (!(view instanceof SwipeableHeaderView) || !(obj instanceof Boolean)) {
                return false;
            }
            ((SwipeableHeaderView) view).f5444r = ((Boolean) obj).booleanValue();
            return true;
        }
        if (iOrdinal != 32 || !(view instanceof SwipeableHeaderView) || !(obj instanceof Long)) {
            return false;
        }
        ((SwipeableHeaderView) view).f5445s = ((Long) obj).longValue();
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        return false;
    }
}
