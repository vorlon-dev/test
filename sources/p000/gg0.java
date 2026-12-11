package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class gg0 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f5853a;

    /* JADX INFO: renamed from: b */
    public int f5854b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1546hv f5855c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg0(C1546hv c1546hv, Continuation continuation) {
        super(continuation);
        this.f5855c = c1546hv;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5853a = obj;
        this.f5854b |= Integer.MIN_VALUE;
        return this.f5855c.emit(null, this);
    }
}
