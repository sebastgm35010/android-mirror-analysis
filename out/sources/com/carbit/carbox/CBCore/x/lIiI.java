package com.carbit.carbox.CBCore.x;

import android.app.Application;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.carbit.carboxcore.fake.service.IInputMethodManagerProxy;
import i.b;
import java.lang.reflect.Method;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lIiI {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Method f869O8oO888;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$I1I */
    public class I1I extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$IL1Iii */
    public class IL1Iii extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookInputMethodManagerUtil", "android SearchView$SearchAutoComplete.onWindowFocusChanged: hasWindowFocus=" + c0362a.f60283d[0]);
            c0362a.d(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$ILL */
    public class ILL extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$ILil */
    public class ILil extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookInputMethodManagerUtil", "androidx SearchView$SearchAutoComplete.onWindowFocusChanged: hasWindowFocus=" + c0362a.f60283d[0]);
            c0362a.d(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$I丨L, reason: invalid class name */
    public class IL extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.f60283d[0] = 0;
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$I丨iL, reason: invalid class name */
    public class IiL extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$Ll丨1, reason: invalid class name */
    public class Ll1 extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            com.carbit.carbox.CBCore.u0.lLi1LL iL1Iii = com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(c0362a.f60282c);
            LlLLL.m693O8oO888("HookInputMethodManagerUtil", "ViewRootImpl.handleWindowFocusChanged: mWindowFocusChanged=" + iL1Iii.f795O8O00oo.m118Ooo().booleanValue() + " ,mUpcomingWindowFocus=" + iL1Iii.f803oO00O.m118Ooo().booleanValue() + " ,mAdded=" + iL1Iii.o8o0.m118Ooo().booleanValue());
            if (IInputMethodManagerProxy.m1311O8O00oo()) {
                IInputMethodManagerProxy.m1310O8(false);
            } else {
                LlLLL.m693O8oO888("HookInputMethodManagerUtil", "ViewRootImpl.handleWindowFocusChanged: mWindowFocusChanged.set(true)");
                iL1Iii.f795O8O00oo.m119Ooo(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ ClassLoader f870O8oO888;

        public iILLL1(ClassLoader classLoader) {
            this.f870O8oO888 = classLoader;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0052  */
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            boolean z6;
            TextView textView = (TextView) c0362a.f60282c;
            if (IInputMethodManagerProxy.m130980()) {
                View viewOo = IInputMethodManagerProxy.Oo();
                if (viewOo == null) {
                    InputConnection inputConnectionM1305o0o8 = IInputMethodManagerProxy.m1305o0o8();
                    Class<?> cls = Class.forName("com.android.internal.widget.EditableInputConnection", false, this.f870O8oO888);
                    if (inputConnectionM1305o0o8 == null || !inputConnectionM1305o0o8.toString().startsWith(cls.getName())) {
                        z6 = false;
                    } else {
                        LlLLL.m693O8oO888("HookInputMethodManagerUtil", "onSelectionChanged: assumeEquals: inputConnection.getClass()=" + inputConnectionM1305o0o8.getClass() + ", inputConnection=" + inputConnectionM1305o0o8);
                        z6 = true;
                    }
                } else {
                    z6 = false;
                }
                if (textView == viewOo || z6) {
                    if (IInputMethodManagerProxy.m1314oO00O()) {
                        IInputMethodManagerProxy.o8o0();
                        return;
                    }
                    int iIntValue = ((Integer) c0362a.f60283d[0]).intValue();
                    int iIntValue2 = ((Integer) c0362a.f60283d[1]).intValue();
                    LlLLL.m693O8oO888("HookInputMethodManagerUtil", "onSelectionChanged: text=" + ((Object) textView.getText()) + ", selStart=" + c0362a.f60283d[0] + ", selEnd=" + c0362a.f60283d[1]);
                    com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m512O8(textView.getText().toString(), iIntValue, iIntValue2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookInputMethodManagerUtil", "ViewRootImpl.setView: afterHookedMethod");
            LlLLL.m695O8("HookInputMethodManagerUtil", "FAN:VS:[test:setDisplayInfo][windowFocusChanged=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(c0362a.f60282c).o8o0.m118Ooo() + "][005-003]");
            if (c.h(c0362a.f60282c.getClass(), "mFirstInputStage").get(c0362a.f60282c) == null) {
                LlLLL.m699o0o0("HookInputMethodManagerUtil", "ViewRootImpl.setView: mFirstInputStage == null, return!");
                LlLLL.m695O8("HookInputMethodManagerUtil", "FAN:VS:[test:setDisplayInfo][windowFocusChanged=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(c0362a.f60282c).f799o08o + "][005e]");
                return;
            }
            LlLLL.m695O8("HookInputMethodManagerUtil", "FAN:VS:[test:setDisplayInfo][windowFocusChanged=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(c0362a.f60282c).f799o08o + "][005]");
            LlLLL.m695O8("HookInputMethodManagerUtil", "FAN:VS:[test:setDisplayInfo][windowFocusChanged=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(c0362a.f60282c).f801o8OOoO0 + "][005-001]");
            if (Build.VERSION.SDK_INT <= 32) {
                com.carbit.carbox.CBCore.a0.ILil.I1I<Void> i1i = com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(c0362a.f60282c).f799o08o;
                Boolean bool = Boolean.TRUE;
                i1i.m114O8oO888(bool, bool);
            } else {
                com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(c0362a.f60282c).f801o8OOoO0.m114O8oO888(Boolean.TRUE);
            }
            LlLLL.m693O8oO888("HookInputMethodManagerUtil", "ViewRootImpl.windowFocusChanged: true ");
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookInputMethodManagerUtil", "ViewRootImpl.setView: view=" + c0362a.f60283d[0]);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lIi丨I$丨il, reason: invalid class name and case insensitive filesystem */
    public class C0445il extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m723O8oO888(Application application) throws Throwable {
        int iA;
        LlLLL.m697Ooo("HookInputMethodManagerUtil", "hookStart:");
        ClassLoader classLoader = application.getClassLoader();
        try {
            if (com.carbit.carbox.CBCore.y.IL.m751O8oO888()) {
                c.e("android.view.inputmethod.Flags", classLoader, "refactorInsetsController", new I1I());
            }
            if (com.carbit.carbox.CBCore.y.IL.m75700oOOo()) {
                c.e("android.view.inputmethod.InputMethodManager", classLoader, "forContextInternal", Integer.TYPE, "android.os.Looper", new IL());
            }
            lLi1LL lli1ll = new lLi1LL();
            Method method = f869O8oO888;
            if (method == null) {
                Method method2 = null;
                int i7 = 0;
                for (Method method3 : Class.forName("android.view.ViewRootImpl", false, classLoader).getDeclaredMethods()) {
                    if ("setView".equals(method3.getName()) && (iA = b.a(method3)) > i7) {
                        i7 = iA;
                        method2 = method3;
                    }
                }
                method = method2;
            }
            if (method != null) {
                method.setAccessible(true);
                LlLLL.m693O8oO888("HookInputMethodManagerUtil", "ViewRootImpl.setView: bestMethod=" + method);
                top.canyie.pine.xposed.b.a(method, lli1ll);
            }
            Class cls = Integer.TYPE;
            c.d(TextView.class, "onSelectionChanged", cls, cls, new iILLL1(classLoader));
            Class cls2 = Boolean.TYPE;
            c.e("android.widget.Editor$HandleView", classLoader, "updatePosition", cls, cls, cls2, cls2, new IiL());
            c.e("android.widget.Editor", classLoader, "startInsertionActionMode", new L11I());
            if (Build.VERSION.SDK_INT <= 27) {
                c.e("android.widget.Editor", classLoader, "startSelectionActionModeInternal", new C0445il());
            } else {
                c.e("android.widget.Editor", classLoader, "startActionModeInternal", cls, new ILL());
            }
            if (com.carbit.carbox.CBCore.y.IL.m764()) {
                c.e("android.view.ViewRootImpl", classLoader, "handleWindowFocusChanged", new Ll1());
            }
            c.e("android.widget.SearchView$SearchAutoComplete", classLoader, "onWindowFocusChanged", cls2, new IL1Iii());
            try {
                c.e("androidx.appcompat.widget.SearchView$SearchAutoComplete", classLoader, "onWindowFocusChanged", cls2, new ILil());
            } catch (Exception e7) {
                LlLLL.m693O8oO888("HookInputMethodManagerUtil", "androidx SearchView$SearchAutoComplete.onWindowFocusChanged: " + e7.getMessage());
            }
        } catch (Throwable th) {
            LlLLL.m697Ooo("HookInputMethodManagerUtil", th.toString());
        }
    }
}
