package e6;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final h f47421a;

        /* JADX INFO: renamed from: e6.b$a$a, reason: collision with other inner class name */
        class C0208a implements Comparator {
            C0208a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(d dVar, d dVar2) {
                if ("Fallback-Cronet-Provider".equals(dVar.e())) {
                    return 1;
                }
                if ("Fallback-Cronet-Provider".equals(dVar2.e())) {
                    return -1;
                }
                return -a.c(dVar.f(), dVar2.f());
            }
        }

        public a(Context context) {
            this(d(context));
        }

        static int c(String str, String str2) {
            if (str == null || str2 == null) {
                throw new IllegalArgumentException("The input values cannot be null");
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            for (int i7 = 0; i7 < strArrSplit.length && i7 < strArrSplit2.length; i7++) {
                try {
                    int i8 = Integer.parseInt(strArrSplit[i7]);
                    int i9 = Integer.parseInt(strArrSplit2[i7]);
                    if (i8 != i9) {
                        return Integer.signum(i8 - i9);
                    }
                } catch (NumberFormatException e7) {
                    throw new IllegalArgumentException("Unable to convert version segments into integers: " + strArrSplit[i7] + " & " + strArrSplit2[i7], e7);
                }
            }
            return Integer.signum(strArrSplit.length - strArrSplit2.length);
        }

        private static h d(Context context) {
            d dVar = (d) j(context, new ArrayList(d.d(context))).get(0);
            if (Log.isLoggable("CronetEngine.Builder", 3)) {
                Log.d("CronetEngine.Builder", String.format("Using '%s' provider for creating CronetEngine.Builder.", dVar));
            }
            return dVar.c().f47421a;
        }

        static List j(Context context, List list) {
            if (list.isEmpty()) {
                throw new RuntimeException("Unable to find any Cronet provider. Have you included all necessary jars?");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((d) it.next()).g()) {
                    it.remove();
                }
            }
            if (list.isEmpty()) {
                throw new RuntimeException("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
            }
            Collections.sort(list, new C0208a());
            return list;
        }

        public a a(String str, Set set, boolean z6, Date date) {
            this.f47421a.a(str, set, z6, date);
            return this;
        }

        public a b(String str, int i7, int i8) {
            this.f47421a.b(str, i7, i8);
            return this;
        }

        public a e(boolean z6) {
            this.f47421a.d(z6);
            return this;
        }

        public a f(int i7, long j7) {
            this.f47421a.e(i7, j7);
            return this;
        }

        public a g(boolean z6) {
            this.f47421a.f(z6);
            return this;
        }

        public a h(boolean z6) {
            this.f47421a.g(z6);
            return this;
        }

        public a i(boolean z6) {
            this.f47421a.h(z6);
            return this;
        }

        public a k(String str) {
            this.f47421a.j(str);
            return this;
        }

        public a l(int i7) {
            this.f47421a.k(i7);
            return this;
        }

        public a(h hVar) {
            if (hVar instanceof f) {
                this.f47421a = hVar;
            } else {
                this.f47421a = new f(hVar);
            }
        }
    }

    public abstract void a(m.a aVar);

    public abstract void b(k kVar);

    public abstract void c(l lVar);

    public abstract int d();

    public abstract byte[] e();

    public abstract q.a f(String str, q.b bVar, Executor executor);
}
