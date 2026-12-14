package net.easyconn.carman.system.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.checkbox.MaterialCheckBox;
import net.easyconn.carman.system.R;

/* JADX INFO: loaded from: classes8.dex */
public class DebugCheckedItem extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f57415b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f57416f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f57417g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private MaterialCheckBox f57418h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private c f57419i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f57420j0;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DebugCheckedItem.this.f57419i0 != null) {
                DebugCheckedItem.this.f57419i0.a();
            }
        }
    }

    class b implements CompoundButton.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
            if (DebugCheckedItem.this.f57419i0 != null) {
                DebugCheckedItem.this.f57419i0.b(z6);
            }
        }
    }

    public interface c {
        default void a() {
        }

        void b(boolean z6);
    }

    public DebugCheckedItem(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void p(String str, String str2) {
        this.f57416f0.setText(str);
        this.f57417g0.setText(str2);
    }

    public void setChecked(boolean z6) {
        this.f57418h0.setOnCheckedChangeListener(null);
        this.f57418h0.setChecked(z6);
        this.f57418h0.setOnCheckedChangeListener(this.f57420j0);
    }

    public void setOnActionListener(c cVar) {
        this.f57419i0 = cVar;
    }

    public DebugCheckedItem(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57420j0 = new b();
        View.inflate(context, R.layout.debug_checked_item, this);
        this.f57415b = findViewById(R.id.v_card);
        this.f57416f0 = (TextView) findViewById(R.id.tv_title);
        this.f57417g0 = (TextView) findViewById(R.id.tv_description);
        this.f57418h0 = (MaterialCheckBox) findViewById(R.id.v_checked);
        this.f57415b.setOnClickListener(new a());
        this.f57418h0.setOnCheckedChangeListener(this.f57420j0);
    }
}
