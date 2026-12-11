package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.AbstractC2427b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d32 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final d32 f3418a = new d32();

    /* JADX INFO: renamed from: b */
    public static final tf3 f3419b = t93.m9966a("kotlinx.serialization.json.JsonLiteral");

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        AbstractC2427b abstractC2427bMo8725g = pd6.m8864f(nh0Var).mo8725g();
        if (abstractC2427bMo8725g instanceof c32) {
            return (c32) abstractC2427bMo8725g;
        }
        throw u30.m10276f("Unexpected JSON element, expected JsonLiteral, had " + fm3.m3701a(abstractC2427bMo8725g.getClass()), abstractC2427bMo8725g.toString(), -1);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f3419b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        Boolean bool;
        c32 c32Var = (c32) obj;
        c32Var.getClass();
        String str = c32Var.f1993b;
        pd6.m8862e(tr0Var);
        if (c32Var.f1992a) {
            tr0Var.mo10120r(str);
            return;
        }
        Long lM10607U0 = v74.m10607U0(str);
        if (lM10607U0 != null) {
            tr0Var.mo10112j(lM10607U0.longValue());
            return;
        }
        mn4 mn4VarM11794y = AbstractC3062yw.m11794y(str);
        if (mn4VarM11794y != null) {
            tr0Var.mo10110g(BuiltinSerializersKt.serializer(mn4.Companion).getDescriptor()).mo10112j(mn4VarM11794y.f10711a);
            return;
        }
        Double dM10333G0 = u74.m10333G0(str);
        if (dM10333G0 != null) {
            tr0Var.mo10108e(dM10333G0.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = str.equals("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            tr0Var.mo10116n(bool.booleanValue());
        } else {
            tr0Var.mo10120r(str);
        }
    }
}
