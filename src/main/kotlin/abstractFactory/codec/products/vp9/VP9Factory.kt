package abstractFactory.codec.products.vp9

import abstractFactory.codec.MediaCodecFactory
import abstractFactory.codec.products.Decoder
import abstractFactory.codec.products.Encoder

class VP9Factory: MediaCodecFactory {
    override fun createEncoder(): Encoder = VP9Encoder()

    override fun createDecoder(): Decoder = VP9Decoder()
}