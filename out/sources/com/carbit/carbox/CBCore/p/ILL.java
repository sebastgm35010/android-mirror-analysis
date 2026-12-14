package com.carbit.carbox.CBCore.p;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.lLi1LL;
import com.mapbox.search.result.SearchAddress;
import java.lang.reflect.ParameterizedType;

/* JADX INFO: loaded from: classes.dex */
public abstract class ILL<Service extends IInterface> {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Service f536O8oO888;

    public class IL1Iii implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ String f537O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ String f539Ooo;

        public IL1Iii(String str, String str2) {
            this.f537O8oO888 = str;
            this.f539Ooo = str2;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            LlLLL.m693O8oO888("ServiceProxyManager", "getService() binderDied!!! serviceName:" + this.f537O8oO888 + ", className:" + this.f539Ooo + SearchAddress.SEPARATOR + ILL.this.f536O8oO888);
            if (ILL.this.f536O8oO888 != null) {
                ILL.this.f536O8oO888.asBinder().unlinkToDeath(this, 0);
            }
        }
    }

    /* JADX INFO: renamed from: 〇O8 */
    public abstract String mo360O8();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final IBinder m398Ooo() {
        Bundle bundle = new Bundle();
        bundle.putString("_cAr_b_oX_|_server_name_", mo360O8());
        return lLi1LL.m786O8oO888(com.carbit.carbox.CBCore.z.IL1Iii.m792O8oO888(com.carbit.carbox.CBCore.v.IL1Iii.m640O8oO888(), "VM", null, bundle), "_cAr_b_oX_|_server_");
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final Class<Service> m399o0o0() {
        return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public boolean m400oO() {
        boolean z6;
        Service service = this.f536O8oO888;
        if (service != null) {
            boolean zPingBinder = service.asBinder().pingBinder();
            boolean zIsBinderAlive = this.f536O8oO888.asBinder().isBinderAlive();
            if (zPingBinder && zIsBinderAlive) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        LlLLL.m693O8oO888("ServiceProxyManager", "isServiceConnected: " + z6);
        return z6;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Service m396O8oO888() throws RemoteException {
        return (Service) m397O8oO888(0);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Service m397O8oO888(int i7) throws RemoteException {
        synchronized (ILL.class) {
            try {
                String strMo360O8 = mo360O8();
                String str = m399o0o0().getName() + "$Stub";
                Service service = this.f536O8oO888;
                if (service != null) {
                    boolean zPingBinder = service.asBinder().pingBinder();
                    boolean zIsBinderAlive = this.f536O8oO888.asBinder().isBinderAlive();
                    if (zPingBinder && zIsBinderAlive) {
                        return this.f536O8oO888;
                    }
                    LlLLL.m697Ooo("ServiceProxyManager", "getService() serviceName:" + strMo360O8 + ", className:" + str + ", pingBinder:" + zPingBinder + ", isBinderAlive:" + zIsBinderAlive + SearchAddress.SEPARATOR + this.f536O8oO888);
                }
                LlLLL.m693O8oO888("ServiceProxyManager", "getService() serviceName:" + strMo360O8 + ", className:" + str + ", deep:" + i7 + SearchAddress.SEPARATOR + this.f536O8oO888);
                if (i7 <= 10) {
                    try {
                        Service service2 = (Service) com.carbit.carbox.CBCore.a0.ILil.m100oO(str).m107O8("asInterface", IBinder.class).m132Ooo(m398Ooo());
                        this.f536O8oO888 = service2;
                        service2.asBinder().linkToDeath(new IL1Iii(strMo360O8, str), 0);
                        return (Service) m397O8oO888(i7 + 1);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return null;
                    }
                }
                LlLLL.m697Ooo("ServiceProxyManager", "getService() deep > 10, serviceName:" + strMo360O8 + ", className:" + str + ", deep:" + i7 + SearchAddress.SEPARATOR + this.f536O8oO888);
                throw new RemoteException("getService fail!");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
