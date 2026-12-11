package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pb2 extends z80 {

    /* JADX INFO: renamed from: a */
    public sb2 f13304a;

    /* JADX INFO: renamed from: b */
    public List f13305b;

    /* JADX INFO: renamed from: c */
    public Iterator f13306c;

    /* JADX INFO: renamed from: d */
    public u64 f13307d;

    /* JADX INFO: renamed from: e */
    public int f13308e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f13309f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ sb2 f13310v;

    /* JADX INFO: renamed from: w */
    public int f13311w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb2(sb2 sb2Var, Continuation<? super pb2> continuation) {
        super(continuation);
        this.f13310v = sb2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13309f = obj;
        this.f13311w |= Integer.MIN_VALUE;
        return this.f13310v.m9801c(this);
    }
}
