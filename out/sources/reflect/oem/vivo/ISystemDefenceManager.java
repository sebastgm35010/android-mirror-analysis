package reflect.oem.vivo;

import android.os.IBinder;
import android.os.IInterface;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ISystemDefenceManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ILil f60099a = ILil.m100oO("vivo.app.systemdefence.ISystemDefenceManager");

    public static class Stub {
        public static final ILil TYPE;
        public static ILil.C0433il<IInterface> asInterface;

        static {
            ILil iLilM100oO = ILil.m100oO("vivo.app.systemdefence.ISystemDefenceManager$Stub");
            TYPE = iLilM100oO;
            asInterface = iLilM100oO.m107O8("asInterface", IBinder.class);
        }
    }
}
