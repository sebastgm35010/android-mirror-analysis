package net.easyconn.carman.mirror.vm;

import android.text.TextUtils;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.httpapi.BaseJsonHttpResponseListener;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.RomDownloadHttp;
import net.easyconn.carman.common.httpapi.request.RomDownloadRequest;
import net.easyconn.carman.common.httpapi.response.RomDownloadResponse;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VMBridge.VmRomInfoBean f56154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private VMBridge.VmRomInfoBean f56155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VMBridge.VmRomInfoBean f56156d;

    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f56157a;

        a(c cVar) {
            this.f56157a = cVar;
        }

        @Override // net.easyconn.carman.mirror.vm.d.c
        public void a(VMBridge.VmRomInfoBean vmRomInfoBean) {
            L.d("RomDownLoadManager", "getRomUpdateInfo: romInfoBean=" + vmRomInfoBean);
            d.this.f56156d = vmRomInfoBean;
            this.f56157a.a(d.this.f56156d);
        }
    }

    class b extends BaseJsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f56159a;

        b(c cVar) {
            this.f56159a = cVar;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(RomDownloadResponse romDownloadResponse, String str) {
            L.d("RomDownLoadManager", "getRomServerInfo: onSuccess()->" + str);
            if (romDownloadResponse == null) {
                this.f56159a.a(null);
                return;
            }
            RomDownloadResponse.RomUpdateInfoBean romUpdateInfoBean = romDownloadResponse.getRomUpdateInfoBean();
            L.d("RomDownLoadManager", "getRomServerInfo: RomUpdateInfoBean=" + romUpdateInfoBean);
            if (romUpdateInfoBean != null) {
                this.f56159a.a(new VMBridge.VmRomInfoBean(romUpdateInfoBean.getRomName(), romUpdateInfoBean.getRomPath(), romUpdateInfoBean.getCategory(), Float.parseFloat(romUpdateInfoBean.getVersionCode()), romUpdateInfoBean.getTotalBytes(), romUpdateInfoBean.getForceUpdate() == 1, romUpdateInfoBean.getMd5Num(), romUpdateInfoBean.getDescription()));
            } else {
                this.f56159a.a(null);
            }
        }

        @Override // net.easyconn.carman.common.httpapi.BaseJsonHttpResponseListener, net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.e("RomDownLoadManager", "getRomServerInfo: onFailure()->" + str);
            super.onFailure(th, str);
            if (th instanceof HttpApiBase.JsonHttpResponseException) {
                HttpApiBase.JsonHttpResponseException jsonHttpResponseException = (HttpApiBase.JsonHttpResponseException) th;
                L.e("RomDownLoadManager", "getRomServerInfo: onFailure()-> code=" + jsonHttpResponseException.getCode() + " ,message=" + jsonHttpResponseException.getMessage());
            }
            this.f56159a.a(null);
        }
    }

    public static abstract class c {
        public abstract void a(VMBridge.VmRomInfoBean vmRomInfoBean);
    }

    /* JADX INFO: renamed from: net.easyconn.carman.mirror.vm.d$d, reason: collision with other inner class name */
    private static class C0292d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f56161a = new d(null);
    }

    /* synthetic */ d(a aVar) {
        this();
    }

    public static d d() {
        return C0292d.f56161a;
    }

    private void e(float f7, float f8, c cVar) {
        L.d("RomDownLoadManager", "getRomServerInfo: localRomVersionCode=" + f7 + " ,sdkVersion=" + f8);
        RomDownloadRequest romDownloadRequest = new RomDownloadRequest();
        romDownloadRequest.setActionName("rom");
        RomDownloadRequest.Data data = new RomDownloadRequest.Data();
        data.setVersionCode(String.valueOf(f7));
        data.setSdkVersion(String.valueOf(f8));
        romDownloadRequest.setData(data);
        RomDownloadHttp romDownloadHttp = new RomDownloadHttp();
        romDownloadHttp.setBody(romDownloadRequest);
        romDownloadHttp.setOnJsonHttpResponseListener(new b(cVar));
        romDownloadHttp.post();
    }

    private VMBridge.VmRomInfoBean h() {
        if (this.f56154b == null) {
            String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "vmos_downloading_rom_key", "");
            L.d("RomDownLoadManager", "getDownloadingRomInfo: vmos_downloading_rom_key ,jsonStr=" + string);
            if (!TextUtils.isEmpty(string)) {
                this.f56154b = (VMBridge.VmRomInfoBean) GsonUtils.fromJson(string, VMBridge.VmRomInfoBean.class);
            }
        }
        L.d("RomDownLoadManager", "getSavedDownloadingRomInfo: " + this.f56154b);
        return this.f56154b;
    }

    public VMBridge.VmRomInfoBean c() {
        VMBridge.VmRomInfoBean vmRomInfoBean = this.f56156d;
        return vmRomInfoBean != null ? vmRomInfoBean : h();
    }

    public void f(boolean z6, float f7, c cVar) {
        L.d("RomDownLoadManager", "getRomUpdateInfo: force=" + z6 + " ,mCheckTimes=" + this.f56153a);
        float vmSdkVersionCode = VMBridge.getImpl().getVmSdkVersionCode();
        if (this.f56156d == null && (z6 || this.f56153a < 3)) {
            a aVar = new a(cVar);
            this.f56153a++;
            e(f7, vmSdkVersionCode, aVar);
        } else {
            L.d("RomDownLoadManager", "getRomUpdateInfo: mVmRomInfo=" + this.f56156d);
            cVar.a(this.f56156d);
        }
    }

    public VMBridge.VmRomInfoBean g() {
        if (this.f56155c == null) {
            String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "vmos_downloaded_rom_key", "");
            L.d("RomDownLoadManager", "getSavedDownloadedRomInfo: vmos_downloaded_rom_key ,jsonStr=" + string);
            if (!TextUtils.isEmpty(string)) {
                this.f56155c = (VMBridge.VmRomInfoBean) GsonUtils.fromJson(string, VMBridge.VmRomInfoBean.class);
            }
        }
        L.d("RomDownLoadManager", "getSavedDownloadedRomInfo: " + this.f56155c);
        return this.f56155c;
    }

    void i() {
        this.f56156d = null;
        this.f56153a = 0;
    }

    public void j(VMBridge.VmRomInfoBean vmRomInfoBean) {
        if (this.f56155c != vmRomInfoBean || vmRomInfoBean == null) {
            this.f56155c = vmRomInfoBean;
            String json = vmRomInfoBean != null ? GsonUtils.toJson(vmRomInfoBean) : "";
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "vmos_downloaded_rom_key", json);
            L.d("RomDownLoadManager", "saveDownloadedRomInfo: vmos_downloaded_rom_key ,jsonStr=" + json);
        }
    }

    public void k(VMBridge.VmRomInfoBean vmRomInfoBean) {
        if (this.f56154b != vmRomInfoBean || vmRomInfoBean == null) {
            this.f56154b = vmRomInfoBean;
            String json = vmRomInfoBean != null ? GsonUtils.toJson(vmRomInfoBean) : "";
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "vmos_downloading_rom_key", json);
            L.d("RomDownLoadManager", "saveDownloadingRomInfo: vmos_downloading_rom_key ,jsonStr=" + json);
        }
    }

    private d() {
        this.f56153a = 0;
        this.f56154b = null;
        this.f56155c = null;
        this.f56156d = null;
    }
}
