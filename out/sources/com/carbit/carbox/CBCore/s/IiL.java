package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.y.IL;
import reflect.android.hardware.location.IContextHubService$Stub;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IiL extends com.carbit.carbox.CBCore.q.IL1Iii {
    public IiL() {
        super(iILLL1.f528O8.m131O8oO888(m63100oOOo()));
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static String m63100oOOo() {
        return IL.m763o0O0O() ? "contexthub" : "contexthub_service";
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IContextHubService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888(m63100oOOo()));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("registerCallback", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getContextHubInfo", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getContextHubHandles", new int[0]));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888(m63100oOOo());
    }
}
