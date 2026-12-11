package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mp3 extends lp3 implements ma1 {
    private final int arity;

    public mp3(int i, Continuation continuation) {
        super(continuation);
        this.arity = i;
    }

    @Override // p000.ma1
    public int getArity() {
        return this.arity;
    }

    @Override // p000.AbstractC2620on
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        fm3.f5138a.getClass();
        return gm3.m4235a(this);
    }
}
