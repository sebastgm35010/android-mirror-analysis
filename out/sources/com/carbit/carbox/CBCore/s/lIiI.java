package com.carbit.carbox.CBCore.s;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lIiI extends com.carbit.carbox.CBCore.q.ILil implements IInterface {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final IInterface f707o0O0O;

    public lIiI(IInterface iInterface) {
        this.f707o0O0O = iInterface;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        IInterface iInterface = this.f707o0O0O;
        if (iInterface != null) {
            return iInterface.asBinder();
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        com.carbit.carbox.CBCore.a0.ILil.m83O8oO888("IMediaSessionProxy", method, objArr);
        if (TextUtils.equals(method.getName(), "setMetadata")) {
            Object obj2 = objArr[0];
            if (obj2 instanceof MediaMetadata) {
                m632O8oO888("IMediaSessionProxy", (MediaMetadata) obj2);
            }
        }
        Object objInvoke = super.invoke(obj, method, objArr);
        if (!TextUtils.equals(method.getName(), "getController")) {
            return objInvoke;
        }
        try {
            if (!(objInvoke instanceof IInterface)) {
                return objInvoke;
            }
            Ll1 ll1 = new Ll1((IInterface) objInvoke);
            ll1.mo351Ooo();
            Object objM599O = ll1.m599O();
            if (objM599O == null) {
                return objInvoke;
            }
            LlLLL.m693O8oO888("IMediaSessionProxy", "mediaSession getController success: result=" + objInvoke + ", proxyInvocation=" + objM599O);
            return objM599O;
        } catch (Throwable th) {
            LlLLL.m698Ooo("IMediaSessionProxy", "mediaSession getController", th);
            return objInvoke;
        }
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f707o0O0O;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m632O8oO888(String str, MediaMetadata mediaMetadata) {
        String string;
        try {
            Field declaredField = MediaMetadata.class.getDeclaredField("mBundle");
            declaredField.setAccessible(true);
            Bundle bundle = (Bundle) declaredField.get(mediaMetadata);
            if (bundle == null) {
                LlLLL.Oo0(str, "modifyMediaMetadata: originalBundle is null");
                return;
            }
            for (String str2 : bundle.keySet()) {
                if (str2 != null && str2.endsWith("_URI") && (string = mediaMetadata.getString(str2)) != null && string.startsWith("content://")) {
                    LlLLL.m693O8oO888(str, "modifyMediaMetadata: remove key=" + str2);
                    bundle.remove(str2);
                }
            }
        } catch (Exception e7) {
            LlLLL.m698Ooo(str, "modifyMediaMetadata", e7);
        }
    }
}
