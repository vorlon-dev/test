package p000;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.C2428c;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x64 extends dc0 implements p22 {

    /* JADX INFO: renamed from: j */
    public final f22 f18743j;

    /* JADX INFO: renamed from: k */
    public final ey4 f18744k;

    /* JADX INFO: renamed from: l */
    public final AbstractC3023y0 f18745l;

    /* JADX INFO: renamed from: m */
    public final kx3 f18746m;

    /* JADX INFO: renamed from: n */
    public int f18747n;

    /* JADX INFO: renamed from: o */
    public zm5 f18748o;

    /* JADX INFO: renamed from: p */
    public final k22 f18749p;

    /* JADX INFO: renamed from: q */
    public final u22 f18750q;

    public x64(f22 f22Var, ey4 ey4Var, AbstractC3023y0 abstractC3023y0, ww3 ww3Var, zm5 zm5Var) {
        f22Var.getClass();
        ww3Var.getClass();
        this.f18743j = f22Var;
        this.f18744k = ey4Var;
        this.f18745l = abstractC3023y0;
        this.f18746m = f22Var.f4745b;
        this.f18747n = -1;
        this.f18748o = zm5Var;
        k22 k22Var = f22Var.f4744a;
        this.f18749p = k22Var;
        this.f18750q = k22Var.f8867e ? null : new u22(ww3Var);
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: A */
    public final boolean mo3010A() {
        boolean z;
        u22 u22Var = this.f18750q;
        if (!(u22Var != null ? u22Var.f16682b : false)) {
            AbstractC3023y0 abstractC3023y0 = this.f18745l;
            int iMo1859x = abstractC3023y0.mo1859x(abstractC3023y0.mo1860y());
            int length = abstractC3023y0.mo1857s().length() - iMo1859x;
            if (length >= 4 && iMo1859x != -1) {
                int i = 0;
                while (true) {
                    if (i >= 4) {
                        if (length <= 4 || t93.m9971f(abstractC3023y0.mo1857s().charAt(iMo1859x + 4)) != 0) {
                            abstractC3023y0.f19302a = iMo1859x + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i) == abstractC3023y0.mo1857s().charAt(iMo1859x + i)) {
                        i++;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: C */
    public final byte mo3012C() {
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        long jM11437i = abstractC3023y0.m11437i();
        byte b = (byte) jM11437i;
        if (jM11437i == b) {
            return b;
        }
        AbstractC3023y0.m11430q(abstractC3023y0, "Failed to parse byte for input '" + jM11437i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.nh0, p000.p50
    /* JADX INFO: renamed from: a */
    public final kx3 mo7732a() {
        return this.f18746m;
    }

    @Override // p000.dc0, p000.p50
    /* JADX INFO: renamed from: b */
    public final void mo3015b(ww3 ww3Var) {
        ww3Var.getClass();
        int iMo352d = ww3Var.mo352d();
        f22 f22Var = this.f18743j;
        if (iMo352d == 0 && dc0.m2990f0(f22Var, ww3Var)) {
            while (mo6241v(ww3Var) != -1) {
            }
        }
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        if (abstractC3023y0.m11432A()) {
            k22 k22Var = f22Var.f4744a;
            u30.m10248F(abstractC3023y0, "");
            throw null;
        }
        abstractC3023y0.mo1856h(this.f18744k.f4680b);
        C1474gb c1474gb = abstractC3023y0.f19303b;
        int i = c1474gb.f5730b;
        int[] iArr = (int[]) c1474gb.f5732d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            c1474gb.f5730b = i - 1;
        }
        int i2 = c1474gb.f5730b;
        if (i2 != -1) {
            c1474gb.f5730b = i2 - 1;
        }
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: c */
    public final p50 mo3016c(ww3 ww3Var) {
        ww3Var.getClass();
        f22 f22Var = this.f18743j;
        ey4 ey4VarM3001q0 = dc0.m3001q0(f22Var, ww3Var);
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        C1474gb c1474gb = abstractC3023y0.f19303b;
        int i = c1474gb.f5730b + 1;
        c1474gb.f5730b = i;
        if (i == ((Object[]) c1474gb.f5731c).length) {
            c1474gb.m4104j();
        }
        ((Object[]) c1474gb.f5731c)[i] = ww3Var;
        abstractC3023y0.mo1856h(ey4VarM3001q0.f4679a);
        if (abstractC3023y0.m11445v() == 4) {
            AbstractC3023y0.m11430q(abstractC3023y0, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = ey4VarM3001q0.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new x64(this.f18743j, ey4VarM3001q0, abstractC3023y0, ww3Var, this.f18748o);
        }
        return (this.f18744k == ey4VarM3001q0 && f22Var.f4744a.f8867e) ? this : new x64(this.f18743j, ey4VarM3001q0, abstractC3023y0, ww3Var, this.f18748o);
    }

    @Override // p000.p22
    /* JADX INFO: renamed from: g */
    public final AbstractC2427b mo8725g() {
        return new C1338e(this.f18743j.f4744a, this.f18745l).m3261e();
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: j */
    public final int mo3022j() {
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        long jM11437i = abstractC3023y0.m11437i();
        int i = (int) jM11437i;
        if (jM11437i == i) {
            return i;
        }
        AbstractC3023y0.m11430q(abstractC3023y0, "Failed to parse int for input '" + jM11437i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: k */
    public final nh0 mo3023k(ww3 ww3Var) {
        ww3Var.getClass();
        return z64.m11895a(ww3Var) ? new q22(this.f18745l, this.f18743j) : this;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: m */
    public final long mo3025m() {
        return this.f18745l.m11437i();
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: o */
    public final short mo3027o() {
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        long jM11437i = abstractC3023y0.m11437i();
        short s = (short) jM11437i;
        if (jM11437i == s) {
            return s;
        }
        AbstractC3023y0.m11430q(abstractC3023y0, "Failed to parse short for input '" + jM11437i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: p */
    public final float mo3028p() {
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        String strM11440l = abstractC3023y0.m11440l();
        try {
            float f = Float.parseFloat(strM11440l);
            if (this.f18743j.f4744a.f8870h || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            u30.m10259T(abstractC3023y0, Float.valueOf(f));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC3023y0.m11430q(abstractC3023y0, ba0.m1371j('\'', "Failed to parse type 'float' for input '", strM11440l), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: r */
    public final double mo3030r() {
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        String strM11440l = abstractC3023y0.m11440l();
        try {
            double d = Double.parseDouble(strM11440l);
            if (this.f18743j.f4744a.f8870h || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            u30.m10259T(abstractC3023y0, Double.valueOf(d));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC3023y0.m11430q(abstractC3023y0, ba0.m1371j('\'', "Failed to parse type 'double' for input '", strM11440l), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0124  */
    /* JADX WARN: Code duplicated, block: B:41:0x0125  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0125, please report this as an issue */
    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: s */
    public final Object mo3031s(r42 r42Var) {
        String message;
        f22 f22Var = this.f18743j;
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        C1474gb c1474gb = abstractC3023y0.f19303b;
        r42Var.getClass();
        try {
            if (!(r42Var instanceof AbstractC3070z1)) {
                return r42Var.deserialize(this);
            }
            k22 k22Var = f22Var.f4744a;
            String strM11775d = AbstractC3062yw.m11775d(f22Var, ((AbstractC3070z1) r42Var).getDescriptor());
            String strMo1858u = abstractC3023y0.mo1858u(strM11775d, this.f18749p.f8865c);
            String strMo1807a = null;
            if (strMo1858u != null) {
                try {
                    r42 r42VarM2977S = dc0.m2977S((AbstractC3070z1) r42Var, this, strMo1858u);
                    zm5 zm5Var = new zm5(5);
                    zm5Var.f20644b = strM11775d;
                    this.f18748o = zm5Var;
                    return r42VarM2977S.deserialize(this);
                } catch (fx3 e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strM7996q1 = o74.m7996q1(o74.m7970C1(message2, '\n'), ".");
                    String message3 = e.getMessage();
                    message3.getClass();
                    String strSubstring = "";
                    int iM7983d1 = o74.m7983d1(message3, '\n', 0, 6);
                    if (iM7983d1 != -1) {
                        strSubstring = message3.substring(iM7983d1 + 1, message3.length());
                    }
                    AbstractC3023y0.m11430q(abstractC3023y0, strM7996q1, 0, strSubstring, 2);
                    throw null;
                }
            }
            k22 k22Var2 = f22Var.f4744a;
            String strM11775d2 = AbstractC3062yw.m11775d(f22Var, ((AbstractC3070z1) r42Var).getDescriptor());
            AbstractC2427b abstractC2427bMo8725g = mo8725g();
            String strMo356h = ((AbstractC3070z1) r42Var).getDescriptor().mo356h();
            if (!(abstractC2427bMo8725g instanceof C2428c)) {
                throw u30.m10276f("Expected " + fm3.m3701a(C2428c.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo8725g.getClass()).m3239f() + " as the serialized body of " + strMo356h + " at element: " + c1474gb.m4101f(), abstractC2427bMo8725g.toString(), -1);
            }
            C2428c c2428c = (C2428c) abstractC2427bMo8725g;
            AbstractC2427b abstractC2427b = (AbstractC2427b) c2428c.get(strM11775d2);
            if (abstractC2427b != null) {
                AbstractC2429d abstractC2429dM9727c = s22.m9727c(abstractC2427b);
                if (!(abstractC2429dM9727c instanceof JsonNull)) {
                    strMo1807a = abstractC2429dM9727c.mo1807a();
                }
            }
            try {
                return vx5.m10772m(f22Var, strM11775d2, c2428c, dc0.m2977S((AbstractC3070z1) r42Var, this, strMo1807a));
            } catch (fx3 e2) {
                String message4 = e2.getMessage();
                message4.getClass();
                throw u30.m10276f(message4, c2428c.toString(), -1);
            }
            message = e.getMessage();
            message.getClass();
            if (o74.m7975V0(message, "at path", false)) {
                throw e;
            }
            throw new dm2(e.f3810a, e.getMessage() + " at path: " + c1474gb.m4101f(), e);
        } catch (dm2 e3) {
            message = e3.getMessage();
            message.getClass();
            if (o74.m7975V0(message, "at path", false)) {
                throw e3;
            }
            throw new dm2(e3.f3810a, e3.getMessage() + " at path: " + c1474gb.m4101f(), e3);
        }
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: t */
    public final boolean mo3032t() {
        boolean z;
        boolean z2;
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        int iMo1860y = abstractC3023y0.mo1860y();
        if (iMo1860y == abstractC3023y0.mo1857s().length()) {
            AbstractC3023y0.m11430q(abstractC3023y0, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC3023y0.mo1857s().charAt(iMo1860y) == '\"') {
            iMo1860y++;
            z = true;
        } else {
            z = false;
        }
        int iMo1859x = abstractC3023y0.mo1859x(iMo1860y);
        if (iMo1859x >= abstractC3023y0.mo1857s().length() || iMo1859x == -1) {
            AbstractC3023y0.m11430q(abstractC3023y0, "EOF", 0, null, 6);
            throw null;
        }
        int i = iMo1859x + 1;
        int iCharAt = abstractC3023y0.mo1857s().charAt(iMo1859x) | ' ';
        if (iCharAt == 102) {
            abstractC3023y0.m11435d(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                AbstractC3023y0.m11430q(abstractC3023y0, "Expected valid boolean literal prefix, but had '" + abstractC3023y0.m11440l() + '\'', 0, null, 6);
                throw null;
            }
            abstractC3023y0.m11435d(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (abstractC3023y0.f19302a == abstractC3023y0.mo1857s().length()) {
            AbstractC3023y0.m11430q(abstractC3023y0, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC3023y0.mo1857s().charAt(abstractC3023y0.f19302a) == '\"') {
            abstractC3023y0.f19302a++;
            return z2;
        }
        AbstractC3023y0.m11430q(abstractC3023y0, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: u */
    public final char mo3033u() {
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        String strM11440l = abstractC3023y0.m11440l();
        if (strM11440l.length() == 1) {
            return strM11440l.charAt(0);
        }
        AbstractC3023y0.m11430q(abstractC3023y0, ba0.m1371j('\'', "Expected single char, but got '", strM11440l), 0, null, 6);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.p50
    /* JADX INFO: renamed from: v */
    public final int mo6241v(ww3 ww3Var) {
        int iM2980V;
        char c;
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        C1474gb c1474gb = abstractC3023y0.f19303b;
        ww3Var.getClass();
        ey4 ey4Var = this.f18744k;
        int iOrdinal = ey4Var.ordinal();
        char c2 = ':';
        int i = 0;
        zM11432A = false;
        boolean zM11432A = false;
        f22 f22Var = this.f18743j;
        byte b = 1;
        int i2 = -1;
        if (iOrdinal == 0) {
            boolean zM11432A2 = abstractC3023y0.m11432A();
            while (true) {
                boolean zMo1853c = abstractC3023y0.mo1853c();
                byte b2 = b;
                u22 u22Var = this.f18750q;
                if (zMo1853c) {
                    boolean z = this.f18749p.f8865c;
                    String strM11441m = z ? abstractC3023y0.m11441m() : abstractC3023y0.mo1854e();
                    abstractC3023y0.mo1856h(c2);
                    iM2980V = dc0.m2980V(ww3Var, f22Var, strM11441m);
                    if (iM2980V == -3) {
                        if (!dc0.m2990f0(f22Var, ww3Var)) {
                            zm5 zm5Var = this.f18748o;
                            if (zm5Var == null || !nz1.m7903b(zm5Var.f20644b, strM11441m)) {
                                int i3 = c1474gb.f5730b;
                                int[] iArr = (int[]) c1474gb.f5732d;
                                if (iArr[i3] == -2) {
                                    iArr[i3] = -1;
                                    c1474gb.f5730b = i3 - 1;
                                }
                                int i4 = c1474gb.f5730b;
                                if (i4 != -1) {
                                    c1474gb.f5730b = i4 - 1;
                                }
                                int iM7987h1 = o74.m7987h1(6, abstractC3023y0.mo4961z(0, abstractC3023y0.f19302a), strM11441m);
                                throw new r22("Encountered an unknown key '" + strM11441m + "' at offset " + iM7987h1 + " at path: " + c1474gb.m4101f() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) u30.m10253K(abstractC3023y0.mo1857s(), iM7987h1)));
                            }
                            zm5Var.f20644b = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bM11445v = abstractC3023y0.m11445v();
                        if (bM11445v == 8 || bM11445v == 6) {
                            while (true) {
                                byte bM11445v2 = abstractC3023y0.m11445v();
                                if (bM11445v2 == b2) {
                                    if (z) {
                                        abstractC3023y0.m11440l();
                                    } else {
                                        abstractC3023y0.mo1854e();
                                    }
                                    b2 = 1;
                                } else {
                                    c = 6;
                                    if (bM11445v2 == 8 || bM11445v2 == 6) {
                                        b2 = 1;
                                        arrayList.add(Byte.valueOf(bM11445v2));
                                    } else if (bM11445v2 != 9) {
                                        if (bM11445v2 != 7) {
                                            b2 = 1;
                                            if (bM11445v2 == 10) {
                                                AbstractC3023y0.m11430q(abstractC3023y0, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                                throw null;
                                            }
                                        } else {
                                            if (((Number) h10.m4368J0(arrayList)).byteValue() != 6) {
                                                throw u30.m10276f("found } instead of ] at path: " + c1474gb, abstractC3023y0.mo1857s(), abstractC3023y0.f19302a);
                                            }
                                            if (arrayList.isEmpty()) {
                                                throw new NoSuchElementException("List is empty.");
                                            }
                                            b2 = 1;
                                            arrayList.remove(arrayList.size() - 1);
                                        }
                                        c = 6;
                                    } else {
                                        if (((Number) h10.m4368J0(arrayList)).byteValue() != 8) {
                                            throw u30.m10276f("found ] instead of } at path: " + c1474gb, abstractC3023y0.mo1857s(), abstractC3023y0.f19302a);
                                        }
                                        if (arrayList.isEmpty()) {
                                            throw new NoSuchElementException("List is empty.");
                                        }
                                        arrayList.remove(arrayList.size() - 1);
                                        c = 6;
                                        b2 = 1;
                                    }
                                    abstractC3023y0.mo1855f();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            abstractC3023y0.m11440l();
                            c = 6;
                        }
                        zM11432A2 = abstractC3023y0.m11432A();
                        b = b2;
                        c2 = ':';
                    } else if (u22Var != null) {
                        iq0 iq0Var = u22Var.f16681a;
                        if (iM2980V < 64) {
                            iq0Var.f7469c |= 1 << iM2980V;
                        } else {
                            int i5 = (iM2980V >>> 6) - 1;
                            long[] jArr = iq0Var.f7470d;
                            jArr[i5] = jArr[i5] | (1 << (iM2980V & 63));
                        }
                    }
                } else if (!zM11432A2) {
                    if (u22Var == null) {
                        break;
                    }
                    iq0 iq0Var2 = u22Var.f16681a;
                    t22 t22Var = iq0Var2.f7468b;
                    ww3 ww3Var2 = iq0Var2.f7467a;
                    int iMo352d = ww3Var2.mo352d();
                    while (true) {
                        long j = iq0Var2.f7469c;
                        long j2 = -1;
                        if (j == -1) {
                            if (iMo352d <= 64) {
                                break;
                            }
                            long[] jArr2 = iq0Var2.f7470d;
                            int length = jArr2.length;
                            loop3: while (i < length) {
                                int i6 = i + 1;
                                int i7 = i6 * 64;
                                long j3 = jArr2[i];
                                while (true) {
                                    if (j3 != j2) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j3);
                                        j3 |= 1 << iNumberOfTrailingZeros;
                                        iM2980V = iNumberOfTrailingZeros + i7;
                                        if (((Boolean) t22Var.invoke(ww3Var2, Integer.valueOf(iM2980V))).booleanValue()) {
                                            jArr2[i] = j3;
                                        } else {
                                            j2 = -1;
                                        }
                                    } else {
                                        jArr2[i] = j3;
                                        i = i6;
                                        j2 = -1;
                                    }
                                }
                            }
                            break;
                        }
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                        iq0Var2.f7469c |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) t22Var.invoke(ww3Var2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            i2 = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                } else {
                    k22 k22Var = f22Var.f4744a;
                    u30.m10248F(abstractC3023y0, "object");
                    throw null;
                }
                i2 = iM2980V;
                break;
            }
        } else if (iOrdinal != 2) {
            boolean zM11432A3 = abstractC3023y0.m11432A();
            if (abstractC3023y0.mo1853c()) {
                int i8 = this.f18747n;
                if (i8 != -1 && !zM11432A3) {
                    AbstractC3023y0.m11430q(abstractC3023y0, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i2 = i8 + 1;
                this.f18747n = i2;
            } else if (zM11432A3) {
                k22 k22Var2 = f22Var.f4744a;
                u30.m10248F(abstractC3023y0, "array");
                throw null;
            }
        } else {
            int i9 = this.f18747n;
            Object[] objArr = i9 % 2 != 0;
            if (objArr != true) {
                abstractC3023y0.mo1856h(':');
            } else if (i9 != -1) {
                zM11432A = abstractC3023y0.m11432A();
            }
            if (abstractC3023y0.mo1853c()) {
                if (objArr != false) {
                    int i10 = this.f18747n;
                    int i11 = abstractC3023y0.f19302a;
                    if (i10 == -1) {
                        if (zM11432A) {
                            AbstractC3023y0.m11430q(abstractC3023y0, "Unexpected leading comma", i11, null, 4);
                            throw null;
                        }
                    } else if (!zM11432A) {
                        AbstractC3023y0.m11430q(abstractC3023y0, "Expected comma after the key-value pair", i11, null, 4);
                        throw null;
                    }
                }
                i2 = this.f18747n + 1;
                this.f18747n = i2;
            } else if (zM11432A) {
                k22 k22Var3 = f22Var.f4744a;
                u30.m10248F(abstractC3023y0, "object");
                throw null;
            }
        }
        if (ey4Var != ey4.MAP) {
            ((int[]) c1474gb.f5732d)[c1474gb.f5730b] = i2;
        }
        return i2;
    }

    @Override // p000.dc0, p000.p50
    /* JADX INFO: renamed from: x */
    public final Object mo3035x(ww3 ww3Var, int i, r42 r42Var, Object obj) {
        C1474gb c1474gb = this.f18745l.f19303b;
        ww3Var.getClass();
        r42Var.getClass();
        boolean z = this.f18744k == ey4.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) c1474gb.f5732d;
            int i2 = c1474gb.f5730b;
            if (iArr[i2] == -2) {
                ((Object[]) c1474gb.f5731c)[i2] = jg1.f8425d;
            }
        }
        Object objMo3031s = mo3031s(r42Var);
        if (z) {
            int[] iArr2 = (int[]) c1474gb.f5732d;
            int i3 = c1474gb.f5730b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                c1474gb.f5730b = i4;
                if (i4 == ((Object[]) c1474gb.f5731c).length) {
                    c1474gb.m4104j();
                }
            }
            Object[] objArr = (Object[]) c1474gb.f5731c;
            int i5 = c1474gb.f5730b;
            objArr[i5] = objMo3031s;
            ((int[]) c1474gb.f5732d)[i5] = -2;
        }
        return objMo3031s;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: y */
    public final String mo3036y() {
        boolean z = this.f18749p.f8865c;
        AbstractC3023y0 abstractC3023y0 = this.f18745l;
        return z ? abstractC3023y0.m11441m() : abstractC3023y0.m11438j();
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: z */
    public final int mo3037z(ww3 ww3Var) {
        ww3Var.getClass();
        return dc0.m2981W(ww3Var, this.f18743j, mo3036y(), " at path ".concat(this.f18745l.f19303b.m4101f()));
    }
}
