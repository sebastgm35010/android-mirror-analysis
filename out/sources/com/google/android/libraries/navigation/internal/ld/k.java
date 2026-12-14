package com.google.android.libraries.navigation.internal.ld;

import android.os.Process;
import android.os.WorkSource;
import java.lang.reflect.Method;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f28269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f28270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f28271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f28272d;

    static {
        Method method;
        Method method2;
        Method method3;
        Process.myUid();
        Method method4 = null;
        try {
            method = WorkSource.class.getMethod(EasyDriveProp.APP_ADD, Integer.TYPE);
        } catch (Exception unused) {
            method = null;
        }
        f28269a = method;
        if (i.a()) {
            try {
                method2 = WorkSource.class.getMethod(EasyDriveProp.APP_ADD, Integer.TYPE, String.class);
            } catch (Exception unused2) {
                method2 = null;
            }
        } else {
            method2 = null;
        }
        f28270b = method2;
        try {
            method3 = WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused3) {
            method3 = null;
        }
        f28271c = method3;
        try {
            WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused4) {
        }
        if (i.a()) {
            try {
                WorkSource.class.getMethod("getName", Integer.TYPE);
            } catch (Exception unused5) {
            }
        }
        if (i.e()) {
            try {
                WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception unused6) {
            }
        }
        if (i.e()) {
            try {
                Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            } catch (Exception unused7) {
            }
        }
        if (i.e()) {
            try {
                method4 = WorkSource.class.getMethod("isEmpty", new Class[0]);
                method4.setAccessible(true);
            } catch (Exception unused8) {
            }
        }
        f28272d = method4;
    }
}
