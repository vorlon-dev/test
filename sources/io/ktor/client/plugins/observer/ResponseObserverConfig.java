package io.ktor.client.plugins.observer;

import io.ktor.utils.p007io.KtorDsl;
import p000.ba1;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class ResponseObserverConfig {
    private n91 filter;
    private ba1 responseHandler = new ResponseObserverConfig$responseHandler$1(null);

    public final void filter(n91 n91Var) {
        n91Var.getClass();
        this.filter = n91Var;
    }

    public final n91 getFilter$ktor_client_core() {
        return this.filter;
    }

    public final ba1 getResponseHandler$ktor_client_core() {
        return this.responseHandler;
    }

    public final void onResponse(ba1 ba1Var) {
        ba1Var.getClass();
        this.responseHandler = ba1Var;
    }

    public final void setFilter$ktor_client_core(n91 n91Var) {
        this.filter = n91Var;
    }

    public final void setResponseHandler$ktor_client_core(ba1 ba1Var) {
        ba1Var.getClass();
        this.responseHandler = ba1Var;
    }
}
