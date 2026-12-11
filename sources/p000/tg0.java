package p000;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tg0 implements vf0 {
    public static final xf0 Companion = new xf0();

    /* JADX INFO: renamed from: a */
    public final ez0 f16078a;

    /* JADX INFO: renamed from: b */
    public final wa0 f16079b;

    /* JADX INFO: renamed from: c */
    public final qa0 f16080c;

    /* JADX INFO: renamed from: d */
    public final hg0 f16081d;

    /* JADX INFO: renamed from: f */
    public int f16083f;

    /* JADX INFO: renamed from: g */
    public n54 f16084g;

    /* JADX INFO: renamed from: i */
    public final by3 f16086i;

    /* JADX INFO: renamed from: j */
    public final bb4 f16087j;

    /* JADX INFO: renamed from: k */
    public final bb4 f16088k;

    /* JADX INFO: renamed from: l */
    public final by3 f16089l;

    /* JADX INFO: renamed from: e */
    public final fr2 f16082e = new fr2();

    /* JADX INFO: renamed from: h */
    public final r55 f16085h = new r55(10);

    public tg0(ez0 ez0Var, List list, wa0 wa0Var, qa0 qa0Var) {
        this.f16078a = ez0Var;
        this.f16079b = wa0Var;
        this.f16080c = qa0Var;
        Continuation continuation = null;
        int i = 3;
        int i2 = 2;
        this.f16081d = new hg0(new C2631ow(this, continuation, i), i2);
        by3 by3Var = new by3();
        by3Var.f1866d = this;
        by3Var.f1863a = new fr2();
        by3Var.f1864b = tx3.m10176a();
        by3Var.f1865c = h10.m4386b1(list);
        this.f16086i = by3Var;
        final int i3 = 0;
        this.f16087j = new bb4(new l91(this) { // from class: wf0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ tg0 f18283b;

            {
                this.f18283b = this;
            }

            @Override // p000.l91
            public final Object invoke() throws IOException {
                int i4 = i3;
                tg0 tg0Var = this.f18283b;
                switch (i4) {
                    case 0:
                        ez0 ez0Var2 = tg0Var.f16078a;
                        File canonicalFile = ((File) ez0Var2.f4692c.invoke()).getCanonicalFile();
                        synchronized (ez0.f4689e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = ez0.f4688d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new hz0(canonicalFile, ez0Var2.f4690a, (jy1) ez0Var2.f4691b.invoke(canonicalFile), new hy0(canonicalFile, 1));
                    default:
                        return ((hz0) tg0Var.f16087j.getValue()).f6866c;
                }
            }
        });
        final int i4 = 1;
        this.f16088k = new bb4(new l91(this) { // from class: wf0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ tg0 f18283b;

            {
                this.f18283b = this;
            }

            @Override // p000.l91
            public final Object invoke() throws IOException {
                int i5 = i4;
                tg0 tg0Var = this.f18283b;
                switch (i5) {
                    case 0:
                        ez0 ez0Var2 = tg0Var.f16078a;
                        File canonicalFile = ((File) ez0Var2.f4692c.invoke()).getCanonicalFile();
                        synchronized (ez0.f4689e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = ez0.f4688d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new hz0(canonicalFile, ez0Var2.f4690a, (jy1) ez0Var2.f4691b.invoke(canonicalFile), new hy0(canonicalFile, 1));
                    default:
                        return ((hz0) tg0Var.f16087j.getValue()).f6866c;
                }
            }
        });
        C2771s c2771s = new C2771s(this, i);
        C2996xd c2996xd = new C2996xd(14);
        C2131iv c2131iv = new C2131iv(this, continuation, 6);
        by3 by3Var2 = new by3();
        by3Var2.f1863a = qa0Var;
        by3Var2.f1864b = c2131iv;
        by3Var2.f1865c = pd6.m8854a(Integer.MAX_VALUE, null, 6);
        by3Var2.f1866d = new C2658pf(0);
        f12 f12Var = (f12) qa0Var.getCoroutineContext().get(xp0.f19105d);
        if (f12Var != null) {
            f12Var.invokeOnCompletion(new mg1(c2771s, by3Var2, c2996xd, i2));
        }
        this.f16089l = by3Var2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m10014b(tg0 tg0Var, z80 z80Var) {
        ig0 ig0Var;
        fr2 fr2Var;
        if (z80Var instanceof ig0) {
            ig0Var = (ig0) z80Var;
            int i = ig0Var.f7190d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ig0Var.f7190d = i - Integer.MIN_VALUE;
            } else {
                ig0Var = new ig0(tg0Var, z80Var);
            }
        } else {
            ig0Var = new ig0(tg0Var, z80Var);
        }
        Object obj = ig0Var.f7188b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ig0Var.f7190d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            fr2 fr2Var2 = tg0Var.f16082e;
            ig0Var.f7187a = fr2Var2;
            ig0Var.f7190d = 1;
            if (fr2Var2.m3855d(ig0Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            fr2Var = fr2Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr2Var = ig0Var.f7187a;
            AbstractC2425a.m6890b(obj);
        }
        try {
            int i3 = tg0Var.f16083f - 1;
            tg0Var.f16083f = i3;
            if (i3 == 0) {
                n54 n54Var = tg0Var.f16084g;
                if (n54Var != null) {
                    n54Var.cancel(null);
                }
                tg0Var.f16084g = null;
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            fr2Var.m3857f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m10015c(tg0 tg0Var, jk2 jk2Var, z80 z80Var) {
        jg0 jg0Var;
        e40 e40Var;
        Object objM1370i;
        if (z80Var instanceof jg0) {
            jg0Var = (jg0) z80Var;
            int i = jg0Var.f8422d;
            if ((i & Integer.MIN_VALUE) != 0) {
                jg0Var.f8422d = i - Integer.MIN_VALUE;
            } else {
                jg0Var = new jg0(tg0Var, z80Var);
            }
        } else {
            jg0Var = new jg0(tg0Var, z80Var);
        }
        Object obj = jg0Var.f8420b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = jg0Var.f8422d;
        Continuation continuation = null;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            e40 e40Var2 = jk2Var.f8512b;
            try {
                fa0 fa0VarPlus = jk2Var.f8514d.plus(jg0Var.getContext());
                C2131iv c2131iv = new C2131iv(tg0Var, jk2Var, continuation, 4);
                jg0Var.f8419a = e40Var2;
                jg0Var.f8422d = 1;
                Object objM11678K = ym4.m11678K(fa0VarPlus, c2131iv, jg0Var);
                if (objM11678K == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objM11678K;
                e40Var = e40Var2;
            } catch (Throwable th) {
                th = th;
                e40Var = e40Var2;
                objM1370i = ba0.m1370i(th);
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e40Var = jg0Var.f8419a;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (Throwable th2) {
                th = th2;
                objM1370i = ba0.m1370i(th);
            }
        }
        objM1370i = Result.m12273constructorimpl(obj);
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(objM1370i);
        if (thM12276exceptionOrNullimpl == null) {
            e40Var.m1801z(objM1370i);
        } else {
            e40Var.m3297O(thM12276exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m10016d(tg0 tg0Var, z80 z80Var) {
        kg0 kg0Var;
        fr2 fr2Var;
        if (z80Var instanceof kg0) {
            kg0Var = (kg0) z80Var;
            int i = kg0Var.f9192d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kg0Var.f9192d = i - Integer.MIN_VALUE;
            } else {
                kg0Var = new kg0(tg0Var, z80Var);
            }
        } else {
            kg0Var = new kg0(tg0Var, z80Var);
        }
        Object obj = kg0Var.f9190b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = kg0Var.f9192d;
        int i3 = 1;
        Continuation continuation = null;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            fr2 fr2Var2 = tg0Var.f16082e;
            kg0Var.f9189a = fr2Var2;
            kg0Var.f9192d = 1;
            if (fr2Var2.m3855d(kg0Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            fr2Var = fr2Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr2Var = kg0Var.f9189a;
            AbstractC2425a.m6890b(obj);
        }
        try {
            int i4 = tg0Var.f16083f + 1;
            tg0Var.f16083f = i4;
            if (i4 == 1) {
                tg0Var.f16084g = ym4.m11704s(tg0Var.f16080c, null, new cg0(tg0Var, continuation, i3), 3);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            fr2Var.m3857f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (r2.m1701r(r0) == r1) goto L26;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10017e(p000.tg0 r6, p000.z80 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof p000.lg0
            if (r0 == 0) goto L13
            r0 = r7
            lg0 r0 = (p000.lg0) r0
            int r1 = r0.f9889d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9889d = r1
            goto L18
        L13:
            lg0 r0 = new lg0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f9887b
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9889d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            int r0 = r0.f9886a
            kotlin.AbstractC2425a.m6890b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L5e
        L2e:
            r7 = move-exception
            goto L65
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L37:
            kotlin.AbstractC2425a.m6890b(r7)
            goto L4b
        L3b:
            kotlin.AbstractC2425a.m6890b(r7)
            jy1 r7 = r6.m10021h()
            r0.f9889d = r4
            java.lang.Object r7 = r7.mo6643d(r0)
            if (r7 != r1) goto L4b
            goto L5d
        L4b:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            by3 r2 = r6.f16086i     // Catch: java.lang.Throwable -> L61
            r0.f9886a = r7     // Catch: java.lang.Throwable -> L61
            r0.f9889d = r3     // Catch: java.lang.Throwable -> L61
            java.lang.Object r6 = r2.m1701r(r0)     // Catch: java.lang.Throwable -> L61
            if (r6 != r1) goto L5e
        L5d:
            return r1
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L61:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L65:
            r55 r6 = r6.f16085h
            cl3 r1 = new cl3
            r1.<init>(r7, r0)
            r6.m9462o(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.tg0.m10017e(tg0, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        if (r11 == r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
    
        if (r11 == r2) goto L38;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10018f(p000.tg0 r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            r55 r0 = r9.f16085h
            boolean r1 = r11 instanceof p000.mg0
            if (r1 == 0) goto L15
            r1 = r11
            mg0 r1 = (p000.mg0) r1
            int r2 = r1.f10567e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f10567e = r2
            goto L1a
        L15:
            mg0 r1 = new mg0
            r1.<init>(r9, r11)
        L1a:
            java.lang.Object r11 = r1.f10565c
            java.lang.Object r2 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r3 = r1.f10567e
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L45
            if (r3 == r6) goto L3d
            if (r3 == r5) goto L39
            if (r3 != r4) goto L33
            kotlin.AbstractC2425a.m6890b(r11)
            goto La5
        L33:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r9)
            return r7
        L39:
            kotlin.AbstractC2425a.m6890b(r11)
            goto L8e
        L3d:
            boolean r10 = r1.f10563a
            b64 r3 = r1.f10564b
            kotlin.AbstractC2425a.m6890b(r11)
            goto L61
        L45:
            kotlin.AbstractC2425a.m6890b(r11)
            b64 r3 = r0.m9459i()
            boolean r11 = r3 instanceof p000.zn4
            if (r11 != 0) goto Lb9
            jy1 r11 = r9.m10021h()
            r1.f10564b = r3
            r1.f10563a = r10
            r1.f10567e = r6
            java.lang.Object r11 = r11.mo6643d(r1)
            if (r11 != r2) goto L61
            goto La4
        L61:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            boolean r6 = r3 instanceof p000.if0
            if (r6 == 0) goto L71
            r8 = r3
            if0 r8 = (p000.if0) r8
            int r8 = r8.f1357a
            goto L72
        L71:
            r8 = -1
        L72:
            if (r6 == 0) goto L77
            if (r11 != r8) goto L77
            return r3
        L77:
            r11 = 0
            if (r10 == 0) goto L91
            jy1 r10 = r9.m10021h()
            ng0 r3 = new ng0
            r3.<init>(r9, r7, r11)
            r1.f10564b = r7
            r1.f10567e = r5
            java.lang.Object r11 = r10.mo6644e(r3, r1)
            if (r11 != r2) goto L8e
            goto La4
        L8e:
            c93 r11 = (p000.c93) r11
            goto La7
        L91:
            jy1 r10 = r9.m10021h()
            og0 r3 = new og0
            r3.<init>(r9, r8, r7, r11)
            r1.f10564b = r7
            r1.f10567e = r4
            java.lang.Object r11 = r10.mo6642c(r3, r1)
            if (r11 != r2) goto La5
        La4:
            return r2
        La5:
            c93 r11 = (p000.c93) r11
        La7:
            java.lang.Object r9 = r11.f2126a
            b64 r9 = (p000.b64) r9
            java.lang.Object r10 = r11.f2127b
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb8
            r0.m9462o(r9)
        Lb8:
            return r9
        Lb9:
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            p000.C0522cg.m1953m(r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.tg0.m10018f(tg0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008a A[Catch: va0 -> 0x0059, TryCatch #0 {va0 -> 0x0059, blocks: (B:19:0x0054, B:54:0x00e3, B:24:0x005e, B:51:0x00c8, B:32:0x0073, B:40:0x008a, B:42:0x0090, B:36:0x007c, B:48:0x00b7), top: B:78:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0119 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:61:0x0109, B:63:0x0119, B:64:0x011e), top: B:79:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x011e A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #1 {all -> 0x0142, blocks: (B:61:0x0109, B:63:0x0119, B:64:0x011e), top: B:79:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x012e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0136  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m10019g(tg0 tg0Var, boolean z, z80 z80Var) {
        pg0 pg0Var;
        bm3 bm3Var;
        va0 va0Var;
        bm3 bm3Var2;
        zl3 zl3Var;
        va0 va0Var2;
        qg0 qg0Var;
        Object objMo6644e;
        zl3 zl3Var2;
        bm3 bm3Var3;
        int iHashCode;
        Object objMo6643d;
        boolean z2;
        int i;
        Object obj;
        if (z80Var instanceof pg0) {
            pg0Var = (pg0) z80Var;
            int i2 = pg0Var.f13423w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pg0Var.f13423w = i2 - Integer.MIN_VALUE;
            } else {
                pg0Var = new pg0(tg0Var, z80Var);
            }
        } else {
            pg0Var = new pg0(tg0Var, z80Var);
        }
        Object objMo6643d2 = pg0Var.f13421f;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = 1;
        Continuation continuation = null;
        try {
            switch (pg0Var.f13423w) {
                case 0:
                    AbstractC2425a.m6890b(objMo6643d2);
                    if (z) {
                        pg0Var.f13416a = z;
                        pg0Var.f13423w = 1;
                        objMo6643d2 = tg0Var.m10022i(pg0Var);
                        if (objMo6643d2 != coroutine_suspended) {
                            if (objMo6643d2 != null) {
                                iHashCode = objMo6643d2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            jy1 jy1VarM10021h = tg0Var.m10021h();
                            pg0Var.f13417b = objMo6643d2;
                            pg0Var.f13416a = z;
                            pg0Var.f13420e = iHashCode;
                            pg0Var.f13423w = 2;
                            objMo6643d = jy1VarM10021h.mo6643d(pg0Var);
                            if (objMo6643d != coroutine_suspended) {
                                int i4 = iHashCode;
                                z2 = z;
                                i = i4;
                                obj = objMo6643d2;
                                objMo6643d2 = objMo6643d;
                                return new if0(obj, i, ((Number) objMo6643d2).intValue());
                            }
                        }
                    } else {
                        jy1 jy1VarM10021h2 = tg0Var.m10021h();
                        pg0Var.f13416a = z;
                        pg0Var.f13423w = 3;
                        objMo6643d2 = jy1VarM10021h2.mo6643d(pg0Var);
                        if (objMo6643d2 != coroutine_suspended) {
                            int iIntValue = ((Number) objMo6643d2).intValue();
                            jy1 jy1VarM10021h3 = tg0Var.m10021h();
                            ba1 og0Var = new og0(tg0Var, iIntValue, continuation, i3);
                            pg0Var.f13416a = z;
                            pg0Var.f13423w = 4;
                            objMo6643d2 = jy1VarM10021h3.mo6642c(og0Var, pg0Var);
                            if (objMo6643d2 == coroutine_suspended) {
                            }
                            return (if0) objMo6643d2;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    z = pg0Var.f13416a;
                    AbstractC2425a.m6890b(objMo6643d2);
                    if (objMo6643d2 != null) {
                        iHashCode = objMo6643d2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    jy1 jy1VarM10021h4 = tg0Var.m10021h();
                    pg0Var.f13417b = objMo6643d2;
                    pg0Var.f13416a = z;
                    pg0Var.f13420e = iHashCode;
                    pg0Var.f13423w = 2;
                    objMo6643d = jy1VarM10021h4.mo6643d(pg0Var);
                    if (objMo6643d != coroutine_suspended) {
                        int i5 = iHashCode;
                        z2 = z;
                        i = i5;
                        obj = objMo6643d2;
                        objMo6643d2 = objMo6643d;
                        return new if0(obj, i, ((Number) objMo6643d2).intValue());
                    }
                    return coroutine_suspended;
                case 2:
                    i = pg0Var.f13420e;
                    z2 = pg0Var.f13416a;
                    obj = pg0Var.f13417b;
                    try {
                        AbstractC2425a.m6890b(objMo6643d2);
                        return new if0(obj, i, ((Number) objMo6643d2).intValue());
                    } catch (va0 e) {
                        e = e;
                        z = z2;
                        bm3Var = new bm3();
                        wa0 wa0Var = tg0Var.f16079b;
                        pg0Var.f13417b = e;
                        pg0Var.f13418c = bm3Var;
                        pg0Var.f13419d = bm3Var;
                        pg0Var.f13416a = z;
                        pg0Var.f13423w = 5;
                        Object objMo6873h = wa0Var.mo6873h(e);
                        if (objMo6873h != coroutine_suspended) {
                            va0Var = e;
                            objMo6643d2 = objMo6873h;
                            bm3Var2 = bm3Var;
                            bm3Var2.f1638a = objMo6643d2;
                            zl3Var = new zl3();
                            try {
                                qg0Var = new qg0(bm3Var, tg0Var, zl3Var, (Continuation) null);
                                pg0Var.f13417b = va0Var;
                                pg0Var.f13418c = bm3Var;
                                pg0Var.f13419d = zl3Var;
                                pg0Var.f13423w = 6;
                                if (z) {
                                    objMo6644e = qg0Var.invoke(pg0Var);
                                } else {
                                    objMo6644e = tg0Var.m10021h().mo6644e(new of0(qg0Var, continuation, i3), pg0Var);
                                }
                                if (objMo6644e != coroutine_suspended) {
                                    zl3Var2 = zl3Var;
                                    bm3Var3 = bm3Var;
                                    Object obj2 = bm3Var3.f1638a;
                                    coroutine_suspended = new if0(obj2, obj2 != null ? obj2.hashCode() : 0, zl3Var2.f20617a);
                                }
                            } catch (Throwable th) {
                                th = th;
                                va0Var2 = va0Var;
                                dc0.m2966G(va0Var2, th);
                                throw va0Var2;
                            }
                        }
                        return coroutine_suspended;
                    }
                case 3:
                    z = pg0Var.f13416a;
                    AbstractC2425a.m6890b(objMo6643d2);
                    int iIntValue2 = ((Number) objMo6643d2).intValue();
                    jy1 jy1VarM10021h5 = tg0Var.m10021h();
                    ba1 og0Var2 = new og0(tg0Var, iIntValue2, continuation, i3);
                    pg0Var.f13416a = z;
                    pg0Var.f13423w = 4;
                    objMo6643d2 = jy1VarM10021h5.mo6642c(og0Var2, pg0Var);
                    if (objMo6643d2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (if0) objMo6643d2;
                case 4:
                    boolean z3 = pg0Var.f13416a;
                    AbstractC2425a.m6890b(objMo6643d2);
                    return (if0) objMo6643d2;
                case 5:
                    z = pg0Var.f13416a;
                    bm3 bm3Var4 = (bm3) pg0Var.f13419d;
                    bm3 bm3Var5 = pg0Var.f13418c;
                    va0Var = (va0) pg0Var.f13417b;
                    AbstractC2425a.m6890b(objMo6643d2);
                    bm3Var2 = bm3Var4;
                    bm3Var = bm3Var5;
                    bm3Var2.f1638a = objMo6643d2;
                    zl3Var = new zl3();
                    qg0Var = new qg0(bm3Var, tg0Var, zl3Var, (Continuation) null);
                    pg0Var.f13417b = va0Var;
                    pg0Var.f13418c = bm3Var;
                    pg0Var.f13419d = zl3Var;
                    pg0Var.f13423w = 6;
                    if (z) {
                        objMo6644e = qg0Var.invoke(pg0Var);
                    } else {
                        objMo6644e = tg0Var.m10021h().mo6644e(new of0(qg0Var, continuation, i3), pg0Var);
                    }
                    if (objMo6644e != coroutine_suspended) {
                        zl3Var2 = zl3Var;
                        bm3Var3 = bm3Var;
                        Object obj3 = bm3Var3.f1638a;
                        coroutine_suspended = new if0(obj3, obj3 != null ? obj3.hashCode() : 0, zl3Var2.f20617a);
                    }
                    return coroutine_suspended;
                case 6:
                    zl3Var2 = (zl3) pg0Var.f13419d;
                    bm3Var3 = pg0Var.f13418c;
                    va0Var2 = (va0) pg0Var.f13417b;
                    try {
                        AbstractC2425a.m6890b(objMo6643d2);
                        Object obj4 = bm3Var3.f1638a;
                        coroutine_suspended = new if0(obj4, obj4 != null ? obj4.hashCode() : 0, zl3Var2.f20617a);
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        dc0.m2966G(va0Var2, th);
                        throw va0Var2;
                    }
                default:
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (va0 e2) {
            e = e2;
        }
    }

    @Override // p000.vf0
    /* JADX INFO: renamed from: a */
    public final Object mo10020a(ba1 ba1Var, z80 z80Var) {
        dp4 dp4Var = (dp4) z80Var.getContext().get(jc4.f8337v);
        if (dp4Var != null) {
            dp4Var.m3143a(this);
        }
        return ym4.m11678K(new dp4(dp4Var, this), new C2631ow(this, ba1Var, (Continuation) null, 4), z80Var);
    }

    @Override // p000.vf0
    public final x21 getData() {
        return this.f16081d;
    }

    /* JADX INFO: renamed from: h */
    public final jy1 m10021h() {
        return (jy1) this.f16088k.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final Object m10022i(z80 z80Var) {
        return ((hz0) this.f16087j.getValue()).m4749a(new fg0(3, (Continuation) null), z80Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m10023j(Object obj, boolean z, z80 z80Var) {
        rg0 rg0Var;
        zl3 zl3Var;
        if (z80Var instanceof rg0) {
            rg0Var = (rg0) z80Var;
            int i = rg0Var.f14739d;
            if ((i & Integer.MIN_VALUE) != 0) {
                rg0Var.f14739d = i - Integer.MIN_VALUE;
            } else {
                rg0Var = new rg0(this, z80Var);
            }
        } else {
            rg0Var = new rg0(this, z80Var);
        }
        Object obj2 = rg0Var.f14737b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = rg0Var.f14739d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            zl3 zl3Var2 = new zl3();
            hz0 hz0Var = (hz0) this.f16087j.getValue();
            sg0 sg0Var = new sg0(zl3Var2, this, obj, z, null);
            rg0Var.f14736a = zl3Var2;
            rg0Var.f14739d = 1;
            if (hz0Var.m4750b(sg0Var, rg0Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zl3Var = zl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zl3Var = rg0Var.f14736a;
            AbstractC2425a.m6890b(obj2);
        }
        return new Integer(zl3Var.f20617a);
    }
}
