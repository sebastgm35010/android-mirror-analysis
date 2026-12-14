package net.easyconn.carman.mirror;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.easyconn.carman.common.R;
import net.easyconn.carman.google.map.view.GoogleNaviView;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class g extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Handler f55893h0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GoogleNaviView f55894b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f55895f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Runnable f55896g0 = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.currentTimeMillis();
            g.this.f55895f0.setText(new SimpleDateFormat("hh:mm:ss:SSS").format(new Date()));
            g.f55893h0.post(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.f55895f0.setText(new SimpleDateFormat("hh:mm:ss:SSS").format(new Date()));
    }

    public void B() {
        this.f55895f0.post(new Runnable() { // from class: net.easyconn.carman.mirror.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f55885b.A();
            }
        });
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "GoogleNaviLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return R.id.mirror_map_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.google_navi_layer;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        GoogleNaviView googleNaviView = this.f55894b;
        return googleNaviView != null ? googleNaviView.onBackPressed() : super.onBackPressed();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f55894b = (GoogleNaviView) view.findViewById(net.easyconn.carman.ec.R.id.google_map_view);
        TextView textView = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.text_confirm);
        this.f55895f0 = textView;
        textView.bringToFront();
        if (q2.h0.F().R()) {
            this.f55895f0.setVisibility(0);
        }
        this.f55894b.onCreate(null);
        SpUtil.put(getContext(), MapHelper.EVENT_NAV_MAP_SELECT, Boolean.TRUE);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        this.f55894b.onDestroy();
        this.f55894b = null;
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        super.onPause();
        this.f55894b.onPause();
        this.f55894b.onStop();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        this.f55894b.onStart();
        this.f55894b.onResume();
    }
}
