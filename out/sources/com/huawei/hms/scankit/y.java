package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import java.util.Locale;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes5.dex */
public class y extends BinderC0661r {
    protected ImageView A;
    private ImageView B;
    private TextView C;
    private IObjectWrapper D;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected ViewfinderView f44682z;

    public y(Context context, int i7, IObjectWrapper iObjectWrapper, boolean z6, boolean z7) {
        super(context, i7, null, iObjectWrapper, z6, false, z7);
        this.D = iObjectWrapper;
        this.f44647e = context;
        this.f44646d = i7;
        this.f44660r = z6;
        this.f44658p = new Rect(-1, -1, -1, -1);
        this.f44663u = z7;
    }

    private boolean n() {
        return this.f44647e.getResources().getDisplayMetrics().widthPixels > 1990 && this.f44647e.getResources().getDisplayMetrics().widthPixels < 2300 && this.f44647e.getResources().getDisplayMetrics().heightPixels > 2190 && this.f44647e.getResources().getDisplayMetrics().heightPixels < 2600;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        ImageView imageView = this.B;
        if (imageView != null) {
            imageView.setSelected(false);
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(R.string.scankit_light);
        }
    }

    @Override // com.huawei.hms.scankit.BinderC0661r
    protected ProviderRemoteView d() {
        return new ProviderRemoteView(DynamicModuleInitializer.getContext() == null ? this.f44647e : DynamicModuleInitializer.getContext(), false);
    }

    @Override // com.huawei.hms.scankit.BinderC0661r
    protected void e() {
        ProviderRemoteView providerRemoteViewD = d();
        this.f44648f = providerRemoteViewD;
        RelativeLayout relativeLayout = (RelativeLayout) providerRemoteViewD.findViewById(R.id.scan_title);
        if ((!com.huawei.hms.scankit.util.b.e(this.f44647e) || !com.huawei.hms.scankit.util.b.b((Activity) this.f44647e)) && relativeLayout != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(relativeLayout.getLayoutParams().width, relativeLayout.getLayoutParams().height);
            layoutParams.setMargins(0, m(), 0, 0);
            relativeLayout.setLayoutParams(layoutParams);
        }
        this.f44649g = (TextureView) this.f44648f.findViewById(R.id.surfaceView);
        ViewfinderView viewfinderView = (ViewfinderView) this.f44648f.findViewById(R.id.viewfinderView);
        this.f44682z = viewfinderView;
        C0556f c0556f = new C0556f(this.f44647e, this.f44649g, viewfinderView, this.f44658p, this.f44646d, this.D, this.f44660r, "DefaultView", false);
        this.f44650h = c0556f;
        c0556f.b(this.f44663u);
        ImageView imageView = (ImageView) this.f44648f.findViewById(R.id.img_btn);
        this.A = imageView;
        imageView.setOnClickListener(new w(this));
        this.f44666x = (LinearLayout) this.f44648f.findViewById(R.id.flash_light_ll);
        this.B = (ImageView) this.f44648f.findViewById(R.id.ivFlash);
        c();
        this.B.setOnClickListener(new x(this));
        this.C = (TextView) this.f44648f.findViewById(R.id.flash_light_text);
        a(true);
        j();
        k();
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public IObjectWrapper getView() {
        return ObjectWrapper.wrap(this.f44648f);
    }

    protected void i() {
        RelativeLayout relativeLayout = (RelativeLayout) this.f44648f.findViewById(R.id.scan_parent_view);
        LinearLayout linearLayout = new LinearLayout(this.f44647e);
        this.f44666x = linearLayout;
        linearLayout.setVisibility(0);
        this.f44666x.setOrientation(1);
        ViewGroup viewGroup = (ViewGroup) this.B.getParent();
        viewGroup.removeView(this.B);
        viewGroup.removeView(this.C);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.huawei.hms.scankit.util.c.a(this.f44647e, 6);
        this.f44666x.setGravity(16);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(com.huawei.hms.scankit.util.c.a(this.f44647e, FtpReply.REPLY_214_HELP_MESSAGE), -1);
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        LinearLayout linearLayout2 = new LinearLayout(this.f44647e);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(com.huawei.hms.scankit.util.c.a(this.f44647e, 24), 0, com.huawei.hms.scankit.util.c.a(this.f44647e, 24), 0);
        linearLayout2.setLayoutParams(layoutParams3);
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(1);
        ((LinearLayout.LayoutParams) this.B.getLayoutParams()).setMargins(0, 0, 0, 0);
        linearLayout2.addView(this.B);
        linearLayout2.addView(this.C, layoutParams);
        this.f44666x.addView(linearLayout2);
        relativeLayout.addView(this.f44666x, layoutParams2);
    }

    protected void j() {
        if (Locale.getDefault() == null || !com.huawei.hms.scankit.util.b.b()) {
            return;
        }
        TextView textView = (TextView) this.f44648f.findViewById(R.id.title_scan);
        ImageView imageView = (ImageView) this.f44648f.findViewById(R.id.back_img_in);
        if (imageView != null) {
            imageView.setRotation(180.0f);
        }
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.addRule(1, R.id.img_btn);
                layoutParams2.rightMargin = 200;
                textView.setLayoutParams(layoutParams);
            }
        }
        k();
    }

    protected void k() {
        ViewGroup.LayoutParams layoutParams = this.f44666x.getLayoutParams();
        Context context = this.f44647e;
        if (context == null || context.getResources() == null || this.f44647e.getResources().getDisplayMetrics() == null || !n() || !(layoutParams instanceof FrameLayout.LayoutParams)) {
            return;
        }
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = 150;
        this.f44666x.setLayoutParams(layoutParams);
    }

    protected int l() {
        int iM = m();
        Context context = this.f44647e;
        if (context == null || context.getResources() == null) {
            return iM;
        }
        try {
            int identifier = this.f44647e.getResources().getIdentifier("hw_multiwindow_height_of_drag_bar", "dimen", "androidhwext");
            return identifier > 0 ? this.f44647e.getResources().getDimensionPixelSize(identifier) : iM;
        } catch (Exception e7) {
            Log.e("IRemoteViewDelegateImpl", "getMultiWindowDragBarHeight exception: " + e7.getMessage());
            return iM;
        }
    }

    protected int m() {
        int identifier;
        Context context = this.f44647e;
        if (context == null || context.getResources() == null || (identifier = this.f44647e.getResources().getIdentifier("status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return this.f44647e.getResources().getDimensionPixelSize(identifier);
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onResume() {
        C0556f c0556f = this.f44650h;
        if (c0556f.f43882l == null) {
            c0556f.f43882l = this.f44649g;
        }
        c0556f.f();
        o();
        SensorManager sensorManager = this.f44652j;
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(5), 2);
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnClickListener(IObjectWrapper iObjectWrapper) {
        this.f44653k = (View.OnClickListener) ObjectWrapper.unwrap(iObjectWrapper);
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOffLight() throws RemoteException {
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOnLight() throws RemoteException {
    }

    @Override // com.huawei.hms.scankit.BinderC0661r
    protected void c() {
        super.c();
        if (this.f44654l || !this.f44664v) {
            return;
        }
        this.f44666x.setVisibility(0);
    }
}
