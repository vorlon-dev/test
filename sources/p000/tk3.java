package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tk3 {

    /* JADX INFO: renamed from: a */
    public final AbstractC2817t1 f16170a;

    /* JADX INFO: renamed from: b */
    public final String f16171b;

    /* JADX INFO: renamed from: c */
    public final Object[] f16172c;

    /* JADX INFO: renamed from: d */
    public final int f16173d;

    public tk3(kb1 kb1Var, String str, Object[] objArr) {
        this.f16170a = kb1Var;
        this.f16171b = str;
        this.f16172c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f16173d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f16173d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m10068a() {
        int i = this.f16173d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}
