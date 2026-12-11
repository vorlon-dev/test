package com.google.firebase.firestore.pipeline;

import com.google.firestore.p005v1.Function;
import com.google.firestore.p005v1.Value;
import kotlin.Unit;
import p000.C2989x6;
import p000.ba1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class FunctionExpression$toProto$1 extends C2989x6 implements ba1 {
    public FunctionExpression$toProto$1(Object obj) {
        super(2, obj, Function.Builder.class, "putOptions", "putOptions(Ljava/lang/String;Lcom/google/firestore/v1/Value;)Lcom/google/firestore/v1/Function$Builder;", 8);
    }

    @Override // p000.ba1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (Value) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Value value) {
        ((Function.Builder) this.receiver).putOptions(str, value);
    }
}
