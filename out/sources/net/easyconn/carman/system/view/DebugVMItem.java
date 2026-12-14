package net.easyconn.carman.system.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textview.MaterialTextView;
import net.easyconn.carman.system.R;

/* JADX INFO: loaded from: classes8.dex */
public class DebugVMItem extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f57428b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final MaterialCheckBox f57429f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final MaterialButton f57430g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final MaterialButton f57431h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final MaterialTextView f57432i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final CompoundButton.OnCheckedChangeListener f57433j0;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
            if (DebugVMItem.this.f57428b != null) {
                DebugVMItem.this.f57428b.b(z6);
            }
        }
    }

    public interface b {
        void a();

        void b(boolean z6);

        void c();
    }

    public DebugVMItem(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void r() {
        this.f57429f0.setOnCheckedChangeListener(this.f57433j0);
        this.f57430g0.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.system.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57438b.s(view);
            }
        });
        this.f57431h0.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.system.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57439b.t(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        b bVar = this.f57428b;
        if (bVar != null) {
            bVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        b bVar = this.f57428b;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void setChecked(boolean z6) {
        this.f57429f0.setOnCheckedChangeListener(null);
        this.f57429f0.setChecked(z6);
        this.f57429f0.setOnCheckedChangeListener(this.f57433j0);
    }

    public void setLocalRomInfo(String str) {
        this.f57432i0.setText(str);
    }

    public void setOnActionListener(b bVar) {
        this.f57428b = bVar;
    }

    public DebugVMItem(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57433j0 = new a();
        View.inflate(context, R.layout.debug_vm_item, this);
        this.f57429f0 = (MaterialCheckBox) findViewById(R.id.v_checked);
        this.f57430g0 = (MaterialButton) findViewById(R.id.btn_debug_vm);
        this.f57431h0 = (MaterialButton) findViewById(R.id.btn_local_rom);
        this.f57432i0 = (MaterialTextView) findViewById(R.id.tv_local_rom);
        r();
    }
}
