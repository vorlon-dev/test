package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: vw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2934vw extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f17899a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17900b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2977ww f17901c;

    /* JADX INFO: renamed from: d */
    public int f17902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2934vw(C2977ww c2977ww, Continuation continuation) {
        super(continuation);
        this.f17901c = c2977ww;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f17900b = obj;
        this.f17902d |= Integer.MIN_VALUE;
        return this.f17901c.emit(null, this);
    }
}
