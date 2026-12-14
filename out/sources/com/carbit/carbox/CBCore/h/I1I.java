package com.carbit.carbox.CBCore.h;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.b0.Lil;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.x.IL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.system.pm.iILLL1;
import com.carbit.carboxcore.entity.am.RunningTaskInfo;
import com.carbit.carboxcore.proxy.ProxyActivity;
import com.google.android.exoplayer2.C;
import com.mapbox.search.result.SearchAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public class I1I {
    public static final /* synthetic */ boolean Oo0 = true;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int f397o0o0;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Map<Integer, iILLL1> f396Ooo = new LinkedHashMap();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Map<String, ILil> f395O8 = new HashMap();

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final Handler f398oO = new IL1Iii(Looper.getMainLooper());

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ActivityManager f394O8oO888 = (ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY);

    public class IL1Iii extends Handler {
        public IL1Iii(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            if (message.what != 0 || (str = (String) message.obj) == null) {
                return;
            }
            I1I.this.f395O8.remove(str);
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final void m258O8(int i7) {
        Iterator<iILLL1> it = this.f396Ooo.values().iterator();
        while (it.hasNext()) {
            for (ILil iLil : it.next().f435oO) {
                if (iLil.f414O == i7) {
                    if (!Oo0 && iLil.f420 == null) {
                        throw new AssertionError();
                    }
                    LlLLL.m695O8("ActivityStack", "FAN:VS:[killAllActProcess][processRecord=" + iLil.f420 + "][002]");
                    com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m224O8(iLil.f420);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String m261Ooo(IBinder iBinder, int i7) {
        ILil iLilM249O8oO888;
        synchronized (this.f396Ooo) {
            try {
                m252O8oO888();
                ILil iLilM249O8oO889 = m249O8oO888(i7, iBinder);
                if (iLilM249O8oO889 == null || (iLilM249O8oO888 = m249O8oO888(i7, iLilM249O8oO889.f415O8)) == null) {
                    return com.carbit.carboxcore.IL1Iii.Oo();
                }
                ActivityInfo activityInfo = iLilM249O8oO888.f417o0o0;
                Objects.requireNonNull(activityInfo);
                return activityInfo.packageName;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m264o0o0(int i7, IBinder iBinder) {
        synchronized (this.f396Ooo) {
            try {
                m252O8oO888();
                ILil iLilM249O8oO888 = m249O8oO888(i7, iBinder);
                if (iLilM249O8oO888 == null) {
                    LlLLL.m697Ooo("ActivityStack", "onFinishActivity: activityRecord is null, token: " + iBinder);
                    return;
                }
                iLilM249O8oO888.f419o0O0O = true;
                StringBuilder sb = new StringBuilder();
                sb.append("onFinishActivity : ");
                ComponentName componentName = iLilM249O8oO888.f418oO;
                Objects.requireNonNull(componentName);
                sb.append(componentName);
                sb.append(SearchAddress.SEPARATOR);
                sb.append(iBinder);
                LlLLL.m693O8oO888("ActivityStack", sb.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m257O8oO888(Intent intent, int i7) {
        return (intent.getFlags() & i7) != 0;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m259O8(int i7, IBinder iBinder) {
        synchronized (this.f396Ooo) {
            try {
                m252O8oO888();
                ILil iLilM249O8oO888 = m249O8oO888(i7, iBinder);
                if (iLilM249O8oO888 == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("onActivityResumed : ");
                ComponentName componentName = iLilM249O8oO888.f418oO;
                Objects.requireNonNull(componentName);
                sb.append(componentName);
                sb.append(SearchAddress.SEPARATOR);
                sb.append(iBinder);
                LlLLL.m693O8oO888("ActivityStack", sb.toString());
                iILLL1 iilll1 = iLilM249O8oO888.f411O8oO888;
                Objects.requireNonNull(iilll1);
                synchronized (iilll1.f435oO) {
                    iLilM249O8oO888.f411O8oO888.m306Ooo(iLilM249O8oO888);
                    iLilM249O8oO888.f411O8oO888.m303O8oO888(iLilM249O8oO888);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public RunningTaskInfo m260Ooo(int i7) {
        synchronized (this.f396Ooo) {
            try {
                iILLL1 iilll1 = this.f396Ooo.get(Integer.valueOf(i7));
                if (iilll1 == null) {
                    return null;
                }
                return iilll1.m302O8oO888();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m263o0o0(int i7) {
        if (i7 != 0) {
            this.f397o0o0 = i7;
        }
        LlLLL.m693O8oO888("ActivityStack", "setLauncherDisplayId " + i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m256O8oO888(ILil iLil, Intent intent) {
        try {
            com.carbit.carbox.CBCore.f.I1I i1i = iLil.f420;
            Objects.requireNonNull(i1i);
            i1i.f304O8.handleNewIntent(iLil.f416Ooo, intent);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m262Ooo(int i7, IBinder iBinder) {
        synchronized (this.f396Ooo) {
            try {
                m252O8oO888();
                ILil iLilM249O8oO888 = m249O8oO888(i7, iBinder);
                if (iLilM249O8oO888 == null) {
                    return;
                }
                iLilM249O8oO888.f419o0O0O = true;
                StringBuilder sb = new StringBuilder();
                sb.append("onActivityDestroyed : ");
                ComponentName componentName = iLilM249O8oO888.f418oO;
                Objects.requireNonNull(componentName);
                sb.append(componentName);
                sb.append(SearchAddress.SEPARATOR);
                sb.append(iBinder);
                LlLLL.m693O8oO888("ActivityStack", sb.toString());
                iILLL1 iilll1 = iLilM249O8oO888.f411O8oO888;
                Objects.requireNonNull(iilll1);
                synchronized (iilll1.f435oO) {
                    iLilM249O8oO888.f411O8oO888.m306Ooo(iLilM249O8oO888);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ILil m248O8oO888(int i7, ComponentName componentName) {
        ILil iLil = null;
        for (iILLL1 iilll1 : this.f396Ooo.values()) {
            if (i7 == iilll1.f433Ooo) {
                for (ILil iLil2 : iilll1.f435oO) {
                    if (Objects.equals(iLil2.f418oO, componentName)) {
                        iLil = iLil2;
                        break;
                    }
                }
            }
        }
        return iLil;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ILil m249O8oO888(int i7, IBinder iBinder) {
        ILil iLil = null;
        if (iBinder != null) {
            for (iILLL1 iilll1 : this.f396Ooo.values()) {
                if (i7 == iilll1.f433Ooo) {
                    for (ILil iLil2 : iilll1.f435oO) {
                        if (iLil2.f416Ooo == iBinder) {
                            iLil = iLil2;
                            break;
                        }
                    }
                }
            }
        }
        return iLil;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final iILLL1 m251O8oO888(int i7, String str) {
        synchronized (this.f396Ooo) {
            try {
                for (iILLL1 iilll1 : this.f396Ooo.values()) {
                    if (i7 == iilll1.f433Ooo && iilll1.f432O8.equals(str)) {
                        return iilll1;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m253O8oO888(int i7) {
        LlLLL.m693O8oO888("ActivityStack", "finishAllActivity() userId=" + i7);
        Iterator<iILLL1> it = this.f396Ooo.values().iterator();
        while (it.hasNext()) {
            for (ILil iLil : it.next().f435oO) {
                if (iLil.f414O == i7 && iLil.f419o0O0O) {
                    try {
                        if (!Oo0 && iLil.f420 == null) {
                            throw new AssertionError();
                        }
                        iLil.f420.f304O8.finishActivity(iLil.f416Ooo);
                    } catch (RemoteException unused) {
                        continue;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ComponentName m245O8oO888(IBinder iBinder, int i7) {
        ILil iLilM249O8oO888;
        synchronized (this.f396Ooo) {
            try {
                m252O8oO888();
                ILil iLilM249O8oO889 = m249O8oO888(i7, iBinder);
                return (iLilM249O8oO889 == null || (iLilM249O8oO888 = m249O8oO888(i7, iLilM249O8oO889.f415O8)) == null) ? new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), ProxyActivity.P0.class.getName()) : iLilM249O8oO888.f418oO;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Intent m247O8oO888(Intent intent, int i7, com.carbit.carbox.CBCore.w.IL1Iii iL1Iii, ActivityInfo activityInfo) {
        Intent intent2 = new Intent();
        LlLLL.m693O8oO888("ActivityStack", " getStartStubActivityIntentInner()");
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            Resources resourcesM1169O8oO888 = iILLL1.m1169O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo(), activityInfo.applicationInfo);
            int i8 = activityInfo.theme;
            if (i8 == 0) {
                i8 = activityInfo.applicationInfo.theme;
            }
            if (!Oo0 && resourcesM1169O8oO888 == null) {
                throw new AssertionError();
            }
            typedArrayObtainStyledAttributes = resourcesM1169O8oO888.newTheme().obtainStyledAttributes(i8, com.carbit.carbox.CBCore.x0.IL1Iii.f904.m128Ooo());
            boolean z6 = typedArrayObtainStyledAttributes.getBoolean(com.carbit.carbox.CBCore.x0.IL1Iii.Oo.m128Ooo().intValue(), false);
            intent2.setComponent(z6 ? new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), com.carbit.carbox.CBCore.v.IL1Iii.m641O8oO888(i7)) : new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), com.carbit.carbox.CBCore.v.IL1Iii.m644O8(i7)));
            LlLLL.m693O8oO888("ActivityStack", activityInfo + ", windowIsTranslucent: " + z6);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                intent2.setComponent(new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), com.carbit.carbox.CBCore.v.IL1Iii.m644O8(i7)));
                if (0 != 0) {
                }
                com.carbit.carbox.CBCore.w.IL1Iii.m653O8oO888(intent2, intent, iL1Iii.f827Ooo, iL1Iii.f828o0o0, iL1Iii.f825O8oO888);
                LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityProcess:getStartStubActivityIntentInner][shadow=" + intent2 + "][002]");
                return intent2;
            } catch (Throwable th2) {
                if (0 != 0) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th2;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        com.carbit.carbox.CBCore.w.IL1Iii.m653O8oO888(intent2, intent, iL1Iii.f827Ooo, iL1Iii.f828o0o0, iL1Iii.f825O8oO888);
        LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityProcess:getStartStubActivityIntentInner][shadow=" + intent2 + "][002]");
        return intent2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ILil m250O8oO888(Intent intent, ActivityInfo activityInfo, IBinder iBinder, int i7, int i8) {
        ILil iLilM293O8oO888 = ILil.m293O8oO888(intent, activityInfo, iBinder, i7, i8);
        synchronized (this.f395O8) {
            this.f395O8.put(iLilM293O8oO888.f41300oOOo, iLilM293O8oO888);
            this.f398oO.sendMessageDelayed(Message.obtain(this.f398oO, 0, iLilM293O8oO888.f41300oOOo), C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        }
        return iLilM293O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m255O8oO888(com.carbit.carbox.CBCore.f.I1I i1i, int i7, IBinder iBinder, String str) {
        ILil iLil = this.f395O8.get(str);
        LlLLL.m693O8oO888("ActivityStack", "onActivityCreated: taskId=" + i7 + ", token=" + iBinder + ", activityToken=" + str + ", record=" + iLil);
        if (iLil == null) {
            return;
        }
        synchronized (this.f395O8) {
            this.f395O8.remove(str);
            this.f398oO.removeMessages(0, str);
        }
        synchronized (this.f396Ooo) {
            try {
                m252O8oO888();
                iILLL1 iilll1 = this.f396Ooo.get(Integer.valueOf(i7));
                if (iilll1 == null) {
                    int i8 = iLil.f414O;
                    ActivityInfo activityInfo = iLil.f417o0o0;
                    Objects.requireNonNull(activityInfo);
                    iilll1 = new iILLL1(i7, i8, IL.m678O8oO888(activityInfo));
                    iilll1.f434o0o0 = iLil.Oo0;
                    LlLLL.m693O8oO888("ActivityStack", "onActivityCreated : mTasks.put() taskId=" + i7 + ", taskRecord=" + iilll1);
                    this.f396Ooo.put(Integer.valueOf(i7), iilll1);
                } else {
                    LlLLL.m693O8oO888("ActivityStack", "onActivityCreated: taskRecord already exists, taskId: " + i7 + ", taskRecord: " + iilll1);
                }
                iLil.f416Ooo = iBinder;
                iLil.f420 = i1i;
                iLil.f411O8oO888 = iilll1;
                iilll1.m303O8oO888(iLil);
                StringBuilder sb = new StringBuilder();
                sb.append("onActivityCreated : ");
                ComponentName componentName = iLil.f418oO;
                Objects.requireNonNull(componentName);
                sb.append(componentName);
                sb.append(SearchAddress.SEPARATOR);
                sb.append(iBinder);
                sb.append(SearchAddress.SEPARATOR);
                sb.append(str);
                LlLLL.m693O8oO888("ActivityStack", sb.toString());
                Iterator<ILil> it = iilll1.f435oO.iterator();
                while (it.hasNext()) {
                    LlLLL.m693O8oO888("ActivityStack", "onActivityCreated:  token=" + it.next().f416Ooo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m254O8oO888(int i7, IBinder iBinder, Intent intent) {
        synchronized (this.f396Ooo) {
            try {
                m252O8oO888();
                ILil iLilM249O8oO888 = m249O8oO888(i7, iBinder);
                if (iLilM249O8oO888 == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("onActivityNewIntent : ");
                ComponentName componentName = iLilM249O8oO888.f418oO;
                Objects.requireNonNull(componentName);
                sb.append(componentName);
                sb.append(SearchAddress.SEPARATOR);
                sb.append(iBinder);
                LlLLL.m693O8oO888("ActivityStack", sb.toString());
                LlLLL.m692O8oO888("ActivityStack", intent);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m244O8oO888(IInterface iInterface, Intent intent, String str, IBinder iBinder, String str2, int i7, int i8, Bundle bundle) {
        int i9 = i8 & (-15);
        try {
            LlLLL.m697Ooo("ActivityStack", String.format("AMS.startActivity(caller(%s), callingPackage(%s), intent(%s), resolvedType(%s), resultTo(%s), resultWho(%s), requestCode(%s), flags(%s), profile(%s), options(%s))", iInterface, com.carbit.carboxcore.IL1Iii.Oo(), intent, str, iBinder, str2, Integer.valueOf(i7), Integer.valueOf(i9), null, bundle));
            Lil.f76o0o0.m121O8oO888(com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]), iInterface, com.carbit.carboxcore.IL1Iii.Oo(), intent, str, iBinder, str2, Integer.valueOf(i7), Integer.valueOf(i9), null, bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m242O8oO888(int i7, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        if (intentArr == null) {
            throw new NullPointerException("intents is null");
        }
        if (strArr == null) {
            throw new NullPointerException("resolvedTypes is null");
        }
        if (intentArr.length != strArr.length) {
            throw new IllegalArgumentException("intents are length different than resolvedTypes");
        }
        for (int i8 = 0; i8 < intentArr.length; i8++) {
            m241O8oO888(i7, intentArr[i8], strArr[i8], iBinder, (String) null, -1, 0, bundle);
        }
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m240O8oO888(int i7, Intent intent, ActivityInfo activityInfo, IBinder iBinder, int i8, int i9, Bundle bundle) {
        Intent intentM246O8oO888 = m246O8oO888(i7, intent, activityInfo, m250O8oO888(intent, activityInfo, iBinder, i8, i7));
        if (intentM246O8oO888 == null) {
            return -1;
        }
        LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityInNewTaskLocked][shadow=" + intentM246O8oO888 + "][002]");
        intentM246O8oO888.addFlags(134217728);
        intentM246O8oO888.addFlags(524288);
        intentM246O8oO888.addFlags(268435456);
        intentM246O8oO888.addFlags(i9);
        LlLLL.m697Ooo("ActivityStack", "startActivityInNewTaskLocked() shadow=" + intentM246O8oO888 + ",resultTo=" + iBinder);
        com.carbit.carboxcore.IL1Iii.m79800oOOo().startActivity(intentM246O8oO888, bundle);
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m243O8oO888(Intent intent, String str, IBinder iBinder, String str2, int i7, int i8, Bundle bundle, int i9, ILil iLil, ActivityInfo activityInfo, int i10) {
        LlLLL.m693O8oO888("ActivityStack", "startActivityInSourceTask() resultTo=" + iBinder);
        Intent intentM246O8oO888 = m246O8oO888(i9, intent, activityInfo, m250O8oO888(intent, activityInfo, iBinder, i7, i9));
        intentM246O8oO888.setAction(UUID.randomUUID().toString());
        intentM246O8oO888.addFlags(i10);
        if (iBinder == null) {
            intentM246O8oO888.addFlags(268435456);
        }
        com.carbit.carbox.CBCore.f.I1I i1i = iLil.f420;
        Objects.requireNonNull(i1i);
        return m244O8oO888(i1i.f306o0o0, intentM246O8oO888, str, iBinder, str2, i7, i8, bundle);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m241O8oO888(int i7, Intent intent, String str, IBinder iBinder, String str2, int i8, int i9, Bundle bundle) {
        iILLL1 iilll1M251O8oO888;
        boolean z6;
        iILLL1 iilll1;
        int i10;
        iILLL1 iilll2;
        IBinder iBinder2;
        boolean z7;
        boolean z8;
        int i11;
        ILil iLilM305Ooo;
        IBinder iBinder3;
        IBinder iBinder4 = iBinder;
        LlLLL.Oo0("ActivityStack", String.format("startActivityLocked(userId(%s), intent(%s), resolvedType(%s), resultTo(%s), resultWho(%s), requestCode(%s), flags(%s), options(%s))", Integer.valueOf(i7), intent, str, iBinder, str2, Integer.valueOf(i8), Integer.valueOf(i9), bundle));
        try {
            if (L11I.m457oo0OOO8().m502o0o8()) {
                return 0;
            }
            synchronized (this.f396Ooo) {
                m252O8oO888();
            }
            LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityLocked][mTasks.size=" + this.f396Ooo.size() + ",resultTo=" + iBinder4 + "][000]");
            Bundle bundle2 = bundle == null ? new Bundle() : bundle;
            int i12 = this.f397o0o0;
            if (i12 > 0) {
                bundle2.putInt("android.activity.launchDisplayId", i12);
                LlLLL.m697Ooo("ActivityStack", "patch displayid " + this.f397o0o0);
            }
            LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityLocked][userId=" + i7 + "][001]");
            ResolveInfo resolveInfoResolveActivity = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().resolveActivity(intent, 1, str, i7);
            if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null) {
                LlLLL.Oo0("ActivityStack", "startActivityLocked: resolveInfo return");
                return 0;
            }
            LlLLL.m693O8oO888("ActivityStack", "startActivityLocked : " + resolveInfoResolveActivity.activityInfo + ", intent:" + intent);
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            ILil iLilM249O8oO888 = m249O8oO888(i7, iBinder4);
            if (iLilM249O8oO888 == null) {
                LlLLL.m693O8oO888("ActivityStack", "startActivityLocked: sourceRecord is null, resultTo: " + iBinder4);
                iBinder4 = null;
            }
            iILLL1 iilll3 = iLilM249O8oO888 != null ? iLilM249O8oO888.f411O8oO888 : null;
            String strM678O8oO888 = IL.m678O8oO888(activityInfo);
            boolean z9 = m257O8oO888(intent, 536870912) || activityInfo.launchMode == 1;
            boolean zM257O8oO888 = m257O8oO888(intent, 268435456);
            boolean zM257O8oO889 = m257O8oO888(intent, 67108864);
            boolean zM257O8oO8810 = m257O8oO888(intent, 32768);
            LlLLL.m697Ooo("ActivityStack", "singleTop:" + z9 + ", newTask:" + zM257O8oO888 + ", clearTop:" + zM257O8oO889 + ", clearTask:" + zM257O8oO8810 + ", launchModeFlags:0, taskAffinity:" + strM678O8oO888 + ", activityInfo.launchMode:" + activityInfo.launchMode + ", sourceTask=" + iilll3);
            int i13 = activityInfo.launchMode;
            if (i13 == 0 || i13 == 1 || i13 == 2) {
                iilll1M251O8oO888 = m251O8oO888(i7, strM678O8oO888);
                if (iilll1M251O8oO888 == null && !zM257O8oO888) {
                    iilll1M251O8oO888 = iilll3;
                }
            } else {
                iilll1M251O8oO888 = i13 != 3 ? null : m251O8oO888(i7, strM678O8oO888);
            }
            LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityLocked][taskRecord=" + iilll1M251O8oO888 + ",callingpid=" + Binder.getCallingPid() + "][003]");
            if (iilll1M251O8oO888 == null || L11I.m457oo0OOO8().m534oO00O() != Binder.getCallingPid()) {
                z6 = false;
            } else {
                LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityLocked][intent.getFlags()=" + intent.getFlags() + ",callingpid=" + Binder.getCallingPid() + "][003-001]");
                try {
                    L11I.m457oo0OOO8().m476O8oO888(intent.getPackage());
                    intent.addFlags(67108864);
                    intent.addFlags(32768);
                    intent.addFlags(268435456);
                    LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityLocked][intent.getFlags()=" + intent.getFlags() + ",Record=" + m248O8oO888(i7, iilll1M251O8oO888.f434o0o0.getComponent()) + "][003-002]");
                    zM257O8oO889 = true;
                    z6 = true;
                    zM257O8oO8810 = true;
                    zM257O8oO888 = true;
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
            }
            if (iilll1M251O8oO888 == null && iBinder4 != null && i8 != 0) {
                String stringExtra = intent.getStringExtra("_cAr_b_oX_|_activity_token_v_");
                StringBuilder sb = new StringBuilder();
                iilll1 = iilll1M251O8oO888;
                sb.append("originalActivityToken: ");
                sb.append(stringExtra);
                LlLLL.m693O8oO888("ActivityStack", sb.toString());
                if (stringExtra != null && !stringExtra.isEmpty()) {
                    ILil iLil = this.f395O8.get(stringExtra);
                    LlLLL.m693O8oO888("ActivityStack", "findActivityRecordByToken: " + iLil);
                    if (iLil != null && (iBinder3 = iLil.f415O8) != null) {
                        ILil iLilM249O8oO889 = m249O8oO888(i7, iBinder3);
                        if (iLilM249O8oO889 != null) {
                            iILLL1 iilll4 = iLilM249O8oO889.f411O8oO888;
                            LlLLL.m693O8oO888("ActivityStack", "findActivityRecordByToken taskRecord: " + iilll4);
                            iBinder4 = iLil.f415O8;
                            i10 = iLil.f412OO8;
                            iilll2 = iilll4;
                        } else {
                            LlLLL.m693O8oO888("ActivityStack", "findActivityRecordByToken taskRecord is null");
                        }
                    }
                }
                if (iilll2 != null || iilll2.m304O8()) {
                    return m240O8oO888(i7, intent, activityInfo, iBinder4, i10, 0, bundle2);
                }
                if (!z6) {
                    LlLLL.m693O8oO888("ActivityStack", "startActivityLocked: moveTaskToFront: intent=" + intent.getComponent());
                    L11I.m457oo0OOO8().m480O8oO888(iilll2.f431O8oO888, 0);
                }
                boolean z10 = (zM257O8oO889 || z9 || zM257O8oO8810 || !IL.m680O8oO888(iilll2.f434o0o0, intent) || iilll2.f434o0o0.getFlags() != intent.getFlags()) ? false : true;
                if (z10 && !z6) {
                    LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityLocked][startTaskToFront=" + z10 + "][003-002]");
                    return 0;
                }
                ILil iLilM305Ooo2 = iilll2.m305Ooo();
                ILil iLilM248O8oO888 = m248O8oO888(i7, IL.m677O8oO888((ComponentInfo) activityInfo));
                StringBuilder sb2 = new StringBuilder();
                Bundle bundle3 = bundle2;
                sb2.append("topActivityRecord:");
                sb2.append(iLilM305Ooo2);
                LlLLL.m693O8oO888("ActivityStack", sb2.toString());
                LlLLL.m693O8oO888("ActivityStack", "targetActivityRecord:" + iLilM248O8oO888);
                if (!zM257O8oO889 || iLilM248O8oO888 == null) {
                    iBinder2 = iBinder4;
                    z7 = zM257O8oO8810;
                    z8 = zM257O8oO888;
                    i11 = i10;
                    iLilM248O8oO888 = null;
                } else {
                    iILLL1 iilll5 = iLilM248O8oO888.f411O8oO888;
                    Objects.requireNonNull(iilll5);
                    synchronized (iilll5.f435oO) {
                        try {
                            int size = iLilM248O8oO888.f411O8oO888.f435oO.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    i11 = i10;
                                    ILil iLil2 = iLilM248O8oO888.f411O8oO888.f435oO.get(size);
                                    if (iLil2 == iLilM248O8oO888) {
                                        iBinder2 = iBinder4;
                                        z7 = zM257O8oO8810;
                                        z8 = zM257O8oO888;
                                        if (z9 && !z6) {
                                            break;
                                        }
                                        iLilM248O8oO888.f419o0O0O = true;
                                    } else {
                                        iLil2.f419o0O0O = true;
                                        boolean z11 = zM257O8oO888;
                                        StringBuilder sb3 = new StringBuilder();
                                        boolean z12 = zM257O8oO8810;
                                        sb3.append("makerFinish: ");
                                        ComponentName componentName = iLil2.f418oO;
                                        Objects.requireNonNull(componentName);
                                        sb3.append(componentName);
                                        LlLLL.m693O8oO888("ActivityStack", sb3.toString());
                                        size--;
                                        i10 = i11;
                                        iBinder4 = iBinder4;
                                        zM257O8oO888 = z11;
                                        zM257O8oO8810 = z12;
                                    }
                                } else {
                                    iBinder2 = iBinder4;
                                    z7 = zM257O8oO8810;
                                    z8 = zM257O8oO888;
                                    i11 = i10;
                                }
                                iLilM248O8oO888 = null;
                                break;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z9 && !zM257O8oO889 && IL.m680O8oO888(iLilM305Ooo2.Oo0, intent)) {
                    iLilM248O8oO888 = iLilM305Ooo2;
                }
                if (activityInfo.launchMode == 2 && !zM257O8oO889) {
                    if (IL.m680O8oO888(iLilM305Ooo2.Oo0, intent)) {
                        iLilM248O8oO888 = iLilM305Ooo2;
                    } else {
                        ILil iLilM248O8oO889 = m248O8oO888(i7, IL.m677O8oO888((ComponentInfo) activityInfo));
                        if (iLilM248O8oO889 != null) {
                            synchronized (iilll2.f435oO) {
                                try {
                                    boolean z13 = true;
                                    int size2 = iilll2.f435oO.size() - 1;
                                    while (size2 >= 0) {
                                        ILil iLil3 = iilll2.f435oO.get(size2);
                                        if (iLil3 == iLilM248O8oO889) {
                                            break;
                                        }
                                        iLil3.f419o0O0O = z13;
                                        size2--;
                                        z13 = true;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            iLilM248O8oO888 = iLilM248O8oO889;
                        }
                    }
                }
                if (activityInfo.launchMode == 3) {
                    iLilM248O8oO888 = iLilM305Ooo2;
                }
                if (z7 && z8) {
                    Iterator<ILil> it = iilll2.f435oO.iterator();
                    while (it.hasNext()) {
                        it.next().f419o0O0O = true;
                    }
                }
                LlLLL.m693O8oO888("ActivityStack", "newIntentRecord:" + iLilM248O8oO888);
                LlLLL.m693O8oO888("ActivityStack", "resetTask:" + z6);
                if (z6) {
                    m258O8(i7);
                    return m240O8oO888(i7, intent, activityInfo, iBinder2, i11, 0, bundle3);
                }
                m253O8oO888(i7);
                if (iLilM248O8oO888 != null) {
                    m256O8oO888(iLilM248O8oO888, intent);
                    return 0;
                }
                StringBuilder sb4 = new StringBuilder();
                sb4.append("resultTo:");
                IBinder iBinder5 = iBinder2;
                sb4.append(iBinder5);
                LlLLL.m693O8oO888("ActivityStack", sb4.toString());
                if (iBinder5 != null ? !(iilll3 == 0 || (iLilM305Ooo = iilll3.m305Ooo()) == null) : (iLilM305Ooo = iilll2.m305Ooo()) != null) {
                    iBinder5 = iLilM305Ooo.f416Ooo;
                }
                return m243O8oO888(intent, str, iBinder5, str2, i11, i9, bundle3, i7, iLilM305Ooo2, activityInfo, 0);
            }
            iilll1 = iilll1M251O8oO888;
            i10 = i8;
            iilll2 = iilll1;
            if (iilll2 != null) {
            }
            return m240O8oO888(i7, intent, activityInfo, iBinder4, i10, 0, bundle2);
        } catch (RemoteException e8) {
            throw new RuntimeException(e8);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Intent m246O8oO888(int i7, Intent intent, ActivityInfo activityInfo, ILil iLil) {
        com.carbit.carbox.CBCore.w.IL1Iii iL1Iii = new com.carbit.carbox.CBCore.w.IL1Iii(i7, activityInfo, intent, iLil.f41300oOOo);
        LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityProcess][info.processName=" + activityInfo.processName + "][000]");
        com.carbit.carbox.CBCore.f.I1I i1iM218O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m218O8oO888(activityInfo.packageName, activityInfo.processName, i7, -1, Binder.getCallingPid());
        LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityProcess][targetApp=" + i1iM218O8oO888 + "][001]");
        if (i1iM218O8oO888 == null) {
            throw new RuntimeException("Unable to create process, name:" + activityInfo.name);
        }
        LlLLL.m695O8("ActivityStack", "FAN:VS:[createVirtualDisplay:startActivityProcess][processName=" + i1iM218O8oO888.f305Ooo + "][002]");
        return m247O8oO888(intent, i1iM218O8oO888.f308o0O0O, iL1Iii, activityInfo);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m252O8oO888() {
        List<ActivityManager.RecentTaskInfo> recentTasks = this.f394O8oO888.getRecentTasks(100, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LlLLL.m695O8("ActivityStack", "FAN:VS:[synchronizeTasks][recentTasks.size=" + recentTasks.size() + "][000]");
        for (int size = recentTasks.size() + (-1); size >= 0; size--) {
            ActivityManager.RecentTaskInfo recentTaskInfo = recentTasks.get(size);
            iILLL1 iilll1 = this.f396Ooo.get(Integer.valueOf(recentTaskInfo.id));
            if (iilll1 != null) {
                linkedHashMap.put(Integer.valueOf(recentTaskInfo.id), iilll1);
            }
        }
        this.f396Ooo.clear();
        this.f396Ooo.putAll(linkedHashMap);
    }
}
