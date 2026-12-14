package net.easyconn.carman.common.bluetoothpair;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.CoverStateView;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class AutoPairCover extends CoverStateView implements p.h {
    private ImageView ivBack;
    private MirrorStandardDialog jumpDialog;
    private TextView tvName;
    private TextView tvNameDec;
    private TextView tvSure;
    private TextView tv_jump;
    private ImageView vIcon;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            p.N().u0();
        }
    }

    class b extends net.easyconn.carman.common.view.f {

        class a extends i2.h {
            a() {
            }

            @Override // i2.h
            public void onCancelClick() {
                super.onCancelClick();
                AutoPairCover.this.jumpDialog = null;
                p.N().E0(false);
            }

            @Override // i2.h
            public void onEnterClick() {
                super.onEnterClick();
                AutoPairCover.this.jumpDialog = null;
                p.N().E0(false);
                p.N().K0();
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(int i7) {
            p.N().E0(false);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (p.N().Z()) {
                L.d("AutoPairCover", "jump dialog is already show on phone");
                return;
            }
            AutoPairCover.this.jumpDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorStandardDialog.class);
            if (AutoPairCover.this.jumpDialog != null) {
                AutoPairCover.this.jumpDialog.setTitle(R.string.are_you_sure_skip_bluetooth_connect);
                AutoPairCover.this.jumpDialog.setContent((h0.k(x.a()).m().d0() || OpenMirrorAppBridge.getImpl().isFloatMirror()) ? R.string.bluetooth_connect_content_float : R.string.bluetooth_connect_content);
                AutoPairCover.this.jumpDialog.setEnterText(R.string.welcome_skip);
                AutoPairCover.this.jumpDialog.setCancelText(R.string.ec_usb_cancel);
                AutoPairCover.this.jumpDialog.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.common.bluetoothpair.e
                    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                    public final void a(int i7) {
                        AutoPairCover.b.b(i7);
                    }
                });
                AutoPairCover.this.jumpDialog.setActionListener(new a());
                p.N().E0(true);
                AutoPairCover.this.jumpDialog.show();
            }
        }
    }

    public AutoPairCover(@NonNull Context context) {
        super(context);
    }

    private void initListener() {
        p.N().z(this);
        this.tvSure.setOnClickListener(new a());
        this.tv_jump.setOnClickListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttachedToWindow$0() {
        if (h0.k(getContext()).m().s0()) {
            p.N().H(this.mActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisconnected$3() {
        BaseCoverLayout baseCoverLayoutT = this.mActivity.t();
        if (baseCoverLayoutT != null) {
            baseCoverLayoutT.hideCoverByTag(tag());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTimeOut$2() {
        if (h0.k(getContext()).m().s0()) {
            this.tvName.setText(R.string.bluetooth_auto_pair_desc_1);
        }
        this.tvSure.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pressCoverBack$1() {
        BaseCoverLayout baseCoverLayoutT = this.mActivity.t();
        if (baseCoverLayoutT != null) {
            baseCoverLayoutT.onHide();
            if (h0.k(getContext()).m().n() || o0.I()) {
                baseCoverLayoutT.addToCover("AutoPairCover");
            }
        }
    }

    private void pressCoverBack() {
        post(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f54822b.lambda$pressCoverBack$1();
            }
        });
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected int getLayoutId() {
        return R.layout.cover_auto_pair;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public BaseCoverLayout.a getPage() {
        return BaseCoverLayout.a.PAGE_NORMAL_LAYOUT;
    }

    public void initState() {
        b0 b0VarM = h0.k(getContext()).m();
        L.d(tag(), "initState isSupportBtAutoPair = " + b0VarM.s0() + ", isClientConnected = " + BluetoothUtil.isBlueToothA2DPConnectedOrHeadsetConnected());
        if (b0VarM.s0()) {
            this.tvName.setText(R.string.bluetooth_auto_pair_desc_2);
        } else {
            this.tvName.setText(R.string.bluetooth_auto_pair_desc_1);
        }
        if (b0VarM.s0() || BluetoothUtil.isBlueToothA2DPConnectedOrHeadsetConnected()) {
            return;
        }
        this.tvSure.setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        p.N().E0(false);
        post(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f54823b.lambda$onAttachedToWindow$0();
            }
        });
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public boolean onBackPressed() {
        return !Config.isSdk();
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public boolean onConnected() {
        L.d(tag(), "onConnected");
        pressCoverBack();
        return true;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected void onCreate() {
        this.vIcon = (ImageView) findViewById(R.id.iv_icon);
        this.tvName = (TextView) findViewById(R.id.tv_name);
        this.tvSure = (TextView) findViewById(R.id.tv_back);
        this.tvNameDec = (TextView) findViewById(R.id.tv_name_desc);
        ImageView imageView = (ImageView) findViewById(R.id.layer_back_press);
        this.ivBack = imageView;
        imageView.setVisibility(4);
        this.tvNameDec.setVisibility(8);
        this.tvSure.setVisibility(8);
        this.tv_jump = (TextView) findViewById(R.id.tv_jump);
        initListener();
        setTag(tag());
        initState();
        onThemeChanged();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p.N().v0(this);
        MirrorStandardDialog mirrorStandardDialog = this.jumpDialog;
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.dismiss();
        }
        L.d(tag(), " send bt dismiss eventbus");
        EventBus.getDefault().post("bluetooth.dismiss");
    }

    public void onDisconnected() {
        L.d(tag(), "onDisconnected");
        post(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f54820b.lambda$onDisconnected$3();
            }
        });
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onHide() {
        L.d(tag(), "onhide");
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onShow() {
    }

    public void onStateChange() {
    }

    public void onThemeChanged() {
        this.vIcon.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_common_img_buletooth);
        this.tvSure.setBackgroundResource(R.drawable.theme_bg_radius_3_button);
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public void onTimeOut() {
        L.d(tag(), "onTimeOut");
        post(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f54821b.lambda$onTimeOut$2();
            }
        });
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    @NonNull
    public String tag() {
        return "AutoPairCover";
    }
}
