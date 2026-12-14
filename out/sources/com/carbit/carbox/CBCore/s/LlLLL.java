package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import reflect.oem.vivo.IVivoPermissonService;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class LlLLL extends com.carbit.carbox.CBCore.q.IL1Iii {
    public LlLLL() {
        super(iILLL1.f528O8.m131O8oO888("vivo_permission_service"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IVivoPermissonService.Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("vivo_permission_service"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("checkPermission"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getAppPermission"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("setAppPermission"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("setWhiteListApp"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("setBlackListApp"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("noteStartActivityProcess"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isBuildInThirdPartApp"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("vivo_permission_service");
    }
}
