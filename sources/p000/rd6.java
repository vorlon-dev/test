package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rd6 extends rf6 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f14707d = 0;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f14708c = new AtomicLong(-1);

    static {
        new kd6(1);
    }

    @Override // p000.rf6
    /* JADX INFO: renamed from: a */
    public final void mo6493a() {
        AtomicLong atomicLong = this.f14708c;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
