package io.ktor.serialization.kotlinx;

import io.ktor.serialization.WebsocketContentConverter;
import io.ktor.serialization.WebsocketConverterNotFoundException;
import io.ktor.serialization.WebsocketDeserializeException;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.Frame;
import io.ktor.websocket.FrameCommonKt;
import java.nio.charset.Charset;
import kotlin.coroutines.Continuation;
import p000.a34;
import p000.b74;
import p000.f22;
import p000.ff0;
import p000.fx3;
import p000.qg1;
import p000.r42;
import p000.zw3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinxWebsocketSerializationConverter implements WebsocketContentConverter {
    private final zw3 format;

    public KotlinxWebsocketSerializationConverter(zw3 zw3Var) {
        zw3Var.getClass();
        this.format = zw3Var;
        if (zw3Var instanceof b74) {
            return;
        }
        a34.m136i(zw3Var, " is not supported.", "Only binary and string formats are supported, ");
        throw null;
    }

    private final Frame serializeContent(r42 r42Var, zw3 zw3Var, Object obj) {
        if (!(zw3Var instanceof b74)) {
            ff0.m3611f(zw3Var, "Unsupported format ");
            return null;
        }
        r42Var.getClass();
        return new Frame.Text(((f22) ((b74) zw3Var)).m3517b(r42Var, obj));
    }

    @Override // io.ktor.serialization.WebsocketContentConverter
    public Object deserialize(Charset charset, TypeInfo typeInfo, Frame frame, Continuation<Object> continuation) throws WebsocketDeserializeException, WebsocketConverterNotFoundException {
        if (!isApplicable(frame)) {
            throw new WebsocketConverterNotFoundException("Unsupported frame " + frame.getFrameType().name(), null, 2, null);
        }
        r42 r42VarSerializerForTypeInfo = SerializerLookupKt.serializerForTypeInfo(((f22) this.format).f4745b, typeInfo);
        zw3 zw3Var = this.format;
        if (!(zw3Var instanceof b74)) {
            qg1.m9209q(this.format, "Unsupported format ");
            return null;
        }
        if (frame instanceof Frame.Text) {
            return ((f22) ((b74) zw3Var)).m3516a(r42VarSerializerForTypeInfo, FrameCommonKt.readText((Frame.Text) frame));
        }
        StringBuilder sb = new StringBuilder("Unsupported format ");
        sb.append(this.format);
        String strName = frame.getFrameType().name();
        sb.append(" for ");
        sb.append(strName);
        throw new WebsocketDeserializeException(sb.toString(), null, frame, 2, null);
    }

    @Override // io.ktor.serialization.WebsocketContentConverter
    public boolean isApplicable(Frame frame) {
        frame.getClass();
        return (frame instanceof Frame.Text) || (frame instanceof Frame.Binary);
    }

    @Override // io.ktor.serialization.WebsocketContentConverter
    public Object serialize(Charset charset, TypeInfo typeInfo, Object obj, Continuation<? super Frame> continuation) {
        r42 r42VarGuessSerializer;
        try {
            r42VarGuessSerializer = SerializerLookupKt.serializerForTypeInfo(((f22) this.format).f4745b, typeInfo);
        } catch (fx3 unused) {
            r42VarGuessSerializer = SerializerLookupKt.guessSerializer(obj, ((f22) this.format).f4745b);
        }
        return serializeContent(r42VarGuessSerializer, this.format, obj);
    }
}
