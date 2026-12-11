package com.google.firebase.installations;

import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p000.InterfaceC2881up;
import p000.InterfaceC2966wm;
import p000.e50;
import p000.gu0;
import p000.jg1;
import p000.kg1;
import p000.l11;
import p000.m11;
import p000.mj3;
import p000.n40;
import p000.o40;
import p000.p40;
import p000.uw3;
import p000.xl0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static m11 lambda$getComponents$0(e50 e50Var) {
        return new l11((C0618a) e50Var.get(C0618a.class), e50Var.mo3312e(kg1.class), (ExecutorService) e50Var.mo3310c(new mj3(InterfaceC2966wm.class, ExecutorService.class)), new uw3((Executor) e50Var.mo3310c(new mj3(InterfaceC2881up.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        o40 o40VarM8734b = p40.m8734b(m11.class);
        o40VarM8734b.f11584a = LIBRARY_NAME;
        o40VarM8734b.m7957a(xl0.m11348c(C0618a.class));
        o40VarM8734b.m7957a(xl0.m11346a(kg1.class));
        int i = 0;
        o40VarM8734b.m7957a(new xl0(new mj3(InterfaceC2966wm.class, ExecutorService.class), 1, 0));
        o40VarM8734b.m7957a(new xl0(new mj3(InterfaceC2881up.class, Executor.class), 1, 0));
        o40VarM8734b.f11589f = new gu0(12);
        p40 p40VarM7958b = o40VarM8734b.m7958b();
        jg1 jg1Var = new jg1(i);
        o40 o40VarM8734b2 = p40.m8734b(jg1.class);
        o40VarM8734b2.f11588e = 1;
        o40VarM8734b2.f11589f = new n40(jg1Var, i);
        return Arrays.asList(p40VarM7958b, o40VarM8734b2.m7958b(), ym4.m11693h(LIBRARY_NAME, "19.1.2"));
    }
}
