package com.google.firebase.messaging;

import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p000.e50;
import p000.i84;
import p000.jk0;
import p000.lg1;
import p000.m11;
import p000.mj3;
import p000.o11;
import p000.o40;
import p000.p40;
import p000.wk4;
import p000.xh2;
import p000.xl0;
import p000.yi0;
import p000.yk4;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(mj3 mj3Var, e50 e50Var) {
        C0618a c0618a = (C0618a) e50Var.get(C0618a.class);
        if (e50Var.get(o11.class) == null) {
            return new FirebaseMessaging(c0618a, e50Var.mo3312e(jk0.class), e50Var.mo3312e(lg1.class), (m11) e50Var.get(m11.class), e50Var.mo3309b(mj3Var), (i84) e50Var.get(i84.class));
        }
        xh2.m11303i();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        mj3 mj3Var = new mj3(wk4.class, yk4.class);
        o40 o40VarM8734b = p40.m8734b(FirebaseMessaging.class);
        o40VarM8734b.f11584a = LIBRARY_NAME;
        o40VarM8734b.m7957a(xl0.m11348c(C0618a.class));
        o40VarM8734b.m7957a(new xl0(0, 0, o11.class));
        o40VarM8734b.m7957a(xl0.m11346a(jk0.class));
        o40VarM8734b.m7957a(xl0.m11346a(lg1.class));
        o40VarM8734b.m7957a(xl0.m11348c(m11.class));
        o40VarM8734b.m7957a(new xl0(mj3Var, 0, 1));
        o40VarM8734b.m7957a(xl0.m11348c(i84.class));
        o40VarM8734b.f11589f = new yi0(mj3Var, 1);
        o40VarM8734b.m7959c(1);
        return Arrays.asList(o40VarM8734b.m7958b(), ym4.m11693h(LIBRARY_NAME, "25.1.3"));
    }
}
