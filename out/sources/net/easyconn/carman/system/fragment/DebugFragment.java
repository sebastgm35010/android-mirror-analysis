package net.easyconn.carman.system.fragment;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.broadcast.ConfigBroadcastReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.common.base.mirror.c0;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.system.R;
import net.easyconn.carman.system.fragment.DebugFragment;
import net.easyconn.carman.system.view.DebugAppDpiItem;
import net.easyconn.carman.system.view.DebugCheckedItem;
import net.easyconn.carman.system.view.DebugVMItem;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class DebugFragment extends BaseFragment {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static boolean f57351u0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private DebugCheckedItem f57352f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private DebugCheckedItem f57353g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private DebugCheckedItem f57354h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private DebugCheckedItem f57355i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private DebugCheckedItem f57356j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private DebugCheckedItem f57357k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private DebugCheckedItem f57358l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private DebugCheckedItem f57359m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private DebugCheckedItem f57360n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private DebugCheckedItem f57361o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private DebugCheckedItem f57362p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private DebugCheckedItem f57363q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private DebugAppDpiItem f57364r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private DebugVMItem f57365s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Button f57366t0;

    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File[] f57367b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ boolean[] f57368f0;

        a(File[] fileArr, boolean[] zArr) {
            this.f57367b = fileArr;
            this.f57368f0 = zArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            dialogInterface.dismiss();
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            while (true) {
                File[] fileArr = this.f57367b;
                if (i8 >= fileArr.length) {
                    DebugFragment.this.f0((File[]) arrayList.toArray(new File[0]));
                    return;
                } else {
                    if (this.f57368f0[i8]) {
                        arrayList.add(fileArr[i8]);
                    }
                    i8++;
                }
            }
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File[] f57370b;

        b(File[] fileArr) {
            this.f57370b = fileArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            dialogInterface.dismiss();
            DebugFragment.this.f0(this.f57370b);
        }
    }

    class c implements DialogInterface.OnMultiChoiceClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f57372a;

        c(boolean[] zArr) {
            this.f57372a = zArr;
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i7, boolean z6) {
            this.f57372a[i7] = z6;
        }
    }

    class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File[] f57374b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ boolean[] f57375f0;

        d(File[] fileArr, boolean[] zArr) {
            this.f57374b = fileArr;
            this.f57375f0 = zArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            dialogInterface.dismiss();
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            while (true) {
                File[] fileArr = this.f57374b;
                if (i8 >= fileArr.length) {
                    DebugFragment.this.f0((File[]) arrayList.toArray(new File[0]));
                    return;
                } else {
                    if (this.f57375f0[i8]) {
                        arrayList.add(fileArr[i8]);
                    }
                    i8++;
                }
            }
        }
    }

    class e implements DialogInterface.OnMultiChoiceClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f57377a;

        e(boolean[] zArr) {
            this.f57377a = zArr;
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i7, boolean z6) {
            this.f57377a[i7] = z6;
        }
    }

    class f implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f2.d[] f57379b;

        f(f2.d[] dVarArr) {
            this.f57379b = dVarArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            f2.b.e().M(this.f57379b[((AlertDialog) dialogInterface).getListView().getCheckedItemPosition()]);
        }
    }

    class g implements c0 {
        g() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
            ((BaseFragment) DebugFragment.this).mActivity.onBackPressed();
        }
    }

    class h implements DebugCheckedItem.c {
        h() {
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void a() {
            if (DebugFragment.this.isAdded()) {
                DebugFragment.this.e0(FileStorageManager.getLogDir());
            }
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void b(boolean z6) {
            if (DebugFragment.this.isAdded()) {
                f2.b.e().X(z6);
            }
        }
    }

    class i implements DebugCheckedItem.c {
        i() {
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void a() {
            DebugFragment.this.e0(FileStorageManager.getH264Dir());
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void b(boolean z6) {
            f2.b.e().L(z6);
        }
    }

    class j implements DebugCheckedItem.c {
        j() {
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void a() {
            DebugFragment.this.g0();
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void b(boolean z6) {
            CarbitMapSDK.INSTANCE.setSaveNavigationRecorder(z6);
        }
    }

    class k implements DebugCheckedItem.c {
        k() {
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void b(boolean z6) {
            DebugFragment.f57351u0 = z6;
        }
    }

    class l implements DebugCheckedItem.c {
        l() {
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void b(boolean z6) {
            f2.b.e().R(z6);
        }
    }

    class m implements DebugCheckedItem.c {
        m() {
        }

        @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
        public void b(boolean z6) {
            f2.b.e().T(z6);
        }
    }

    class n implements DebugVMItem.b {

        class a implements i2.f {
            a() {
            }

            @Override // i2.f
            public void a(String str) {
                v.j(str);
                f2.b.e().V(str);
            }
        }

        n() {
        }

        @Override // net.easyconn.carman.system.view.DebugVMItem.b
        public void a() {
            ActivityBridge.getImpl().toQrFragment(DebugFragment.this.getSelfTag(), new a());
        }

        @Override // net.easyconn.carman.system.view.DebugVMItem.b
        public void b(boolean z6) {
            f2.b.e().a0(z6);
        }

        @Override // net.easyconn.carman.system.view.DebugVMItem.b
        public void c() {
            try {
                Intent intent = new Intent();
                intent.setAction("net.easyconn.carman.debug.page.vm");
                DebugFragment.this.startActivity(intent);
            } catch (Exception e7) {
                L.e(DebugFragment.this.getSelfTag(), e7.toString());
            }
        }
    }

    class o extends net.easyconn.carman.common.view.f {
        o() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            DebugFragment.this.h0();
        }
    }

    private void X(ArrayList arrayList, File file) {
        if (file == null) {
            return;
        }
        if (!file.isDirectory()) {
            arrayList.add(FileProvider.getUriForFile(this.mActivity.getApplicationContext(), this.mActivity.getPackageName() + ".fileprovider", file));
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            X(arrayList, file2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(boolean z6) {
        Intent intent = new Intent(ConfigBroadcastReceiver.BROADCAST_ACTION);
        intent.setPackage(this.f57355i0.getContext().getPackageName());
        intent.putExtra("fakeNavigation", z6);
        this.mActivity.sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z(boolean z6) {
        f2.b.e().W(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a0(boolean z6) {
        SpUtil.put(x.a(), "SP_APP_IS_NOT_FULL", Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b0(boolean z6) {
        SpUtil.put(x.a(), "SP_SUPPORT_GOOGLE_MAP", Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d0(boolean z6) {
        f2.b.e().K(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(File file) {
        L.e(getSelfTag(), "shareDir() logDir: " + file.getAbsolutePath());
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        String[] strArr = new String[fileArrListFiles.length];
        boolean[] zArr = new boolean[fileArrListFiles.length];
        for (int i7 = 0; i7 < fileArrListFiles.length; i7++) {
            strArr[i7] = fileArrListFiles[i7].getName();
        }
        new AlertDialog.Builder(this.mActivity).setTitle("分享日志").setMultiChoiceItems(strArr, zArr, new c(zArr)).setNegativeButton("分享全部", new b(fileArrListFiles)).setPositiveButton("确定", new a(fileArrListFiles, zArr)).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(File[] fileArr) {
        if (fileArr == null || fileArr.length <= 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.addCategory("android.intent.category.DEFAULT");
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (File file : fileArr) {
            X(arrayList, file);
        }
        intent.setType("*/*");
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.addFlags(1);
        if (!isAdded()) {
            L.e(getSelfTag(), "fragment is not added to its activity");
            return;
        }
        startActivity(Intent.createChooser(intent, "分享"));
        Iterator<? extends Parcelable> it = arrayList.iterator();
        while (it.hasNext()) {
            L.d(getSelfTag(), "share log: " + ((Uri) it.next()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0() {
        File[] fileArrListFiles;
        if (getContext() == null) {
            return;
        }
        File file = new File(getContext().getExternalFilesDir(null).getAbsolutePath() + "/history");
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            String[] strArr = new String[fileArrListFiles.length];
            boolean[] zArr = new boolean[fileArrListFiles.length];
            for (int i7 = 0; i7 < fileArrListFiles.length; i7++) {
                strArr[i7] = fileArrListFiles[i7].getName();
            }
            new AlertDialog.Builder(this.mActivity).setTitle("分享导航数据").setMultiChoiceItems(strArr, zArr, new e(zArr)).setPositiveButton("确定", new d(fileArrListFiles, zArr)).create().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        f2.d dVarF = f2.b.e().f();
        f2.d[] dVarArrValues = f2.d.values();
        String[] strArr = new String[dVarArrValues.length];
        int i7 = 0;
        for (int i8 = 0; i8 < dVarArrValues.length; i8++) {
            f2.d dVar = dVarArrValues[i8];
            strArr[i8] = dVar.f();
            if (dVar == dVarF) {
                i7 = i8;
            }
        }
        new AlertDialog.Builder(this.mActivity).setTitle("切换环境（重启后生效）").setSingleChoiceItems(strArr, i7, (DialogInterface.OnClickListener) null).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("确定", new f(dVarArrValues)).create().show();
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "DebugFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f57352f0.setChecked(f2.b.e().C());
        this.f57352f0.setOnActionListener(new h());
        this.f57354h0.setChecked(f2.b.e().t());
        this.f57354h0.setOnActionListener(new i());
        this.f57355i0.setVisibility(0);
        if (MapBoxNaviBridge.getInstance().enableMapBox()) {
            this.f57355i0.setChecked(CarbitMapSDK.INSTANCE.getFakeNavigation());
            this.f57355i0.setOnActionListener(new DebugCheckedItem.c() { // from class: u4.a
                @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
                public final void b(boolean z6) {
                    this.f60343a.Y(z6);
                }
            });
        }
        if (MapBoxNaviBridge.getInstance().enableMapBox()) {
            this.f57356j0.setChecked(CarbitMapSDK.INSTANCE.getSaveNavigationRecorder());
            this.f57356j0.setOnActionListener(new j());
        }
        this.f57357k0.setChecked(f57351u0);
        this.f57357k0.setOnActionListener(new k());
        this.f57353g0.setChecked(f2.b.e().d0());
        this.f57353g0.setOnActionListener(new l());
        this.f57361o0.setChecked(f2.b.e().x());
        this.f57361o0.setOnActionListener(new m());
        this.f57365s0.setOnActionListener(new n());
        this.f57366t0.setOnClickListener(new o());
        this.f57358l0.setOnActionListener(new DebugCheckedItem.c() { // from class: u4.b
            @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
            public final void b(boolean z6) {
                DebugFragment.Z(z6);
            }
        });
        this.f57359m0.setOnActionListener(new DebugCheckedItem.c() { // from class: u4.c
            @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
            public final void b(boolean z6) {
                DebugFragment.a0(z6);
            }
        });
        this.f57362p0.setOnActionListener(new DebugCheckedItem.c() { // from class: u4.d
            @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
            public final void b(boolean z6) {
                DebugFragment.b0(z6);
            }
        });
        this.f57363q0.setOnActionListener(new DebugCheckedItem.c() { // from class: u4.e
            @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
            public final void b(boolean z6) {
                MapHelper.isOpenGoogleTime = z6;
            }
        });
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_debug, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((LayerStandardTitleView) view.findViewById(R.id.title_view)).setOnTitleBackClickListener(new g());
        DebugCheckedItem debugCheckedItem = (DebugCheckedItem) view.findViewById(R.id.item_app_log);
        this.f57352f0 = debugCheckedItem;
        debugCheckedItem.p("App日志", "勾选写入文件，点击分享");
        DebugCheckedItem debugCheckedItem2 = (DebugCheckedItem) view.findViewById(R.id.item_show_encode_fps);
        this.f57353g0 = debugCheckedItem2;
        debugCheckedItem2.p("显示手机端编码帧率", "勾选显示，下次投屏生效");
        DebugCheckedItem debugCheckedItem3 = (DebugCheckedItem) view.findViewById(R.id.item_save_h264);
        this.f57354h0 = debugCheckedItem3;
        debugCheckedItem3.p("保存H264数据", "勾选写入文件，点击分享");
        DebugCheckedItem debugCheckedItem4 = (DebugCheckedItem) view.findViewById(R.id.item_simulation_navi);
        this.f57355i0 = debugCheckedItem4;
        debugCheckedItem4.p("模拟导航", "重启APP生效");
        DebugCheckedItem debugCheckedItem5 = (DebugCheckedItem) view.findViewById(R.id.item_save_navigation_record);
        this.f57356j0 = debugCheckedItem5;
        debugCheckedItem5.p("开启导航路线记录", "重启APP失效");
        DebugCheckedItem debugCheckedItem6 = (DebugCheckedItem) view.findViewById(R.id.item_show_hud_icon);
        this.f57357k0 = debugCheckedItem6;
        debugCheckedItem6.p("显示HUD信息", "");
        DebugCheckedItem debugCheckedItem7 = (DebugCheckedItem) view.findViewById(R.id.item_show_split_mirror);
        this.f57361o0 = debugCheckedItem7;
        debugCheckedItem7.p("使用叠加镜像", "");
        DebugVMItem debugVMItem = (DebugVMItem) view.findViewById(R.id.item_pxsj_info);
        this.f57365s0 = debugVMItem;
        debugVMItem.setChecked(f2.b.e().F());
        this.f57365s0.setLocalRomInfo(f2.b.e().j());
        this.f57366t0 = (Button) view.findViewById(R.id.select_environment);
        DebugCheckedItem debugCheckedItem8 = (DebugCheckedItem) view.findViewById(R.id.item_aoa_log);
        this.f57358l0 = debugCheckedItem8;
        debugCheckedItem8.setChecked(f2.b.e().A());
        this.f57358l0.p("AOA日志（重启后生效）", "");
        DebugCheckedItem debugCheckedItem9 = (DebugCheckedItem) view.findViewById(R.id.item_vm2_full_app);
        this.f57359m0 = debugCheckedItem9;
        debugCheckedItem9.setChecked(SpUtil.getBoolean(x.a(), "SP_APP_IS_NOT_FULL", false));
        this.f57359m0.p("VM2.0全放开", "重启生效");
        DebugCheckedItem debugCheckedItem10 = (DebugCheckedItem) view.findViewById(R.id.item_support_google);
        this.f57362p0 = debugCheckedItem10;
        debugCheckedItem10.setChecked(SpUtil.getBoolean(x.a(), "SP_SUPPORT_GOOGLE_MAP", false));
        this.f57362p0.p("支持Google地图", "开启后重新互联");
        DebugCheckedItem debugCheckedItem11 = (DebugCheckedItem) view.findViewById(R.id.item_open_time_ingoogle);
        this.f57363q0 = debugCheckedItem11;
        debugCheckedItem11.setChecked(MapHelper.isOpenGoogleTime);
        this.f57363q0.p("打开jpeg地图时间戳", "");
        DebugCheckedItem debugCheckedItem12 = (DebugCheckedItem) view.findViewById(R.id.item_bluetooth_pair);
        this.f57360n0 = debugCheckedItem12;
        debugCheckedItem12.setChecked(f2.b.e().p());
        this.f57360n0.p("关闭蓝牙连接提示", "");
        this.f57360n0.setOnActionListener(new DebugCheckedItem.c() { // from class: u4.f
            @Override // net.easyconn.carman.system.view.DebugCheckedItem.c
            public final void b(boolean z6) {
                DebugFragment.d0(z6);
            }
        });
        DebugAppDpiItem debugAppDpiItem = (DebugAppDpiItem) view.findViewById(R.id.item_debug_app_dpi);
        this.f57364r0 = debugAppDpiItem;
        debugAppDpiItem.setDpi(SpUtil.getInt(x.a(), "SP_DPI", 0));
    }
}
