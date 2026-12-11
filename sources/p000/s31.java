package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class s31 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15153a;

    /* JADX INFO: renamed from: b */
    public int f15154b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ j31 f15155c;

    /* JADX INFO: renamed from: d */
    public Object f15156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s31(j31 j31Var, Continuation continuation) {
        super(continuation);
        this.f15155c = j31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15153a = obj;
        this.f15154b |= Integer.MIN_VALUE;
        return this.f15155c.emit(null, this);
    }
}
