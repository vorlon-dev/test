package io.ktor.http.content;

import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.ca1;
import p000.la1;
import p000.nz1;
import p000.y21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MultipartKt$sam$kotlinx_coroutines_flow_FlowCollector$0 implements y21, la1 {
    private final /* synthetic */ ba1 function;

    public MultipartKt$sam$kotlinx_coroutines_flow_FlowCollector$0(ba1 ba1Var) {
        ba1Var.getClass();
        this.function = ba1Var;
    }

    @Override // p000.y21
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return this.function.invoke(obj, continuation);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof y21) && (obj instanceof la1)) {
            return nz1.m7903b(getFunctionDelegate(), ((la1) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000.la1
    public final ca1 getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
