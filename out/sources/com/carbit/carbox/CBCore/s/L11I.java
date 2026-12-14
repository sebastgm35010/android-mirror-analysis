package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import reflect.android.view.IGraphicsStats$Stub;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class L11I extends com.carbit.carbox.CBCore.q.IL1Iii {
    public L11I() {
        super(iILLL1.f528O8.m131O8oO888("fingerprint"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IGraphicsStats$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("fingerprint"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isHardwareDetected"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("hasEnrolledFingerprints"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("authenticate"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("cancelAuthentication"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getEnrolledFingerprints"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getAuthenticatorId"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("fingerprint");
    }
}
