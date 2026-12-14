package net.easyconn.carman.mirror;

import android.view.View;
import net.easyconn.carman.HomeActivity;
import net.easyconn.carman.common.R;
import net.easyconn.carman.google.map.view.GoogleMapView;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class e extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f55876g0 = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GoogleMapView f55877b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f55878f0 = -1;

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "GoogleMapLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return R.id.mirror_map_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.google_map_layer;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        if (this.f55878f0 != 0) {
            GoogleMapView googleMapView = this.f55877b;
            return googleMapView != null ? googleMapView.onBackPressed() : super.onBackPressed();
        }
        try {
            if (!(getContext() instanceof HomeActivity)) {
                return true;
            }
            ((HomeActivity) getContext()).finish();
            return true;
        } catch (Exception e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        SpUtil.put(getContext(), MapHelper.EVENT_NAV_MAP_SELECT, Boolean.TRUE);
        EventBus eventBus = EventBus.getDefault();
        int i7 = 23;
        if (m2.e.h().H()) {
            if (!Accounts.isLogin(getContext())) {
                i7 = 21;
            } else if (!y3.b.f()) {
                i7 = 22;
            }
        }
        eventBus.post(new g2.a(1901, Integer.valueOf(i7)));
        GoogleMapView googleMapView = (GoogleMapView) view.findViewById(net.easyconn.carman.ec.R.id.google_map_view);
        this.f55877b = googleMapView;
        googleMapView.onCreate(null);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        this.f55877b.onDestroy();
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        super.onPause();
        this.f55877b.onPause();
        this.f55877b.onStop();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        this.f55877b.onResume();
        TranslucentStatusUtil.setTextDark(getContext(), true);
    }

    public void w(int i7) {
        L.d(f55876g0, "onItemClick: position = " + i7);
        GoogleMapView googleMapView = this.f55877b;
        if (googleMapView != null) {
            googleMapView.onItemClick(i7);
        }
    }

    public void y() {
        L.d(f55876g0, "onSearchClick");
        GoogleMapView googleMapView = this.f55877b;
        if (googleMapView != null) {
            googleMapView.onSearchClick();
        }
    }
}
