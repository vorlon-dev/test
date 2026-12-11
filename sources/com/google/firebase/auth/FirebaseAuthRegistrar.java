package com.google.firebase.auth;

import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p000.InterfaceC2881up;
import p000.InterfaceC2966wm;
import p000.e50;
import p000.h95;
import p000.jg1;
import p000.k72;
import p000.kg1;
import p000.kz1;
import p000.mj3;
import p000.my1;
import p000.n40;
import p000.o40;
import p000.p40;
import p000.w92;
import p000.xl0;
import p000.ym4;
import p000.yn4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public static /* synthetic */ h95 lambda$getComponents$0(mj3 mj3Var, mj3 mj3Var2, mj3 mj3Var3, mj3 mj3Var4, mj3 mj3Var5, e50 e50Var) {
        return new h95((C0618a) e50Var.get(C0618a.class), e50Var.mo3312e(kz1.class), e50Var.mo3312e(kg1.class), (Executor) e50Var.mo3310c(mj3Var), (Executor) e50Var.mo3310c(mj3Var2), (Executor) e50Var.mo3310c(mj3Var3), (ScheduledExecutorService) e50Var.mo3310c(mj3Var4), (Executor) e50Var.mo3310c(mj3Var5));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        mj3 mj3Var = new mj3(InterfaceC2966wm.class, Executor.class);
        mj3 mj3Var2 = new mj3(InterfaceC2881up.class, Executor.class);
        mj3 mj3Var3 = new mj3(k72.class, Executor.class);
        mj3 mj3Var4 = new mj3(k72.class, ScheduledExecutorService.class);
        mj3 mj3Var5 = new mj3(yn4.class, Executor.class);
        o40 o40Var = new o40(h95.class, new Class[]{my1.class});
        o40Var.m7957a(xl0.m11348c(C0618a.class));
        o40Var.m7957a(new xl0(1, 1, kg1.class));
        int i = 0;
        o40Var.m7957a(new xl0(mj3Var, 1, 0));
        o40Var.m7957a(new xl0(mj3Var2, 1, 0));
        o40Var.m7957a(new xl0(mj3Var3, 1, 0));
        o40Var.m7957a(new xl0(mj3Var4, 1, 0));
        o40Var.m7957a(new xl0(mj3Var5, 1, 0));
        o40Var.m7957a(xl0.m11346a(kz1.class));
        w92 w92Var = new w92();
        w92Var.f18165b = mj3Var;
        w92Var.f18166c = mj3Var2;
        w92Var.f18167d = mj3Var3;
        w92Var.f18168e = mj3Var4;
        w92Var.f18169f = mj3Var5;
        o40Var.f11589f = w92Var;
        p40 p40VarM7958b = o40Var.m7958b();
        jg1 jg1Var = new jg1(i);
        o40 o40VarM8734b = p40.m8734b(jg1.class);
        o40VarM8734b.f11588e = 1;
        o40VarM8734b.f11589f = new n40(jg1Var, i);
        return Arrays.asList(p40VarM7958b, o40VarM8734b.m7958b(), ym4.m11693h("fire-auth", "24.2.0"));
    }
}
