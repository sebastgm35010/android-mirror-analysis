package net.easyconn.carman.accessibility;

import android.accessibilityservice.AccessibilityService;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class AccessibilityResultService extends AccessibilityService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f53798b = "AccessibilityResultService";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static String f53799f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static AccessibilityResultService f53800g0;

    public static AccessibilityService a() {
        return f53800g0;
    }

    public static String b() {
        AccessibilityResultService accessibilityResultService = f53800g0;
        if (accessibilityResultService != null) {
            AccessibilityNodeInfo rootInActiveWindow = accessibilityResultService.getRootInActiveWindow();
            if (rootInActiveWindow != null) {
                return rootInActiveWindow.getPackageName().toString();
            }
            List<AccessibilityWindowInfo> windows = f53800g0.getWindows();
            if (windows != null) {
                Iterator<AccessibilityWindowInfo> it = windows.iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo anchor = it.next().getAnchor();
                    if (anchor != null) {
                        return anchor.getPackageName().toString();
                    }
                }
            }
        }
        return f53799f0;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            CharSequence packageName = accessibilityEvent.getPackageName();
            L.i(f53798b, "top packageName is:" + ((Object) packageName));
            if (TextUtils.isEmpty(packageName)) {
                return;
            }
            f53799f0 = packageName.toString();
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        L.i(f53798b, "onInterrupt");
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        L.i(f53798b, "onServiceConnected");
        super.onServiceConnected();
        f53800g0 = this;
    }
}
