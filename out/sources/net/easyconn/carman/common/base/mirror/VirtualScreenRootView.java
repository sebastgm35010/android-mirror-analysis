package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes7.dex */
public abstract class VirtualScreenRootView extends ConstraintLayout {
    public VirtualScreenRootView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Nullable
    public MirrorDialog getCurrentDialog() {
        return null;
    }

    public int getPageIndex() {
        return -100;
    }

    public int getPageSize() {
        return -100;
    }

    public VirtualScreenRootView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
