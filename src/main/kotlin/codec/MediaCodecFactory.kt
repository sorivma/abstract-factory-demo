package codec

import codec.products.Decoder
import codec.products.Encoder

interface MediaCodecFactory {
    fun createEncoder(): Encoder
    fun createDecoder(): Decoder
}