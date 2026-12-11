package io.ktor.utils.p007io;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.utils.io.ByteChannelScanner", m6770f = "ByteChannelScanner.kt", m6771l = {FirestoreIndexValueWriter.INDEX_TYPE_VECTOR, FirestoreIndexValueWriter.INDEX_TYPE_MAP, 58, 70}, m6772m = "findNext$ktor_io")
public final class ByteChannelScanner$findNext$1 extends z80 {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ByteChannelScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelScanner$findNext$1(ByteChannelScanner byteChannelScanner, Continuation<? super ByteChannelScanner$findNext$1> continuation) {
        super(continuation);
        this.this$0 = byteChannelScanner;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.findNext$ktor_io(false, this);
    }
}
