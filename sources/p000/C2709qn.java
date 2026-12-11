package p000;

/* JADX INFO: renamed from: qn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2709qn extends C2840tn {

    /* JADX INFO: renamed from: h */
    public final char[] f14251h;

    public C2709qn(C2666pn c2666pn) {
        super(c2666pn, (Character) null);
        this.f14251h = new char[512];
        char[] cArr = c2666pn.f13538b;
        jd1.m6441n(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.f14251h;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // p000.C2840tn
    /* JADX INFO: renamed from: b */
    public final int mo9300b(byte[] bArr, CharSequence charSequence) throws C2800sn {
        if (charSequence.length() % 2 == 1) {
            throw new C2800sn("Invalid input length " + charSequence.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            C2666pn c2666pn = this.f16288a;
            bArr[i2] = (byte) ((c2666pn.m8918a(cCharAt) << 4) | c2666pn.m8918a(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // p000.C2840tn
    /* JADX INFO: renamed from: e */
    public final void mo9301e(StringBuilder sb, byte[] bArr, int i) {
        jd1.m6451w(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.f14251h;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
