package com.google.firebase.firestore.model;

import com.google.firestore.p005v1.Value;
import p000.ba1;
import p000.oa1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class Values$Enterprise$compare$1 extends oa1 implements ba1 {
    public Values$Enterprise$compare$1(Object obj) {
        super(2, obj, Values.class, "compare", "compare(Lcom/google/firestore/v1/Value;Lcom/google/firestore/v1/Value;)I", 0);
    }

    @Override // p000.ba1
    public final Integer invoke(Value value, Value value2) {
        return Integer.valueOf(Values.compare(value, value2));
    }
}
