package io.ktor.http.cio.internals;

import p000.ba0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MutableRange {
    private int end;
    private int start;

    public MutableRange(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(start=");
        sb.append(this.start);
        sb.append(", end=");
        return ba0.m1378q(sb, this.end, ')');
    }
}
