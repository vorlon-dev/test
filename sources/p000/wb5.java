package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wb5 {

    /* JADX INFO: renamed from: a */
    public final o85 f18207a;

    /* JADX INFO: renamed from: b */
    public final String f18208b;

    /* JADX INFO: renamed from: c */
    public final Object[] f18209c;

    /* JADX INFO: renamed from: d */
    public final int f18210d;

    public wb5(o85 o85Var, String str, Object[] objArr) {
        this.f18207a = o85Var;
        this.f18208b = str;
        this.f18209c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f18210d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.f18210d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m10975a() {
        int i = this.f18210d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}
