package io.ktor.client.statement;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.g36;
import p000.i44;
import p000.kh0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReadersKt {

    /* JADX INFO: renamed from: io.ktor.client.statement.ReadersKt$readBytes$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.ReadersKt", m6770f = "Readers.kt", m6771l = {17}, m6772m = "readBytes")
    public static final class C19371 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19371(Continuation<? super C19371> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadersKt.readBytes(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.ReadersKt$readBytes$3 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.ReadersKt", m6770f = "Readers.kt", m6771l = {FirestoreIndexValueWriter.INDEX_TYPE_VECTOR}, m6772m = "readBytes")
    public static final class C19383 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C19383(Continuation<? super C19383> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadersKt.readBytes(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.ReadersKt$readRawBytes$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.ReadersKt", m6770f = "Readers.kt", m6771l = {35}, m6772m = "readRawBytes")
    public static final class C19391 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C19391(Continuation<? super C19391> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadersKt.readRawBytes(null, this);
        }
    }

    public static final Object discardRemaining(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        Object objDiscard$default = ByteReadChannelOperationsKt.discard$default(httpResponse.getRawContent(), 0L, continuation, 1, null);
        return objDiscard$default == vz1.getCOROUTINE_SUSPENDED() ? objDiscard$default : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object readBytes(HttpResponse httpResponse, int i, Continuation<? super byte[]> continuation) {
        C19371 c19371;
        if (continuation instanceof C19371) {
            c19371 = (C19371) continuation;
            int i2 = c19371.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c19371.label = i2 - Integer.MIN_VALUE;
            } else {
                c19371 = new C19371(continuation);
            }
        } else {
            c19371 = new C19371(continuation);
        }
        C19371 c19372 = c19371;
        Object obj = c19372.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c19372.label;
        if (i3 != 0) {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byte[] bArr = (byte[]) c19372.L$0;
            AbstractC2425a.m6890b(obj);
            return bArr;
        }
        AbstractC2425a.m6890b(obj);
        byte[] bArr2 = new byte[i];
        ByteReadChannel rawContent = httpResponse.getRawContent();
        c19372.L$0 = bArr2;
        c19372.label = 1;
        return ByteReadChannelOperationsKt.readFully$default(rawContent, bArr2, 0, 0, c19372, 6, null) == coroutine_suspended ? coroutine_suspended : bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readRawBytes(HttpResponse httpResponse, Continuation<? super byte[]> continuation) throws Throwable {
        C19391 c19391;
        if (continuation instanceof C19391) {
            c19391 = (C19391) continuation;
            int i = c19391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19391.label = i - Integer.MIN_VALUE;
            } else {
                c19391 = new C19391(continuation);
            }
        } else {
            c19391 = new C19391(continuation);
        }
        Object remaining = c19391.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19391.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(remaining);
            ByteReadChannel rawContent = httpResponse.getRawContent();
            c19391.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, c19391);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(remaining);
        }
        return g36.m4028n((i44) remaining);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readBytes(HttpResponse httpResponse, Continuation<? super byte[]> continuation) throws Throwable {
        C19383 c19383;
        if (continuation instanceof C19383) {
            c19383 = (C19383) continuation;
            int i = c19383.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19383.label = i - Integer.MIN_VALUE;
            } else {
                c19383 = new C19383(continuation);
            }
        } else {
            c19383 = new C19383(continuation);
        }
        Object remaining = c19383.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19383.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(remaining);
            ByteReadChannel rawContent = httpResponse.getRawContent();
            c19383.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, c19383);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(remaining);
        }
        return g36.m4028n((i44) remaining);
    }
}
