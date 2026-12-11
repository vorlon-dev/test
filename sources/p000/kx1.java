package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kx1 {

    /* JADX INFO: renamed from: a */
    public int f9516a;

    /* JADX INFO: renamed from: b */
    public int f9517b;

    /* JADX INFO: renamed from: c */
    public int f9518c;

    /* JADX INFO: renamed from: d */
    public int[] f9519d;

    /* JADX INFO: renamed from: a */
    public static String m6973a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append('\"');
        for (int i : iArr) {
            dc0.m2976R(i, sb);
        }
        sb.append('\"');
        return sb.toString();
    }

    public final String toString() {
        switch (this.f9516a) {
            case 1:
                return "alt -> " + this.f9517b + ", " + this.f9518c;
            case 2:
                return "altmatch -> " + this.f9517b + ", " + this.f9518c;
            case 3:
                return "cap " + this.f9518c + " -> " + this.f9517b;
            case 4:
                return "empty " + this.f9518c + " -> " + this.f9517b;
            case 5:
                return "fail";
            case 6:
                return "match";
            case 7:
                return "nop -> " + this.f9517b;
            case 8:
                if (this.f9519d == null) {
                    return "rune <null>";
                }
                StringBuilder sb = new StringBuilder("rune ");
                sb.append(m6973a(this.f9519d));
                sb.append((this.f9518c & 1) != 0 ? "/i" : "");
                sb.append(" -> ");
                sb.append(this.f9517b);
                return sb.toString();
            case 9:
                return "rune1 " + m6973a(this.f9519d) + " -> " + this.f9517b;
            case 10:
                return "any -> " + this.f9517b;
            case 11:
                return "anynotnl -> " + this.f9517b;
            default:
                C0522cg.m1953m("unhandled case in Inst.toString");
                return null;
        }
    }
}
