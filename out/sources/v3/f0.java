package v3;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jaygoo.widget.OnRangeChangedListener;
import com.jaygoo.widget.RangeSeekBar;
import java.math.BigDecimal;
import java.util.Iterator;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.mirror.VM2MirrorControlLayout;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.mirror.vm.VM2RomPresenter;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.FloatUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.ScreenUtils;
import net.easyconn.carman.view.Vm2ProImageView;

/* JADX INFO: loaded from: classes7.dex */
public class f0 extends e2 {
    private TextView A0;
    private String D0;
    private VM2MirrorControlLayout.b E0;
    private net.easyconn.carman.mirror.vm.i.c F0;
    private float G0;
    private LayerStandardTitleView H0;
    private RangeSeekBar I0;
    private TextView J0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConstraintLayout f60399b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ConstraintLayout f60400f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ConstraintLayout f60401g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ConstraintLayout f60402h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ConstraintLayout f60403i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ConstraintLayout f60404j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ImageView f60405k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private View f60406l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Vm2ProImageView f60407m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f60408n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TextView f60409o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f60410p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private TextView f60411q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private TextView f60412r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TextView f60413s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private TextView f60414t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private TextView f60415u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private TextView f60416v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private TextView f60417w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private TextView f60418x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private TextView f60419y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private TextView f60420z0;
    private int B0 = 0;
    private int C0 = 0;
    private final net.easyconn.carman.mirror.vm.i.b K0 = new b();
    private final net.easyconn.carman.common.view.f L0 = new c();

    class b implements net.easyconn.carman.mirror.vm.i.b {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            if (f0.this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4 && f0.this.f60417w0.getVisibility() != 0) {
                f0.this.F0 = net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN;
            } else if (f0.this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3 && f0.this.f60416v0.getVisibility() != 0) {
                f0.this.F0 = net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN;
            } else if (f0.this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9 && f0.this.f60415u0.getVisibility() != 0) {
                f0.this.F0 = net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN;
            } else if (f0.this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1 && f0.this.f60414t0.getVisibility() != 0) {
                f0.this.F0 = net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN;
            }
            f0 f0Var = f0.this;
            f0Var.U(f0Var.F0);
            f0.this.W();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(BigDecimal bigDecimal, net.easyconn.carman.mirror.vm.i.c cVar) {
            L.d("VM2AppSettingsLayer", "setDpiRatio: " + bigDecimal);
            f0.this.G0 = bigDecimal.floatValue();
            f0.this.F0 = cVar;
            f0.this.f60417w0.post(new Runnable() { // from class: v3.h0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60445b.d();
                }
            });
            float dimensionPixelSize = f0.this.getResources().getDimensionPixelSize(R.dimen.t_6);
            int iDp2px = ScreenUtils.dp2px(f0.this.getContext(), 35);
            if (f0.this.I0 != null) {
                f0.this.I0.setProgress(f0.this.G0);
            }
            if (f0.this.f60407m0 != null) {
                int i7 = (int) (iDp2px * f0.this.G0);
                f0.this.f60407m0.a(i7, i7);
            }
            if (f0.this.f60418x0 != null) {
                f0.this.f60418x0.setTextSize(dimensionPixelSize * f0.this.G0);
            }
        }

        @Override // net.easyconn.carman.mirror.vm.i.b
        public void a(String str, final net.easyconn.carman.mirror.vm.i.c cVar, final BigDecimal bigDecimal) {
            L.d(f0.this.TAG(), "onQueryResolutionDpiEnd: " + bigDecimal + " ," + cVar);
            net.easyconn.carman.j.p(new Runnable() { // from class: v3.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60429b.e(bigDecimal, cVar);
                }
            });
        }
    }

    class c extends net.easyconn.carman.common.view.f {

        class a extends MirrorStandardDialog.d {
            a() {
            }

            @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
            public void onEnterClick() throws Throwable {
                net.easyconn.carman.mirror.vm.i.c().g(f0.this.D0, f0.this.F0);
                L.d("VM2AppSettingsLayer", "MDPI:" + f0.this.G0);
                net.easyconn.carman.mirror.vm.i.c().f(f0.this.D0, new BigDecimal((double) f0.this.G0));
                VM2RomPresenter.f56034i.j(f0.this.D0);
                f0.this.V();
                x.J0(f0.this.D0);
            }
        }

        class b extends MirrorStandardDialog.d {
            b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b() {
                VM2RomPresenter.f56034i.n(f0.this.D0);
            }

            @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
            public void onEnterClick() {
                net.easyconn.carman.j.s(new Runnable() { // from class: v3.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60463b.b();
                    }
                });
                net.easyconn.carman.mirror.vm.i.c().a(f0.this.D0);
                f0.this.V();
            }
        }

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSingleClick$0() {
            f0.this.J0.setText(f0.this.X() ? net.easyconn.carman.common.R.string.vm2_setting_remove : net.easyconn.carman.common.R.string.vm2_setting_add);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (id == net.easyconn.carman.ec.R.id.tv_full_screen) {
                f0.this.f60419y0.setEnabled(true);
                f0.this.U(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN);
                f0.this.W();
                return;
            }
            if (id == net.easyconn.carman.ec.R.id.tv_2_1_screen) {
                f0.this.f60419y0.setEnabled(true);
                f0.this.f60413s0.setBackground(null);
                f0.this.U(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1);
                f0.this.W();
                return;
            }
            if (id == net.easyconn.carman.ec.R.id.tv_16_9_screen) {
                f0.this.f60419y0.setEnabled(true);
                f0.this.U(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9);
                f0.this.W();
                return;
            }
            if (id == net.easyconn.carman.ec.R.id.tv_4_3_screen) {
                f0.this.f60419y0.setEnabled(true);
                f0.this.U(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3);
                f0.this.W();
                return;
            }
            if (id == net.easyconn.carman.ec.R.id.tv_3_4_screen) {
                f0.this.f60419y0.setEnabled(true);
                f0.this.U(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4);
                f0.this.W();
                return;
            }
            if (id == net.easyconn.carman.ec.R.id.tv_save) {
                MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorStandardDialog.class);
                if (mirrorStandardDialog != null) {
                    mirrorStandardDialog.setTitle((String) null);
                    mirrorStandardDialog.setContent(net.easyconn.carman.common.R.string.vm2_save_must_restart);
                    mirrorStandardDialog.setCancelText(net.easyconn.carman.common.R.string.button_cancel);
                    mirrorStandardDialog.setEnterText(net.easyconn.carman.common.R.string.vm2_save_and_restart);
                    mirrorStandardDialog.setCanceledOnTouchOutside(false);
                    mirrorStandardDialog.setActionListener(new a());
                    mirrorStandardDialog.show();
                    return;
                }
                return;
            }
            if (id == net.easyconn.carman.ec.R.id.tv_kill_app) {
                VM2RomPresenter.f56034i.j(f0.this.D0);
                f0.this.V();
                return;
            }
            if (id != net.easyconn.carman.ec.R.id.tv_clear_data) {
                if (id == net.easyconn.carman.ec.R.id.tv_add_data) {
                    net.easyconn.carman.mirror.vm.j.a().b(f0.this.D0, true ^ f0.this.X());
                    net.easyconn.carman.j.q(new Runnable() { // from class: v3.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f60449b.lambda$onSingleClick$0();
                        }
                    }, 100L);
                    return;
                }
                return;
            }
            MirrorStandardDialog mirrorStandardDialog2 = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorStandardDialog.class);
            if (mirrorStandardDialog2 != null) {
                mirrorStandardDialog2.setTitle((String) null);
                mirrorStandardDialog2.setContent(net.easyconn.carman.common.R.string.vm2_clear_data);
                mirrorStandardDialog2.setCancelText(net.easyconn.carman.common.R.string.button_cancel);
                mirrorStandardDialog2.setEnterText(net.easyconn.carman.common.R.string.vm2_clear);
                mirrorStandardDialog2.setCanceledOnTouchOutside(false);
                mirrorStandardDialog2.setActionListener(new b());
                mirrorStandardDialog2.show();
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f60428a;

        static {
            int[] iArr = new int[net.easyconn.carman.mirror.vm.i.c.values().length];
            f60428a = iArr;
            try {
                iArr[net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60428a[net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60428a[net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f60428a[net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f60428a[net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(net.easyconn.carman.mirror.vm.i.c cVar) {
        this.F0 = cVar;
        this.f60405k0.post(new Runnable() { // from class: v3.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f60397b.Z();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        net.easyconn.carman.common.base.mirror.f fVarE = net.easyconn.carman.common.base.mirror.h.f().e("Vm2BetaAppLayer");
        if (fVarE != null) {
            net.easyconn.carman.common.base.mirror.h.f().u(fVarE);
            return;
        }
        VM2MirrorControlLayout.b bVar = this.E0;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{R.color.c_t3, R.color.c_t2});
        this.f60413s0.setSelected(this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN);
        this.f60417w0.setSelected(this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4);
        this.f60416v0.setSelected(this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3);
        this.f60415u0.setSelected(this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9);
        this.f60414t0.setSelected(this.F0 == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1);
        TextView textView = this.f60413s0;
        textView.setBackgroundColor(textView.isSelected() ? getContext().getColor(R.color.c_navy) : 0);
        TextView textView2 = this.f60417w0;
        textView2.setBackgroundColor(textView2.isSelected() ? getContext().getColor(R.color.c_navy) : 0);
        TextView textView3 = this.f60416v0;
        textView3.setBackgroundColor(textView3.isSelected() ? getContext().getColor(R.color.c_navy) : 0);
        TextView textView4 = this.f60415u0;
        textView4.setBackgroundColor(textView4.isSelected() ? getContext().getColor(R.color.c_navy) : 0);
        TextView textView5 = this.f60414t0;
        textView5.setBackgroundColor(textView5.isSelected() ? getContext().getColor(R.color.c_navy) : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean X() {
        Iterator it = p2.a.c(getContext()).d().iterator();
        while (it.hasNext()) {
            if (((net.easyconn.custom.home.palace_grid.g) it.next()).f58536a.equals(this.D0 + "-vm2")) {
                return true;
            }
        }
        return false;
    }

    private void Y() {
        L.d(TAG(), "mFullScreenDisplayViewWidth:" + this.B0 + "    mFullScreenDisplayViewHeight:" + this.C0);
        if (this.B0 < this.C0 * 2 || OrientationManager.get().getMirrorRatio() <= 1.0f) {
            this.f60414t0.setVisibility(8);
        }
        if (this.B0 < (this.C0 * 16) / 9.0f || OrientationManager.get().getMirrorRatio() <= 1.0f) {
            this.f60415u0.setVisibility(8);
        }
        if (this.B0 < (this.C0 * 4) / 3.0f || OrientationManager.get().getMirrorRatio() <= 1.0f) {
            this.f60416v0.setVisibility(8);
        }
        if (this.B0 < (this.C0 * 3) / 4.0f || OrientationManager.get().getMirrorRatio() <= 1.0f) {
            this.f60417w0.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z() {
        int width = this.f60405k0.getWidth();
        int height = this.f60405k0.getHeight();
        int i7 = d.f60428a[this.F0.ordinal()];
        if (i7 == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.eraseColor(getContext().getColor(R.color.c_b2_d));
            this.f60405k0.setImageBitmap(bitmapCreateBitmap);
            return;
        }
        if (i7 == 2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((height * 3) / 4, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap2.eraseColor(getContext().getColor(R.color.c_b2_d));
            this.f60405k0.setImageBitmap(bitmapCreateBitmap2);
            return;
        }
        if (i7 == 3) {
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((height * 4) / 3, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap3.eraseColor(getContext().getColor(R.color.c_b2_d));
            this.f60405k0.setImageBitmap(bitmapCreateBitmap3);
        } else if (i7 == 4) {
            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap((height * 16) / 9, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap4.eraseColor(getContext().getColor(R.color.c_b2_d));
            this.f60405k0.setImageBitmap(bitmapCreateBitmap4);
        } else {
            if (i7 != 5) {
                return;
            }
            Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(height * 2, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap5.eraseColor(getContext().getColor(R.color.c_b2_d));
            this.f60405k0.setImageBitmap(bitmapCreateBitmap5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0() {
        this.B0 = this.f60399b.getMeasuredWidth();
        this.C0 = this.f60399b.getMeasuredHeight();
        Y();
        if (e0()) {
            return;
        }
        this.f60405k0.setVisibility(8);
        this.f60402h0.setVisibility(8);
        this.f60406l0.setVisibility(8);
    }

    private boolean e0() {
        return this.f60417w0.getVisibility() == 0 || this.f60416v0.getVisibility() == 0 || this.f60415u0.getVisibility() == 0 || this.f60414t0.getVisibility() == 0;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "VM2AppSettingsLayer";
    }

    public void b0() {
        this.f60402h0.setBackgroundColor(getContext().getColor(R.color.c_b3));
        this.f60408n0.setTextColor(getContext().getColor(R.color.c_t1));
        this.f60411q0.setBackground(getContext().getDrawable(R.drawable.theme_safe_driver_sure_button));
        this.f60412r0.setBackground(getContext().getDrawable(R.drawable.theme_safe_driver_sure_button));
        this.f60420z0.setTextColor(getContext().getColor(R.color.c_t1));
        this.A0.setTextColor(getContext().getColor(R.color.c_t2));
        this.f60403i0.setBackgroundColor(getContext().getColor(R.color.c_mini_bg));
        this.f60405k0.setBackgroundColor(getContext().getColor(R.color.c_mini_bg));
        W();
        this.f60409o0.setTextColor(getContext().getColor(R.color.c_t2));
        this.f60410p0.setTextColor(getContext().getColor(R.color.c_t2));
        this.f60407m0.setColor(getContext().getColor(R.color.c_b2_d));
        this.I0.setProgressDefaultColor(getContext().getColor(R.color.c_search));
        this.I0.setProgressColor(getContext().getColor(R.color.c_search));
        this.I0.setStepsColor(getContext().getColor(R.color.c_search));
        this.I0.setTickMarkTextColor(getContext().getColor(R.color.c_t2));
    }

    public void c0(VM2MirrorControlLayout.b bVar) {
        this.E0 = bVar;
        L.d("VM2AppSettingsLayer", "setOnActionListener: " + bVar);
    }

    public void d0(String str) {
        this.D0 = str;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        if (!OrientationManager.get().isLand(getContext())) {
            return net.easyconn.carman.ec.R.layout.layer_vm2_app_settings_prot;
        }
        if (z1.A().b()) {
            return FloatUtils.splitMirrorWidth >= ScreenUtils.dp2px(getContext(), 472) ? net.easyconn.carman.ec.R.layout.layer_vm2_app_settings : net.easyconn.carman.ec.R.layout.layer_vm2_app_settings_prot;
        }
        return net.easyconn.carman.ec.R.layout.layer_vm2_app_settings;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) throws Throwable {
        super.onCreate(view);
        this.f60399b = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_root);
        this.f60400f0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_bottom);
        this.f60401g0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_top);
        this.f60404j0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_add_space);
        this.f60405k0 = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.im_pro);
        this.f60402h0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_pro);
        this.I0 = (RangeSeekBar) view.findViewById(net.easyconn.carman.ec.R.id.sb_progress);
        this.f60407m0 = (Vm2ProImageView) view.findViewById(net.easyconn.carman.ec.R.id.vm_pro);
        this.f60418x0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_text);
        this.f60403i0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_dpi);
        this.f60409o0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_min);
        this.f60410p0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_max);
        this.f60406l0 = view.findViewById(net.easyconn.carman.ec.R.id.v_line);
        this.H0 = (LayerStandardTitleView) view.findViewById(net.easyconn.carman.ec.R.id.lt_title);
        this.f60420z0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_dis_setting);
        this.H0.setTitle(getContext().getString(net.easyconn.carman.common.R.string.vm_settings_app));
        this.H0.setTitleGravity(8388611);
        this.f60408n0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_app_name);
        this.f60411q0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_kill_app);
        this.f60412r0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_clear_data);
        this.f60413s0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_full_screen);
        this.f60414t0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_2_1_screen);
        TextView textView = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_desc);
        this.A0 = textView;
        textView.setVisibility(8);
        this.f60415u0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_16_9_screen);
        this.f60416v0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_4_3_screen);
        this.f60417w0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_3_4_screen);
        this.J0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_add_data);
        OutlineProvider.clipRoundRect(this.f60400f0, getResources().getDimension(R.dimen.r_3));
        OutlineProvider.clipRoundRect(this.f60401g0, getResources().getDimension(R.dimen.r_3));
        OutlineProvider.clipRoundRect(this.f60402h0, getResources().getDimension(R.dimen.r_3));
        OutlineProvider.clipRoundRect(this.f60404j0, getResources().getDimension(R.dimen.r_3));
        this.f60419y0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_save);
        this.f60413s0.setOnClickListener(this.L0);
        this.f60414t0.setOnClickListener(this.L0);
        this.f60415u0.setOnClickListener(this.L0);
        this.f60416v0.setOnClickListener(this.L0);
        this.f60417w0.setOnClickListener(this.L0);
        this.J0.setOnClickListener(this.L0);
        this.f60411q0.setOnClickListener(this.L0);
        this.f60412r0.setOnClickListener(this.L0);
        this.f60419y0.setOnClickListener(this.L0);
        this.f60399b.post(new Runnable() { // from class: v3.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f60396b.a0();
            }
        });
        for (WhiteAndBlackAppListResponse.AppListBean appListBean : VM2AppApi.f56023d.f()) {
            if (appListBean.getPackageName().equals(this.D0)) {
                this.f60408n0.setText(appListBean.getAppName());
            }
        }
        net.easyconn.carman.mirror.vm.i.c().i(this.K0);
        net.easyconn.carman.mirror.vm.i.c().h(this.D0);
        this.I0.setOnRangeChangedListener(new a(ScreenUtils.dp2px(getContext(), 35), getResources().getDimensionPixelSize(R.dimen.t_6)));
        OutlineProvider.clipRoundRect(this.f60413s0, getResources().getDimension(R.dimen.r_3));
        OutlineProvider.clipRoundRect(this.f60414t0, getResources().getDimension(R.dimen.r_3));
        OutlineProvider.clipRoundRect(this.f60415u0, getResources().getDimension(R.dimen.r_3));
        OutlineProvider.clipRoundRect(this.f60416v0, getResources().getDimension(R.dimen.r_3));
        OutlineProvider.clipRoundRect(this.f60417w0, getResources().getDimension(R.dimen.r_3));
        b0();
        this.J0.setText(X() ? net.easyconn.carman.common.R.string.vm2_setting_remove : net.easyconn.carman.common.R.string.vm2_setting_add);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        net.easyconn.carman.mirror.vm.i.c().i(null);
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStart() {
        super.onSplitMirrorStart();
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStop() {
        super.onSplitMirrorStop();
    }

    class a implements OnRangeChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f60422b;

        a(int i7, float f7) {
            this.f60421a = i7;
            this.f60422b = f7;
        }

        @Override // com.jaygoo.widget.OnRangeChangedListener
        public void onRangeChanged(RangeSeekBar rangeSeekBar, float f7, float f8, boolean z6) {
            L.d(f0.this.TAG(), "onRangeChanged: " + f7 + ", isFromUser: " + z6);
            if (f0.this.G0 == 0.0f) {
                f0.this.G0 = f7;
            } else if (f0.this.G0 == f7) {
                return;
            }
            int i7 = (int) (this.f60421a * f7);
            f0.this.f60418x0.setTextSize(this.f60422b * f7);
            f0.this.f60407m0.a(i7, i7);
            f0.this.G0 = f7;
            f0.this.f60419y0.setEnabled(true);
        }

        @Override // com.jaygoo.widget.OnRangeChangedListener
        public void onStartTrackingTouch(RangeSeekBar rangeSeekBar, boolean z6) {
        }

        @Override // com.jaygoo.widget.OnRangeChangedListener
        public void onStopTrackingTouch(RangeSeekBar rangeSeekBar, boolean z6) {
        }
    }
}
