package com.google.firebase.concurrent;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p000.InterfaceC2881up;
import p000.InterfaceC2966wm;
import p000.ff0;
import p000.gu0;
import p000.i50;
import p000.k72;
import p000.mj3;
import p000.nz1;
import p000.o40;
import p000.p40;
import p000.pl0;
import p000.ve0;
import p000.x52;
import p000.yn4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    public static final x52 f2692a = new x52(new i50(1));

    /* JADX INFO: renamed from: b */
    public static final x52 f2693b = new x52(new i50(2));

    /* JADX INFO: renamed from: c */
    public static final x52 f2694c = new x52(new i50(3));

    /* JADX INFO: renamed from: d */
    public static final x52 f2695d = new x52(new i50(4));

    /* JADX INFO: renamed from: a */
    public static pl0 m2249a() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return new pl0(Executors.newFixedThreadPool(4, new ve0("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) f2695d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        mj3 mj3Var = new mj3(InterfaceC2966wm.class, ScheduledExecutorService.class);
        mj3[] mj3VarArr = {new mj3(InterfaceC2966wm.class, ExecutorService.class), new mj3(InterfaceC2966wm.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(mj3Var);
        for (mj3 mj3Var2 : mj3VarArr) {
            nz1.m7907f(mj3Var2, "Null interface");
        }
        Collections.addAll(hashSet, mj3VarArr);
        p40 p40Var = new p40(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new ff0(28), hashSet3);
        mj3 mj3Var3 = new mj3(InterfaceC2881up.class, ScheduledExecutorService.class);
        mj3[] mj3VarArr2 = {new mj3(InterfaceC2881up.class, ExecutorService.class), new mj3(InterfaceC2881up.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(mj3Var3);
        for (mj3 mj3Var4 : mj3VarArr2) {
            nz1.m7907f(mj3Var4, "Null interface");
        }
        Collections.addAll(hashSet4, mj3VarArr2);
        p40 p40Var2 = new p40(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new ff0(29), hashSet6);
        mj3 mj3Var5 = new mj3(k72.class, ScheduledExecutorService.class);
        mj3[] mj3VarArr3 = {new mj3(k72.class, ExecutorService.class), new mj3(k72.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(mj3Var5);
        for (mj3 mj3Var6 : mj3VarArr3) {
            nz1.m7907f(mj3Var6, "Null interface");
        }
        Collections.addAll(hashSet7, mj3VarArr3);
        p40 p40Var3 = new p40(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new gu0(0), hashSet9);
        o40 o40VarM8733a = p40.m8733a(new mj3(yn4.class, Executor.class));
        o40VarM8733a.f11589f = new gu0(1);
        return Arrays.asList(p40Var, p40Var2, p40Var3, o40VarM8733a.m7958b());
    }
}
