package p000;

import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k32 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final k32 f8927a = new k32();

    /* JADX INFO: renamed from: b */
    public static final yw3 f8928b = t93.m9970e("kotlinx.serialization.json.JsonPrimitive", sf3.f15420w, new ww3[0]);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        AbstractC2427b abstractC2427bMo8725g = pd6.m8864f(nh0Var).mo8725g();
        if (abstractC2427bMo8725g instanceof AbstractC2429d) {
            return (AbstractC2429d) abstractC2427bMo8725g;
        }
        throw u30.m10276f("Unexpected JSON element, expected JsonPrimitive, had " + fm3.m3701a(abstractC2427bMo8725g.getClass()), abstractC2427bMo8725g.toString(), -1);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f8928b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        AbstractC2429d abstractC2429d = (AbstractC2429d) obj;
        abstractC2429d.getClass();
        pd6.m8862e(tr0Var);
        if (abstractC2429d instanceof JsonNull) {
            tr0Var.mo10114l(f32.f4756a, JsonNull.INSTANCE);
        } else {
            tr0Var.mo10114l(d32.f3418a, (c32) abstractC2429d);
        }
    }
}
