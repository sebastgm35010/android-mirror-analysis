package com.mapbox.maps;

import android.graphics.Bitmap;
import com.mapbox.geojson.Point;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/maps/Snapshot;", "Lcom/mapbox/maps/MapSnapshotInterface;", "snapshot", "Lcom/mapbox/maps/MapSnapshot;", "(Lcom/mapbox/maps/MapSnapshot;)V", "_bitmap", "Landroid/graphics/Bitmap;", "bitmap", "getBitmap", "()Landroid/graphics/Bitmap;", "coreSnapshot", "attributions", "", "", "coordinate", "Lcom/mapbox/geojson/Point;", "screenCoordinate", "Lcom/mapbox/maps/ScreenCoordinate;", "image", "Lcom/mapbox/maps/Image;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Snapshot implements MapSnapshotInterface {

    @NotNull
    private Bitmap _bitmap;

    @NotNull
    private final MapSnapshot coreSnapshot;

    public Snapshot(@NotNull MapSnapshot snapshot) {
        Intrinsics.j(snapshot, "snapshot");
        this.coreSnapshot = snapshot;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(snapshot.image().getWidth(), snapshot.image().getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(coreSnapsho…mage().height, configBmp)");
        this._bitmap = bitmapCreateBitmap;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(snapshot.image().getData());
        Intrinsics.i(byteBufferWrap, "wrap(coreSnapshot.image().data)");
        this._bitmap.copyPixelsFromBuffer(byteBufferWrap);
    }

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NotNull
    public List<String> attributions() {
        List<String> listAttributions = this.coreSnapshot.attributions();
        Intrinsics.i(listAttributions, "coreSnapshot.attributions()");
        return listAttributions;
    }

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NotNull
    public Point coordinate(@NotNull ScreenCoordinate screenCoordinate) {
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        Point pointCoordinate = this.coreSnapshot.coordinate(screenCoordinate);
        Intrinsics.i(pointCoordinate, "coreSnapshot.coordinate(screenCoordinate)");
        return pointCoordinate;
    }

    @NotNull
    /* JADX INFO: renamed from: getBitmap, reason: from getter */
    public final Bitmap get_bitmap() {
        return this._bitmap;
    }

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NotNull
    public Image image() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this._bitmap.getByteCount());
        Intrinsics.i(byteBufferAllocate, "allocate(_bitmap.byteCount)");
        this._bitmap.copyPixelsToBuffer(byteBufferAllocate);
        return new Image(this._bitmap.getWidth(), this._bitmap.getHeight(), byteBufferAllocate.array());
    }

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NotNull
    public ScreenCoordinate screenCoordinate(@NotNull Point coordinate) {
        Intrinsics.j(coordinate, "coordinate");
        ScreenCoordinate screenCoordinate = this.coreSnapshot.screenCoordinate(coordinate);
        Intrinsics.i(screenCoordinate, "coreSnapshot.screenCoordinate(coordinate)");
        return screenCoordinate;
    }
}
