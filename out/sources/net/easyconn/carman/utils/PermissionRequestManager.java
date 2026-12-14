package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import net.easyconn.carman.PermissionRequestActivity;
import net.easyconn.carman.bridge.PermissionBridge;

/* JADX INFO: loaded from: classes8.dex */
public class PermissionRequestManager {
    private static final int MSG_NEW_PERMISSION_ACTION = 1;
    private static final int MSG_NEW_PERMISSION_ACTION_PHONE = 2;
    private static final int STATE_DEFAULT = 0;
    private static final int STATE_END = 4;
    private static final int STATE_REQUESTED_PERMISSION = 3;
    private static final int STATE_REQUESTING = 2;
    private static final int STATE_START = 1;
    private static final String TAG = "PermissionRequestManager";
    private static final LinkedList<RequestPermissionAction> actions = new LinkedList<>();
    private static volatile PermissionRequestManager manager;
    private net.easyconn.carman.permission.e checkingPermission;
    private PermissionCheck.RequestResultListener listener;
    private final MyActivityStackListener myActivityStackListener;
    private final Handler permissionHandler;
    private final HandlerThread thread;
    private final ArrayList<net.easyconn.carman.permission.e> permissionList = new ArrayList<>();
    private String content = "";
    private int state = 0;

    private static class BackgroundOnShowFrontListener implements OnShowFrontListener {
        private final List<net.easyconn.carman.permission.e> permissions;
        private final PermissionCheck.RequestResultListener resultListener;

        public BackgroundOnShowFrontListener(List<net.easyconn.carman.permission.e> list, @Nullable PermissionCheck.RequestResultListener requestResultListener) {
            this.permissions = list;
            this.resultListener = requestResultListener;
        }

        @Override // net.easyconn.carman.utils.PermissionRequestManager.OnShowFrontListener
        public void showFront() {
            PermissionRequestManager manager = PermissionRequestManager.getManager();
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO != null) {
                L.d(PermissionRequestManager.TAG, "showFront");
                PermissionBridge.getImpl().showFront();
                manager.myActivityStackListener.init(null);
                manager.initPermission(this.permissions, this.resultListener);
                manager.startPermissionRequestActivity(activityO, false);
                return;
            }
            if (manager.state == 1) {
                manager.state = 0;
            }
            L.e(PermissionRequestManager.TAG, "showFront activity null state = " + manager.state);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class MyActivityStackListener extends net.easyconn.carman.b.AbstractC0272b {
        private PermissionRequestActivity activity;
        private boolean isShowFront = false;
        private final Runnable runnable = new Runnable() { // from class: net.easyconn.carman.utils.PermissionRequestManager.MyActivityStackListener.1
            @Override // java.lang.Runnable
            public void run() {
                boolean zIsRequesting = PermissionRequestManager.getManager().isRequesting();
                boolean z6 = net.easyconn.carman.b.n().p() instanceof PermissionRequestActivity;
                if (!net.easyconn.carman.b.n().q() || !zIsRequesting || MyActivityStackListener.this.activity == null || z6) {
                    return;
                }
                MyActivityStackListener.this.activity.finish();
                L.e(PermissionRequestManager.TAG, "skip request permission when permission background");
            }
        };
        private OnShowFrontListener showFrontListener;

        /* JADX INFO: Access modifiers changed from: private */
        public void init(OnShowFrontListener onShowFrontListener) {
            L.d(PermissionRequestManager.TAG, "init");
            this.showFrontListener = onShowFrontListener;
            this.isShowFront = false;
            this.activity = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showFront() {
            L.d(PermissionRequestManager.TAG, "firstFront showFrontListener = " + this.showFrontListener);
            OnShowFrontListener onShowFrontListener = this.showFrontListener;
            if (onShowFrontListener != null) {
                onShowFrontListener.showFront();
                this.showFrontListener = null;
            }
        }

        private void showPermissionWhenFront() {
            L.d(PermissionRequestManager.TAG, "showPermissionWhenFront: " + this.isShowFront);
            if (this.isShowFront) {
                return;
            }
            this.isShowFront = true;
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.utils.z0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57801b.showFront();
                }
            }, 1000L);
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityResume(Activity activity) {
            showPermissionWhenFront();
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityStart(Activity activity) {
            showPermissionWhenFront();
            if (activity instanceof PermissionRequestActivity) {
                this.activity = (PermissionRequestActivity) activity;
                net.easyconn.carman.j.o(this.runnable);
            } else if (this.activity != null) {
                net.easyconn.carman.j.o(this.runnable);
                net.easyconn.carman.j.q(this.runnable, 300L);
            }
        }

        public void reset() {
            L.d(PermissionRequestManager.TAG, "reset");
            this.isShowFront = false;
            this.activity = null;
            this.showFrontListener = null;
        }
    }

    public interface OnShowFrontListener {
        void showFront();
    }

    private final class PermissionHandler extends Handler {
        public PermissionHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            RequestPermissionAction requestPermissionAction;
            RequestPermissionAction requestPermissionAction2;
            int i7 = message.what;
            if (i7 == 1) {
                boolean zIsVoiceAlive = PermissionBridge.getImpl().isVoiceAlive();
                L.d(PermissionRequestManager.TAG, "handleMessage actions size = " + PermissionRequestManager.actions.size() + ", state = " + PermissionRequestManager.this.state + ", speech is Alive = " + zIsVoiceAlive);
                if (zIsVoiceAlive) {
                    removeMessages(1);
                    sendEmptyMessageDelayed(1, 1000L);
                    return;
                }
                if ((PermissionRequestManager.this.state == 4 || PermissionRequestManager.this.state == 0) && !PermissionRequestManager.actions.isEmpty()) {
                    synchronized (PermissionRequestManager.actions) {
                        requestPermissionAction2 = (RequestPermissionAction) PermissionRequestManager.actions.pollLast();
                    }
                    if (requestPermissionAction2 != null) {
                        if (!PermissionCheck.isAllPermissionOk(requestPermissionAction2.permissions)) {
                            PermissionRequestManager.this.startPermissionLooper(requestPermissionAction2.permissions, requestPermissionAction2.resultListener);
                            return;
                        }
                        PermissionCheck.RequestResultListener requestResultListener = requestPermissionAction2.resultListener;
                        if (requestResultListener != null) {
                            requestResultListener.onResult(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i7 == 2) {
                boolean zIsVoiceAlive2 = PermissionBridge.getImpl().isVoiceAlive();
                L.d(PermissionRequestManager.TAG, "handleMessage actions size = " + PermissionRequestManager.actions.size() + ", state = " + PermissionRequestManager.this.state + ", speech is Alive = " + zIsVoiceAlive2);
                if (zIsVoiceAlive2) {
                    removeMessages(2);
                    sendEmptyMessageDelayed(2, 1000L);
                    return;
                }
                if ((PermissionRequestManager.this.state == 4 || PermissionRequestManager.this.state == 0) && !PermissionRequestManager.actions.isEmpty()) {
                    synchronized (PermissionRequestManager.actions) {
                        requestPermissionAction = (RequestPermissionAction) PermissionRequestManager.actions.pollLast();
                    }
                    if (requestPermissionAction != null) {
                        if (!PermissionCheck.isAllPermissionOk(requestPermissionAction.permissions)) {
                            PermissionRequestManager.this.startPermissionLooperOnPhone(requestPermissionAction.permissions, requestPermissionAction.resultListener);
                            return;
                        }
                        PermissionCheck.RequestResultListener requestResultListener2 = requestPermissionAction.resultListener;
                        if (requestResultListener2 != null) {
                            requestResultListener2.onResult(true);
                        }
                    }
                }
            }
        }
    }

    public static class RequestPermissionAction {
        public List<net.easyconn.carman.permission.e> permissions;

        @Nullable
        public PermissionCheck.RequestResultListener resultListener;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestState {
    }

    private PermissionRequestManager() {
        MyActivityStackListener myActivityStackListener = new MyActivityStackListener();
        this.myActivityStackListener = myActivityStackListener;
        net.easyconn.carman.b.n().m(myActivityStackListener);
        HandlerThread handlerThread = new HandlerThread("permissions thread");
        this.thread = handlerThread;
        handlerThread.setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
        handlerThread.start();
        this.permissionHandler = new PermissionHandler(handlerThread.getLooper());
    }

    public static PermissionRequestManager getManager() {
        if (manager == null) {
            synchronized (PermissionRequestManager.class) {
                try {
                    if (manager == null) {
                        manager = new PermissionRequestManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return manager;
    }

    private boolean hasOnlyGrantCastScreen(List<net.easyconn.carman.permission.e> list) {
        net.easyconn.carman.permission.e eVar = null;
        for (net.easyconn.carman.permission.e eVar2 : list) {
            if (eVar2 instanceof net.easyconn.carman.permission.c) {
                eVar = eVar2;
            } else if (eVar2.f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
                return false;
            }
        }
        if (eVar != null) {
            return ((net.easyconn.carman.permission.c) eVar).I();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initPermission(List<net.easyconn.carman.permission.e> list, PermissionCheck.RequestResultListener requestResultListener) {
        this.permissionList.clear();
        this.permissionList.addAll(list);
        this.listener = requestResultListener;
    }

    private boolean isSameAsList(List<net.easyconn.carman.permission.e> list, List<net.easyconn.carman.permission.e> list2) {
        if (list == null || list.size() == 0 || list2 == null || list2.size() == 0 || list.size() != list2.size()) {
            return false;
        }
        return list.equals(list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPermissionLooper$3(List list, PermissionCheck.RequestResultListener requestResultListener, Activity activity) {
        initPermission(list, requestResultListener);
        startPermissionRequestActivity(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPermissionLooper$4(final List list, final Activity activity, final PermissionCheck.RequestResultListener requestResultListener) {
        boolean zHasOnlyGrantCastScreen = hasOnlyGrantCastScreen(list);
        boolean zQ = net.easyconn.carman.b.n().q();
        L.d(TAG, "checkEasyConnPermissions: showPermissionOnCar = " + showPermissionOnCar() + ", hasOnlyGrantCastScreen = " + zHasOnlyGrantCastScreen + ", activity = " + activity + ",isAppStart = " + zQ + ", permissions = " + list);
        if (!showPermissionOnCar() || zHasOnlyGrantCastScreen) {
            if (!zQ) {
                this.myActivityStackListener.init(new OnShowFrontListener() { // from class: net.easyconn.carman.utils.x0
                    @Override // net.easyconn.carman.utils.PermissionRequestManager.OnShowFrontListener
                    public final void showFront() {
                        this.f57786b.lambda$startPermissionLooper$3(list, requestResultListener, activity);
                    }
                });
                L.d(TAG, "App background");
                return;
            } else {
                this.myActivityStackListener.init(null);
                initPermission(list, requestResultListener);
                startPermissionRequestActivity(activity);
                return;
            }
        }
        if (zQ) {
            this.myActivityStackListener.init(null);
            initPermission(list, requestResultListener);
            startPermissionRequestActivity(activity);
        } else {
            PermissionBridge.getImpl().showRequestPermissionLayer(list);
            this.myActivityStackListener.init(new BackgroundOnShowFrontListener(list, requestResultListener));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPermissionLooperOnPhone$0(List list, PermissionCheck.RequestResultListener requestResultListener, Activity activity) {
        initPermission(list, requestResultListener);
        startPermissionRequestActivityOnPhone(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPermissionLooperOnPhone$1(final List list, final PermissionCheck.RequestResultListener requestResultListener, final Activity activity) {
        if (!net.easyconn.carman.b.n().q()) {
            this.myActivityStackListener.init(new OnShowFrontListener() { // from class: net.easyconn.carman.utils.v0
                @Override // net.easyconn.carman.utils.PermissionRequestManager.OnShowFrontListener
                public final void showFront() {
                    this.f57771b.lambda$startPermissionLooperOnPhone$0(list, requestResultListener, activity);
                }
            });
            L.d(TAG, "App background");
        } else {
            this.myActivityStackListener.init(null);
            initPermission(list, requestResultListener);
            startPermissionRequestActivityOnPhone(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPermissionLooper(final List<net.easyconn.carman.permission.e> list, @Nullable final PermissionCheck.RequestResultListener requestResultListener) {
        final Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.u0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57766b.lambda$startPermissionLooper$4(list, activityO, requestResultListener);
                }
            });
        }
        this.state = 1;
        L.d(TAG, "STATE_START");
        PermissionBridge.getImpl().onReadyRequestPermission();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPermissionLooperOnPhone(final List<net.easyconn.carman.permission.e> list, @Nullable final PermissionCheck.RequestResultListener requestResultListener) {
        final Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.y0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57793b.lambda$startPermissionLooperOnPhone$1(list, requestResultListener, activityO);
                }
            });
        }
        this.state = 1;
        L.d(TAG, "STATE_START");
        PermissionBridge.getImpl().onReadyRequestPermission();
    }

    private void startPermissionRequestActivity(Activity activity) {
        startPermissionRequestActivity(activity, true);
    }

    private void startPermissionRequestActivityOnPhone(Activity activity) {
        PermissionBridge.getImpl().lightScreenAndDarkLater();
        PermissionBridge.getImpl().onReadyRequestPermission();
        Intent intent = new Intent(activity, (Class<?>) PermissionRequestActivity.class);
        intent.putExtra("PermissionRequestActivity", true);
        intent.putExtra("PERMISSION_SHOW_CAR", false);
        activity.startActivity(intent);
        L.ps(TAG, "startPermissionRequestActivity");
    }

    public void cancelAllPermissionRequest() {
        Activity activityP = net.easyconn.carman.b.n().p();
        L.d(TAG, "cancelAllPermissionRequest activity = " + activityP);
        PermissionBridge.getImpl().breakPermissionRequest();
        if (activityP instanceof PermissionRequestActivity) {
            onPermissionResult(false);
            activityP.finish();
        }
        reset();
        this.state = 4;
        this.myActivityStackListener.reset();
    }

    public void endRequestPermission() {
        this.state = 4;
        this.myActivityStackListener.reset();
        this.permissionHandler.sendEmptyMessage(1);
        L.d(TAG, "STATE_END");
    }

    @Nullable
    public net.easyconn.carman.permission.e getCheckingPermission() {
        return this.checkingPermission;
    }

    @NonNull
    public ArrayList<net.easyconn.carman.permission.e> getCheckingPermissionList() {
        return this.permissionList;
    }

    public String getContent() {
        return this.content;
    }

    @Nullable
    public PermissionCheck.RequestResultListener getListener() {
        return this.listener;
    }

    public boolean isEmptyPermission() {
        return this.permissionList.isEmpty() && actions.isEmpty();
    }

    public boolean isRequestState() {
        int i7 = this.state;
        return i7 == 2 || i7 == 1 || i7 == 3;
    }

    public boolean isRequestedState() {
        return this.state == 3;
    }

    public boolean isRequesting() {
        Activity activityP = net.easyconn.carman.b.n().p();
        boolean z6 = activityP instanceof PermissionRequestActivity;
        boolean z7 = false;
        boolean settingResume = z6 ? ((PermissionRequestActivity) activityP).getSettingResume() : false;
        if ((!z6 || !settingResume) && this.checkingPermission != null) {
            z7 = true;
        }
        L.d(TAG, "isRequesting: result=" + z7 + " : topActivity=" + activityP + " ,settingResume=" + settingResume + " ,checkingPermission=" + this.checkingPermission);
        return z7;
    }

    public boolean isSameAsRequestMirror(List<net.easyconn.carman.permission.e> list) {
        List<net.easyconn.carman.permission.e> list2;
        if (isSameAsRequestMirror(list, this.permissionList)) {
            return true;
        }
        LinkedList<RequestPermissionAction> linkedList = actions;
        if (linkedList == null) {
            return false;
        }
        synchronized (linkedList) {
            try {
                for (RequestPermissionAction requestPermissionAction : linkedList) {
                    if (requestPermissionAction != null && (list2 = requestPermissionAction.permissions) != null && isSameAsRequestMirror(list, list2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isSamePermission(List<net.easyconn.carman.permission.e> list) {
        List<net.easyconn.carman.permission.e> list2;
        if (isSameAsList(list, this.permissionList)) {
            return true;
        }
        LinkedList<RequestPermissionAction> linkedList = actions;
        if (linkedList == null) {
            return false;
        }
        synchronized (linkedList) {
            try {
                for (RequestPermissionAction requestPermissionAction : linkedList) {
                    if (requestPermissionAction != null && (list2 = requestPermissionAction.permissions) != null && isSameAsList(list, list2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void moveToNextPermission() {
        if (this.permissionList.size() > 0) {
            net.easyconn.carman.permission.e eVar = this.permissionList.get(0);
            PermissionBridge.getImpl().onPermissionResult(eVar.u(), true);
            this.permissionList.remove(eVar);
        }
    }

    public void onDestroy() {
        if (this.myActivityStackListener != null) {
            net.easyconn.carman.b.n().x(this.myActivityStackListener);
        }
        actions.clear();
        try {
            this.thread.interrupt();
            this.thread.quit();
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
        manager = null;
    }

    public void onPermissionResult(boolean z6) {
        L.ps(TAG, "onPermissionResult = " + z6);
        PermissionCheck.RequestResultListener requestResultListener = this.listener;
        if (requestResultListener != null) {
            requestResultListener.onResult(z6);
            this.listener = null;
        }
        this.myActivityStackListener.init(null);
    }

    public void onProjectionStateChanged(boolean z6) {
        L.d(TAG, "onProjectionStateChanged isProjectionConnected = " + z6);
        if (z6 || !(!(net.easyconn.carman.b.n().p() instanceof PermissionRequestActivity))) {
            return;
        }
        cancelAllPermissionRequest();
    }

    public void onPxcConnected() {
    }

    public void preRequestPermission() {
        if (this.permissionList.size() <= 0) {
            L.ps(TAG, "error permissionList size = 0");
            return;
        }
        this.state = 2;
        net.easyconn.carman.permission.e eVar = this.permissionList.get(0);
        this.checkingPermission = eVar;
        this.content = eVar.h();
        L.d(TAG, "STATE_REQUESTING");
    }

    public void removeRequest(PermissionCheck.RequestResultListener requestResultListener) {
        L.d(TAG, "listener = " + requestResultListener + "thisListener" + this.listener);
        Activity activityP = net.easyconn.carman.b.n().p();
        if (activityP instanceof PermissionRequestActivity) {
            ((PermissionRequestActivity) activityP).c0(0);
            net.easyconn.carman.permission.e eVar = this.checkingPermission;
            if (eVar != null && eVar.t()) {
                activityP.finish();
            }
        } else {
            this.permissionHandler.sendEmptyMessage(1);
        }
        this.state = 4;
        L.d(TAG, "STATE_END");
        this.listener = null;
    }

    /* JADX INFO: renamed from: requestPermission, reason: merged with bridge method [inline-methods] */
    public void lambda$requestPermission$2(final List<net.easyconn.carman.permission.e> list, @Nullable final PermissionCheck.RequestResultListener requestResultListener) {
        int i7;
        if (PermissionBridge.getImpl().shouldWaitSelfRetry(new Runnable() { // from class: net.easyconn.carman.utils.w0
            @Override // java.lang.Runnable
            public final void run() {
                this.f57781b.lambda$requestPermission$2(list, requestResultListener);
            }
        })) {
            L.d(TAG, "wait requestPermission when show bluetooth");
            return;
        }
        if (isSamePermission(list) || isSameAsRequestMirror(list)) {
            if (!PermissionBridge.getImpl().isAgainRequestPermission()) {
                initPermission(list, requestResultListener);
                PermissionBridge.getImpl().showRequestPermissionLayer(list);
            }
            L.d(TAG, "skip when permissions same isAgainRequestPermission = " + PermissionBridge.getImpl().isAgainRequestPermission());
            return;
        }
        RequestPermissionAction requestPermissionAction = new RequestPermissionAction();
        requestPermissionAction.permissions = list;
        requestPermissionAction.resultListener = requestResultListener;
        StringBuilder sb = new StringBuilder();
        sb.append("requestPermission actions size() = ");
        LinkedList<RequestPermissionAction> linkedList = actions;
        sb.append(linkedList.size());
        sb.append(", state = ");
        sb.append(this.state);
        L.d(TAG, sb.toString());
        synchronized (linkedList) {
            try {
                if (linkedList.isEmpty() && ((i7 = this.state) == 4 || i7 == 0)) {
                    linkedList.addFirst(requestPermissionAction);
                    this.permissionHandler.sendEmptyMessage(1);
                } else {
                    PermissionBridge.getImpl().showRequestPermissionLayer(list);
                    linkedList.addFirst(requestPermissionAction);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void requestPermissionOnPhone(List<net.easyconn.carman.permission.e> list, @Nullable PermissionCheck.RequestResultListener requestResultListener) {
        int i7;
        RequestPermissionAction requestPermissionAction = new RequestPermissionAction();
        requestPermissionAction.permissions = list;
        requestPermissionAction.resultListener = requestResultListener;
        StringBuilder sb = new StringBuilder();
        sb.append("requestPermission actions size() = ");
        LinkedList<RequestPermissionAction> linkedList = actions;
        sb.append(linkedList.size());
        sb.append(", state = ");
        sb.append(this.state);
        L.d(TAG, sb.toString());
        synchronized (linkedList) {
            try {
                if (linkedList.isEmpty() && ((i7 = this.state) == 4 || i7 == 0)) {
                    linkedList.addFirst(requestPermissionAction);
                    this.permissionHandler.sendEmptyMessage(2);
                } else {
                    linkedList.addFirst(requestPermissionAction);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void requestedState() {
        if (this.checkingPermission == null) {
            L.ps(TAG, "error requestedState checkingPermission null");
        } else {
            this.state = 3;
            L.d(TAG, "STATE_REQUESTED_PERMISSION");
        }
    }

    public void reset() {
        ArrayList arrayList = new ArrayList();
        for (net.easyconn.carman.permission.e eVar : this.permissionList) {
            if (eVar.f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
                arrayList.add(eVar);
            }
        }
        this.listener = null;
        this.content = null;
        this.checkingPermission = null;
        this.permissionList.clear();
        PermissionBridge.getImpl().onResetLayer(arrayList);
        actions.clear();
    }

    public void resetListener() {
        this.listener = null;
        LinkedList<RequestPermissionAction> linkedList = actions;
        synchronized (linkedList) {
            linkedList.clear();
        }
        L.d(TAG, "resetListener");
    }

    public boolean showPermissionOnCar() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        return !net.easyconn.carman.common.base.o0.z().T() && net.easyconn.carman.common.base.o0.I() && b0VarM.n() && b0VarM.a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPermissionRequestActivity(Activity activity, boolean z6) {
        PermissionBridge.getImpl().lightScreenAndDarkLater();
        PermissionBridge.getImpl().onReadyRequestPermission();
        Intent intent = new Intent(activity, (Class<?>) PermissionRequestActivity.class);
        intent.putExtra("PermissionRequestActivity", z6);
        activity.startActivity(intent);
        L.ps(TAG, "startPermissionRequestActivity");
    }

    private boolean isSameAsRequestMirror(List<net.easyconn.carman.permission.e> list, List<net.easyconn.carman.permission.e> list2) {
        net.easyconn.carman.permission.e castScreenPermission = PermissionBridge.getImpl().getCastScreenPermission(net.easyconn.carman.common.base.x.a());
        return (list == null || list.size() == 0 || list2 == null || list2.size() == 0 || !list.contains(castScreenPermission) || !list2.contains(castScreenPermission)) ? false : true;
    }
}
