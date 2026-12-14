package a3;

import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.d;
import net.easyconn.carman.common.base.mirror.h;
import net.easyconn.carman.common.base.mirror.q;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.google.map.dialog.GoogleMapsSatisfactionSurveyDialog;
import net.easyconn.carman.mirror.PalaceGridItemGoogleMap;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import v3.j;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d3.c {

    /* JADX INFO: renamed from: a3.a$a, reason: collision with other inner class name */
    class C0001a implements GoogleMapsSatisfactionSurveyDialog.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GoogleMapsSatisfactionSurveyDialog f1368a;

        C0001a(GoogleMapsSatisfactionSurveyDialog googleMapsSatisfactionSurveyDialog) {
            this.f1368a = googleMapsSatisfactionSurveyDialog;
        }

        @Override // net.easyconn.carman.google.map.dialog.GoogleMapsSatisfactionSurveyDialog.b
        public void onCancel() {
            this.f1368a.dismiss();
        }

        @Override // net.easyconn.carman.google.map.dialog.GoogleMapsSatisfactionSurveyDialog.b
        public void onConfirm() {
            Application applicationA = x.a();
            if (!NetUtils.isOpenNetWork(applicationA)) {
                v.e(R.string.network_close);
                return;
            }
            this.f1368a.dismiss();
            Bundle bundle = new Bundle();
            bundle.putString("url", HttpConstants.getGoogleMapSatisfactionUrl() + "?phoneInfo=" + Build.BRAND + "&lag=" + HttpConstants.getLanguageSuffix(applicationA));
            bundle.putBoolean("KEY_JS_BRIDGE", true);
            h.f().b(new j(), bundle);
        }
    }

    private void c() {
        GoogleMapsSatisfactionSurveyDialog googleMapsSatisfactionSurveyDialog = (GoogleMapsSatisfactionSurveyDialog) d.f(GoogleMapsSatisfactionSurveyDialog.class);
        if (googleMapsSatisfactionSurveyDialog != null) {
            Application applicationA = x.a();
            googleMapsSatisfactionSurveyDialog.setContent(applicationA.getString(R.string.google_maps), applicationA.getString(R.string.satisfaction_survery_tittle));
            googleMapsSatisfactionSurveyDialog.setEnterText(applicationA.getString(R.string.google_map_join_right_now));
            googleMapsSatisfactionSurveyDialog.setCancleText(applicationA.getString(R.string.google_map_fill_out_after_thorough_use));
            googleMapsSatisfactionSurveyDialog.setCanceledOnTouchOutside(false);
            googleMapsSatisfactionSurveyDialog.setOnBtnEventCallback(new C0001a(googleMapsSatisfactionSurveyDialog));
            googleMapsSatisfactionSurveyDialog.show();
        }
    }

    public void a() {
        f3.b.j().x(this);
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    public void b() {
        f3.b.j().e(this);
        boolean z6 = SpUtil.getBoolean(x.a(), "KEY_START_NAVI", false);
        boolean z7 = SpUtil.getBoolean(x.a(), "KEY_FINISH_SATISFACTION_SURVEY", false);
        L.d("GoogleMapPresenter", "init: isStartNavi = " + z6 + ", isFinishSatisfactionSurvey =" + z7 + ", isShowGoogleMaps = " + PalaceGridItemGoogleMap.isShowGoogleMaps());
        if (!z6 || z7 || !PalaceGridItemGoogleMap.isShowGoogleMaps() || Config.isSdk()) {
            return;
        }
        c();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        if (aVar == null || aVar.b() != 1900) {
            return;
        }
        L.d("GoogleMapPresenter", "onEventMainThread: " + aVar.a());
        Boolean bool = (Boolean) aVar.a();
        if (bool != null && bool.booleanValue()) {
            SpUtil.put(x.a(), "KEY_FINISH_SATISFACTION_SURVEY", Boolean.TRUE);
        }
        q qVarJ = h.f().j();
        if (qVarJ == null || !(qVarJ.s() instanceof j)) {
            return;
        }
        qVarJ.C();
    }

    @Override // d3.c
    public void onNaviStart() {
        SpUtil.put(x.a(), "KEY_START_NAVI", Boolean.TRUE);
    }

    @Override // d3.c
    public void onArrival() {
    }

    @Override // d3.c
    public void onReceiveNavInfo(c3.a aVar) {
    }
}
