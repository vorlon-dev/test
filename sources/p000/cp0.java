package p000;

import io.ktor.util.date.GMTDateParser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cp0 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final cp0 f3198a = new cp0();

    /* JADX INFO: renamed from: b */
    public static final tf3 f3199b = new tf3("kotlin.time.Duration", sf3.f15420w);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        zo0 zo0Var = ap0.Companion;
        String strMo3036y = nh0Var.mo3036y();
        zo0Var.getClass();
        strMo3036y.getClass();
        try {
            long jM9091s = q65.m9091s(strMo3036y);
            if (jM9091s == ap0.f1042d) {
                throw new IllegalStateException("invariant failed");
            }
            return new ap0(jM9091s);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(n32.m7633i("Invalid ISO duration string format: '", strMo3036y, "'."), e);
        }
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f3199b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        long j;
        long j2 = ((ap0) obj).f1043a;
        zo0 zo0Var = ap0.Companion;
        StringBuilder sb = new StringBuilder();
        if (j2 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        boolean z = true;
        if (j2 < 0) {
            j = ((-(j2 >> 1)) << 1) + ((long) (((int) j2) & 1));
            ap0.Companion.getClass();
            int i = bp0.f1657a;
        } else {
            j = j2;
        }
        long jM1205h = ap0.m1205h(j, dp0.HOURS);
        int iM1205h = ap0.m1203f(j) ? 0 : (int) (ap0.m1205h(j, dp0.MINUTES) % 60);
        int iM1205h2 = ap0.m1203f(j) ? 0 : (int) (ap0.m1205h(j, dp0.SECONDS) % 60);
        int iM1202e = ap0.m1202e(j);
        if (ap0.m1203f(j2)) {
            jM1205h = 9999999999999L;
        }
        boolean z2 = jM1205h != 0;
        boolean z3 = (iM1205h2 == 0 && iM1202e == 0) ? false : true;
        if (iM1205h == 0 && (!z3 || !z2)) {
            z = false;
        }
        if (z2) {
            sb.append(jM1205h);
            sb.append('H');
        }
        if (z) {
            sb.append(iM1205h);
            sb.append(GMTDateParser.MONTH);
        }
        if (z3 || (!z2 && !z)) {
            ap0.m1199b(sb, iM1205h2, iM1202e, 9, "S", true);
        }
        tr0Var.mo10120r(sb.toString());
    }
}
