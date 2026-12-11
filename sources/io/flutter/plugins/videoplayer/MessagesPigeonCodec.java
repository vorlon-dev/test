package io.flutter.plugins.videoplayer;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class MessagesPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (b == -127) {
            Long l = (Long) readValue(byteBuffer);
            if (l != null) {
                return PlatformVideoFormat.Companion.ofRaw((int) l.longValue());
            }
            return null;
        }
        if (b == -126) {
            Long l2 = (Long) readValue(byteBuffer);
            if (l2 != null) {
                return PlatformPlaybackState.Companion.ofRaw((int) l2.longValue());
            }
            return null;
        }
        if (b == -125) {
            Object value = readValue(byteBuffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return InitializationEvent.Companion.fromList(list);
            }
            return null;
        }
        if (b == -124) {
            Object value2 = readValue(byteBuffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return PlaybackStateChangeEvent.Companion.fromList(list2);
            }
            return null;
        }
        if (b == -123) {
            Object value3 = readValue(byteBuffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return IsPlayingStateEvent.Companion.fromList(list3);
            }
            return null;
        }
        if (b == -122) {
            Object value4 = readValue(byteBuffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return AudioTrackChangedEvent.Companion.fromList(list4);
            }
            return null;
        }
        if (b == -121) {
            Object value5 = readValue(byteBuffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return VideoTrackChangedEvent.Companion.fromList(list5);
            }
            return null;
        }
        if (b == -120) {
            Object value6 = readValue(byteBuffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return PlatformVideoViewCreationParams.Companion.fromList(list6);
            }
            return null;
        }
        if (b == -119) {
            Object value7 = readValue(byteBuffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return CreationOptions.Companion.fromList(list7);
            }
            return null;
        }
        if (b == -118) {
            Object value8 = readValue(byteBuffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return TexturePlayerIds.Companion.fromList(list8);
            }
            return null;
        }
        if (b == -117) {
            Object value9 = readValue(byteBuffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return PlaybackState.Companion.fromList(list9);
            }
            return null;
        }
        if (b == -116) {
            Object value10 = readValue(byteBuffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return AudioTrackMessage.Companion.fromList(list10);
            }
            return null;
        }
        if (b == -115) {
            Object value11 = readValue(byteBuffer);
            List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
            if (list11 != null) {
                return ExoPlayerAudioTrackData.Companion.fromList(list11);
            }
            return null;
        }
        if (b == -114) {
            Object value12 = readValue(byteBuffer);
            List<? extends Object> list12 = value12 instanceof List ? (List) value12 : null;
            if (list12 != null) {
                return NativeAudioTrackData.Companion.fromList(list12);
            }
            return null;
        }
        if (b == -113) {
            Object value13 = readValue(byteBuffer);
            List<? extends Object> list13 = value13 instanceof List ? (List) value13 : null;
            if (list13 != null) {
                return ExoPlayerVideoTrackData.Companion.fromList(list13);
            }
            return null;
        }
        if (b != -112) {
            return super.readValueOfType(b, byteBuffer);
        }
        Object value14 = readValue(byteBuffer);
        List<? extends Object> list14 = value14 instanceof List ? (List) value14 : null;
        if (list14 != null) {
            return NativeVideoTrackData.Companion.fromList(list14);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        byteArrayOutputStream.getClass();
        if (obj instanceof PlatformVideoFormat) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_AC3);
            writeValue(byteArrayOutputStream, Long.valueOf(((PlatformVideoFormat) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformPlaybackState) {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, Long.valueOf(((PlatformPlaybackState) obj).getRaw()));
            return;
        }
        if (obj instanceof InitializationEvent) {
            byteArrayOutputStream.write(131);
            writeValue(byteArrayOutputStream, ((InitializationEvent) obj).toList());
            return;
        }
        if (obj instanceof PlaybackStateChangeEvent) {
            byteArrayOutputStream.write(132);
            writeValue(byteArrayOutputStream, ((PlaybackStateChangeEvent) obj).toList());
            return;
        }
        if (obj instanceof IsPlayingStateEvent) {
            byteArrayOutputStream.write(133);
            writeValue(byteArrayOutputStream, ((IsPlayingStateEvent) obj).toList());
            return;
        }
        if (obj instanceof AudioTrackChangedEvent) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);
            writeValue(byteArrayOutputStream, ((AudioTrackChangedEvent) obj).toList());
            return;
        }
        if (obj instanceof VideoTrackChangedEvent) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_E_AC3);
            writeValue(byteArrayOutputStream, ((VideoTrackChangedEvent) obj).toList());
            return;
        }
        if (obj instanceof PlatformVideoViewCreationParams) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS_HD);
            writeValue(byteArrayOutputStream, ((PlatformVideoViewCreationParams) obj).toList());
            return;
        }
        if (obj instanceof CreationOptions) {
            byteArrayOutputStream.write(137);
            writeValue(byteArrayOutputStream, ((CreationOptions) obj).toList());
            return;
        }
        if (obj instanceof TexturePlayerIds) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS);
            writeValue(byteArrayOutputStream, ((TexturePlayerIds) obj).toList());
            return;
        }
        if (obj instanceof PlaybackState) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS_UHD);
            writeValue(byteArrayOutputStream, ((PlaybackState) obj).toList());
            return;
        }
        if (obj instanceof AudioTrackMessage) {
            byteArrayOutputStream.write(140);
            writeValue(byteArrayOutputStream, ((AudioTrackMessage) obj).toList());
            return;
        }
        if (obj instanceof ExoPlayerAudioTrackData) {
            byteArrayOutputStream.write(141);
            writeValue(byteArrayOutputStream, ((ExoPlayerAudioTrackData) obj).toList());
            return;
        }
        if (obj instanceof NativeAudioTrackData) {
            byteArrayOutputStream.write(142);
            writeValue(byteArrayOutputStream, ((NativeAudioTrackData) obj).toList());
        } else if (obj instanceof ExoPlayerVideoTrackData) {
            byteArrayOutputStream.write(143);
            writeValue(byteArrayOutputStream, ((ExoPlayerVideoTrackData) obj).toList());
        } else if (!(obj instanceof NativeVideoTrackData)) {
            super.writeValue(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(144);
            writeValue(byteArrayOutputStream, ((NativeVideoTrackData) obj).toList());
        }
    }
}
