package com.carbit.carbox.CBCore.s;

import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import com.carbit.carbox.CBCore.q.lLi1LL;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0441ILl extends com.carbit.carbox.CBCore.q.IL1Iii {

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static final C0441ILl f69700oOOo = new C0441ILl(new IL1Iii());

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public IInterface f698;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.IL丨丨l$IL1Iii */
    public class IL1Iii implements IInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    private C0441ILl(IInterface iInterface) {
        super(iInterface.asBinder());
        this.f698 = iInterface;
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static C0441ILl m618OO8() {
        return f69700oOOo;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public int m620oo0OOO8() {
        this.f665oO = true;
        m600O8();
        m62100oOOo();
        return 0;
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public int m62100oOOo() {
        return 0;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f698;
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("createSession"));
        m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("getMySessions"));
        m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("uninstall"));
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("installExistingPackage"));
        }
        if (i7 >= 30) {
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("uninstallExistingPackage"));
        }
        if (i7 >= 31) {
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("setAllowUnlimitedSilentUpdates"));
        }
        if (i7 >= 33) {
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("checkInstallConstraints"));
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("waitForInstallConstraints"));
        }
        if (i7 == 35) {
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("installPackageArchived"));
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("requestArchive"));
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("requestUnarchive"));
        }
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m619O8oO888(Object obj) {
        IInterface iInterface = (IInterface) obj;
        m591O8oO888(iInterface.asBinder());
        this.f698 = iInterface;
        this.f665oO = false;
        return 0;
    }
}
