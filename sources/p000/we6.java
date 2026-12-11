package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class we6 implements ye6 {

    /* JADX INFO: renamed from: a */
    public static final se6 f18280a = new se6();

    /* JADX INFO: renamed from: a */
    public abstract String mo9828a();

    /* JADX INFO: renamed from: b */
    public abstract String mo9829b();

    /* JADX INFO: renamed from: c */
    public abstract int mo9830c();

    /* JADX INFO: renamed from: d */
    public abstract String mo9831d();

    /* JADX INFO: renamed from: e */
    public String mo10010e() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogSite{ class=");
        sb.append(mo9828a());
        sb.append(", method=");
        sb.append(mo9829b());
        sb.append(", line=");
        sb.append(mo9830c());
        if (mo9831d() != null) {
            sb.append(", file=");
            sb.append(mo9831d());
        }
        if (mo10010e() != null) {
            sb.append(", filePath=");
            sb.append(mo10010e());
        }
        sb.append(" }");
        return sb.toString();
    }
}
