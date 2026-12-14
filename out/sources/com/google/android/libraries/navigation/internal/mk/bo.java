package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.SimpleArrayMap;
import androidx.tracing.Trace;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class bo implements co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class[] f28788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f28789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class[] f28790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f28791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f28792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Method f28793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final SimpleArrayMap f28794g = new SimpleArrayMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f28795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mq.a f28796i;

    static {
        try {
            Method declaredMethod = ViewGroup.class.getDeclaredMethod("generateDefaultLayoutParams", new Class[0]);
            f28791d = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = ViewGroup.class.getDeclaredMethod("generateLayoutParams", ViewGroup.LayoutParams.class);
            f28792e = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = ViewGroup.class.getDeclaredMethod("checkLayoutParams", ViewGroup.LayoutParams.class);
            f28793f = declaredMethod3;
            declaredMethod3.setAccessible(true);
            Class cls = Integer.TYPE;
            f28788a = new Class[]{Context.class, AttributeSet.class, cls, cls};
            f28789b = new Class[]{Context.class, AttributeSet.class};
            f28790c = new Class[]{Context.class};
        } catch (NoSuchMethodException e7) {
            throw new com.google.android.libraries.navigation.internal.ya.cb(e7);
        }
    }

    public bo(Context context, com.google.android.libraries.navigation.internal.mq.a aVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(context);
        this.f28795h = context;
        this.f28796i = aVar;
    }

    private static Object e(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e7) {
            throw new com.google.android.libraries.navigation.internal.ya.cb(e7);
        } catch (InvocationTargetException e8) {
            throw new com.google.android.libraries.navigation.internal.ya.cb(e8);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.co
    public final Context a(Integer num, ViewGroup viewGroup) {
        Context context = (viewGroup == null || viewGroup.getContext() == null) ? this.f28795h : viewGroup.getContext();
        return num != null ? new ContextThemeWrapper(context, 0) : context;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.co
    public final View b(int i7, Integer num, ViewGroup viewGroup, boolean z6) {
        View viewInflate = LayoutInflater.from(a(num, viewGroup)).inflate(i7, viewGroup, z6);
        return (viewGroup == null || !z6) ? viewInflate : viewGroup.getChildAt(viewGroup.getChildCount() - 1);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.co
    public final void c(ViewGroup viewGroup, View view, boolean z6) {
        if (viewGroup == null) {
            return;
        }
        if (z6) {
            viewGroup.addView(view);
        }
        if (view.getParent() != viewGroup && (view.getParent() instanceof ViewGroup)) {
            viewGroup = (ViewGroup) view.getParent();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = layoutParams == null ? (ViewGroup.LayoutParams) e(f28791d, viewGroup, new Object[0]) : layoutParams;
        if (!((Boolean) e(f28793f, viewGroup, layoutParams2)).booleanValue()) {
            layoutParams2 = (ViewGroup.LayoutParams) e(f28792e, viewGroup, layoutParams2);
        }
        if (layoutParams != layoutParams2) {
            view.setLayoutParams(layoutParams2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x0037, B:17:0x003b, B:20:0x0047, B:22:0x004f, B:23:0x0073, B:25:0x0077, B:26:0x007f, B:28:0x0087, B:29:0x0098, B:31:0x009c, B:32:0x00a4, B:34:0x00ac, B:39:0x00c5, B:40:0x00d6), top: B:49:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0077 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x0037, B:17:0x003b, B:20:0x0047, B:22:0x004f, B:23:0x0073, B:25:0x0077, B:26:0x007f, B:28:0x0087, B:29:0x0098, B:31:0x009c, B:32:0x00a4, B:34:0x00ac, B:39:0x00c5, B:40:0x00d6), top: B:49:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0087 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x0037, B:17:0x003b, B:20:0x0047, B:22:0x004f, B:23:0x0073, B:25:0x0077, B:26:0x007f, B:28:0x0087, B:29:0x0098, B:31:0x009c, B:32:0x00a4, B:34:0x00ac, B:39:0x00c5, B:40:0x00d6), top: B:49:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0098 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x0037, B:17:0x003b, B:20:0x0047, B:22:0x004f, B:23:0x0073, B:25:0x0077, B:26:0x007f, B:28:0x0087, B:29:0x0098, B:31:0x009c, B:32:0x00a4, B:34:0x00ac, B:39:0x00c5, B:40:0x00d6), top: B:49:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x0037, B:17:0x003b, B:20:0x0047, B:22:0x004f, B:23:0x0073, B:25:0x0077, B:26:0x007f, B:28:0x0087, B:29:0x0098, B:31:0x009c, B:32:0x00a4, B:34:0x00ac, B:39:0x00c5, B:40:0x00d6), top: B:49:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x0037, B:17:0x003b, B:20:0x0047, B:22:0x004f, B:23:0x0073, B:25:0x0077, B:26:0x007f, B:28:0x0087, B:29:0x0098, B:31:0x009c, B:32:0x00a4, B:34:0x00ac, B:39:0x00c5, B:40:0x00d6), top: B:49:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x0037, B:17:0x003b, B:20:0x0047, B:22:0x004f, B:23:0x0073, B:25:0x0077, B:26:0x007f, B:28:0x0087, B:29:0x0098, B:31:0x009c, B:32:0x00a4, B:34:0x00ac, B:39:0x00c5, B:40:0x00d6), top: B:49:0x0037 }] */
    @Override // com.google.android.libraries.navigation.internal.mk.co
    public final View d(Class cls, int i7, Integer num, ViewGroup viewGroup, boolean z6) {
        bn bnVar;
        View viewB;
        Context contextA = a(num, viewGroup);
        com.google.android.libraries.navigation.internal.ya.ar.q(contextA);
        Class cls2 = (Class) this.f28796i.f28996a.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        SimpleArrayMap simpleArrayMap = f28794g;
        synchronized (simpleArrayMap) {
            try {
                bnVar = (bn) simpleArrayMap.get(cls);
                if (bnVar == null) {
                    bnVar = new bn(cls);
                    simpleArrayMap.put(cls, bnVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        cd cdVarA = ce.a("DefaultViewFactory.newInstance ", bnVar.f28787d);
        if (i7 != 0) {
            try {
                if (bnVar.f28784a == null) {
                    bnVar.f28784a = bnVar.a(f28788a);
                }
                if (bnVar.f28784a.g()) {
                    viewB = bn.b((Constructor) bnVar.f28784a.c(), contextA, null, 0, Integer.valueOf(i7));
                } else {
                    if (bnVar.f28785b == null) {
                        bnVar.f28785b = bnVar.a(f28789b);
                    }
                    if (bnVar.f28785b.g()) {
                        viewB = bn.b((Constructor) bnVar.f28785b.c(), contextA, null);
                    } else {
                        if (bnVar.f28786c == null) {
                            bnVar.f28786c = bnVar.a(f28790c);
                        }
                        if (bnVar.f28786c.g()) {
                            throw new com.google.android.libraries.navigation.internal.ya.cb("Could not create instance of ".concat(String.valueOf(bnVar.f28787d)));
                        }
                        viewB = bn.b((Constructor) bnVar.f28786c.c(), contextA);
                    }
                }
            } catch (Throwable th2) {
                if (cdVarA != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } else {
            if (bnVar.f28785b == null) {
                bnVar.f28785b = bnVar.a(f28789b);
            }
            if (bnVar.f28785b.g()) {
                viewB = bn.b((Constructor) bnVar.f28785b.c(), contextA, null);
            } else {
                if (bnVar.f28786c == null) {
                    bnVar.f28786c = bnVar.a(f28790c);
                }
                if (bnVar.f28786c.g()) {
                    throw new com.google.android.libraries.navigation.internal.ya.cb("Could not create instance of ".concat(String.valueOf(bnVar.f28787d)));
                }
                viewB = bn.b((Constructor) bnVar.f28786c.c(), contextA);
            }
        }
        if (cdVarA != null) {
            Trace.endSection();
        }
        c(viewGroup, viewB, z6);
        return viewB;
    }
}
