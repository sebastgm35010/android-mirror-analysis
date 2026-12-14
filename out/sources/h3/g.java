package h3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.google.map.R;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Bitmap f47802a = BitmapFactory.decodeResource(x.a().getResources(), R.drawable.theme_ivi_googlemap_list_ic_poi01);

    public static BitmapDescriptor a(int i7) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(x.a().getResources(), b(i7));
        Bitmap bitmap = f47802a;
        return BitmapDescriptorFactory.fromBitmap(Bitmap.createScaledBitmap(bitmapDecodeResource, bitmap.getWidth(), bitmap.getHeight(), true));
    }

    private static int b(int i7) {
        switch (i7) {
            case 0:
                return R.drawable.theme_ivi_googlemap_list_ic_poi01;
            case 1:
                return R.drawable.theme_ivi_googlemap_list_ic_poi02;
            case 2:
                return R.drawable.theme_ivi_googlemap_list_ic_poi03;
            case 3:
                return R.drawable.theme_ivi_googlemap_list_ic_poi04;
            case 4:
                return R.drawable.theme_ivi_googlemap_list_ic_poi05;
            case 5:
                return R.drawable.theme_ivi_googlemap_list_ic_poi06;
            case 6:
                return R.drawable.theme_ivi_googlemap_list_ic_poi07;
            case 7:
                return R.drawable.theme_ivi_googlemap_list_ic_poi08;
            case 8:
                return R.drawable.theme_ivi_googlemap_list_ic_poi09;
            case 9:
                return R.drawable.theme_ivi_googlemap_list_ic_poi10;
            default:
                return R.drawable.theme_ivi_googlemap_list_ic_poi01;
        }
    }
}
