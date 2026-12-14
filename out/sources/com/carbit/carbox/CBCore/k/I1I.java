package com.carbit.carbox.CBCore.k;

import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.os.Parcel;
import android.util.ArrayMap;
import android.util.AtomicFile;
import com.carbit.carbox.CBCore.e.IL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.L11I;
import com.carbit.carboxcore.core.system.pm.BPackage;
import com.carbit.carboxcore.core.system.pm.BPackageSettings;
import com.carbit.carboxcore.core.system.pm.BPackageUserState;
import com.carbit.carboxcore.core.system.pm.SharedUserSetting;
import com.carbit.carboxcore.core.system.pm.iILLL1;
import com.carbit.carboxcore.entity.pm.InstallOption;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class I1I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ArrayMap<String, BPackageSettings> f449O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Map<String, SharedUserSetting> f450O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Map<String, Integer> f451Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int f452o0o0;

    public I1I() {
        ArrayMap<String, BPackageSettings> arrayMap = new ArrayMap<>();
        this.f449O8oO888 = arrayMap;
        this.f451Ooo = new HashMap();
        this.f450O8 = SharedUserSetting.f1141o0o0;
        this.f452o0o0 = 0;
        synchronized (arrayMap) {
            m311O8oO888();
            SharedUserSetting.m1158O8oO888();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m307O8oO888(BPackageSettings bPackageSettings) {
        Integer num = this.f451Ooo.get(bPackageSettings.f1063O8oO888.f1030O80Oo0O);
        if (num != null) {
            return num.intValue();
        }
        int i7 = this.f452o0o0;
        if (i7 >= 19999) {
            return -1;
        }
        int i8 = i7 + 1;
        this.f452o0o0 = i8;
        this.f451Ooo.put(bPackageSettings.f1063O8oO888.f1030O80Oo0O, Integer.valueOf(i8));
        return this.f452o0o0 + 10000;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m313O8() {
        synchronized (this.f449O8oO888) {
            try {
                for (com.carbit.carbox.CBCore.e.I1I i1i : IL.m189O8().mo191O8oO888()) {
                    if (i1i.f235Ooo) {
                        m312O8oO888(i1i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m318Ooo(BPackageSettings bPackageSettings) {
        SharedUserSetting sharedUserSetting;
        String str = bPackageSettings.f1063O8oO888.f1034o0o8;
        if (str != null) {
            sharedUserSetting = this.f450O8.get(str);
            if (sharedUserSetting == null) {
                sharedUserSetting = new SharedUserSetting(str);
                sharedUserSetting.f1144Ooo = m307O8oO888(bPackageSettings);
                this.f450O8.put(str, sharedUserSetting);
            }
        } else {
            sharedUserSetting = null;
        }
        if (sharedUserSetting != null) {
            bPackageSettings.f1065Ooo = sharedUserSetting.f1144Ooo;
            LlLLL.m693O8oO888("Settings", bPackageSettings.f1063O8oO888.f1030O80Oo0O + " sharedUserId = " + str + ", setAppId = " + bPackageSettings.f1065Ooo);
        }
        if (bPackageSettings.f1065Ooo == 0) {
            bPackageSettings.f1065Ooo = m307O8oO888(bPackageSettings);
        }
        boolean z6 = bPackageSettings.f1065Ooo >= 0;
        m315Ooo();
        SharedUserSetting.m1159Ooo();
        return z6;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public BPackageSettings m310O8oO888(String str, PackageParser.Package r6, InstallOption installOption) {
        BPackageSettings bPackageSettings = new BPackageSettings();
        BPackage bPackage = new BPackage(r6);
        bPackageSettings.f1063O8oO888 = bPackage;
        bPackage.f1031O8O08OOo = installOption;
        bPackageSettings.f1064O8 = installOption;
        bPackage.f1035oo0OOO8 = bPackageSettings;
        bPackage.f1041O8O00oo = iILLL1.m1163O8oO888(bPackage, 0, BPackageUserState.m979O8oO888(), 0);
        synchronized (this.f449O8oO888) {
            try {
                BPackageSettings bPackageSettings2 = this.f449O8oO888.get(str);
                if (bPackageSettings2 != null) {
                    bPackageSettings.f1065Ooo = bPackageSettings2.f1065Ooo;
                    bPackageSettings.f1066o0o0 = bPackageSettings2.f1066o0o0;
                } else if (!m318Ooo(bPackageSettings)) {
                    throw new RuntimeException("registerAppIdLPw err.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bPackageSettings;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m314O8(String str) {
        synchronized (this.f449O8oO888) {
            try {
                com.carbit.carbox.CBCore.e.I1I i1iMo196O8 = IL.m189O8().mo196O8(str);
                if (i1iMo196O8 != null) {
                    m316Ooo(i1iMo196O8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m317Ooo(String str) {
        this.f449O8oO888.remove(str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m311O8oO888() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            byte[] bArrM722o0o0 = com.carbit.carbox.CBCore.x.iILLL1.m722o0o0(com.carbit.carbox.CBCore.e.ILil.m173O());
            parcelObtain.unmarshall(bArrM722o0o0, 0, bArrM722o0o0.length);
            parcelObtain.setDataPosition(0);
            this.f452o0o0 = parcelObtain.readInt();
            HashMap hashMap = parcelObtain.readHashMap(HashMap.class.getClassLoader());
            synchronized (this.f451Ooo) {
                this.f451Ooo.clear();
                this.f451Ooo.putAll(hashMap);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
        parcelObtain.recycle();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final void m315Ooo() {
        Parcel parcelObtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(com.carbit.carbox.CBCore.e.ILil.m173O());
        FileOutputStream fileOutputStreamStartWrite = null;
        try {
            try {
                Set<String> setKeySet = this.f449O8oO888.keySet();
                for (String str : new HashSet(this.f451Ooo.keySet())) {
                    if (!setKeySet.contains(str)) {
                        this.f451Ooo.remove(str);
                    }
                }
                parcelObtain.writeInt(this.f452o0o0);
                parcelObtain.writeMap(this.f451Ooo);
                fileOutputStreamStartWrite = atomicFile.startWrite();
                com.carbit.carbox.CBCore.x.iILLL1.m712O8oO888(parcelObtain, fileOutputStreamStartWrite);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e7) {
                e7.printStackTrace();
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final PackageParser.Package m308O8oO888(String str) {
        try {
            PackageParser packageParserM775O8oO888 = L11I.m775O8oO888();
            PackageParser.Package packageM774O8oO888 = L11I.m774O8oO888(packageParserM775O8oO888, new File(str), 0);
            L11I.m776O8oO888(packageParserM775O8oO888, packageM774O8oO888, 0);
            return packageM774O8oO888;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0018, B:6:0x0022, B:9:0x002d, B:11:0x0036, B:13:0x0040, B:15:0x0058, B:17:0x007a, B:16:0x006e, B:18:0x00a7), top: B:26:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0040 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0018, B:6:0x0022, B:9:0x002d, B:11:0x0036, B:13:0x0040, B:15:0x0058, B:17:0x007a, B:16:0x006e, B:18:0x00a7), top: B:26:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0018, B:6:0x0022, B:9:0x002d, B:11:0x0036, B:13:0x0040, B:15:0x0058, B:17:0x007a, B:16:0x006e, B:18:0x00a7), top: B:26:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x006e A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0018, B:6:0x0022, B:9:0x002d, B:11:0x0036, B:13:0x0040, B:15:0x0058, B:17:0x007a, B:16:0x006e, B:18:0x00a7), top: B:26:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00a7 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0018, B:6:0x0022, B:9:0x002d, B:11:0x0036, B:13:0x0040, B:15:0x0058, B:17:0x007a, B:16:0x006e, B:18:0x00a7), top: B:26:0x0018 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x00a7, please report this as an issue */
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final void m316Ooo(com.carbit.carbox.CBCore.e.I1I i1i) {
        BPackageSettings bPackageSettings;
        BPackage bPackage;
        PackageInfo packageInfo;
        String str = i1i.f233O8oO888;
        Parcel parcelObtain = Parcel.obtain();
        com.carbit.carbox.CBCore.e.I1I i1iMo197Ooo = IL.m189O8().mo197Ooo(str, "package.conf");
        if (i1iMo197Ooo != null) {
            try {
                byte[] bArrMo195O8oO888 = IL.m189O8().mo195O8oO888(i1iMo197Ooo);
                if (bArrMo195O8oO888 != null) {
                    parcelObtain.unmarshall(bArrMo195O8oO888, 0, bArrMo195O8oO888.length);
                    parcelObtain.setDataPosition(0);
                }
                bPackageSettings = new BPackageSettings(parcelObtain);
                bPackage = bPackageSettings.f1063O8oO888;
                if (bPackage != null) {
                    bPackage.f1035oo0OOO8 = bPackageSettings;
                    if (bPackageSettings.f1064O8.m1235O8oO888(1)) {
                        packageInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(str, 128);
                        if (!packageInfo.applicationInfo.sourceDir.equals(bPackageSettings.f1063O8oO888.o8o0)) {
                            com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m222O8oO888(bPackageSettings.f1063O8oO888.f1030O80Oo0O);
                            bPackageSettings.f1063O8oO888 = m309O8oO888(packageInfo, bPackageSettings.f1064O8).f1063O8oO888;
                        }
                    } else {
                        BPackage bPackage2 = bPackageSettings.f1063O8oO888;
                        bPackage2.f1041O8O00oo = iILLL1.m1163O8oO888(bPackage2, 0, BPackageUserState.m979O8oO888(), 0);
                    }
                    bPackageSettings.m973O8();
                    this.f449O8oO888.put(bPackageSettings.f1063O8oO888.f1030O80Oo0O, bPackageSettings);
                    LlLLL.m693O8oO888("Settings", "Loaded package setting: " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bPackageSettings.f1063O8oO888.f1030O80Oo0O);
                } else {
                    LlLLL.m697Ooo("Settings", "Bad package: " + str);
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    IL.m189O8().mo198Ooo(i1i.f233O8oO888);
                    m317Ooo(str);
                    com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m222O8oO888(str);
                    com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1110O8oO888(str, true, -1);
                    LlLLL.m693O8oO888("Settings", "Bad package: " + str);
                } finally {
                    parcelObtain.recycle();
                }
            }
        } else {
            bPackageSettings = new BPackageSettings(parcelObtain);
            bPackage = bPackageSettings.f1063O8oO888;
            if (bPackage != null) {
                bPackage.f1035oo0OOO8 = bPackageSettings;
                if (bPackageSettings.f1064O8.m1235O8oO888(1)) {
                    packageInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(str, 128);
                    if (!packageInfo.applicationInfo.sourceDir.equals(bPackageSettings.f1063O8oO888.o8o0)) {
                        com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m222O8oO888(bPackageSettings.f1063O8oO888.f1030O80Oo0O);
                        bPackageSettings.f1063O8oO888 = m309O8oO888(packageInfo, bPackageSettings.f1064O8).f1063O8oO888;
                    }
                } else {
                    BPackage bPackage3 = bPackageSettings.f1063O8oO888;
                    bPackage3.f1041O8O00oo = iILLL1.m1163O8oO888(bPackage3, 0, BPackageUserState.m979O8oO888(), 0);
                }
                bPackageSettings.m973O8();
                this.f449O8oO888.put(bPackageSettings.f1063O8oO888.f1030O80Oo0O, bPackageSettings);
                LlLLL.m693O8oO888("Settings", "Loaded package setting: " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bPackageSettings.f1063O8oO888.f1030O80Oo0O);
            } else {
                LlLLL.m697Ooo("Settings", "Bad package: " + str);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final BPackageSettings m309O8oO888(PackageInfo packageInfo, InstallOption installOption) throws Exception {
        LlLLL.m693O8oO888("Settings", "reInstallBySystem: " + packageInfo.packageName);
        PackageParser.Package packageM308O8oO888 = m308O8oO888(packageInfo.applicationInfo.sourceDir);
        if (packageM308O8oO888 == null) {
            throw new RuntimeException("parser apk error.");
        }
        packageM308O8oO888.applicationInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(packageM308O8oO888.packageName, 0).applicationInfo;
        return m310O8oO888(packageM308O8oO888.packageName, packageM308O8oO888, installOption);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m312O8oO888(com.carbit.carbox.CBCore.e.I1I i1i) {
        synchronized (this.f449O8oO888) {
            m316Ooo(i1i);
        }
    }
}
