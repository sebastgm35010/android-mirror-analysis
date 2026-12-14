package net.easyconn.carman.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SystemWindowManager;

/* JADX INFO: loaded from: classes8.dex */
public class MotoKeyInvalidView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f57991b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f57992f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ImageView f57993g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f57994h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f57995i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f57996j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ProgressBar f57997k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f57998l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f57999m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ViewGroup f58000n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ViewGroup f58001o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ViewGroup f58002p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private v2.a f58003q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final u2.a f58004r0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MotoKeyInvalidView.this.getContext() instanceof Activity) {
                ((Activity) MotoKeyInvalidView.this.getContext()).finish();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MotoKeyInvalidView.this.f58000n0.setVisibility(0);
            net.easyconn.carman.ecsdk.a.i().h(MotoKeyInvalidView.this.f58004r0);
        }
    }

    class c extends u2.a {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i() {
            MotoKeyInvalidView.this.f58000n0.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j() {
            MotoKeyInvalidView.this.f58000n0.setVisibility(8);
            MotoKeyInvalidView.this.setCurrentState(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k() {
            MotoKeyInvalidView.this.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l() {
            MotoKeyInvalidView.this.f58000n0.setVisibility(8);
            MotoKeyInvalidView.this.setCurrentState(true);
        }

        @Override // u2.a
        public void a() {
            L.ps("MotoKeyInvalidView", "onFirstShowLoading ");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.v0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58388b.i();
                }
            });
        }

        @Override // u2.a
        public void b() {
            L.ps("MotoKeyInvalidView", "onInitFail ");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.y0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58395b.j();
                }
            });
        }

        @Override // u2.a
        public void c() {
            L.ps("MotoKeyInvalidView", "onInitSuccess");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.w0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58389b.k();
                }
            });
            if (MotoKeyInvalidView.this.f58003q0 != null) {
                MotoKeyInvalidView.this.f58003q0.onSuccess();
            }
        }

        @Override // u2.a
        public void d() {
            L.ps("MotoKeyInvalidView", "onTimeOut");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58393b.l();
                }
            });
        }
    }

    public MotoKeyInvalidView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void initView() {
        this.f57991b = (ImageView) findViewById(R.id.iv_back);
        this.f57992f0 = (ImageView) findViewById(R.id.iv_invalid);
        this.f57994h0 = (TextView) findViewById(R.id.tv_invalid);
        this.f58000n0 = (ViewGroup) findViewById(R.id.root_dialog_loading_view);
        this.f57997k0 = (ProgressBar) findViewById(R.id.view_loading_progress);
        this.f57998l0 = (TextView) findViewById(R.id.tv_msg);
        this.f58001o0 = (ViewGroup) findViewById(R.id.ll_verify_fail);
        this.f58002p0 = (ViewGroup) findViewById(R.id.csl_net_error);
        this.f57993g0 = (ImageView) findViewById(R.id.iv_net_error);
        this.f57995i0 = (TextView) findViewById(R.id.tv_net_error);
        this.f57996j0 = (TextView) findViewById(R.id.tv_retry);
        this.f57998l0.setText(com.carbit.map.language.R.string.loading);
    }

    private void r() {
        this.f57991b.setOnClickListener(new a());
        this.f57996j0.setOnClickListener(new b());
    }

    public void s() {
        this.f58000n0.setVisibility(8);
        int i7 = this.f57999m0;
        if (i7 == 3) {
            this.f58002p0.setVisibility(0);
            this.f58001o0.setVisibility(8);
        } else if (i7 == 2) {
            this.f58002p0.setVisibility(8);
            this.f58001o0.setVisibility(0);
            this.f57994h0.setText(net.easyconn.carman.common.R.string.moto_key_check_datetime);
        } else {
            this.f58002p0.setVisibility(8);
            this.f58001o0.setVisibility(0);
            this.f57994h0.setText(net.easyconn.carman.common.R.string.moto_key_check_fail);
        }
        L.ps("MotoKeyInvalidView", "initValidState verifyType = " + this.f57999m0);
    }

    public void setCurrentState(boolean z6) {
        if (z6) {
            this.f57999m0 = 3;
        } else if (m2.e.h().o()) {
            this.f57999m0 = 2;
        } else {
            this.f57999m0 = 1;
        }
        L.ps("MotoKeyInvalidView", "verifyType = " + this.f57999m0 + "isTimeOut = " + z6);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58384b.s();
            }
        });
    }

    public void setValidListener(v2.a aVar) {
        this.f58003q0 = aVar;
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        L.d("MotoKeyInvalidView", "setVisibility visibility = " + i7);
        SystemWindowManager.INSTANCE.applyWindowBackground(getContext(), !(i7 != 0 ? ((BaseActivity) getContext()).t().getTopPageType() == null && net.easyconn.carman.common.base.mirror.h.f().k() == null : false));
    }

    public MotoKeyInvalidView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f58004r0 = new c();
        View.inflate(context, R.layout.view_moto_key_invalid, this);
        initView();
        r();
        setCurrentState(false);
    }
}
