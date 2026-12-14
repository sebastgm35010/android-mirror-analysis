package net.easyconn.carman.mirror;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.BidiFormatter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class LayerBorwseTitleView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f55570b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f55571f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ImageView f55572g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView f55573h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ImageView f55574i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f55575j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private EditText f55576k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f55577l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.c0 f55578m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.d0 f55579n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.e0 f55580o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.f0 f55581p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.h0 f55582q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.g0 f55583r0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerBorwseTitleView.this.f55578m0 != null) {
                LayerBorwseTitleView.this.f55578m0.onBackClick();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerBorwseTitleView.this.f55580o0 != null) {
                LayerBorwseTitleView.this.f55580o0.a();
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerBorwseTitleView.this.f55581p0 != null) {
                LayerBorwseTitleView.this.f55581p0.a();
            }
        }
    }

    class d extends net.easyconn.carman.common.view.f {
        d() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerBorwseTitleView.this.f55583r0 != null) {
                LayerBorwseTitleView.this.f55583r0.a();
            }
        }
    }

    class e extends net.easyconn.carman.common.view.f {
        e() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerBorwseTitleView.this.f55582q0 != null) {
                LayerBorwseTitleView.this.f55582q0.a();
            }
        }
    }

    class f extends net.easyconn.carman.common.view.f {
        f() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerBorwseTitleView.this.f55579n0 != null) {
                LayerBorwseTitleView.this.f55579n0.a();
            }
        }
    }

    class g extends net.easyconn.carman.common.view.f {
        g() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            net.easyconn.carman.common.base.mirror.d0 unused = LayerBorwseTitleView.this.f55579n0;
        }
    }

    public LayerBorwseTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public String getInputText() {
        EditText editText = this.f55576k0;
        return editText != null ? editText.getText().toString().trim() : "";
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void setInputTextHint(String str) {
        L.d("LayerBorwseTitleView", "textHint = " + str);
        String strUnicodeWrap = BidiFormatter.getInstance().unicodeWrap(str);
        EditText editText = this.f55576k0;
        if (editText != null) {
            editText.setText(strUnicodeWrap);
            this.f55576k0.setSelection(strUnicodeWrap.length());
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void setIv_backImage(int i7) {
        ImageView imageView = this.f55570b;
        if (imageView != null) {
            imageView.setImageDrawable(getContext().getDrawable(i7));
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void setIv_forwardImage(int i7) {
        ImageView imageView = this.f55571f0;
        if (imageView != null) {
            imageView.setImageDrawable(getContext().getDrawable(i7));
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void setIv_homeImage(int i7) {
        ImageView imageView = this.f55572g0;
        if (imageView != null) {
            imageView.setImageDrawable(getContext().getDrawable(i7));
        }
    }

    public void setTitleBackClickListener(@Nullable net.easyconn.carman.common.base.mirror.c0 c0Var) {
        this.f55578m0 = c0Var;
    }

    public void setTitleCollectClickListener(@Nullable net.easyconn.carman.common.base.mirror.d0 d0Var) {
        this.f55579n0 = d0Var;
    }

    public void setTitleForwardClickListener(@Nullable net.easyconn.carman.common.base.mirror.e0 e0Var) {
        this.f55580o0 = e0Var;
    }

    public void setTitleHomePageClickListener(@Nullable net.easyconn.carman.common.base.mirror.f0 f0Var) {
        this.f55581p0 = f0Var;
    }

    public void setTitleKeyBoardClickListener(@Nullable net.easyconn.carman.common.base.mirror.g0 g0Var) {
        this.f55583r0 = g0Var;
    }

    public void setTitleResolutionClickListener(@Nullable net.easyconn.carman.common.base.mirror.h0 h0Var) {
        this.f55582q0 = h0Var;
    }

    public void u() {
        this.f55578m0 = null;
        this.f55579n0 = null;
        this.f55580o0 = null;
        this.f55581p0 = null;
        this.f55582q0 = null;
        this.f55583r0 = null;
    }

    public void v(boolean z6) {
        this.f55576k0.setVisibility(z6 ? 0 : 8);
    }

    public void w(boolean z6) {
        ImageView imageView = this.f55573h0;
        if (imageView != null) {
            if (z6) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void x(boolean z6) {
        this.f55575j0.setVisibility(z6 ? 0 : 8);
        this.f55574i0.setVisibility(z6 ? 0 : 8);
    }

    public void y(boolean z6) {
        this.f55577l0 = z6;
        if (z6) {
            this.f55575j0.setImageResource(R.drawable.theme_ivi_common_title_ic_collect_webview_selected);
        } else {
            this.f55575j0.setImageResource(R.drawable.theme_ivi_common_title_ic_collect);
        }
    }

    public LayerBorwseTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, net.easyconn.carman.common.R.layout.layer_browse_title_view, this);
        this.f55570b = (ImageView) findViewById(net.easyconn.carman.common.R.id.iv_back);
        this.f55571f0 = (ImageView) findViewById(net.easyconn.carman.common.R.id.iv_forward);
        this.f55572g0 = (ImageView) findViewById(net.easyconn.carman.common.R.id.iv_home);
        this.f55573h0 = (ImageView) findViewById(net.easyconn.carman.common.R.id.iv_keyboard);
        this.f55574i0 = (ImageView) findViewById(net.easyconn.carman.common.R.id.iv_resolution);
        this.f55575j0 = (ImageView) findViewById(net.easyconn.carman.common.R.id.iv_collet);
        this.f55576k0 = (EditText) findViewById(net.easyconn.carman.common.R.id.et_input);
        this.f55570b.setOnClickListener(new a());
        this.f55571f0.setOnClickListener(new b());
        this.f55572g0.setOnClickListener(new c());
        this.f55573h0.setOnClickListener(new d());
        this.f55574i0.setOnClickListener(new e());
        this.f55575j0.setOnClickListener(new f());
        this.f55576k0.setOnClickListener(new g());
        y(this.f55577l0);
        setBackgroundColor(getContext().getColor(R.color.c_bg));
        this.f55573h0.setImageResource(R.drawable.theme_ivi_common_title_ic_keyboard_browser);
        this.f55574i0.setImageResource(R.drawable.theme_ivi_common_title_ic_resolution);
        this.f55576k0.setBackgroundResource(R.drawable.theme_bg_radius_button_browse_input);
        this.f55576k0.setTextColor(getContext().getColor(R.color.c_t2));
        this.f55576k0.setHintTextColor(getContext().getColor(R.color.c_t2));
    }
}
