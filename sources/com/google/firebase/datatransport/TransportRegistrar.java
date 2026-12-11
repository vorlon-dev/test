package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p000.C2383ju;
import p000.a34;
import p000.bl4;
import p000.e50;
import p000.l62;
import p000.mj3;
import p000.o40;
import p000.p40;
import p000.wk4;
import p000.xl0;
import p000.yk4;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ yk4 lambda$getComponents$0(e50 e50Var) {
        bl4.m1522b((Context) e50Var.get(Context.class));
        return bl4.m1521a().m1523c(C2383ju.f8701f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ yk4 lambda$getComponents$1(e50 e50Var) {
        bl4.m1522b((Context) e50Var.get(Context.class));
        return bl4.m1521a().m1523c(C2383ju.f8701f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ yk4 lambda$getComponents$2(e50 e50Var) {
        bl4.m1522b((Context) e50Var.get(Context.class));
        return bl4.m1521a().m1523c(C2383ju.f8700e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        o40 o40VarM8734b = p40.m8734b(yk4.class);
        o40VarM8734b.f11584a = LIBRARY_NAME;
        o40VarM8734b.m7957a(xl0.m11348c(Context.class));
        o40VarM8734b.f11589f = new a34(4);
        p40 p40VarM7958b = o40VarM8734b.m7958b();
        o40 o40VarM8733a = p40.m8733a(new mj3(l62.class, yk4.class));
        o40VarM8733a.m7957a(xl0.m11348c(Context.class));
        o40VarM8733a.f11589f = new a34(5);
        p40 p40VarM7958b2 = o40VarM8733a.m7958b();
        o40 o40VarM8733a2 = p40.m8733a(new mj3(wk4.class, yk4.class));
        o40VarM8733a2.m7957a(xl0.m11348c(Context.class));
        o40VarM8733a2.f11589f = new a34(6);
        return Arrays.asList(p40VarM7958b, p40VarM7958b2, o40VarM8733a2.m7958b(), ym4.m11693h(LIBRARY_NAME, "19.0.0"));
    }
}
