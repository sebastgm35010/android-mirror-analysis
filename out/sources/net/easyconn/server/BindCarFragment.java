package net.easyconn.server;

import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.n2;
import net.easyconn.carman.common.base.u2;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.base.y2;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;
import net.easyconn.carman.utils.WifiUtls;

/* JADX INFO: loaded from: classes8.dex */
public class BindCarFragment extends BaseFragment implements WifiDirectAdapter.b {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private WifiDirectAdapter f58549f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f58550g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView f58551h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private y2 f58552i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private d f58553j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f58554k0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            BindCarFragment.this.X();
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (((BaseFragment) BindCarFragment.this).mActivity instanceof BaseActivity) {
                ((BaseActivity) ((BaseFragment) BindCarFragment.this).mActivity).O0();
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (((BaseFragment) BindCarFragment.this).mActivity instanceof BaseActivity) {
                ((BaseFragment) BindCarFragment.this).mActivity.onBackPressed();
            }
        }
    }

    private static class d extends WeakReferenceHandler {
        d(BindCarFragment bindCarFragment) {
            super(bindCarFragment);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BindCarFragment bindCarFragment = (BindCarFragment) this.mWeakReferenceInstance.get();
            if (bindCarFragment == null) {
                return;
            }
            bindCarFragment.f58554k0 = false;
            if (WifiUtls.isWifiApOpen(x.a())) {
                bindCarFragment.f58550g0.setText(net.easyconn.carman.common.R.string.scan_error_hint_ap);
            } else {
                bindCarFragment.f58550g0.setText(net.easyconn.carman.common.R.string.wifi_direct_no_result);
            }
            bindCarFragment.f58550g0.setVisibility(bindCarFragment.f58552i0.o().isEmpty() ? 0 : 8);
            bindCarFragment.f58551h0.clearAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() {
        if (isDetached()) {
            L.d(getSelfTag(), "fragment is detached");
            return;
        }
        WifiDirectAdapter wifiDirectAdapter = this.f58549f0;
        if (wifiDirectAdapter != null) {
            wifiDirectAdapter.notifyDataSetChanged();
        }
        this.f58550g0.setVisibility(this.f58552i0.o().isEmpty() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        if (a3.f54188b) {
            L.i(getSelfTag(), "wifi direct is connected");
        }
        if (this.f58554k0) {
            return;
        }
        y2 y2Var = this.f58552i0;
        if (y2Var != null) {
            y2Var.B(true);
            this.f58554k0 = true;
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setFillAfter(true);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setDuration(800L);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            this.f58551h0.startAnimation(rotateAnimation);
        }
        this.f58550g0.setText(net.easyconn.carman.common.R.string.wifi_direct_scanning);
        this.f58550g0.setVisibility(this.f58552i0.o().isEmpty() ? 0 : 8);
        d dVar = this.f58553j0;
        if (dVar != null) {
            dVar.removeCallbacksAndMessages(null);
            this.f58553j0.sendEmptyMessageDelayed(0, WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "BindCarFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_bind_car, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        d dVar = this.f58553j0;
        if (dVar != null) {
            dVar.removeCallbacksAndMessages(null);
        }
    }

    @Override // net.easyconn.server.WifiDirectAdapter.b
    public void onItemClick(int i7) {
        try {
            u2 u2VarX = u2.x(this.mActivity);
            if (u2VarX.A()) {
                L.d(getSelfTag(), "current is doing connecting");
                u2VarX.I(this.mActivity);
            } else {
                u2.x(this.mActivity).r(this.mActivity, ((n2) this.f58552i0.o().get(i7)).d(), true);
            }
        } catch (Exception e7) {
            L.e(getSelfTag(), e7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        y2 y2VarQ = y2.q(this.mActivity);
        this.f58552i0 = y2VarQ;
        y2VarQ.z(new y2.g() { // from class: net.easyconn.server.b
            @Override // net.easyconn.carman.common.base.y2.g
            public final void a() {
                this.f58652a.W();
            }
        });
        this.f58553j0 = new d(this);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_scan);
        this.f58551h0 = imageView;
        imageView.setOnClickListener(new a());
        this.f58550g0 = (TextView) view.findViewById(R.id.tv_no_result);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mActivity));
        WifiDirectAdapter wifiDirectAdapter = new WifiDirectAdapter(this.mActivity, this.f58552i0.o());
        this.f58549f0 = wifiDirectAdapter;
        recyclerView.setAdapter(wifiDirectAdapter);
        this.f58549f0.d(this);
        view.findViewById(R.id.btn_qr).setOnClickListener(new b());
        view.findViewById(R.id.iv_back).setOnClickListener(new c());
        X();
    }
}
