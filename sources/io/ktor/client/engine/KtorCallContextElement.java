package io.ktor.client.engine;

import p000.ba1;
import p000.da0;
import p000.ea0;
import p000.fa0;
import p000.rl5;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class KtorCallContextElement implements da0 {
    public static final Companion Companion = new Companion(null);
    private final fa0 callContext;

    public KtorCallContextElement(fa0 fa0Var) {
        fa0Var.getClass();
        this.callContext = fa0Var;
    }

    @Override // p000.fa0
    public <R> R fold(R r, ba1 ba1Var) {
        return (R) rl5.m9593h(this, r, ba1Var);
    }

    @Override // p000.fa0
    public <E extends da0> E get(ea0 ea0Var) {
        return (E) rl5.m9594i(this, ea0Var);
    }

    public final fa0 getCallContext() {
        return this.callContext;
    }

    @Override // p000.da0
    public ea0 getKey() {
        return Companion;
    }

    @Override // p000.fa0
    public fa0 minusKey(ea0 ea0Var) {
        return rl5.m9598r(this, ea0Var);
    }

    @Override // p000.fa0
    public fa0 plus(fa0 fa0Var) {
        return rl5.m9600t(this, fa0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion implements ea0 {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
