package abstractFactory.codec.products.h264

import abstractFactory.codec.MediaCodecFactory
import abstractFactory.codec.products.Decoder
import abstractFactory.codec.products.Encoder

class H264Factory: MediaCodecFactory {
    override fun createEncoder(): Encoder = H264Encoder()

    override fun createDecoder(): Decoder = H264Decoder()
}