package abstractFactory.codec.config

import abstractFactory.codec.MediaCodecFactory
import abstractFactory.codec.client.MediaPipeLine
import abstractFactory.codec.products.h264.H264Factory
import abstractFactory.codec.products.vp9.VP9Factory

object CodecConfigurator {
    fun configure(codec: SupportedCodec): MediaPipeLine {
        val factory: MediaCodecFactory = when(codec) {
            SupportedCodec.H264 -> H264Factory()
            SupportedCodec.VP9 -> VP9Factory()
        }

        return MediaPipeLine(factory)
    }
}