package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.AbstractOptions;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p000.i10;
import p000.j10;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractOptions<T extends AbstractOptions<T>> {
    private final InternalOptions options;

    public AbstractOptions(InternalOptions internalOptions) {
        internalOptions.getClass();
        this.options = internalOptions;
    }

    public final T adding(AbstractOptions<?> abstractOptions) {
        abstractOptions.getClass();
        return (T) self$com_google_firebase_firebase_firestore(this.options.adding$com_google_firebase_firebase_firestore(abstractOptions.options));
    }

    public final InternalOptions getOptions$com_google_firebase_firebase_firestore() {
        return this.options;
    }

    public abstract T self$com_google_firebase_firebase_firestore(InternalOptions internalOptions);

    public final T with(String str, String... strArr) {
        str.getClass();
        strArr.getClass();
        InternalOptions internalOptions = this.options;
        List listM4763p0 = i10.m4763p0(Arrays.copyOf(strArr, strArr.length));
        ArrayList arrayList = new ArrayList(j10.m6215t0(listM4763p0, 10));
        Iterator it = listM4763p0.iterator();
        while (it.hasNext()) {
            arrayList.add(Values.encodeValue((String) it.next()));
        }
        return (T) self$com_google_firebase_firebase_firestore(internalOptions.with$com_google_firebase_firebase_firestore(str, arrayList));
    }

    public final T with$com_google_firebase_firebase_firestore(String str, InternalOptions internalOptions) {
        str.getClass();
        internalOptions.getClass();
        return (T) self$com_google_firebase_firebase_firestore(this.options.with$com_google_firebase_firebase_firestore(str, internalOptions));
    }

    public final T with(String str, Value value) {
        str.getClass();
        value.getClass();
        return (T) self$com_google_firebase_firebase_firestore(this.options.with$com_google_firebase_firebase_firestore(str, value));
    }

    public final T with(String str, AbstractOptions<?> abstractOptions) {
        str.getClass();
        abstractOptions.getClass();
        return (T) self$com_google_firebase_firebase_firestore(this.options.with$com_google_firebase_firebase_firestore(str, abstractOptions.options));
    }

    public final T with(String str, String str2) {
        str.getClass();
        str2.getClass();
        return (T) with(str, Values.encodeValue(str2));
    }

    public final T with(String str, boolean z) {
        str.getClass();
        return (T) with(str, Values.encodeValue(z));
    }

    public final T with(String str, long j) {
        str.getClass();
        return (T) with(str, Values.encodeValue(j));
    }

    public final T with(String str, double d) {
        str.getClass();
        return (T) with(str, Values.encodeValue(d));
    }

    public final T with(String str, Field field) {
        str.getClass();
        field.getClass();
        return (T) with(str, field.toProto$com_google_firebase_firebase_firestore());
    }

    public final T with(String str, RawOptions rawOptions) {
        str.getClass();
        rawOptions.getClass();
        return (T) with$com_google_firebase_firebase_firestore(str, rawOptions.getOptions$com_google_firebase_firebase_firestore());
    }
}
