package net.easyconn.carman;

import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.view.BrowserViewContainer;
import net.easyconn.carman.view.WebViewContainer;

/* JADX INFO: loaded from: classes7.dex */
public class t2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static t2 f57492f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebViewContainer f57494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BrowserViewContainer f57495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f57496d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u3.e f57497e;

    public static synchronized t2 b() {
        try {
            if (f57492f == null) {
                f57492f = new t2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f57492f;
    }

    public BrowserViewContainer a() {
        return this.f57495c;
    }

    public u3.e c() {
        return this.f57497e;
    }

    public List d() {
        return this.f57496d;
    }

    public String e() {
        return this.f57493a;
    }

    public WebViewContainer f() {
        return this.f57494b;
    }

    public void g(u3.g gVar) {
        if (this.f57496d.contains(gVar)) {
            this.f57496d.remove(gVar);
        }
    }

    public void h(BrowserViewContainer browserViewContainer) {
        this.f57495c = browserViewContainer;
    }

    public void i(u3.e eVar) {
        this.f57497e = eVar;
    }

    public void j(u3.g gVar) {
        if (this.f57496d.contains(gVar)) {
            return;
        }
        this.f57496d.add(gVar);
    }

    public void k(String str) {
        this.f57493a = str;
    }

    public void l(WebViewContainer webViewContainer) {
        this.f57494b = webViewContainer;
    }
}
