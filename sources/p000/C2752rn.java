package p000;

/* JADX INFO: renamed from: rn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2752rn extends C2840tn {
    public C2752rn(String str, String str2) {
        this(new C2666pn(str, str2.toCharArray()), (Character) '=');
    }

    @Override // p000.C2840tn
    /* JADX INFO: renamed from: b */
    public final int mo9300b(byte[] bArr, CharSequence charSequence) throws C2800sn {
        CharSequence charSequenceM10074f = m10074f(charSequence);
        int length = charSequenceM10074f.length();
        C2666pn c2666pn = this.f16288a;
        if (!c2666pn.f13544h[length % c2666pn.f13541e]) {
            throw new C2800sn("Invalid input length " + charSequenceM10074f.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceM10074f.length()) {
            int i3 = i + 2;
            int iM8918a = (c2666pn.m8918a(charSequenceM10074f.charAt(i + 1)) << 12) | (c2666pn.m8918a(charSequenceM10074f.charAt(i)) << 18);
            int i4 = i2 + 1;
            bArr[i2] = (byte) (iM8918a >>> 16);
            if (i3 < charSequenceM10074f.length()) {
                int i5 = i + 3;
                int iM8918a2 = iM8918a | (c2666pn.m8918a(charSequenceM10074f.charAt(i3)) << 6);
                int i6 = i2 + 2;
                bArr[i4] = (byte) ((iM8918a2 >>> 8) & 255);
                if (i5 < charSequenceM10074f.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iM8918a2 | c2666pn.m8918a(charSequenceM10074f.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i2 = i4;
                i = i3;
            }
        }
        return i2;
    }

    @Override // p000.C2840tn
    /* JADX INFO: renamed from: e */
    public final void mo9301e(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        jd1.m6451w(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            C2666pn c2666pn = this.f16288a;
            char[] cArr = c2666pn.f13538b;
            char[] cArr2 = c2666pn.f13538b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            m10073d(sb, bArr, i2, i - i2);
        }
    }

    public C2752rn(C2666pn c2666pn, Character ch) {
        super(c2666pn, ch);
        jd1.m6441n(c2666pn.f13538b.length == 64);
    }
}
