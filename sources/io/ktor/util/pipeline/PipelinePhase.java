package io.ktor.util.pipeline;

import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PipelinePhase {
    private final String name;

    public PipelinePhase(String str) {
        str.getClass();
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }

    public String toString() {
        return vc4.m10665r(new StringBuilder("Phase('"), this.name, "')");
    }
}
