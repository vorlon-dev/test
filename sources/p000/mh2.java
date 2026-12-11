package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mh2 {

    /* JADX INFO: renamed from: a */
    public final fa3 f10607a;

    /* JADX INFO: renamed from: b */
    public final int[] f10608b;

    /* JADX INFO: renamed from: c */
    public final int f10609c;

    /* JADX INFO: renamed from: d */
    public final gr3 f10610d;

    /* JADX INFO: renamed from: e */
    public final int f10611e;

    /* JADX INFO: renamed from: f */
    public boolean f10612f;

    /* JADX INFO: renamed from: g */
    public boolean f10613g;

    /* JADX INFO: renamed from: h */
    public int f10614h;

    public mh2(fa3 fa3Var, CharSequence charSequence) {
        this.f10607a = fa3Var;
        int i = fa3Var.f4910b.f9311d;
        this.f10609c = i;
        this.f10608b = new int[(i * 2) + 2];
        gr3 gr3Var = new gr3((char) 0, 16);
        gr3Var.f6099b = charSequence;
        this.f10610d = gr3Var;
        this.f10611e = charSequence.length();
        this.f10612f = false;
        this.f10613g = false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7479a() {
        int i;
        boolean z = this.f10612f;
        int[] iArr = this.f10608b;
        if (z) {
            int i2 = iArr[1];
            if (iArr[0] == i2) {
                i2++;
            }
            i = i2;
        } else {
            i = 0;
        }
        if (!this.f10607a.f4910b.m6854a(this.f10610d, i, this.f10611e, 0, iArr, 1)) {
            return false;
        }
        this.f10612f = true;
        this.f10613g = false;
        this.f10614h = 0;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final String m7480b(int i) {
        m7481c(i);
        int i2 = i * 2;
        int[] iArr = this.f10608b;
        int i3 = iArr[i2];
        m7481c(i);
        int i4 = iArr[i2 + 1];
        if (i3 >= 0 || i4 >= 0) {
            return ((CharSequence) this.f10610d.f6099b).subSequence(i3, i4).toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m7481c(int i) {
        int i2;
        if (i < 0 || i > (i2 = this.f10609c)) {
            C0522cg.m1949i(n32.m7629e(i, "Group index out of bounds: "));
            return;
        }
        if (!this.f10612f) {
            C0522cg.m1953m("perhaps no match attempted");
            return;
        }
        if (i == 0 || this.f10613g) {
            return;
        }
        int[] iArr = this.f10608b;
        int i3 = iArr[1] + 1;
        int i4 = this.f10611e;
        if (this.f10607a.f4910b.m6854a(this.f10610d, iArr[0], i3 > i4 ? i4 : i3, this.f10614h, iArr, i2 + 1)) {
            this.f10613g = true;
        } else {
            C0522cg.m1953m("inconsistency in matching group data");
        }
    }
}
