package codec.products.vp9

import codec.MediaCodecFactory
import codec.products.Decoder
import codec.products.Encoder

class VP9Factory: MediaCodecFactory {
    override fun createEncoder(): Encoder = VP9Encoder()

    override fun createDecoder(): Decoder = VP9Decoder()
}