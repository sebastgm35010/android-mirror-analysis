package net.easyconn.carman.common.dialog;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static VirtualToastLayer f54905a;

    public static VirtualBaseToast a(Class cls) {
        try {
            if (f54905a == null) {
                new RuntimeException("sToastLayer null").printStackTrace();
            }
            Constructor constructor = cls.getConstructor(VirtualToastLayer.class);
            constructor.setAccessible(true);
            return (VirtualBaseToast) constructor.newInstance(f54905a);
        } catch (IllegalAccessException e7) {
            L.e("VirtualToastFactory", e7);
            return null;
        } catch (InstantiationException e8) {
            L.e("VirtualToastFactory", e8);
            return null;
        } catch (NoSuchMethodException e9) {
            L.e("VirtualToastFactory", e9);
            return null;
        } catch (InvocationTargetException e10) {
            L.e("VirtualToastFactory", e10);
            return null;
        }
    }

    public static void b() {
        f54905a = null;
    }
}
