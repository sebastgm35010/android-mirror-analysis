package net.easyconn.carman.common.view;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.HashMap;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f implements View.OnClickListener {
    public static final int GLOBAL_MIN_CLICK_INTERVAL = 400;
    public static final int MIN_CLICK_INTERVAL = 600;
    private static final String TAG = "f";
    protected static long gLastClickTime;
    private static HashMap<String, Long> mSingleClickByName = new HashMap<>();
    protected long mLastClickTime;
    private long min_interval;
    private String mlockKey;

    public f() {
        this.min_interval = 600L;
    }

    public static String getViewPath(@NonNull View view) {
        return getViewPath(view, 2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NonNull View view) {
        Long l6;
        if (this.min_interval == 0) {
            i1.onAction(NewMotion.GLOBAL_CLICK.value, getViewPath(view));
            onSingleClick(view);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jLongValue = jUptimeMillis - this.mLastClickTime;
        String str = this.mlockKey;
        if (str != null && (l6 = mSingleClickByName.get(str)) != null && l6.longValue() > this.mLastClickTime) {
            jLongValue = jUptimeMillis - l6.longValue();
        }
        long j7 = jUptimeMillis - gLastClickTime;
        if (jLongValue <= this.min_interval) {
            L.d(TAG, jLongValue + " skip:" + view.toString());
            return;
        }
        if (j7 <= 400) {
            L.d(TAG, j7 + " Global skip:" + view.toString());
            return;
        }
        onSingleClick(view);
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        this.mLastClickTime = jUptimeMillis2;
        gLastClickTime = jUptimeMillis2;
        String str2 = this.mlockKey;
        if (str2 != null) {
            mSingleClickByName.put(str2, Long.valueOf(jUptimeMillis2));
        }
        i1.onAction(NewMotion.GLOBAL_CLICK.value, getViewPath(view));
    }

    public abstract void onSingleClick(View view);

    public void resetClickTime() {
        this.mLastClickTime = 0L;
        gLastClickTime = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[LOOP:0: B:3:0x0009->B:20:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0055 A[EDGE_INSN: B:29:0x0055->B:21:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:20:0x004e], SYNTHETIC] */
    public static String getViewPath(@NonNull View view, int i7) {
        String string;
        StringBuilder sb = new StringBuilder();
        Resources resources = view.getResources();
        while (view != null) {
            int id = view.getId();
            if (id == -1) {
                if (view.getParent() instanceof View) {
                    break;
                    break;
                }
                view = (View) view.getParent();
            } else {
                try {
                    string = resources.getResourceEntryName(id);
                    if (!"mainContent".equalsIgnoreCase(string)) {
                        sb.append(string);
                        sb.append('.');
                        int i8 = i7 - 1;
                        if (i7 != 0) {
                            i7 = i8;
                            if (view.getParent() instanceof View) {
                                break;
                            }
                            view = (View) view.getParent();
                        } else {
                            break;
                        }
                    } else {
                        if (sb.length() <= 0) {
                            break;
                        }
                        sb.setLength(sb.length() - 1);
                        break;
                    }
                } catch (Throwable th) {
                    L.e(TAG, th);
                    string = Integer.toString(id);
                }
            }
        }
        return sb.toString();
    }

    public f(int i7) {
        this.min_interval = i7;
    }
}
