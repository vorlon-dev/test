package com.zen.music.zenmusic.dsp.core.models;

import p000.AbstractC2606oe;
import p000.dx3;
import p000.gs0;
import p000.i62;
import p000.js0;
import p000.r42;
import p000.si0;
import p000.tx3;
import p000.v90;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public enum FilterType {
    PK,
    LSC,
    HSC,
    LPQ,
    HPQ;

    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    public static final Companion Companion = new Companion(null);
    private static final w52 $cachedSerializer$delegate = tx3.m10190r(i62.f6985a, new v90(16));

    /* JADX INFO: Access modifiers changed from: private */
    public static final r42 _init_$_anonymous_() {
        FilterType[] filterTypeArrValues = values();
        filterTypeArrValues.getClass();
        return new js0("com.zen.music.zenmusic.dsp.core.models.FilterType", filterTypeArrValues);
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private final /* synthetic */ r42 get$cachedSerializer() {
            return (r42) FilterType.$cachedSerializer$delegate.getValue();
        }

        public final r42 serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }
}
