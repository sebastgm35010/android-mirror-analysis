package g3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.libraries.navigation.Navigator;
import java.util.Stack;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47653a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Stack f47654b = new Stack();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f47655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f47656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GoogleMap f47657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Navigator f47658f;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseFloatChildView f47659b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Bundle f47660f0;

        public a(BaseFloatChildView baseFloatChildView, Bundle bundle) {
            this.f47659b = baseFloatChildView;
            this.f47660f0 = bundle;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            L.d("FloatRootViewPresenter", "onViewAttachedToWindow v = " + view);
            this.f47659b.s(this.f47660f0);
            this.f47659b.A();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            L.d("FloatRootViewPresenter", "onViewDetachedFromWindow  v = " + view);
            this.f47659b.z();
            e.this.getClass();
            L.d("FloatRootViewPresenter", "mapUpdateListener is null");
        }
    }

    public e(h hVar) {
        this.f47655c = hVar;
        this.f47656d = hVar.b().getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(BaseFloatChildView baseFloatChildView, Bundle bundle, ViewGroup.LayoutParams layoutParams) {
        BaseFloatChildView baseFloatChildViewJ = j();
        if (baseFloatChildViewJ != null && baseFloatChildViewJ.C().equals(baseFloatChildView.C())) {
            L.e("FloatRootViewPresenter", "addView: " + baseFloatChildView.C() + "error ,This Top View is " + baseFloatChildViewJ.C());
            baseFloatChildView.z();
            return;
        }
        if (this.f47655c.b() != null) {
            baseFloatChildView.f55323b = this;
            baseFloatChildView.addOnAttachStateChangeListener(new a(baseFloatChildView, bundle));
            if (baseFloatChildViewJ != null) {
                baseFloatChildViewJ.o();
                baseFloatChildViewJ.y();
            }
            this.f47654b.push(baseFloatChildView);
            ViewGroup viewGroupB = this.f47655c.b();
            if (layoutParams == null) {
                viewGroupB.addView(baseFloatChildView);
            } else {
                viewGroupB.addView(baseFloatChildView, layoutParams);
            }
        }
        this.f47655c.c(baseFloatChildView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        if (this.f47655c.b() != null) {
            while (this.f47654b.size() > 1) {
                this.f47655c.b().removeView((View) this.f47654b.pop());
            }
            BaseFloatChildView baseFloatChildViewJ = j();
            if (baseFloatChildViewJ != null) {
                baseFloatChildViewJ.setVisibility(0);
                baseFloatChildViewJ.A();
            }
            this.f47655c.a(baseFloatChildViewJ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        if (this.f47655c.b() != null) {
            while (this.f47654b.size() > 0) {
                this.f47655c.b().removeView((View) this.f47654b.pop());
            }
            this.f47655c.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(BaseFloatChildView baseFloatChildView) {
        Stack stack;
        if (this.f47655c.b() == null || (stack = this.f47654b) == null) {
            return;
        }
        stack.pop();
        this.f47655c.b().removeView(baseFloatChildView);
        BaseFloatChildView baseFloatChildViewJ = j();
        if (baseFloatChildViewJ != null) {
            baseFloatChildViewJ.setVisibility(0);
            baseFloatChildViewJ.A();
        }
        this.f47655c.a(baseFloatChildViewJ);
    }

    public void e(BaseFloatChildView baseFloatChildView) {
        f(baseFloatChildView, null);
    }

    public void f(BaseFloatChildView baseFloatChildView, Bundle bundle) {
        g(baseFloatChildView, bundle, null);
    }

    public void g(final BaseFloatChildView baseFloatChildView, final Bundle bundle, final ViewGroup.LayoutParams layoutParams) {
        L.d("FloatRootViewPresenter", "addView: " + baseFloatChildView + " bundle =  " + bundle);
        h3.b.i(new Runnable() { // from class: g3.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f47645b.k(baseFloatChildView, bundle, layoutParams);
            }
        });
    }

    public GoogleMap h() {
        return this.f47657e;
    }

    public Navigator i() {
        return this.f47658f;
    }

    public BaseFloatChildView j() {
        if (this.f47654b.size() > 0) {
            return (BaseFloatChildView) this.f47654b.peek();
        }
        return null;
    }

    public void o() {
        this.f47656d = null;
        this.f47657e = null;
        this.f47658f = null;
    }

    public void p() {
        L.d("FloatRootViewPresenter", "popReserveFollow size=" + this.f47654b.size());
        h3.b.i(new Runnable() { // from class: g3.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f47652b.l();
            }
        });
    }

    public void q() {
        h3.b.i(new Runnable() { // from class: g3.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f47651b.m();
            }
        });
    }

    public void r(final BaseFloatChildView baseFloatChildView) {
        h3.b.i(new Runnable() { // from class: g3.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f47649b.n(baseFloatChildView);
            }
        });
    }

    public void s(GoogleMap googleMap) {
        L.d("FloatRootViewPresenter", "GoogleMap:" + googleMap);
        this.f47657e = googleMap;
    }

    public void t(Navigator navigator) {
        L.d("FloatRootViewPresenter", "setNavigator:" + navigator);
        this.f47658f = navigator;
    }
}
