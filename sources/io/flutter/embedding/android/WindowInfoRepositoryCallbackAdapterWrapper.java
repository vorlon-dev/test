package io.flutter.embedding.android;

import android.app.Activity;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C1455fv;
import p000.C2131iv;
import p000.C2631ow;
import p000.EnumC2805ss;
import p000.bm0;
import p000.f12;
import p000.gr3;
import p000.in0;
import p000.jr0;
import p000.kj0;
import p000.kv4;
import p000.lh0;
import p000.mf2;
import p000.n70;
import p000.pf1;
import p000.ra1;
import p000.u30;
import p000.x21;
import p000.xh2;
import p000.xp0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class WindowInfoRepositoryCallbackAdapterWrapper {
    final kv4 adapter;

    public WindowInfoRepositoryCallbackAdapterWrapper(kv4 kv4Var) {
        this.adapter = kv4Var;
    }

    public void addWindowLayoutInfoListener(Activity activity, Executor executor, n70 n70Var) {
        x21 x21VarM9486a;
        kv4 kv4Var = this.adapter;
        kv4Var.getClass();
        activity.getClass();
        executor.getClass();
        n70Var.getClass();
        bm0 bm0Var = kv4Var.f9493b;
        gr3 gr3Var = kv4Var.f9492a;
        gr3Var.getClass();
        C2631ow c2631ow = new C2631ow(gr3Var, activity, (Continuation) null, 9);
        EnumC2805ss enumC2805ss = EnumC2805ss.f15665a;
        jr0 jr0Var = jr0.f8629a;
        C1455fv c1455fv = new C1455fv(c2631ow, jr0Var, -2, enumC2805ss);
        kj0 kj0Var = in0.f7320a;
        pf1 pf1Var = mf2.f10544a;
        if (pf1Var.get(xp0.f19105d) != null) {
            xh2.m11309o(pf1Var, "Flow context cannot contain job in it. Had ");
            x21VarM9486a = null;
        } else if (!pf1Var.equals(jr0Var)) {
            x21VarM9486a = c1455fv;
            x21VarM9486a = ra1.m9486a(c1455fv, pf1Var, 0, null, 6);
        }
        x21VarM9486a = c1455fv;
        LinkedHashMap linkedHashMap = (LinkedHashMap) bm0Var.f1637c;
        x21VarM9486a.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) bm0Var.f1636b;
        reentrantLock.lock();
        try {
            if (linkedHashMap.get(n70Var) == null) {
                linkedHashMap.put(n70Var, ym4.m11704s(u30.m10266a(lh0.m7238u(executor)), null, new C2131iv(x21VarM9486a, n70Var, null, 0), 3));
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void removeWindowLayoutInfoListener(n70 n70Var) {
        kv4 kv4Var = this.adapter;
        kv4Var.getClass();
        n70Var.getClass();
        bm0 bm0Var = kv4Var.f9493b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) bm0Var.f1637c;
        ReentrantLock reentrantLock = (ReentrantLock) bm0Var.f1636b;
        reentrantLock.lock();
        try {
            f12 f12Var = (f12) linkedHashMap.get(n70Var);
            if (f12Var != null) {
                f12Var.cancel(null);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
