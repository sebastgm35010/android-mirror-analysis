package v3;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.UploadImageHttp;
import net.easyconn.carman.common.httpapi.api.UploadVm2Http;
import net.easyconn.carman.common.httpapi.request.UploadImageRequest;
import net.easyconn.carman.common.httpapi.request.Vm2UploadRequest;
import net.easyconn.carman.common.httpapi.response.UploadImageResponse;
import net.easyconn.carman.utils.DeviceInfoUtil;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes7.dex */
public class n0 extends e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConstraintLayout f60481b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private LayerStandardTitleView f60482f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f60483g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f60484h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f60485i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private RadioGroup f60486j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private RadioGroup f60487k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final List f60488l0 = new ArrayList();

    class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f60489b;

        a(View view) {
            this.f60489b = view;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (n0.this.f60486j0.getCheckedRadioButtonId() <= 0 || n0.this.f60487k0.getCheckedRadioButtonId() <= 0) {
                net.easyconn.carman.common.base.mirror.v.e(R.string.toast_upload_required);
                return;
            }
            if (!NetUtils.isOpenNetWork(n0.this.getContext())) {
                net.easyconn.carman.common.base.mirror.v.e(R.string.stander_network_avoid);
                return;
            }
            Vm2UploadRequest.Data data = new Vm2UploadRequest.Data();
            data.problem_type = ((RadioButton) this.f60489b.findViewById(n0.this.f60486j0.getCheckedRadioButtonId())).getText().toString();
            data.frequency = ((RadioButton) this.f60489b.findViewById(n0.this.f60487k0.getCheckedRadioButtonId())).getText().toString();
            data.phone_info = Build.MODEL;
            data.sys_version = DeviceInfoUtil.getDeviceOs() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + DeviceInfoUtil.getDeviceVersion();
            n0.this.E(data);
            net.easyconn.carman.common.base.mirror.v.e(R.string.toast_upload_success);
            n0.this.finish();
        }
    }

    class b implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Vm2UploadRequest.Data f60491a;

        b(Vm2UploadRequest.Data data) {
            this.f60491a = data;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(UploadImageResponse uploadImageResponse, String str) {
            this.f60491a.img_url = uploadImageResponse.getFile_url_1();
            n0.this.G(this.f60491a);
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            n0.this.G(this.f60491a);
        }
    }

    private UploadImageHttp B(UploadImageRequest uploadImageRequest, Vm2UploadRequest.Data data) {
        UploadImageHttp uploadImageHttp = new UploadImageHttp();
        uploadImageHttp.setBody(uploadImageRequest);
        uploadImageHttp.setOnJsonHttpResponseListener(new b(data));
        return uploadImageHttp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(Vm2UploadRequest.Data data) {
        File fileA = l2.b.a();
        if (fileA == null) {
            G(data);
            return;
        }
        UploadImageRequest uploadImageRequest = new UploadImageRequest();
        uploadImageRequest.setAction_name("upload");
        UploadImageHttp uploadImageHttpB = B(uploadImageRequest, data);
        ArrayList arrayList = new ArrayList();
        arrayList.add(fileA);
        uploadImageHttpB.postByForm("multipart/form-data", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(Vm2UploadRequest.Data data) {
        Vm2UploadRequest vm2UploadRequest = new Vm2UploadRequest();
        vm2UploadRequest.setAction_name("report_problem");
        vm2UploadRequest.setData(data);
        UploadVm2Http uploadVm2Http = new UploadVm2Http();
        uploadVm2Http.setBody(vm2UploadRequest);
        uploadVm2Http.post();
    }

    public void D() {
        this.f60481b.setBackgroundColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_bg));
        this.f60483g0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t2));
        this.f60484h0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t2));
        this.f60485i0.setBackground(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_selector_lock_button));
        this.f60485i0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
        for (RadioButton radioButton : this.f60488l0) {
            radioButton.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
            radioButton.setBackground(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.selector_upload_radio_bg));
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "VM2UploadLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_vm2_upload;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        LayerStandardTitleView layerStandardTitleView = (LayerStandardTitleView) view.findViewById(net.easyconn.carman.ec.R.id.lt_title);
        this.f60482f0 = layerStandardTitleView;
        layerStandardTitleView.setTitle(R.string.vm_2_upload);
        this.f60481b = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_root);
        this.f60483g0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_text_type);
        this.f60484h0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_text_probability);
        this.f60486j0 = (RadioGroup) view.findViewById(net.easyconn.carman.ec.R.id.rg_type);
        this.f60487k0 = (RadioGroup) view.findViewById(net.easyconn.carman.ec.R.id.rg_probability);
        String[] stringArray = getResources().getStringArray(R.array.upload_type_array);
        int iDp2px = ScreenUtils.dp2px(getContext(), 20);
        for (String str : stringArray) {
            RadioButton radioButton = new RadioButton(getContext());
            radioButton.setText(str);
            radioButton.setId(View.generateViewId());
            radioButton.setButtonDrawable((Drawable) null);
            radioButton.setPadding(iDp2px, 0, iDp2px, 0);
            OutlineProvider.clipRoundRect((View) radioButton, net.easyconn.carman.theme.dark.R.dimen.r_3);
            this.f60486j0.addView(radioButton);
            this.f60488l0.add(radioButton);
        }
        for (String str2 : getResources().getStringArray(R.array.upload_probability_array)) {
            RadioButton radioButton2 = new RadioButton(getContext());
            radioButton2.setText(str2);
            radioButton2.setId(View.generateViewId());
            radioButton2.setButtonDrawable((Drawable) null);
            radioButton2.setPadding(iDp2px, 0, iDp2px, 0);
            OutlineProvider.clipRoundRect((View) radioButton2, net.easyconn.carman.theme.dark.R.dimen.r_3);
            this.f60487k0.addView(radioButton2);
            this.f60488l0.add(radioButton2);
        }
        TextView textView = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.bt_submit);
        this.f60485i0 = textView;
        textView.setOnClickListener(new a(view));
        D();
    }
}
