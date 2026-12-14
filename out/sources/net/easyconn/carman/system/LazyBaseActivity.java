package net.easyconn.carman.system;

import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.fragment.app.FragmentActivity;
import net.easyconn.carman.common.netstatus.NetStateReceiver;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class LazyBaseActivity extends FragmentActivity {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected static String f57327i0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected float f57328b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected int f57329f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected int f57330g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected j2.a f57331h0;

    class a extends j2.a {
        a() {
        }

        @Override // j2.a
        public void a(NetUtils.NetType netType) {
            super.a(netType);
            LazyBaseActivity.this.x(netType);
        }

        @Override // j2.a
        public void b() {
            super.b();
            LazyBaseActivity.this.y();
        }
    }

    public enum b {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        SCALE,
        Gravity,
        FADE
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (z()) {
            t().ordinal();
        }
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            r(extras);
        }
        w();
        f57327i0 = getClass().getSimpleName();
        net.easyconn.carman.common.base.b.b().a(this);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.f57328b = displayMetrics.density;
        this.f57329f0 = displayMetrics.heightPixels;
        this.f57330g0 = displayMetrics.widthPixels;
        if (s() == 0) {
            throw new IllegalArgumentException("You must return a right contentView layout resource Id");
        }
        setContentView(s());
        a aVar = new a();
        this.f57331h0 = aVar;
        NetStateReceiver.c(aVar);
        v();
        p();
        u();
        q();
    }

    protected abstract void p();

    protected abstract void q();

    protected abstract void r(Bundle bundle);

    protected abstract int s();

    protected abstract b t();

    protected abstract void u();

    protected abstract void v();

    protected abstract boolean w();

    protected abstract void x(NetUtils.NetType netType);

    protected abstract void y();

    protected abstract boolean z();
}
