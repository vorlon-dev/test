package io.ktor.websocket;

import io.ktor.util.internal.ExceptionUtilsJvmKt;
import p000.x90;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtocolViolationException extends Exception implements x90 {
    private final String violation;

    public ProtocolViolationException(String str) {
        str.getClass();
        this.violation = str;
    }

    @Override // p000.x90
    public ProtocolViolationException createCopy() {
        ProtocolViolationException protocolViolationException = new ProtocolViolationException(this.violation);
        ExceptionUtilsJvmKt.initCauseBridge(protocolViolationException, this);
        return protocolViolationException;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Received illegal frame: " + this.violation;
    }

    public final String getViolation() {
        return this.violation;
    }
}
