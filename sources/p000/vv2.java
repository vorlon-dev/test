package p000;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vv2 extends z80 {

    /* JADX INFO: renamed from: A */
    public int f17883A;

    /* JADX INFO: renamed from: a */
    public wv2 f17884a;

    /* JADX INFO: renamed from: b */
    public Object f17885b;

    /* JADX INFO: renamed from: c */
    public Object f17886c;

    /* JADX INFO: renamed from: d */
    public String f17887d;

    /* JADX INFO: renamed from: e */
    public gy1 f17888e;

    /* JADX INFO: renamed from: f */
    public ArrayList f17889f;

    /* JADX INFO: renamed from: v */
    public uv2.C2892a f17890v;

    /* JADX INFO: renamed from: w */
    public bv2 f17891w;

    /* JADX INFO: renamed from: x */
    public int f17892x;

    /* JADX INFO: renamed from: y */
    public /* synthetic */ Object f17893y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ wv2 f17894z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv2(wv2 wv2Var, Continuation<? super vv2> continuation) {
        super(continuation);
        this.f17894z = wv2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f17893y = obj;
        this.f17883A |= Integer.MIN_VALUE;
        return this.f17894z.m11102g(null, this);
    }
}
