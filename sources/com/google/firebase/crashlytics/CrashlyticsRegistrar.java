package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import p000.C2608og;
import p000.InterfaceC1430f8;
import p000.InterfaceC2881up;
import p000.InterfaceC2966wm;
import p000.h21;
import p000.j21;
import p000.k72;
import p000.lz3;
import p000.m11;
import p000.mj3;
import p000.o40;
import p000.p40;
import p000.vb0;
import p000.w01;
import p000.xl0;
import p000.y11;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f2696d = 0;

    /* JADX INFO: renamed from: a */
    public final mj3 f2697a = new mj3(InterfaceC2966wm.class, ExecutorService.class);

    /* JADX INFO: renamed from: b */
    public final mj3 f2698b = new mj3(InterfaceC2881up.class, ExecutorService.class);

    /* JADX INFO: renamed from: c */
    public final mj3 f2699c = new mj3(k72.class, ExecutorService.class);

    static {
        Map map = j21.f8123b;
        lz3 lz3Var = lz3.f10277a;
        if (map.containsKey(lz3Var)) {
            Log.d("FirebaseSessions", "Dependency " + lz3Var + " already added.");
            return;
        }
        map.put(lz3Var, new h21(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + lz3Var + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        o40 o40VarM8734b = p40.m8734b(w01.class);
        o40VarM8734b.f11584a = "fire-cls";
        o40VarM8734b.m7957a(xl0.m11348c(C0618a.class));
        o40VarM8734b.m7957a(xl0.m11348c(m11.class));
        o40VarM8734b.m7957a(new xl0(this.f2697a, 1, 0));
        o40VarM8734b.m7957a(new xl0(this.f2698b, 1, 0));
        o40VarM8734b.m7957a(new xl0(this.f2699c, 1, 0));
        o40VarM8734b.m7957a(new xl0(0, 2, vb0.class));
        o40VarM8734b.m7957a(new xl0(0, 2, InterfaceC1430f8.class));
        o40VarM8734b.m7957a(new xl0(0, 2, y11.class));
        o40VarM8734b.f11589f = new C2608og(this, 6);
        o40VarM8734b.m7959c(2);
        return Arrays.asList(o40VarM8734b.m7958b(), ym4.m11693h("fire-cls", "20.1.1"));
    }
}
