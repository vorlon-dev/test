package p000;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uv1 extends z80 {

    /* JADX INFO: renamed from: a */
    public ArrayList f17266a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17267b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ rv1 f17268c;

    /* JADX INFO: renamed from: d */
    public int f17269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv1(rv1 rv1Var, Continuation<? super uv1> continuation) {
        super(continuation);
        this.f17268c = rv1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f17267b = obj;
        this.f17269d |= Integer.MIN_VALUE;
        return this.f17268c.m9668a(this);
    }
}
