package com.google.firebase.firestore;

import android.content.Context;
import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.firestore.remote.FirebaseClientGrpcMetadataProvider;
import java.util.Arrays;
import java.util.List;
import p000.e50;
import p000.gu0;
import p000.jk0;
import p000.kz1;
import p000.lg1;
import p000.my1;
import p000.o40;
import p000.p40;
import p000.x11;
import p000.xl0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirestoreMultiDbComponent lambda$getComponents$0(e50 e50Var) {
        return new FirestoreMultiDbComponent((Context) e50Var.get(Context.class), (C0618a) e50Var.get(C0618a.class), e50Var.mo3314g(my1.class), e50Var.mo3314g(kz1.class), new FirebaseClientGrpcMetadataProvider(e50Var.mo3312e(jk0.class), e50Var.mo3312e(lg1.class), (x11) e50Var.get(x11.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        o40 o40VarM8734b = p40.m8734b(FirestoreMultiDbComponent.class);
        o40VarM8734b.f11584a = LIBRARY_NAME;
        o40VarM8734b.m7957a(xl0.m11348c(C0618a.class));
        o40VarM8734b.m7957a(xl0.m11348c(Context.class));
        o40VarM8734b.m7957a(xl0.m11346a(lg1.class));
        o40VarM8734b.m7957a(xl0.m11346a(jk0.class));
        o40VarM8734b.m7957a(new xl0(0, 2, my1.class));
        o40VarM8734b.m7957a(new xl0(0, 2, kz1.class));
        o40VarM8734b.m7957a(new xl0(0, 0, x11.class));
        o40VarM8734b.f11589f = new gu0(18);
        return Arrays.asList(o40VarM8734b.m7958b(), ym4.m11693h(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
