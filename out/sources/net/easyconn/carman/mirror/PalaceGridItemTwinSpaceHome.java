package net.easyconn.carman.mirror;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.RedDotManager;
import net.easyconn.carman.utils.RedDotStorage;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemTwinSpaceHome extends PalaceGridVIPItem {
    public static String KEY_TWIN_SPACE = "twinSpace";
    private static final String TAG = "PalaceGridItemTwinSpaceHome";

    @NonNull
    private final VMBridge.VmMessageCallback mMessageCallback;

    @Nullable
    private RedDotManager.OnRedDotVisibilityListener mRedDotVisibilityListener;

    @NonNull
    private final VMBridge.VmRomDownloadListener mVmRomDownloadListener;

    class a implements RedDotManager.OnRedDotVisibilityListener {
        a() {
        }

        @Override // net.easyconn.carman.utils.RedDotManager.OnRedDotVisibilityListener
        public void onCheckVisibility(RedDotStorage redDotStorage) {
            if (redDotStorage.showTwinSpace()) {
                PalaceGridItemTwinSpaceHome.this.setNewSubscript(R.drawable.theme_ivi_home_ic_new_subscript);
            } else {
                PalaceGridItemTwinSpaceHome.this.setNewSubscript((Drawable) null);
                RedDotManager.getInstance().removeOnRedDotVisibilityListener(this);
            }
        }
    }

    class b extends VMBridge.VmRomDownloadListener {
        b() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void completed(VMBridge.VmRomInfoBean vmRomInfoBean) {
            PalaceGridItemTwinSpaceHome.this.setProgress(0.0f, (byte) -3);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void error(VMBridge.VmRomInfoBean vmRomInfoBean, int i7) {
            PalaceGridItemTwinSpaceHome.this.setProgress(VmFlowManager.K().G(vmRomInfoBean) * 100.0f, (byte) -1);
            if (VMBridge.VmRomDownloadListener.ERROR_DOWNLOAD_EXCEPTION_OUT_OF_SPACE == i7) {
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.download_vm_check_storage_tips);
            } else {
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.down_load_net_exception);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void onProgress(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            PalaceGridItemTwinSpaceHome.this.setProgress((int) ((i7 / i8) * 100.0f), (byte) 3);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void paused(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            PalaceGridItemTwinSpaceHome.this.setProgress((int) ((i7 / i8) * 100.0f), (byte) -2);
        }
    }

    class c extends VMBridge.VmMessageCallback {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            PalaceGridItemTwinSpaceHome.this.setVmInstallState(VMBridge.StartVmStep.Running, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            PalaceGridItemTwinSpaceHome.this.setVmInstallState(VMBridge.StartVmStep.Running, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            PalaceGridItemTwinSpaceHome.this.setVmInstallState(VMBridge.StartVmStep.Running, 0);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public String TAG() {
            return PalaceGridItemTwinSpaceHome.TAG;
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onBootCompleted() {
            super.onBootCompleted();
            L.d(TAG(), "onBootCompleted");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.s1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56006b.d();
                }
            });
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onStartVmError(VMBridge.StartVmStep startVmStep, int i7, String str) {
            super.onStartVmError(startVmStep, i7, str);
            L.d(TAG(), "onStartVmError step:" + startVmStep + " , error=" + i7 + " ,message=" + str);
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.t1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56009b.e();
                }
            });
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onStartVmProgress(VMBridge.StartVmStep startVmStep, int i7) {
            super.onStartVmProgress(startVmStep, i7);
            L.d(TAG(), "onStartVmProgress step:" + startVmStep + " , progress=" + i7);
            PalaceGridItemTwinSpaceHome.this.setVmInstallState(startVmStep, i7);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onVmShutDown() {
            super.onVmShutDown();
            L.d(TAG(), "onVmShutDown");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.r1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56001b.f();
                }
            });
        }
    }

    public PalaceGridItemTwinSpaceHome(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
        this.mVmRomDownloadListener = new b();
        this.mMessageCallback = new c();
    }

    private void checkAddRedDotListener() {
        if (RedDotManager.getStorage().showTwinSpace()) {
            this.mRedDotVisibilityListener = new a();
            RedDotManager.getInstance().addOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
        }
    }

    private void checkRemoveRedDotListener() {
        if (this.mRedDotVisibilityListener != null) {
            RedDotManager.getInstance().removeOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        VMBridge.VmRomInfoBean vmRomInfoBeanC = net.easyconn.carman.mirror.vm.d.d().c();
        if (vmRomInfoBeanC == null) {
            L.e(TAG, "getToUpdateRomInfo romInfoBean is null");
            return;
        }
        byte bI = VmFlowManager.K().I(vmRomInfoBeanC);
        float fG = VmFlowManager.K().G(vmRomInfoBeanC);
        L.d(TAG, "onCreate: status: " + ((int) bI) + ", progress: " + fG);
        setProgress(fG * 100.0f, bI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setProgress$1(float f7, byte b7) {
        L.d(TAG, "setProgress progress=" + f7 + " status=" + ((int) b7));
        int i7 = (int) f7;
        if (b7 > 0) {
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_installing_);
            setProgress(i7);
            return;
        }
        if (b7 == -2 || b7 == -1) {
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_download_paused_);
            setProgress(i7);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.PAUSE);
            return;
        }
        if (b7 == -3) {
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_installing_);
            setProgress(100);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
        } else {
            if (b7 != 0) {
                L.e(TAG, "download error: " + ((int) b7));
                return;
            }
            if (!VMBridge.getImpl().isRomNotInstalled()) {
                L.d(TAG, "ROM installed");
            } else {
                L.d(TAG, "ready download");
                setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVmInstallState(VMBridge.StartVmStep startVmStep, int i7) {
        L.d(TAG, "setVmInstallState  step:" + startVmStep);
        if (VMBridge.StartVmStep.Install == startVmStep) {
            if (i7 == 100) {
                setTitle(this.palaceGrid.f58537b);
            } else {
                setTitle(net.easyconn.carman.common.R.string.vm_app_manager_installing_);
            }
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
            return;
        }
        if (VMBridge.StartVmStep.Launch == startVmStep) {
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_starting_);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
        } else if (VMBridge.StartVmStep.Running == startVmStep) {
            setTitle(this.palaceGrid.f58537b);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
        }
    }

    @Override // net.easyconn.carman.mirror.PalaceGridVIPItem, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        checkAddRedDotListener();
        net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.q1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55996b.lambda$onCreate$0();
            }
        }, 0L);
        if (VMBridge.getImpl().isRomInstalling()) {
            setVmInstallState(VMBridge.StartVmStep.Install, 0);
        } else if (VMBridge.getImpl().isRunning()) {
            setVmInstallState(VMBridge.StartVmStep.Running, 0);
        }
        VmFlowManager.K().u(this.mVmRomDownloadListener);
        VmFlowManager.K().t(this.mMessageCallback);
    }

    @Override // net.easyconn.carman.mirror.PalaceGridVIPItem, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
        checkRemoveRedDotListener();
        VmFlowManager.K().i0(this.mVmRomDownloadListener);
        VmFlowManager.K().h0(this.mMessageCallback);
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        RedDotManager.getStorage().dismissTwinSpace();
        v3.q.V(getContext());
        return false;
    }

    public void setProgress(final float f7, final byte b7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.p1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55989b.lambda$setProgress$1(f7, b7);
            }
        });
    }
}
