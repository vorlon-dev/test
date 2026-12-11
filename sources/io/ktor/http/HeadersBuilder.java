package io.ktor.http;

import io.ktor.util.StringValuesBuilderImpl;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HeadersBuilder extends StringValuesBuilderImpl {
    public /* synthetic */ HeadersBuilder(int i, int i2, si0 si0Var) {
        this((i2 & 1) != 0 ? 8 : i);
    }

    @Override // io.ktor.util.StringValuesBuilderImpl, io.ktor.util.StringValuesBuilder
    public Headers build() {
        return new HeadersImpl(getValues());
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    public void validateName(String str) {
        str.getClass();
        super.validateName(str);
        HttpHeaders.INSTANCE.checkHeaderName(str);
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    public void validateValue(String str) {
        str.getClass();
        super.validateValue(str);
        HttpHeaders.INSTANCE.checkHeaderValue(str);
    }

    public HeadersBuilder(int i) {
        super(true, i);
    }

    public HeadersBuilder() {
        this(0, 1, null);
    }
}
