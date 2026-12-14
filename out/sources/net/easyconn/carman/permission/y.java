package net.easyconn.carman.permission;

import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes7.dex */
public class y extends Dialog {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f56470b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f56471f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private View f56472g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f56473h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f56474i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f56475j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f56476k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f56477l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private View f56478m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f56479n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private i2.h f56480o0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            y.this.dismiss();
            if (y.this.f56480o0 != null) {
                y.this.f56480o0.onCancelClick();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            y.this.dismiss();
            if (y.this.f56480o0 != null) {
                y.this.f56480o0.onEnterClick();
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            y.this.dismiss();
            if (y.this.f56480o0 != null) {
                y.this.f56480o0.onCenterEnterClick();
            }
        }
    }

    public y(Context context) {
        super(context, net.easyconn.carman.common.R.style.BleBaseDialog);
        setContentView(net.easyconn.carman.common.R.layout.dialog_permission_standard);
        b();
        this.f56471f0 = findViewById(net.easyconn.carman.common.R.id.cl_root);
        this.f56470b = findViewById(net.easyconn.carman.common.R.id.view_space);
        this.f56472g0 = findViewById(net.easyconn.carman.common.R.id.v_top);
        this.f56473h0 = findViewById(net.easyconn.carman.common.R.id.v_bottom);
        this.f56474i0 = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_title);
        this.f56475j0 = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_content);
        this.f56476k0 = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_cancel);
        this.f56477l0 = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_enter);
        this.f56478m0 = findViewById(net.easyconn.carman.common.R.id.line_divider);
        this.f56479n0 = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_center_enter);
        this.f56476k0.setOnClickListener(new a());
        this.f56477l0.setOnClickListener(new b());
        this.f56479n0.setOnClickListener(new c());
        OutlineProvider.clipRoundRect(this.f56470b, net.easyconn.carman.theme.dark.R.dimen.r_2);
        c();
    }

    private void b() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.alpha = 1.0f;
            attributes.dimAmount = 0.0f;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            if (l2.g.b() != null) {
                window.getDecorView().setSystemUiVisibility(4098);
            }
        }
    }

    public void c() {
        this.f56471f0.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_s));
        this.f56472g0.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_popup_bg));
        this.f56473h0.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_popup_bg));
        this.f56474i0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f56475j0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f56476k0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f56479n0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t_popup));
        this.f56477l0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t_popup));
        this.f56478m0.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_l4));
        this.f56476k0.setBackgroundResource(net.easyconn.carman.common.R.drawable.selector_permission_bg);
        this.f56479n0.setBackgroundResource(net.easyconn.carman.common.R.drawable.selector_permission_bg);
        this.f56477l0.setBackgroundResource(net.easyconn.carman.common.R.drawable.selector_permission_bg);
    }

    public void d(i2.h hVar) {
        this.f56480o0 = hVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public void e(String str) {
        f(str, 17);
    }

    public void f(String str, int i7) {
        g(str, 17, true);
    }

    public void g(String str, int i7, boolean z6) {
        this.f56475j0.setGravity(i7);
        this.f56475j0.setText(str);
    }

    public void h(String str) {
        this.f56477l0.setText(str);
    }

    public void i(String str) {
        if (str == null || str.length() <= 0) {
            this.f56474i0.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f56475j0.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) TypedValue.applyDimension(1, 20.0f, getContext().getResources().getDisplayMetrics());
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) TypedValue.applyDimension(1, 20.0f, getContext().getResources().getDisplayMetrics());
            return;
        }
        this.f56474i0.setText(str);
        this.f56474i0.setVisibility(0);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f56475j0.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, getContext().getResources().getDisplayMetrics());
    }

    @Override // android.app.Dialog
    public void setTitle(int i7) {
        i(getContext().getResources().getString(i7));
    }
}
