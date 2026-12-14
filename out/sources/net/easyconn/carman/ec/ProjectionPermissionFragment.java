package net.easyconn.carman.ec;

import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class ProjectionPermissionFragment extends Fragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private a.d f55198f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f55199g0 = false;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
    }

    void O(a.d dVar) {
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) x.a().getSystemService("media_projection");
        if (mediaProjectionManager == null) {
            dVar.onError("MediaProjectionManager null");
            return;
        }
        this.f55198f0 = dVar;
        try {
            L.d("ProjectionPermissionsFragment", "requestMediaProjectionForResult");
            startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), 45);
        } catch (Exception e7) {
            L.e("ProjectionPermissionsFragment", e7);
            dVar.onError(e7.getMessage());
            this.f55198f0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        L.d("ProjectionPermissionsFragment", "onActivityResult() requestCode:" + i7 + ", resultCode:" + i8);
        if (i7 == 45) {
            a.d dVar = this.f55198f0;
            this.f55198f0 = null;
            if (dVar != null) {
                if (i8 == -1) {
                    dVar.a(i8, intent);
                    return;
                }
                dVar.onError("resultCode: " + i8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        L.d("ProjectionPermissionsFragment", "onDestroyView()");
        a.d dVar = this.f55198f0;
        this.f55198f0 = null;
        if (dVar != null) {
            dVar.onError("onDestroyView");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        L.d("ProjectionPermissionsFragment", "onResume() isStop:" + this.f55199g0);
        if (this.f55199g0) {
            this.f55199g0 = false;
            j.q(new Runnable() { // from class: q2.q0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59963b.N();
                }
            }, 200L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        L.d("ProjectionPermissionsFragment", "onStop()");
        this.f55199g0 = true;
    }
}
