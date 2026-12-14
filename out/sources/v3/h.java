package v3;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class h extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f60432b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f60433f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f60434g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f60435h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f60436i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f60437j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f60438k0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private String f60440m0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f60439l0 = false;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f60441n0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final f5.d f60442o0 = new b();

    class a extends MirrorStandardDialog.d {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCancelClick() {
            super.onCancelClick();
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCenterEnterClick() {
            super.onCenterEnterClick();
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            Activity activityP = net.easyconn.carman.b.n().p();
            if (activityP != null) {
                activityP.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES"));
                h.this.f60439l0 = true;
            }
        }
    }

    class b implements f5.d {
        b() {
        }

        @Override // f5.d
        public int getInstallActionOrder() {
            return 2;
        }

        @Override // f5.d
        public void onPackageAdd(AppInfo appInfo) {
            Log.d("CarboxInstallayer", "onPackageAdd: " + appInfo);
            h.this.f60440m0 = appInfo.getPackage_name();
            h.this.f60441n0 = true;
        }

        @Override // f5.d
        public void onPackageRemove(AppInfo appInfo) {
            Log.d("CarboxInstallayer", "onPackageRemove: " + appInfo);
        }
    }

    public static void D() {
        net.easyconn.carman.common.base.mirror.q qVarJ = net.easyconn.carman.common.base.mirror.h.f().j();
        if (qVarJ == null || (qVarJ.s() instanceof h)) {
            return;
        }
        qVarJ.k(new h());
    }

    private String E() {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        String str = "";
        try {
            InputStream inputStreamOpen = net.easyconn.carman.common.base.x.a().getAssets().open("carboxapp" + File.separator + G());
            str = decimalFormat.format((((double) inputStreamOpen.available()) / 1024.0d) / 1024.0d);
            inputStreamOpen.close();
            return str;
        } catch (IOException e7) {
            L.e("CarboxInstallayer", "getApkSize: " + e7);
            return str;
        }
    }

    private String G() {
        String str = "";
        try {
            String[] list = net.easyconn.carman.common.base.x.a().getAssets().list("carboxapp");
            if (list.length > 0) {
                str = list[0];
            }
        } catch (IOException e7) {
            L.e("CarboxInstallayer", "getCarboxApkAssetName: " + e7);
        }
        L.d("CarboxInstallayer", "getCarboxApkAssetName: " + str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        m0.L(null);
        if (Build.VERSION.SDK_INT < 26 || net.easyconn.carman.common.base.x.a().getPackageManager().canRequestPackageInstalls()) {
            VM2Bridge.getImpl().installCarboxApp();
            return;
        }
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorStandardDialog.class);
        if (mirrorStandardDialog == null) {
            net.easyconn.carman.common.base.mirror.v.j("请跳转设置授予驾驶伴侣安装其他应用权限(驾驶伴侣可能会重启)");
            return;
        }
        mirrorStandardDialog.setTitle((String) null);
        mirrorStandardDialog.setContent("请跳转设置允许安装应用权限");
        mirrorStandardDialog.setCanceledOnTouchOutside(true);
        mirrorStandardDialog.setEnterText("确认");
        mirrorStandardDialog.setActionListener(new a());
        mirrorStandardDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$1(View view) {
        net.easyconn.carman.common.base.mirror.h.f().j().C();
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "CarboxInstallayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.carbox_install_layer;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public void onActivityResume() {
        super.onActivityResume();
        boolean zCanRequestPackageInstalls = Build.VERSION.SDK_INT >= 26 ? net.easyconn.carman.common.base.x.a().getPackageManager().canRequestPackageInstalls() : false;
        if (this.f60439l0 && zCanRequestPackageInstalls) {
            this.f60438k0.performClick();
            this.f60439l0 = false;
        }
        if (TextUtils.equals(this.f60440m0, VM2Bridge.CARBOX_APP_PKG)) {
            net.easyconn.carman.common.base.mirror.h.f().j().C();
            m0.L(null);
            this.f60440m0 = "";
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60432b = (ImageView) view.findViewById(R.id.iv_close);
        this.f60433f0 = (ImageView) view.findViewById(R.id.iv_center);
        this.f60434g0 = (TextView) view.findViewById(R.id.iv_desc);
        this.f60435h0 = (TextView) view.findViewById(R.id.iv_desc_2);
        this.f60436i0 = (TextView) view.findViewById(R.id.iv_desc_3);
        this.f60437j0 = (TextView) view.findViewById(R.id.iv_desc_4);
        TextView textView = (TextView) view.findViewById(R.id.iv_install);
        this.f60438k0 = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: v3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f60398b.lambda$onCreate$0(view2);
            }
        });
        this.f60435h0.setText(String.format(getContext().getString(net.easyconn.carman.common.R.string.app_mery_size), E() + "M"));
        this.f60432b.setOnClickListener(new View.OnClickListener() { // from class: v3.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                h.lambda$onCreate$1(view2);
            }
        });
        InstallAppBroadcastReceiver.h(this.f60442o0);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof m0) {
            net.easyconn.carman.common.base.mirror.h.f().p();
        }
        InstallAppBroadcastReceiver.j(this.f60442o0);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        L.d("CarboxInstallayer", "onResume");
    }
}
