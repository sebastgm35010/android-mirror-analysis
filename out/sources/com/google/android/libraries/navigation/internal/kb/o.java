package com.google.android.libraries.navigation.internal.kb;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.yu.Cdo;
import com.google.android.libraries.navigation.internal.yu.dp;
import com.google.android.libraries.navigation.internal.yu.dq;
import com.google.android.libraries.navigation.internal.yu.dr;

/* JADX INFO: loaded from: classes4.dex */
public final class o {
    public static dq a(Throwable th) {
        StackTraceElement[] stackTrace;
        dq dqVar = (dq) dr.f41276a.q();
        String name = th.getClass().getName();
        if (!dqVar.f15117b.G()) {
            dqVar.x();
        }
        dr drVar = (dr) dqVar.f15117b;
        drVar.f41278b |= 1;
        drVar.f41279c = name;
        try {
            stackTrace = th.getStackTrace();
        } catch (NullPointerException unused) {
            stackTrace = null;
        }
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                Cdo cdo = (Cdo) dp.f41269a.q();
                if (stackTraceElement != null) {
                    String className = stackTraceElement.getClassName();
                    if (!cdo.f15117b.G()) {
                        cdo.x();
                    }
                    dp dpVar = (dp) cdo.f15117b;
                    className.getClass();
                    dpVar.f41271b |= 1;
                    dpVar.f41272c = className;
                    String methodName = stackTraceElement.getMethodName();
                    if (!cdo.f15117b.G()) {
                        cdo.x();
                    }
                    dp dpVar2 = (dp) cdo.f15117b;
                    methodName.getClass();
                    dpVar2.f41271b |= 2;
                    dpVar2.f41273d = methodName;
                    int lineNumber = stackTraceElement.getLineNumber();
                    if (!cdo.f15117b.G()) {
                        cdo.x();
                    }
                    dp dpVar3 = (dp) cdo.f15117b;
                    dpVar3.f41271b |= 8;
                    dpVar3.f41275f = lineNumber;
                    String fileName = stackTraceElement.getFileName();
                    if (fileName != null) {
                        if (!cdo.f15117b.G()) {
                            cdo.x();
                        }
                        dp dpVar4 = (dp) cdo.f15117b;
                        dpVar4.f41271b |= 4;
                        dpVar4.f41274e = fileName;
                    }
                }
                if (!dqVar.f15117b.G()) {
                    dqVar.x();
                }
                dr drVar2 = (dr) dqVar.f15117b;
                dp dpVar5 = (dp) cdo.v();
                dpVar5.getClass();
                bz bzVar = drVar2.f41280d;
                if (!bzVar.c()) {
                    drVar2.f41280d = bi.y(bzVar);
                }
                drVar2.f41280d.add(dpVar5);
            }
        }
        return dqVar;
    }
}
