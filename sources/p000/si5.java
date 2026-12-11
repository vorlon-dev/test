package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class si5 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f15475a;

    public si5(Unsafe unsafe) {
        this.f15475a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public abstract double mo9516a(Object obj, long j);

    /* JADX INFO: renamed from: b */
    public abstract void mo9517b(Object obj, long j, double d);

    /* JADX INFO: renamed from: c */
    public abstract void mo9518c(Object obj, long j, float f);

    /* JADX INFO: renamed from: d */
    public final void m9846d(Object obj, long j, int i) {
        this.f15475a.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: e */
    public final void m9847e(Object obj, long j, long j2) {
        this.f15475a.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo9519f(Object obj, long j, boolean z);

    /* JADX INFO: renamed from: g */
    public abstract float mo9520g(Object obj, long j);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo9521h(long j, Object obj);

    /* JADX INFO: renamed from: i */
    public final int m9848i(long j, Object obj) {
        return this.f15475a.getInt(obj, j);
    }

    /* JADX INFO: renamed from: j */
    public final long m9849j(long j, Object obj) {
        return this.f15475a.getLong(obj, j);
    }
}
