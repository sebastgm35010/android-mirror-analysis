package com.google.maps.android.data;

import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import java.util.Observable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Style extends Observable {
    protected MarkerOptions mMarkerOptions = new MarkerOptions();
    protected PolygonOptions mPolygonOptions;
    protected PolylineOptions mPolylineOptions;

    public Style() {
        PolylineOptions polylineOptions = new PolylineOptions();
        this.mPolylineOptions = polylineOptions;
        polylineOptions.clickable(true);
        PolygonOptions polygonOptions = new PolygonOptions();
        this.mPolygonOptions = polygonOptions;
        polygonOptions.clickable(true);
    }

    public float getRotation() {
        return this.mMarkerOptions.getRotation();
    }

    public void setLineStringWidth(float f7) {
        this.mPolylineOptions.width(f7);
    }

    public void setMarkerHotSpot(float f7, float f8, String str, String str2) {
        if (!str.equals("fraction")) {
            f7 = 0.5f;
        }
        if (!str2.equals("fraction")) {
            f8 = 1.0f;
        }
        this.mMarkerOptions.anchor(f7, f8);
    }

    public void setMarkerRotation(float f7) {
        this.mMarkerOptions.rotation(f7);
    }

    public void setPolygonFillColor(int i7) {
        this.mPolygonOptions.fillColor(i7);
    }

    public void setPolygonStrokeWidth(float f7) {
        this.mPolygonOptions.strokeWidth(f7);
    }
}
