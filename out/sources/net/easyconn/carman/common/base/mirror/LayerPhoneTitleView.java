package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class LayerPhoneTitleView extends LayerTitleView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ImageView f54427f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TextView f54428g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final EditText f54429h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final ImageView f54430i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private b0 f54431j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private b0 f54432k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private b0 f54433l0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerPhoneTitleView.this.f54431j0 != null) {
                LayerPhoneTitleView.this.f54431j0.onActionClick(LayerPhoneTitleView.this.f54427f0);
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerPhoneTitleView.this.f54432k0 != null) {
                LayerPhoneTitleView.this.f54432k0.onActionClick(LayerPhoneTitleView.this.f54430i0);
            }
        }
    }

    class c implements View.OnLongClickListener {
        c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (LayerPhoneTitleView.this.f54433l0 == null) {
                return true;
            }
            LayerPhoneTitleView.this.f54433l0.onActionClick(LayerPhoneTitleView.this.f54430i0);
            return true;
        }
    }

    public LayerPhoneTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EditText getEditText() {
        return this.f54429h0;
    }

    public void setBackClickListener(@Nullable b0 b0Var) {
        this.f54431j0 = b0Var;
    }

    public void setOnDeleteClickListener(b0 b0Var) {
        this.f54432k0 = b0Var;
    }

    public void setOnDeleteLongClickListener(b0 b0Var) {
        this.f54433l0 = b0Var;
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public LayerPhoneTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_phone_title_view, this);
        ImageView imageView = (ImageView) findViewById(R.id.iv_back);
        this.f54427f0 = imageView;
        this.f54428g0 = (TextView) findViewById(R.id.tv_title);
        EditText editText = (EditText) findViewById(R.id.et_input);
        this.f54429h0 = editText;
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_delete);
        this.f54430i0 = imageView2;
        if (imageView != null) {
            imageView.setOnClickListener(new a());
        }
        imageView2.setOnClickListener(new b(0));
        imageView2.setOnLongClickListener(new c());
        editText.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        imageView2.setImageDrawable(ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_tel_title_ic_backspace));
    }

    public void setTitle(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f54428g0.setText(str);
    }
}
