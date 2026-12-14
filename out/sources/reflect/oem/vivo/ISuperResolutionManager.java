package reflect.oem.vivo;

import android.os.IBinder;
import android.os.IInterface;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ISuperResolutionManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ILil f60098a = ILil.Oo0("vivo.app.superresolution.ISuperResolutionManager");

    public static class Stub {
        public static final ILil TYPE;
        public static ILil.C0433il<IInterface> asInterface;

        static {
            ILil iLilOo0 = ILil.Oo0("vivo.app.superresolution.ISuperResolutionManager$Stub");
            TYPE = iLilOo0;
            asInterface = iLilOo0.m107O8("asInterface", IBinder.class);
        }
    }
}
