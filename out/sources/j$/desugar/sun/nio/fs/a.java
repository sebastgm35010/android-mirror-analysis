package j$.desugar.sun.nio.fs;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet f47999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f48000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f48001c;

    static a b(HashSet hashSet, String[] strArr) {
        a aVar = new a();
        aVar.f47999a = new HashSet();
        aVar.f48000b = new HashMap();
        for (String str : strArr) {
            if (str.equals("*")) {
                aVar.f48001c = true;
            } else {
                if (!hashSet.contains(str)) {
                    throw new IllegalArgumentException("'" + str + "' not recognized");
                }
                aVar.f47999a.add(str);
            }
        }
        return aVar;
    }

    final void a(String str, Object obj) {
        this.f48000b.put(str, obj);
    }

    final boolean c(String str) {
        return this.f48001c || this.f47999a.contains(str);
    }

    final Map d() {
        return Collections.unmodifiableMap(this.f48000b);
    }
}
