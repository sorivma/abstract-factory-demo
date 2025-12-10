package abstractFactory.codec.products.vp9.const

import abstractFactory.codec.config.SupportedCodec

object VP9 {
    val CODEC = SupportedCodec.VP9.name
    val PREFIX = "$CODEC:".encodeToByteArray()
}