package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sh0 implements Continuation {

    /* JADX INFO: renamed from: a */
    public r32 f15450a;

    /* JADX INFO: renamed from: b */
    public Unit f15451b;

    /* JADX INFO: renamed from: c */
    public Continuation f15452c;

    /* JADX INFO: renamed from: d */
    public Object f15453d;

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        return jr0.f8629a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f15452c = null;
        this.f15453d = obj;
    }
}
