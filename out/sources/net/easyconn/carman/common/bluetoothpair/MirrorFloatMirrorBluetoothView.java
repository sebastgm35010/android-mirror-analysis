package net.easyconn.carman.common.bluetoothpair;

import android.content.Context;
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
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorFloatMirrorBluetoothView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f54810b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f54811f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f54812g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView f54813h0;

    class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f54814b;

        a(b0 b0Var) {
            this.f54814b = b0Var;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (this.f54814b.O0()) {
                this.f54814b.e(new j4.l(MirrorFloatMirrorBluetoothView.this.getContext()));
            } else {
                L.d("MirrorFloatMirrorBluetoothView", "tvSure not support bt setting");
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorFloatMirrorBluetoothView.o(MirrorFloatMirrorBluetoothView.this);
        }
    }

    public MirrorFloatMirrorBluetoothView(Context context) {
        this(context, null);
    }

    static /* synthetic */ MirrorAutoPairDialog.a o(MirrorFloatMirrorBluetoothView mirrorFloatMirrorBluetoothView) {
        mirrorFloatMirrorBluetoothView.getClass();
        return null;
    }

    private void p() {
        b0 b0VarM = h0.k(getContext()).m();
        if (!b0VarM.O0()) {
            this.f54810b.setVisibility(8);
        }
        this.f54810b.setOnClickListener(new a(b0VarM));
        this.f54812g0.setOnClickListener(new b());
    }

    public void initView() {
        this.f54813h0 = (ImageView) findViewById(R.id.iv_icon);
        this.f54810b = (TextView) findViewById(R.id.tv_back);
        this.f54811f0 = (TextView) findViewById(R.id.tv_name);
        this.f54812g0 = (TextView) findViewById(R.id.tv_jump);
        p();
    }

    public void onThemeChanged() {
        setBackgroundColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_nav_mask_bg));
        this.f54813h0.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_float_img_bluetooth);
        this.f54811f0.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f54810b.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
        this.f54810b.setBackgroundResource(R.drawable.theme_bg_radius_3_button);
        this.f54812g0.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t2));
    }

    public void setDialogCallBack(MirrorAutoPairDialog.a aVar) {
    }

    public MirrorFloatMirrorBluetoothView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorFloatMirrorBluetoothView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.view_float_mirror_bluetooth, this);
        initView();
        onThemeChanged();
    }
}
