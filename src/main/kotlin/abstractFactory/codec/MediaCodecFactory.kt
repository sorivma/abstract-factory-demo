package abstractFactory.codec

import abstractFactory.codec.products.Decoder
import abstractFactory.codec.products.Encoder

interface MediaCodecFactory {
    fun createEncoder(): Encoder
    fun createDecoder(): Decoder
}