package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m73 extends z80 {

    /* JADX INFO: renamed from: a */
    public r73 f10390a;

    /* JADX INFO: renamed from: b */
    public String f10391b;

    /* JADX INFO: renamed from: c */
    public g73 f10392c;

    /* JADX INFO: renamed from: d */
    public long f10393d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f10394e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ r73 f10395f;

    /* JADX INFO: renamed from: v */
    public int f10396v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m73(r73 r73Var, Continuation<? super m73> continuation) {
        super(continuation);
        this.f10395f = r73Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10394e = obj;
        this.f10396v |= Integer.MIN_VALUE;
        return this.f10395f.m9474d(null, 0.0f, 0L, null, this);
    }
}
