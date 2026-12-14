package net.easyconn.carman.view;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.TextUtilsCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.mirror.vm.VmNoticeDialog;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes8.dex */
public class TwinSpaceDownloadView extends ConstraintLayout {
    private VMBridge.StartVmStep A0;
    private byte B0;
    private boolean C0;
    private boolean D0;
    private boolean E0;
    private g F0;
    private final String G0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f58133b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ViewGroup f58134f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ViewGroup f58135g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ViewGroup f58136h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f58137i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f58138j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f58139k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f58140l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f58141m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f58142n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TextView f58143o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f58144p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private TextView f58145q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private ImageView f58146r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private ImageView f58147s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private ImageView f58148t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ViewPager f58149u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private PagerAdapter f58150v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private List f58151w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final DarkIndicatorView f58152x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f58153y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f58154z0;

    public class GuidePageChangeListener implements ViewPager.OnPageChangeListener {
        public GuidePageChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i7) {
            L.d("TwinSpaceDownloadView", "onPageScrollStateChanged:" + i7);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i7, float f7, int i8) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i7) {
            L.d("TwinSpaceDownloadView", "onPageSelected:" + i7);
            TwinSpaceDownloadView.this.f58152x0.createIndicators(TwinSpaceDownloadView.this.f58151w0.size(), i7 % TwinSpaceDownloadView.this.f58151w0.size());
        }
    }

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(View view) {
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "IS_FIRST_START_VM", Boolean.FALSE);
            TwinSpaceDownloadView.this.G();
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (!SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "IS_FIRST_START_VM", true)) {
                TwinSpaceDownloadView.this.G();
                return;
            }
            VmNoticeDialog vmNoticeDialog = (VmNoticeDialog) net.easyconn.carman.common.base.mirror.d.d(VmNoticeDialog.class);
            vmNoticeDialog.setOnOkClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.u1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f58385b.b(view2);
                }
            });
            vmNoticeDialog.show();
        }
    }

    class b extends PagerAdapter {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private List f58157f0 = new ArrayList();

        b() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
            View view = (View) obj;
            viewGroup.removeView(view);
            this.f58157f0.add(view);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return Integer.MAX_VALUE;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i7) {
            int size = i7 % TwinSpaceDownloadView.this.f58151w0.size();
            View viewInflate = this.f58157f0.isEmpty() ? LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_vm_download_introduce1, viewGroup, false) : (View) this.f58157f0.remove(0);
            ((ImageView) viewInflate.findViewById(R.id.riv_image)).setImageResource(((Integer) TwinSpaceDownloadView.this.f58151w0.get(size)).intValue());
            viewGroup.addView(viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            L.d("TwinSpaceDownloadView", "onGlobalLayout");
            TwinSpaceDownloadView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            TwinSpaceDownloadView.this.D();
            VMBridge.VmRomInfoBean vmRomInfoBeanC = net.easyconn.carman.mirror.vm.d.d().c();
            if (vmRomInfoBeanC == null) {
                return;
            }
            int i7 = vmRomInfoBeanC.totalBytes;
            if (!TwinSpaceDownloadView.this.C0) {
                if (TwinSpaceDownloadView.this.D0) {
                    TwinSpaceDownloadView twinSpaceDownloadView = TwinSpaceDownloadView.this;
                    twinSpaceDownloadView.L((int) (i7 * (twinSpaceDownloadView.getRomInstallProgress() / 100.0f)), i7);
                    return;
                }
                return;
            }
            byte bI = VmFlowManager.K().I(vmRomInfoBeanC);
            L.d("TwinSpaceDownloadView", "onGlobalLayout, mIsDowdloading = true, romDownloadStatus = " + ((int) bI));
            TwinSpaceDownloadView.this.K(VmFlowManager.K().O(vmRomInfoBeanC), i7, bI);
        }
    }

    class d extends MirrorStandardDialog.d {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b() {
            VmFlowManager.K().S();
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.view.v1
                @Override // java.lang.Runnable
                public final void run() {
                    TwinSpaceDownloadView.d.b();
                }
            });
        }
    }

    class e extends VMBridge.UpdateRomCallback {
        e() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.UpdateRomCallback
        public void toUpdateRomInfo(VMBridge.VmRomInfoBean vmRomInfoBean) {
            if (vmRomInfoBean == null) {
                L.w("TwinSpaceDownloadView", "get rom download url failed!!");
                return;
            }
            if (VmFlowManager.K().I(vmRomInfoBean) > 0) {
                L.d("TwinSpaceDownloadView", "startRomDownload: 点击暂停下载");
                TwinSpaceDownloadView.this.setDownloadState(true);
                TwinSpaceDownloadView.this.K(VmFlowManager.K().O(vmRomInfoBean), VmFlowManager.K().Q(vmRomInfoBean), (byte) -2);
                VmFlowManager.K().e0();
                return;
            }
            if (net.easyconn.carman.mirror.vm.c0.l0().E0()) {
                net.easyconn.carman.common.base.mirror.v.g(TwinSpaceDownloadView.this.getContext(), net.easyconn.carman.common.R.string.download_vm_check_storage_tips, 3000);
                return;
            }
            L.d("TwinSpaceDownloadView", "startRomDownload: 开始下载");
            TwinSpaceDownloadView.this.setDownloadState(true);
            TwinSpaceDownloadView.this.K(VmFlowManager.K().O(vmRomInfoBean), VmFlowManager.K().Q(vmRomInfoBean), (byte) 3);
            VmFlowManager.K().o0(1000);
            VmFlowManager.K().r0(vmRomInfoBean);
            SpUtil.put(TwinSpaceDownloadView.this.getContext(), "IS_FIRST_DOWNLOAD_VM", Boolean.FALSE);
            VMBridge.getImpl().loadSupportVmSwitch("refresh");
        }
    }

    class f extends VMBridge.UpdateRomCallback {
        f() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.UpdateRomCallback
        public void toUpdateRomInfo(VMBridge.VmRomInfoBean vmRomInfoBean) {
            if (vmRomInfoBean == null) {
                TwinSpaceDownloadView.this.f58153y0 = 0;
                L.e("TwinSpaceDownloadView", "getRomDownloadState: getToUpdateRomInfo ->romInfoBean is null");
            } else {
                TwinSpaceDownloadView.this.f58153y0 = vmRomInfoBean.totalBytes;
                TwinSpaceDownloadView twinSpaceDownloadView = TwinSpaceDownloadView.this;
                twinSpaceDownloadView.setRomInfo(twinSpaceDownloadView.f58153y0);
            }
            byte bI = VmFlowManager.K().I(vmRomInfoBean);
            int iO = VmFlowManager.K().O(vmRomInfoBean);
            TwinSpaceDownloadView twinSpaceDownloadView2 = TwinSpaceDownloadView.this;
            twinSpaceDownloadView2.K(iO, twinSpaceDownloadView2.f58153y0, bI);
        }
    }

    private static class g extends WeakReferenceHandler {
        public g(TwinSpaceDownloadView twinSpaceDownloadView) {
            super(twinSpaceDownloadView, Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            TwinSpaceDownloadView twinSpaceDownloadView = (TwinSpaceDownloadView) this.mWeakReferenceInstance.get();
            if (twinSpaceDownloadView != null) {
                twinSpaceDownloadView.F();
            }
        }
    }

    public TwinSpaceDownloadView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        L.d("TwinSpaceDownloadView", "init");
        boolean zX = VmFlowManager.K().X();
        boolean zW = VmFlowManager.K().W();
        boolean zU = VmFlowManager.K().U();
        L.d("TwinSpaceDownloadView", "isRomInstalling=" + zX + " ,isRomInstalled=" + zW + " ,isBootCompleted=" + zU);
        if (E()) {
            setInitState(false);
            getRomDownloadState();
        } else if (!zW || zX) {
            setInitState(true);
            getRomInstallState();
        } else {
            if (zU) {
                return;
            }
            setBootingState(true);
            this.f58145q0.setText(net.easyconn.carman.common.R.string.vm_install_ok);
        }
    }

    public static boolean E() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "IS_FIRST_DOWNLOAD_VM", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        ViewPager viewPager = this.f58149u0;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
        g gVar = this.F0;
        if (gVar != null) {
            gVar.sendEmptyMessageDelayed(0, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        boolean zW = VmFlowManager.K().W();
        boolean zV = VmFlowManager.K().V();
        L.d("TwinSpaceDownloadView", "isRomInstalled=" + zW + " isRomExist=" + zV);
        if (!zW || !zV) {
            M();
            return;
        }
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setTitle("");
            mirrorStandardDialog.setContent(net.easyconn.carman.common.R.string.vm_rom_update_label);
            mirrorStandardDialog.setEnterText(net.easyconn.carman.common.R.string.vm_rom_reboot);
            mirrorStandardDialog.setCancelText(net.easyconn.carman.common.R.string.ec_usb_cancel);
            mirrorStandardDialog.setCanceledOnTouchOutside(false);
            mirrorStandardDialog.setActionListener(new d());
            mirrorStandardDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(int i7, int i8, byte b7) {
        this.A0 = VMBridge.StartVmStep.DownloadOnline;
        this.B0 = b7;
        if (i8 <= 0) {
            return;
        }
        float f7 = i7;
        int i9 = (int) (0.9f * f7);
        this.f58154z0 = i9;
        this.f58153y0 = i8;
        float f8 = i8;
        float f9 = (i9 * 1.0f) / f8;
        L.d("TwinSpaceDownloadView", "setDownloadProgress: progress=" + f9 + " status=" + ((int) b7));
        if (b7 > 0) {
            this.f58142n0.setText(net.easyconn.carman.common.R.string.download_button_pause);
            this.f58147s0.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_music_player_ic_pause);
            this.f58147s0.setVisibility(0);
            String str = String.format(" %s%%(%s/%s)", String.format("%.1f", Float.valueOf((f7 * 100.0f) / f8)), net.easyconn.carman.mirror.vm.e.c(i7), net.easyconn.carman.mirror.vm.e.c(this.f58153y0));
            this.f58145q0.setText(getResources().getString(net.easyconn.carman.common.R.string.vm_install_progress) + str + getResources().getString(net.easyconn.carman.common.R.string.vm_install_progress_wait));
        } else if (b7 == -2 || b7 == -1) {
            this.f58142n0.setText(net.easyconn.carman.common.R.string.download_button_continue);
            this.f58147s0.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_music_player_ic_play);
            this.f58147s0.setVisibility(0);
            this.f58145q0.setText(net.easyconn.carman.common.R.string.vm_app_manager_download_paused_);
        } else if (b7 == -3) {
            this.f58135g0.setVisibility(4);
            this.f58143o0.setVisibility(0);
            String str2 = String.format(" %s%%(%s/%s)", String.format("%.1f", Float.valueOf((f7 * 100.0f) / f8)), net.easyconn.carman.mirror.vm.e.c(i7), net.easyconn.carman.mirror.vm.e.c(this.f58153y0));
            this.f58145q0.setText(getResources().getString(net.easyconn.carman.common.R.string.vm_install_progress) + str2 + getResources().getString(net.easyconn.carman.common.R.string.vm_install_progress_wait));
        } else if (b7 == 0) {
            L.d("TwinSpaceDownloadView", "setDownloadProgress: ready download: isRomNotDownloaded()=" + VmFlowManager.K().Y() + " isRomInstalled()=" + VmFlowManager.K().W() + " isRomExist()=" + VmFlowManager.K().V());
        } else {
            L.e("TwinSpaceDownloadView", "setDownloadProgress: setDownloadProgress: download error: " + ((int) b7));
        }
        int width = this.f58134f0.getWidth();
        float f10 = width;
        int i10 = (int) (f9 * f10);
        L.d("TwinSpaceDownloadView", "progressWidth=" + width + " progressForegroundWidth=" + i10);
        ViewGroup.LayoutParams layoutParams = this.f58138j0.getLayoutParams();
        layoutParams.width = i10 == 0 ? 1 : i10;
        this.f58138j0.setLayoutParams(layoutParams);
        this.f58138j0.invalidate();
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            ImageView imageView = this.f58148t0;
            imageView.setX((f10 - (i10 - ((imageView.getWidth() * 41.0f) / 50.0f))) - this.f58148t0.getWidth());
        } else {
            ImageView imageView2 = this.f58148t0;
            imageView2.setX(i10 - ((imageView2.getWidth() * 41.0f) / 50.0f));
        }
        this.f58148t0.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(int i7, int i8) {
        this.A0 = VMBridge.StartVmStep.Install;
        if (i8 <= 0) {
            return;
        }
        int i9 = (int) ((this.f58153y0 * 0.9f) + (i7 * 0.1f));
        this.f58154z0 = i9;
        float f7 = (i9 * 1.0f) / i8;
        L.d("TwinSpaceDownloadView", "setInstallProgress: progress=" + f7);
        String str = String.format(" %s%%(%s/%s)", "100", net.easyconn.carman.mirror.vm.e.c(this.f58153y0), net.easyconn.carman.mirror.vm.e.c(this.f58153y0));
        this.f58145q0.setText(getResources().getString(net.easyconn.carman.common.R.string.vm_install_progress) + str + getResources().getString(net.easyconn.carman.common.R.string.vm_install_progress_wait));
        int width = this.f58134f0.getWidth();
        float f8 = (float) width;
        int i10 = (int) (f7 * f8);
        L.d("TwinSpaceDownloadView", "setInstallProgress: progressWidth=" + width + " progressForegroundWidth=" + i10);
        ViewGroup.LayoutParams layoutParams = this.f58138j0.getLayoutParams();
        layoutParams.width = i10 == 0 ? 1 : i10;
        this.f58138j0.setLayoutParams(layoutParams);
        this.f58138j0.invalidate();
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            ImageView imageView = this.f58148t0;
            imageView.setX((f8 - (i10 - ((imageView.getWidth() * 41.0f) / 50.0f))) - this.f58148t0.getWidth());
        } else {
            ImageView imageView2 = this.f58148t0;
            imageView2.setX(i10 - ((imageView2.getWidth() * 41.0f) / 50.0f));
        }
        this.f58148t0.invalidate();
    }

    private void getRomDownloadState() {
        L.d("TwinSpaceDownloadView", "getRomDownloadState:");
        VmFlowManager.K().P(new f());
    }

    private void getRomInstallState() {
        if (VmFlowManager.K().W() && !VmFlowManager.K().X()) {
            L.d("TwinSpaceDownloadView", "getRomInstallState: 开机中");
            setBootingState(true);
            this.f58145q0.setText(net.easyconn.carman.common.R.string.vm_install_ok);
            return;
        }
        if (VMBridge.getImpl().isRomInstalling()) {
            VMBridge.VmRomInfoBean vmRomInfoBeanG = net.easyconn.carman.mirror.vm.d.d().g();
            if (vmRomInfoBeanG == null) {
                this.f58153y0 = 0;
                L.e("TwinSpaceDownloadView", "getSavedDownloadedRomInfo ->romInfoBean is null");
            } else {
                int i7 = vmRomInfoBeanG.totalBytes;
                this.f58153y0 = i7;
                setRomInfo(i7);
                L.d("TwinSpaceDownloadView", "getRomInstallState: 安装中 mRomSize=" + this.f58153y0);
            }
            setInstallState(true);
            return;
        }
        L.d("TwinSpaceDownloadView", "getRomInstallState: 首次ROM下载中");
        VMBridge.VmRomInfoBean vmRomInfoBeanC = net.easyconn.carman.mirror.vm.d.d().c();
        byte bI = VmFlowManager.K().I(vmRomInfoBeanC);
        if (vmRomInfoBeanC != null) {
            setRomInfo(vmRomInfoBeanC.totalBytes);
        }
        if (!VmFlowManager.K().Y() && VmFlowManager.K().V()) {
            L.d("TwinSpaceDownloadView", "getRomInstallState: 下载完成");
            this.f58142n0.setText(net.easyconn.carman.common.R.string.easyconn_download_titleover);
            this.f58147s0.setVisibility(8);
        }
        setDownloadState(true);
        K(VmFlowManager.K().O(vmRomInfoBeanC), VmFlowManager.K().Q(vmRomInfoBeanC), bI);
    }

    private void setBootingState(boolean z6) {
        if (!z6) {
            this.E0 = false;
            return;
        }
        if (this.E0) {
            return;
        }
        L.d("TwinSpaceDownloadView", "setBootingState: isLaunching=true");
        this.f58135g0.setVisibility(4);
        this.f58143o0.setVisibility(0);
        this.f58143o0.setText(net.easyconn.carman.common.R.string.vm_start_ing);
        this.f58134f0.setVisibility(0);
        this.f58136h0.setVisibility(0);
        this.E0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDownloadState(boolean z6) {
        if (!z6) {
            this.C0 = false;
            return;
        }
        if (this.C0) {
            return;
        }
        L.d("TwinSpaceDownloadView", "setDownloadState: isDowdloading=true");
        this.f58135g0.setVisibility(0);
        this.f58143o0.setVisibility(4);
        this.f58134f0.setVisibility(0);
        this.f58136h0.setVisibility(0);
        this.C0 = true;
    }

    private void setInitState(boolean z6) {
        L.d("TwinSpaceDownloadView", "setDownloadState: setInitState（） isShow:" + z6);
        this.f58135g0.setVisibility(0);
        this.f58142n0.setText(net.easyconn.carman.common.R.string.vm_install_start);
        this.f58143o0.setVisibility(4);
        this.f58134f0.setVisibility(z6 ? 0 : 8);
        this.f58136h0.setVisibility(z6 ? 0 : 8);
    }

    private void setInstallState(boolean z6) {
        if (!z6) {
            this.D0 = false;
            return;
        }
        if (this.D0) {
            return;
        }
        L.d("TwinSpaceDownloadView", "setInstallState: isInstalling=true");
        this.f58135g0.setVisibility(4);
        this.f58143o0.setVisibility(0);
        this.f58143o0.setText(net.easyconn.carman.common.R.string.vm_install_ing);
        this.f58134f0.setVisibility(0);
        this.f58136h0.setVisibility(0);
        this.D0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRomInfo(int i7) {
        this.f58144p0.setText(getContext().getString(net.easyconn.carman.common.R.string.vm_tips_install_rom_use_wifi_size).replace(getContext().getString(net.easyconn.carman.common.R.string.placeholder_app), net.easyconn.carman.mirror.vm.e.b(i7)));
    }

    public void B(VMBridge.VmRomInfoBean vmRomInfoBean) {
        setDownloadState(false);
        L.d("TwinSpaceDownloadView", "DownloadListener.completed isVmUpdate: false");
    }

    public void C(VMBridge.VmRomInfoBean vmRomInfoBean, int i7) {
        L.d("TwinSpaceDownloadView", "DownloadListener.error:" + i7);
        K(VmFlowManager.K().O(vmRomInfoBean), VmFlowManager.K().Q(vmRomInfoBean), (byte) -1);
        this.f58135g0.setVisibility(0);
        this.f58134f0.setVisibility(0);
        if (VMBridge.VmRomDownloadListener.ERROR_DOWNLOAD_EXCEPTION_OUT_OF_SPACE == i7) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.download_vm_check_storage_tips);
        } else {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.down_load_net_exception);
        }
        this.f58143o0.setVisibility(4);
    }

    public void H(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
        L.d("TwinSpaceDownloadView", "DownloadListener.onProgress: onProgress: soFarBytes=" + i7 + " totalBytes=" + i8);
        setDownloadState(true);
        K(i7, i8, (byte) 3);
    }

    public void I(VMBridge.StartVmStep startVmStep, int i7) {
        L.d("TwinSpaceDownloadView", "DownloadListener.onStartVmProgress: step=" + startVmStep + " progress=" + i7);
        if (startVmStep == VMBridge.StartVmStep.Install) {
            SpUtil.put(getContext(), "sp_rom_install_progress_key", Integer.valueOf(i7));
            setInstallState(i7 < 100);
            int i8 = this.f58153y0;
            L((int) (i8 * (i7 / 100.0f)), i8);
        } else if (startVmStep == VMBridge.StartVmStep.Launch) {
            SpUtil.remove(getContext(), "sp_rom_install_progress_key");
            setBootingState(i7 < 100);
            this.f58145q0.setText(net.easyconn.carman.common.R.string.vm_install_ok);
        }
        this.f58135g0.setVisibility(4);
        this.f58143o0.setVisibility(0);
    }

    public void J(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
        L.d("TwinSpaceDownloadView", "DownloadListener.paused: soFarBytes=" + i7 + " totalBytes=" + i8);
        setDownloadState(true);
        K(i7, i8, (byte) -2);
    }

    public void M() {
        L.d("TwinSpaceDownloadView", "startRomDownload");
        if (!NetUtils.isOpenNetWork(getContext())) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.stander_network_avoid);
        } else {
            this.f58136h0.setVisibility(0);
            VmFlowManager.K().P(new e());
        }
    }

    public int getLayoutId() {
        if (OrientationManager.get().isPort(getContext())) {
            L.d("TwinSpaceDownloadView", "isLand:false");
            return net.easyconn.carman.ec.R.layout.view_twin_space_download;
        }
        if (OrientationManager.get().getMirrorRatio() > 2.0f) {
            L.d("TwinSpaceDownloadView", "isLand:true, Ratio > 2.0");
            return net.easyconn.carman.ec.R.layout.view_twin_space_download_land;
        }
        L.d("TwinSpaceDownloadView", "isLand:true, Ratio <= 2.0");
        return net.easyconn.carman.ec.R.layout.view_twin_space_download_land;
    }

    public int getRomInstallProgress() {
        return SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "sp_rom_install_progress_key", 0);
    }

    public void onDestroy() {
        g gVar = this.F0;
        if (gVar != null) {
            gVar.removeCallbacksAndMessages(null);
            this.F0 = null;
        }
    }

    public TwinSpaceDownloadView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwinSpaceDownloadView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public TwinSpaceDownloadView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f58151w0 = new ArrayList();
        this.f58153y0 = 0;
        this.f58154z0 = 0;
        this.A0 = VMBridge.StartVmStep.UnKonw;
        this.B0 = (byte) 0;
        this.C0 = false;
        this.D0 = false;
        this.E0 = false;
        this.G0 = " %s%%(%s/%s)";
        View.inflate(context, getLayoutId(), this);
        ViewGroup viewGroup = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.cl_root);
        this.f58133b = viewGroup;
        TranslucentStatusUtil.applyStatusBarPadding(viewGroup);
        this.f58146r0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_vm_image_bg);
        this.f58149u0 = (ViewPager) findViewById(net.easyconn.carman.ec.R.id.view_pager);
        DarkIndicatorView darkIndicatorView = (DarkIndicatorView) findViewById(net.easyconn.carman.ec.R.id.indicator_view);
        this.f58152x0 = darkIndicatorView;
        darkIndicatorView.setColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_page_l_inverse), getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_page_r_inverse));
        this.f58139k0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_introduce_step1);
        this.f58140l0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_introduce_step2);
        this.f58141m0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_introduce_step3);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.cl_download_button);
        this.f58135g0 = viewGroup2;
        OutlineProvider.clipRoundRect((View) viewGroup2, net.easyconn.carman.theme.dark.R.dimen.r_3);
        this.f58142n0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_download);
        ImageView imageView = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_download_icon);
        this.f58147s0 = imageView;
        imageView.setVisibility(8);
        TextView textView = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_loading);
        this.f58143o0 = textView;
        OutlineProvider.clipRoundRect((View) textView, net.easyconn.carman.theme.dark.R.dimen.r_3);
        this.f58144p0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_use_wifi);
        this.f58134f0 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.cl_progress);
        this.f58137i0 = findViewById(net.easyconn.carman.ec.R.id.view_progress_background);
        this.f58138j0 = findViewById(net.easyconn.carman.ec.R.id.view_progress_foreground);
        this.f58148t0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_progress);
        this.f58136h0 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.cl_state);
        this.f58145q0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_state);
        this.f58135g0.setOnClickListener(new a());
        this.f58149u0.addOnPageChangeListener(new GuidePageChangeListener());
        this.f58151w0.add(Integer.valueOf(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_download_img_application));
        this.f58151w0.add(Integer.valueOf(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_download_img_navigation));
        this.f58151w0.add(Integer.valueOf(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_download_img_music));
        b bVar = new b();
        this.f58150v0 = bVar;
        this.f58149u0.setAdapter(bVar);
        this.f58149u0.setOffscreenPageLimit(3);
        if (this.F0 == null) {
            g gVar = new g(this);
            this.F0 = gVar;
            gVar.sendEmptyMessageDelayed(0, 5000L);
        }
        this.f58149u0.setCurrentItem(1073741823 - (1073741823 % this.f58151w0.size()));
        darkIndicatorView.createIndicators(this.f58151w0.size(), 0);
        VMBridge.VmRomInfoBean vmRomInfoBeanC = net.easyconn.carman.mirror.vm.d.d().c();
        if (vmRomInfoBeanC != null) {
            setRomInfo(vmRomInfoBeanC.totalBytes);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new c());
    }
}
