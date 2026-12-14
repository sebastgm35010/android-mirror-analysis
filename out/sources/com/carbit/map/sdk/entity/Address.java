package com.carbit.map.sdk.entity;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/carbit/map/sdk/entity/Address;", "", "address_number", "", "id", "name", "street_name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress_number", "()Ljava/lang/String;", "getId", "getName", "getStreet_name", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Address {

    @NotNull
    private final String address_number;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @NotNull
    private final String street_name;

    public Address(@NotNull String address_number, @NotNull String id, @NotNull String name, @NotNull String street_name) {
        Intrinsics.j(address_number, "address_number");
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(street_name, "street_name");
        this.address_number = address_number;
        this.id = id;
        this.name = name;
        this.street_name = street_name;
    }

    public static /* synthetic */ Address copy$default(Address address, String str, String str2, String str3, String str4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = address.address_number;
        }
        if ((i7 & 2) != 0) {
            str2 = address.id;
        }
        if ((i7 & 4) != 0) {
            str3 = address.name;
        }
        if ((i7 & 8) != 0) {
            str4 = address.street_name;
        }
        return address.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress_number() {
        return this.address_number;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStreet_name() {
        return this.street_name;
    }

    @NotNull
    public final Address copy(@NotNull String address_number, @NotNull String id, @NotNull String name, @NotNull String street_name) {
        Intrinsics.j(address_number, "address_number");
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(street_name, "street_name");
        return new Address(address_number, id, name, street_name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Address)) {
            return false;
        }
        Address address = (Address) other;
        return Intrinsics.e(this.address_number, address.address_number) && Intrinsics.e(this.id, address.id) && Intrinsics.e(this.name, address.name) && Intrinsics.e(this.street_name, address.street_name);
    }

    @NotNull
    public final String getAddress_number() {
        return this.address_number;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getStreet_name() {
        return this.street_name;
    }

    public int hashCode() {
        return (((((this.address_number.hashCode() * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.street_name.hashCode();
    }

    @NotNull
    public String toString() {
        return "Address(address_number=" + this.address_number + ", id=" + this.id + ", name=" + this.name + ", street_name=" + this.street_name + ')';
    }
}
