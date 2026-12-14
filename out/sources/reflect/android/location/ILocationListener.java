package reflect.android.location;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ILocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ILil f60094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ILil.IiL f60095b;

    public static class Stub {
        public static final ILil REF;
        public static ILil.C0433il<IInterface> asInterface;

        static {
            ILil iLilM100oO = ILil.m100oO("android.location.ILocationListener$Stub");
            REF = iLilM100oO;
            asInterface = iLilM100oO.m107O8("asInterface", IBinder.class);
        }
    }

    static {
        ILil iLilM100oO = ILil.m100oO(android.location.ILocationListener.Stub.DESCRIPTOR);
        f60094a = iLilM100oO;
        f60095b = iLilM100oO.m109Ooo("onLocationChanged", Location.class);
    }
}
