package io.ktor.websocket.serialization;

import io.ktor.serialization.WebsocketContentConverter;
import io.ktor.serialization.WebsocketDeserializeException;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.InternalAPI;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketSession;
import java.nio.charset.Charset;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.fm3;
import p000.kh0;
import p000.nz1;
import p000.pl3;
import p000.s42;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebsocketChannelSerializationKt {

    /* JADX INFO: renamed from: io.ktor.websocket.serialization.WebsocketChannelSerializationKt$receiveDeserializedBase$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.serialization.WebsocketChannelSerializationKt", m6770f = "WebsocketChannelSerialization.kt", m6771l = {108, 117}, m6772m = "receiveDeserializedBase")
    public static final class C21232 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21232(Continuation<? super C21232> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebsocketChannelSerializationKt.receiveDeserializedBase(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.serialization.WebsocketChannelSerializationKt$sendSerializedBase$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.serialization.WebsocketChannelSerializationKt", m6770f = "WebsocketChannelSerialization.kt", m6771l = {57, 62}, m6772m = "sendSerializedBase")
    public static final class C21242 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21242(Continuation<? super C21242> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebsocketChannelSerializationKt.sendSerializedBase(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00ae, please report this as an issue */
    @InternalAPI
    public static final Object receiveDeserializedBase(WebSocketSession webSocketSession, TypeInfo typeInfo, WebsocketContentConverter websocketContentConverter, Charset charset, Continuation<Object> continuation) throws WebsocketDeserializeException {
        C21232 c21232;
        TypeInfo typeInfo2;
        WebsocketContentConverter websocketContentConverter2;
        Charset charset2;
        TypeInfo typeInfo3;
        Frame frame;
        s42 kotlinType;
        if (continuation instanceof C21232) {
            c21232 = (C21232) continuation;
            int i = c21232.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c21232.label = i - Integer.MIN_VALUE;
            } else {
                c21232 = new C21232(continuation);
            }
        } else {
            c21232 = new C21232(continuation);
        }
        Object objReceive = c21232.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c21232.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objReceive);
            pl3 incoming = webSocketSession.getIncoming();
            typeInfo2 = typeInfo;
            c21232.L$0 = typeInfo2;
            websocketContentConverter2 = websocketContentConverter;
            c21232.L$1 = websocketContentConverter2;
            charset2 = charset;
            c21232.L$2 = charset2;
            c21232.label = 1;
            objReceive = incoming.receive(c21232);
            if (objReceive != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            Charset charset3 = (Charset) c21232.L$2;
            websocketContentConverter2 = (WebsocketContentConverter) c21232.L$1;
            TypeInfo typeInfo4 = (TypeInfo) c21232.L$0;
            AbstractC2425a.m6890b(objReceive);
            charset2 = charset3;
            typeInfo2 = typeInfo4;
        } else {
            if (i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Frame frame2 = (Frame) c21232.L$1;
            typeInfo3 = (TypeInfo) c21232.L$0;
            AbstractC2425a.m6890b(objReceive);
            frame = frame2;
        }
        if (((C1337dz) typeInfo3.getType()).m3240g(objReceive)) {
            return objReceive;
        }
        if (objReceive == null) {
            kotlinType = typeInfo3.getKotlinType();
            if (kotlinType == null && kotlinType.mo7533a()) {
                return null;
            }
            throw new WebsocketDeserializeException("Frame has null content", null, frame, 2, null);
        }
        throw new WebsocketDeserializeException("Can't deserialize value: expected value of type " + ((C1337dz) typeInfo3.getType()).m3239f() + ", got " + fm3.m3701a(objReceive.getClass()).m3239f(), null, frame, 2, null);
        Frame frame3 = (Frame) objReceive;
        if (!websocketContentConverter2.isApplicable(frame3)) {
            throw new WebsocketDeserializeException("Converter doesn't support frame type " + frame3.getFrameType().name(), null, frame3, 2, null);
        }
        c21232.L$0 = typeInfo2;
        c21232.L$1 = frame3;
        c21232.L$2 = null;
        c21232.label = 2;
        objReceive = websocketContentConverter2.deserialize(charset2, typeInfo2, frame3, c21232);
        if (objReceive != coroutine_suspended) {
            typeInfo3 = typeInfo2;
            frame = frame3;
            if (((C1337dz) typeInfo3.getType()).m3240g(objReceive)) {
                return objReceive;
            }
            if (objReceive == null) {
                kotlinType = typeInfo3.getKotlinType();
                if (kotlinType == null) {
                }
                throw new WebsocketDeserializeException("Frame has null content", null, frame, 2, null);
            }
            throw new WebsocketDeserializeException("Can't deserialize value: expected value of type " + ((C1337dz) typeInfo3.getType()).m3239f() + ", got " + fm3.m3701a(objReceive.getClass()).m3239f(), null, frame, 2, null);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r6.send((io.ktor.websocket.Frame) r11, r0) == r1) goto L21;
     */
    @io.ktor.utils.p007io.InternalAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object sendSerializedBase(io.ktor.websocket.WebSocketSession r6, java.lang.Object r7, io.ktor.util.reflect.TypeInfo r8, io.ktor.serialization.WebsocketContentConverter r9, java.nio.charset.Charset r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.websocket.serialization.WebsocketChannelSerializationKt.C21242
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.websocket.serialization.WebsocketChannelSerializationKt$sendSerializedBase$2 r0 = (io.ktor.websocket.serialization.WebsocketChannelSerializationKt.C21242) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.serialization.WebsocketChannelSerializationKt$sendSerializedBase$2 r0 = new io.ktor.websocket.serialization.WebsocketChannelSerializationKt$sendSerializedBase$2
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.AbstractC2425a.m6890b(r11)
            goto L5a
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L33:
            java.lang.Object r6 = r0.L$0
            io.ktor.websocket.WebSocketSession r6 = (io.ktor.websocket.WebSocketSession) r6
            kotlin.AbstractC2425a.m6890b(r11)
            goto L49
        L3b:
            kotlin.AbstractC2425a.m6890b(r11)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r11 = r9.serialize(r10, r8, r7, r0)
            if (r11 != r1) goto L49
            goto L59
        L49:
            io.ktor.websocket.Frame r11 = (io.ktor.websocket.Frame) r11
            nw3 r6 = r6.getOutgoing()
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r6 = r6.send(r11, r0)
            if (r6 != r1) goto L5a
        L59:
            return r1
        L5a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.serialization.WebsocketChannelSerializationKt.sendSerializedBase(io.ktor.websocket.WebSocketSession, java.lang.Object, io.ktor.util.reflect.TypeInfo, io.ktor.serialization.WebsocketContentConverter, java.nio.charset.Charset, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @InternalAPI
    public static final <T> Object sendSerializedBase(WebSocketSession webSocketSession, Object obj, WebsocketContentConverter websocketContentConverter, Charset charset, Continuation<? super Unit> continuation) {
        nz1.m7895K();
        throw null;
    }

    @InternalAPI
    public static final <T> Object receiveDeserializedBase(WebSocketSession webSocketSession, WebsocketContentConverter websocketContentConverter, Charset charset, Continuation<Object> continuation) {
        nz1.m7895K();
        throw null;
    }
}
