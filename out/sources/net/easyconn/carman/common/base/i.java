package net.easyconn.carman.common.base;

import android.graphics.Point;
import android.media.ImageReader;

/* JADX INFO: loaded from: classes7.dex */
public interface i extends ImageReader.OnImageAvailableListener {

    public enum a {
        CANCEL,
        GRANT,
        WAITING
    }

    void a(Point point);

    int c();

    a d();

    void e(Integer num);

    void release();

    void requestPermission();
}
