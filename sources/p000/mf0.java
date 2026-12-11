package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mf0 {

    /* JADX INFO: renamed from: a */
    public final lf0 f10536a;

    /* JADX INFO: renamed from: b */
    public final lf0 f10537b;

    /* JADX INFO: renamed from: c */
    public final double f10538c;

    public mf0(lf0 lf0Var, lf0 lf0Var2, double d) {
        this.f10536a = lf0Var;
        this.f10537b = lf0Var2;
        this.f10538c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf0)) {
            return false;
        }
        mf0 mf0Var = (mf0) obj;
        return this.f10536a == mf0Var.f10536a && this.f10537b == mf0Var.f10537b && Double.compare(this.f10538c, mf0Var.f10538c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f10538c) + ((this.f10537b.hashCode() + (this.f10536a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f10536a + ", crashlytics=" + this.f10537b + ", sessionSamplingRate=" + this.f10538c + ')';
    }
}
