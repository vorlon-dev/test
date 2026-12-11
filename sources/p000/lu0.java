package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lu0 {

    /* JADX INFO: renamed from: a */
    public final long f10182a;

    /* JADX INFO: renamed from: b */
    public final long f10183b;

    public lu0(long j, long j2) {
        if (j2 == 0) {
            this.f10182a = 0L;
            this.f10183b = 1L;
        } else {
            this.f10182a = j;
            this.f10183b = j2;
        }
    }

    public final String toString() {
        return this.f10182a + "/" + this.f10183b;
    }
}
