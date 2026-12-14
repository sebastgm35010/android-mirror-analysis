package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import reflect.android.os.IPowerManager$Stub;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lIlii extends com.carbit.carbox.CBCore.q.IL1Iii {
    public lIlii() {
        super(iILLL1.f528O8.m131O8oO888("power"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IPowerManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("power"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("acquireWakeLock", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("acquireWakeLockWithUid", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("releaseWakeLock", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("updateWakeLockWorkSource", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("isWakeLockLevelSupported", Boolean.TRUE));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("reboot", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("rebootSafeMode", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("shutdown", null));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("power");
    }
}
