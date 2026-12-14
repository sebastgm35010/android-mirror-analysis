package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.feature.dynamic.DeferredLifecycleHelper;
import com.huawei.hms.feature.dynamic.LifecycleDelegate;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.feature.dynamic.OnDelegateCreatedListener;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.scankit.p.C0621pb;

/* JADX INFO: loaded from: classes5.dex */
public class RemoteView extends FrameLayout {
    public static final int REQUEST_CODE_PHOTO = 4371;
    private static final String TAG = "ScanKitRemoteView";
    private static boolean flagForGallery = false;
    private static boolean isOnStop = true;
    private static a mRemoteHelper;
    private Context mContext;
    private boolean mContinuouslyScan;
    private boolean mReturnedBitmap;

    public static class Builder {
        Activity mContext;
        HmsScanAnalyzerOptions mFormat;
        Rect mRect;
        boolean mIsCustomed = true;
        boolean mContinuouslyScan = true;
        boolean mReturnedBitmap = false;

        public RemoteView build() {
            Activity activity = this.mContext;
            boolean z6 = this.mIsCustomed;
            HmsScanAnalyzerOptions hmsScanAnalyzerOptions = this.mFormat;
            return new RemoteView(activity, z6, hmsScanAnalyzerOptions == null ? 0 : hmsScanAnalyzerOptions.mode, this.mRect).setContinuouslyScan(this.mContinuouslyScan).enableReturnBitmap(this.mReturnedBitmap);
        }

        public Builder enableReturnBitmap() {
            this.mReturnedBitmap = true;
            return this;
        }

        public Builder setBoundingBox(Rect rect) {
            this.mRect = rect;
            return this;
        }

        public Builder setContext(Activity activity) {
            this.mContext = activity;
            return this;
        }

        public Builder setContinuouslyScan(boolean z6) {
            this.mContinuouslyScan = z6;
            return this;
        }

        public Builder setFormat(int i7, int... iArr) {
            this.mFormat = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(i7, iArr).create();
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class a extends DeferredLifecycleHelper<b> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ViewGroup f43520f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Activity f43521g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private OnDelegateCreatedListener<b> f43522h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private IRemoteViewDelegate f43523i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private IOnResultCallback f43524j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f43525k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f43526l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f43527m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private IOnLightCallback f43528n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Rect f43529o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Bundle f43530p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f43531q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f43532r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f43533s;

        a(Activity activity, ViewGroup viewGroup, boolean z6, int i7, Rect rect) {
            this.f43520f = viewGroup;
            this.f43521g = activity;
            this.f43525k = z6;
            this.f43527m = i7;
            this.f43529o = rect;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate == null) {
                return false;
            }
            try {
                iRemoteViewDelegate.turnOnLight();
                return true;
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                return false;
            }
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper
        protected void createDelegate(OnDelegateCreatedListener<b> onDelegateCreatedListener) {
            this.f43522h = onDelegateCreatedListener;
            if (onDelegateCreatedListener == null || getDelegate() != null) {
                return;
            }
            this.f43523i = null;
            try {
                Bundle bundle = new Bundle();
                boolean z6 = this.f43525k;
                if (!z6 && this.f43527m == 0 && this.f43529o == null) {
                    com.huawei.hms.scankit.util.a.c(RemoteView.TAG, "!mCustomed && mFormatValue == 0 && mRect == null");
                } else {
                    bundle.putBoolean(DetailRect.CUSTOMED_FLAG, z6);
                    bundle.putInt(DetailRect.FORMAT_FLAG, this.f43527m);
                    Rect rect = this.f43529o;
                    if (rect != null) {
                        bundle.putParcelable(DetailRect.RECT_FLAG, rect);
                    }
                }
                boolean z7 = this.f43531q;
                if (z7) {
                    bundle.putBoolean(DetailRect.SCAN_OFFSCEEN_FLAG, z7);
                }
                boolean z8 = this.f43526l;
                if (z8) {
                    bundle.putBoolean(DetailRect.DEEPLINK_JUMP_FLAG, z8);
                    bundle.putAll(this.f43530p);
                }
                bundle.putInt(DetailRect.TYPE_TRANS, 3);
                bundle.putBoolean(DetailRect.RETURN_BITMAP, this.f43532r);
                bundle.putAll(C0621pb.a(this.f43521g));
                bundle.putBoolean(DetailRect.SCAN_NEW_UI, true);
                bundle.putInt(DetailRect.SCAN_VIEWTYPE_FLAG, this.f43533s);
                IRemoteCreator iRemoteCreatorC = j.c(this.f43521g);
                if (iRemoteCreatorC == null) {
                    return;
                } else {
                    this.f43523i = iRemoteCreatorC.newRemoteViewDelegate(ObjectWrapper.wrap(this.f43521g), ObjectWrapper.wrap(bundle));
                }
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate == null) {
                return;
            }
            try {
                IOnResultCallback iOnResultCallback = this.f43524j;
                if (iOnResultCallback != null) {
                    iRemoteViewDelegate.setOnResultCallback(iOnResultCallback);
                    this.f43523i.setOnClickListener(ObjectWrapper.wrap(new h(this)));
                }
                this.f43523i.setOnClickListener(ObjectWrapper.wrap(new i(this)));
                IOnLightCallback iOnLightCallback = this.f43528n;
                if (iOnLightCallback != null) {
                    this.f43523i.setOnLightVisbleCallBack(iOnLightCallback);
                }
            } catch (RemoteException unused2) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
            this.f43522h.onDelegateCreated(new b(this.f43520f, this.f43523i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(boolean z6) {
            this.f43526l = z6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.pauseContinuouslyScan();
                } catch (RemoteException unused) {
                    com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.resumeContinuouslyScan();
                } catch (RemoteException unused) {
                    com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate == null) {
                return false;
            }
            try {
                iRemoteViewDelegate.turnOffLight();
                return true;
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                return false;
            }
        }

        public void b(boolean z6) {
            this.f43532r = z6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (this.f43521g != null) {
                this.f43521g = null;
            }
            if (this.f43520f != null) {
                this.f43520f = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate == null) {
                return false;
            }
            try {
                return iRemoteViewDelegate.getLightStatus();
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                return false;
            }
        }

        a(Activity activity, ViewGroup viewGroup, boolean z6, int i7, Rect rect, int i8) {
            this.f43520f = viewGroup;
            this.f43521g = activity;
            this.f43525k = z6;
            this.f43527m = i7;
            this.f43529o = rect;
            this.f43533s = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Bundle bundle) {
            this.f43530p = bundle;
        }

        public void a(boolean z6) {
            this.f43531q = z6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(IOnResultCallback iOnResultCallback) {
            this.f43524j = iOnResultCallback;
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.setOnResultCallback(iOnResultCallback);
                } catch (RemoteException unused) {
                    com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(IOnErrorCallback iOnErrorCallback) {
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.setOnErrorCallback(iOnErrorCallback);
                } catch (RemoteException unused) {
                    com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(IOnLightCallback iOnLightCallback) {
            this.f43528n = iOnLightCallback;
            IRemoteViewDelegate iRemoteViewDelegate = this.f43523i;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.setOnLightVisbleCallBack(iOnLightCallback);
                } catch (RemoteException unused) {
                    com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i7, int i8, Intent intent) {
            if (i8 == -1 && intent != null && i7 == 4371) {
                try {
                    HmsScan[] hmsScanArrDecodeWithBitmap = ScanUtil.decodeWithBitmap(RemoteView.this.mContext, com.huawei.hms.scankit.util.b.a(RemoteView.this.mContext, intent), new HmsScanAnalyzerOptions.Creator().setPhotoMode(true).create());
                    IOnResultCallback iOnResultCallback = this.f43524j;
                    if (iOnResultCallback != null) {
                        iOnResultCallback.onResult(hmsScanArrDecodeWithBitmap);
                    }
                } catch (RemoteException unused) {
                    com.huawei.hms.scankit.util.a.b(RemoteView.TAG, "RemoteException in remoteview");
                } catch (Error unused2) {
                    com.huawei.hms.scankit.util.a.b(RemoteView.TAG, "Exception in error");
                } catch (IllegalStateException unused3) {
                    com.huawei.hms.scankit.util.a.b(RemoteView.TAG, "IllegalStateException in remoteview");
                } catch (Exception unused4) {
                    com.huawei.hms.scankit.util.a.b(RemoteView.TAG, "Exception in remoteview");
                }
            }
        }
    }

    private static class b implements LifecycleDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ViewGroup f43535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f43536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private IRemoteViewDelegate f43537c;

        b(ViewGroup viewGroup, IRemoteViewDelegate iRemoteViewDelegate) {
            this.f43535a = viewGroup;
            this.f43537c = iRemoteViewDelegate;
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onCreate(Bundle bundle) {
            try {
                this.f43537c.onCreate(bundle);
                this.f43536b = (View) ObjectWrapper.unwrap(this.f43537c.getView());
                this.f43535a.removeAllViews();
                this.f43535a.addView(this.f43536b);
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            return new View(null);
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onDestroy() {
            try {
                this.f43537c.onDestroy();
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onDestroyView() {
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onLowMemory() {
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onPause() {
            try {
                this.f43537c.onPause();
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onResume() {
            try {
                if (RemoteView.isOnStop || !RemoteView.flagForGallery) {
                    this.f43537c.onResume();
                } else {
                    this.f43537c.onStart();
                }
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onSaveInstanceState(Bundle bundle) {
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onStart() {
            try {
                this.f43537c.onStart();
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onStop() {
            try {
                this.f43537c.onStop();
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("exception", "RemoteException");
            }
        }
    }

    RemoteView(Activity activity, boolean z6, int i7, Rect rect) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mContext = activity;
        mRemoteHelper = new a(activity, this, z6, i7, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPhotoCode(Activity activity) {
        if (!com.huawei.hms.scankit.util.b.a((Context) activity) && activity.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) != 0) {
            activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, REQUEST_CODE_PHOTO);
            return;
        }
        try {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Intent intent = new Intent("android.intent.action.PICK", uri);
            if (com.huawei.hms.scankit.util.b.f(activity)) {
                if (com.huawei.hms.scankit.util.b.a(new Intent(), "com.android.gallery3d", activity) != null && com.huawei.hms.scankit.util.b.a("com.android.gallery3d", activity)) {
                    com.huawei.hms.scankit.util.a.c(TAG, "Start Gallery:com.android.gallery3d");
                    intent.setPackage("com.android.gallery3d");
                } else if (com.huawei.hms.scankit.util.b.a(new Intent(), "com.huawei.photos", activity) != null && com.huawei.hms.scankit.util.b.a("com.huawei.photos", activity)) {
                    intent.setPackage("com.huawei.photos");
                    com.huawei.hms.scankit.util.a.c(TAG, "Start Gallery:com.huawei.photos");
                }
            }
            intent.setDataAndType(uri, "image/*");
            flagForGallery = true;
            activity.startActivityForResult(intent, REQUEST_CODE_PHOTO);
        } catch (Exception unused) {
            com.huawei.hms.scankit.util.a.b(TAG, "startPhotoCode Exception");
        }
    }

    RemoteView enableReturnBitmap(boolean z6) {
        this.mReturnedBitmap = z6;
        mRemoteHelper.b(z6);
        return this;
    }

    public boolean getLightStatus() {
        a aVar = mRemoteHelper;
        if (aVar != null) {
            return aVar.c();
        }
        return false;
    }

    public void onActivityResult(int i7, int i8, Intent intent) {
        Log.i(TAG, "onActivityResult: ");
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.a(i7, i8, intent);
        }
    }

    public void onCreate(Bundle bundle) {
        Log.i(TAG, "onCreate:");
        Context context = this.mContext;
        if ((context instanceof Activity) && ((Activity) context).getWindow() != null) {
            ((Activity) this.mContext).getWindow().setFlags(16777216, 16777216);
        }
        mRemoteHelper.onCreate(bundle);
    }

    public final void onDestroy() {
        Log.i(TAG, "onDestroy: ");
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.onDestroy();
            mRemoteHelper.b();
            mRemoteHelper = null;
        }
    }

    public final void onPause() {
        Log.i(TAG, "onPause: ");
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.onPause();
        }
        a aVar2 = mRemoteHelper;
        if (aVar2 != null && flagForGallery) {
            aVar2.onStop();
        }
        isOnStop = false;
    }

    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr, Activity activity) {
        if (i7 == 4371 && iArr.length == 1 && iArr[0] == 0) {
            startPhotoCode(activity);
        }
    }

    public final void onResume() {
        Log.i(TAG, "onResume: ");
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.onResume();
        }
        flagForGallery = false;
    }

    public final void onStart() {
        Log.i(TAG, "onStart: ");
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.onStart();
        }
        flagForGallery = false;
    }

    public final void onStop() {
        Log.i(TAG, "onStop: ");
        a aVar = mRemoteHelper;
        if (aVar != null && !flagForGallery) {
            aVar.onStop();
        }
        isOnStop = true;
    }

    public void pauseContinuouslyScan() {
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void resumeContinuouslyScan() {
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.e();
        }
    }

    public void selectPictureFromLocalFile() {
        startPhotoCode((Activity) this.mContext);
    }

    public void selectPictureFromLocalFileFragment(Fragment fragment) {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intent intent = new Intent("android.intent.action.PICK", uri);
        intent.setDataAndType(uri, "image/*");
        fragment.startActivityForResult(intent, REQUEST_CODE_PHOTO);
    }

    RemoteView setContinuouslyScan(boolean z6) {
        this.mContinuouslyScan = z6;
        return this;
    }

    public void setOnErrorCallback(OnErrorCallback onErrorCallback) {
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.a(new c(onErrorCallback));
        }
    }

    public void setOnLightVisibleCallback(OnLightVisibleCallBack onLightVisibleCallBack) {
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.a(new d(onLightVisibleCallBack));
        }
    }

    public void setOnResultCallback(OnResultCallback onResultCallback) {
        a aVar = mRemoteHelper;
        if (aVar != null) {
            aVar.a(new e(onResultCallback, this.mContinuouslyScan));
        }
    }

    public boolean switchLight() {
        if (mRemoteHelper != null) {
            return !getLightStatus() ? mRemoteHelper.g() : mRemoteHelper.f();
        }
        return false;
    }

    RemoteView(Activity activity, boolean z6, int i7, Rect rect, int i8) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mContext = activity;
        mRemoteHelper = new a(activity, this, z6, i7, rect, i8);
    }

    RemoteView(Activity activity, boolean z6, int i7, Rect rect, boolean z7) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mContext = activity;
        a aVar = new a(activity, this, z6, i7, rect);
        mRemoteHelper = aVar;
        aVar.a(z7);
    }

    RemoteView(Activity activity, boolean z6, Bundle bundle) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mContext = activity;
        a aVar = new a(activity, this, false, 0, null);
        mRemoteHelper = aVar;
        aVar.c(z6);
        mRemoteHelper.a(bundle);
    }
}
