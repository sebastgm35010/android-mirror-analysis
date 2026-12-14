package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, c> f43216a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f43217b = new Object();

    public static c a(GrsBaseInfo grsBaseInfo, Context context) {
        synchronized (f43217b) {
            try {
                int iUniqueCode = grsBaseInfo.uniqueCode();
                Map<String, c> map = f43216a;
                c cVar = map.get(context.getPackageName() + iUniqueCode);
                if (cVar == null) {
                    c cVar2 = new c(context, grsBaseInfo);
                    map.put(context.getPackageName() + iUniqueCode, cVar2);
                    return cVar2;
                }
                if (cVar.a((Object) new c(grsBaseInfo))) {
                    return cVar;
                }
                c cVar3 = new c(context, grsBaseInfo);
                map.put(context.getPackageName() + iUniqueCode, cVar3);
                return cVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
