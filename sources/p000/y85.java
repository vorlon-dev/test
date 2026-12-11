package p000;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y85 {

    /* JADX INFO: renamed from: a */
    public int f19479a;

    /* JADX INFO: renamed from: b */
    public int f19480b;

    /* JADX INFO: renamed from: c */
    public Object f19481c;

    /* JADX INFO: renamed from: h */
    public static y85 m11534h(InputStream inputStream, int i) {
        if (i <= 0) {
            C0522cg.m1952l("bufferSize must be > 0");
            return null;
        }
        if (inputStream != null) {
            return new x85(inputStream, i);
        }
        w85 w85Var = new w85(ka5.f9056a);
        try {
            w85Var.mo10868a(0);
            return w85Var;
        } catch (pa5 e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m11535j(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    /* JADX INFO: renamed from: k */
    public static long m11536k(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    /* JADX INFO: renamed from: n */
    public static long m11537n(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: renamed from: o */
    public static bh5 m11538o(byte[] bArr, int i, int i2) {
        bh5 bh5Var = new bh5(bArr, i, i2);
        try {
            bh5Var.mo1490q(i2);
            return bh5Var;
        } catch (th5 e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo1466A();

    /* JADX INFO: renamed from: B */
    public abstract long mo10855B();

    /* JADX INFO: renamed from: C */
    public abstract int mo1467C();

    /* JADX INFO: renamed from: D */
    public abstract long mo10856D();

    /* JADX INFO: renamed from: E */
    public abstract int mo1468E();

    /* JADX INFO: renamed from: F */
    public abstract int mo1469F();

    /* JADX INFO: renamed from: G */
    public abstract long mo10857G();

    /* JADX INFO: renamed from: H */
    public abstract int mo1470H();

    /* JADX INFO: renamed from: I */
    public abstract long mo1471I();

    /* JADX INFO: renamed from: J */
    public abstract boolean mo10858J();

    /* JADX INFO: renamed from: K */
    public abstract long mo1472K();

    /* JADX INFO: renamed from: L */
    public abstract String mo10859L();

    /* JADX INFO: renamed from: M */
    public abstract String mo10860M();

    /* JADX INFO: renamed from: N */
    public abstract long mo1473N();

    /* JADX INFO: renamed from: O */
    public abstract u85 mo10861O();

    /* JADX INFO: renamed from: P */
    public abstract long mo1474P();

    /* JADX INFO: renamed from: Q */
    public abstract byte[] mo10862Q();

    /* JADX INFO: renamed from: R */
    public abstract int mo10863R();

    /* JADX INFO: renamed from: S */
    public abstract long mo1475S();

    /* JADX INFO: renamed from: T */
    public abstract int mo10864T();

    /* JADX INFO: renamed from: U */
    public abstract ah5 mo1476U();

    /* JADX INFO: renamed from: V */
    public abstract int mo10865V();

    /* JADX INFO: renamed from: W */
    public abstract String mo1477W();

    /* JADX INFO: renamed from: X */
    public abstract long mo10866X();

    /* JADX INFO: renamed from: Y */
    public abstract String mo1478Y();

    /* JADX INFO: renamed from: Z */
    public abstract int mo10867Z();

    /* JADX INFO: renamed from: a */
    public abstract int mo10868a(int i);

    /* JADX INFO: renamed from: a0 */
    public abstract long mo10869a0();

    /* JADX INFO: renamed from: b */
    public abstract void mo10870b(int i);

    /* JADX INFO: renamed from: b0 */
    public abstract boolean mo1479b0();

    /* JADX INFO: renamed from: c */
    public abstract int mo10871c();

    /* JADX INFO: renamed from: c0 */
    public abstract int mo10872c0();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo10873d();

    /* JADX INFO: renamed from: d0 */
    public abstract boolean mo1480d0();

    /* JADX INFO: renamed from: e */
    public abstract int mo10874e();

    /* JADX INFO: renamed from: e0 */
    public abstract long mo10875e0();

    /* JADX INFO: renamed from: f */
    public abstract int mo10876f(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: g */
    public abstract void mo10878g(int i);

    /* JADX INFO: renamed from: i */
    public void m11539i() throws pa5 {
        boolean zMo10885u;
        do {
            int iMo10883m = mo10883m();
            if (iMo10883m == 0) {
                return;
            }
            int i = this.f19479a;
            int i2 = this.f19480b;
            if (i + i2 >= 100) {
                nl5.m7799g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                return;
            } else {
                this.f19480b = i2 + 1;
                zMo10885u = mo10885u(iMo10883m);
                this.f19480b--;
            }
        } while (zMo10885u);
    }

    /* JADX INFO: renamed from: l */
    public abstract double mo1487l();

    /* JADX INFO: renamed from: m */
    public abstract int mo10883m();

    /* JADX INFO: renamed from: p */
    public abstract float mo1489p();

    /* JADX INFO: renamed from: q */
    public abstract int mo1490q(int i);

    /* JADX INFO: renamed from: r */
    public abstract void mo10884r(int i);

    /* JADX INFO: renamed from: s */
    public abstract int mo1491s();

    /* JADX INFO: renamed from: t */
    public abstract void mo1492t(int i);

    /* JADX INFO: renamed from: u */
    public abstract boolean mo10885u(int i);

    /* JADX INFO: renamed from: v */
    public abstract double mo10886v();

    /* JADX INFO: renamed from: w */
    public abstract int mo1493w();

    /* JADX INFO: renamed from: x */
    public abstract void mo1494x(int i);

    /* JADX INFO: renamed from: y */
    public abstract float mo10887y();

    /* JADX INFO: renamed from: z */
    public abstract int mo1495z();
}
