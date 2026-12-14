package net.easyconn.carman.utils;

import android.annotation.TargetApi;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class OutlineProvider {
    private static final String TAG = "OutlineProvider";

    public static void clipOval(@NonNull View view) {
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.easyconn.carman.utils.OutlineProvider.4
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (view2 != null) {
                    int width = view2.getWidth();
                    int height = view2.getHeight();
                    if (width <= 0 || height <= 0 || outline == null) {
                        return;
                    }
                    outline.setOval(0, 0, width, height);
                }
            }
        });
        view.setClipToOutline(true);
    }

    public static void clipRoundRect(@NonNull View view, @DimenRes int i7) {
        clipRoundRect(view, view.getResources().getDimension(i7));
    }

    @TargetApi(21)
    public static void clipRoundRectByHeight(@NonNull View view) {
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.easyconn.carman.utils.OutlineProvider.2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (view2 != null) {
                    int width = view2.getWidth();
                    int height = view2.getHeight();
                    if (width <= 0 || height <= 0) {
                        return;
                    }
                    float f7 = height / 2.0f;
                    if (outline != null) {
                        outline.setRoundRect(0, 0, width, height, f7);
                    }
                }
            }
        });
        view.setClipToOutline(true);
    }

    @TargetApi(21)
    public static void clipRoundRectByWidth(@NonNull View view) {
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.easyconn.carman.utils.OutlineProvider.3
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (view2 != null) {
                    int width = view2.getWidth();
                    int height = view2.getHeight();
                    if (width <= 0 || height <= 0) {
                        return;
                    }
                    float f7 = width / 2.0f;
                    if (outline != null) {
                        outline.setRoundRect(0, 0, width, height, f7);
                    }
                }
            }
        });
        view.setClipToOutline(true);
    }

    @TargetApi(21)
    public static void clipRoundRect(@NonNull View view, final float f7) {
        if (f7 > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.easyconn.carman.utils.OutlineProvider.1
                /* JADX WARN: Code duplicated, block: B:9:0x001e  */
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    float f8;
                    if (view2 != null) {
                        float f9 = f7;
                        int width = view2.getWidth();
                        int height = view2.getHeight();
                        if (width <= 0 || height <= 0) {
                            f8 = f9;
                        } else {
                            float fMin = Math.min(width, height) / 2.0f;
                            if (f9 > fMin) {
                                f8 = fMin;
                            } else {
                                f8 = f9;
                            }
                        }
                        if (outline != null) {
                            outline.setRoundRect(0, 0, width, height, f8);
                        }
                    }
                }
            });
            view.setClipToOutline(true);
            return;
        }
        L.d(TAG, "clipRoundRect() return because radius: " + f7);
        view.setOutlineProvider(null);
    }
}
