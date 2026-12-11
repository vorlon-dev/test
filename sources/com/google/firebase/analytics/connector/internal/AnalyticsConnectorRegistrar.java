package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p000.C1470g8;
import p000.InterfaceC1430f8;
import p000.c65;
import p000.ct0;
import p000.dl4;
import p000.e50;
import p000.i84;
import p000.lh0;
import p000.o40;
import p000.p40;
import p000.qp5;
import p000.wm0;
import p000.xl0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static InterfaceC1430f8 lambda$getComponents$0(e50 e50Var) {
        C0618a c0618a = (C0618a) e50Var.get(C0618a.class);
        Context context = (Context) e50Var.get(Context.class);
        i84 i84Var = (i84) e50Var.get(i84.class);
        lh0.m7228k(c0618a);
        lh0.m7228k(context);
        lh0.m7228k(i84Var);
        lh0.m7228k(context.getApplicationContext());
        if (C1470g8.f5678c == null) {
            synchronized (C1470g8.class) {
                try {
                    if (C1470g8.f5678c == null) {
                        Bundle bundle = new Bundle(1);
                        if ("[DEFAULT]".equals(c0618a.getName())) {
                            ((ct0) i84Var).m2788b(wm0.f18455d, c65.f2068a);
                            bundle.putBoolean("dataCollectionDefaultEnabled", c0618a.m2205k());
                        }
                        C1470g8.f5678c = new C1470g8(qp5.m9312c(context, bundle).f14312b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return C1470g8.f5678c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        o40 o40VarM8734b = p40.m8734b(InterfaceC1430f8.class);
        o40VarM8734b.m7957a(xl0.m11348c(C0618a.class));
        o40VarM8734b.m7957a(xl0.m11348c(Context.class));
        o40VarM8734b.m7957a(xl0.m11348c(i84.class));
        o40VarM8734b.f11589f = dl4.f3788b;
        o40VarM8734b.m7959c(2);
        return Arrays.asList(o40VarM8734b.m7958b(), ym4.m11693h("fire-analytics", "23.2.0"));
    }
}
