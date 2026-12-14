package com.carbit.map.sdk.eventbus;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u0001H\u001c\"\b\b\u0000\u0010\u001c*\u00020\u001d¢\u0006\u0002\u0010\u001eJ\u001f\u0010\u001b\u001a\u0004\u0018\u0001H\u001c\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020!\"\b\b\u0000\u0010\u001c*\u00020!J\u0018\u0010 \u001a\u00020!\"\b\b\u0000\u0010\u001c*\u00020!2\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\"\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0015J\t\u0010#\u001a\u00020\u0017HÖ\u0001J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001dJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020!J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0011J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0017J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001aJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0015J\u0016\u0010$\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001dJ\u0016\u0010$\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020!J\u0016\u0010$\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0011J\u0016\u0010$\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0017J\u0016\u0010$\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0017J\t\u0010'\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004¨\u0006)"}, d2 = {"Lcom/carbit/map/sdk/eventbus/MessageEvent;", "", "type", "Lcom/carbit/map/sdk/eventbus/MessageType;", "(Lcom/carbit/map/sdk/eventbus/MessageType;)V", "bundle", "Landroid/os/Bundle;", "getBundle", "()Landroid/os/Bundle;", "setBundle", "(Landroid/os/Bundle;)V", "getType", "()Lcom/carbit/map/sdk/eventbus/MessageType;", "setType", "component1", "copy", "equals", "", "other", "getBoolean", "key", "", "getID", "", "getInt", "getLong", "", "getParcelable", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/os/Parcelable;", "()Landroid/os/Parcelable;", "(Ljava/lang/String;)Landroid/os/Parcelable;", "getSerializable", "Ljava/io/Serializable;", "getString", "hashCode", "put", EasyDriveProp.VALUE, "putId", "toString", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MessageEvent {

    @NotNull
    private static final String TAG = "MessageEvent";

    @NotNull
    private Bundle bundle;

    @NotNull
    private MessageType type;

    public MessageEvent(@NotNull MessageType type) {
        Intrinsics.j(type, "type");
        this.type = type;
        L.i(TAG, type.name());
        this.bundle = new Bundle();
    }

    public static /* synthetic */ MessageEvent copy$default(MessageEvent messageEvent, MessageType messageType, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            messageType = messageEvent.type;
        }
        return messageEvent.copy(messageType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageType getType() {
        return this.type;
    }

    @NotNull
    public final MessageEvent copy(@NotNull MessageType type) {
        Intrinsics.j(type, "type");
        return new MessageEvent(type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MessageEvent) && this.type == ((MessageEvent) other).type;
    }

    public final boolean getBoolean() {
        return this.bundle.getBoolean("key_bool");
    }

    @NotNull
    public final Bundle getBundle() {
        return this.bundle;
    }

    public final int getID() {
        return this.bundle.getInt("key_id");
    }

    public final int getInt() {
        return this.bundle.getInt("key_int");
    }

    public final long getLong() {
        return this.bundle.getLong("key_long");
    }

    @Nullable
    public final <T extends Parcelable> T getParcelable() {
        return (T) this.bundle.getParcelable("key_parcelable");
    }

    @NotNull
    public final <T extends Serializable> Serializable getSerializable() {
        Serializable serializable = this.bundle.getSerializable("key_serializable");
        if (serializable != null) {
            return serializable;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of com.carbit.map.sdk.eventbus.MessageEvent.getSerializable");
    }

    @Nullable
    public final String getString() {
        return this.bundle.getString("key_string");
    }

    @NotNull
    public final MessageType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    @NotNull
    public final MessageEvent put(int value) {
        this.bundle.putInt("key_int", value);
        return this;
    }

    @NotNull
    public final MessageEvent putId(int value) {
        this.bundle.putInt("key_id", value);
        return this;
    }

    public final void setBundle(@NotNull Bundle bundle) {
        Intrinsics.j(bundle, "<set-?>");
        this.bundle = bundle;
    }

    public final void setType(@NotNull MessageType messageType) {
        Intrinsics.j(messageType, "<set-?>");
        this.type = messageType;
    }

    @NotNull
    public String toString() {
        return "MessageEvent(type=" + this.type + ')';
    }

    public final boolean getBoolean(@NotNull String key) {
        Intrinsics.j(key, "key");
        return this.bundle.getBoolean(key);
    }

    public final int getInt(@NotNull String key) {
        Intrinsics.j(key, "key");
        return this.bundle.getInt(key);
    }

    @Nullable
    public final <T extends Parcelable> T getParcelable(@NotNull String key) {
        Intrinsics.j(key, "key");
        return (T) this.bundle.getParcelable(key);
    }

    @NotNull
    public final <T extends Serializable> Serializable getSerializable(@NotNull String key) {
        Intrinsics.j(key, "key");
        Serializable serializable = this.bundle.getSerializable(key);
        if (serializable != null) {
            return serializable;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of com.carbit.map.sdk.eventbus.MessageEvent.getSerializable");
    }

    @Nullable
    public final String getString(@NotNull String key) {
        Intrinsics.j(key, "key");
        return this.bundle.getString(key);
    }

    @NotNull
    public final MessageEvent put(long value) {
        this.bundle.putLong("key_long", value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull String value) {
        Intrinsics.j(value, "value");
        this.bundle.putString("key_string", value);
        return this;
    }

    @NotNull
    public final MessageEvent put(boolean value) {
        this.bundle.putBoolean("key_bool", value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull Serializable value) {
        Intrinsics.j(value, "value");
        this.bundle.putSerializable("key_serializable", value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull Parcelable value) {
        Intrinsics.j(value, "value");
        this.bundle.putParcelable("key_parcelable", value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull String key, int value) {
        Intrinsics.j(key, "key");
        this.bundle.putInt(key, value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull String key, @NotNull String value) {
        Intrinsics.j(key, "key");
        Intrinsics.j(value, "value");
        this.bundle.putString(key, value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull String key, boolean value) {
        Intrinsics.j(key, "key");
        this.bundle.putBoolean(key, value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull String key, @NotNull Serializable value) {
        Intrinsics.j(key, "key");
        Intrinsics.j(value, "value");
        this.bundle.putSerializable(key, value);
        return this;
    }

    @NotNull
    public final MessageEvent put(@NotNull String key, @NotNull Parcelable value) {
        Intrinsics.j(key, "key");
        Intrinsics.j(value, "value");
        this.bundle.putParcelable(key, value);
        return this;
    }
}
