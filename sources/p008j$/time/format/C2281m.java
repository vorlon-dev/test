package p008j$.time.format;

/* JADX INFO: renamed from: j$.time.format.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2281m implements InterfaceC2273e {

    /* JADX INFO: renamed from: a */
    public final String f7929a;

    public C2281m(String str) {
        this.f7929a = str;
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public final int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        if (i > charSequence.length() || i < 0) {
            throw new IndexOutOfBoundsException();
        }
        String str = this.f7929a;
        return !c2284p.m6108g(charSequence, i, str, 0, str.length()) ? ~i : str.length() + i;
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    public final boolean mo6075s(C2286r c2286r, StringBuilder sb) {
        sb.append(this.f7929a);
        return true;
    }

    public final String toString() {
        return "'" + this.f7929a.replace("'", "''") + "'";
    }
}
