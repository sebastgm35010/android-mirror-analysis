package com.carbit.carbox.CBCore.s;

import android.os.IBinder;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.y.IL;
import java.lang.reflect.Method;
import reflect.android.os.IVibratorManagerService$Stub;
import reflect.com.android.internal.os.IVibratorService$Stub;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class C1 extends com.carbit.carbox.CBCore.q.IL1Iii {

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static final String f708;

    static {
        f708 = IL.m756oo0OOO8() ? "vibrator_manager" : "vibrator";
    }

    public C1() {
        super(iILLL1.f528O8.m131O8oO888(f708));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        com.carbit.carbox.CBCore.x.iIlLiL.m707O8(objArr);
        com.carbit.carbox.CBCore.x.iIlLiL.m709Ooo(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        IBinder iBinderM131O8oO888 = iILLL1.f528O8.m131O8oO888(f708);
        return IL.m756oo0OOO8() ? IVibratorManagerService$Stub.asInterface.m131O8oO888(iBinderM131O8oO888) : IVibratorService$Stub.asInterface.m131O8oO888(iBinderM131O8oO888);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888(f708);
    }
}
