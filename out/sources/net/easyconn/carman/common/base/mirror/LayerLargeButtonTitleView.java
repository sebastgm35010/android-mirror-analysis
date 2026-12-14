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
public class LayerLargeButtonTitleView extends LayerTitleView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TextView f54414f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TextView f54415g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private b0 f54416h0;

    class a extends net.easyconn.carman.common.view.f {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerLargeButtonTitleView.this.f54416h0 != null) {
                LayerLargeButtonTitleView.this.f54416h0.onActionClick(LayerLargeButtonTitleView.this.f54415g0);
            }
        }
    }

    public LayerLargeButtonTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void q(TextView textView, Drawable drawable) {
        if (drawable != null) {
            textView.setBackground(drawable);
        }
    }

    public void r(TextView textView, int i7) {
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
        this.f54415g0.setText(str);
    }

    public void setButtonVisibility(int i7) {
        r(this.f54415g0, i7);
    }

    public void setOnButtonClickListener(b0 b0Var) {
        this.f54416h0 = b0Var;
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public LayerLargeButtonTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_large_button_title_view, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LayerLargeButtonTitleView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.LayerLargeButtonTitleView_titleName);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.LayerLargeButtonTitleView_buttonText);
        typedArrayObtainStyledAttributes.getResourceId(R.styleable.LayerLargeButtonTitleView_buttonBackground, 0);
        int i8 = typedArrayObtainStyledAttributes.getInt(R.styleable.LayerLargeButtonTitleView_buttonVisibility, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f54414f0 = (TextView) findViewById(R.id.tv_title);
        TextView textView = (TextView) findViewById(R.id.tv_action);
        this.f54415g0 = textView;
        textView.setOnClickListener(new a(0));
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
        this.f54414f0.setText(str);
    }

    public void setButtonBackground(@Nullable Drawable drawable) {
        q(this.f54415g0, drawable);
    }
}
