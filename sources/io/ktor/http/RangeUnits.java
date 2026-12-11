package io.ktor.http;

import p000.AbstractC2606oe;
import p000.gs0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum RangeUnits {
    Bytes("bytes"),
    None("none");

    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    private final String unitToken;

    RangeUnits(String str) {
        this.unitToken = str;
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    public final String getUnitToken() {
        return this.unitToken;
    }
}
