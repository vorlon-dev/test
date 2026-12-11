package com.google.firebase.firestore.util;

import java.util.Locale;
import p000.C0522cg;
import p000.a73;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class Preconditions {
    public static void checkArgument(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static <T> T checkNotNull(T t, String str, Object... objArr) {
        if (t != null) {
            return t;
        }
        C0522cg.m1954n(String.format(Locale.US, str, objArr));
        return null;
    }

    public static void checkState(boolean z) {
        if (z) {
            return;
        }
        a73.m192c();
    }

    public static void checkState(boolean z, String str) {
        if (z) {
            return;
        }
        C0522cg.m1953m(str);
    }

    public static <T> T checkNotNull(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }
}
