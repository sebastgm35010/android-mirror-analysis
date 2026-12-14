package com.huawei.hms.scankit;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.scankit.drawable.ScanDrawable;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class v extends y implements View.OnClickListener {
    private ScanDrawable E;
    private ImageView F;
    private ImageView G;
    private ImageView H;
    private ImageView I;
    private ImageView J;
    private RelativeLayout K;
    private LinearLayout L;
    private LinearLayout M;
    private LinearLayout N;
    private LinearLayout O;
    private int P;
    private int Q;
    private LinearLayout R;
    private TextView S;
    private TextView T;
    private TextView U;
    private TextView V;
    private LinearLayout W;

    public v(Context context, int i7, IObjectWrapper iObjectWrapper, boolean z6, boolean z7, int i8) {
        super(context, i7, iObjectWrapper, z6, z7);
        this.P = 24;
        this.Q = i8;
    }

    private void p() {
        ((RelativeLayout.LayoutParams) this.L.getLayoutParams()).setMarginStart(com.huawei.hms.scankit.util.c.a(this.f44647e, this.P - 12));
        ((RelativeLayout.LayoutParams) this.M.getLayoutParams()).setMarginEnd(com.huawei.hms.scankit.util.c.a(this.f44647e, this.P - 12));
        ((RelativeLayout.LayoutParams) this.N.getLayoutParams()).setMarginStart(com.huawei.hms.scankit.util.c.a(this.f44647e, this.P - 12));
        ((RelativeLayout.LayoutParams) this.O.getLayoutParams()).setMarginEnd(com.huawei.hms.scankit.util.c.a(this.f44647e, this.P - 12));
    }

    private void q() {
        Context context = this.f44647e;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    private void r() {
        this.f44648f.findViewById(R.id.scan_title_landscape).setVisibility(8);
        this.f44648f.findViewById(R.id.scan_title).setVisibility(0);
    }

    private void s() {
        int currentModeType = ((UiModeManager) ((Activity) this.f44647e).getSystemService("uimode")).getCurrentModeType();
        if (currentModeType == 3) {
            this.P = 32;
            return;
        }
        if (currentModeType == 4) {
            this.P = 48;
        } else if (currentModeType != 6) {
            this.P = 24;
        } else {
            this.P = 26;
        }
    }

    private void t() {
        Context context = this.f44647e;
        Display defaultDisplay = (context instanceof Activity ? ((Activity) context).getWindowManager() : (WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (defaultDisplay.getWidth() < (com.huawei.hms.scankit.util.b.c((Activity) this.f44647e) ? point.x : point.y)) {
            r();
        } else {
            u();
        }
    }

    private void u() {
        this.R.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.K.getLayoutParams();
        layoutParams.setMargins(0, l(), 0, 0);
        this.K.setLayoutParams(layoutParams);
        this.f44648f.findViewById(R.id.scan_title_landscape).setVisibility(0);
        this.f44648f.findViewById(R.id.scan_title).setVisibility(8);
    }

    @Override // com.huawei.hms.scankit.y, com.huawei.hms.scankit.BinderC0661r
    protected ProviderRemoteView d() {
        return new ProviderRemoteView(DynamicModuleInitializer.getContext() == null ? this.f44647e : DynamicModuleInitializer.getContext(), false, false);
    }

    @Override // com.huawei.hms.scankit.y, com.huawei.hms.scankit.BinderC0661r
    protected void e() {
        super.e();
        this.F = (ImageView) this.f44648f.findViewById(R.id.ivScan);
        this.G = (ImageView) this.f44648f.findViewById(R.id.back_img_in);
        this.H = (ImageView) this.f44648f.findViewById(R.id.img_btn);
        this.I = (ImageView) this.f44648f.findViewById(R.id.scankit_back_img_in_land);
        this.J = (ImageView) this.f44648f.findViewById(R.id.scankit_img_btn_in_land);
        this.K = (RelativeLayout) this.f44648f.findViewById(R.id.scan_title_landscape);
        this.L = (LinearLayout) this.f44648f.findViewById(R.id.back_layout);
        this.M = (LinearLayout) this.f44648f.findViewById(R.id.gallery_Layout);
        this.N = (LinearLayout) this.f44648f.findViewById(R.id.back_layout_landscape);
        this.O = (LinearLayout) this.f44648f.findViewById(R.id.gallery_Layout_landscape);
        this.R = (LinearLayout) this.f44648f.findViewById(R.id.scan_title_layout);
        this.S = (TextView) this.f44648f.findViewById(R.id.title_scan);
        this.T = (TextView) this.f44648f.findViewById(R.id.title_scan_level_two);
        this.U = (TextView) this.f44648f.findViewById(R.id.scankit_title_scan_land);
        this.V = (TextView) this.f44648f.findViewById(R.id.scankit_title_scan_land_level_two);
        this.W = (LinearLayout) this.f44648f.findViewById(R.id.scanLayout);
        this.L.setOnClickListener(this);
        this.M.setOnClickListener(this);
        this.G.setOnClickListener(this);
        this.H.setOnClickListener(this);
        this.I.setOnClickListener(this);
        this.J.setOnClickListener(this);
        this.N.setOnClickListener(this);
        this.O.setOnClickListener(this);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.R.getLayoutParams();
        layoutParams.setMargins(0, com.huawei.hms.scankit.util.c.a(this.f44647e, 80) + com.huawei.hms.scankit.util.b.c(this.f44647e), 0, 0);
        layoutParams.addRule(6);
        this.R.setLayoutParams(layoutParams);
        this.R.bringToFront();
        this.R.setVisibility(0);
        s();
        p();
        if (this.Q == 0) {
            this.S.setText(R.string.scankit_title_all);
            this.T.setText(R.string.scankit_title_all_level_two);
            this.U.setText(R.string.scankit_title_all);
            this.V.setText(R.string.scankit_title_all_level_two);
        } else {
            this.S.setText(R.string.scankit_title_qr);
            this.T.setText(R.string.scankit_title_qr_level_two);
            this.U.setText(R.string.scankit_title_qr);
            this.V.setText(R.string.scankit_title_qr_level_two);
        }
        this.V.bringToFront();
        try {
            ImageView imageView = this.F;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (com.huawei.hms.scankit.util.c.b(this.f44647e).x > com.huawei.hms.scankit.util.c.a(this.f44647e, 520)) {
                    layoutParams2.width = com.huawei.hms.scankit.util.c.b(this.f44647e).x / 2;
                } else {
                    layoutParams2.width = com.huawei.hms.scankit.util.c.b(this.f44647e).x;
                }
                this.F.setLayoutParams(layoutParams2);
                ScanDrawable scanDrawable = new ScanDrawable(this.f44647e.getResources());
                this.E = scanDrawable;
                this.F.setImageDrawable(scanDrawable);
            }
            if (!com.huawei.hms.scankit.util.b.i(this.f44647e)) {
                if (com.huawei.hms.scankit.util.b.c((Activity) this.f44647e)) {
                    r();
                } else {
                    t();
                }
                if (com.huawei.hms.scankit.util.b.e(this.f44647e) && !com.huawei.hms.scankit.util.b.b((Activity) this.f44647e) && !com.huawei.hms.scankit.util.b.g(this.f44647e)) {
                    if (com.huawei.hms.scankit.util.b.d()) {
                        t();
                    } else {
                        u();
                    }
                }
            }
            if (com.huawei.hms.scankit.util.b.e(this.f44647e)) {
                LinearLayout linearLayout = (LinearLayout) this.f44648f.findViewById(R.id.scan_title_layout);
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                if (com.huawei.hms.scankit.util.b.b((Activity) this.f44647e)) {
                    layoutParams3.setMargins(0, com.huawei.hms.scankit.util.c.a(this.f44647e, 80), 0, 0);
                    layoutParams3.addRule(10);
                } else if (!com.huawei.hms.scankit.util.b.g(this.f44647e)) {
                    if (com.huawei.hms.scankit.util.b.d()) {
                        layoutParams3.setMargins(0, com.huawei.hms.scankit.util.c.a(this.f44647e, 80), 0, 0);
                        layoutParams3.addRule(10);
                    } else {
                        layoutParams3.setMargins(0, com.huawei.hms.scankit.util.c.a(this.f44647e, 0), 0, 0);
                        layoutParams3.addRule(12);
                    }
                }
                linearLayout.setLayoutParams(layoutParams3);
                linearLayout.bringToFront();
            }
            if (!com.huawei.hms.scankit.util.b.c((Activity) this.f44647e) && com.huawei.hms.scankit.util.b.j(this.f44647e) && !com.huawei.hms.scankit.util.b.i(this.f44647e) && !com.huawei.hms.scankit.util.b.e(this.f44647e)) {
                if (Locale.getDefault() == null || !com.huawei.hms.scankit.util.b.b()) {
                    ((RelativeLayout.LayoutParams) this.O.getLayoutParams()).setMarginEnd(com.huawei.hms.scankit.util.c.a(this.f44647e, this.P - 12) + com.huawei.hms.scankit.util.c.a(this.f44647e));
                } else {
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.K.getLayoutParams();
                    layoutParams4.setMarginEnd(com.huawei.hms.scankit.util.c.a(this.f44647e, 0));
                    layoutParams4.setMarginStart(com.huawei.hms.scankit.util.c.a(this.f44647e, this.P - 12) + com.huawei.hms.scankit.util.c.a(this.f44647e));
                    RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.W.getLayoutParams();
                    layoutParams5.setMarginEnd(com.huawei.hms.scankit.util.c.a(this.f44647e, 0));
                    layoutParams5.setMarginStart(com.huawei.hms.scankit.util.c.a(this.f44647e, this.P - 12) + com.huawei.hms.scankit.util.c.a(this.f44647e));
                }
            }
            if (com.huawei.hms.scankit.util.b.c((Activity) this.f44647e) || !com.huawei.hms.scankit.util.b.h(this.f44647e)) {
                return;
            }
            i();
        } catch (NullPointerException unused) {
            Log.e("scankitSDk", "initView: NullPoint");
        } catch (RuntimeException unused2) {
            Log.e("scankitSDk", "initView: Exception");
        }
    }

    @Override // com.huawei.hms.scankit.y
    protected void j() {
        if (Locale.getDefault() == null || !com.huawei.hms.scankit.util.b.b()) {
            return;
        }
        this.G = (ImageView) this.f44648f.findViewById(R.id.back_img_in);
        this.I = (ImageView) this.f44648f.findViewById(R.id.scankit_back_img_in_land);
        ImageView imageView = this.G;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.scankit_ic_back_mirroring);
            this.I.setImageResource(R.drawable.scankit_ic_back_mirroring);
        }
        k();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.back_layout) {
            q();
        }
        if (view.getId() == R.id.back_layout_landscape) {
            q();
        }
        if (view.getId() == R.id.back_img_in) {
            q();
        }
        if (view.getId() == R.id.scankit_back_img_in_land) {
            q();
        }
        if (view.getId() == R.id.gallery_Layout) {
            this.f44653k.onClick(view);
        }
        if (view.getId() == R.id.gallery_Layout_landscape) {
            this.f44653k.onClick(view);
        }
        if (view.getId() == R.id.scankit_img_btn_in_land) {
            this.f44653k.onClick(view);
        }
        if (view.getId() == R.id.img_btn) {
            this.f44653k.onClick(view);
        }
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStart() {
        super.onStart();
        ScanDrawable scanDrawable = this.E;
        if (scanDrawable != null) {
            if (scanDrawable.isRunning()) {
                return;
            }
            this.E.start();
        } else {
            ScanDrawable scanDrawable2 = new ScanDrawable(this.f44647e.getResources());
            this.E = scanDrawable2;
            this.F.setImageDrawable(scanDrawable2);
            this.E.start();
        }
    }

    @Override // com.huawei.hms.scankit.BinderC0661r, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStop() {
        super.onStop();
        ScanDrawable scanDrawable = this.E;
        if (scanDrawable != null && scanDrawable.isRunning()) {
            this.E.stop();
        }
    }
}
