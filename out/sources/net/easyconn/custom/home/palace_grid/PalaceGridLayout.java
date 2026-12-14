package net.easyconn.custom.home.palace_grid;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.custom.home.R;

/* JADX INFO: loaded from: classes8.dex */
public class PalaceGridLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PalaceGridHolder f58495b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    final PalaceGridPager f58496f0;

    public PalaceGridLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final PalaceGridHolder getHolder() {
        return this.f58495b;
    }

    public void setViewPagerPositon(int i7) {
        this.f58496f0.setCurrentItem(i7);
    }

    public PalaceGridLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layout_palace_grid, this);
        PalaceGridPager palaceGridPager = (PalaceGridPager) findViewById(R.id.draggable_grid);
        this.f58496f0 = palaceGridPager;
        this.f58495b = new PalaceGridHolder(palaceGridPager);
    }
}
