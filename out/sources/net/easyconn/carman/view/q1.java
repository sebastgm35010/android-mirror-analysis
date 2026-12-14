package net.easyconn.carman.view;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.httpapi.HttpPsnDeviceApiBase;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class q1 extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static String f58359o0 = "TestDeviceInfoLayer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f58360b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f58361f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f58362g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f58363h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f58364i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f58365j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f58366k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f58367l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private CheckBox f58368m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    HttpPsnDeviceApiBase f58369n0 = new HttpPsnDeviceApiBase(new a());

    class a implements net.easyconn.carman.common.g {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            q1.this.y();
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void b(OrderListResponse orderListResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void d(AcquireRightResponse acquireRightResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void e(Object obj, String str) {
            L.d(q1.f58359o0, obj + "  s：" + str);
            try {
                if (obj instanceof Integer) {
                    if (((Integer) obj).intValue() == 0) {
                        SpUtil.put(net.easyconn.carman.common.base.x.a(), "device_info_test", Integer.valueOf(new JSONObject(str).getInt("device_status")));
                    } else {
                        SpUtil.put(net.easyconn.carman.common.base.x.a(), "device_info_test", 2);
                    }
                    net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.p1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f58355b.h();
                        }
                    });
                }
            } catch (JSONException e7) {
                throw new RuntimeException(e7);
            }
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        this.f58363h0.setVisibility(0);
        this.f58360b.setVisibility(0);
        this.f58361f0.setVisibility(0);
        this.f58362g0.setVisibility(0);
        this.f58360b.setText(f2.a.g(net.easyconn.carman.common.base.x.a()));
        this.f58361f0.setText(SpUtil.getPSNActivateDeviceId());
        int i7 = SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "device_info_test", 3);
        L.d(TAG(), "CODE:" + i7);
        boolean zN = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n() ^ true;
        if (i7 == -1) {
            this.f58367l0.setVisibility(0);
            this.f58366k0.setVisibility(0);
            this.f58366k0.setText("有效");
            if (!SpUtil.getPSNActivateDeviceId().equals(FileUtils.FILE_EXTENSION_SEPARATOR) && !zN) {
                this.f58362g0.setText("未录入");
                return;
            } else {
                this.f58361f0.setText("");
                this.f58362g0.setText("未互联，无法识别权益");
                return;
            }
        }
        if (i7 == 0) {
            this.f58360b.setVisibility(0);
            this.f58361f0.setVisibility(0);
            this.f58366k0.setVisibility(0);
            this.f58367l0.setVisibility(0);
            this.f58364i0.setVisibility(0);
            this.f58365j0.setVisibility(0);
            this.f58366k0.setText("有效");
            if (!SpUtil.getPSNActivateDeviceId().equals(FileUtils.FILE_EXTENSION_SEPARATOR) && !zN) {
                this.f58362g0.setText("已录入，未激活");
                return;
            } else {
                this.f58362g0.setText("未互联，无法识别权益");
                this.f58361f0.setText("");
                return;
            }
        }
        if (i7 != 1) {
            this.f58361f0.setVisibility(8);
            this.f58367l0.setVisibility(0);
            this.f58366k0.setVisibility(0);
            this.f58364i0.setVisibility(8);
            this.f58366k0.setText("无效");
            this.f58365j0.setVisibility(8);
            this.f58362g0.setVisibility(8);
            if (!SpUtil.getPSNActivateDeviceId().equals(FileUtils.FILE_EXTENSION_SEPARATOR) && !zN) {
                this.f58362g0.setText("未获取到信息");
                return;
            } else {
                this.f58361f0.setText("");
                this.f58362g0.setText("未互联，无法识别权益");
                return;
            }
        }
        this.f58360b.setVisibility(0);
        this.f58361f0.setVisibility(0);
        this.f58366k0.setVisibility(0);
        this.f58364i0.setVisibility(0);
        this.f58366k0.setText("有效");
        this.f58367l0.setVisibility(0);
        this.f58365j0.setVisibility(0);
        if (!SpUtil.getPSNActivateDeviceId().equals(FileUtils.FILE_EXTENSION_SEPARATOR) && !zN) {
            this.f58362g0.setText("已录入，已激活");
        } else {
            this.f58361f0.setText("");
            this.f58362g0.setText("未互联，无法识别权益");
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "TestDeviceInfoLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.test_device_info;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        L.d(f58359o0, "IMEI:" + f2.a.g(net.easyconn.carman.common.base.x.a()));
        this.f58363h0 = (TextView) view.findViewById(R.id.tv_device);
        this.f58364i0 = (TextView) view.findViewById(R.id.tv_statu);
        this.f58367l0 = (TextView) view.findViewById(R.id.tv_statu_psn);
        this.f58365j0 = (TextView) view.findViewById(R.id.tv_psn_statu);
        this.f58366k0 = (TextView) view.findViewById(R.id.tv_statu_result_psn);
        this.f58360b = (TextView) view.findViewById(R.id.tv_device_result);
        this.f58361f0 = (TextView) view.findViewById(R.id.tv_statu_result);
        this.f58362g0 = (TextView) view.findViewById(R.id.tv_psn_statu_result);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.test_switch);
        this.f58368m0 = checkBox;
        checkBox.setChecked(SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "device_info_switch_test", false));
        this.f58369n0.getDeviceInfo();
    }
}
