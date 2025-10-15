package codec.products.h264

import codec.MediaCodecFactory
import codec.products.Decoder
import codec.products.Encoder

class H264Factory: MediaCodecFactory {
    override fun createEncoder(): Encoder = H264Encoder()

    override fun createDecoder(): Decoder = H264Decoder()
}