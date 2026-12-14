package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes7.dex */
public abstract class VirtualScreenRoot extends ConstraintLayout implements i0 {
    public VirtualScreenRoot(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void o();

    public boolean p() {
        return false;
    }

    public void q() {
    }

    public abstract void r();

    public abstract void s();

    public void t(Context context) {
    }

    public VirtualScreenRoot(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
