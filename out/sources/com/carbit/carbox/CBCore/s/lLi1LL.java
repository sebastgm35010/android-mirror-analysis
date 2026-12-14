package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import java.lang.reflect.Method;
import reflect.com.android.internal.appwidget.IAppWidgetService$Stub;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lLi1LL extends com.carbit.carbox.CBCore.q.IL1Iii {
    public lLi1LL() {
        super(iILLL1.f528O8.m131O8oO888("appwidget"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        com.carbit.carbox.CBCore.x.iIlLiL.m705O8oO888(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IAppWidgetService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("appwidget"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("startListening", new int[0]));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("stopListening", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("allocateAppWidgetId", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("deleteAppWidgetId", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("deleteHost", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("deleteAllHosts", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getAppWidgetViews", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getAppWidgetIdsForHost", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("createAppWidgetConfigIntentSender", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("updateAppWidgetIds", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("updateAppWidgetOptions", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getAppWidgetOptions", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("partiallyUpdateAppWidgetIds", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("updateAppWidgetProvider", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("notifyAppWidgetViewDataChanged", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getInstalledProvidersForProfile", null));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getAppWidgetInfo", null));
        Boolean bool = Boolean.FALSE;
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("hasBindAppWidgetPermission", bool));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("setBindAppWidgetPermission", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("bindAppWidgetId", bool));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("bindRemoteViewsService", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("unbindRemoteViewsService", 0));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("getAppWidgetIds", new int[0]));
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("isBoundWidgetPackage", bool));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("appwidget");
    }
}
