package net.easyconn.carman.google.map.layer;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.layer.MirrorSetDriver;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorSetDriver extends BaseFloatChildView {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private RadioGroup f55434i0;

    public MirrorSetDriver(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean G(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(RadioGroup radioGroup, int i7) {
        h3.i iVar;
        h3.i.b bVar;
        if (i7 == R.id.rg_display_1) {
            iVar = h3.i.f47803a;
            bVar = h3.i.b.AUTO;
        } else if (i7 == R.id.rg_display_2) {
            iVar = h3.i.f47803a;
            bVar = h3.i.b.LIGHT;
        } else {
            if (i7 != R.id.rg_display_3) {
                return;
            }
            iVar = h3.i.f47803a;
            bVar = h3.i.b.DARK;
        }
        iVar.n(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        this.f55323b.r(this);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public String C() {
        return "MirrorSetDriver";
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public int getLayoutId() {
        return R.layout.google_set_view;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void q(Context context) {
        RadioGroup radioGroup;
        int i7;
        if (getContext() instanceof Activity) {
            TranslucentStatusUtil.applyStatusBarPadding(findViewById(R.id.cl_container));
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: e3.b1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MirrorSetDriver.G(view, motionEvent);
            }
        });
        RadioGroup radioGroup2 = (RadioGroup) findViewById(R.id.rg_display_mode);
        this.f55434i0 = radioGroup2;
        radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: e3.c1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup3, int i8) {
                MirrorSetDriver.H(radioGroup3, i8);
            }
        });
        h3.i.b bVarF = h3.i.f47803a.f();
        L.d("MirrorSetDriver", "theme:" + bVarF);
        if (bVarF == h3.i.b.AUTO) {
            radioGroup = this.f55434i0;
            i7 = R.id.rg_display_1;
        } else {
            if (bVarF != h3.i.b.LIGHT) {
                if (bVarF == h3.i.b.DARK) {
                    radioGroup = this.f55434i0;
                    i7 = R.id.rg_display_3;
                }
                findViewById(R.id.im_back).setOnClickListener(new View.OnClickListener() { // from class: e3.d1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f47345b.I(view);
                    }
                });
            }
            radioGroup = this.f55434i0;
            i7 = R.id.rg_display_2;
        }
        radioGroup.check(i7);
        findViewById(R.id.im_back).setOnClickListener(new View.OnClickListener() { // from class: e3.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47345b.I(view);
            }
        });
    }

    public MirrorSetDriver(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorSetDriver(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
