package com.google.android.libraries.navigation.internal.yi;

import com.google.android.libraries.navigation.internal.yg.ag;
import com.google.android.libraries.navigation.internal.yg.ah;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes4.dex */
public class f extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f40426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yj.a f40427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f40428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ag f40429d;

    public f() {
        d dVar = (d) p(d.class, "flogger.backend_factory");
        this.f40426a = dVar == null ? g.f40430a : dVar;
        com.google.android.libraries.navigation.internal.yj.a aVar = (com.google.android.libraries.navigation.internal.yj.a) p(com.google.android.libraries.navigation.internal.yj.a.class, "flogger.logging_context");
        this.f40427b = aVar == null ? com.google.android.libraries.navigation.internal.yj.c.f40433a : aVar;
        e eVar = (e) p(e.class, "flogger.clock");
        this.f40428c = eVar == null ? k.f40432a : eVar;
        this.f40429d = j.f40431a;
    }

    private static Object p(Class cls, String str) {
        String property;
        Object objCast;
        try {
            property = System.getProperty(str, null);
        } catch (SecurityException e7) {
            com.google.android.libraries.navigation.internal.ym.f.a("cannot read property name %s: %s", str, e7);
            property = null;
        }
        if (property == null) {
            objCast = null;
        } else {
            int iIndexOf = property.indexOf(35);
            String strSubstring = iIndexOf == -1 ? property : property.substring(0, iIndexOf);
            String strSubstring2 = iIndexOf == -1 ? "getInstance" : property.substring(iIndexOf + 1);
            String str2 = strSubstring + "#" + strSubstring2 + "()";
            try {
                Class<?> cls2 = Class.forName(strSubstring);
                try {
                    objCast = cls.cast(cls2.getMethod(strSubstring2, new Class[0]).invoke(null, new Object[0]));
                } catch (NoSuchMethodException e8) {
                    if (iIndexOf == -1 || !strSubstring2.equals("getInstance")) {
                        com.google.android.libraries.navigation.internal.ym.f.a("method '%s' does not exist: %s\n", property, e8);
                        objCast = null;
                    } else {
                        com.google.android.libraries.navigation.internal.b.b.g(strSubstring, "new ", "()");
                        objCast = cls.cast(cls2.getConstructor(new Class[0]).newInstance(new Object[0]));
                    }
                }
            } catch (ClassCastException e9) {
                com.google.android.libraries.navigation.internal.ym.f.a("cannot cast result of calling '%s' to '%s': %s\n", str2, cls.getName(), e9);
            } catch (ClassNotFoundException unused) {
            } catch (Exception e10) {
                com.google.android.libraries.navigation.internal.ym.f.a("cannot call expected no-argument constructor or static method '%s': %s\n", str2, e10);
            }
        }
        if (objCast != null) {
            return objCast;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ServiceLoader.load(cls).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return arrayList.get(0);
        }
        System.err.printf("Multiple implementations of service %s found on the classpath: %s%nEnsure only the service implementation you want to use is included on the classpath or else specify the service class at startup with the '%s' system property. The default implementation will be used instead.%n", cls.getName(), arrayList, str);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected final long c() {
        return this.f40428c.a();
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected final com.google.android.libraries.navigation.internal.yg.j e(String str) {
        return this.f40426a.a(str);
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected final ag h() {
        return this.f40429d;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected final com.google.android.libraries.navigation.internal.yj.a j() {
        return this.f40427b;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ah
    protected final String m() {
        return "Platform: " + getClass().getName() + "\nBackendFactory: " + this.f40426a.toString() + "\nClock: " + this.f40428c.toString() + "\nContextDataProvider: " + String.valueOf(this.f40427b) + "\nLogCallerFinder: Default stack-based caller finder\n";
    }
}
