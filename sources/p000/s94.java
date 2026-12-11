package p000;

import java.security.SecureRandom;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s94 extends z80 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ u94 f15273A;

    /* JADX INFO: renamed from: B */
    public int f15274B;

    /* JADX INFO: renamed from: a */
    public u94 f15275a;

    /* JADX INFO: renamed from: b */
    public yv2 f15276b;

    /* JADX INFO: renamed from: c */
    public gy1 f15277c;

    /* JADX INFO: renamed from: d */
    public JSONObject f15278d;

    /* JADX INFO: renamed from: e */
    public SecureRandom f15279e;

    /* JADX INFO: renamed from: f */
    public String f15280f;

    /* JADX INFO: renamed from: v */
    public String f15281v;

    /* JADX INFO: renamed from: w */
    public int f15282w;

    /* JADX INFO: renamed from: x */
    public int f15283x;

    /* JADX INFO: renamed from: y */
    public int f15284y;

    /* JADX INFO: renamed from: z */
    public /* synthetic */ Object f15285z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s94(u94 u94Var, Continuation<? super s94> continuation) {
        super(continuation);
        this.f15273A = u94Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15285z = obj;
        this.f15274B |= Integer.MIN_VALUE;
        return this.f15273A.m10339a(null, null, 0, 0, this);
    }
}
