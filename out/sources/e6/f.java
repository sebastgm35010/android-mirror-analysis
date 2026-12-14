package e6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
final class f extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f47424d = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 3)));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f47425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f47426b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f47427c;

    f(h hVar) {
        this.f47427c = hVar;
    }

    private static JSONObject l(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e7) {
            throw new IllegalArgumentException("Experimental options parsing failed", e7);
        }
    }

    @Override // e6.h
    public h a(String str, Set set, boolean z6, Date date) {
        this.f47427c.a(str, set, z6, date);
        return this;
    }

    @Override // e6.h
    public h b(String str, int i7, int i8) {
        this.f47427c.b(str, i7, i8);
        return this;
    }

    @Override // e6.h
    public e c() {
        if (this.f47425a == null && this.f47426b.isEmpty()) {
            return this.f47427c.c();
        }
        if (this.f47425a == null) {
            this.f47425a = new JSONObject();
        }
        Iterator it = this.f47426b.iterator();
        if (it.hasNext()) {
            com.google.android.libraries.navigation.internal.zi.q.a(it.next());
            throw null;
        }
        this.f47427c.i(this.f47425a.toString());
        return this.f47427c.c();
    }

    @Override // e6.h
    public h d(boolean z6) {
        this.f47427c.d(z6);
        return this;
    }

    @Override // e6.h
    public h e(int i7, long j7) {
        this.f47427c.e(i7, j7);
        return this;
    }

    @Override // e6.h
    public h f(boolean z6) {
        this.f47427c.f(z6);
        return this;
    }

    @Override // e6.h
    public h g(boolean z6) {
        this.f47427c.g(z6);
        return this;
    }

    @Override // e6.h
    public h h(boolean z6) {
        this.f47427c.h(z6);
        return this;
    }

    @Override // e6.h
    public h i(String str) {
        if (str == null || str.isEmpty()) {
            this.f47425a = null;
        } else {
            this.f47425a = l(str);
        }
        return this;
    }

    @Override // e6.h
    public h j(String str) {
        this.f47427c.j(str);
        return this;
    }

    @Override // e6.h
    public h k(int i7) {
        this.f47427c.k(i7);
        return this;
    }
}
