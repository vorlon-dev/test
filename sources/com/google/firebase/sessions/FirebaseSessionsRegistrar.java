package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p000.InterfaceC2881up;
import p000.InterfaceC2966wm;
import p000.af0;
import p000.b21;
import p000.e50;
import p000.eo0;
import p000.f21;
import p000.fa0;
import p000.ft0;
import p000.g21;
import p000.gk5;
import p000.gu0;
import p000.ha0;
import p000.i10;
import p000.k21;
import p000.kl5;
import p000.kx4;
import p000.lb4;
import p000.lx4;
import p000.m11;
import p000.mj3;
import p000.mj4;
import p000.o40;
import p000.p40;
import p000.r55;
import p000.rl5;
import p000.sh3;
import p000.uh3;
import p000.w92;
import p000.wx4;
import p000.xl0;
import p000.yk4;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final k21 Companion = new k21();
    private static final mj3 appContext = mj3.m7512a(Context.class);
    private static final mj3 firebaseApp = mj3.m7512a(C0618a.class);
    private static final mj3 firebaseInstallationsApi = mj3.m7512a(m11.class);
    private static final mj3 backgroundDispatcher = new mj3(InterfaceC2966wm.class, ha0.class);
    private static final mj3 blockingDispatcher = new mj3(InterfaceC2881up.class, ha0.class);
    private static final mj3 transportFactory = mj3.m7512a(yk4.class);
    private static final mj3 firebaseSessionsComponent = mj3.m7512a(f21.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final b21 getComponents$lambda$0(e50 e50Var) {
        return (b21) ((af0) ((f21) e50Var.mo3310c(firebaseSessionsComponent))).f258p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final f21 getComponents$lambda$1(e50 e50Var) {
        Object objMo3310c = e50Var.mo3310c(appContext);
        objMo3310c.getClass();
        Object objMo3310c2 = e50Var.mo3310c(backgroundDispatcher);
        objMo3310c2.getClass();
        Object objMo3310c3 = e50Var.mo3310c(blockingDispatcher);
        objMo3310c3.getClass();
        Object objMo3310c4 = e50Var.mo3310c(firebaseApp);
        objMo3310c4.getClass();
        Object objMo3310c5 = e50Var.mo3310c(firebaseInstallationsApi);
        objMo3310c5.getClass();
        uh3 uh3VarMo3309b = e50Var.mo3309b(transportFactory);
        uh3VarMo3309b.getClass();
        af0 af0Var = new af0();
        af0Var.f243a = kl5.m6870t((C0618a) objMo3310c4);
        kl5 kl5VarM6870t = kl5.m6870t((Context) objMo3310c);
        af0Var.f244b = kl5VarM6870t;
        int i = 1;
        af0Var.f245c = eo0.m3425a(new ft0(kl5VarM6870t, i));
        af0Var.f246d = eo0.m3425a(gk5.f5977c);
        af0Var.f247e = kl5.m6870t((m11) objMo3310c5);
        int i2 = 13;
        af0Var.f248f = eo0.m3425a(new r55(af0Var.f243a, i2));
        kl5 kl5VarM6870t2 = kl5.m6870t((fa0) objMo3310c3);
        af0Var.f249g = kl5VarM6870t2;
        af0Var.f250h = eo0.m3425a(new wx4(i2, af0Var.f248f, kl5VarM6870t2));
        af0Var.f251i = kl5.m6870t((fa0) objMo3310c2);
        int i3 = 15;
        af0Var.f252j = eo0.m3425a(new wx4(i3, af0Var.f245c, eo0.m3425a(new w92(af0Var.f246d, af0Var.f247e, af0Var.f248f, af0Var.f250h, eo0.m3425a(new lx4(af0Var.f251i, af0Var.f246d, eo0.m3425a(new g21(af0Var.f244b, af0Var.f249g, 0)), 28)), 3))));
        sh3 sh3VarM3425a = eo0.m3425a(rl5.f14868a);
        af0Var.f253k = sh3VarM3425a;
        af0Var.f254l = eo0.m3425a(new kx4(af0Var.f246d, sh3VarM3425a, 0 == true ? 1 : 0));
        af0Var.f255m = eo0.m3425a(new w92(af0Var.f243a, af0Var.f247e, af0Var.f252j, eo0.m3425a(new ft0(kl5.m6870t(uh3VarMo3309b), 0 == true ? 1 : 0)), af0Var.f251i, 5));
        af0Var.f256n = eo0.m3425a(new lx4(af0Var.f244b, af0Var.f249g, eo0.m3425a(new r55(af0Var.f254l, 24)), 14));
        sh3 sh3VarM3425a2 = eo0.m3425a(new g21(af0Var.f244b, af0Var.f253k, i));
        sh3 sh3Var = af0Var.f252j;
        sh3 sh3Var2 = af0Var.f254l;
        sh3 sh3Var3 = af0Var.f255m;
        sh3 sh3Var4 = af0Var.f246d;
        sh3 sh3Var5 = af0Var.f256n;
        kl5 kl5Var = af0Var.f251i;
        mj4 mj4Var = new mj4();
        mj4Var.f10651a = sh3Var;
        mj4Var.f10652b = sh3Var2;
        mj4Var.f10653c = sh3Var3;
        mj4Var.f10654d = sh3Var4;
        mj4Var.f10655e = sh3Var5;
        mj4Var.f10656f = sh3VarM3425a2;
        mj4Var.f10657v = kl5Var;
        sh3 sh3VarM3425a3 = eo0.m3425a(mj4Var);
        af0Var.f257o = sh3VarM3425a3;
        af0Var.f258p = eo0.m3425a(new lb4(af0Var.f243a, af0Var.f252j, af0Var.f251i, eo0.m3425a(new kl5(sh3VarM3425a3, 23)), 4));
        return af0Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        o40 o40VarM8734b = p40.m8734b(b21.class);
        o40VarM8734b.f11584a = LIBRARY_NAME;
        o40VarM8734b.m7957a(xl0.m11347b(firebaseSessionsComponent));
        o40VarM8734b.f11589f = new gu0(13);
        o40VarM8734b.m7959c(2);
        p40 p40VarM7958b = o40VarM8734b.m7958b();
        o40 o40VarM8734b2 = p40.m8734b(f21.class);
        o40VarM8734b2.f11584a = "fire-sessions-component";
        o40VarM8734b2.m7957a(xl0.m11347b(appContext));
        o40VarM8734b2.m7957a(xl0.m11347b(backgroundDispatcher));
        o40VarM8734b2.m7957a(xl0.m11347b(blockingDispatcher));
        o40VarM8734b2.m7957a(xl0.m11347b(firebaseApp));
        o40VarM8734b2.m7957a(xl0.m11347b(firebaseInstallationsApi));
        o40VarM8734b2.m7957a(new xl0(transportFactory, 1, 1));
        o40VarM8734b2.f11589f = new gu0(14);
        return i10.m4763p0(p40VarM7958b, o40VarM8734b2.m7958b(), ym4.m11693h(LIBRARY_NAME, "3.0.8"));
    }
}
