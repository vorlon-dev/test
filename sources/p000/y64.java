package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y64 implements tr0, q50 {

    /* JADX INFO: renamed from: a */
    public final l50 f19443a;

    /* JADX INFO: renamed from: b */
    public final f22 f19444b;

    /* JADX INFO: renamed from: c */
    public final ey4 f19445c;

    /* JADX INFO: renamed from: d */
    public final y64[] f19446d;

    /* JADX INFO: renamed from: e */
    public final kx3 f19447e;

    /* JADX INFO: renamed from: f */
    public final k22 f19448f;

    /* JADX INFO: renamed from: g */
    public boolean f19449g;

    /* JADX INFO: renamed from: h */
    public String f19450h;

    /* JADX INFO: renamed from: i */
    public String f19451i;

    public y64(l50 l50Var, f22 f22Var, ey4 ey4Var, y64[] y64VarArr) {
        l50Var.getClass();
        f22Var.getClass();
        this.f19443a = l50Var;
        this.f19444b = f22Var;
        this.f19445c = ey4Var;
        this.f19446d = y64VarArr;
        this.f19447e = f22Var.f4745b;
        this.f19448f = f22Var.f4744a;
        int iOrdinal = ey4Var.ordinal();
        if (y64VarArr != null) {
            y64 y64Var = y64VarArr[iOrdinal];
            if (y64Var == null && y64Var == this) {
                return;
            }
            y64VarArr[iOrdinal] = this;
        }
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: a */
    public final kx3 mo10106a() {
        return this.f19447e;
    }

    @Override // p000.q50
    /* JADX INFO: renamed from: b */
    public final void mo9036b(ww3 ww3Var) {
        ww3Var.getClass();
        l50 l50Var = this.f19443a;
        l50Var.getClass();
        l50Var.f9678b = false;
        l50Var.m7095e(this.f19445c.f4680b);
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: c */
    public final q50 mo10107c(ww3 ww3Var) {
        y64 y64Var;
        ww3Var.getClass();
        f22 f22Var = this.f19444b;
        ey4 ey4VarM3001q0 = dc0.m3001q0(f22Var, ww3Var);
        char c = ey4VarM3001q0.f4679a;
        l50 l50Var = this.f19443a;
        l50Var.m7095e(c);
        l50Var.f9678b = true;
        String str = this.f19450h;
        if (str != null) {
            String strMo356h = this.f19451i;
            if (strMo356h == null) {
                strMo356h = ww3Var.mo356h();
            }
            l50Var.m7093a();
            l50Var.mo7099j(str);
            l50Var.m7095e(':');
            mo10120r(strMo356h);
            this.f19450h = null;
            this.f19451i = null;
        }
        if (this.f19445c == ey4VarM3001q0) {
            return this;
        }
        y64[] y64VarArr = this.f19446d;
        return (y64VarArr == null || (y64Var = y64VarArr[ey4VarM3001q0.ordinal()]) == null) ? new y64(l50Var, f22Var, ey4VarM3001q0, y64VarArr) : y64Var;
    }

    @Override // p000.q50
    /* JADX INFO: renamed from: d */
    public final boolean mo9037d(ww3 ww3Var) {
        ww3Var.getClass();
        return this.f19448f.f8863a;
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: e */
    public final void mo10108e(double d) {
        boolean z = this.f19449g;
        l50 l50Var = this.f19443a;
        if (z) {
            mo10120r(String.valueOf(d));
        } else {
            ((uy1) l50Var.f9679c).mo4286i(String.valueOf(d));
        }
        if (this.f19448f.f8870h || Math.abs(d) <= Double.MAX_VALUE) {
            return;
        }
        throw u30.m10270c(((uy1) l50Var.f9679c).toString(), Double.valueOf(d));
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: f */
    public final void mo10109f(byte b) {
        if (this.f19449g) {
            mo10120r(String.valueOf((int) b));
        } else {
            this.f19443a.mo7094b(b);
        }
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: g */
    public final tr0 mo10110g(ww3 ww3Var) {
        ww3Var.getClass();
        boolean zM11895a = z64.m11895a(ww3Var);
        ey4 ey4Var = this.f19445c;
        f22 f22Var = this.f19444b;
        l50 m50Var = this.f19443a;
        if (zM11895a) {
            if (!(m50Var instanceof n50)) {
                m50Var = new n50((uy1) m50Var.f9679c, this.f19449g);
            }
            return new y64(m50Var, f22Var, ey4Var, null);
        }
        if (ww3Var.isInline() && ww3Var.equals(s22.f15139a)) {
            if (!(m50Var instanceof m50)) {
                m50Var = new m50((uy1) m50Var.f9679c, this.f19449g);
            }
            return new y64(m50Var, f22Var, ey4Var, null);
        }
        if (this.f19450h != null) {
            this.f19451i = ww3Var.mo356h();
        }
        return this;
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: h */
    public final void mo10111h(ww3 ww3Var, int i) {
        ww3Var.getClass();
        mo10120r(ww3Var.mo353e(i));
    }

    @Override // p000.q50
    /* JADX INFO: renamed from: i */
    public final void mo9038i(ww3 ww3Var, int i, r42 r42Var, Object obj) {
        ww3Var.getClass();
        r42Var.getClass();
        if (obj != null || this.f19448f.f8867e) {
            ww3Var.getClass();
            r42Var.getClass();
            m11497u(ww3Var, i);
            if (r42Var.getDescriptor().mo350b()) {
                mo10114l(r42Var, obj);
            } else if (obj == null) {
                mo10113k();
            } else {
                mo10114l(r42Var, obj);
            }
        }
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: j */
    public final void mo10112j(long j) {
        if (this.f19449g) {
            mo10120r(String.valueOf(j));
        } else {
            this.f19443a.mo7097h(j);
        }
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: k */
    public final void mo10113k() {
        l50 l50Var = this.f19443a;
        l50Var.getClass();
        ((uy1) l50Var.f9679c).mo4286i("null");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    @Override // p000.tr0
    /* JADX INFO: renamed from: l */
    public final void mo10114l(r42 r42Var, Object obj) {
        String strM11775d;
        r42Var.getClass();
        f22 f22Var = this.f19444b;
        boolean z = r42Var instanceof AbstractC3070z1;
        EnumC0499bz enumC0499bz = f22Var.f4744a.f8872j;
        if (!z) {
            int iOrdinal = enumC0499bz.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    yk3 kind = r42Var.getDescriptor().getKind();
                    strM11775d = (nz1.m7903b(kind, d84.f3509o) || nz1.m7903b(kind, d84.f3512r)) ? AbstractC3062yw.m11775d(f22Var, r42Var.getDescriptor()) : null;
                } else if (iOrdinal != 2) {
                    C0522cg.m1945e();
                    return;
                }
            }
        } else if (enumC0499bz != EnumC0499bz.f1885a) {
        }
        if (z) {
            AbstractC3070z1 abstractC3070z1 = (AbstractC3070z1) r42Var;
            if (obj == null) {
                a34.m136i(abstractC3070z1.getDescriptor(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.", "Value for serializer ");
                return;
            }
            r42 r42VarM2978T = dc0.m2978T(abstractC3070z1, this, obj);
            if (strM11775d != null) {
                if (r42Var instanceof iu3) {
                    ww3 descriptor = r42VarM2978T.getDescriptor();
                    descriptor.getClass();
                    if (tx3.m10179d(descriptor).contains(strM11775d)) {
                        StringBuilder sbM10666s = vc4.m10666s("Sealed class '", r42VarM2978T.getDescriptor().mo356h(), "' cannot be serialized as base class '", ((iu3) r42Var).getDescriptor().mo356h(), "' because it has property name that conflicts with JSON class discriminator '");
                        sbM10666s.append(strM11775d);
                        sbM10666s.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                        throw new IllegalStateException(sbM10666s.toString().toString());
                    }
                }
                yk3 kind2 = r42VarM2978T.getDescriptor().getKind();
                kind2.getClass();
                if (kind2 instanceof bx3) {
                    C0522cg.m1953m("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                    return;
                } else if (kind2 instanceof sf3) {
                    C0522cg.m1953m("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                    return;
                } else if (kind2 instanceof ae3) {
                    C0522cg.m1953m("Actual serializer for polymorphic cannot be polymorphic itself");
                    return;
                }
            }
            r42Var = r42VarM2978T;
        }
        if (strM11775d != null) {
            String strMo356h = r42Var.getDescriptor().mo356h();
            this.f19450h = strM11775d;
            this.f19451i = strMo356h;
        }
        r42Var.serialize(this, obj);
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: m */
    public final void mo10115m(short s) {
        if (this.f19449g) {
            mo10120r(String.valueOf((int) s));
        } else {
            this.f19443a.mo7098i(s);
        }
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: n */
    public final void mo10116n(boolean z) {
        if (this.f19449g) {
            mo10120r(String.valueOf(z));
        } else {
            ((uy1) this.f19443a.f9679c).mo4286i(String.valueOf(z));
        }
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: o */
    public final void mo10117o(float f) {
        boolean z = this.f19449g;
        l50 l50Var = this.f19443a;
        if (z) {
            mo10120r(String.valueOf(f));
        } else {
            ((uy1) l50Var.f9679c).mo4286i(String.valueOf(f));
        }
        if (this.f19448f.f8870h || Math.abs(f) <= Float.MAX_VALUE) {
            return;
        }
        throw u30.m10270c(((uy1) l50Var.f9679c).toString(), Float.valueOf(f));
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: p */
    public final void mo10118p(char c) {
        mo10120r(String.valueOf(c));
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: q */
    public final void mo10119q(int i) {
        if (this.f19449g) {
            mo10120r(String.valueOf(i));
        } else {
            this.f19443a.mo7096f(i);
        }
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: r */
    public final void mo10120r(String str) {
        str.getClass();
        this.f19443a.mo7099j(str);
    }

    /* JADX INFO: renamed from: s */
    public final void m11495s(ww3 ww3Var, int i, boolean z) {
        ww3Var.getClass();
        m11497u(ww3Var, i);
        mo10116n(z);
    }

    /* JADX INFO: renamed from: t */
    public final void m11496t(ww3 ww3Var, int i, double d) {
        ww3Var.getClass();
        m11497u(ww3Var, i);
        mo10108e(d);
    }

    /* JADX INFO: renamed from: u */
    public final void m11497u(ww3 ww3Var, int i) {
        ww3Var.getClass();
        int iOrdinal = this.f19445c.ordinal();
        l50 l50Var = this.f19443a;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!l50Var.f9678b) {
                l50Var.m7095e(',');
            }
            l50Var.m7093a();
            return;
        }
        if (iOrdinal == 2) {
            if (l50Var.f9678b) {
                this.f19449g = true;
                l50Var.m7093a();
                return;
            }
            if (i % 2 == 0) {
                l50Var.m7095e(',');
                l50Var.m7093a();
            } else {
                l50Var.m7095e(':');
                l50Var.m7100k();
                z = false;
            }
            this.f19449g = z;
            return;
        }
        if (iOrdinal == 3) {
            if (i == 0) {
                this.f19449g = true;
            }
            if (i == 1) {
                l50Var.m7095e(',');
                l50Var.m7100k();
                this.f19449g = false;
                return;
            }
            return;
        }
        if (!l50Var.f9678b) {
            l50Var.m7095e(',');
        }
        l50Var.m7093a();
        f22 f22Var = this.f19444b;
        f22Var.getClass();
        dc0.m2995k0(f22Var, ww3Var);
        mo10120r(ww3Var.mo353e(i));
        l50Var.m7095e(':');
        l50Var.m7100k();
    }

    /* JADX INFO: renamed from: v */
    public final tr0 m11498v(qf3 qf3Var, int i) {
        qf3Var.getClass();
        m11497u(qf3Var, i);
        return mo10110g(qf3Var.mo355g(i));
    }

    /* JADX INFO: renamed from: w */
    public final void m11499w(int i, int i2, ww3 ww3Var) {
        ww3Var.getClass();
        m11497u(ww3Var, i);
        mo10119q(i2);
    }

    /* JADX INFO: renamed from: x */
    public final void m11500x(ww3 ww3Var, int i, long j) {
        ww3Var.getClass();
        m11497u(ww3Var, i);
        mo10112j(j);
    }

    /* JADX INFO: renamed from: y */
    public final void m11501y(ww3 ww3Var, int i, r42 r42Var, Object obj) {
        ww3Var.getClass();
        r42Var.getClass();
        m11497u(ww3Var, i);
        mo10114l(r42Var, obj);
    }

    /* JADX INFO: renamed from: z */
    public final void m11502z(ww3 ww3Var, int i, String str) {
        ww3Var.getClass();
        str.getClass();
        m11497u(ww3Var, i);
        mo10120r(str);
    }
}
