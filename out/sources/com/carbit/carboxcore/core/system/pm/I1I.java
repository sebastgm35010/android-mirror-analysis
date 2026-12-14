package com.carbit.carboxcore.core.system.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.ArrayMap;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public class I1I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Object f1089O8oO888 = new Object();
    public final ArrayMap<String, BPackage.IiL> Oo0 = new ArrayMap<>();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final C0047I1I f1090O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ILil f1091Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final ILil f1092o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final IL f1093oO;

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.I1I$I1I, reason: collision with other inner class name */
    public static final class C0047I1I extends lLi1LL<BPackage.ProviderIntentInfo, ResolveInfo> {

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public final ArrayMap<ComponentName, BPackage.IiL> f1094O;

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public int f1095o0O0O;

        private C0047I1I() {
            this.f1094O = new ArrayMap<>();
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackage.ProviderIntentInfo[] mo1052O8oO888(int i7) {
            return new BPackage.ProviderIntentInfo[i7];
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m1047O8oO888(BPackage.IiL iiL) {
            this.f1094O.put(iiL.m962O8oO888(), iiL);
            int size = iiL.f1051Ooo.size();
            for (int i7 = 0; i7 < size; i7++) {
                m1180O8oO888((BPackage.ProviderIntentInfo) iiL.f1051Ooo.get(i7));
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public void m1053Ooo(BPackage.IiL iiL) {
            this.f1094O.remove(iiL.m962O8oO888());
            int size = iiL.f1051Ooo.size();
            for (int i7 = 0; i7 < size; i7++) {
                m1181O8((BPackage.ProviderIntentInfo) iiL.f1051Ooo.get(i7));
            }
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1048O8oO888(BPackage.ProviderIntentInfo providerIntentInfo, List<ResolveInfo> list) {
            ProviderInfo providerInfo = providerIntentInfo.f1060o0O0O.Oo0;
            for (int size = list.size() - 1; size >= 0; size--) {
                ProviderInfo providerInfo2 = list.get(size).providerInfo;
                if (providerInfo2.name.equals(providerInfo.name) && providerInfo2.packageName.equals(providerInfo.packageName)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1050O8oO888(String str, BPackage.ProviderIntentInfo providerIntentInfo) {
            return str.equals(providerIntentInfo.f1060o0O0O.f1049O8oO888.f1030O80Oo0O);
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ResolveInfo mo1046O8oO888(BPackage.ProviderIntentInfo providerIntentInfo, int i7, int i8) {
            BPackage.IiL iiL = providerIntentInfo.f1060o0O0O;
            BPackageSettings bPackageSettings = iiL.f1049O8oO888.f1035oo0OOO8;
            if (bPackageSettings == null) {
                return null;
            }
            ProviderInfo providerInfoM1167O8oO888 = iILLL1.m1167O8oO888(iiL, this.f1095o0O0O, bPackageSettings.m972O8(i8), i8);
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.providerInfo = providerInfoM1167O8oO888;
            if ((this.f1095o0O0O & 64) != 0) {
                resolveInfo.filter = providerIntentInfo.f1054O8oO888;
            }
            resolveInfo.priority = providerIntentInfo.f1054O8oO888.getPriority();
            resolveInfo.preferredOrder = iiL.f1049O8oO888.Oo;
            resolveInfo.match = i7;
            resolveInfo.isDefault = providerIntentInfo.f1057Ooo;
            resolveInfo.labelRes = providerIntentInfo.f1056O8;
            resolveInfo.nonLocalizedLabel = providerIntentInfo.f1058o0o0;
            resolveInfo.icon = providerIntentInfo.f1059oO;
            return resolveInfo;
        }
    }

    public static final class ILil extends lLi1LL<BPackage.ActivityIntentInfo, ResolveInfo> {

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public final ArrayMap<ComponentName, BPackage.ILil> f1096O;

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public int f1097o0O0O;

        private ILil() {
            this.f1096O = new ArrayMap<>();
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackage.ActivityIntentInfo[] mo1052O8oO888(int i7) {
            return new BPackage.ActivityIntentInfo[i7];
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final void m1062O8oO888(BPackage.ILil iLil, String str, List<BPackage.ActivityIntentInfo> list) {
            this.f1096O.put(iLil.m962O8oO888(), iLil);
            int size = iLil.f1051Ooo.size();
            for (int i7 = 0; i7 < size; i7++) {
                BPackage.ActivityIntentInfo activityIntentInfo = (BPackage.ActivityIntentInfo) iLil.f1051Ooo.get(i7);
                if (list != null && EasyDriveProp.ACTIVITY.equals(str)) {
                    list.add(activityIntentInfo);
                }
                m1180O8oO888(activityIntentInfo);
            }
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1050O8oO888(String str, BPackage.ActivityIntentInfo activityIntentInfo) {
            return str.equals(activityIntentInfo.f1048o0O0O.f1049O8oO888.f1030O80Oo0O);
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ResolveInfo mo1046O8oO888(BPackage.ActivityIntentInfo activityIntentInfo, int i7, int i8) {
            BPackage.ILil iLil = activityIntentInfo.f1048o0O0O;
            BPackageSettings bPackageSettings = iLil.f1049O8oO888.f1035oo0OOO8;
            if (bPackageSettings == null) {
                return null;
            }
            ActivityInfo activityInfoM1162O8oO888 = iILLL1.m1162O8oO888(iLil, this.f1097o0O0O, bPackageSettings.m972O8(i8), i8);
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.activityInfo = activityInfoM1162O8oO888;
            if ((this.f1097o0O0O & 64) != 0) {
                resolveInfo.filter = activityIntentInfo.f1054O8oO888;
            }
            resolveInfo.priority = activityIntentInfo.f1054O8oO888.getPriority();
            resolveInfo.preferredOrder = iLil.f1049O8oO888.Oo;
            resolveInfo.match = i7;
            resolveInfo.isDefault = activityIntentInfo.f1057Ooo;
            resolveInfo.labelRes = activityIntentInfo.f1056O8;
            resolveInfo.nonLocalizedLabel = activityIntentInfo.f1058o0o0;
            resolveInfo.icon = activityIntentInfo.f1059oO;
            return resolveInfo;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public List<ResolveInfo> m1059O8oO888(Intent intent, String str, int i7, int i8) {
            LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryIntent_2][intent=" + intent + "][000]");
            this.f1097o0O0O = i7;
            return super.m1175O8oO888(intent, str, (i7 & 65536) != 0, i8);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public List<ResolveInfo> m1060O8oO888(Intent intent, String str, int i7, List<BPackage.ILil> list, int i8) {
            if (I1I.m1025Ooo() == 0) {
                return null;
            }
            LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryIntentForPackage_1][intent=" + intent + "][000]");
            this.f1097o0O0O = i7;
            boolean z6 = (i7 & 65536) != 0;
            int size = list.size();
            LlLLL.m695O8("ComponentResolver", "FAN:VS:[createVirtualDisplay:queryIntentForPackage_component][activitiesSize=" + size + "][001]");
            ArrayList arrayList = new ArrayList(size);
            for (int i9 = 0; i9 < size; i9++) {
                ArrayList<II> arrayList2 = list.get(i9).f1051Ooo;
                if (arrayList2 != 0 && arrayList2.size() > 0) {
                    BPackage.ActivityIntentInfo[] activityIntentInfoArr = new BPackage.ActivityIntentInfo[arrayList2.size()];
                    arrayList2.toArray(activityIntentInfoArr);
                    arrayList.add(activityIntentInfoArr);
                }
            }
            return super.m1176O8oO888(intent, str, z6, arrayList, i8);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final void m1061O8oO888(BPackage.ILil iLil) {
            this.f1096O.remove(iLil.m962O8oO888());
            int size = iLil.f1051Ooo.size();
            for (int i7 = 0; i7 < size; i7++) {
                m1181O8((BPackage.ActivityIntentInfo) iLil.f1051Ooo.get(i7));
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.I1I$I丨L, reason: invalid class name */
    public static final class IL extends lLi1LL<BPackage.ServiceIntentInfo, ResolveInfo> {

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public final ArrayMap<ComponentName, BPackage.L11I> f1098O;

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public int f1099o0O0O;

        private IL() {
            this.f1098O = new ArrayMap<>();
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackage.ServiceIntentInfo[] mo1052O8oO888(int i7) {
            return new BPackage.ServiceIntentInfo[i7];
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m1069O8oO888(BPackage.L11I l11i) {
            this.f1098O.put(l11i.m962O8oO888(), l11i);
            int size = l11i.f1051Ooo.size();
            for (int i7 = 0; i7 < size; i7++) {
                m1180O8oO888((BPackage.ServiceIntentInfo) l11i.f1051Ooo.get(i7));
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public void m1071Ooo(BPackage.L11I l11i) {
            this.f1098O.remove(l11i.m962O8oO888());
            int size = l11i.f1051Ooo.size();
            for (int i7 = 0; i7 < size; i7++) {
                m1181O8((BPackage.ServiceIntentInfo) l11i.f1051Ooo.get(i7));
            }
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1050O8oO888(String str, BPackage.ServiceIntentInfo serviceIntentInfo) {
            return str.equals(serviceIntentInfo.f1061o0O0O.f1049O8oO888.f1030O80Oo0O);
        }

        @Override // com.carbit.carboxcore.core.system.pm.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ResolveInfo mo1046O8oO888(BPackage.ServiceIntentInfo serviceIntentInfo, int i7, int i8) {
            BPackage.L11I l11i = serviceIntentInfo.f1061o0O0O;
            BPackageSettings bPackageSettings = l11i.f1049O8oO888.f1035oo0OOO8;
            if (bPackageSettings == null) {
                return null;
            }
            ServiceInfo serviceInfoM1168O8oO888 = iILLL1.m1168O8oO888(l11i, this.f1099o0O0O, bPackageSettings.m972O8(i8), i8);
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.serviceInfo = serviceInfoM1168O8oO888;
            if ((this.f1099o0O0O & 64) != 0) {
                resolveInfo.filter = serviceIntentInfo.f1054O8oO888;
            }
            resolveInfo.priority = serviceIntentInfo.f1054O8oO888.getPriority();
            resolveInfo.preferredOrder = l11i.f1049O8oO888.Oo;
            resolveInfo.match = i7;
            resolveInfo.isDefault = serviceIntentInfo.f1057Ooo;
            resolveInfo.labelRes = serviceIntentInfo.f1056O8;
            resolveInfo.nonLocalizedLabel = serviceIntentInfo.f1058o0o0;
            resolveInfo.icon = serviceIntentInfo.f1059oO;
            return resolveInfo;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public List<ResolveInfo> m1067O8oO888(Intent intent, String str, int i7, int i8) {
            this.f1099o0O0O = i7;
            return super.m1175O8oO888(intent, str, (i7 & 65536) != 0, i8);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public List<ResolveInfo> m1068O8oO888(Intent intent, String str, int i7, List<BPackage.L11I> list, int i8) {
            LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryIntentForPackage_2][intent=" + intent + "][000]");
            if (list == null) {
                return null;
            }
            this.f1099o0O0O = i7;
            boolean z6 = (i7 & 65536) != 0;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i9 = 0; i9 < size; i9++) {
                ArrayList<II> arrayList2 = list.get(i9).f1051Ooo;
                if (arrayList2 != 0 && arrayList2.size() > 0) {
                    BPackage.ServiceIntentInfo[] serviceIntentInfoArr = new BPackage.ServiceIntentInfo[arrayList2.size()];
                    arrayList2.toArray(serviceIntentInfoArr);
                    arrayList.add(serviceIntentInfoArr);
                }
            }
            return super.m1176O8oO888(intent, str, z6, arrayList, i8);
        }
    }

    public I1I() {
        this.f1091Ooo = new ILil();
        this.f1090O8 = new C0047I1I();
        this.f1092o0o0 = new ILil();
        this.f1093oO = new IL();
    }

    public final void Oo0(BPackage bPackage) {
        int size = bPackage.f1027O8oO888.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f1091Ooo.m1061O8oO888(bPackage.f1027O8oO888.get(i7));
        }
        int size2 = bPackage.f1040O8.size();
        for (int i8 = 0; i8 < size2; i8++) {
            BPackage.IiL iiL = bPackage.f1040O8.get(i8);
            this.f1090O8.m1053Ooo(iiL);
            String str = iiL.Oo0.authority;
            if (str != null) {
                for (String str2 : str.split(";")) {
                    if (this.Oo0.get(str2) == iiL) {
                        this.Oo0.remove(str2);
                    }
                }
                this.Oo0.remove(iiL.Oo0.authority);
            }
        }
        int size3 = bPackage.f1042Ooo.size();
        for (int i9 = 0; i9 < size3; i9++) {
            this.f1092o0o0.m1061O8oO888(bPackage.f1042Ooo.get(i9));
        }
        int size4 = bPackage.f1043o0o0.size();
        for (int i10 = 0; i10 < size4; i10++) {
            this.f1093oO.m1071Ooo(bPackage.f1043o0o0.get(i10));
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final void m1035O8(BPackage bPackage) {
        int size = bPackage.f1042Ooo.size();
        for (int i7 = 0; i7 < size; i7++) {
            BPackage.ILil iLil = bPackage.f1042Ooo.get(i7);
            ActivityInfo activityInfo = iLil.Oo0;
            activityInfo.processName = com.carbit.carboxcore.core.system.pm.ILil.m1098O8oO888(bPackage.f1041O8O00oo.processName, activityInfo.processName);
            this.f1092o0o0.m1062O8oO888(iLil, "receiver", (List<BPackage.ActivityIntentInfo>) null);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final void m1040Ooo(BPackage bPackage) {
        int size = bPackage.f1040O8.size();
        for (int i7 = 0; i7 < size; i7++) {
            BPackage.IiL iiL = bPackage.f1040O8.get(i7);
            ProviderInfo providerInfo = iiL.Oo0;
            providerInfo.processName = com.carbit.carboxcore.core.system.pm.ILil.m1098O8oO888(bPackage.f1041O8O00oo.processName, providerInfo.processName);
            this.f1090O8.m1047O8oO888(iiL);
            String str = iiL.Oo0.authority;
            if (str != null) {
                String[] strArrSplit = str.split(";");
                iiL.Oo0.authority = null;
                for (String str2 : strArrSplit) {
                    if (this.Oo0.containsKey(str2)) {
                        BPackage.IiL iiL2 = this.Oo0.get(str2);
                        ComponentName componentNameM962O8oO888 = (iiL2 == null || iiL2.m962O8oO888() == null) ? null : iiL2.m962O8oO888();
                        LlLLL.Oo0("ComponentResolver", "Skipping provider name " + str2 + " (in package " + bPackage.f1041O8O00oo.packageName + "): name already used by " + (componentNameM962O8oO888 != null ? componentNameM962O8oO888.getPackageName() : "?"));
                    } else {
                        this.Oo0.put(str2, iiL);
                        ProviderInfo providerInfo2 = iiL.Oo0;
                        if (providerInfo2.authority != null) {
                            str2 = iiL.Oo0.authority + ";" + str2;
                        }
                        providerInfo2.authority = str2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final void m1042o0o0(BPackage bPackage) {
        int size = bPackage.f1043o0o0.size();
        for (int i7 = 0; i7 < size; i7++) {
            BPackage.L11I l11i = bPackage.f1043o0o0.get(i7);
            ServiceInfo serviceInfo = l11i.Oo0;
            serviceInfo.processName = com.carbit.carboxcore.core.system.pm.ILil.m1098O8oO888(bPackage.f1041O8O00oo.processName, serviceInfo.processName);
            this.f1093oO.m1069O8oO888(l11i);
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public void m1043oO(BPackage bPackage) {
        synchronized (this.f1089O8oO888) {
            Oo0(bPackage);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static int m1025Ooo() {
        return com.carbit.carboxcore.IL1Iii.m801O8().m807O8oO888();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m1031O8oO888(BPackage bPackage, List<BPackage.ActivityIntentInfo> list) {
        int size = bPackage.f1027O8oO888.size();
        for (int i7 = 0; i7 < size; i7++) {
            BPackage.ILil iLil = bPackage.f1027O8oO888.get(i7);
            ActivityInfo activityInfo = iLil.Oo0;
            activityInfo.processName = com.carbit.carboxcore.core.system.pm.ILil.m1098O8oO888(bPackage.f1041O8O00oo.processName, activityInfo.processName);
            this.f1091Ooo.m1062O8oO888(iLil, EasyDriveProp.ACTIVITY, list);
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public BPackage.ILil m1032O8(ComponentName componentName) {
        BPackage.ILil iLil;
        synchronized (this.f1089O8oO888) {
            iLil = (BPackage.ILil) this.f1092o0o0.f1096O.get(componentName);
        }
        return iLil;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public BPackage.L11I m1041o0o0(ComponentName componentName) {
        BPackage.L11I l11i;
        synchronized (this.f1089O8oO888) {
            l11i = (BPackage.L11I) this.f1093oO.f1098O.get(componentName);
        }
        return l11i;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1030O8oO888(BPackage bPackage) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f1089O8oO888) {
            m1031O8oO888(bPackage, arrayList);
            m1042o0o0(bPackage);
            m1040Ooo(bPackage);
            m1035O8(bPackage);
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public List<ResolveInfo> m1033O8(Intent intent, String str, int i7, int i8) {
        List<ResolveInfo> listM1067O8oO888;
        if (m1025Ooo() == 0) {
            return null;
        }
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryServices_2][intent=" + intent + "][000]");
        synchronized (this.f1089O8oO888) {
            listM1067O8oO888 = this.f1093oO.m1067O8oO888(intent, str, i7, i8);
        }
        return listM1067O8oO888;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public BPackage.IiL m1036Ooo(ComponentName componentName) {
        BPackage.IiL iiL;
        synchronized (this.f1089O8oO888) {
            iiL = (BPackage.IiL) this.f1090O8.f1094O.get(componentName);
        }
        return iiL;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public BPackage.ILil m1027O8oO888(ComponentName componentName) {
        BPackage.ILil iLil;
        synchronized (this.f1089O8oO888) {
            iLil = (BPackage.ILil) this.f1091Ooo.f1096O.get(componentName);
        }
        return iLil;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public List<ResolveInfo> m1034O8(Intent intent, String str, int i7, List<BPackage.L11I> list, int i8) {
        List<ResolveInfo> listM1068O8oO888;
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryServices_1][intent=" + intent + "][000]");
        synchronized (this.f1089O8oO888) {
            listM1068O8oO888 = this.f1093oO.m1068O8oO888(intent, str, i7, list, i8);
        }
        return listM1068O8oO888;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<ProviderInfo> m1039Ooo(String str, int i7, int i8) {
        ProviderInfo providerInfoM1167O8oO888;
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryProviders_1][processName=" + str + "][000]");
        ArrayList arrayList = new ArrayList();
        synchronized (this.f1089O8oO888) {
            try {
                for (int size = this.f1090O8.f1094O.size() - 1; size >= 0; size--) {
                    BPackage.IiL iiL = (BPackage.IiL) this.f1090O8.f1094O.valueAt(size);
                    BPackageSettings bPackageSettings = iiL.f1049O8oO888.f1035oo0OOO8;
                    if (bPackageSettings != null) {
                        ProviderInfo providerInfo = iiL.Oo0;
                        if (providerInfo.authority != null && ((str == null || providerInfo.processName.equals(str)) && (providerInfoM1167O8oO888 = iILLL1.m1167O8oO888(iiL, i7, bPackageSettings.m972O8(i8), i8)) != null)) {
                            arrayList.add(providerInfoM1167O8oO888);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<ResolveInfo> m1028O8oO888(Intent intent, String str, int i7, int i8) {
        List<ResolveInfo> listM1059O8oO888;
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryActivities_2][intent=" + intent + "][000]");
        synchronized (this.f1089O8oO888) {
            listM1059O8oO888 = this.f1091Ooo.m1059O8oO888(intent, str, i7, i8);
        }
        return listM1059O8oO888;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<ResolveInfo> m1037Ooo(Intent intent, String str, int i7, int i8) {
        List<ResolveInfo> listM1059O8oO888;
        if (m1025Ooo() == 0) {
            return null;
        }
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryReceivers_2][intent=" + intent + "][000]");
        synchronized (this.f1089O8oO888) {
            listM1059O8oO888 = this.f1092o0o0.m1059O8oO888(intent, str, i7, i8);
        }
        return listM1059O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<ResolveInfo> m1029O8oO888(Intent intent, String str, int i7, List<BPackage.ILil> list, int i8) {
        List<ResolveInfo> listM1060O8oO888;
        if (m1025Ooo() == 0) {
            return null;
        }
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryActivities_1][intent=" + intent + "][000]");
        synchronized (this.f1089O8oO888) {
            listM1060O8oO888 = this.f1091Ooo.m1060O8oO888(intent, str, i7, list, i8);
        }
        return listM1060O8oO888;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<ResolveInfo> m1038Ooo(Intent intent, String str, int i7, List<BPackage.ILil> list, int i8) {
        List<ResolveInfo> listM1060O8oO888;
        if (m1025Ooo() == 0) {
            return null;
        }
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryReceivers_1][intent=" + intent + "][000]");
        synchronized (this.f1089O8oO888) {
            listM1060O8oO888 = this.f1092o0o0.m1060O8oO888(intent, str, i7, list, i8);
        }
        return listM1060O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ProviderInfo m1026O8oO888(String str, int i7, int i8) {
        LlLLL.m695O8("ComponentResolver", "FAN:VS:[testLoadData:queryProviders_2][authority=" + str + "][000]");
        synchronized (this.f1089O8oO888) {
            try {
                BPackage.IiL iiL = this.Oo0.get(str);
                if (iiL == null) {
                    return null;
                }
                return iILLL1.m1167O8oO888(iiL, i7, iiL.f1049O8oO888.f1035oo0OOO8.m972O8(i8), i8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
