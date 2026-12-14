package net.easyconn.carman.mirror.vm;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.mirror.PalaceGridItemTwinSpaceApp;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(VMBridge.InstallAppInfo installAppInfo, VMBridge.InstallAppInfo installAppInfo2) {
            return installAppInfo.sortIndex - installAppInfo2.sortIndex;
        }
    }

    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(VMBridge.InstallAppInfo installAppInfo, VMBridge.InstallAppInfo installAppInfo2) {
            return e.a(installAppInfo.appName, installAppInfo2.appName);
        }
    }

    public static int a(String str, String str2) {
        return g1.a.a(str).toLowerCase().compareTo(g1.a.a(str2).toLowerCase());
    }

    public static String b(int i7) {
        if (i7 == 0) {
            return "0";
        }
        double d7 = i7;
        int iLog10 = (int) (Math.log10(d7) / Math.log10(1024.0d));
        return new DecimalFormat("#0.0").format(d7 / Math.pow(1024.0d, iLog10)) + new String[]{"B", "K", "M", "G"}[iLog10];
    }

    public static String c(int i7) {
        if (i7 == 0) {
            return "0B";
        }
        double d7 = i7;
        int iLog10 = (int) (Math.log10(d7) / Math.log10(1024.0d));
        return new DecimalFormat("#0.0").format(d7 / Math.pow(1024.0d, iLog10)) + new String[]{"B", "KB", "MB", "GB"}[iLog10];
    }

    public static List d() {
        List<VMBridge.InstallAppInfo> listG = g(c0.l0().o0());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listQ0 = c0.l0().q0();
        ArrayList arrayList3 = new ArrayList();
        VMBridge.InstallAppInfo installAppInfo = null;
        for (VMBridge.InstallAppInfo installAppInfo2 : listG) {
            if (installAppInfo2.packageName.equals(PalaceGridItemTwinSpaceApp.PHONE_WHITE_PACKAGE)) {
                installAppInfo = installAppInfo2;
            }
            int i7 = installAppInfo2.vmInstallState;
            if (i7 == 2 || i7 == 4) {
                arrayList2.add(new VMBridge.InstallAppInfo(installAppInfo2));
            } else if (i7 == 8 || i7 == 9) {
                arrayList3.add(new VMBridge.InstallAppInfo(installAppInfo2));
            }
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(listQ0);
        arrayList.addAll(arrayList3);
        if (installAppInfo != null) {
            arrayList.remove(installAppInfo);
            arrayList.add(0, installAppInfo);
        }
        L.d_tolong("TwinSpaceAppSortUtil", "getVmMainAppList() vmAppList size:" + arrayList.size() + "\n" + arrayList);
        return arrayList;
    }

    public static void e(List list) {
        Collections.sort(list, new a());
    }

    public static void f(List list) {
        Collections.sort(list, new b());
    }

    private static List g(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VMBridge.InstallAppInfo installAppInfo = (VMBridge.InstallAppInfo) it.next();
            if (c0.l0().y0(installAppInfo)) {
                arrayList.add(installAppInfo);
            } else {
                arrayList2.add(installAppInfo);
            }
        }
        e(arrayList);
        f(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }
}
