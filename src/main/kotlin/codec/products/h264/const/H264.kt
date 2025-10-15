package codec.products.h264.const

import codec.config.SupportedCodec

object H264 {
    val CODEC = SupportedCodec.H264.name
    val PREFIX = "$CODEC:".encodeToByteArray()
}