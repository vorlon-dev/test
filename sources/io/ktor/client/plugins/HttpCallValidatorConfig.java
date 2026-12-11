package io.ktor.client.plugins;

import io.ktor.utils.p007io.KtorDsl;
import java.util.ArrayList;
import java.util.List;
import p000.ba1;
import p000.da1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class HttpCallValidatorConfig {
    private final List<ba1> responseValidators = new ArrayList();
    private final List<HandlerWrapper> responseExceptionHandlers = new ArrayList();
    private boolean expectSuccess = true;

    public final boolean getExpectSuccess$ktor_client_core() {
        return this.expectSuccess;
    }

    public final List<HandlerWrapper> getResponseExceptionHandlers$ktor_client_core() {
        return this.responseExceptionHandlers;
    }

    public final List<ba1> getResponseValidators$ktor_client_core() {
        return this.responseValidators;
    }

    public final void handleResponseException(da1 da1Var) {
        da1Var.getClass();
        this.responseExceptionHandlers.add(new RequestExceptionHandlerWrapper(da1Var));
    }

    public final void handleResponseExceptionWithRequest(da1 da1Var) {
        da1Var.getClass();
        this.responseExceptionHandlers.add(new RequestExceptionHandlerWrapper(da1Var));
    }

    public final void setExpectSuccess$ktor_client_core(boolean z) {
        this.expectSuccess = z;
    }

    public final void validateResponse(ba1 ba1Var) {
        ba1Var.getClass();
        this.responseValidators.add(ba1Var);
    }
}
