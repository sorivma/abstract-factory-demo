package codec.products.vp9.const

import codec.config.SupportedCodec
import java.lang.classfile.CodeModel

object VP9 {
    val CODEC = SupportedCodec.VP9.name
    val PREFIX = "$CODEC:".encodeToByteArray()
}