package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g73 {

    /* JADX INFO: renamed from: a */
    public final String f5673a;

    /* JADX INFO: renamed from: b */
    public final f83 f5674b;

    /* JADX INFO: renamed from: c */
    public final float f5675c;

    /* JADX INFO: renamed from: d */
    public final long f5676d;

    /* JADX INFO: renamed from: e */
    public long f5677e;

    public g73(String str, f83 f83Var, float f, long j, long j2) {
        str.getClass();
        this.f5673a = str;
        this.f5674b = f83Var;
        this.f5675c = f;
        this.f5676d = j;
        this.f5677e = j2;
    }

    public final String toString() {
        return "OutcomeEventParams{outcomeId='" + this.f5673a + "', outcomeSource=" + this.f5674b + ", weight=" + this.f5675c + ", timestamp=" + this.f5677e + ", sessionTime=" + this.f5676d + '}';
    }
}
