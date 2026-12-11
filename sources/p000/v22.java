package p000;

import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.C2426a;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v22 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final v22 f17429a = new v22();

    /* JADX INFO: renamed from: b */
    public static final yw3 f17430b = t93.m9969d("kotlinx.serialization.json.JsonElement", ae3.f239p, new ww3[0], new ui1(27));

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return pd6.m8864f(nh0Var).mo8725g();
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f17430b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        AbstractC2427b abstractC2427b = (AbstractC2427b) obj;
        abstractC2427b.getClass();
        pd6.m8862e(tr0Var);
        if (abstractC2427b instanceof AbstractC2429d) {
            tr0Var.mo10114l(k32.f8927a, abstractC2427b);
            return;
        }
        if (abstractC2427b instanceof C2428c) {
            tr0Var.mo10114l(h32.f6315a, abstractC2427b);
        } else if (abstractC2427b instanceof C2426a) {
            tr0Var.mo10114l(h22.f6299a, abstractC2427b);
        } else {
            C0522cg.m1945e();
        }
    }
}
