package com.carbit.carbox.CBCore.s;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.b0.iILLL1;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.fake.service.IActivityClientProxy;
import com.carbit.carboxcore.proxy.ProxyActivity;
import java.lang.reflect.Proxy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL implements com.carbit.carbox.CBCore.q.IL, Handler.Callback {
    public static final /* synthetic */ boolean Oo0 = true;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static IL f699oO = new IL();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Handler.Callback f700O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean f702Ooo = false;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public Handler.Callback f701O8 = null;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final AtomicBoolean f703o0o0 = new AtomicBoolean(false);

    public static IL Oo0() {
        return f699oO;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m622O8oO888(Object obj) {
        if (com.carbit.carbox.CBCore.a.IL1Iii.m45o0o0() != null) {
            String strM46oO = com.carbit.carbox.CBCore.a.IL1Iii.m46oO();
            if (!Oo0 && strM46oO == null) {
                throw new AssertionError();
            }
            ServiceInfo serviceInfoM125O8oO888 = iILLL1.I1I.f128Ooo.m125O8oO888(obj);
            if (!serviceInfoM125O8oO888.name.equals(com.carbit.carbox.CBCore.v.IL1Iii.m643O(com.carbit.carbox.CBCore.a.IL1Iii.Oo0())) && !serviceInfoM125O8oO888.name.equals(com.carbit.carbox.CBCore.v.IL1Iii.m648oO(com.carbit.carbox.CBCore.a.IL1Iii.Oo0()))) {
                LlLLL.Oo0("HCallbackProxy", "handleCreateService: " + obj + ", pId:" + com.carbit.carbox.CBCore.a.IL1Iii.Oo0());
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(strM46oO, serviceInfoM125O8oO888.name));
                com.carbit.carboxcore.IL1Iii.Oo0().m402O8oO888(intent, (String) null, false, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        boolean zHandleMessage;
        String str;
        LlLLL.Oo0("HCallbackProxy", "fan:vs:handleMessage= " + message);
        if (com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m6480() || this.f702Ooo || m627o0o0() == 0) {
            LlLLL.Oo0("HCallbackProxy", "handleMessage:return true: isReleaseHook");
            return true;
        }
        if (this.f703o0o0.getAndSet(true)) {
            LlLLL.m693O8oO888("HCallbackProxy", "handleMessage: reenter");
            return false;
        }
        if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
            try {
                Object obj = message.obj;
                if (obj instanceof IBinder) {
                    L11I.m450O8oO888((IBinder) obj);
                }
                if (message.what == iILLL1.IL.f147o0o0.m123Ooo().intValue()) {
                    iILLL1.IL.f147o0o0.m123Ooo().intValue();
                    this.f703o0o0.set(false);
                    LlLLL.Oo0("HCallbackProxy", "handleMessage:return true: SLEEPING");
                    return true;
                }
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }
        try {
            try {
                if (com.carbit.carbox.CBCore.y.IL.m764()) {
                    if (message.what == iILLL1.IL.f145O8.m128Ooo().intValue()) {
                        if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
                            L11I.m469o0o0(message.obj);
                            if (com.carbit.carboxcore.IL1Iii.m795OO8().m525Ooo(message)) {
                                LlLLL.Oo0("HCallbackProxy", "handleMessage:return true: FCentralManager.onHandleMessageWrap");
                                this.f703o0o0.set(false);
                                return true;
                            }
                            LlLLL.m695O8("HCallbackProxy", "FAN:VS:[getActivityLifecycleItem][getActivityCallBackItem][000]");
                            LlLLL.m695O8("HCallbackProxy", "fan:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][activityInfo=0][004-1T]");
                            if (m626Ooo(message.obj)) {
                                LlLLL.m695O8("HCallbackProxy", "fan:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][activityInfo=1][004-1T]");
                                if (L11I.m448O8oO888(message.obj, "TopResumedActivityChangeItem") == null) {
                                    LlLLL.Oo0("HCallbackProxy", "handleMessage: handleLaunchActivity: return false");
                                    this.f703o0o0.set(false);
                                    return false;
                                }
                                m624O().sendMessageAtFrontOfQueue(Message.obtain(message));
                                LlLLL.Oo0("HCallbackProxy", "handleMessage:return true: TopResumedActivityChangeItem");
                                this.f703o0o0.set(false);
                                return true;
                            }
                            if (L11I.m448O8oO888(message.obj, "WindowStateResizeItem") != null) {
                                LlLLL.Oo0("HCallbackProxy", "handleMessage:return true: WindowStateResizeItem");
                                this.f703o0o0.set(false);
                                return true;
                            }
                            LlLLL.m695O8("HCallbackProxy", "fan:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][activityInfo=2][004-1T]");
                        } else {
                            LlLLL.m695O8("HCallbackProxy", "fan:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][activityInfo=3][004-1T]");
                            if (m626Ooo(message.obj)) {
                                LlLLL.m695O8("HCallbackProxy", "fan:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][activityInfo=4][004-1T]");
                                m624O().sendMessageAtFrontOfQueue(Message.obtain(message));
                                LlLLL.Oo0("HCallbackProxy", "handleMessage:return true: handleLaunchActivity1");
                                this.f703o0o0.set(false);
                                return true;
                            }
                        }
                    }
                } else if (message.what == iILLL1.IL.f148oO.m128Ooo().intValue() && m626Ooo(message.obj)) {
                    m624O().sendMessageAtFrontOfQueue(Message.obtain(message));
                    LlLLL.Oo0("HCallbackProxy", "handleMessage:return true: handleLaunchActivity2");
                    this.f703o0o0.set(false);
                    return true;
                }
                if (message.what == iILLL1.IL.f146Ooo.m128Ooo().intValue()) {
                    zHandleMessage = m622O8oO888(message.obj);
                    if (zHandleMessage) {
                        str = "handleMessage:return true: handleCreateService";
                        LlLLL.Oo0("HCallbackProxy", str);
                    }
                } else {
                    if (this.f700O8oO888 == null) {
                        this.f703o0o0.set(false);
                        return false;
                    }
                    LlLLL.Oo0("HCallbackProxy", "mOtherCallback.handleMessage " + message);
                    zHandleMessage = this.f700O8oO888.handleMessage(message);
                    if (zHandleMessage) {
                        str = "handleMessage:return true: mOtherCallback.handleMessage";
                        LlLLL.Oo0("HCallbackProxy", str);
                    }
                }
                this.f703o0o0.set(false);
                return zHandleMessage;
            } catch (Throwable th) {
                this.f703o0o0.set(false);
                throw th;
            }
        } catch (RemoteException e8) {
            throw new RuntimeException(e8);
        }
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public int m62300oOOo() {
        this.f702Ooo = true;
        if (this.f701O8 == null) {
            return -1;
        }
        this.f701O8 = null;
        com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m624O()).f500O8oO888.m119Ooo(this.f701O8);
        m628oO();
        return 0;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public Handler m624O() {
        return iILLL1.f120O.m125O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0());
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final void m625O8() {
        try {
            Object objM131O8oO888 = com.carbit.carbox.CBCore.b0.ILil.f63o0o0.m131O8oO888(new Object[0]);
            boolean z6 = objM131O8oO888 instanceof Proxy;
            boolean z7 = z6 ? Proxy.getInvocationHandler(objM131O8oO888) instanceof IActivityClientProxy : false;
            LlLLL.m693O8oO888("HCallbackProxy", "checkActivityClient: start: isProxy=" + z6 + " ,isIActivityClientProxy=" + z7 + " ,activityClientController=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(objM131O8oO888));
            if (z6 && z7) {
                return;
            }
            IActivityClientProxy iActivityClientProxy = new IActivityClientProxy(objM131O8oO888);
            iActivityClientProxy.mo598O8oO888(true);
            iActivityClientProxy.mo351Ooo();
            com.carbit.carbox.CBCore.b0.ILil.IL1Iii.f65Ooo.m130Ooo(com.carbit.carbox.CBCore.b0.ILil.f62Ooo.m125O8oO888(com.carbit.carbox.CBCore.b0.ILil.f61O8.m131O8oO888(new Object[0])), iActivityClientProxy.m599O());
            LlLLL.m693O8oO888("HCallbackProxy", "checkActivityClient: end: iActivityClientProxy=" + iActivityClientProxy + " ,getProxyInvocation=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(iActivityClientProxy.m599O()) + " ,activityClientController=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(com.carbit.carbox.CBCore.b0.ILil.f63o0o0.m131O8oO888(new Object[0])));
        } catch (Throwable th) {
            LlLLL.m698Ooo("HCallbackProxy", "checkActivityClient: ", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:40:0x0132  */
    /* JADX WARN: Code duplicated, block: B:42:0x013c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0142  */
    /* JADX WARN: Code duplicated, block: B:46:0x0186  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0200  */
    /* JADX WARN: Code duplicated, block: B:67:0x020a A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x007e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0107, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0142, please report this as an issue */
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final boolean m626Ooo(Object obj) {
        Intent intentM125O8oO888;
        IBinder iBinderM125O8oO888;
        IBinder iBinderM118Ooo;
        com.carbit.carbox.CBCore.w.IL1Iii iL1IiiM652O8oO888;
        ActivityInfo activityInfo;
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL<ActivityInfo> lli1ll;
        String str;
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL<ActivityInfo> lli1ll2;
        Object objM448O8oO888 = com.carbit.carbox.CBCore.y.IL.m764() ? L11I.m448O8oO888(obj, "LaunchActivityItem") : obj;
        if (objM448O8oO888 == null) {
            LlLLL.m697Ooo("HCallbackProxy", "handleLaunchActivity: r is null, client=" + obj);
            return false;
        }
        if (com.carbit.carbox.CBCore.y.IL.m764()) {
            intentM125O8oO888 = com.carbit.carbox.CBCore.d0.IL.f232oO.m125O8oO888(objM448O8oO888);
            if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
                com.carbit.carbox.CBCore.d0.I1I iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(obj);
                iBinderM118Ooo = iL1Iii != null ? iL1Iii.f220O8.m118Ooo() : null;
                if (iBinderM118Ooo == null) {
                    iBinderM125O8oO888 = com.carbit.carbox.CBCore.d0.ILil.f227Ooo.m121O8oO888(objM448O8oO888, new Object[0]);
                }
                if (intentM125O8oO888 == null) {
                    return false;
                }
                iL1IiiM652O8oO888 = com.carbit.carbox.CBCore.w.IL1Iii.m652O8oO888(intentM125O8oO888);
                activityInfo = iL1IiiM652O8oO888.f827Ooo;
                LlLLL.m693O8oO888("HCallbackProxy", "handleLaunchActivity: token=" + iBinderM118Ooo + " ,intent= " + intentM125O8oO888 + " ,activityInfo=" + activityInfo);
                if (activityInfo != null) {
                    if (com.carbit.carbox.CBCore.a.IL1Iii.m45o0o0() == null) {
                        com.carbit.carboxcore.IL1Iii.Oo0().m431Ooo(activityInfo.packageName, activityInfo.processName, iL1IiiM652O8oO888.f825O8oO888);
                        Intent intentM552O8oO888 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m552O8oO888(activityInfo.packageName, iL1IiiM652O8oO888.f825O8oO888);
                        intentM125O8oO888.setExtrasClassLoader(getClass().getClassLoader());
                        com.carbit.carbox.CBCore.w.IL1Iii.m653O8oO888(intentM125O8oO888, intentM552O8oO888, iL1IiiM652O8oO888.f827Ooo, iL1IiiM652O8oO888.f828o0o0, iL1IiiM652O8oO888.f825O8oO888);
                        if (com.carbit.carbox.CBCore.y.IL.m764()) {
                            com.carbit.carbox.CBCore.d0.IL.f232oO.m130Ooo(objM448O8oO888, intentM125O8oO888);
                            lli1ll2 = com.carbit.carbox.CBCore.d0.IL.f231o0o0;
                        } else {
                            iILLL1.IL1Iii.f133o0o0.m130Ooo(objM448O8oO888, intentM125O8oO888);
                            lli1ll2 = iILLL1.IL1Iii.f131O8;
                        }
                        lli1ll2.m130Ooo(objM448O8oO888, activityInfo);
                        str = "handleLaunchActivity: BActivityThread.getAppConfig() == null, return true";
                    } else if (!com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m60Oo8ooOo()) {
                        LlLLL.m695O8("HCallbackProxy", "FAN:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][activityInfo=" + activityInfo.processName + "][004-1]");
                        com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m55O8oO888(activityInfo.packageName, activityInfo.processName);
                        ProxyActivity.f1292O8 = objM448O8oO888;
                        str = "handleLaunchActivity: !currentActivityThread().isInit(), return true";
                    } else {
                        if (!com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m61Oo()) {
                            LlLLL.m693O8oO888("HCallbackProxy", "handleLaunchActivity: !BActivityThread.isInitVDIP(), return false");
                            return false;
                        }
                        int iIntValue = com.carbit.carbox.CBCore.b0.Lil.f75Ooo.m121O8oO888(com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]), iBinderM118Ooo, Boolean.FALSE).intValue();
                        LlLLL.m695O8("HCallbackProxy", "fan:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][taskId=" + iIntValue + "][004-2]");
                        com.carbit.carboxcore.IL1Iii.Oo0().m412O8oO888(iIntValue, iBinderM118Ooo, iL1IiiM652O8oO888.f828o0o0);
                        Object objM121O8oO888 = iILLL1.f116o0o8.m124O8oO888() ? iILLL1.f116o0o8.m121O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), iBinderM118Ooo) : null;
                        LlLLL.m693O8oO888("HCallbackProxy", "handleLaunchActivity: getLaunchingActivity = " + objM121O8oO888);
                        if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
                            m625O8();
                        }
                        if (com.carbit.carbox.CBCore.y.IL.m752OO8() || objM121O8oO888 == null) {
                            if (com.carbit.carbox.CBCore.y.IL.m764()) {
                                com.carbit.carbox.CBCore.d0.IL.f232oO.m130Ooo(objM448O8oO888, iL1IiiM652O8oO888.f826O8);
                                lli1ll = com.carbit.carbox.CBCore.d0.IL.f231o0o0;
                            } else {
                                iILLL1.IL1Iii.f133o0o0.m130Ooo(objM448O8oO888, iL1IiiM652O8oO888.f826O8);
                                lli1ll = iILLL1.IL1Iii.f131O8;
                            }
                            lli1ll.m130Ooo(objM448O8oO888, activityInfo);
                        } else {
                            if (iL1IiiM652O8oO888.f826O8 == null) {
                                LlLLL.m697Ooo("HCallbackProxy", "handleLaunchActivity: stubRecord.mTarget is null");
                            }
                            iILLL1.IL1Iii.f133o0o0.m130Ooo(objM121O8oO888, iL1IiiM652O8oO888.f826O8);
                            iILLL1.IL1Iii.f131O8.m130Ooo(objM121O8oO888, activityInfo);
                            Object objM63oo0OOO8 = com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m63oo0OOO8();
                            if (objM63oo0OOO8 == null) {
                                LlLLL.m697Ooo("HCallbackProxy", "handleLaunchActivity: packageInfo is null");
                            }
                            iILLL1.IL1Iii.Oo0.m130Ooo(objM121O8oO888, objM63oo0OOO8);
                        }
                    }
                    LlLLL.m693O8oO888("HCallbackProxy", str);
                    return true;
                }
                if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
                    return true;
                }
                return false;
            }
            iBinderM125O8oO888 = com.carbit.carbox.CBCore.d0.IL1Iii.f224O8.m125O8oO888(obj);
        } else {
            intentM125O8oO888 = iILLL1.IL1Iii.f133o0o0.m125O8oO888(objM448O8oO888);
            iBinderM125O8oO888 = iILLL1.IL1Iii.f134oO.m125O8oO888(objM448O8oO888);
        }
        iBinderM118Ooo = iBinderM125O8oO888;
        if (intentM125O8oO888 == null) {
            return false;
        }
        iL1IiiM652O8oO888 = com.carbit.carbox.CBCore.w.IL1Iii.m652O8oO888(intentM125O8oO888);
        activityInfo = iL1IiiM652O8oO888.f827Ooo;
        LlLLL.m693O8oO888("HCallbackProxy", "handleLaunchActivity: token=" + iBinderM118Ooo + " ,intent= " + intentM125O8oO888 + " ,activityInfo=" + activityInfo);
        if (activityInfo != null) {
            if (com.carbit.carbox.CBCore.a.IL1Iii.m45o0o0() == null) {
                com.carbit.carboxcore.IL1Iii.Oo0().m431Ooo(activityInfo.packageName, activityInfo.processName, iL1IiiM652O8oO888.f825O8oO888);
                Intent intentM552O8oO889 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m552O8oO888(activityInfo.packageName, iL1IiiM652O8oO888.f825O8oO888);
                intentM125O8oO888.setExtrasClassLoader(getClass().getClassLoader());
                com.carbit.carbox.CBCore.w.IL1Iii.m653O8oO888(intentM125O8oO888, intentM552O8oO889, iL1IiiM652O8oO888.f827Ooo, iL1IiiM652O8oO888.f828o0o0, iL1IiiM652O8oO888.f825O8oO888);
                if (com.carbit.carbox.CBCore.y.IL.m764()) {
                    com.carbit.carbox.CBCore.d0.IL.f232oO.m130Ooo(objM448O8oO888, intentM125O8oO888);
                    lli1ll2 = com.carbit.carbox.CBCore.d0.IL.f231o0o0;
                } else {
                    iILLL1.IL1Iii.f133o0o0.m130Ooo(objM448O8oO888, intentM125O8oO888);
                    lli1ll2 = iILLL1.IL1Iii.f131O8;
                }
                lli1ll2.m130Ooo(objM448O8oO888, activityInfo);
                str = "handleLaunchActivity: BActivityThread.getAppConfig() == null, return true";
            } else if (!com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m60Oo8ooOo()) {
                LlLLL.m695O8("HCallbackProxy", "FAN:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][activityInfo=" + activityInfo.processName + "][004-1]");
                com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m55O8oO888(activityInfo.packageName, activityInfo.processName);
                ProxyActivity.f1292O8 = objM448O8oO888;
                str = "handleLaunchActivity: !currentActivityThread().isInit(), return true";
            } else {
                if (!com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m61Oo()) {
                    LlLLL.m693O8oO888("HCallbackProxy", "handleLaunchActivity: !BActivityThread.isInitVDIP(), return false");
                    return false;
                }
                int iIntValue2 = com.carbit.carbox.CBCore.b0.Lil.f75Ooo.m121O8oO888(com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]), iBinderM118Ooo, Boolean.FALSE).intValue();
                LlLLL.m695O8("HCallbackProxy", "fan:vs:[createVirtualDisplay:startActivityInNewTaskLocked:handleLaunchActivity][taskId=" + iIntValue2 + "][004-2]");
                com.carbit.carboxcore.IL1Iii.Oo0().m412O8oO888(iIntValue2, iBinderM118Ooo, iL1IiiM652O8oO888.f828o0o0);
                if (iILLL1.f116o0o8.m124O8oO888()) {
                }
                LlLLL.m693O8oO888("HCallbackProxy", "handleLaunchActivity: getLaunchingActivity = " + objM121O8oO888);
                if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
                    m625O8();
                }
                if (com.carbit.carbox.CBCore.y.IL.m752OO8()) {
                    if (com.carbit.carbox.CBCore.y.IL.m764()) {
                        com.carbit.carbox.CBCore.d0.IL.f232oO.m130Ooo(objM448O8oO888, iL1IiiM652O8oO888.f826O8);
                        lli1ll = com.carbit.carbox.CBCore.d0.IL.f231o0o0;
                    } else {
                        iILLL1.IL1Iii.f133o0o0.m130Ooo(objM448O8oO888, iL1IiiM652O8oO888.f826O8);
                        lli1ll = iILLL1.IL1Iii.f131O8;
                    }
                    lli1ll.m130Ooo(objM448O8oO888, activityInfo);
                } else {
                    if (com.carbit.carbox.CBCore.y.IL.m764()) {
                        com.carbit.carbox.CBCore.d0.IL.f232oO.m130Ooo(objM448O8oO888, iL1IiiM652O8oO888.f826O8);
                        lli1ll = com.carbit.carbox.CBCore.d0.IL.f231o0o0;
                    } else {
                        iILLL1.IL1Iii.f133o0o0.m130Ooo(objM448O8oO888, iL1IiiM652O8oO888.f826O8);
                        lli1ll = iILLL1.IL1Iii.f131O8;
                    }
                    lli1ll.m130Ooo(objM448O8oO888, activityInfo);
                }
            }
            LlLLL.m693O8oO888("HCallbackProxy", str);
            return true;
        }
        if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final int m627o0o0() {
        int iM807O8oO888 = com.carbit.carboxcore.IL1Iii.m801O8().m807O8oO888();
        if (iM807O8oO888 == 0) {
            LlLLL.m697Ooo("HCallbackProxy", "checkSysEnv: Process.killProcess: " + Process.myPid());
            Process.killProcess(Process.myPid());
        }
        return iM807O8oO888;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int m628oO() {
        return 0;
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final Handler.Callback m629o0O0O() {
        return com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m624O()).f500O8oO888.m118Ooo();
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public int m630() {
        this.f702Ooo = false;
        return 0;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        Handler.Callback callbackM629o0O0O = m629o0O0O();
        return (callbackM629o0O0O == null || callbackM629o0O0O == this) ? false : true;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: 〇Ooo */
    public void mo351Ooo() {
        Handler.Callback callbackM629o0O0O = m629o0O0O();
        this.f700O8oO888 = callbackM629o0O0O;
        if (callbackM629o0O0O != null && (callbackM629o0O0O == this || callbackM629o0O0O.getClass().getName().equals(getClass().getName()))) {
            this.f700O8oO888 = null;
        }
        this.f701O8 = com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m624O()).f500O8oO888.m118Ooo();
        com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m624O()).f500O8oO888.m119Ooo(this);
    }
}
