package net.easyconn.carman.permission;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.PermissionBridge;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.PermissionRequestManager;

/* JADX INFO: loaded from: classes7.dex */
public class s extends net.easyconn.carman.common.base.mirror.b implements PermissionCheck.RequestResultListener, PermissionRequestManager.OnShowFrontListener {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static boolean f56453n0 = true;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static int f56454o0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f56455b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private o f56456f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ArrayList f56457g0 = new ArrayList();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ArrayList f56458h0 = new ArrayList();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final ArrayList f56459i0 = new ArrayList();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f56460j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f56461k0 = false;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f56462l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Runnable f56463m0 = new Runnable() { // from class: net.easyconn.carman.permission.q
        @Override // java.lang.Runnable
        public final void run() {
            this.f56452b.E();
        }
    };

    private void B(View view) {
        this.f56455b = (ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.checking_permission_root);
        this.f56456f0 = (o) view.findViewById(net.easyconn.carman.ec.R.id.csl_container);
        this.f56455b.setBackgroundColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_s));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        L.d(TAG(), "mRunnable run:");
        PermissionBridge.getImpl().onlySupportMirrorShowDialog("MirrorPermissionLayer onDestroy");
    }

    private void I() {
        z();
        this.f56456f0.setResources(this.f56458h0);
        L.d(TAG(), "displayPermissions = " + this.f56458h0 + ", requestPermissions = " + this.f56459i0);
    }

    private void z() {
        this.f56458h0.clear();
        for (e eVar : this.f56457g0) {
            e.a aVarF = eVar.f();
            if (aVarF == e.a.STATE_DENY) {
                this.f56459i0.add(eVar);
                this.f56458h0.add(eVar);
            } else if (aVarF == e.a.STATE_GRANT_AND_REQUEST) {
                this.f56459i0.add(eVar);
            }
        }
    }

    public void A(List list) {
        if (list == null) {
            L.e(TAG(), "setResultListener  checkingPermissions = null");
            return;
        }
        this.f56457g0.clear();
        this.f56457g0.addAll(list);
        L.d(TAG(), "initDataAndListener1 checkingPermissions = " + list);
    }

    public boolean D() {
        return this.f56461k0;
    }

    public void G() {
        this.f56456f0.onSwitchPosition();
    }

    public void H() {
        ArrayList<e> checkingPermissionList = PermissionRequestManager.getManager().getCheckingPermissionList();
        if (!checkingPermissionList.isEmpty()) {
            this.f56457g0.clear();
            this.f56457g0.addAll(checkingPermissionList);
            L.d(TAG(), "resetDisplay checkingPermissions = " + this.f56457g0);
        }
        I();
        this.f56456f0.setCurrentDisplayImg(0);
    }

    public void J() {
        L.ps(TAG(), "skipCallBackPermissionWhenPop");
        this.f56462l0 = true;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "MirrorPermissionLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        if (OpenMirrorAppBridge.getImpl().isFloatMirror() || z1.A().b()) {
            return net.easyconn.carman.ec.R.id.mirror_full_container;
        }
        return OrientationManager.get().isLand(getContext()) ? net.easyconn.carman.ec.R.id.mirror_permission_container : net.easyconn.carman.ec.R.id.mirror_full_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        b0 b0VarM = h0.k(getContext()).m();
        L.d(TAG(), "isFloatMirror = " + OpenMirrorAppBridge.getImpl().isFloatMirror() + ",supportFloatingMirror =" + b0VarM.U0());
        return (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) ? net.easyconn.carman.ec.R.layout.layer_float_mirror_permission : net.easyconn.carman.ec.R.layout.layer_mirror_permission;
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public boolean goneTop() {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        L.d(TAG(), "onBackPressed");
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        B(view);
        I();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        L.d(TAG(), "skipCallBackPermission = :" + this.f56462l0);
        if (!(net.easyconn.carman.common.base.mirror.h.f().k() instanceof s) && !this.f56462l0) {
            PermissionRequestManager.getManager().onPermissionResult(this.f56460j0);
            PermissionRequestManager.getManager().removeRequest(this);
        }
        net.easyconn.carman.j.o(this.f56463m0);
        net.easyconn.carman.j.q(this.f56463m0, 100L);
    }

    @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
    public void onReadyRequest(String[] strArr) {
        this.f56456f0.updateFrontDisplayTips();
    }

    @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
    public void onResult(boolean z6) {
        this.f56460j0 = z6;
        L.d(TAG(), "initPermission isRequestOk = " + z6);
        net.easyconn.carman.common.base.mirror.f fVarE = net.easyconn.carman.common.base.mirror.h.f().e(TAG());
        if (fVarE instanceof s) {
            net.easyconn.carman.common.base.mirror.h.f().y(fVarE);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStart() {
        super.onSplitMirrorStart();
    }

    @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
    public void requestedPermissionResult(e eVar, boolean z6) {
        this.f56458h0.remove(eVar);
        if (this.f56458h0.size() > 0) {
            this.f56456f0.setCurrentDisplayImg(0);
        }
        L.d(TAG(), "requestedPermissionResult result = " + z6 + ", permission = " + eVar);
    }

    @Override // net.easyconn.carman.utils.PermissionRequestManager.OnShowFrontListener
    public void showFront() {
        L.d(TAG(), "showPermissionWhenFront: isAllPermissionOk");
        if (PermissionCheck.isAllPermissionOk(this.f56459i0)) {
            this.f56460j0 = true;
            net.easyconn.carman.common.base.mirror.f fVarE = net.easyconn.carman.common.base.mirror.h.f().e(TAG());
            if (fVarE instanceof s) {
                net.easyconn.carman.common.base.mirror.h.f().y(fVarE);
            }
        }
    }

    public void y(List list) {
        this.f56461k0 = true;
        this.f56456f0.setAgainRequest(true);
        A(list);
        I();
        this.f56456f0.setCurrentDisplayImg(0);
    }
}
