package com.google.firebase.firestore.pipeline;

import com.google.firestore.p005v1.ArrayValue;
import com.google.firestore.p005v1.MapValue;
import com.google.firestore.p005v1.Value;
import java.util.Map;
import p000.ba1;
import p000.dc0;
import p000.mo4;
import p000.mr1;
import p000.nr1;
import p000.nz1;
import p000.si0;
import p000.zm3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class InternalOptions {
    public static final Companion Companion = new Companion(null);
    public static final InternalOptions EMPTY = new InternalOptions(zm3.f20622v);
    private final nr1 options;

    public InternalOptions(nr1 nr1Var) {
        nr1Var.getClass();
        this.options = nr1Var;
    }

    private final Value toValue() {
        Value valueBuild = Value.newBuilder().setMapValue(MapValue.newBuilder().putAllFields(this.options).build()).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public final InternalOptions adding$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        int i = ((zm3) this.options).f20625f + ((zm3) internalOptions.options).f20625f;
        dc0.m2970K(i, "expectedSize");
        mr1 mr1Var = new mr1(i);
        mr1Var.m7547c(this.options.entrySet());
        mr1Var.m7547c(internalOptions.options.entrySet());
        return new InternalOptions(mr1Var.m7545a(true));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InternalOptions) {
            return nz1.m7903b(this.options, ((InternalOptions) obj).options);
        }
        return false;
    }

    public final void forEach$com_google_firebase_firebase_firestore(ba1 ba1Var) {
        ba1Var.getClass();
        mo4 it = this.options.entrySet().iterator();
        it.getClass();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            key.getClass();
            Object value = entry.getValue();
            value.getClass();
            ba1Var.invoke(key, value);
        }
    }

    public int hashCode() {
        return this.options.hashCode();
    }

    public final InternalOptions with$com_google_firebase_firebase_firestore(String str, Value value) {
        str.getClass();
        value.getClass();
        int i = ((zm3) this.options).f20625f + 1;
        dc0.m2970K(i, "expectedSize");
        mr1 mr1Var = new mr1(i);
        mr1Var.m7547c(this.options.entrySet());
        mr1Var.m7546b(str, value);
        return new InternalOptions(mr1Var.m7545a(false));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalOptions of$com_google_firebase_firebase_firestore(String str, Value value) {
            str.getClass();
            value.getClass();
            return new InternalOptions(zm3.m12015f(1, new Object[]{str, value}, null));
        }

        private Companion() {
        }
    }

    public final InternalOptions with$com_google_firebase_firebase_firestore(String str, Iterable<Value> iterable) {
        str.getClass();
        iterable.getClass();
        Value valueBuild = Value.newBuilder().setArrayValue(ArrayValue.newBuilder().addAllValues(iterable).build()).build();
        valueBuild.getClass();
        return with$com_google_firebase_firebase_firestore(str, valueBuild);
    }

    public final InternalOptions with$com_google_firebase_firebase_firestore(String str, InternalOptions internalOptions) {
        str.getClass();
        internalOptions.getClass();
        return with$com_google_firebase_firebase_firestore(str, internalOptions.toValue());
    }

    public final InternalOptions with$com_google_firebase_firebase_firestore(String str, AbstractOptions<?> abstractOptions) {
        str.getClass();
        abstractOptions.getClass();
        return with$com_google_firebase_firebase_firestore(str, abstractOptions.getOptions$com_google_firebase_firebase_firestore());
    }
}
