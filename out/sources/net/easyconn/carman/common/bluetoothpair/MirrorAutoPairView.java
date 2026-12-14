package net.easyconn.carman.common.bluetoothpair;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.common.R;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorAutoPairView extends ConstraintLayout implements p.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f54799b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f54800f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ImageView f54801g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f54802h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f54803i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f54804j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f54805k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f54806l0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (BluetoothUtil.isBlueToothA2DPConnectedOrHeadsetConnected()) {
                net.easyconn.carman.common.base.mirror.h.f().v();
            } else {
                h0.k(MirrorAutoPairView.this.getContext()).m().g1("ivBack click");
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            b0 b0VarM = h0.k(MirrorAutoPairView.this.getContext()).m();
            if (b0VarM.O0()) {
                b0VarM.e(new j4.l(MirrorAutoPairView.this.getContext()));
            } else {
                L.d("MirrorAutoPairView", "tvSure not support bt setting");
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorAutoPairView.r(MirrorAutoPairView.this);
        }
    }

    public MirrorAutoPairView(Context context) {
        this(context, null);
    }

    static /* synthetic */ MirrorAutoPairDialog.a r(MirrorAutoPairView mirrorAutoPairView) {
        mirrorAutoPairView.getClass();
        return null;
    }

    private void s() {
        this.f54804j0.setOnClickListener(new a());
        this.f54805k0.setOnClickListener(new b());
        this.f54806l0.setOnClickListener(new c());
    }

    private boolean u(int i7) {
        return i7 != 4128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        b0 b0VarM = h0.k(getContext()).m();
        L.d("MirrorAutoPairView", "onTimeOut ,supportBTSetting = " + b0VarM.O0());
        if (b0VarM.O0()) {
            this.f54805k0.setVisibility(0);
        }
        if (b0VarM.s0()) {
            this.f54802h0.setText(R.string.bluetooth_auto_pair_desc_1);
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.f54800f0.invalidate();
    }

    private void y() {
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        if (fVarK != null) {
            fVarK.gone();
        }
        t();
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        int iK = p.N().K();
        String strJ = p.N().J();
        L.d("MirrorAutoPairView", "setBlueToothState blueToothState = " + iK + " ,name = " + strJ);
        if (iK != -1) {
            String string = getContext().getString(R.string.label_car_display);
            if (TextUtils.isEmpty(strJ) || !u(iK)) {
                this.f54803i0.setVisibility(0);
                this.f54803i0.setText(String.format("%s%s", string, getContext().getString(u(iK) ? R.string.bluetooth_auto_pair_open : R.string.bluetooth_auto_pair_close)));
            } else {
                this.f54803i0.setVisibility(0);
                this.f54803i0.setText(String.format("%s%s: %s", string, getContext().getString(R.string.bluetooth_auto_pair_open), strJ));
            }
        } else if (TextUtils.isEmpty(strJ)) {
            this.f54803i0.setVisibility(0);
            this.f54803i0.setText(R.string.bluetooth_auto_pair_desc_3);
        } else {
            this.f54803i0.setVisibility(0);
            this.f54803i0.setText(String.format(getContext().getString(R.string.car_bluetooth_name), strJ));
        }
        this.f54801g0.setVisibility(0);
        this.f54802h0.setVisibility(0);
        this.f54800f0.postDelayed(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f54870b.w();
            }
        }, 16L);
    }

    public void initView() {
        this.f54799b = this;
        this.f54800f0 = findViewById(R.id.ll_container);
        this.f54801g0 = (ImageView) findViewById(R.id.iv_icon);
        this.f54802h0 = (TextView) findViewById(R.id.tv_name);
        this.f54803i0 = (TextView) findViewById(R.id.tv_name_desc);
        this.f54804j0 = (ImageView) findViewById(R.id.layer_back_press);
        this.f54805k0 = (TextView) findViewById(R.id.tv_back);
        this.f54806l0 = (TextView) findViewById(R.id.tv_jump);
        this.f54805k0.setVisibility(8);
        onThemeChanged();
        s();
        y();
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public boolean onConnected() {
        return false;
    }

    public void onThemeChanged() {
        this.f54799b.setBackgroundColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_bg3));
        this.f54802h0.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t14));
        this.f54803i0.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t16));
        this.f54801g0.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_common_img_buletooth);
        this.f54805k0.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
        this.f54805k0.setBackgroundResource(R.drawable.theme_bg_radius_3_button);
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public void onTimeOut() {
        L.d("MirrorAutoPairView", "onTimeOut");
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f54872b.v();
            }
        });
    }

    public void setDialogCallBack(MirrorAutoPairDialog.a aVar) {
    }

    public void t() {
        b0 b0VarM = h0.k(getContext()).m();
        L.d("MirrorAutoPairView", "initState isSupportBtAutoPair = " + b0VarM.s0() + " ,supportBTSetting = " + b0VarM.O0() + ", supportBackDesktop = " + b0VarM.P0() + ", isDAProduct = " + b0VarM.c0());
        if (b0VarM.P0()) {
            this.f54804j0.setVisibility(0);
        } else {
            this.f54804j0.setVisibility(8);
        }
        if (b0VarM.s0()) {
            this.f54802h0.setText(R.string.bluetooth_auto_pair_desc_2);
        } else {
            this.f54802h0.setText(R.string.bluetooth_auto_pair_desc_1);
        }
        if (b0VarM.s0() || !b0VarM.O0()) {
            this.f54805k0.setVisibility(8);
        } else {
            this.f54805k0.setVisibility(0);
        }
    }

    public void x() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f54871b.z();
            }
        });
    }

    public MirrorAutoPairView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorAutoPairView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.dialog_mirror_auto_pair, this);
        initView();
    }
}
