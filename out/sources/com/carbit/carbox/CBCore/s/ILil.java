package com.carbit.carbox.CBCore.s;

import android.compat.Compatibility;
import android.os.Build;
import com.carbit.carbox.CBCore.b0.C0435il;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final List<Long> f684O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static final List<Long> f685O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final List<Long> f686Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final List<Long> f687o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static final List<Long> f688oO;

    public class IL1Iii extends Compatibility.Callbacks {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ com.carbit.carbox.CBCore.a0.ILil.IiL f689O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final /* synthetic */ int f690O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ Object f691Ooo;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final /* synthetic */ com.carbit.carbox.CBCore.a0.ILil.IiL f692o0o0;

        public IL1Iii(com.carbit.carbox.CBCore.a0.ILil.IiL iiL, Object obj, int i7, com.carbit.carbox.CBCore.a0.ILil.IiL iiL2) {
            this.f689O8oO888 = iiL;
            this.f691Ooo = obj;
            this.f690O8 = i7;
            this.f692o0o0 = iiL2;
        }

        public boolean isChangeEnabled(long j7) {
            if (ILil.m617Ooo(j7, this.f690O8)) {
                return ((Boolean) this.f692o0o0.m121O8oO888(this.f691Ooo, Long.valueOf(j7))).booleanValue();
            }
            LlLLL.m697Ooo("CompatibilityProxy", "isChangeEnabled  changeId=" + j7 + " return false");
            return false;
        }

        public void reportChange(long j7) {
            this.f689O8oO888.m121O8oO888(this.f691Ooo, Long.valueOf(j7));
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.ILil$ILil, reason: collision with other inner class name */
    public class C0039ILil implements Compatibility.BehaviorChangeDelegate {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ com.carbit.carbox.CBCore.a0.ILil.IiL f693O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final /* synthetic */ int f694O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ Object f695Ooo;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final /* synthetic */ com.carbit.carbox.CBCore.a0.ILil.IiL f696o0o0;

        public C0039ILil(com.carbit.carbox.CBCore.a0.ILil.IiL iiL, Object obj, int i7, com.carbit.carbox.CBCore.a0.ILil.IiL iiL2) {
            this.f693O8oO888 = iiL;
            this.f695Ooo = obj;
            this.f694O8 = i7;
            this.f696o0o0 = iiL2;
        }

        public boolean isChangeEnabled(long j7) {
            if (ILil.m617Ooo(j7, this.f694O8)) {
                return ((Boolean) this.f696o0o0.m121O8oO888(this.f695Ooo, Long.valueOf(j7))).booleanValue();
            }
            LlLLL.m697Ooo("CompatibilityProxy", "isChangeEnabled  changeId=" + j7 + " return false");
            return false;
        }

        public void onChangeReported(long j7) {
            this.f693O8oO888.m121O8oO888(this.f695Ooo, Long.valueOf(j7));
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f684O8oO888 = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f686Ooo = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        f685O8 = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        f687o0o0 = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        f688oO = arrayList5;
        try {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 34) {
                arrayList2.add(211757425L);
            }
            if (i7 >= 30) {
                arrayList2.add(C0435il.f173O8.m129Ooo(148180766L));
                arrayList2.add(com.carbit.carbox.CBCore.s0.ILil.Oo0.m129Ooo(148534348L));
                arrayList2.add(com.carbit.carbox.CBCore.s0.ILil.f712O.m129Ooo(130595455L));
                if (i7 == 30) {
                    arrayList3.add(com.carbit.carbox.CBCore.m0.IL1Iii.f468Ooo.m129Ooo(144027538L));
                }
                arrayList.add(com.carbit.carbox.CBCore.s0.IL1Iii.f710Ooo.m129Ooo(145147528L));
            }
            if (i7 >= 31) {
                arrayList3.add(com.carbit.carbox.CBCore.b0.llliI.f167Ooo.m129Ooo(160794467L));
                arrayList3.add(com.carbit.carbox.CBCore.k0.IL1Iii.f458Ooo.m129Ooo(136069189L));
                arrayList3.add(com.carbit.carbox.CBCore.m0.IL1Iii.f467O8.m129Ooo(171317480L));
                arrayList3.add(com.carbit.carbox.CBCore.m0.IL1Iii.f469o0o0.m129Ooo(169887240L));
                arrayList3.add(com.carbit.carbox.CBCore.m0.IL1Iii.f470oO.m129Ooo(144027538L));
                arrayList3.add(com.carbit.carbox.CBCore.s0.ILil.f717o0O0O.m129Ooo(182185642L));
            }
            if (i7 >= 33) {
                arrayList4.add(com.carbit.carbox.CBCore.c0.IL1Iii.f198O8.m129Ooo(140852299L));
                arrayList4.add(com.carbit.carbox.CBCore.c0.IL1Iii.f200o0o0.m129Ooo(140852299L));
            }
            if (i7 >= 34) {
                arrayList5.add(com.carbit.carbox.CBCore.c0.ILil.f202Ooo.m129Ooo(255371817L));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m617Ooo(long j7, int i7) {
        if (i7 <= 28 && f684O8oO888.contains(Long.valueOf(j7))) {
            return false;
        }
        if (i7 <= 29 && f686Ooo.contains(Long.valueOf(j7))) {
            return false;
        }
        if (i7 <= 30 && f685O8.contains(Long.valueOf(j7))) {
            return false;
        }
        if (i7 > 32 || !f687o0o0.contains(Long.valueOf(j7))) {
            return i7 > 33 || !f688oO.contains(Long.valueOf(j7));
        }
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m613O8oO888(int i7, int i8, String str) {
        try {
            int i9 = Build.VERSION.SDK_INT;
            LlLLL.m693O8oO888("CompatibilityProxy", "compatTargetVersion SDK_INT=" + i9 + ", appTargetSdkVersion=" + i7 + ", hostTargetSdkVersion=" + i8 + " , ProcessName=" + str);
            if (i9 < 30 || i8 < 30 || i7 >= i8 || i7 > i9) {
                LlLLL.m693O8oO888("CompatibilityProxy", "compatTargetVersion: not setCallback or setBehaviorChangeDelegate");
            } else {
                LlLLL.m693O8oO888("CompatibilityProxy", "compatTargetVersion: setCallback or setBehaviorChangeDelegate");
                Object objM128Ooo = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.compat.Compatibility").m110Ooo("sCallbacks").m128Ooo();
                if (i9 == 30) {
                    m616Ooo(objM128Ooo, i7, i8);
                } else {
                    m614O8oO888(objM128Ooo, i7, i8);
                }
            }
        } catch (Throwable th) {
            LlLLL.m698Ooo("CompatibilityProxy", "compatTargetVersion error", th);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m616Ooo(Object obj, int i7, int i8) {
        try {
            com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.compat.Compatibility$Callbacks");
            Class<?> cls = Long.TYPE;
            Compatibility.setCallbacks(new IL1Iii(iLilM100oO.m109Ooo("reportChange", cls), obj, i7, iLilM100oO.m109Ooo("isChangeEnabled", cls)));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m614O8oO888(Object obj, int i7, int i8) {
        try {
            com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.compat.Compatibility$BehaviorChangeDelegate");
            Class<?> cls = Long.TYPE;
            Compatibility.setBehaviorChangeDelegate(new C0039ILil(iLilM100oO.m109Ooo("onChangeReported", cls), obj, i7, iLilM100oO.m109Ooo("isChangeEnabled", cls)));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
