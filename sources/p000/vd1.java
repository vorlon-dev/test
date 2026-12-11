package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vd1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public dr2 f17596a;

    /* JADX INFO: renamed from: b */
    public pd1 f17597b;

    /* JADX INFO: renamed from: c */
    public yl3 f17598c;

    /* JADX INFO: renamed from: d */
    public bm3 f17599d;

    /* JADX INFO: renamed from: e */
    public int f17600e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ pd1 f17601f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ yl3 f17602v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ bm3 f17603w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd1(pd1 pd1Var, yl3 yl3Var, bm3 bm3Var, Continuation<? super vd1> continuation) {
        super(2, continuation);
        this.f17601f = pd1Var;
        this.f17602v = yl3Var;
        this.f17603w = bm3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new vd1(this.f17601f, this.f17602v, this.f17603w, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((vd1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        if (p000.q65.m9063C(r7, r3, r10) == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [vd1, z80] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r10.f17600e
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L19
            dr2 r10 = r10.f17596a
            kotlin.AbstractC2425a.m6890b(r11)     // Catch: java.lang.Throwable -> L16 p000.af4 -> L93
            goto L98
        L16:
            r11 = move-exception
            goto La2
        L19:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r10)
            return r4
        L1f:
            bm3 r1 = r10.f17599d
            yl3 r5 = r10.f17598c
            pd1 r6 = r10.f17597b
            dr2 r7 = r10.f17596a
            kotlin.AbstractC2425a.m6890b(r11)
            r11 = r7
            goto L48
        L2c:
            kotlin.AbstractC2425a.m6890b(r11)
            pd1 r6 = r10.f17601f
            fr2 r11 = r6.f13346d
            r10.f17596a = r11
            r10.f17597b = r6
            yl3 r5 = r10.f17602v
            r10.f17598c = r5
            bm3 r1 = r10.f17603w
            r10.f17599d = r1
            r10.f17600e = r3
            java.lang.Object r7 = r11.m3855d(r10)
            if (r7 != r0) goto L48
            goto L91
        L48:
            ge1 r7 = r6.f13348f     // Catch: java.lang.Throwable -> L5b
            if (r7 == 0) goto L74
            android.location.Location r10 = r6.f13350w     // Catch: java.lang.Throwable -> L5b
            if (r10 == 0) goto L60
            qt0 r10 = r6.f13347e     // Catch: java.lang.Throwable -> L5b
            td1 r0 = new td1     // Catch: java.lang.Throwable -> L5b
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L5b
            r10.m9398a(r0)     // Catch: java.lang.Throwable -> L5b
            goto L69
        L5b:
            r10 = move-exception
            r9 = r11
            r11 = r10
            r10 = r9
            goto La2
        L60:
            android.location.Location r10 = r6.mo1572h()     // Catch: java.lang.Throwable -> L5b
            if (r10 == 0) goto L69
            p000.pd1.m8830a(r6, r10)     // Catch: java.lang.Throwable -> L5b
        L69:
            pd1$d r10 = r6.f13349v     // Catch: java.lang.Throwable -> L5b
            if (r10 == 0) goto L70
            r10.m8832b(r3)     // Catch: java.lang.Throwable -> L5b
        L70:
            r5.f19827a = r3     // Catch: java.lang.Throwable -> L5b
        L72:
            r10 = r11
            goto L98
        L74:
            pd1$a r3 = p000.pd1.Companion     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            r3.getClass()     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            int r3 = p000.pd1.f13342x     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            long r7 = (long) r3     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            ud1 r3 = new ud1     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            r3.<init>(r1, r6, r5, r4)     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            r10.f17596a = r11     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            r10.f17597b = r4     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            r10.f17598c = r4     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            r10.f17599d = r4     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            r10.f17600e = r2     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            java.lang.Object r10 = p000.q65.m9063C(r7, r3, r10)     // Catch: java.lang.Throwable -> L5b p000.af4 -> L92
            if (r10 != r0) goto L72
        L91:
            return r0
        L92:
            r10 = r11
        L93:
            java.lang.String r11 = "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions."
            p000.qd2.m9189d(r11)     // Catch: java.lang.Throwable -> L16
        L98:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            fr2 r10 = (p000.fr2) r10
            r10.m3857f(r4)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        La2:
            fr2 r10 = (p000.fr2) r10
            r10.m3857f(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.vd1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
