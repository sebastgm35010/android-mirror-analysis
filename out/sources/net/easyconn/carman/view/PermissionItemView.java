package net.easyconn.carman.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class PermissionItemView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f58024b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f58025f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f58026g0;

    public PermissionItemView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void o(Context context, AttributeSet attributeSet) {
        this.f58024b = (ImageView) findViewById(R.id.img_icon);
        this.f58025f0 = (TextView) findViewById(R.id.tv_title);
        this.f58026g0 = (TextView) findViewById(R.id.tv_content);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.permission_item_view);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.permission_item_view_permission_icon);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.permission_item_view_permission_title);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.permission_item_view_permission_content);
        typedArrayObtainStyledAttributes.recycle();
        this.f58024b.setImageDrawable(drawable);
        this.f58025f0.setText(string);
        this.f58026g0.setText(string2);
    }

    public PermissionItemView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.permission_item_info, this);
        o(context, attributeSet);
    }
}
