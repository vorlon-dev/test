package p000;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.C2426a;
import kotlinx.serialization.json.C2428c;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: renamed from: z0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3069z0 implements p22, nh0, p50 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f20182a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public boolean f20183b;

    /* JADX INFO: renamed from: c */
    public final f22 f20184c;

    /* JADX INFO: renamed from: d */
    public final String f20185d;

    /* JADX INFO: renamed from: e */
    public final k22 f20186e;

    public AbstractC3069z0(f22 f22Var, String str) {
        this.f20184c = f22Var;
        this.f20185d = str;
        this.f20186e = f22Var.f4744a;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: A */
    public boolean mo3010A() {
        return !(m11823F() instanceof JsonNull);
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: B */
    public final boolean mo3011B(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return m11824G(m11834R(ww3Var, i));
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: C */
    public final byte mo3012C() {
        return m11825H(m11835T());
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: D */
    public final double mo3013D(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return m11827J(m11834R(ww3Var, i));
    }

    /* JADX INFO: renamed from: E */
    public abstract AbstractC2427b mo6239E(String str);

    /* JADX INFO: renamed from: F */
    public final AbstractC2427b m11823F() {
        AbstractC2427b abstractC2427bMo6239E;
        String str = (String) h10.m4369K0(this.f20182a);
        return (str == null || (abstractC2427bMo6239E = mo6239E(str)) == null) ? mo6240S() : abstractC2427bMo6239E;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m11824G(Object obj) {
        Boolean bool;
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (!(abstractC2427bMo6239E instanceof AbstractC2429d)) {
            throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of boolean at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
        }
        AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
        try {
            vw1 vw1Var = s22.f15139a;
            String strMo1807a = abstractC2429d.mo1807a();
            String[] strArr = d74.f3498a;
            strMo1807a.getClass();
            if (strMo1807a.equalsIgnoreCase("true")) {
                bool = Boolean.TRUE;
            } else {
                bool = strMo1807a.equalsIgnoreCase("false") ? Boolean.FALSE : null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            m11838W(abstractC2429d, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m11838W(abstractC2429d, "boolean", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: H */
    public final byte m11825H(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (!(abstractC2427bMo6239E instanceof AbstractC2429d)) {
            throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of byte at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
        }
        AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
        try {
            long jM9728d = s22.m9728d(abstractC2429d);
            Byte bValueOf = (-128 > jM9728d || jM9728d > 127) ? null : Byte.valueOf((byte) jM9728d);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            m11838W(abstractC2429d, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m11838W(abstractC2429d, "byte", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: I */
    public final char m11826I(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (abstractC2427bMo6239E instanceof AbstractC2429d) {
            AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
            try {
                return o74.m7999t1(abstractC2429d.mo1807a());
            } catch (IllegalArgumentException unused) {
                m11838W(abstractC2429d, "char", str);
                throw null;
            }
        }
        throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of char at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
    }

    /* JADX INFO: renamed from: J */
    public final double m11827J(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (!(abstractC2427bMo6239E instanceof AbstractC2429d)) {
            throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of double at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
        }
        AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
        try {
            vw1 vw1Var = s22.f15139a;
            double d = Double.parseDouble(abstractC2429d.mo1807a());
            if (this.f20184c.f4744a.f8870h || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            throw u30.m10268b(Double.valueOf(d), str, m11823F().toString());
        } catch (IllegalArgumentException unused) {
            m11838W(abstractC2429d, "double", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: K */
    public final float m11828K(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (!(abstractC2427bMo6239E instanceof AbstractC2429d)) {
            throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of float at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
        }
        AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
        try {
            vw1 vw1Var = s22.f15139a;
            float f = Float.parseFloat(abstractC2429d.mo1807a());
            if (this.f20184c.f4744a.f8870h || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            throw u30.m10268b(Float.valueOf(f), str, m11823F().toString());
        } catch (IllegalArgumentException unused) {
            m11838W(abstractC2429d, "float", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: L */
    public final nh0 m11829L(Object obj, ww3 ww3Var) {
        String str = (String) obj;
        str.getClass();
        ww3Var.getClass();
        if (!z64.m11895a(ww3Var)) {
            this.f20182a.add(str);
            return this;
        }
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        String strMo356h = ww3Var.mo356h();
        if (abstractC2427bMo6239E instanceof AbstractC2429d) {
            String strMo1807a = ((AbstractC2429d) abstractC2427bMo6239E).mo1807a();
            f22 f22Var = this.f20184c;
            f22Var.getClass();
            strMo1807a.getClass();
            return new q22(new c74(strMo1807a), f22Var);
        }
        throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of " + strMo356h + " at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
    }

    /* JADX INFO: renamed from: M */
    public final int m11830M(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (!(abstractC2427bMo6239E instanceof AbstractC2429d)) {
            throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of int at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
        }
        AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
        try {
            long jM9728d = s22.m9728d(abstractC2429d);
            Integer numValueOf = (-2147483648L > jM9728d || jM9728d > 2147483647L) ? null : Integer.valueOf((int) jM9728d);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            m11838W(abstractC2429d, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m11838W(abstractC2429d, "int", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: N */
    public final long m11831N(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (abstractC2427bMo6239E instanceof AbstractC2429d) {
            AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
            try {
                return s22.m9728d(abstractC2429d);
            } catch (IllegalArgumentException unused) {
                m11838W(abstractC2429d, "long", str);
                throw null;
            }
        }
        throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of long at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
    }

    /* JADX INFO: renamed from: O */
    public final short m11832O(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (!(abstractC2427bMo6239E instanceof AbstractC2429d)) {
            throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of short at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
        }
        AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
        try {
            long jM9728d = s22.m9728d(abstractC2429d);
            Short shValueOf = (-32768 > jM9728d || jM9728d > 32767) ? null : Short.valueOf((short) jM9728d);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            m11838W(abstractC2429d, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m11838W(abstractC2429d, "short", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: P */
    public final String m11833P(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        if (!(abstractC2427bMo6239E instanceof AbstractC2429d)) {
            throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of string at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
        }
        AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427bMo6239E;
        if (!(abstractC2429d instanceof c32)) {
            StringBuilder sbM7642r = n32.m7642r("Expected string value for a non-null key '", str, "', got null literal instead at element: ");
            sbM7642r.append(m11837V(str));
            throw u30.m10276f(sbM7642r.toString(), m11823F().toString(), -1);
        }
        c32 c32Var = (c32) abstractC2429d;
        if (c32Var.f1992a || this.f20184c.f4744a.f8865c) {
            return c32Var.f1993b;
        }
        StringBuilder sbM7642r2 = n32.m7642r("String literal for key '", str, "' should be quoted at element: ");
        sbM7642r2.append(m11837V(str));
        sbM7642r2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw u30.m10276f(sbM7642r2.toString(), m11823F().toString(), -1);
    }

    /* JADX INFO: renamed from: Q */
    public String mo7949Q(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return ww3Var.mo353e(i);
    }

    /* JADX INFO: renamed from: R */
    public final String m11834R(ww3 ww3Var, int i) {
        ww3Var.getClass();
        String strMo7949Q = mo7949Q(ww3Var, i);
        strMo7949Q.getClass();
        return strMo7949Q;
    }

    /* JADX INFO: renamed from: S */
    public abstract AbstractC2427b mo6240S();

    /* JADX INFO: renamed from: T */
    public final Object m11835T() {
        ArrayList arrayList = this.f20182a;
        Object objRemove = arrayList.remove(i10.m4762o0(arrayList));
        this.f20183b = true;
        return objRemove;
    }

    /* JADX INFO: renamed from: U */
    public final String m11836U() {
        ArrayList arrayList = this.f20182a;
        return arrayList.isEmpty() ? "$" : h10.m4367I0(arrayList, ".", "$.", null, null, 60);
    }

    /* JADX INFO: renamed from: V */
    public final String m11837V(String str) {
        str.getClass();
        return m11836U() + '.' + str;
    }

    /* JADX INFO: renamed from: W */
    public final void m11838W(AbstractC2429d abstractC2429d, String str, String str2) {
        throw u30.m10276f("Failed to parse literal '" + abstractC2429d + "' as " + (v74.m10604R0(str, CmcdData.OBJECT_TYPE_INIT_SEGMENT, false) ? "an " : "a ").concat(str) + " value at element: " + m11837V(str2), m11823F().toString(), -1);
    }

    @Override // p000.nh0, p000.p50
    /* JADX INFO: renamed from: a */
    public final kx3 mo7732a() {
        return this.f20184c.f4745b;
    }

    /* JADX INFO: renamed from: b */
    public void mo3015b(ww3 ww3Var) {
        ww3Var.getClass();
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: c */
    public p50 mo3016c(ww3 ww3Var) {
        ww3Var.getClass();
        AbstractC2427b abstractC2427bM11823F = m11823F();
        yk3 kind = ww3Var.getKind();
        boolean zM7903b = nz1.m7903b(kind, d84.f3510p);
        f22 f22Var = this.f20184c;
        if (zM7903b || (kind instanceof ae3)) {
            String strMo356h = ww3Var.mo356h();
            if (abstractC2427bM11823F instanceof C2426a) {
                return new p32(f22Var, (C2426a) abstractC2427bM11823F);
            }
            throw u30.m10276f("Expected " + fm3.m3701a(C2426a.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bM11823F.getClass()).m3239f() + " as the serialized body of " + strMo356h + " at element: " + m11836U(), abstractC2427bM11823F.toString(), -1);
        }
        if (!nz1.m7903b(kind, d84.f3511q)) {
            String strMo356h2 = ww3Var.mo356h();
            if (abstractC2427bM11823F instanceof C2428c) {
                return new o32(f22Var, (C2428c) abstractC2427bM11823F, this.f20185d, 8);
            }
            throw u30.m10276f("Expected " + fm3.m3701a(C2428c.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bM11823F.getClass()).m3239f() + " as the serialized body of " + strMo356h2 + " at element: " + m11836U(), abstractC2427bM11823F.toString(), -1);
        }
        ww3 ww3VarM2968I = dc0.m2968I(ww3Var.mo355g(0), f22Var.f4745b);
        yk3 kind2 = ww3VarM2968I.getKind();
        if ((kind2 instanceof sf3) || nz1.m7903b(kind2, bx3.f1837o)) {
            String strMo356h3 = ww3Var.mo356h();
            if (abstractC2427bM11823F instanceof C2428c) {
                return new q32(f22Var, (C2428c) abstractC2427bM11823F);
            }
            throw u30.m10276f("Expected " + fm3.m3701a(C2428c.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bM11823F.getClass()).m3239f() + " as the serialized body of " + strMo356h3 + " at element: " + m11836U(), abstractC2427bM11823F.toString(), -1);
        }
        if (!f22Var.f4744a.f8866d) {
            throw u30.m10272d(ww3VarM2968I);
        }
        String strMo356h4 = ww3Var.mo356h();
        if (abstractC2427bM11823F instanceof C2426a) {
            return new p32(f22Var, (C2426a) abstractC2427bM11823F);
        }
        throw u30.m10276f("Expected " + fm3.m3701a(C2426a.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bM11823F.getClass()).m3239f() + " as the serialized body of " + strMo356h4 + " at element: " + m11836U(), abstractC2427bM11823F.toString(), -1);
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: d */
    public final nh0 mo3017d(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return m11829L(m11834R(qf3Var, i), qf3Var.mo355g(i));
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: e */
    public final char mo3018e(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return m11826I(m11834R(qf3Var, i));
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: f */
    public final float mo3019f(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return m11828K(m11834R(qf3Var, i));
    }

    @Override // p000.p22
    /* JADX INFO: renamed from: g */
    public final AbstractC2427b mo8725g() {
        return m11823F();
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: h */
    public final byte mo3020h(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return m11825H(m11834R(qf3Var, i));
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: i */
    public final String mo3021i(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return m11833P(m11834R(ww3Var, i));
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: j */
    public final int mo3022j() {
        return m11830M(m11835T());
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: k */
    public final nh0 mo3023k(ww3 ww3Var) {
        ww3Var.getClass();
        if (h10.m4369K0(this.f20182a) != null) {
            return m11829L(m11835T(), ww3Var);
        }
        return new j32(this.f20184c, mo6240S(), this.f20185d).mo3023k(ww3Var);
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: l */
    public final int mo3024l(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return m11830M(m11834R(ww3Var, i));
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: m */
    public final long mo3025m() {
        return m11831N(m11835T());
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: n */
    public final Object mo3026n(ww3 ww3Var, int i, r42 r42Var, Object obj) {
        ww3Var.getClass();
        r42Var.getClass();
        this.f20182a.add(m11834R(ww3Var, i));
        Object objMo3031s = (r42Var.getDescriptor().mo350b() || mo3010A()) ? mo3031s(r42Var) : null;
        if (!this.f20183b) {
            m11835T();
        }
        this.f20183b = false;
        return objMo3031s;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: o */
    public final short mo3027o() {
        return m11832O(m11835T());
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: p */
    public final float mo3028p() {
        return m11828K(m11835T());
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: q */
    public final long mo3029q(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return m11831N(m11834R(ww3Var, i));
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: r */
    public final double mo3030r() {
        return m11827J(m11835T());
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: s */
    public final Object mo3031s(r42 r42Var) {
        r42Var.getClass();
        if (!(r42Var instanceof AbstractC3070z1)) {
            return r42Var.deserialize(this);
        }
        f22 f22Var = this.f20184c;
        k22 k22Var = f22Var.f4744a;
        AbstractC3070z1 abstractC3070z1 = (AbstractC3070z1) r42Var;
        String strM11775d = AbstractC3062yw.m11775d(f22Var, abstractC3070z1.getDescriptor());
        AbstractC2427b abstractC2427bM11823F = m11823F();
        String strMo356h = abstractC3070z1.getDescriptor().mo356h();
        if (!(abstractC2427bM11823F instanceof C2428c)) {
            throw u30.m10276f("Expected " + fm3.m3701a(C2428c.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bM11823F.getClass()).m3239f() + " as the serialized body of " + strMo356h + " at element: " + m11836U(), abstractC2427bM11823F.toString(), -1);
        }
        C2428c c2428c = (C2428c) abstractC2427bM11823F;
        AbstractC2427b abstractC2427b = (AbstractC2427b) c2428c.get(strM11775d);
        String strMo1807a = null;
        if (abstractC2427b != null) {
            AbstractC2429d abstractC2429dM9727c = s22.m9727c(abstractC2427b);
            if (!(abstractC2429dM9727c instanceof JsonNull)) {
                strMo1807a = abstractC2429dM9727c.mo1807a();
            }
        }
        try {
            return vx5.m10772m(f22Var, strM11775d, c2428c, dc0.m2977S((AbstractC3070z1) r42Var, this, strMo1807a));
        } catch (fx3 e) {
            String message = e.getMessage();
            message.getClass();
            throw u30.m10276f(message, c2428c.toString(), -1);
        }
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: t */
    public final boolean mo3032t() {
        return m11824G(m11835T());
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: u */
    public final char mo3033u() {
        return m11826I(m11835T());
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: w */
    public final short mo3034w(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return m11832O(m11834R(qf3Var, i));
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: x */
    public final Object mo3035x(ww3 ww3Var, int i, r42 r42Var, Object obj) {
        ww3Var.getClass();
        r42Var.getClass();
        this.f20182a.add(m11834R(ww3Var, i));
        r42Var.getClass();
        Object objMo3031s = mo3031s(r42Var);
        if (!this.f20183b) {
            m11835T();
        }
        this.f20183b = false;
        return objMo3031s;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: y */
    public final String mo3036y() {
        return m11833P(m11835T());
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: z */
    public final int mo3037z(ww3 ww3Var) {
        ww3Var.getClass();
        String str = (String) m11835T();
        str.getClass();
        AbstractC2427b abstractC2427bMo6239E = mo6239E(str);
        String strMo356h = ww3Var.mo356h();
        if (abstractC2427bMo6239E instanceof AbstractC2429d) {
            return dc0.m2981W(ww3Var, this.f20184c, ((AbstractC2429d) abstractC2427bMo6239E).mo1807a(), "");
        }
        throw u30.m10276f("Expected " + fm3.m3701a(AbstractC2429d.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bMo6239E.getClass()).m3239f() + " as the serialized body of " + strMo356h + " at element: " + m11837V(str), abstractC2427bMo6239E.toString(), -1);
    }
}
