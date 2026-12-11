package io.flutter.plugin.mouse;

import android.view.PointerIcon;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import io.flutter.embedding.engine.systemchannels.MouseCursorChannel;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class MouseCursorPlugin {
    private static HashMap<String, Integer> systemCursorConstants;
    private final MouseCursorViewDelegate mView;
    private final MouseCursorChannel mouseCursorChannel;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface MouseCursorViewDelegate {
        PointerIcon getSystemPointerIcon(int i);

        void setPointerIcon(PointerIcon pointerIcon);
    }

    public MouseCursorPlugin(MouseCursorViewDelegate mouseCursorViewDelegate, MouseCursorChannel mouseCursorChannel) {
        this.mView = mouseCursorViewDelegate;
        this.mouseCursorChannel = mouseCursorChannel;
        mouseCursorChannel.setMethodHandler(new MouseCursorChannel.MouseCursorMethodHandler() { // from class: io.flutter.plugin.mouse.MouseCursorPlugin.1
            @Override // io.flutter.embedding.engine.systemchannels.MouseCursorChannel.MouseCursorMethodHandler
            public void activateSystemCursor(String str) {
                MouseCursorPlugin.this.mView.setPointerIcon(MouseCursorPlugin.this.resolveSystemCursor(str));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointerIcon resolveSystemCursor(String str) {
        if (systemCursorConstants == null) {
            systemCursorConstants = new HashMap<String, Integer>() { // from class: io.flutter.plugin.mouse.MouseCursorPlugin.2
                private static final long serialVersionUID = 1;

                {
                    put("alias", Integer.valueOf(AnalyticsListener.EVENT_AUDIO_POSITION_ADVANCING));
                    Integer numValueOf = Integer.valueOf(AnalyticsListener.EVENT_AUDIO_DISABLED);
                    put("allScroll", numValueOf);
                    put("basic", 1000);
                    put("cell", Integer.valueOf(AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE));
                    put("click", 1002);
                    put("contextMenu", 1001);
                    put("copy", Integer.valueOf(AnalyticsListener.EVENT_AUDIO_UNDERRUN));
                    Integer numValueOf2 = Integer.valueOf(AnalyticsListener.EVENT_AUDIO_DECODER_RELEASED);
                    put("forbidden", numValueOf2);
                    put("grab", Integer.valueOf(AnalyticsListener.EVENT_VIDEO_DISABLED));
                    put("grabbing", Integer.valueOf(AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET));
                    put("help", 1003);
                    put("move", numValueOf);
                    put("none", 0);
                    put("noDrop", numValueOf2);
                    put("precise", Integer.valueOf(AnalyticsListener.EVENT_AUDIO_ENABLED));
                    put("text", Integer.valueOf(AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED));
                    Integer numValueOf3 = Integer.valueOf(AnalyticsListener.EVENT_AUDIO_SINK_ERROR);
                    put("resizeColumn", numValueOf3);
                    Integer numValueOf4 = Integer.valueOf(AnalyticsListener.EVENT_VIDEO_ENABLED);
                    put("resizeDown", numValueOf4);
                    Integer numValueOf5 = Integer.valueOf(AnalyticsListener.EVENT_VIDEO_DECODER_INITIALIZED);
                    put("resizeUpLeft", numValueOf5);
                    Integer numValueOf6 = Integer.valueOf(AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED);
                    put("resizeDownRight", numValueOf6);
                    put("resizeLeft", numValueOf3);
                    put("resizeLeftRight", numValueOf3);
                    put("resizeRight", numValueOf3);
                    put("resizeRow", numValueOf4);
                    put("resizeUp", numValueOf4);
                    put("resizeUpDown", numValueOf4);
                    put("resizeUpLeft", numValueOf6);
                    put("resizeUpRight", numValueOf5);
                    put("resizeUpLeftDownRight", numValueOf6);
                    put("resizeUpRightDownLeft", numValueOf5);
                    put("verticalText", Integer.valueOf(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED));
                    put("wait", 1004);
                    put("zoomIn", Integer.valueOf(AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES));
                    put("zoomOut", Integer.valueOf(AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED));
                }
            };
        }
        return this.mView.getSystemPointerIcon(systemCursorConstants.getOrDefault(str, 1000).intValue());
    }

    public void destroy() {
        this.mouseCursorChannel.setMethodHandler(null);
    }
}
