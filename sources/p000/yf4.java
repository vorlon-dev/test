package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yf4 extends ag4 {

    /* JADX INFO: renamed from: d */
    public final bm0 f19644d;

    /* JADX INFO: renamed from: e */
    public String f19645e;

    /* JADX INFO: renamed from: f */
    public boolean f19646f;

    /* JADX INFO: renamed from: g */
    public C2998xf f19647g;

    /* JADX INFO: renamed from: h */
    public final bm0 f19648h;

    /* JADX INFO: renamed from: i */
    public final bm0 f19649i;

    /* JADX INFO: renamed from: j */
    public boolean f19650j;

    public yf4(int i, kh1 kh1Var) {
        super(i);
        this.f19644d = new bm0(17, false);
        this.f19646f = false;
        int i2 = 17;
        boolean z = false;
        this.f19648h = new bm0(i2, z);
        this.f19649i = new bm0(i2, z);
        this.f19650j = false;
        kh1Var.getClass();
    }

    /* JADX INFO: renamed from: g */
    public final void m11595g(char c, int i, int i2) {
        this.f19649i.m1554i(c);
    }

    /* JADX INFO: renamed from: h */
    public final void m11596h(int i, int i2, int[] iArr) {
        for (int i3 : iArr) {
            bm0 bm0Var = this.f19649i;
            StringBuilder sb = (StringBuilder) bm0Var.f1637c;
            if (sb != null) {
                sb.appendCodePoint(i3);
            } else if (((String) bm0Var.f1636b) != null) {
                StringBuilder sbM6343b = j74.m6343b();
                bm0Var.f1637c = sbM6343b;
                sbM6343b.append((String) bm0Var.f1636b);
                bm0Var.f1636b = null;
                ((StringBuilder) bm0Var.f1637c).appendCodePoint(i3);
            } else {
                bm0Var.f1636b = String.valueOf(Character.toChars(i3));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11597i(String str) {
        String strReplace = str.replace((char) 0, (char) 65533);
        bm0 bm0Var = this.f19644d;
        bm0Var.m1555j(strReplace);
        this.f19645e = nz1.m7920z(bm0Var.m1568x());
    }

    /* JADX INFO: renamed from: j */
    public final void m11598j(String str) {
        bm0 bm0Var = this.f19644d;
        bm0Var.m1565u();
        bm0Var.f1636b = str;
        this.f19645e = nz1.m7920z(bm0Var.m1568x());
    }

    /* JADX INFO: renamed from: k */
    public final void m11599k() {
        String strM1568x;
        if (this.f19647g == null) {
            this.f19647g = new C2998xf();
        }
        bm0 bm0Var = this.f19648h;
        boolean zM1559o = bm0Var.m1559o();
        bm0 bm0Var2 = this.f19649i;
        if (zM1559o && this.f19647g.size() < 512) {
            String strTrim = bm0Var.m1568x().trim();
            if (!strTrim.isEmpty()) {
                if (bm0Var2.m1559o()) {
                    strM1568x = bm0Var2.m1568x();
                } else {
                    strM1568x = this.f19650j ? "" : null;
                }
                this.f19647g.m11276a(strTrim, strM1568x);
            }
        }
        bm0Var.m1565u();
        bm0Var2.m1565u();
        this.f19650j = false;
    }

    /* JADX INFO: renamed from: l */
    public final String m11600l() {
        String str = this.f19645e;
        if (str == null || str.isEmpty()) {
            throw new pq4("Must be false");
        }
        return this.f19645e;
    }

    @Override // p000.ag4
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public yf4 mo367f() {
        this.f300b = -1;
        this.f301c = -1;
        this.f19644d.m1565u();
        this.f19645e = null;
        this.f19646f = false;
        this.f19647g = null;
        this.f19648h.m1565u();
        this.f19649i.m1565u();
        this.f19650j = false;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final String m11601n() {
        String strM1568x = this.f19644d.m1568x();
        return strM1568x.isEmpty() ? "[unset]" : strM1568x;
    }
}
