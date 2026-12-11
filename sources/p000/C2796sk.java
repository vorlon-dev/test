package p000;

/* JADX INFO: renamed from: sk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2796sk {

    /* JADX INFO: renamed from: a */
    public C2876uk f15493a;

    /* JADX INFO: renamed from: b */
    public String f15494b;

    /* JADX INFO: renamed from: c */
    public String f15495c;

    /* JADX INFO: renamed from: d */
    public long f15496d;

    /* JADX INFO: renamed from: e */
    public byte f15497e;

    /* JADX INFO: renamed from: a */
    public final C2837tk m9852a() {
        C2876uk c2876uk;
        String str;
        String str2;
        if (this.f15497e == 1 && (c2876uk = this.f15493a) != null && (str = this.f15494b) != null && (str2 = this.f15495c) != null) {
            return new C2837tk(c2876uk, str, str2, this.f15496d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f15493a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.f15494b == null) {
            sb.append(" parameterKey");
        }
        if (this.f15495c == null) {
            sb.append(" parameterValue");
        }
        if ((this.f15497e & 1) == 0) {
            sb.append(" templateVersion");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
