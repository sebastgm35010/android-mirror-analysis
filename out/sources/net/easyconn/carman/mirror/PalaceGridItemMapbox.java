package net.easyconn.carman.mirror;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemMapbox extends PalaceGridVIPItem {
    public static final String KEY_MAPBOX = "mapbox";
    public static final String KEY_MAPBOX_GROUP = "mapboxGroup";
    public static final String KEY_MAPBOX_TRACK = "mapboxTrack";
    private static final String TAG = "PalaceGridItemNavigation";
    private final net.easyconn.carman.common.g callback;

    @Nullable
    private MirrorMapBoxCard.d mListener;
    private int startType;

    class a implements net.easyconn.carman.common.g {

        /* JADX INFO: renamed from: net.easyconn.carman.mirror.PalaceGridItemMapbox$a$a, reason: collision with other inner class name */
        class RunnableC0288a implements Runnable {
            RunnableC0288a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PalaceGridItemMapbox.this.onLoadMapApp();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PalaceGridItemMapbox.this.onLoadMapApp();
            }
        }

        a() {
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
            if (q2.h0.F().E() != null) {
                q2.h0.F().E().g().a(i7, str);
            }
        }

        @Override // net.easyconn.carman.common.g
        public void b(OrderListResponse orderListResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void d(AcquireRightResponse acquireRightResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
            L.d(PalaceGridItemMapbox.TAG, "acquireRightResponse:" + str);
            if (q2.h0.F().E() != null) {
                q2.h0.F().E().g().f(acquireRightResponse, str);
            }
            net.easyconn.carman.j.p(new b());
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
            if (i7 == 0) {
                net.easyconn.carman.j.p(new RunnableC0288a());
            }
            if (q2.h0.F().E() != null) {
                q2.h0.F().E().g().onError(i7, str);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f55650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MirrorMapBoxCard.d f55651b;

        public b(int i7, MirrorMapBoxCard.d dVar) {
            this.f55650a = i7;
            this.f55651b = dVar;
        }
    }

    public PalaceGridItemMapbox(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
        this.startType = 0;
        this.callback = new a();
        Object objA = gVar.a();
        if (objA instanceof b) {
            b bVar = (b) objA;
            this.startType = bVar.f55650a;
            this.mListener = bVar.f55651b;
        }
    }

    private String getMapType() {
        int i7 = this.startType;
        if (i7 == 0) {
            return m5.b.MAPBOX_MAP.value;
        }
        if (i7 == 1) {
            return m5.b.MAPBOX_TRACK.value;
        }
        if (i7 != 2) {
            return null;
        }
        return m5.b.MAPBOX_GROUP.value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadMapApp() {
        MirrorMapBoxCard.d dVar = this.mListener;
        if (dVar != null) {
            dVar.a(this.startType);
            return;
        }
        MirrorMapBoxCard.performCardClick(getContext(), this.startType);
        if (isVIP()) {
            net.easyconn.carman.i1.onAction(NewMotion.MAPBOX_CARD_CLICK.value, "vip_visible");
        } else {
            net.easyconn.carman.i1.onAction(NewMotion.MAPBOX_CARD_CLICK.value, "vip_invisible");
        }
    }

    @Override // net.easyconn.carman.mirror.PalaceGridVIPItem, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
        this.mListener = null;
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        if (Config.isSdk() && m2.e.b().f()) {
            if (!SpUtil.contains(net.easyconn.carman.common.base.x.a(), "token_psn")) {
                if (q2.h0.F().E() != null) {
                    q2.h0.F().E().g().onError(101811, "Please bind the vehicle");
                }
                return false;
            }
            if (SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), getMapType(), true)) {
                new HttpPsnActivateFunctionApi(this.callback).activateFunction(new String[]{getMapType()});
                return false;
            }
            q2.h0.F().o(new String[]{getMapType()});
        }
        onLoadMapApp();
        return false;
    }
}
