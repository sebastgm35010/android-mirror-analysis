package com.google.android.libraries.navigation.internal.yh;

import android.os.Build;
import com.google.android.libraries.navigation.internal.ye.t;
import com.google.android.libraries.navigation.internal.yg.ag;
import com.google.android.libraries.navigation.internal.yg.ah;
import dalvik.system.VMStack;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f40386a = a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f40387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ag f40388c;

    final class a {
        a() {
        }

        static boolean a() {
            return d.t();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z6 = true;
        if (str != null && !"robolectric".equals(str)) {
            z6 = false;
        }
        f40387b = z6;
        f40388c = new ag() { // from class: com.google.android.libraries.navigation.internal.yh.d.1
            @Override // com.google.android.libraries.navigation.internal.yg.ag
            public t a(Class<?> cls, int i7) {
                return t.f40299a;
            }

            @Override // com.google.android.libraries.navigation.internal.yg.ag
            public String b(Class<? extends com.google.android.libraries.navigation.internal.ye.a<?>> cls) {
                StackTraceElement stackTraceElementA;
                if (d.f40386a) {
                    try {
                        if (cls.equals(d.p())) {
                            return VMStack.getStackClass2().getName();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!d.f40387b || (stackTraceElementA = com.google.android.libraries.navigation.internal.ym.a.a(cls, 1)) == null) {
                    return null;
                }
                return stackTraceElementA.getClassName();
            }
        };
    }

    static Class<?> p() {
        return VMStack.getStackClass2();
    }

    static String q() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean t() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", new Class[0]);
            return a.class.getName().equals(q());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected com.google.android.libraries.navigation.internal.yg.j e(String str) {
        char cCharAt;
        AtomicReference atomicReference = i.f40396d;
        if (atomicReference.get() != null) {
            return ((c) atomicReference.get()).a(str);
        }
        int length = str.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
            cCharAt = str.charAt(length);
            if (cCharAt == '$') {
                str = str.replace('$', '.');
                break;
            }
        } while (cCharAt != '.');
        i iVar = new i(str);
        g.f40390a.offer(iVar);
        if (i.f40396d.get() != null) {
            while (true) {
                i iVar2 = (i) g.f40390a.poll();
                if (iVar2 == null) {
                    break;
                }
                iVar2.f40399e = ((c) i.f40396d.get()).a(iVar2.a());
            }
            i.e();
        }
        return iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected ag h() {
        return f40388c;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected com.google.android.libraries.navigation.internal.yj.a j() {
        return j.f40400a;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected String m() {
        return "platform: Android";
    }
}
