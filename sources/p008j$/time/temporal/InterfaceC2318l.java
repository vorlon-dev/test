package p008j$.time.temporal;

import p008j$.time.C2294h;

/* JADX INFO: renamed from: j$.time.temporal.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2318l extends InterfaceC2319m {
    /* JADX INFO: renamed from: a */
    default InterfaceC2318l mo5946a(long j, TemporalUnit temporalUnit) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = mo5949d(Long.MAX_VALUE, temporalUnit);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.mo5949d(j2, temporalUnit);
    }

    /* JADX INFO: renamed from: c */
    InterfaceC2318l mo5948c(long j, InterfaceC2323q interfaceC2323q);

    /* JADX INFO: renamed from: d */
    InterfaceC2318l mo5949d(long j, TemporalUnit temporalUnit);

    /* JADX INFO: renamed from: k */
    InterfaceC2318l mo6025m(C2294h c2294h);
}
