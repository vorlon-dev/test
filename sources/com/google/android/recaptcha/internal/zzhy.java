package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;
import p000.AbstractC2606oe;
import p000.a34;
import p000.h10;
import p000.mr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhy {
    private List zza = mr0.f10746a;

    public final long zza(long[] jArr) {
        Iterator it = h10.m4372N0(AbstractC2606oe.m8075b0(jArr), this.zza).iterator();
        if (!it.hasNext()) {
            a34.m138k("Empty collection can't be reduced.");
            return 0L;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Long.valueOf(((Number) it.next()).longValue() ^ ((Number) next).longValue());
        }
        return ((Number) next).longValue();
    }

    public final void zzb(long[] jArr) {
        this.zza = AbstractC2606oe.m8075b0(jArr);
    }
}
