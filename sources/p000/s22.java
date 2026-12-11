package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.C2426a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s22 {

    /* JADX INFO: renamed from: a */
    public static final vw1 f15139a = yk3.m11640a(BuiltinSerializersKt.serializer(a74.f140a), "kotlinx.serialization.json.JsonUnquotedLiteral");

    /* JADX INFO: renamed from: a */
    public static final void m9725a(AbstractC2427b abstractC2427b, String str) {
        throw new IllegalArgumentException("Element " + fm3.m3701a(abstractC2427b.getClass()) + " is not a " + str);
    }

    /* JADX INFO: renamed from: b */
    public static final C2426a m9726b(AbstractC2427b abstractC2427b) {
        abstractC2427b.getClass();
        C2426a c2426a = abstractC2427b instanceof C2426a ? (C2426a) abstractC2427b : null;
        if (c2426a != null) {
            return c2426a;
        }
        m9725a(abstractC2427b, "JsonArray");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC2429d m9727c(AbstractC2427b abstractC2427b) {
        abstractC2427b.getClass();
        AbstractC2429d abstractC2429d = abstractC2427b instanceof AbstractC2429d ? (AbstractC2429d) abstractC2427b : null;
        if (abstractC2429d != null) {
            return abstractC2429d;
        }
        m9725a(abstractC2427b, "JsonPrimitive");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static final long m9728d(AbstractC2429d abstractC2429d) {
        c74 c74Var = new c74(abstractC2429d.mo1807a());
        long jM11437i = c74Var.m11437i();
        if (c74Var.mo1855f() == 10) {
            return jM11437i;
        }
        int i = c74Var.f19302a;
        int i2 = i - 1;
        String str = c74Var.f2085e;
        AbstractC3023y0.m11430q(c74Var, n32.m7633i("Expected input to contain a single valid number, but got '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
