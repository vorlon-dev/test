package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import p000.InterfaceC2881up;
import p000.InterfaceC2966wm;
import p000.ha0;
import p000.i10;
import p000.jc4;
import p000.jg1;
import p000.k72;
import p000.mj3;
import p000.o40;
import p000.p40;
import p000.sn5;
import p000.xl0;
import p000.xp0;
import p000.yn4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        o40 o40VarM8733a = p40.m8733a(new mj3(InterfaceC2966wm.class, ha0.class));
        o40VarM8733a.m7957a(new xl0(new mj3(InterfaceC2966wm.class, Executor.class), 1, 0));
        o40VarM8733a.f11589f = xp0.f19104c;
        p40 p40VarM7958b = o40VarM8733a.m7958b();
        o40 o40VarM8733a2 = p40.m8733a(new mj3(k72.class, ha0.class));
        o40VarM8733a2.m7957a(new xl0(new mj3(k72.class, Executor.class), 1, 0));
        o40VarM8733a2.f11589f = jg1.f8424c;
        p40 p40VarM7958b2 = o40VarM8733a2.m7958b();
        o40 o40VarM8733a3 = p40.m8733a(new mj3(InterfaceC2881up.class, ha0.class));
        o40VarM8733a3.m7957a(new xl0(new mj3(InterfaceC2881up.class, Executor.class), 1, 0));
        o40VarM8733a3.f11589f = jc4.f8333c;
        p40 p40VarM7958b3 = o40VarM8733a3.m7958b();
        o40 o40VarM8733a4 = p40.m8733a(new mj3(yn4.class, ha0.class));
        o40VarM8733a4.m7957a(new xl0(new mj3(yn4.class, Executor.class), 1, 0));
        o40VarM8733a4.f11589f = sn5.f15606c;
        return i10.m4763p0(p40VarM7958b, p40VarM7958b2, p40VarM7958b3, o40VarM8733a4.m7958b());
    }
}
