package net.easyconn.carman;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import net.easyconn.carman.google.map.view.GoogleMapView;
import net.easyconn.carman.google.map.view.GoogleNaviView;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.cover.CoverGoogleNiView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class GoogleMapActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GoogleMapView f53638b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private GoogleNaviView f53639f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ViewGroup f53640g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f53641h0 = 0;

    private void a() {
        if (this.f53638b == null) {
            GoogleMapView googleMapView = new GoogleMapView(this);
            this.f53638b = googleMapView;
            this.f53640g0.addView(googleMapView);
            this.f53638b.onCreate(null);
            this.f53638b.onResume();
        }
    }

    private void b() {
        if (this.f53639f0 == null) {
            GoogleNaviView googleNaviView = new GoogleNaviView(this);
            this.f53639f0 = googleNaviView;
            this.f53640g0.addView(googleNaviView);
            this.f53639f0.onCreate(null);
            this.f53639f0.onStart();
            this.f53639f0.onResume();
        }
    }

    private void c() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (!(b0VarM.n() && b0VarM.k0()) && b0VarM.n()) {
            f();
            return;
        }
        int i7 = this.f53641h0;
        if (i7 == 0) {
            GoogleNaviView googleNaviView = this.f53639f0;
            if (googleNaviView != null) {
                this.f53640g0.removeView(googleNaviView);
                this.f53639f0 = null;
            }
            a();
            return;
        }
        if (i7 != 1) {
            return;
        }
        GoogleMapView googleMapView = this.f53638b;
        if (googleMapView != null) {
            this.f53640g0.removeView(googleMapView);
            this.f53638b = null;
        }
        b();
    }

    public void d() {
        int childCount = this.f53640g0.getChildCount();
        if (childCount < 1) {
            L.e("GoogleMapActivity", "removeCoverNiView error");
            return;
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            if (this.f53640g0.getChildAt(i7) instanceof CoverGoogleNiView) {
                ViewGroup viewGroup = this.f53640g0;
                viewGroup.removeView(viewGroup.getChildAt(i7));
                L.d("GoogleMapActivity", "removeCoverNiView success");
                return;
            }
        }
    }

    public void e(int i7) {
        this.f53641h0 = i7;
        c();
    }

    public void f() {
        if (net.easyconn.carman.sdk_communication.h0.k(this).m().n()) {
            this.f53640g0.addView(new CoverGoogleNiView(this));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(net.easyconn.carman.ec.R.layout.activity_google_map);
        this.f53640g0 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.view_container);
        SpUtil.put(this, MapHelper.EVENT_NAV_MAP_SELECT, Boolean.TRUE);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (!(b0VarM.n() && b0VarM.k0()) && b0VarM.n()) {
            L.d("GoogleMapActivity", "中控屏状态中，显示遮罩");
            f();
        } else {
            L.d("GoogleMapActivity", "仪表状态中，显示地图");
            if (f3.b.j().n()) {
                e(1);
                f();
            } else {
                e(0);
            }
        }
        EventBus.getDefault().register(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        GoogleNaviView googleNaviView;
        GoogleMapView googleMapView;
        super.onDestroy();
        int i7 = this.f53641h0;
        if (i7 == 0 && (googleMapView = this.f53638b) != null) {
            googleMapView.onDestroy();
        } else if (i7 == 1 && (googleNaviView = this.f53639f0) != null) {
            googleNaviView.onDestroy();
        }
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(g2.a aVar) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (aVar.b() == 1904) {
            L.d("GoogleMapActivity", "互联已断开，REMOVE_GOOGLE_MAP_VIEW_COVER");
            d();
            if (f3.b.j().n()) {
                e(1);
                return;
            } else if (b0VarM.k0()) {
                e(0);
                return;
            } else {
                finish();
                return;
            }
        }
        if (aVar.b() == 1905 && b0VarM.n()) {
            if (b0VarM.k0() && f3.b.j().n()) {
                L.d("GoogleMapActivity", "互联已连接,正在导航，仪表加遮罩");
                f();
            } else {
                if (b0VarM.k0()) {
                    return;
                }
                L.d("GoogleMapActivity", "互联已连接,中控屏显示遮罩");
                f();
            }
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        GoogleNaviView googleNaviView;
        GoogleMapView googleMapView;
        super.onPause();
        int i7 = this.f53641h0;
        if (i7 == 0 && (googleMapView = this.f53638b) != null) {
            googleMapView.onPause();
            this.f53638b.onStop();
        } else {
            if (i7 != 1 || (googleNaviView = this.f53639f0) == null) {
                return;
            }
            googleNaviView.onPause();
            this.f53639f0.onStop();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        GoogleMapView googleMapView;
        super.onResume();
        if (this.f53641h0 != 0 || (googleMapView = this.f53638b) == null) {
            return;
        }
        googleMapView.onResume();
    }
}
