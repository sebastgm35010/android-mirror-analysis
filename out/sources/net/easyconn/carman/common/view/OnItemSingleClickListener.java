package net.easyconn.carman.common.view;

import android.os.SystemClock;
import android.view.View;
import android.widget.AdapterView;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class OnItemSingleClickListener implements AdapterView.OnItemClickListener {
    private static final long MIN_CLICK_INTERVAL = 600;
    public static final String TAG = "OnItemSingleClickListener";
    private long mLastClickTime;
    private long min_interval;

    public OnItemSingleClickListener() {
        this.min_interval = MIN_CLICK_INTERVAL;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i7, long j7) {
        if (this.min_interval == 0) {
            i1.onAction(NewMotion.GLOBAL_CLICK.value, f.getViewPath(view));
            onItemSingleClick(adapterView, view, i7, j7);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j8 = jUptimeMillis - this.mLastClickTime;
        this.mLastClickTime = jUptimeMillis;
        if (j8 > this.min_interval) {
            onItemSingleClick(adapterView, view, i7, j7);
            this.mLastClickTime = jUptimeMillis;
            i1.onAction(NewMotion.GLOBAL_CLICK.value, f.getViewPath(view));
        } else {
            L.d(TAG, "skip:" + view.toString());
        }
    }

    public abstract void onItemSingleClick(AdapterView<?> adapterView, View view, int i7, long j7);

    public OnItemSingleClickListener(int i7) {
        this.min_interval = i7;
    }
}
