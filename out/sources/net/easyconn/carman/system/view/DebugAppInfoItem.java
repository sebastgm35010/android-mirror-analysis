package net.easyconn.carman.system.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.system.R;

/* JADX INFO: loaded from: classes8.dex */
public class DebugAppInfoItem extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f57413b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f57414f0;

    public DebugAppInfoItem(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DebugAppInfoItem(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.debug_app_info_item, this);
        this.f57413b = (TextView) findViewById(R.id.tv_title);
        TextView textView = (TextView) findViewById(R.id.tv_description);
        this.f57414f0 = textView;
        textView.setText(f2.b.g(context));
    }
}
