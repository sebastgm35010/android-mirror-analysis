package top.canyie.pine.xposed;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import top.canyie.cloudpine.Pine;
import top.canyie.cloudpine.callback.MethodHook;
import top.canyie.pine.xposed.a.b;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f60289a = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ClassLoader f60290b = ClassLoader.getSystemClassLoader();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f60291c = b.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f60292d = 90;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f60293e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static c f60294f = c.f60301a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile transient Object[] f60295a = Pine.EMPTY_OBJECT_ARRAY;

        private int c(Object obj) {
            for (int i7 = 0; i7 < this.f60295a.length; i7++) {
                if (obj.equals(this.f60295a[i7])) {
                    return i7;
                }
            }
            return -1;
        }

        public synchronized boolean a(Object obj) {
            if (c(obj) >= 0) {
                return false;
            }
            Object[] objArr = new Object[this.f60295a.length + 1];
            System.arraycopy(this.f60295a, 0, objArr, 0, this.f60295a.length);
            objArr[this.f60295a.length] = obj;
            Arrays.sort(objArr);
            this.f60295a = objArr;
            return true;
        }

        public Object[] b() {
            return this.f60295a;
        }
    }

    /* JADX INFO: renamed from: top.canyie.pine.xposed.b$b, reason: collision with other inner class name */
    static final class C0363b extends MethodHook {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f60296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ThreadLocal f60297b = new ThreadLocal();

        /* JADX INFO: renamed from: top.canyie.pine.xposed.b$b$a */
        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object[] f60298a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            top.canyie.pine.xposed.a.C0362a f60299b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f60300c;

            a() {
            }
        }

        C0363b(a aVar) {
            this.f60296a = aVar;
        }

        @Override // top.canyie.cloudpine.callback.MethodHook
        public void afterCall(Pine.CallFrame callFrame) {
            Object[] objArr;
            a aVar = (a) this.f60297b.get();
            if (aVar == null || (objArr = aVar.f60298a) == null) {
                return;
            }
            top.canyie.pine.xposed.a.C0362a c0362a = aVar.f60299b;
            int i7 = aVar.f60300c;
            c0362a.f60282c = callFrame.thisObject;
            c0362a.f60283d = callFrame.args;
            if (callFrame.hasThrowable()) {
                c0362a.e(callFrame.getThrowable());
            } else {
                c0362a.d(callFrame.getResult());
            }
            do {
                Object objA = c0362a.a();
                Throwable thB = c0362a.b();
                try {
                    ((top.canyie.pine.xposed.a) objArr[i7]).afterHookedMethod(c0362a);
                } catch (Throwable th) {
                    b.b(th);
                    if (thB == null) {
                        c0362a.d(objA);
                    } else {
                        c0362a.e(thB);
                    }
                }
                i7--;
            } while (i7 >= 0);
            callFrame.thisObject = c0362a.f60282c;
            callFrame.args = c0362a.f60283d;
            if (c0362a.c()) {
                callFrame.setThrowable(c0362a.b());
            } else {
                callFrame.setResult(c0362a.a());
            }
            aVar.f60298a = null;
            aVar.f60299b = null;
            aVar.f60300c = 0;
        }

        @Override // top.canyie.cloudpine.callback.MethodHook
        public void beforeCall(Pine.CallFrame callFrame) {
            Object[] objArrB = this.f60296a.b();
            int length = objArrB.length;
            if (length == 0) {
                return;
            }
            a aVar = (a) this.f60297b.get();
            if (aVar == null) {
                aVar = new a();
                this.f60297b.set(aVar);
            }
            top.canyie.pine.xposed.a.C0362a c0362a = new top.canyie.pine.xposed.a.C0362a();
            c0362a.f60281b = callFrame.method;
            c0362a.f60282c = callFrame.thisObject;
            c0362a.f60283d = callFrame.args;
            int i7 = 0;
            do {
                try {
                    ((top.canyie.pine.xposed.a) objArrB[i7]).beforeHookedMethod(c0362a);
                    if (c0362a.f60286g) {
                        i7++;
                        break;
                    }
                    i7++;
                } catch (Throwable th) {
                    b.b(th);
                    c0362a.d(null);
                    c0362a.f60286g = false;
                }
            } while (i7 < length);
            callFrame.thisObject = c0362a.f60282c;
            callFrame.args = c0362a.f60283d;
            if (c0362a.f60286g) {
                if (c0362a.c()) {
                    callFrame.setThrowable(c0362a.b());
                } else {
                    callFrame.setResult(c0362a.a());
                }
            }
            aVar.f60298a = objArrB;
            aVar.f60299b = c0362a;
            aVar.f60300c = i7 - 1;
        }
    }

    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f60301a = new a();

        class a implements c {
            a() {
            }

            @Override // top.canyie.pine.xposed.b.c
            public void a(Member member, a aVar) {
                Pine.hook(member, new C0363b(aVar));
            }
        }

        void a(Member member, a aVar);
    }

    public static top.canyie.pine.xposed.a.b a(Member member, top.canyie.pine.xposed.a aVar) {
        a aVar2;
        boolean z6;
        if (!(member instanceof Method) && !(member instanceof Constructor)) {
            throw new IllegalArgumentException("Only methods and constructors can be hooked: " + member.toString());
        }
        if (Modifier.isAbstract(member.getModifiers())) {
            throw new IllegalArgumentException("Cannot hook abstract methods: " + member.toString());
        }
        Map map = f60293e;
        synchronized (map) {
            try {
                aVar2 = (a) map.get(member);
                if (aVar2 == null) {
                    aVar2 = new a();
                    map.put(member, aVar2);
                    z6 = true;
                } else {
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar2.a(aVar);
        if (z6) {
            f60294f.a(member, aVar2);
        }
        Objects.requireNonNull(aVar);
        return aVar.new b(member);
    }

    public static synchronized void b(Throwable th) {
        Log.e(f60291c, Log.getStackTraceString(th));
    }
}
