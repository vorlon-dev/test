package p000;

import java.io.Serializable;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class c31 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f1986a;

    /* JADX INFO: renamed from: b */
    public int f1987b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ d31 f1988c;

    /* JADX INFO: renamed from: d */
    public y21 f1989d;

    /* JADX INFO: renamed from: e */
    public Serializable f1990e;

    /* JADX INFO: renamed from: f */
    public int f1991f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c31(d31 d31Var, Continuation continuation) {
        super(continuation);
        this.f1988c = d31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1986a = obj;
        this.f1987b |= Integer.MIN_VALUE;
        return this.f1988c.collect(null, this);
    }
}
