package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import reflect.android.service.persistentdata.IPersistentDataBlockService$Stub;

/* JADX INFO: loaded from: classes.dex */
public class LlLI1 extends com.carbit.carbox.CBCore.q.IL1Iii {
    public LlLI1() {
        super(iILLL1.f528O8.m131O8oO888("persistent_data_block"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IPersistentDataBlockService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("persistent_data_block"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("write", -1));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("read", new byte[0]));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("wipe", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getDataBlockSize", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getMaximumDataBlockSize", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("setOemUnlockEnabled", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getOemUnlockEnabled", Boolean.FALSE));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("persistent_data_block");
    }
}
