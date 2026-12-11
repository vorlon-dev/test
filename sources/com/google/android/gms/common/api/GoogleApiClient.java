package com.google.android.gms.common.api;

import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p000.j55;
import p000.n60;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class GoogleApiClient {

    /* JADX INFO: renamed from: a */
    public static final Set f2416a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: a */
    public abstract Looper mo1815a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo1816b();

    public abstract n60 blockingConnect();

    /* JADX INFO: renamed from: c */
    public boolean mo1817c(j55 j55Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void connect();

    /* JADX INFO: renamed from: d */
    public void mo1818d() {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();
}
