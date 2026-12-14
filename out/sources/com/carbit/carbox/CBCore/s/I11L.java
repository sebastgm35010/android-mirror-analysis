package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import reflect.oem.vivo.ISuperResolutionManager;

/* JADX INFO: loaded from: classes.dex */
public class I11L extends com.carbit.carbox.CBCore.q.IL1Iii {
    public I11L() {
        super(iILLL1.f528O8.m131O8oO888("SuperResolutionManager"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        if (ISuperResolutionManager.Stub.TYPE != null) {
            return ISuperResolutionManager.Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("SuperResolutionManager"));
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("registerPackageSettingStateChangeListener"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("unRegisterPackageSettingStateChangeListener"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("registerSuperResolutionStateChange"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("unRegisterSuperResolutionStateChange"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getPackageSettingState"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("putPackageSettingState"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("SuperResolutionManager");
    }
}
