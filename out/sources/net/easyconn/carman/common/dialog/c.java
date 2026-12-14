package net.easyconn.carman.common.dialog;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static VirtualDialogLayer f54904a;

    public static VirtualBaseDialog a(Class cls) {
        try {
            if (f54904a == null) {
                new RuntimeException("sDialogLayer null").printStackTrace();
            }
            Constructor constructor = cls.getConstructor(VirtualDialogLayer.class);
            constructor.setAccessible(true);
            return (VirtualBaseDialog) constructor.newInstance(f54904a);
        } catch (IllegalAccessException e7) {
            L.e("VirtualDialogFactory", e7);
            return null;
        } catch (InstantiationException e8) {
            L.e("VirtualDialogFactory", e8);
            return null;
        } catch (NoSuchMethodException e9) {
            L.e("VirtualDialogFactory", e9);
            return null;
        } catch (InvocationTargetException e10) {
            L.e("VirtualDialogFactory", e10);
            return null;
        }
    }

    public static void b() {
        f54904a = null;
    }
}
