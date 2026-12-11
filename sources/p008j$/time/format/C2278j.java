package p008j$.time.format;

/* JADX INFO: renamed from: j$.time.format.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2278j extends C2279k {
    @Override // p008j$.time.format.C2279k
    /* JADX INFO: renamed from: b */
    public final boolean mo6085b(char c, char c2) {
        return C2284p.m6102b(c, c2);
    }

    @Override // p008j$.time.format.C2279k
    /* JADX INFO: renamed from: d */
    public final C2279k mo6086d(String str, String str2, C2279k c2279k) {
        return new C2278j(str, str2, c2279k);
    }

    @Override // p008j$.time.format.C2279k
    /* JADX INFO: renamed from: e */
    public final boolean mo6087e(CharSequence charSequence, int i, int i2) {
        int length = this.f7923a.length();
        if (length > i2 - i) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i5 = i3 + 1;
            int i6 = i + 1;
            if (!C2284p.m6102b(this.f7923a.charAt(i3), charSequence.charAt(i))) {
                return false;
            }
            i = i6;
            length = i4;
            i3 = i5;
        }
    }
}
