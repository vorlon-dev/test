package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oc4 extends mc4 {

    /* JADX INFO: renamed from: c */
    public final Runnable f11731c;

    public oc4(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.f11731c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11731c.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f11731c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(lh0.m7241z(runnable));
        sb.append(", ");
        sb.append(this.f10490a);
        sb.append(", ");
        return ba0.m1379r(sb, this.f10491b ? "Blocking" : "Non-blocking", ']');
    }
}
