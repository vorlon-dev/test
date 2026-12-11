package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ko4 {
    /* JADX INFO: renamed from: a */
    public static jo4 m6887a(Object obj) {
        kb1 kb1Var = (kb1) obj;
        jo4 jo4Var = kb1Var.unknownFields;
        if (jo4Var != jo4.f8592f) {
            return jo4Var;
        }
        jo4 jo4Var2 = new jo4(0, new int[8], new Object[8], true);
        kb1Var.unknownFields = jo4Var2;
        return jo4Var2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6888b(int i, a10 a10Var, Object obj) throws yz1 {
        int i2 = a10Var.f21b;
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) a10Var.f24e;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            a10Var.m87y(0);
            ((jo4) obj).m6558c(i3 << 3, Long.valueOf(abstractC2439kx.mo6960n()));
            return true;
        }
        if (i4 == 1) {
            a10Var.m87y(1);
            ((jo4) obj).m6558c((i3 << 3) | 1, Long.valueOf(abstractC2439kx.mo6957k()));
            return true;
        }
        if (i4 == 2) {
            ((jo4) obj).m6558c((i3 << 3) | 2, a10Var.m51g());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw yz1.m11816b();
            }
            a10Var.m87y(5);
            ((jo4) obj).m6558c(5 | (i3 << 3), Integer.valueOf(abstractC2439kx.mo6956j()));
            return true;
        }
        jo4 jo4Var = new jo4(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new yz1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (a10Var.m41b() != Integer.MAX_VALUE && m6888b(i7, a10Var, jo4Var)) {
        }
        if (i6 != a10Var.f21b) {
            throw new yz1("Protocol message end-group tag did not match expected tag.");
        }
        if (jo4Var.f8597e) {
            jo4Var.f8597e = false;
        }
        ((jo4) obj).m6558c(i5 | 3, jo4Var);
        return true;
    }
}
