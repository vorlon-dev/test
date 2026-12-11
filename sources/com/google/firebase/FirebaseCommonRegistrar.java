package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p000.C2473ll;
import p000.InterfaceC2966wm;
import p000.aj0;
import p000.ff0;
import p000.gu0;
import p000.j52;
import p000.jg1;
import p000.jk0;
import p000.kg1;
import p000.lg1;
import p000.mj3;
import p000.o40;
import p000.p40;
import p000.xl0;
import p000.yi0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: renamed from: a */
    public static String m2194a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        o40 o40VarM8734b = p40.m8734b(jk0.class);
        o40VarM8734b.m7957a(new xl0(2, 0, C2473ll.class));
        o40VarM8734b.f11589f = new ff0(17);
        arrayList.add(o40VarM8734b.m7958b());
        mj3 mj3Var = new mj3(InterfaceC2966wm.class, Executor.class);
        o40 o40Var = new o40(aj0.class, new Class[]{kg1.class, lg1.class});
        o40Var.m7957a(xl0.m11348c(Context.class));
        o40Var.m7957a(xl0.m11348c(C0618a.class));
        o40Var.m7957a(new xl0(2, 0, jg1.class));
        o40Var.m7957a(new xl0(1, 1, jk0.class));
        o40Var.m7957a(new xl0(mj3Var, 1, 0));
        o40Var.f11589f = new yi0(mj3Var, 0);
        arrayList.add(o40Var.m7958b());
        arrayList.add(ym4.m11693h("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(ym4.m11693h("fire-core", "22.2.1"));
        arrayList.add(ym4.m11693h("device-name", m2194a(Build.PRODUCT)));
        arrayList.add(ym4.m11693h("device-model", m2194a(Build.DEVICE)));
        arrayList.add(ym4.m11693h("device-brand", m2194a(Build.BRAND)));
        arrayList.add(ym4.m11699n("android-target-sdk", new gu0(7)));
        arrayList.add(ym4.m11699n("android-min-sdk", new gu0(8)));
        arrayList.add(ym4.m11699n("android-platform", new gu0(9)));
        arrayList.add(ym4.m11699n("android-installer", new gu0(10)));
        try {
            j52.f8187b.getClass();
            str = "2.4.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(ym4.m11693h("kotlin", str));
        }
        return arrayList;
    }
}
