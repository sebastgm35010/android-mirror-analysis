package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.res.ResourcesCompat;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class LayerButtonTitleView extends LayerTitleView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final View f54407f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TextView f54408g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final TextView f54409h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private c0 f54410i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private b0 f54411j0;

    class a extends net.easyconn.carman.common.view.f {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerButtonTitleView.this.f54410i0 == null) {
                h.f().v();
            } else {
                LayerButtonTitleView.this.f54410i0.onBackClick();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerButtonTitleView.this.f54411j0 != null) {
                LayerButtonTitleView.this.f54411j0.onActionClick(LayerButtonTitleView.this.f54409h0);
            }
        }
    }

    public LayerButtonTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void r(TextView textView, Drawable drawable) {
        if (drawable != null) {
            textView.setBackground(drawable);
        }
    }

    public void s(TextView textView, int i7) {
        textView.setVisibility(i7);
    }

    public void setButtonBackground(@DrawableRes int i7) {
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), i7, null);
        if (drawable != null) {
            setButtonBackground(drawable);
        }
    }

    public void setButtonText(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f54409h0.setText(str);
    }

    public void setButtonVisibility(int i7) {
        s(this.f54409h0, i7);
    }

    public void setOnButtonClickListener(b0 b0Var) {
        this.f54411j0 = b0Var;
    }

    public void setOnTitleBackClickListener(c0 c0Var) {
        this.f54410i0 = c0Var;
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public LayerButtonTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_button_title_view, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LayerButtonTitleView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.LayerButtonTitleView_titleName);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.LayerButtonTitleView_buttonText);
        typedArrayObtainStyledAttributes.getResourceId(R.styleable.LayerButtonTitleView_buttonBackground, 0);
        int i8 = typedArrayObtainStyledAttributes.getInt(R.styleable.LayerButtonTitleView_buttonVisibility, 0);
        typedArrayObtainStyledAttributes.recycle();
        View viewFindViewById = findViewById(R.id.v_back);
        this.f54407f0 = viewFindViewById;
        this.f54408g0 = (TextView) findViewById(R.id.tv_title);
        TextView textView = (TextView) findViewById(R.id.tv_action);
        this.f54409h0 = textView;
        viewFindViewById.setOnClickListener(new a(0));
        textView.setOnClickListener(new b(0));
        if (text != null) {
            setTitle(text.toString());
        }
        setButtonText(string);
        setButtonVisibility(i8);
    }

    public void setTitle(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f54408g0.setText(str);
    }

    public void setButtonBackground(@Nullable Drawable drawable) {
        r(this.f54409h0, drawable);
    }
}
