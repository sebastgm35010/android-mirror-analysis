package com.carbit.carbox.CBCore.s;

import android.media.MediaMetadata;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class Ll1 extends com.carbit.carbox.CBCore.q.ILil implements IInterface {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final IInterface f705o0O0O;

    public Ll1(IInterface iInterface) {
        this.f705o0O0O = iInterface;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        IInterface iInterface = this.f705o0O0O;
        if (iInterface != null) {
            return iInterface.asBinder();
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        com.carbit.carbox.CBCore.a0.ILil.m83O8oO888("IMediaSessionControllerProxy", method, objArr);
        com.carbit.carbox.CBCore.x.iIlLiL.m705O8oO888(objArr);
        Object objInvoke = super.invoke(obj, method, objArr);
        if (TextUtils.equals(method.getName(), "getMetadata") && (objInvoke instanceof MediaMetadata)) {
            lIiI.m632O8oO888("IMediaSessionControllerProxy", (MediaMetadata) objInvoke);
        }
        return objInvoke;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f705o0O0O;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }
}
