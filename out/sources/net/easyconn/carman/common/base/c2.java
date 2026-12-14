package net.easyconn.carman.common.base;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c2 extends d {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f54219f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f54220g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f54221h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f54222i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View.OnClickListener f54223j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private View.OnClickListener f54224k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final net.easyconn.carman.common.view.f f54225l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final net.easyconn.carman.common.view.f f54226m0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            c2.this.dismiss();
            if (c2.this.f54223j0 != null) {
                c2.this.f54223j0.onClick(view);
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            c2.this.dismiss();
            if (c2.this.f54224k0 != null) {
                c2.this.f54224k0.onClick(view);
            }
        }
    }

    private c2(Context context, int i7) {
        super(context, i7);
        this.f54225l0 = new a();
        this.f54226m0 = new b();
    }

    private void h() {
        this.f54222i0.setOnClickListener(this.f54225l0);
        this.f54221h0.setOnClickListener(this.f54226m0);
    }

    private void i() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        attributes.alpha = 1.0f;
        attributes.dimAmount = 0.8f;
        attributes.width = (int) (getContext().getResources().getDisplayMetrics().widthPixels * 0.8f);
        attributes.height = -2;
        window.setAttributes(attributes);
    }

    private void j() {
        View viewFindViewById = findViewById(R.id.root_dialog_view);
        this.f54219f0 = (TextView) findViewById(R.id.tv_title);
        this.f54220g0 = (TextView) findViewById(R.id.tv_content);
        this.f54221h0 = (TextView) findViewById(R.id.tv_cancel);
        this.f54222i0 = (TextView) findViewById(R.id.tv_enter);
        OutlineProvider.clipRoundRect(viewFindViewById, net.easyconn.carman.theme.dark.R.dimen.r_2);
    }

    protected String c() {
        return getContext().getString(R.string.auto_dialog_cancel);
    }

    protected abstract String d();

    protected String e() {
        return getContext().getString(R.string.auto_dialog_ok);
    }

    protected abstract String f();

    public void g() {
        this.f54221h0.setVisibility(8);
    }

    public void k(View.OnClickListener onClickListener) {
        this.f54224k0 = onClickListener;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f54223j0 = onClickListener;
    }

    public void m() {
        this.f54221h0.setVisibility(0);
    }

    @Override // net.easyconn.carman.common.base.d, android.app.Dialog
    public void show() {
        this.f54219f0.setText(f());
        this.f54220g0.setText(d());
        this.f54222i0.setText(e());
        this.f54221h0.setText(c());
        super.show();
    }

    public c2(Context context) {
        this(context, R.style.SystemStyleDialog);
        setContentView(R.layout.dialog_system_style);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        i();
        j();
        h();
    }
}
