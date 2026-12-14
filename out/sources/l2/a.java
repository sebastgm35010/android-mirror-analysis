package l2;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final a f53248k = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53250b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC0257a f53254f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f53257i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f53249a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f53251c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f53252d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f53253e = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicBoolean f53255g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicInteger f53256h = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f53258j = false;

    /* JADX INFO: renamed from: l2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0257a {
        void onAppStateChanged(boolean z6);
    }

    private a() {
    }

    public static a a() {
        return f53248k;
    }

    private void e(boolean z6) {
        InterfaceC0257a interfaceC0257a = this.f53254f;
        if (interfaceC0257a == null) {
            return;
        }
        if (this.f53258j) {
            this.f53258j = false;
        } else {
            interfaceC0257a.onAppStateChanged(z6);
        }
    }

    public boolean b() {
        return this.f53249a;
    }

    public void c(String str) {
        if ((TextUtils.isEmpty(str) || !str.equals(this.f53257i)) && this.f53255g.get()) {
            this.f53256h.incrementAndGet();
        }
        this.f53257i = str;
        this.f53255g.set(true);
        if (this.f53249a) {
            this.f53250b = 1;
        } else {
            this.f53250b = 0;
            e(true);
        }
        this.f53249a = true;
    }

    public void d() {
        if (this.f53256h.get() > 1) {
            this.f53256h.decrementAndGet();
            return;
        }
        this.f53255g.set(false);
        if (this.f53250b == 1) {
            this.f53250b = 2;
        } else if (this.f53249a) {
            this.f53256h.set(0);
            this.f53249a = false;
            e(false);
        }
    }

    public void f(InterfaceC0257a interfaceC0257a) {
        this.f53254f = interfaceC0257a;
    }
}
